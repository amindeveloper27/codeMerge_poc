/*
 * XML Type:  TrnMovementInfo
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.TrnMovementInfo
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML TrnMovementInfo(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class TrnMovementInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.TrnMovementInfo
{
    private static final long serialVersionUID = 1L;
    
    public TrnMovementInfoImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNINFO$0 = 
        new javax.xml.namespace.QName("", "TrnInfo");
    
    
    /**
     * Gets the "TrnInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo getTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo)get_store().find_element_user(TRNINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TrnInfo" element
     */
    public void setTrnInfo(com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo trnInfo)
    {
        generatedSetterHelperImpl(trnInfo, TRNINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TrnInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo addNewTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo)get_store().add_element_user(TRNINFO$0);
            return target;
        }
    }
}
