/*
 * XML Type:  RemittanceAdviceRsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.remittances.RemittanceAdviceRsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.remittances.impl;
/**
 * An XML RemittanceAdviceRsType(@http://www.cibeg.com/esb/financial/objects/v6.0/remittances).
 *
 * This is a complex type.
 */
public class RemittanceAdviceRsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.remittances.RemittanceAdviceRsType
{
    private static final long serialVersionUID = 1L;
    
    public RemittanceAdviceRsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADVICEINFO$0 = 
        new javax.xml.namespace.QName("", "AdviceInfo");
    
    
    /**
     * Gets the "AdviceInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.remittances.AdviceInfoType getAdviceInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.remittances.AdviceInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.remittances.AdviceInfoType)get_store().find_element_user(ADVICEINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AdviceInfo" element
     */
    public void setAdviceInfo(com.cibeg.www.esb.financial.objects.v6_0.remittances.AdviceInfoType adviceInfo)
    {
        generatedSetterHelperImpl(adviceInfo, ADVICEINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AdviceInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.remittances.AdviceInfoType addNewAdviceInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.remittances.AdviceInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.remittances.AdviceInfoType)get_store().add_element_user(ADVICEINFO$0);
            return target;
        }
    }
}
