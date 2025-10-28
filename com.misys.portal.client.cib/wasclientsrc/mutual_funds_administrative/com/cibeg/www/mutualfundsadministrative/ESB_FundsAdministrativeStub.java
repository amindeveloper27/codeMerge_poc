/**
 * ESB_FundsAdministrativeStub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.mutualfundsadministrative;


/*
 *  ESB_FundsAdministrativeStub java implementation
 */
public class ESB_FundsAdministrativeStub extends org.apache.axis2.client.Stub {
    private static int counter = 0;
    protected org.apache.axis2.description.AxisOperation[] _operations;

    //hashmaps to keep the fault mapping
    private java.util.HashMap faultExceptionNameMap = new java.util.HashMap();
    private java.util.HashMap faultExceptionClassNameMap = new java.util.HashMap();
    private java.util.HashMap faultMessageMap = new java.util.HashMap();
    private javax.xml.namespace.QName[] opNameArray = null;

    //http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative
    private final org.apache.xmlbeans.XmlOptions _xmlOptions;

    {
        _xmlOptions = new org.apache.xmlbeans.XmlOptions();
        _xmlOptions.setSaveNoXmlDecl();
        _xmlOptions.setSaveAggressiveNamespaces();
        _xmlOptions.setSaveNamespacesFirst();
    }

    /**
     *Constructor that takes in a configContext
     */
    public ESB_FundsAdministrativeStub(
        org.apache.axis2.context.ConfigurationContext configurationContext,
        java.lang.String targetEndpoint) throws org.apache.axis2.AxisFault {
        this(configurationContext, targetEndpoint, false);
    }

    /**
     * Constructor that takes in a configContext  and useseperate listner
     */
    public ESB_FundsAdministrativeStub(
        org.apache.axis2.context.ConfigurationContext configurationContext,
        java.lang.String targetEndpoint, boolean useSeparateListener)
        throws org.apache.axis2.AxisFault {
        //To populate AxisService
        populateAxisService();
        populateFaults();

        _serviceClient = new org.apache.axis2.client.ServiceClient(configurationContext,
                _service);

        _serviceClient.getOptions()
                      .setTo(new org.apache.axis2.addressing.EndpointReference(
                targetEndpoint));
        _serviceClient.getOptions().setUseSeparateListener(useSeparateListener);
    }

    /**
     * Default Constructor
     */
    public ESB_FundsAdministrativeStub(
        org.apache.axis2.context.ConfigurationContext configurationContext)
        throws org.apache.axis2.AxisFault {
        this(configurationContext,
            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative");
    }

    /**
     * Default Constructor
     */
    public ESB_FundsAdministrativeStub() throws org.apache.axis2.AxisFault {
        this("http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative");
    }

    /**
     * Constructor taking the target endpoint
     */
    public ESB_FundsAdministrativeStub(java.lang.String targetEndpoint)
        throws org.apache.axis2.AxisFault {
        this(null, targetEndpoint);
    }

    private static synchronized java.lang.String getUniqueSuffix() {
        // reset the counter if it is greater than 99999
        if (counter > 99999) {
            counter = 0;
        }

        counter = counter + 1;

        return java.lang.Long.toString(java.lang.System.currentTimeMillis()) +
        "_" + counter;
    }

    private void populateAxisService() throws org.apache.axis2.AxisFault {
        //creating the Service with a unique name
        _service = new org.apache.axis2.description.AxisService(
                "ESB_FundsAdministrative" + getUniqueSuffix());
        addAnonymousOperations();

        //creating the operations
        org.apache.axis2.description.AxisOperation __operation;

        _operations = new org.apache.axis2.description.AxisOperation[4];

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                "retrievemutualfundnavadministrative"));
        _service.addOperation(__operation);

