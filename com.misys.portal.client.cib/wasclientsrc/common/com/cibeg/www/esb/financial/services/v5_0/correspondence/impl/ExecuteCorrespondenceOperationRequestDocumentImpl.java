/*
 * An XML document type.
 * Localname: executeCorrespondenceOperationRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/correspondence
 * Java type: com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.correspondence.impl;
/**
 * A document containing one executeCorrespondenceOperationRequest(@http://www.cibeg.com/esb/financial/services/v5.0/correspondence) element.
 *
 * This is a complex type.
 */
public class ExecuteCorrespondenceOperationRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCorrespondenceOperationRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECORRESPONDENCEOPERATIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/correspondence", "executeCorrespondenceOperationRequest");
    
    
    /**
     * Gets the "executeCorrespondenceOperationRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType getExecuteCorrespondenceOperationRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType)get_store().find_element_user(EXECUTECORRESPONDENCEOPERATIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "executeCorrespondenceOperationRequest" element
     */
    public void setExecuteCorrespondenceOperationRequest(com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType executeCorrespondenceOperationRequest)
    {
        generatedSetterHelperImpl(executeCorrespondenceOperationRequest, EXECUTECORRESPONDENCEOPERATIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "executeCorrespondenceOperationRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType addNewExecuteCorrespondenceOperationRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType)get_store().add_element_user(EXECUTECORRESPONDENCEOPERATIONREQUEST$0);
            return target;
        }
    }
}
