/*
 * XML Type:  FeeChargeAllocType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeChargeAllocType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML FeeChargeAllocType(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class FeeChargeAllocTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeChargeAllocType
{
    
    public FeeChargeAllocTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHARGEREGULATION$0 = 
        new javax.xml.namespace.QName("", "ChargeRegulation");
    private static final javax.xml.namespace.QName FEE$2 = 
        new javax.xml.namespace.QName("", "Fee");
    
    
    /**
     * Gets the "ChargeRegulation" element
     */
    public java.lang.String getChargeRegulation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEREGULATION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeRegulation" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.ChargeRegulationOpenEnumType xgetChargeRegulation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ChargeRegulationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ChargeRegulationOpenEnumType)get_store().find_element_user(CHARGEREGULATION$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ChargeRegulation" element
     */
    public void setChargeRegulation(java.lang.String chargeRegulation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEREGULATION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEREGULATION$0);
            }
            target.setStringValue(chargeRegulation);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeRegulation" element
     */
    public void xsetChargeRegulation(com.cibeg.www.esb.common.v2_0.enums.ChargeRegulationOpenEnumType chargeRegulation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ChargeRegulationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ChargeRegulationOpenEnumType)get_store().find_element_user(CHARGEREGULATION$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.ChargeRegulationOpenEnumType)get_store().add_element_user(CHARGEREGULATION$0);
            }
            target.set(chargeRegulation);
        }
    }
    
    /**
     * Gets the "Fee" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType getFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType)get_store().find_element_user(FEE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Fee" element
     */
    public void setFee(com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType fee)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType)get_store().find_element_user(FEE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType)get_store().add_element_user(FEE$2);
            }
            target.set(fee);
        }
    }
    
    /**
     * Appends and returns a new empty "Fee" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType addNewFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.FeeType)get_store().add_element_user(FEE$2);
            return target;
        }
    }
}