        _operations[0] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                "checkmutualfundregisterationstatusadminstrative"));
        _service.addOperation(__operation);

        _operations[1] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                "retrievemutualfunddetailsadministrative"));
        _service.addOperation(__operation);

        _operations[2] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                "validatemutualfundworkingdayadminstrative"));
        _service.addOperation(__operation);

        _operations[3] = __operation;
    }

    //populates the faults
    private void populateFaults() {
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#retrievemutualfundnavadministrative
     * @param retrieveMutualFundNavAdministrativeRequest3
     * @param msgHdr4
     */
    public com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument retrievemutualfundnavadministrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument retrieveMutualFundNavAdministrativeRequest3,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr4)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[0].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/retrievemutualfundnavadministrative");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    retrieveMutualFundNavAdministrativeRequest3,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "retrievemutualfundnavadministrative")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                        "RetrieveMutualFundNavAdministrativeRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr4 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr4 = toOM(msgHdr4,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                                "retrievemutualfundnavadministrative")));
                addHeader(omElementmsgHdr4, env);
            }

            //adding SOAP soap_headers
            _serviceClient.addHeadersToEnvelope(env);
            // set the message context with that soap envelope
            _messageContext.setEnvelope(env);

            // add the message contxt to the operation client
            _operationClient.addMessageContext(_messageContext);

            //execute the operation client
            _operationClient.execute(true);

            org.apache.axis2.context.MessageContext _returnMessageContext = _operationClient.getMessageContext(org.apache.axis2.wsdl.WSDLConstants.MESSAGE_LABEL_IN_VALUE);
            org.apache.axiom.soap.SOAPEnvelope _returnEnv = _returnMessageContext.getEnvelope();

            java.lang.Object object = fromOM(_returnEnv.getBody()
                                                       .getFirstElement(),
                    com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(),
                                "retrievemutualfundnavadministrative"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievemutualfundnavadministrative"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievemutualfundnavadministrative"));
                        java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                        java.lang.Object messageObject = fromOM(faultElt,
                                messageClass);
                        java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                new java.lang.Class[] { messageClass });
                        m.invoke(ex, new java.lang.Object[] { messageObject });

                        throw new java.rmi.RemoteException(ex.getMessage(), ex);
                    } catch (java.lang.ClassCastException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.ClassNotFoundException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.NoSuchMethodException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.reflect.InvocationTargetException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.IllegalAccessException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.InstantiationException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }
                } else {
                    throw f;
                }
            } else {
                throw f;
            }
        } finally {
            if (_messageContext.getTransportOut() != null) {
                _messageContext.getTransportOut().getSender()
                               .cleanup(_messageContext);
            }
        }
    }

    /**
     * Auto generated method signature for Asynchronous Invocations
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#startretrievemutualfundnavadministrative
     * @param retrieveMutualFundNavAdministrativeRequest3
     * @param msgHdr4
     */
    public void startretrievemutualfundnavadministrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument retrieveMutualFundNavAdministrativeRequest3,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr4,
        final com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrativeCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[0].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/retrievemutualfundnavadministrative");
        _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

        addPropertyToOperationClient(_operationClient,
            org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
            "&");

        // create SOAP envelope with that payload
        org.apache.axiom.soap.SOAPEnvelope env = null;
        final org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        //Style is Doc.
        env = toEnvelope(getFactory(_operationClient.getOptions()
                                                    .getSoapVersionURI()),
                retrieveMutualFundNavAdministrativeRequest3,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                        "retrievemutualfundnavadministrative")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                    "RetrieveMutualFundNavAdministrativeRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr4 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr4 = toOM(msgHdr4,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "retrievemutualfundnavadministrative")));
            addHeader(omElementmsgHdr4, env);
        }

        // adding SOAP soap_headers
        _serviceClient.addHeadersToEnvelope(env);
        // create message context with that soap envelope
        _messageContext.setEnvelope(env);

        // add the message context to the operation client
        _operationClient.addMessageContext(_messageContext);

        _operationClient.setCallback(new org.apache.axis2.client.async.AxisCallback() {
                public void onMessage(
                    org.apache.axis2.context.MessageContext resultContext) {
                    try {
                        org.apache.axiom.soap.SOAPEnvelope resultEnv = resultContext.getEnvelope();

                        java.lang.Object object = fromOM(resultEnv.getBody()
                                                                  .getFirstElement(),
                                com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument.class);
                        callback.receiveResultretrievemutualfundnavadministrative((com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorretrievemutualfundnavadministrative(e);
                    }
                }

                public void onError(java.lang.Exception error) {
                    if (error instanceof org.apache.axis2.AxisFault) {
                        org.apache.axis2.AxisFault f = (org.apache.axis2.AxisFault) error;
                        org.apache.axiom.om.OMElement faultElt = f.getDetail();

                        if (faultElt != null) {
                            if (faultExceptionNameMap.containsKey(
                                        new org.apache.axis2.client.FaultMapKey(
                                            faultElt.getQName(),
                                            "retrievemutualfundnavadministrative"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievemutualfundnavadministrative"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievemutualfundnavadministrative"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorretrievemutualfundnavadministrative(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfundnavadministrative(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfundnavadministrative(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfundnavadministrative(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfundnavadministrative(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfundnavadministrative(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfundnavadministrative(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfundnavadministrative(f);
                                }
                            } else {
                                callback.receiveErrorretrievemutualfundnavadministrative(f);
                            }
                        } else {
                            callback.receiveErrorretrievemutualfundnavadministrative(f);
                        }
                    } else {
                        callback.receiveErrorretrievemutualfundnavadministrative(error);
                    }
                }

                public void onFault(
                    org.apache.axis2.context.MessageContext faultContext) {
                    org.apache.axis2.AxisFault fault = org.apache.axis2.util.Utils.getInboundFaultFromMessageContext(faultContext);
                    onError(fault);
                }

                public void onComplete() {
                    try {
                        _messageContext.getTransportOut().getSender()
                                       .cleanup(_messageContext);
                    } catch (org.apache.axis2.AxisFault axisFault) {
                        callback.receiveErrorretrievemutualfundnavadministrative(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[0].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[0].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#checkmutualfundregisterationstatusadminstrative
     * @param checkMutualFundRegisterationStatusAdministrativeRequest6
     * @param msgHdr7
     */
    public com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument checkmutualfundregisterationstatusadminstrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument checkMutualFundRegisterationStatusAdministrativeRequest6,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr7)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[1].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/checkmutualfundregisterationstatus");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    checkMutualFundRegisterationStatusAdministrativeRequest6,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "checkmutualfundregisterationstatusadminstrative")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                        "CheckMutualFundRegisterationStatusAdministrativeRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr7 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr7 = toOM(msgHdr7,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                                "checkmutualfundregisterationstatusadminstrative")));
                addHeader(omElementmsgHdr7, env);
            }

            //adding SOAP soap_headers
            _serviceClient.addHeadersToEnvelope(env);
            // set the message context with that soap envelope
            _messageContext.setEnvelope(env);

            // add the message contxt to the operation client
            _operationClient.addMessageContext(_messageContext);

            //execute the operation client
            _operationClient.execute(true);

            org.apache.axis2.context.MessageContext _returnMessageContext = _operationClient.getMessageContext(org.apache.axis2.wsdl.WSDLConstants.MESSAGE_LABEL_IN_VALUE);
            org.apache.axiom.soap.SOAPEnvelope _returnEnv = _returnMessageContext.getEnvelope();

            java.lang.Object object = fromOM(_returnEnv.getBody()
                                                       .getFirstElement(),
                    com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(),
                                "checkmutualfundregisterationstatusadminstrative"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "checkmutualfundregisterationstatusadminstrative"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "checkmutualfundregisterationstatusadminstrative"));
                        java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                        java.lang.Object messageObject = fromOM(faultElt,
                                messageClass);
                        java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                new java.lang.Class[] { messageClass });
                        m.invoke(ex, new java.lang.Object[] { messageObject });

                        throw new java.rmi.RemoteException(ex.getMessage(), ex);
                    } catch (java.lang.ClassCastException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.ClassNotFoundException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.NoSuchMethodException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.reflect.InvocationTargetException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.IllegalAccessException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.InstantiationException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }
                } else {
                    throw f;
                }
            } else {
                throw f;
            }
        } finally {
            if (_messageContext.getTransportOut() != null) {
                _messageContext.getTransportOut().getSender()
                               .cleanup(_messageContext);
            }
        }
    }

    /**
     * Auto generated method signature for Asynchronous Invocations
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#startcheckmutualfundregisterationstatusadminstrative
     * @param checkMutualFundRegisterationStatusAdministrativeRequest6
     * @param msgHdr7
     */
    public void startcheckmutualfundregisterationstatusadminstrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument checkMutualFundRegisterationStatusAdministrativeRequest6,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr7,
        final com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrativeCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[1].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/checkmutualfundregisterationstatus");
        _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

        addPropertyToOperationClient(_operationClient,
            org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
            "&");

        // create SOAP envelope with that payload
        org.apache.axiom.soap.SOAPEnvelope env = null;
        final org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        //Style is Doc.
        env = toEnvelope(getFactory(_operationClient.getOptions()
                                                    .getSoapVersionURI()),
                checkMutualFundRegisterationStatusAdministrativeRequest6,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                        "checkmutualfundregisterationstatusadminstrative")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                    "CheckMutualFundRegisterationStatusAdministrativeRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr7 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr7 = toOM(msgHdr7,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "checkmutualfundregisterationstatusadminstrative")));
            addHeader(omElementmsgHdr7, env);
        }

        // adding SOAP soap_headers
        _serviceClient.addHeadersToEnvelope(env);
        // create message context with that soap envelope
        _messageContext.setEnvelope(env);

        // add the message context to the operation client
        _operationClient.addMessageContext(_messageContext);

        _operationClient.setCallback(new org.apache.axis2.client.async.AxisCallback() {
                public void onMessage(
                    org.apache.axis2.context.MessageContext resultContext) {
                    try {
                        org.apache.axiom.soap.SOAPEnvelope resultEnv = resultContext.getEnvelope();

                        java.lang.Object object = fromOM(resultEnv.getBody()
                                                                  .getFirstElement(),
                                com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument.class);
                        callback.receiveResultcheckmutualfundregisterationstatusadminstrative((com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(e);
                    }
                }

                public void onError(java.lang.Exception error) {
                    if (error instanceof org.apache.axis2.AxisFault) {
                        org.apache.axis2.AxisFault f = (org.apache.axis2.AxisFault) error;
                        org.apache.axiom.om.OMElement faultElt = f.getDetail();

                        if (faultElt != null) {
                            if (faultExceptionNameMap.containsKey(
                                        new org.apache.axis2.client.FaultMapKey(
                                            faultElt.getQName(),
                                            "checkmutualfundregisterationstatusadminstrative"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "checkmutualfundregisterationstatusadminstrative"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "checkmutualfundregisterationstatusadminstrative"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                                }
                            } else {
                                callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                            }
                        } else {
                            callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(f);
                        }
                    } else {
                        callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(error);
                    }
                }

                public void onFault(
                    org.apache.axis2.context.MessageContext faultContext) {
                    org.apache.axis2.AxisFault fault = org.apache.axis2.util.Utils.getInboundFaultFromMessageContext(faultContext);
                    onError(fault);
                }

                public void onComplete() {
                    try {
                        _messageContext.getTransportOut().getSender()
                                       .cleanup(_messageContext);
                    } catch (org.apache.axis2.AxisFault axisFault) {
                        callback.receiveErrorcheckmutualfundregisterationstatusadminstrative(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[1].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[1].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#retrievemutualfunddetailsadministrative
     * @param retrieveMutualFundDetailsAdministrativeRequest9
     * @param msgHdr10
     */
    public com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument retrievemutualfunddetailsadministrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument retrieveMutualFundDetailsAdministrativeRequest9,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr10)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[2].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/retrievemutualfunddetailsadministrative");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    retrieveMutualFundDetailsAdministrativeRequest9,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "retrievemutualfunddetailsadministrative")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                        "RetrieveMutualFundDetailsAdministrativeRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr10 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr10 = toOM(msgHdr10,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                                "retrievemutualfunddetailsadministrative")));
                addHeader(omElementmsgHdr10, env);
            }

            //adding SOAP soap_headers
            _serviceClient.addHeadersToEnvelope(env);
            // set the message context with that soap envelope
            _messageContext.setEnvelope(env);

            // add the message contxt to the operation client
            _operationClient.addMessageContext(_messageContext);

            //execute the operation client
            _operationClient.execute(true);

            org.apache.axis2.context.MessageContext _returnMessageContext = _operationClient.getMessageContext(org.apache.axis2.wsdl.WSDLConstants.MESSAGE_LABEL_IN_VALUE);
            org.apache.axiom.soap.SOAPEnvelope _returnEnv = _returnMessageContext.getEnvelope();

            java.lang.Object object = fromOM(_returnEnv.getBody()
                                                       .getFirstElement(),
                    com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(),
                                "retrievemutualfunddetailsadministrative"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievemutualfunddetailsadministrative"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievemutualfunddetailsadministrative"));
                        java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                        java.lang.Object messageObject = fromOM(faultElt,
                                messageClass);
                        java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                new java.lang.Class[] { messageClass });
                        m.invoke(ex, new java.lang.Object[] { messageObject });

                        throw new java.rmi.RemoteException(ex.getMessage(), ex);
                    } catch (java.lang.ClassCastException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.ClassNotFoundException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.NoSuchMethodException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.reflect.InvocationTargetException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.IllegalAccessException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.InstantiationException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }
                } else {
                    throw f;
                }
            } else {
                throw f;
            }
        } finally {
            if (_messageContext.getTransportOut() != null) {
                _messageContext.getTransportOut().getSender()
                               .cleanup(_messageContext);
            }
        }
    }

    /**
     * Auto generated method signature for Asynchronous Invocations
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#startretrievemutualfunddetailsadministrative
     * @param retrieveMutualFundDetailsAdministrativeRequest9
     * @param msgHdr10
     */
    public void startretrievemutualfunddetailsadministrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument retrieveMutualFundDetailsAdministrativeRequest9,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr10,
        final com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrativeCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[2].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/retrievemutualfunddetailsadministrative");
        _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

        addPropertyToOperationClient(_operationClient,
            org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
            "&");

        // create SOAP envelope with that payload
        org.apache.axiom.soap.SOAPEnvelope env = null;
        final org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        //Style is Doc.
        env = toEnvelope(getFactory(_operationClient.getOptions()
                                                    .getSoapVersionURI()),
                retrieveMutualFundDetailsAdministrativeRequest9,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                        "retrievemutualfunddetailsadministrative")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                    "RetrieveMutualFundDetailsAdministrativeRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr10 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr10 = toOM(msgHdr10,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "retrievemutualfunddetailsadministrative")));
            addHeader(omElementmsgHdr10, env);
        }

        // adding SOAP soap_headers
        _serviceClient.addHeadersToEnvelope(env);
        // create message context with that soap envelope
        _messageContext.setEnvelope(env);

        // add the message context to the operation client
        _operationClient.addMessageContext(_messageContext);

        _operationClient.setCallback(new org.apache.axis2.client.async.AxisCallback() {
                public void onMessage(
                    org.apache.axis2.context.MessageContext resultContext) {
                    try {
                        org.apache.axiom.soap.SOAPEnvelope resultEnv = resultContext.getEnvelope();

                        java.lang.Object object = fromOM(resultEnv.getBody()
                                                                  .getFirstElement(),
                                com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument.class);
                        callback.receiveResultretrievemutualfunddetailsadministrative((com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorretrievemutualfunddetailsadministrative(e);
                    }
                }

                public void onError(java.lang.Exception error) {
                    if (error instanceof org.apache.axis2.AxisFault) {
                        org.apache.axis2.AxisFault f = (org.apache.axis2.AxisFault) error;
                        org.apache.axiom.om.OMElement faultElt = f.getDetail();

                        if (faultElt != null) {
                            if (faultExceptionNameMap.containsKey(
                                        new org.apache.axis2.client.FaultMapKey(
                                            faultElt.getQName(),
                                            "retrievemutualfunddetailsadministrative"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievemutualfunddetailsadministrative"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievemutualfunddetailsadministrative"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorretrievemutualfunddetailsadministrative(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                                }
                            } else {
                                callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                            }
                        } else {
                            callback.receiveErrorretrievemutualfunddetailsadministrative(f);
                        }
                    } else {
                        callback.receiveErrorretrievemutualfunddetailsadministrative(error);
                    }
                }

                public void onFault(
                    org.apache.axis2.context.MessageContext faultContext) {
                    org.apache.axis2.AxisFault fault = org.apache.axis2.util.Utils.getInboundFaultFromMessageContext(faultContext);
                    onError(fault);
                }

                public void onComplete() {
                    try {
                        _messageContext.getTransportOut().getSender()
                                       .cleanup(_messageContext);
                    } catch (org.apache.axis2.AxisFault axisFault) {
                        callback.receiveErrorretrievemutualfunddetailsadministrative(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[2].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[2].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#validatemutualfundworkingdayadminstrative
     * @param validateMutualFundWorkingDayAdministrativeRequest12
     * @param msgHdr13
     */
    public com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument validatemutualfundworkingdayadminstrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument validateMutualFundWorkingDayAdministrativeRequest12,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr13)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[3].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/validatemutualfundworkingdayadminstrative");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    validateMutualFundWorkingDayAdministrativeRequest12,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "validatemutualfundworkingdayadminstrative")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                        "ValidateMutualFundWorkingDayAdministrativeRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr13 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr13 = toOM(msgHdr13,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                                "validatemutualfundworkingdayadminstrative")));
                addHeader(omElementmsgHdr13, env);
            }

            //adding SOAP soap_headers
            _serviceClient.addHeadersToEnvelope(env);
            // set the message context with that soap envelope
            _messageContext.setEnvelope(env);

            // add the message contxt to the operation client
            _operationClient.addMessageContext(_messageContext);
env.getHeader();
            //execute the operation client
            _operationClient.execute(true);

            org.apache.axis2.context.MessageContext _returnMessageContext = _operationClient.getMessageContext(org.apache.axis2.wsdl.WSDLConstants.MESSAGE_LABEL_IN_VALUE);
            org.apache.axiom.soap.SOAPEnvelope _returnEnv = _returnMessageContext.getEnvelope();

            java.lang.Object object = fromOM(_returnEnv.getBody()
                                                       .getFirstElement(),
                    com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(),
                                "validatemutualfundworkingdayadminstrative"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "validatemutualfundworkingdayadminstrative"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "validatemutualfundworkingdayadminstrative"));
                        java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                        java.lang.Object messageObject = fromOM(faultElt,
                                messageClass);
                        java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                new java.lang.Class[] { messageClass });
                        m.invoke(ex, new java.lang.Object[] { messageObject });

                        throw new java.rmi.RemoteException(ex.getMessage(), ex);
                    } catch (java.lang.ClassCastException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.ClassNotFoundException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.NoSuchMethodException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.reflect.InvocationTargetException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.IllegalAccessException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.InstantiationException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }
                } else {
                    throw f;
                }
            } else {
                throw f;
            }
        } finally {
            if (_messageContext.getTransportOut() != null) {
                _messageContext.getTransportOut().getSender()
                               .cleanup(_messageContext);
            }
        }
    }

    /**
     * Auto generated method signature for Asynchronous Invocations
     *
     * @see com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrative#startvalidatemutualfundworkingdayadminstrative
     * @param validateMutualFundWorkingDayAdministrativeRequest12
     * @param msgHdr13
     */
    public void startvalidatemutualfundworkingdayadminstrative(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument validateMutualFundWorkingDayAdministrativeRequest12,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr13,
        final com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrativeCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[3].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v5.0/funds/validatemutualfundworkingdayadminstrative");
        _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

        addPropertyToOperationClient(_operationClient,
            org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
            "&");

        // create SOAP envelope with that payload
        org.apache.axiom.soap.SOAPEnvelope env = null;
        final org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        //Style is Doc.
        env = toEnvelope(getFactory(_operationClient.getOptions()
                                                    .getSoapVersionURI()),
                validateMutualFundWorkingDayAdministrativeRequest12,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                        "validatemutualfundworkingdayadminstrative")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative",
                    "ValidateMutualFundWorkingDayAdministrativeRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr13 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr13 = toOM(msgHdr13,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v5.0/fundsadministrative/",
                            "validatemutualfundworkingdayadminstrative")));
            addHeader(omElementmsgHdr13, env);
        }

        // adding SOAP soap_headers
        _serviceClient.addHeadersToEnvelope(env);
        // create message context with that soap envelope
        _messageContext.setEnvelope(env);

        // add the message context to the operation client
        _operationClient.addMessageContext(_messageContext);

        _operationClient.setCallback(new org.apache.axis2.client.async.AxisCallback() {
                public void onMessage(
                    org.apache.axis2.context.MessageContext resultContext) {
                    try {
                        org.apache.axiom.soap.SOAPEnvelope resultEnv = resultContext.getEnvelope();

                        java.lang.Object object = fromOM(resultEnv.getBody()
                                                                  .getFirstElement(),
                                com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument.class);
                        callback.receiveResultvalidatemutualfundworkingdayadminstrative((com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorvalidatemutualfundworkingdayadminstrative(e);
                    }
                }

                public void onError(java.lang.Exception error) {
                    if (error instanceof org.apache.axis2.AxisFault) {
                        org.apache.axis2.AxisFault f = (org.apache.axis2.AxisFault) error;
                        org.apache.axiom.om.OMElement faultElt = f.getDetail();

                        if (faultElt != null) {
                            if (faultExceptionNameMap.containsKey(
                                        new org.apache.axis2.client.FaultMapKey(
                                            faultElt.getQName(),
                                            "validatemutualfundworkingdayadminstrative"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "validatemutualfundworkingdayadminstrative"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "validatemutualfundworkingdayadminstrative"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                                }
                            } else {
                                callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                            }
                        } else {
                            callback.receiveErrorvalidatemutualfundworkingdayadminstrative(f);
                        }
                    } else {
                        callback.receiveErrorvalidatemutualfundworkingdayadminstrative(error);
                    }
                }

                public void onFault(
                    org.apache.axis2.context.MessageContext faultContext) {
                    org.apache.axis2.AxisFault fault = org.apache.axis2.util.Utils.getInboundFaultFromMessageContext(faultContext);
                    onError(fault);
                }

                public void onComplete() {
                    try {
                        _messageContext.getTransportOut().getSender()
                                       .cleanup(_messageContext);
                    } catch (org.apache.axis2.AxisFault axisFault) {
                        callback.receiveErrorvalidatemutualfundworkingdayadminstrative(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[3].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[3].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    private boolean optimizeContent(javax.xml.namespace.QName opName) {
        if (opNameArray == null) {
            return false;
        }

        for (int i = 0; i < opNameArray.length; i++) {
            if (opName.equals(opNameArray[i])) {
                return true;
            }
        }

        return false;
    }

    /**
     * Get the {@link org.apache.xmlbeans.XmlOptions} object that the stub uses when
     * serializing objects to XML.
     *
     * @return the options used for serialization
     */
    public org.apache.xmlbeans.XmlOptions _getXmlOptions() {
        return _xmlOptions;
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.om.OMElement toOM(
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument param)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.om.OMXMLParserWrapper builder = org.apache.axiom.om.OMXMLBuilderFactory.createOMBuilder(new javax.xml.transform.sax.SAXSource(
                    new org.apache.axis2.xmlbeans.XmlBeansXMLReader(param,
                        _xmlOptions), new org.xml.sax.InputSource()));

        try {
            return builder.getDocumentElement(true);
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }
    }

    private org.apache.axiom.soap.SOAPEnvelope toEnvelope(
        org.apache.axiom.soap.SOAPFactory factory,
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument param,
        boolean optimizeContent, javax.xml.namespace.QName elementQName)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.soap.SOAPEnvelope envelope = factory.getDefaultEnvelope();

        if (param != null) {
            envelope.getBody().addChild(toOM(param, optimizeContent));
        }

        return envelope;
    }

    private org.apache.axiom.soap.SOAPEnvelope toEnvelope(
        org.apache.axiom.soap.SOAPFactory factory,
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument param,
        boolean optimizeContent, javax.xml.namespace.QName elementQName)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.soap.SOAPEnvelope envelope = factory.getDefaultEnvelope();

        if (param != null) {
            envelope.getBody().addChild(toOM(param, optimizeContent));
        }

        return envelope;
    }

    private org.apache.axiom.soap.SOAPEnvelope toEnvelope(
        org.apache.axiom.soap.SOAPFactory factory,
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument param,
        boolean optimizeContent, javax.xml.namespace.QName elementQName)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.soap.SOAPEnvelope envelope = factory.getDefaultEnvelope();

        if (param != null) {
            envelope.getBody().addChild(toOM(param, optimizeContent));
        }

        return envelope;
    }

    private org.apache.axiom.soap.SOAPEnvelope toEnvelope(
        org.apache.axiom.soap.SOAPFactory factory,
        com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument param,
        boolean optimizeContent, javax.xml.namespace.QName elementQName)
        throws org.apache.axis2.AxisFault {
        org.apache.axiom.soap.SOAPEnvelope envelope = factory.getDefaultEnvelope();

        if (param != null) {
            envelope.getBody().addChild(toOM(param, optimizeContent));
        }

        return envelope;
    }

    /**
     *  get the default envelope
     */
    private org.apache.axiom.soap.SOAPEnvelope toEnvelope(
        org.apache.axiom.soap.SOAPFactory factory) {
        return factory.getDefaultEnvelope();
    }

    public org.apache.xmlbeans.XmlObject fromOM(
        org.apache.axiom.om.OMElement param, java.lang.Class type)
        throws org.apache.axis2.AxisFault {
        try {
            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }
        } catch (java.lang.Exception e) {
            throw org.apache.axis2.AxisFault.makeFault(e);
        }

        return null;
    }
}
