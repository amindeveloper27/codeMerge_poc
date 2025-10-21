/*
 * An XML document type.
 * Localname: executeCorrespondenceOperationResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/correspondence
 * Java type: com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.correspondence.impl;
/**
 * A document containing one executeCorrespondenceOperationResponse(@http://www.cibeg.com/esb/financial/services/v5.0/correspondence) element.
 *
 * This is a complex type.
 */
public class ExecuteCorrespondenceOperationResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCorrespondenceOperationResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECORRESPONDENCEOPERATIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/correspondence", "executeCorrespondenceOperationResponse");
    
    
    /**
     * Gets the "executeCorrespondenceOperationResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType getExecuteCorrespondenceOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType)get_store().find_element_user(EXECUTECORRESPONDENCEOPERATIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "executeCorrespondenceOperationResponse" element
     */
    public void setExecuteCorrespondenceOperationResponse(com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType executeCorrespondenceOperationResponse)
    {
        generatedSetterHelperImpl(executeCorrespondenceOperationResponse, EXECUTECORRESPONDENCEOPERATIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "executeCorrespondenceOperationResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType addNewExecuteCorrespondenceOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType)get_store().add_element_user(EXECUTECORRESPONDENCEOPERATIONRESPONSE$0);
            return target;
        }
    }
}
