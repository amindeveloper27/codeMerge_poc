/**
 * ESB_RemittanceTransactionCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.swiftconfirmation;


/**
 *  ESB_RemittanceTransactionCallbackHandler Callback class, Users can extend this class and implement
 *  their own receiveResult and receiveError methods.
 */
public abstract class ESB_RemittanceTransactionCallbackHandler {
    protected Object clientData;

    /**
     * User can pass in any object that needs to be accessed once the NonBlocking
     * Web service call is finished and appropriate method of this CallBack is called.
     * @param clientData Object mechanism by which the user can pass in user data
     * that will be avilable at the time this callback is called.
     */
    public ESB_RemittanceTransactionCallbackHandler(Object clientData) {
        this.clientData = clientData;
    }

    /**
     * Please use this constructor if you don't want to set any clientData
     */
    public ESB_RemittanceTransactionCallbackHandler() {
        this.clientData = null;
    }

    /**
     * Get the client data
     */
    public Object getClientData() {
        return clientData;
    }

    /**
     * auto generated Axis2 call back method for remittanceadvice method
     * override this method for handling normal response from remittanceadvice operation
     */
    public void receiveResultremittanceadvice(
        com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from remittanceadvice operation
     */
    public void receiveErrorremittanceadvice(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for remittancetransaction method
     * override this method for handling normal response from remittancetransaction operation
     */
    public void receiveResultremittancetransaction(
        com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.ExecuteRemittanceTransactionResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from remittancetransaction operation
     */
    public void receiveErrorremittancetransaction(java.lang.Exception e) {
    }
}
