/*
 * XML Type:  AddAccountInterestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML AddAccountInterestType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class AddAccountInterestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType
{
    private static final long serialVersionUID = 1L;
    
    public AddAccountInterestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODINTRATEINFO$0 = 
        new javax.xml.namespace.QName("", "ProdIntRateInfo");
    
    
    /**
     * Gets the "ProdIntRateInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType getProdIntRateInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType)get_store().find_element_user(PRODINTRATEINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ProdIntRateInfo" element
     */
    public void setProdIntRateInfo(com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType prodIntRateInfo)
    {
        generatedSetterHelperImpl(prodIntRateInfo, PRODINTRATEINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ProdIntRateInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType addNewProdIntRateInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType)get_store().add_element_user(PRODINTRATEINFO$0);
            return target;
        }
    }
}
