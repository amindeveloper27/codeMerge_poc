/**
 * ESB_FundsFulfilmentCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.mutualfundsfulfilment;


/**
 *  ESB_FundsFulfilmentCallbackHandler Callback class, Users can extend this class and implement
 *  their own receiveResult and receiveError methods.
 */
public abstract class ESB_FundsFulfilmentCallbackHandler {
    protected Object clientData;

    /**
     * User can pass in any object that needs to be accessed once the NonBlocking
     * Web service call is finished and appropriate method of this CallBack is called.
     * @param clientData Object mechanism by which the user can pass in user data
     * that will be avilable at the time this callback is called.
     */
    public ESB_FundsFulfilmentCallbackHandler(Object clientData) {
        this.clientData = clientData;
    }

    /**
     * Please use this constructor if you don't want to set any clientData
     */
    public ESB_FundsFulfilmentCallbackHandler() {
        this.clientData = null;
    }

    /**
     * Get the client data
     */
    public Object getClientData() {
        return clientData;
    }

    /**
     * auto generated Axis2 call back method for fundsfulfilment method
     * override this method for handling normal response from fundsfulfilment operation
     */
    public void receiveResultfundsfulfilment(
        com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from fundsfulfilment operation
     */
    public void receiveErrorfundsfulfilment(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for fundsfulfilmentredemption method
     * override this method for handling normal response from fundsfulfilmentredemption operation
     */
    public void receiveResultfundsfulfilmentredemption(
        com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentRedemptionResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from fundsfulfilmentredemption operation
     */
    public void receiveErrorfundsfulfilmentredemption(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for partyfundsfulfilment method
     * override this method for handling normal response from partyfundsfulfilment operation
     */
    public void receiveResultpartyfundsfulfilment(
        com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.InitiatePartyFundsFulfillmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from partyfundsfulfilment operation
     */
    public void receiveErrorpartyfundsfulfilment(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for fundsfulfilmentsubscription method
     * override this method for handling normal response from fundsfulfilmentsubscription operation
     */
    public void receiveResultfundsfulfilmentsubscription(
        com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from fundsfulfilmentsubscription operation
     */
    public void receiveErrorfundsfulfilmentsubscription(java.lang.Exception e) {
    }
}
