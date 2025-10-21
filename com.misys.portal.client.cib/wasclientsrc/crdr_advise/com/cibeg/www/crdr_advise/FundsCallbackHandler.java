/**
 * FundsCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.crdr_advise;


/**
 *  FundsCallbackHandler Callback class, Users can extend this class and implement
 *  their own receiveResult and receiveError methods.
 */
public abstract class FundsCallbackHandler {
    protected Object clientData;

    /**
     * User can pass in any object that needs to be accessed once the NonBlocking
     * Web service call is finished and appropriate method of this CallBack is called.
     * @param clientData Object mechanism by which the user can pass in user data
     * that will be avilable at the time this callback is called.
     */
    public FundsCallbackHandler(Object clientData) {
        this.clientData = clientData;
    }

    /**
     * Please use this constructor if you don't want to set any clientData
     */
    public FundsCallbackHandler() {
        this.clientData = null;
    }

    /**
     * Get the client data
     */
    public Object getClientData() {
        return clientData;
    }

    /**
     * auto generated Axis2 call back method for otfundTransferMT202210 method
     * override this method for handling normal response from otfundTransferMT202210 operation
     */
    public void receiveResultotfundTransferMT202210(
        org.tempuri.OtfundTransferMT202210ResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from otfundTransferMT202210 operation
     */
    public void receiveErrorotfundTransferMT202210(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for createStandingOrder method
     * override this method for handling normal response from createStandingOrder operation
     */
    public void receiveResultcreateStandingOrder(
        org.tempuri.CreateStandingOrderResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from createStandingOrder operation
     */
    public void receiveErrorcreateStandingOrder(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for amendfundTransferMT202210 method
     * override this method for handling normal response from amendfundTransferMT202210 operation
     */
    public void receiveResultamendfundTransferMT202210(
        org.tempuri.AmendfundTransferMT202210ResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from amendfundTransferMT202210 operation
     */
    public void receiveErroramendfundTransferMT202210(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for otAmendfundTransfer method
     * override this method for handling normal response from otAmendfundTransfer operation
     */
    public void receiveResultotAmendfundTransfer(
        org.tempuri.OtAmendfundTransferResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from otAmendfundTransfer operation
     */
    public void receiveErrorotAmendfundTransfer(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for releaseHold method
     * override this method for handling normal response from releaseHold operation
     */
    public void receiveResultreleaseHold(
        org.tempuri.ReleaseHoldResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from releaseHold operation
     */
    public void receiveErrorreleaseHold(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for getFTDetails method
     * override this method for handling normal response from getFTDetails operation
     */
    public void receiveResultgetFTDetails(
        org.tempuri.GetFTDetailsResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from getFTDetails operation
     */
    public void receiveErrorgetFTDetails(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for fundTransfer method
     * override this method for handling normal response from fundTransfer operation
     */
    public void receiveResultfundTransfer(
        org.tempuri.FundTransferResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from fundTransfer operation
     */
    public void receiveErrorfundTransfer(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for getHoldRefDetails method
     * override this method for handling normal response from getHoldRefDetails operation
     */
    public void receiveResultgetHoldRefDetails(
        org.tempuri.GetHoldRefDetailsResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from getHoldRefDetails operation
     */
    public void receiveErrorgetHoldRefDetails(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for updateFT method
     * override this method for handling normal response from updateFT operation
     */
    public void receiveResultupdateFT(
        org.tempuri.UpdateFTResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from updateFT operation
     */
    public void receiveErrorupdateFT(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for otfundTransfer method
     * override this method for handling normal response from otfundTransfer operation
     */
    public void receiveResultotfundTransfer(
        org.tempuri.OtfundTransferResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from otfundTransfer operation
     */
    public void receiveErrorotfundTransfer(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for getAdviceDetails method
     * override this method for handling normal response from getAdviceDetails operation
     */
    public void receiveResultgetAdviceDetails(
        org.tempuri.GetAdviceDetailsResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from getAdviceDetails operation
     */
    public void receiveErrorgetAdviceDetails(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for getFromMQ method
     * override this method for handling normal response from getFromMQ operation
     */
    public void receiveResultgetFromMQ(
        org.tempuri.GetFromMQResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from getFromMQ operation
     */
    public void receiveErrorgetFromMQ(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for getHoldList method
     * override this method for handling normal response from getHoldList operation
     */
    public void receiveResultgetHoldList(
        org.tempuri.GetHoldListResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from getHoldList operation
     */
    public void receiveErrorgetHoldList(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for holdAccountMQ method
     * override this method for handling normal response from holdAccountMQ operation
     */
    public void receiveResultholdAccountMQ(
        org.tempuri.HoldAccountMQResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from holdAccountMQ operation
     */
    public void receiveErrorholdAccountMQ(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for addMonitorFees method
     * override this method for handling normal response from addMonitorFees operation
     */
    public void receiveResultaddMonitorFees(
        org.tempuri.AddMonitorFeesResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from addMonitorFees operation
     */
    public void receiveErroraddMonitorFees(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for getFTFullDetails method
     * override this method for handling normal response from getFTFullDetails operation
     */
    public void receiveResultgetFTFullDetails(
        org.tempuri.GetFTFullDetailsResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from getFTFullDetails operation
     */
    public void receiveErrorgetFTFullDetails(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for holdAccount method
     * override this method for handling normal response from holdAccount operation
     */
    public void receiveResultholdAccount(
        org.tempuri.HoldAccountResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from holdAccount operation
     */
    public void receiveErrorholdAccount(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for amendfundTransfer method
     * override this method for handling normal response from amendfundTransfer operation
     */
    public void receiveResultamendfundTransfer(
        org.tempuri.AmendfundTransferResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from amendfundTransfer operation
     */
    public void receiveErroramendfundTransfer(java.lang.Exception e) {
    }
}
