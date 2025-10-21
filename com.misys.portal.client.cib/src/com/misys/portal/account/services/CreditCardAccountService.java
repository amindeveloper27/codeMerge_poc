package com.misys.portal.account.services;

import java.util.Map;

import org.apache.turbine.services.Service;
import org.json.JSONObject;
 
public interface CreditCardAccountService extends Service
{
    public static final String SERVICE_NAME = "CreditCardAccountService";
     
    Object getAccountList(Map<String, String> envConstants, Object object,
            JSONObject jsonObj)throws Exception;
}