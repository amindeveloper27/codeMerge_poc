/*
 * An XML document type.
 * Localname: countrycode
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * A document containing one countrycode(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes) element.
 *
 * This is a complex type.
 */
public class CountrycodeDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeDocument
{
    private static final long serialVersionUID = 1L;
    
    public CountrycodeDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRYCODE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "countrycode");
    
    
    /**
     * Gets the "countrycode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType getCountrycode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType)get_store().find_element_user(COUNTRYCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "countrycode" element
     */
    public void setCountrycode(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType countrycode)
    {
        generatedSetterHelperImpl(countrycode, COUNTRYCODE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "countrycode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType addNewCountrycode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType)get_store().add_element_user(COUNTRYCODE$0);
            return target;
        }
    }
}
