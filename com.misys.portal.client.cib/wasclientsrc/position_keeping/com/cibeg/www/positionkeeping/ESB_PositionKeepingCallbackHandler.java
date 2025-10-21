/**
 * ESB_PositionKeepingCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.positionkeeping;


/**
 *  ESB_PositionKeepingCallbackHandler Callback class, Users can extend this class and implement
 *  their own receiveResult and receiveError methods.
 */
public abstract class ESB_PositionKeepingCallbackHandler {
    protected Object clientData;

    /**
     * User can pass in any object that needs to be accessed once the NonBlocking
     * Web service call is finished and appropriate method of this CallBack is called.
     * @param clientData Object mechanism by which the user can pass in user data
     * that will be avilable at the time this callback is called.
     */
    public ESB_PositionKeepingCallbackHandler(Object clientData) {
        this.clientData = clientData;
    }

    /**
     * Please use this constructor if you don't want to set any clientData
     */
    public ESB_PositionKeepingCallbackHandler() {
        this.clientData = null;
    }

    /**
     * Get the client data
     */
    public Object getClientData() {
        return clientData;
    }

    /**
     * auto generated Axis2 call back method for pastdue method
     * override this method for handling normal response from pastdue operation
     */
    public void receiveResultpastdue(
        com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from pastdue operation
     */
    public void receiveErrorpastdue(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for heldAmount method
     * override this method for handling normal response from heldAmount operation
     */
    public void receiveResultheldAmount(
        com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from heldAmount operation
     */
    public void receiveErrorheldAmount(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for accountstatement method
     * override this method for handling normal response from accountstatement operation
     */
    public void receiveResultaccountstatement(
        com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from accountstatement operation
     */
    public void receiveErroraccountstatement(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for financialposition method
     * override this method for handling normal response from financialposition operation
     */
    public void receiveResultfinancialposition(
        com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from financialposition operation
     */
    public void receiveErrorfinancialposition(java.lang.Exception e) {
    }
}
