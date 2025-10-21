/*
 * XML Type:  SellingInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.SellingInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans.impl;
/**
 * An XML SellingInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public class SellingInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.loans.SellingInfoType
{
    private static final long serialVersionUID = 1L;
    
    public SellingInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ORGVALUE$0 = 
        new javax.xml.namespace.QName("", "OrgValue");
    private static final javax.xml.namespace.QName EQUIVVALUE$2 = 
        new javax.xml.namespace.QName("", "EquivValue");
    
    
    /**
     * Gets the "OrgValue" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getOrgValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(ORGVALUE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OrgValue" element
     */
    public boolean isSetOrgValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGVALUE$0) != 0;
        }
    }
    
    /**
     * Sets the "OrgValue" element
     */
    public void setOrgValue(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType orgValue)
    {
        generatedSetterHelperImpl(orgValue, ORGVALUE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OrgValue" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewOrgValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(ORGVALUE$0);
            return target;
        }
    }
    
    /**
     * Unsets the "OrgValue" element
     */
    public void unsetOrgValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGVALUE$0, 0);
        }
    }
    
    /**
     * Gets the "EquivValue" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getEquivValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(EQUIVVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "EquivValue" element
     */
    public boolean isSetEquivValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EQUIVVALUE$2) != 0;
        }
    }
    
    /**
     * Sets the "EquivValue" element
     */
    public void setEquivValue(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType equivValue)
    {
        generatedSetterHelperImpl(equivValue, EQUIVVALUE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "EquivValue" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewEquivValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(EQUIVVALUE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "EquivValue" element
     */
    public void unsetEquivValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EQUIVVALUE$2, 0);
        }
    }
}
