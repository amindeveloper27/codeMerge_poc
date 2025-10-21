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
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;

import com.misys.portal.common.resources.ClientDefaultResourceProvider;
import com.misys.portal.common.resources.ClientJetspeedResources;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.report.generic.GenericInput;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
 
public class ExternalAccountAPIHandler extends AbstractObjectProducer implements ObjectConsumer
{
	
private static final String mockApiEnabled = ClientJetspeedResources.getString("mock.api.enabled", "false");

 private static final String ACCOUNTS_LIST = "accountsList";
  
 private static final String DATA = "data";
  
 private static final String USER_DATA = "userData";
  
 private static final String RUN_DATA = "runData";
  
 private static final String ACCOUNT_DETAILS_SQL = 
    "SELECT DISTINCT " +
    "    a1.ACCOUNT_NO AS external_accounts_account_no, " +
    "    a1.CUR_CODE AS external_accounts_cur_code, " +
    "    COALESCE(a1.PRINCIPAL_AMOUNT, 0) AS external_accounts_ledger_balance, " +
    "    COALESCE(a1.MATURITY_AMOUNT, 0) AS external_accounts_available_balance, " +
    "    COALESCE(a1.OVERDRAFT_LIMIT, 0) AS external_accounts_equivalent_available_balance, " +
    "    a1.ACCOUNT_NO AS account_no, " +
    "    a4.ABBV_NAME AS abbv_name, " +
    "    a1.ACCOUNT_ID AS account_id " +
    "FROM GTP_ACCOUNT a1 " +
    "    INNER JOIN GTP_USER_ACCOUNT a2 ON a1.ACCOUNT_ID = a2.ACCOUNT_ID " +
    "    INNER JOIN GTP_ENTITY_ACCOUNT a3 ON a2.ACCOUNT_ID = a3.ACCOUNT_ID " +
    "        AND a2.ENTITY_ID = a3.ENTITY_ID " +
    "    INNER JOIN GTP_ENTITY a4 ON a3.ENTITY_ID = a4.ENTITY_ID " +
    "WHERE  a1.OWNER_TYPE ='05' " +  // owner_type sould be N081_OTHER_BANK ''
    "    AND a2.CONTEXT_KEY IN ('View STMT') " +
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
  JSONObject response = new JSONObject();
  JSONObject obj = (JSONObject) object;
  GTPUser user = (GTPUser) obj.get(USER_DATA);
  GTPRunData data = (GTPRunData) obj.get(RUN_DATA);
  
  JSONArray accountListFCC = getFCCAccountDetails(user, data);
   
  // Build final response
  response.put(ACCOUNTS_LIST, new JSONObject());
  response.getJSONObject(ACCOUNTS_LIST).put(DATA, accountListFCC);
  String fireResponse = XML.toString(response);
  
  fire(fireResponse);
 }

 public JSONArray getFCCAccountDetails(GTPUser user, GTPRunData data) {
  List<Object> bindValues = new ArrayList<Object>();
  String placeholders = "";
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
   
  JSONObject resp = new JSONObject();
        JSONArray recordArray = new JSONArray();
        PreparedStatement pstmt = null;
         
        Connection connection = null;
        ResultSet rset = null;
         
        try
        {
            connection = PoolBrokerService.getConnection();
            
            System.out.println("SQL: "+sql.toString());
            System.out.println("bindValues: "+bindValues);

            pstmt = connection.prepareStatement(sql.toString());
            Utils.bindValueToPreparedStatement(pstmt, bindValues);
            rset = pstmt.executeQuery();
            processDBdata(recordArray, rset);
            resp.put("data", recordArray);
              
        }
        catch (Exception e)
        {
            try {
                throw new GTPException(e.getMessage(), e);
            } catch (GTPException e1) {
                e1.printStackTrace();
            }
        }
        finally
        {
            Utils.closeResources(connection, pstmt, rset);
        }
        return recordArray;
 }
 
 private void processDBdata(JSONArray recordArray, ResultSet rset) throws SQLException
 {
  Map<String, JSONObject> accountMap = new HashMap<>();
  while (rset.next()) {
        String accountNo = rset.getString("account_no");
        JSONObject childObj = new JSONObject();
        
        // Fields matching the XML structure with external_accounts_ prefix
        childObj.put("external_accounts_account_no", rset.getString("external_accounts_account_no"));
        childObj.put("external_accounts_cur_code", rset.getString("external_accounts_cur_code"));
        childObj.put("external_accounts_ledger_balance", rset.getBigDecimal("external_accounts_ledger_balance"));
        childObj.put("external_accounts_available_balance", rset.getBigDecimal("external_accounts_available_balance"));
        childObj.put("external_accounts_equivalent_available_balance", rset.getBigDecimal("external_accounts_equivalent_available_balance"));
        
        // Hidden fields for actions
        childObj.put("account_no", accountNo);
        childObj.put("abbv_name", rset.getString("abbv_name"));
        childObj.put("account_id", rset.getString("account_id"));

        if (accountMap.containsKey(accountNo)) {
            JSONObject existingObj = accountMap.get(accountNo);
            String existingAbbvName = existingObj.getString("abbv_name");
            existingObj.put("abbv_name", existingAbbvName + ", " + rset.getString("abbv_name"));
        } else {
            accountMap.put(accountNo, childObj);
        }
    }

    for (JSONObject account : accountMap.values()) {
        recordArray.put(account);
    }
 }
 
}