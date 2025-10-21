	package com.misys.portal.interfaces.components;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;

import com.misys.portal.common.resources.ClientDefaultResourceProvider;
import com.misys.portal.common.resources.ClientJetspeedResources;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;


public class RetailLedgerAccountAPIHandler extends AbstractObjectProducer implements ObjectConsumer
{
 
 private static final String mockApiEnabled = ClientJetspeedResources.getString("mock.api.enabled", "false");

 private static final String ACCOUNTS_LIST = "accountsList";
 private static final String DATA = "data";
 private static final String USER_DATA = "userData";
 private static final String RUN_DATA = "runData";
 
 // Updated SQL with correct owner type filter
 private static final String ACCOUNT_DETAILS_SQL = 
     "SELECT DISTINCT " +
     "    a1.ACCOUNT_NO AS account_no, " +
     "    a1.ACCT_NAME AS acct_name, " +
     "    a1.CUR_CODE AS cur_code, " +
     "    COALESCE(a1.PRINCIPAL_AMOUNT, 0) AS ledger_balance, " +
     "    COALESCE(a1.MATURITY_AMOUNT, 0) AS available_balance, " +
     "    COALESCE(a1.OVERDRAFT_LIMIT, 0) AS equivalent_available_balance, " +
     "    a4.ABBV_NAME AS abbv_name, " +
     "    a1.ACCOUNT_TYPE AS account_type, " +
     "    a1.ACCOUNT_ID AS account_id " +
     "FROM GTP_ACCOUNT a1 " +
     "    INNER JOIN GTP_USER_ACCOUNT a2 ON a1.ACCOUNT_ID = a2.ACCOUNT_ID " +
     "    INNER JOIN GTP_ENTITY_ACCOUNT a3 ON a2.ACCOUNT_ID = a3.ACCOUNT_ID " +
     "        AND a2.ENTITY_ID = a3.ENTITY_ID " +
     "    INNER JOIN GTP_ENTITY a4 ON a3.ENTITY_ID = a4.ENTITY_ID " +
     "WHERE a1.ACCOUNT_TYPE IN ('19') " +  // Only Retail/Ledger inquiry accounts
     "    AND a1.OWNER_TYPE = '01' " +      // N081_CUSTOMER = '01' (Customer accounts)
     "    AND a2.CONTEXT_KEY IN ('View Balance', 'View STMT', 'View Account') " +
     "    AND a2.CONTEXT_VALUE = 'Y' " +
     "    AND a1.ACTV_FLAG = 'Y' " +
     "    AND a4.ABBV_NAME IN (";
 
 private static final String ACCOUNT_DETAILS_SQL2 = 
     "    ) " +
     "    AND a4.COMPANY_ID = ? " +
     "    AND a2.USER_ID = ? " +
     "ORDER BY a1.ACCOUNT_NO DESC";
 
 @Override
 public void handle(Object object) throws InterfaceException {
     try {
         JSONObject response = new JSONObject();
         JSONObject obj = (JSONObject) object;
         GTPUser user = (GTPUser) obj.get(USER_DATA);
         GTPRunData data = (GTPRunData) obj.get(RUN_DATA);
         
         // Get inquiry account details from database
         JSONArray accountListFCC = getFCCAccountDetails(user, data);      
         
         // Build final response matching the expected XML structure
         response.put(ACCOUNTS_LIST, new JSONObject());
         response.getJSONObject(ACCOUNTS_LIST).put(DATA, accountListFCC);
         String fireResponse = XML.toString(response);
         
         fire(fireResponse);
         
     } catch (Exception e) {
         System.err.println("Error in RetailLedgerAccountAPIHandler: " + e.getMessage());
         e.printStackTrace();
         throw new InterfaceException("Failed to process retail ledger account request", e);
     }
 }

 public JSONArray getFCCAccountDetails(GTPUser user, GTPRunData data) {
     
     List<Object> bindValues = new ArrayList<Object>();
     String placeholders = "";
     
     // Get parameters
     String companyId = data.getParameters().getString("company_id");
     String entityFilter = data.getParameters().getString("entity");
     int userId = user.getId();
     
     StringBuilder sql = new StringBuilder(ACCOUNT_DETAILS_SQL);
     
     if(StringUtils.isNotBlank(entityFilter)) {
         List<String> entityList = Arrays.asList(entityFilter.split("\\|"));
         placeholders = String.join(",", Collections.nCopies(entityList.size(), "?"));
         for(String entity: entityList) {
             bindValues.add(entity.trim());
         }
     } else {
         List<Entity> userEntities = user.getEntities();
         placeholders = String.join(",", Collections.nCopies(userEntities.size(), "?"));
         for(Entity e: userEntities) {
             bindValues.add(e.getAbbv_name().getStringValue());
         }
     }
     
     sql.append(placeholders).append(ACCOUNT_DETAILS_SQL2);
     
     bindValues.add(companyId);
     bindValues.add(String.valueOf(userId));
     
     JSONArray recordArray = new JSONArray();
     PreparedStatement pstmt = null;
     Connection connection = null;
     ResultSet rset = null;
     
     try {
         connection = PoolBrokerService.getConnection();
         
         System.out.println("Inquiry Account SQL: " + sql.toString());
         System.out.println("Bind Values: " + bindValues);

         pstmt = connection.prepareStatement(sql.toString());
         Utils.bindValueToPreparedStatement(pstmt, bindValues);
         rset = pstmt.executeQuery();
         processDBdata(recordArray, rset);
         
     } catch (Exception e) {
         try {
             throw new GTPException("Error fetching inquiry accounts: " + e.getMessage(), e);
         } catch (GTPException e1) {
             e1.printStackTrace();
         }
     } finally {
         Utils.closeResources(connection, pstmt, rset);
     }
     
     return recordArray;
 }
 
 private void processDBdata(JSONArray recordArray, ResultSet rset) throws SQLException {
     Map<String, JSONObject> accountMap = new HashMap<>();
     
     while (rset.next()) {
         String accountNo = rset.getString("account_no");
         JSONObject childObj = new JSONObject();
         
         // Fields exactly matching your XML column names
         childObj.put("account_no", accountNo);
         childObj.put("acct_name", rset.getString("acct_name"));
         childObj.put("cur_code", rset.getString("cur_code"));
         
         // Balance fields
         childObj.put("ledger_balance", rset.getBigDecimal("ledger_balance"));
         childObj.put("available_balance", rset.getBigDecimal("available_balance"));
         childObj.put("equivalent_available_balance", rset.getBigDecimal("equivalent_available_balance"));
         
         // Hidden fields
         childObj.put("abbv_name", rset.getString("abbv_name"));
         childObj.put("account_type", rset.getString("account_type"));
         childObj.put("account_id", rset.getString("account_id"));

         // Handle multiple entities for same account
         if (accountMap.containsKey(accountNo)) {
             JSONObject existingObj = accountMap.get(accountNo);
             String existingAbbvName = existingObj.getString("abbv_name");
             existingObj.put("abbv_name", existingAbbvName + ", " + rset.getString("abbv_name"));
         } else {
             accountMap.put(accountNo, childObj);
         }
     }

     // Add all unique accounts to the result array
     for (JSONObject account : accountMap.values()) {
         recordArray.put(account);
     }
 }
}