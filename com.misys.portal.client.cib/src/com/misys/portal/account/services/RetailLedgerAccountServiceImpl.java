package com.misys.portal.account.services;

import java.util.Map;

import org.apache.turbine.services.TurbineBaseService;
import org.json.JSONObject;
import org.springframework.http.HttpMethod;

import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.security.GTPUser;

public class RetailLedgerAccountServiceImpl extends TurbineBaseService implements RetailLedgerAccountService
{
    private static final String USER_DATA = "userData";
     
    private static final String API_END_POINTS = "apiEndPoints";
 
    private static final String HTTP_METHOD = "httpMethod";
     
    public static final String IS_LIST_DEF = "isListDef";
     
    private static final String LIST_SCREEN = "LIST_SCREEN";
 
    public static final String HAS_QUERY_PARAM = "hasQueryParam";
     
    private static final String IS_LIST_DEF_CALL = "IS_LIST_DEF_CALL";
     
    private static final String SET_SSO = "set_sso";
     
    private static final String RESPONSE_ARRAY = "responseArray";
     
    private static final String PAYMENTS_PENDING_ACTION = "paymentsPendingAction";
     
    private static final String USER_LANGUAGE = "userLanguage";
 
    @Override
    public Object getAccountList(Map<String, String> envConstants, Object object, JSONObject jsonObject)
            throws Exception
    {
        GTPUser user = (GTPUser) jsonObject.get(USER_DATA);
        String endPoint = DefaultResourceProvider.BENEFICIARY_CREATE_FCM_API;
 
        jsonObject.put(API_END_POINTS, endPoint);
        jsonObject.put(IS_LIST_DEF_CALL, true);
        jsonObject.put(HAS_QUERY_PARAM,true);
        jsonObject.put(SET_SSO, true);
        jsonObject.put(HTTP_METHOD, HttpMethod.GET);
        jsonObject.put(RESPONSE_ARRAY, PAYMENTS_PENDING_ACTION);
        jsonObject.put(USER_LANGUAGE, user.getLanguage());
         
        setHeadersData(jsonObject);
        return jsonObject;
    }
     
    private void setHeadersData(JSONObject jsonObj)
    {
        jsonObj.put("_USERID", "");
        jsonObj.put("_KEY", DefaultResourceProvider.BENEFICIARY_KEY);
        jsonObj.put("Accept", "application/json");
        jsonObj.put("_SITE_ID", DefaultResourceProvider.SITE_ID);
        jsonObj.put(SET_SSO, true);
    }
}
