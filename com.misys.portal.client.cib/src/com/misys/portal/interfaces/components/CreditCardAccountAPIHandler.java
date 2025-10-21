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
import com.misys.portal.cib.report.processor.cc.CRDSummaryInputSource;
import com.misys.portal.common.resources.ClientDefaultResourceProvider;
import com.misys.portal.common.resources.ClientJetspeedResources;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
 
public class CreditCardAccountAPIHandler extends AbstractObjectProducer implements ObjectConsumer
{
	
private static final String mockApiEnabled = ClientJetspeedResources.getString("mock.api.enabled", "false");

 private static final String ACCOUNTS_LIST = "accountsList";
  
 private static final String DATA = "data";
  
 private static final String USER_DATA = "userData";
  
 private static final String RUN_DATA = "runData";
  
 private static final String CC_ACCOUNT_TYPE = "06";

 private static final String ACCOUNT_DETAILS_SQL = "SELECT DISTINCT 'account'         AS cand_marker, " +
   "                a1.acct_name      AS acct_name, " +
   "                a1.account_no     AS account_no, " +
   "                a1.account_type   AS account_type, " +
   "                a4.abbv_name      AS abbv_name, " +
   "                a1.bank_abbv_name AS bank_abbv_name, " +
   "                a1.owner_type     AS owner_type, " +
   "                a1.nickname       AS nickname, " +
   "                a1.cur_code       AS cur_code, " +
   "                a1.modified_dttm  AS modified_dttm, " +
   "                a1.account_id     AS account_id, " +
   "                a2.favourite      AS favourite " +
   "FROM   (((gtp_account a1 " +
   "          LEFT OUTER JOIN gtp_user_account a2 " +
   "                       ON a1.account_id = a2.account_id) " +
   "         LEFT OUTER JOIN gtp_entity_account a3 " +
   "                      ON a2.account_id = a3.account_id " +
   "                         AND a2.entity_id = a3.entity_id) " +
   "        LEFT OUTER JOIN gtp_entity a4 " +
   "                     ON a3.entity_id = a4.entity_id) " +
   "WHERE  a1.account_type = '" + CC_ACCOUNT_TYPE + "' " +  // Using constant
   "       AND (( " +
   "           a2.context_key = 'View STMT' " +
   "          AND a2.context_value = 'Y' )) " +
   "       AND ( a4.abbv_name IN (";
  
 private static final String ACCOUNT_DETAILS_SQL2 =  ") ) " +
   "       AND ( a4.company_id = ? " +
   "             AND a2.user_id = ? ) " +
   "ORDER  BY modified_dttm DESC";
 
