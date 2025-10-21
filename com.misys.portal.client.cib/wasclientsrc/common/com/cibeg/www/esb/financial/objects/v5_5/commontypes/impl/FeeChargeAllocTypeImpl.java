/*
 * XML Type:  FeeChargeAllocType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeChargeAllocType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML FeeChargeAllocType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class FeeChargeAllocTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeChargeAllocType
{
    private static final long serialVersionUID = 1L;
    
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
    public com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType xgetChargeRegulation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType)get_store().find_element_user(CHARGEREGULATION$0, 0);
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
    public void xsetChargeRegulation(com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType chargeRegulation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType)get_store().find_element_user(CHARGEREGULATION$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType)get_store().add_element_user(CHARGEREGULATION$0);
            }
            target.set(chargeRegulation);
        }
    }
    
    /**
     * Gets the "Fee" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType getFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType)get_store().find_element_user(FEE$2, 0);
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
    public void setFee(com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType fee)
    {
        generatedSetterHelperImpl(fee, FEE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Fee" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType addNewFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType)get_store().add_element_user(FEE$2);
            return target;
        }
    }
}
