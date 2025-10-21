package com.misys.portal.common.resources;
  
public class ClientDefaultResourceProvider extends DefaultResourceProvider {
  
    public static final String FETCH_MOCK_PATH = ClientJetspeedResources
            .getString(ClientJetspeedResources.CREDIT_CARD_RESOURCE_MOCK_PATH, "");
    
    public static final String FETCH_MOCK_PATH1 = ClientJetspeedResources
            .getString(ClientJetspeedResources.ETERNAL_ACCOUNT_RESOURCE_MOCK_PATH, "");
    
    public static final String FETCH_MOCK_PATH2 = ClientJetspeedResources
            .getString(ClientJetspeedResources.RETAIL_LEDGER_ACCOUNT_RESOURCE_MOCK_PATH, "");
}