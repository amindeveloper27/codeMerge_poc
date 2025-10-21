/**
 * ESB_CardsFulfilmentCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.cardfulfilment;


/**
 *  ESB_CardsFulfilmentCallbackHandler Callback class, Users can extend this class and implement
 *  their own receiveResult and receiveError methods.
 */
public abstract class ESB_CardsFulfilmentCallbackHandler {
    protected Object clientData;

    /**
     * User can pass in any object that needs to be accessed once the NonBlocking
     * Web service call is finished and appropriate method of this CallBack is called.
     * @param clientData Object mechanism by which the user can pass in user data
     * that will be avilable at the time this callback is called.
     */
    public ESB_CardsFulfilmentCallbackHandler(Object clientData) {
        this.clientData = clientData;
    }

    /**
     * Please use this constructor if you don't want to set any clientData
     */
    public ESB_CardsFulfilmentCallbackHandler() {
        this.clientData = null;
    }

    /**
     * Get the client data
     */
    public Object getClientData() {
        return clientData;
    }

    /**
     * auto generated Axis2 call back method for configurecardcredentials method
     * override this method for handling normal response from configurecardcredentials operation
     */
    public void receiveResultconfigurecardcredentials(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from configurecardcredentials operation
     */
    public void receiveErrorconfigurecardcredentials(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for cardsfulfilment method
     * override this method for handling normal response from cardsfulfilment operation
     */
    public void receiveResultcardsfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from cardsfulfilment operation
     */
    public void receiveErrorcardsfulfilment(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for updatecardfulfilment method
     * override this method for handling normal response from updatecardfulfilment operation
     */
    public void receiveResultupdatecardfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from updatecardfulfilment operation
     */
    public void receiveErrorupdatecardfulfilment(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for retrievecardsactivitylogfulfilment method
     * override this method for handling normal response from retrievecardsactivitylogfulfilment operation
     */
    public void receiveResultretrievecardsactivitylogfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from retrievecardsactivitylogfulfilment operation
     */
    public void receiveErrorretrievecardsactivitylogfulfilment(
        java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for initiatecreditcardprogram method
     * override this method for handling normal response from initiatecreditcardprogram operation
     */
    public void receiveResultinitiatecreditcardprogram(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from initiatecreditcardprogram operation
     */
    public void receiveErrorinitiatecreditcardprogram(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for initiatecardfulfillment method
     * override this method for handling normal response from initiatecardfulfillment operation
     */
    public void receiveResultinitiatecardfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from initiatecardfulfillment operation
     */
    public void receiveErrorinitiatecardfulfillment(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for retrievecreditcardprogram method
     * override this method for handling normal response from retrievecreditcardprogram operation
     */
    public void receiveResultretrievecreditcardprogram(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from retrievecreditcardprogram operation
     */
    public void receiveErrorretrievecreditcardprogram(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for executecardfulfillment method
     * override this method for handling normal response from executecardfulfillment operation
     */
    public void receiveResultexecutecardfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from executecardfulfillment operation
     */
    public void receiveErrorexecutecardfulfillment(java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for terminatecardaccountfulfillment method
     * override this method for handling normal response from terminatecardaccountfulfillment operation
     */
    public void receiveResultterminatecardaccountfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from terminatecardaccountfulfillment operation
     */
    public void receiveErrorterminatecardaccountfulfillment(
        java.lang.Exception e) {
    }
}
