/**
 * ESB_CardsFulfilmentStub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.7.9  Built on : Nov 16, 2018 (12:05:37 GMT)
 */
package com.cibeg.www.cardfulfilment;


/*
 *  ESB_CardsFulfilmentStub java implementation
 */
public class ESB_CardsFulfilmentStub extends org.apache.axis2.client.Stub {
    private static int counter = 0;
    protected org.apache.axis2.description.AxisOperation[] _operations;

    //hashmaps to keep the fault mapping
    private java.util.HashMap faultExceptionNameMap = new java.util.HashMap();
    private java.util.HashMap faultExceptionClassNameMap = new java.util.HashMap();
    private java.util.HashMap faultMessageMap = new java.util.HashMap();
    private javax.xml.namespace.QName[] opNameArray = null;

    //http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment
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
    public ESB_CardsFulfilmentStub(
        org.apache.axis2.context.ConfigurationContext configurationContext,
        java.lang.String targetEndpoint) throws org.apache.axis2.AxisFault {
        this(configurationContext, targetEndpoint, false);
    }

    /**
     * Constructor that takes in a configContext  and useseperate listner
     */
    public ESB_CardsFulfilmentStub(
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
    public ESB_CardsFulfilmentStub(
        org.apache.axis2.context.ConfigurationContext configurationContext)
        throws org.apache.axis2.AxisFault {
        this(configurationContext,
            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment");
    }

    /**
     * Default Constructor
     */
    public ESB_CardsFulfilmentStub() throws org.apache.axis2.AxisFault {
        this("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment");
    }

    /**
     * Constructor taking the target endpoint
     */
    public ESB_CardsFulfilmentStub(java.lang.String targetEndpoint)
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
                "ESB_CardsFulfilment" + getUniqueSuffix());
        addAnonymousOperations();

        //creating the operations
        org.apache.axis2.description.AxisOperation __operation;

        _operations = new org.apache.axis2.description.AxisOperation[9];

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "configurecardcredentials"));
        _service.addOperation(__operation);

        _operations[0] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "cardsfulfilment"));
        _service.addOperation(__operation);

        _operations[1] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "updatecardfulfilment"));
        _service.addOperation(__operation);

        _operations[2] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "retrievecardsactivitylogfulfilment"));
        _service.addOperation(__operation);

        _operations[3] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "initiatecreditcardprogram"));
        _service.addOperation(__operation);

        _operations[4] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "initiatecardfulfillment"));
        _service.addOperation(__operation);

        _operations[5] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "retrievecreditcardprogram"));
        _service.addOperation(__operation);

        _operations[6] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "executecardfulfillment"));
        _service.addOperation(__operation);

        _operations[7] = __operation;

        __operation = new org.apache.axis2.description.OutInAxisOperation();

        __operation.setName(new javax.xml.namespace.QName(
                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                "terminatecardaccountfulfillment"));
        _service.addOperation(__operation);

        _operations[8] = __operation;
    }

    //populates the faults
    private void populateFaults() {
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#configurecardcredentials
     * @param configureCardCredentialsRequest8
     * @param msgHdr9
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument configurecardcredentials(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument configureCardCredentialsRequest8,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr9)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[0].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/configurecardcredentials");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    configureCardCredentialsRequest8,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "configurecardcredentials")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "ConfigureCardCredentialsRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr9 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr9 = toOM(msgHdr9,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "configurecardcredentials")));
                addHeader(omElementmsgHdr9, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(), "configurecardcredentials"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "configurecardcredentials"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "configurecardcredentials"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startconfigurecardcredentials
     * @param configureCardCredentialsRequest8
     * @param msgHdr9
     */
    public void startconfigurecardcredentials(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument configureCardCredentialsRequest8,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr9,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[0].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/configurecardcredentials");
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
                configureCardCredentialsRequest8,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "configurecardcredentials")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "ConfigureCardCredentialsRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr9 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr9 = toOM(msgHdr9,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "configurecardcredentials")));
            addHeader(omElementmsgHdr9, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument.class);
                        callback.receiveResultconfigurecardcredentials((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorconfigurecardcredentials(e);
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
                                            "configurecardcredentials"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "configurecardcredentials"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "configurecardcredentials"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorconfigurecardcredentials(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorconfigurecardcredentials(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorconfigurecardcredentials(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorconfigurecardcredentials(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorconfigurecardcredentials(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorconfigurecardcredentials(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorconfigurecardcredentials(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorconfigurecardcredentials(f);
                                }
                            } else {
                                callback.receiveErrorconfigurecardcredentials(f);
                            }
                        } else {
                            callback.receiveErrorconfigurecardcredentials(f);
                        }
                    } else {
                        callback.receiveErrorconfigurecardcredentials(error);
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
                        callback.receiveErrorconfigurecardcredentials(axisFault);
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#cardsfulfilment
     * @param retrieveCardsFulfilmentRequest11
     * @param msgHdr12
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument cardsfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument retrieveCardsFulfilmentRequest11,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr12)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[1].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/retrievecardsfulfilment");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    retrieveCardsFulfilmentRequest11,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "cardsfulfilment")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "RetrieveCardsFulfilmentRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr12 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr12 = toOM(msgHdr12,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "cardsfulfilment")));
                addHeader(omElementmsgHdr12, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(), "cardsfulfilment"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(), "cardsfulfilment"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(), "cardsfulfilment"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startcardsfulfilment
     * @param retrieveCardsFulfilmentRequest11
     * @param msgHdr12
     */
    public void startcardsfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument retrieveCardsFulfilmentRequest11,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr12,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[1].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/retrievecardsfulfilment");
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
                retrieveCardsFulfilmentRequest11,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "cardsfulfilment")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "RetrieveCardsFulfilmentRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr12 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr12 = toOM(msgHdr12,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "cardsfulfilment")));
            addHeader(omElementmsgHdr12, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument.class);
                        callback.receiveResultcardsfulfilment((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorcardsfulfilment(e);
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
                                            "cardsfulfilment"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "cardsfulfilment"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "cardsfulfilment"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorcardsfulfilment(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcardsfulfilment(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcardsfulfilment(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcardsfulfilment(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcardsfulfilment(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcardsfulfilment(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcardsfulfilment(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorcardsfulfilment(f);
                                }
                            } else {
                                callback.receiveErrorcardsfulfilment(f);
                            }
                        } else {
                            callback.receiveErrorcardsfulfilment(f);
                        }
                    } else {
                        callback.receiveErrorcardsfulfilment(error);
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
                        callback.receiveErrorcardsfulfilment(axisFault);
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#updatecardfulfilment
     * @param updateCardFulfilmentRequest14
     * @param msgHdr15
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument updatecardfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument updateCardFulfilmentRequest14,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr15)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[2].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/updatecardsfulfilment");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    updateCardFulfilmentRequest14,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "updatecardfulfilment")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "UpdateCardFulfilmentRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr15 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr15 = toOM(msgHdr15,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "updatecardfulfilment")));
                addHeader(omElementmsgHdr15, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(), "updatecardfulfilment"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(), "updatecardfulfilment"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(), "updatecardfulfilment"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startupdatecardfulfilment
     * @param updateCardFulfilmentRequest14
     * @param msgHdr15
     */
    public void startupdatecardfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument updateCardFulfilmentRequest14,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr15,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[2].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/updatecardsfulfilment");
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
                updateCardFulfilmentRequest14,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "updatecardfulfilment")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "UpdateCardFulfilmentRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr15 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr15 = toOM(msgHdr15,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "updatecardfulfilment")));
            addHeader(omElementmsgHdr15, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument.class);
                        callback.receiveResultupdatecardfulfilment((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorupdatecardfulfilment(e);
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
                                            "updatecardfulfilment"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "updatecardfulfilment"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "updatecardfulfilment"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorupdatecardfulfilment(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorupdatecardfulfilment(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorupdatecardfulfilment(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorupdatecardfulfilment(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorupdatecardfulfilment(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorupdatecardfulfilment(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorupdatecardfulfilment(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorupdatecardfulfilment(f);
                                }
                            } else {
                                callback.receiveErrorupdatecardfulfilment(f);
                            }
                        } else {
                            callback.receiveErrorupdatecardfulfilment(f);
                        }
                    } else {
                        callback.receiveErrorupdatecardfulfilment(error);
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
                        callback.receiveErrorupdatecardfulfilment(axisFault);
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#retrievecardsactivitylogfulfilment
     * @param retrieveCardsActivityLogFulfilmentRequest17
     * @param msgHdr18
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument retrievecardsactivitylogfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument retrieveCardsActivityLogFulfilmentRequest17,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr18)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[3].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/retrievecardsactivitylogfulfilment");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    retrieveCardsActivityLogFulfilmentRequest17,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "retrievecardsactivitylogfulfilment")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "RetrieveCardsActivityLogFulfilmentRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr18 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr18 = toOM(msgHdr18,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "retrievecardsactivitylogfulfilment")));
                addHeader(omElementmsgHdr18, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(),
                                "retrievecardsactivitylogfulfilment"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievecardsactivitylogfulfilment"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievecardsactivitylogfulfilment"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startretrievecardsactivitylogfulfilment
     * @param retrieveCardsActivityLogFulfilmentRequest17
     * @param msgHdr18
     */
    public void startretrievecardsactivitylogfulfilment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument retrieveCardsActivityLogFulfilmentRequest17,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr18,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[3].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/retrievecardsactivitylogfulfilment");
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
                retrieveCardsActivityLogFulfilmentRequest17,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "retrievecardsactivitylogfulfilment")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "RetrieveCardsActivityLogFulfilmentRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr18 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr18 = toOM(msgHdr18,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "retrievecardsactivitylogfulfilment")));
            addHeader(omElementmsgHdr18, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument.class);
                        callback.receiveResultretrievecardsactivitylogfulfilment((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorretrievecardsactivitylogfulfilment(e);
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
                                            "retrievecardsactivitylogfulfilment"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievecardsactivitylogfulfilment"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievecardsactivitylogfulfilment"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorretrievecardsactivitylogfulfilment(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                                }
                            } else {
                                callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                            }
                        } else {
                            callback.receiveErrorretrievecardsactivitylogfulfilment(f);
                        }
                    } else {
                        callback.receiveErrorretrievecardsactivitylogfulfilment(error);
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
                        callback.receiveErrorretrievecardsactivitylogfulfilment(axisFault);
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

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#initiatecreditcardprogram
     * @param initiateCreditCardProgramTransactionRequest20
     * @param msgHdr21
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument initiatecreditcardprogram(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument initiateCreditCardProgramTransactionRequest20,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr21)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[4].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/initiatecreditcardprogramtransaction");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    initiateCreditCardProgramTransactionRequest20,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "initiatecreditcardprogram")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "InitiateCreditCardProgramTransactionRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr21 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr21 = toOM(msgHdr21,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "initiatecreditcardprogram")));
                addHeader(omElementmsgHdr21, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(), "initiatecreditcardprogram"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "initiatecreditcardprogram"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "initiatecreditcardprogram"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startinitiatecreditcardprogram
     * @param initiateCreditCardProgramTransactionRequest20
     * @param msgHdr21
     */
    public void startinitiatecreditcardprogram(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument initiateCreditCardProgramTransactionRequest20,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr21,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[4].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/initiatecreditcardprogramtransaction");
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
                initiateCreditCardProgramTransactionRequest20,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "initiatecreditcardprogram")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "InitiateCreditCardProgramTransactionRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr21 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr21 = toOM(msgHdr21,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "initiatecreditcardprogram")));
            addHeader(omElementmsgHdr21, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument.class);
                        callback.receiveResultinitiatecreditcardprogram((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorinitiatecreditcardprogram(e);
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
                                            "initiatecreditcardprogram"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "initiatecreditcardprogram"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "initiatecreditcardprogram"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorinitiatecreditcardprogram(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecreditcardprogram(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecreditcardprogram(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecreditcardprogram(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecreditcardprogram(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecreditcardprogram(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecreditcardprogram(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecreditcardprogram(f);
                                }
                            } else {
                                callback.receiveErrorinitiatecreditcardprogram(f);
                            }
                        } else {
                            callback.receiveErrorinitiatecreditcardprogram(f);
                        }
                    } else {
                        callback.receiveErrorinitiatecreditcardprogram(error);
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
                        callback.receiveErrorinitiatecreditcardprogram(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[4].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[4].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#initiatecardfulfillment
     * @param initiateCardFulfilmentRequest23
     * @param msgHdr24
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument initiatecardfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument initiateCardFulfilmentRequest23,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr24)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[5].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/initiatecardfulfillment");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    initiateCardFulfilmentRequest23,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "initiatecardfulfillment")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "InitiateCardFulfilmentRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr24 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr24 = toOM(msgHdr24,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "initiatecardfulfillment")));
                addHeader(omElementmsgHdr24, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(), "initiatecardfulfillment"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "initiatecardfulfillment"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "initiatecardfulfillment"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startinitiatecardfulfillment
     * @param initiateCardFulfilmentRequest23
     * @param msgHdr24
     */
    public void startinitiatecardfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument initiateCardFulfilmentRequest23,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr24,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[5].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/initiatecardfulfillment");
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
                initiateCardFulfilmentRequest23,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "initiatecardfulfillment")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "InitiateCardFulfilmentRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr24 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr24 = toOM(msgHdr24,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "initiatecardfulfillment")));
            addHeader(omElementmsgHdr24, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument.class);
                        callback.receiveResultinitiatecardfulfillment((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorinitiatecardfulfillment(e);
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
                                            "initiatecardfulfillment"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "initiatecardfulfillment"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "initiatecardfulfillment"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorinitiatecardfulfillment(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecardfulfillment(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecardfulfillment(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecardfulfillment(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecardfulfillment(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecardfulfillment(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecardfulfillment(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorinitiatecardfulfillment(f);
                                }
                            } else {
                                callback.receiveErrorinitiatecardfulfillment(f);
                            }
                        } else {
                            callback.receiveErrorinitiatecardfulfillment(f);
                        }
                    } else {
                        callback.receiveErrorinitiatecardfulfillment(error);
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
                        callback.receiveErrorinitiatecardfulfillment(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[5].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[5].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#retrievecreditcardprogram
     * @param retrieveCreditCardProgramTransactionRequest26
     * @param msgHdr27
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument retrievecreditcardprogram(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument retrieveCreditCardProgramTransactionRequest26,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr27)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[6].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/retrievecreditcardprogramtransaction");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    retrieveCreditCardProgramTransactionRequest26,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "retrievecreditcardprogram")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "RetrieveCreditCardProgramTransactionRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr27 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr27 = toOM(msgHdr27,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "retrievecreditcardprogram")));
                addHeader(omElementmsgHdr27, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(), "retrievecreditcardprogram"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievecreditcardprogram"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "retrievecreditcardprogram"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startretrievecreditcardprogram
     * @param retrieveCreditCardProgramTransactionRequest26
     * @param msgHdr27
     */
    public void startretrievecreditcardprogram(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument retrieveCreditCardProgramTransactionRequest26,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr27,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[6].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/retrievecreditcardprogramtransaction");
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
                retrieveCreditCardProgramTransactionRequest26,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "retrievecreditcardprogram")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "RetrieveCreditCardProgramTransactionRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr27 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr27 = toOM(msgHdr27,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "retrievecreditcardprogram")));
            addHeader(omElementmsgHdr27, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument.class);
                        callback.receiveResultretrievecreditcardprogram((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorretrievecreditcardprogram(e);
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
                                            "retrievecreditcardprogram"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievecreditcardprogram"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "retrievecreditcardprogram"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorretrievecreditcardprogram(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecreditcardprogram(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecreditcardprogram(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecreditcardprogram(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecreditcardprogram(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecreditcardprogram(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecreditcardprogram(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorretrievecreditcardprogram(f);
                                }
                            } else {
                                callback.receiveErrorretrievecreditcardprogram(f);
                            }
                        } else {
                            callback.receiveErrorretrievecreditcardprogram(f);
                        }
                    } else {
                        callback.receiveErrorretrievecreditcardprogram(error);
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
                        callback.receiveErrorretrievecreditcardprogram(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[6].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[6].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#executecardfulfillment
     * @param executeCardsFulfilmentRequest29
     * @param msgHdr30
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument executecardfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument executeCardsFulfilmentRequest29,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr30)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[7].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/executecardfulfillment");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    executeCardsFulfilmentRequest29,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "executecardfulfillment")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "ExecuteCardsFulfilmentRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr30 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr30 = toOM(msgHdr30,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "executecardfulfillment")));
                addHeader(omElementmsgHdr30, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(), "executecardfulfillment"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "executecardfulfillment"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "executecardfulfillment"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startexecutecardfulfillment
     * @param executeCardsFulfilmentRequest29
     * @param msgHdr30
     */
    public void startexecutecardfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument executeCardsFulfilmentRequest29,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr30,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[7].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/executecardfulfillment");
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
                executeCardsFulfilmentRequest29,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "executecardfulfillment")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "ExecuteCardsFulfilmentRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr30 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr30 = toOM(msgHdr30,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "executecardfulfillment")));
            addHeader(omElementmsgHdr30, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument.class);
                        callback.receiveResultexecutecardfulfillment((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorexecutecardfulfillment(e);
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
                                            "executecardfulfillment"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "executecardfulfillment"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "executecardfulfillment"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorexecutecardfulfillment(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorexecutecardfulfillment(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorexecutecardfulfillment(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorexecutecardfulfillment(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorexecutecardfulfillment(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorexecutecardfulfillment(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorexecutecardfulfillment(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorexecutecardfulfillment(f);
                                }
                            } else {
                                callback.receiveErrorexecutecardfulfillment(f);
                            }
                        } else {
                            callback.receiveErrorexecutecardfulfillment(f);
                        }
                    } else {
                        callback.receiveErrorexecutecardfulfillment(error);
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
                        callback.receiveErrorexecutecardfulfillment(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[7].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[7].setMessageReceiver(_callbackReceiver);
        }

        //execute the operation client
        _operationClient.execute(false);
    }

    /**
     * Auto generated method signature
     *
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#terminatecardaccountfulfillment
     * @param terminateCardAccountFulfillmentRequest32
     * @param msgHdr33
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument terminatecardaccountfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument terminateCardAccountFulfillmentRequest32,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr33)
        throws java.rmi.RemoteException {
        org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

        try {
            org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[8].getName());
            _operationClient.getOptions()
                            .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/terminatecardaccountfulfilment");
            _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

            addPropertyToOperationClient(_operationClient,
                org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,
                "&");

            // create SOAP envelope with that payload
            org.apache.axiom.soap.SOAPEnvelope env = null;

            env = toEnvelope(getFactory(_operationClient.getOptions()
                                                        .getSoapVersionURI()),
                    terminateCardAccountFulfillmentRequest32,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "terminatecardaccountfulfillment")),
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                        "TerminateCardAccountFulfillmentRequest"));

            env.build();

            // add the children only if the parameter is not null
            if (msgHdr33 != null) {
                org.apache.axiom.om.OMElement omElementmsgHdr33 = toOM(msgHdr33,
                        optimizeContent(
                            new javax.xml.namespace.QName(
                                "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                                "terminatecardaccountfulfillment")));
                addHeader(omElementmsgHdr33, env);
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
                    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument.class);

            return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument) object;
        } catch (org.apache.axis2.AxisFault f) {
            org.apache.axiom.om.OMElement faultElt = f.getDetail();

            if (faultElt != null) {
                if (faultExceptionNameMap.containsKey(
                            new org.apache.axis2.client.FaultMapKey(
                                faultElt.getQName(),
                                "terminatecardaccountfulfillment"))) {
                    //make the fault by reflection
                    try {
                        java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "terminatecardaccountfulfillment"));
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                        java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                        //message class
                        java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                    faultElt.getQName(),
                                    "terminatecardaccountfulfillment"));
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
     * @see com.cibeg.www.cardfulfilment.ESB_CardsFulfilment#startterminatecardaccountfulfillment
     * @param terminateCardAccountFulfillmentRequest32
     * @param msgHdr33
     */
    public void startterminatecardaccountfulfillment(
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument terminateCardAccountFulfillmentRequest32,
        com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr33,
        final com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentCallbackHandler callback)
        throws java.rmi.RemoteException {
        org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[8].getName());
        _operationClient.getOptions()
                        .setAction("http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/terminatecardaccountfulfilment");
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
                terminateCardAccountFulfillmentRequest32,
                optimizeContent(
                    new javax.xml.namespace.QName(
                        "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                        "terminatecardaccountfulfillment")),
                new javax.xml.namespace.QName(
                    "http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment",
                    "TerminateCardAccountFulfillmentRequest"));

        // add the soap_headers only if they are not null
        if (msgHdr33 != null) {
            org.apache.axiom.om.OMElement omElementmsgHdr33 = toOM(msgHdr33,
                    optimizeContent(
                        new javax.xml.namespace.QName(
                            "http://www.cibeg.com/esb/wsvc/v7.0/cardsfulfilment/",
                            "terminatecardaccountfulfillment")));
            addHeader(omElementmsgHdr33, env);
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
                                com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument.class);
                        callback.receiveResultterminatecardaccountfulfillment((com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument) object);
                    } catch (org.apache.axis2.AxisFault e) {
                        callback.receiveErrorterminatecardaccountfulfillment(e);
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
                                            "terminatecardaccountfulfillment"))) {
                                //make the fault by reflection
                                try {
                                    java.lang.String exceptionClassName = (java.lang.String) faultExceptionClassNameMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "terminatecardaccountfulfillment"));
                                    java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                                    java.lang.reflect.Constructor constructor = exceptionClass.getConstructor(java.lang.String.class);
                                    java.lang.Exception ex = (java.lang.Exception) constructor.newInstance(f.getMessage());

                                    //message class
                                    java.lang.String messageClassName = (java.lang.String) faultMessageMap.get(new org.apache.axis2.client.FaultMapKey(
                                                faultElt.getQName(),
                                                "terminatecardaccountfulfillment"));
                                    java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                                    java.lang.Object messageObject = fromOM(faultElt,
                                            messageClass);
                                    java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                            new java.lang.Class[] { messageClass });
                                    m.invoke(ex,
                                        new java.lang.Object[] { messageObject });

                                    callback.receiveErrorterminatecardaccountfulfillment(new java.rmi.RemoteException(
                                            ex.getMessage(), ex));
                                } catch (java.lang.ClassCastException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorterminatecardaccountfulfillment(f);
                                } catch (java.lang.ClassNotFoundException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorterminatecardaccountfulfillment(f);
                                } catch (java.lang.NoSuchMethodException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorterminatecardaccountfulfillment(f);
                                } catch (java.lang.reflect.InvocationTargetException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorterminatecardaccountfulfillment(f);
                                } catch (java.lang.IllegalAccessException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorterminatecardaccountfulfillment(f);
                                } catch (java.lang.InstantiationException e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorterminatecardaccountfulfillment(f);
                                } catch (org.apache.axis2.AxisFault e) {
                                    // we cannot intantiate the class - throw the original Axis fault
                                    callback.receiveErrorterminatecardaccountfulfillment(f);
                                }
                            } else {
                                callback.receiveErrorterminatecardaccountfulfillment(f);
                            }
                        } else {
                            callback.receiveErrorterminatecardaccountfulfillment(f);
                        }
                    } else {
                        callback.receiveErrorterminatecardaccountfulfillment(error);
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
                        callback.receiveErrorterminatecardaccountfulfillment(axisFault);
                    }
                }
            });

        org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;

        if ((_operations[8].getMessageReceiver() == null) &&
                _operationClient.getOptions().isUseSeparateListener()) {
            _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
            _operations[8].setMessageReceiver(_callbackReceiver);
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument param,
        boolean optimizeContent) throws org.apache.axis2.AxisFault {
        return toOM(param);
    }

    private org.apache.axiom.om.OMElement toOM(
        final com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument param)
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument param,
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
        com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument param,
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
            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument.Factory.parse(param.getXMLStreamReader(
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

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument.Factory.parse(param.getXMLStreamReader(
                        false, configuration));
            }

            if (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument.class.equals(
                        type)) {
                org.apache.axiom.om.OMXMLStreamReaderConfiguration configuration =
                    new org.apache.axiom.om.OMXMLStreamReaderConfiguration();
                configuration.setPreserveNamespaceContext(true);

                return com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument.Factory.parse(param.getXMLStreamReader(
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
