/**
 * CurrentAccountFulfilmentServiceCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.valid_account;


/**
 *  CurrentAccountFulfilmentServiceCallbackHandler Callback class, Users can extend this class and implement
 *  their own receiveResult and receiveError methods.
 */
public abstract class CurrentAccountFulfilmentServiceCallbackHandler {
    protected Object clientData;

    /**
     * User can pass in any object that needs to be accessed once the NonBlocking
     * Web service call is finished and appropriate method of this CallBack is called.
     * @param clientData Object mechanism by which the user can pass in user data
     * that will be avilable at the time this callback is called.
     */
    public CurrentAccountFulfilmentServiceCallbackHandler(Object clientData) {
        this.clientData = clientData;
    }

    /**
     * Please use this constructor if you don't want to set any clientData
     */
    public CurrentAccountFulfilmentServiceCallbackHandler() {
        this.clientData = null;
    }

    /**
     * Get the client data
     */
    public Object getClientData() {
        return clientData;
    }

    /**
     * auto generated Axis2 call back method for currentaccountfulfilment method
     * override this method for handling normal response from currentaccountfulfilment operation
     */
    public void receiveResultcurrentaccountfulfilment(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from currentaccountfulfilment operation
     */
    public void receiveErrorcurrentaccountfulfilment(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for terminatestandingorder method
     * override this method for handling normal response from terminatestandingorder operation
     */
    public void receiveResultterminatestandingorder(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from terminatestandingorder operation
     */
    public void receiveErrorterminatestandingorder(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for requeststandingorder method
     * override this method for handling normal response from requeststandingorder operation
     */
    public void receiveResultrequeststandingorder(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RequestCurrentAccountFulfillmentStandingOrderResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from requeststandingorder operation
     */
    public void receiveErrorrequeststandingorder(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for intiatecurrentaccountfulfilment method
     * override this method for handling normal response from intiatecurrentaccountfulfilment operation
     */
    public void receiveResultintiatecurrentaccountfulfilment(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.InitiateCurrentAccountFulfillmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from intiatecurrentaccountfulfilment operation
     */
    public void receiveErrorintiatecurrentaccountfulfilment(
        java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for executecurrentaccountfulfilment method
     * override this method for handling normal response from executecurrentaccountfulfilment operation
     */
    public void receiveResultexecutecurrentaccountfulfilment(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.ExecuteCurrentAccountFulfillmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from executecurrentaccountfulfilment operation
     */
    public void receiveErrorexecutecurrentaccountfulfilment(
        java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for accountdelegates method
     * override this method for handling normal response from accountdelegates operation
     */
    public void receiveResultaccountdelegates(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveAccountDelegatesResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from accountdelegates operation
     */
    public void receiveErroraccountdelegates(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for updatestandingorder method
     * override this method for handling normal response from updatestandingorder operation
     */
    public void receiveResultupdatestandingorder(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from updatestandingorder operation
     */
    public void receiveErrorupdatestandingorder(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for updatecurrentaccountfulfilment method
     * override this method for handling normal response from updatecurrentaccountfulfilment operation
     */
    public void receiveResultupdatecurrentaccountfulfilment(
        com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from updatecurrentaccountfulfilment operation
     */
    public void receiveErrorupdatecurrentaccountfulfilment(
        java.lang.Exception e) {
    }
}