 @Override
 public void handle(Object object) throws InterfaceException {
  String jsonPayResponse = TechnicalResourceProvider.EMPTY_STRING;
  JSONObject response = new JSONObject();
  JSONObject obj = (JSONObject) object;
  GTPUser user = (GTPUser) obj.get(USER_DATA);
  GTPRunData data = (GTPRunData) obj.get(RUN_DATA);
  
  JSONArray accountListFCC = getFCCAccountDetails(user, data);
  
  // Check if mock API is enabled
  if ("true".equalsIgnoreCase(mockApiEnabled)) {
   jsonPayResponse = loadMockData();
  } else {
	  
	  try {
	        jsonPayResponse = callRealTimeAPI(user, data);
	        System.out.println("Real-time API call successful");
	    } catch (Exception e) {
	        System.err.println("Real-time API call failed, falling back to mock data: " + e.getMessage());
	        e.printStackTrace();
	        jsonPayResponse = "";
	    }
  }
  
  // Process the response if we have data
  if (StringUtils.isNotBlank(jsonPayResponse)) {
   try {
    JSONObject jsonResp = new JSONObject(jsonPayResponse);
    JSONArray jsonArray = jsonResp.getJSONArray("accountList");
    processData(accountListFCC, jsonResp, jsonArray);
   } catch (Exception e) {
    System.err.println("Error processing JSON response: " + e.getMessage());
    e.printStackTrace();
   }
  }
  
  // Build final response
    // Calculate totals from jsonPayResponse (if available)
    String totalAvailableLimitCurrency = "";
    double totalLimit = 0.0;
    double creditLeftToUse = 0.0;
    if (StringUtils.isNotBlank(jsonPayResponse)) {
        try {
            JSONObject jsonResp = new JSONObject(jsonPayResponse);
            JSONArray apiAccounts = jsonResp.optJSONArray("accountList");
            if (apiAccounts != null) {
                for (int i = 0; i < apiAccounts.length(); i++) {
                    JSONObject a = apiAccounts.getJSONObject(i);
                    totalLimit += a.optDouble("creditLimit", 0.0);
                    creditLeftToUse += a.optDouble("availableCreditLimit", 0.0);
                    if (i == 0) {
                        totalAvailableLimitCurrency = a.optString("currency", "");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error calculating totals from API response: " + e.getMessage());
        }
    }

    response.put(ACCOUNTS_LIST, new JSONObject());
    JSONObject accountsObj = response.getJSONObject(ACCOUNTS_LIST);
    accountsObj.put(DATA, accountListFCC);
    // add totals
    accountsObj.put("totalAvailableLimitCurrency", totalAvailableLimitCurrency);
    accountsObj.put("totalLimit", String.valueOf(totalLimit));
    accountsObj.put("creditLeftToUse", String.valueOf(creditLeftToUse));

    String fireResponse = XML.toString(response);
    fire(fireResponse);
 }
 
private void processData(JSONArray accountListFCC, JSONObject jsonResp, JSONArray jsonArray)
{
    Map<String, JSONObject> apiAccountMap = new HashMap<>();
    for (int j = 0; j < jsonArray.length(); j++) {
        JSONObject jsonObjectAPI = jsonArray.getJSONObject(j);
        String accountNoAPI = jsonObjectAPI.optString("accountNo", "");
        apiAccountMap.put(accountNoAPI, jsonObjectAPI);
    }

    for (int i = 0; i < accountListFCC.length(); i++) {
        JSONObject jsonObject = accountListFCC.getJSONObject(i);
        String accountNo = jsonObject.optString("account_no", "");
     
        jsonObject.put("ps", "");
        jsonObject.put("expiryDate", "");
        jsonObject.put("totalLimit", "");
        jsonObject.put("cressditLeftToUse", "");
       

        // If API data exists for this account, map the values
        if (apiAccountMap.containsKey(accountNo)) {
            JSONObject apiObj = apiAccountMap.get(accountNo);
            jsonObject.put("totalLimit", apiObj.optString("creditLimit", ""));
            jsonObject.put("creditLeftToUse", apiObj.optString("availableCreditLimit", ""));
            jsonObject.put("description", apiObj.optString("description", "")); // Fixed: use apiObj instead of apiAccountMap.get("description")
            jsonObject.put("acct_name", apiObj.optString("cardHolderName", "")); // Fixed: use apiObj instead of apiAccountMap.get("description")
            jsonObject.put("credit_limit", apiObj.optString("creditLimit", "")); // Fixed: use apiObj instead of apiAccountMap.get("description")
            jsonObject.put("available_credit_limit", apiObj.optString("availableCreditLimit", "")); // Fixed: use apiObj instead of apiAccountMap.get("description")

        } 
    }

    // Optionally, add aggregate-2 to last record
    if (accountListFCC.length() > 0 && jsonResp.has("totalAvailableLimit")) {
        accountListFCC.getJSONObject(accountListFCC.length() - 1).put("aggregate-2", jsonResp.get("totalAvailableLimit"));
    }
}
  
 public void processResponse() {
   
 }
 
 /**
  * Load mock data from file
  */
 
 /**
 To show the mock data in the CC account summary please update mockjson :
 please update  accountNo with : ACCOUNT_NO value from GTP_ACCOUNT
 Select ACCOUNT_NO from GTP_ACCOUNT where account_type = '06'

 **/
 private String loadMockData() {
  try {
   InputStream testFile = CreditCardAccountAPIHandler.class
    .getResourceAsStream(ClientDefaultResourceProvider.FETCH_MOCK_PATH);
   
   if (testFile != null) {
    String mockData = IOUtils.toString(testFile, "UTF-8");
    System.out.println("Mock data loaded successfully");
    return mockData;
   } else {
    System.err.println("Mock file not found, using fallback data");
    return null;
   }
  } catch (IOException e) {
   System.err.println("Error loading mock data: " + e.getMessage());
   e.printStackTrace();
   return null;
  }
 }
 

 
 /**
  * Call real-time 3rd party API
  */
 private String callRealTimeAPI(GTPUser user, GTPRunData data) {
    try {
        JSONObject response = new JSONObject();
        JSONArray accountList = new JSONArray();
        double totalAvailableLimit = 0.0;
        
        // Create and use CRDSummaryInputSource with better error handling
        CRDSummaryInputSource crdSource = new CRDSummaryInputSource();
        crdSource.setRundata(data); // Set the RunData so data field is not null
        
        // Get customer accounts with error handling
        List<String> customerAccounts = null;
        try {
            customerAccounts = crdSource.getCustomerAccount(user.getCompanyId());
            System.out.println("Retrieved " + (customerAccounts != null ? customerAccounts.size() : 0) + " customer accounts");
        } catch (Exception e) {
            System.err.println("Error getting customer accounts: " + e.getMessage());
            throw new RuntimeException("Failed to retrieve customer accounts", e);
        }
        
        if (customerAccounts == null || customerAccounts.isEmpty()) {
            System.out.println("No customer accounts found, returning empty response");
            response.put("accountList", accountList);
            response.put("totalAvailableLimit", "0.0");
            response.put("totalAvailableLimitCurrency", "EGP");
            return response.toString();
        }
        
        for (String accountDetail : customerAccounts) {
            try {
                System.out.println("Processing account: " + accountDetail);
                List<String> cardDetails = crdSource.getCRDDetails(accountDetail);
                if (cardDetails != null && cardDetails.size() >= 7) {
                    JSONObject cardData = new JSONObject();
                    cardData.put("accountNo", cardDetails.get(0)); // card_number
                    cardData.put("creditLimit", cardDetails.get(3)); // avail_limit
                    cardData.put("availableCreditLimit", cardDetails.get(2)); // avail_balance
                    cardData.put("cardHolderName", cardDetails.get(1)); // card_holder
                    cardData.put("currency", cardDetails.get(4)); // currency
                    
                	String Description = "";
        			if (!cardDetails.get(1).contains("Error"))
        			{
        				Description = cardDetails.get(0) +" " + cardDetails.get(1);
        			}
        			else
        			{
        				Description = cardDetails.get(0);
        			}
        			cardData.put("description",Description);

                    accountList.put(cardData);
                    
                    // Calculate total
                    try {
                        totalAvailableLimit += Double.parseDouble(cardDetails.get(2));
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid amount format for account " + accountDetail + ": " + cardDetails.get(2));
                    }
                } else {
                    System.err.println("Insufficient card details for account: " + accountDetail);
                }
            } catch (NoClassDefFoundError | ExceptionInInitializerError e) {
                System.err.println("SOAP dependency error for account " + accountDetail + ": " + e.getMessage());
                throw e; // Re-throw to be caught by calling method
            } catch (Exception e) {
                System.err.println("Error getting details for account " + accountDetail + ": " + e.getMessage());
                // Continue processing other accounts
            }
        }
        
        response.put("accountList", accountList);
        response.put("totalAvailableLimit", String.valueOf(totalAvailableLimit));
        response.put("totalAvailableLimitCurrency", "EGP");
        
        return response.toString();
        
    } catch (NoClassDefFoundError | ExceptionInInitializerError e) {
        // Re-throw these specific errors to be handled by the calling method
        throw e;
    } catch (Exception e) {
        System.err.println("General error in callRealTimeAPI: " + e.getMessage());
        e.printStackTrace();
        throw new RuntimeException("Real-time API call failed", e);
    }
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

 try {
      if (data != null && data.getParameters() != null) {
          String totalAvailableLimitCurrency = data.getParameters().getString("totalAvailableLimitCurrency", "");
          String totalLimitStr = data.getParameters().getString("totalLimit", "0.0");
          String creditLeftToUseStr = data.getParameters().getString("creditLeftToUse", "0.0");
          bindValues.add(totalAvailableLimitCurrency);
          bindValues.add(totalLimitStr);
          bindValues.add(creditLeftToUseStr);
      } else {
          bindValues.add("");
          bindValues.add("0.0");
          bindValues.add("0.0");
      }
  } catch (Exception e) {
      bindValues.add("");
      bindValues.add("0.0");
      bindValues.add("0.0");
  }
   
  JSONObject resp = new JSONObject();
  JSONArray recordArray = new JSONArray();
  PreparedStatement pstmt = null;
  Connection connection = null;
  ResultSet rset = null;
  try {
      connection = PoolBrokerService.getConnection();
      System.out.println("SQL: "+sql.toString());
      System.out.println("bindValues: "+bindValues);
    pstmt = connection.prepareStatement(sql.toString());
    // Only bind as many values as there are SQL placeholders
    int placeholderCount = StringUtils.countMatches(sql.toString(), "?");
    List<Object> bindValuesForSql = bindValues.subList(0, Math.min(bindValues.size(), placeholderCount));
    Utils.bindValueToPreparedStatement(pstmt, bindValuesForSql);
      rset = pstmt.executeQuery();
      processDBdata(recordArray, rset);
      resp.put("data", recordArray);
  } catch (Exception e) {
      try {
          throw new GTPException(e.getMessage(), e);
      } catch (GTPException e1) {
          e1.printStackTrace();
      }
  } finally {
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
            childObj.put("acct_name", rset.getString("acct_name"));
            childObj.put("account_no", accountNo);
            childObj.put("account_type", rset.getString("account_type"));
            childObj.put("abbv_name", rset.getString("abbv_name"));
            childObj.put("account_id", rset.getString("account_id"));
            childObj.put("owner_type", rset.getString("owner_type"));
            childObj.put("cur_code", rset.getString("cur_code"));
 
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
        
        // Calculate totals for response
        double totalLimit = 0.0;
        double creditLeftToUse = 0.0;
        String totalAvailableLimitCurrency = "";

        for (int i = 0; i < recordArray.length(); i++) {
            JSONObject obj = recordArray.getJSONObject(i);
            totalLimit += obj.optDouble("credit_limit", 0.0);
            creditLeftToUse += obj.optDouble("available_credit_limit", 0.0);
            if (i == 0) {
                totalAvailableLimitCurrency = obj.optString("cur_code", "");
            }
        }

        // You can add these to the last record, or return as a separate object
        if (recordArray.length() > 0) {
            JSONObject last = recordArray.getJSONObject(recordArray.length() - 1);
            last.put("totalAvailableLimitCurrency", totalAvailableLimitCurrency);
            last.put("totalLimit", totalLimit);
            last.put("creditLeftToUse", creditLeftToUse);
        }
 }
 
}