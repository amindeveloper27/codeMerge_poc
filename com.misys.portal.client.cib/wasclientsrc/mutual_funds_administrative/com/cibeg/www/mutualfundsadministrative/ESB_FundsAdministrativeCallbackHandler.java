/**
 * ESB_FundsAdministrativeCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.mutualfundsadministrative;


/**
 *  ESB_FundsAdministrativeCallbackHandler Callback class, Users can extend this class and implement
 *  their own receiveResult and receiveError methods.
 */
public abstract class ESB_FundsAdministrativeCallbackHandler {
    protected Object clientData;

    /**
     * User can pass in any object that needs to be accessed once the NonBlocking
     * Web service call is finished and appropriate method of this CallBack is called.
     * @param clientData Object mechanism by which the user can pass in user data
     * that will be avilable at the time this callback is called.
     */
    public ESB_FundsAdministrativeCallbackHandler(Object clientData) {
        this.clientData = clientData;
    }

    /**
     * Please use this constructor if you don't want to set any clientData
     */
    public ESB_FundsAdministrativeCallbackHandler() {
        this.clientData = null;
    }

    /**
     * Get the client data
     */
    public Object getClientData() {
        return clientData;
    }

    /**
     * auto generated Axis2 call back method for retrievemutualfundnavadministrative method
     * override this method for handling normal response from retrievemutualfundnavadministrative operation
     */
    public void receiveResultretrievemutualfundnavadministrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from retrievemutualfundnavadministrative operation
     */
    public void receiveErrorretrievemutualfundnavadministrative(
        java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for checkmutualfundregisterationstatusadminstrative method
     * override this method for handling normal response from checkmutualfundregisterationstatusadminstrative operation
     */
    public void receiveResultcheckmutualfundregisterationstatusadminstrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from checkmutualfundregisterationstatusadminstrative operation
     */
    public void receiveErrorcheckmutualfundregisterationstatusadminstrative(
        java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for retrievemutualfunddetailsadministrative method
     * override this method for handling normal response from retrievemutualfunddetailsadministrative operation
     */
    public void receiveResultretrievemutualfunddetailsadministrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from retrievemutualfunddetailsadministrative operation
     */
    public void receiveErrorretrievemutualfunddetailsadministrative(
        java.lang.Exception e) {
    }

    /**
     * auto generated Axis2 call back method for validatemutualfundworkingdayadminstrative method
     * override this method for handling normal response from validatemutualfundworkingdayadminstrative operation
     */
    public void receiveResultvalidatemutualfundworkingdayadminstrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument result) {
    }

    /**
     * auto generated Axis2 Error handler
     * override this method for handling error response from validatemutualfundworkingdayadminstrative operation
     */
    public void receiveErrorvalidatemutualfundworkingdayadminstrative(
        java.lang.Exception e) {
    }
}
