/*
 * An XML document type.
 * Localname: TrnStatus
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * A document containing one TrnStatus(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes) element.
 *
 * This is a complex type.
 */
public class TrnStatusDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusDocument
{
    private static final long serialVersionUID = 1L;
    
    public TrnStatusDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNSTATUS$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "TrnStatus");
    
    
    /**
     * Gets the "TrnStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusType getTrnStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusType)get_store().find_element_user(TRNSTATUS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TrnStatus" element
     */
    public void setTrnStatus(com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusType trnStatus)
    {
        generatedSetterHelperImpl(trnStatus, TRNSTATUS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TrnStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusType addNewTrnStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TrnStatusType)get_store().add_element_user(TRNSTATUS$0);
            return target;
        }
    }
}
