/*
 * XML Type:  VehicleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.VehicleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML VehicleType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class VehicleTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.VehicleType
{
    private static final long serialVersionUID = 1L;
    
    public VehicleTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TYPE$0 = 
        new javax.xml.namespace.QName("", "Type");
    private static final javax.xml.namespace.QName MODELYEAR$2 = 
        new javax.xml.namespace.QName("", "ModelYear");
    private static final javax.xml.namespace.QName PRICE$4 = 
        new javax.xml.namespace.QName("", "Price");
    private static final javax.xml.namespace.QName DEALERCODE$6 = 
        new javax.xml.namespace.QName("", "DealerCode");
    private static final javax.xml.namespace.QName LTVRATIO$8 = 
        new javax.xml.namespace.QName("", "LTVRatio");
    private static final javax.xml.namespace.QName MOTORNUM$10 = 
        new javax.xml.namespace.QName("", "MotorNum");
    private static final javax.xml.namespace.QName CHASSENUM$12 = 
        new javax.xml.namespace.QName("", "ChasseNum");
    private static final javax.xml.namespace.QName PLATNUM$14 = 
        new javax.xml.namespace.QName("", "PlatNum");
    private static final javax.xml.namespace.QName INSURCOMPCODE$16 = 
        new javax.xml.namespace.QName("", "InsurCompCode");
    private static final javax.xml.namespace.QName INSURPOLICYNUM$18 = 
        new javax.xml.namespace.QName("", "InsurPolicyNum");
    private static final javax.xml.namespace.QName INSURPOLICYEXPDT$20 = 
        new javax.xml.namespace.QName("", "InsurPolicyExpDt");
    private static final javax.xml.namespace.QName MEMOLIST$22 = 
        new javax.xml.namespace.QName("", "MemoList");
    
    
    /**
     * Gets the "Type" element
     */
    public java.lang.String getType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Type" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(TYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Type" element
     */
    public boolean isSetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "Type" element
     */
    public void setType(java.lang.String type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TYPE$0);
            }
            target.setStringValue(type);
        }
    }
    
    /**
     * Sets (as xml) the "Type" element
     */
    public void xsetType(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().add_element_user(TYPE$0);
            }
            target.set(type);
        }
    }
    
    /**
     * Unsets the "Type" element
     */
    public void unsetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TYPE$0, 0);
        }
    }
    
    /**
     * Gets the "ModelYear" element
     */
    public java.lang.String getModelYear()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MODELYEAR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ModelYear" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.YearDateType xgetModelYear()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.YearDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.YearDateType)get_store().find_element_user(MODELYEAR$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ModelYear" element
     */
    public boolean isSetModelYear()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MODELYEAR$2) != 0;
        }
    }
    
    /**
     * Sets the "ModelYear" element
     */
    public void setModelYear(java.lang.String modelYear)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MODELYEAR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MODELYEAR$2);
            }
            target.setStringValue(modelYear);
        }
    }
    
    /**
     * Sets (as xml) the "ModelYear" element
     */
    public void xsetModelYear(com.cibeg.www.esb.financial.objects.v6_0.commontypes.YearDateType modelYear)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.YearDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.YearDateType)get_store().find_element_user(MODELYEAR$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.YearDateType)get_store().add_element_user(MODELYEAR$2);
            }
            target.set(modelYear);
        }
    }
    
    /**
     * Unsets the "ModelYear" element
     */
    public void unsetModelYear()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MODELYEAR$2, 0);
        }
    }
    
    /**
     * Gets the "Price" element
     */
    public java.math.BigDecimal getPrice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRICE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Price" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND202Type xgetPrice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND202Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND202Type)get_store().find_element_user(PRICE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Price" element
     */
    public boolean isSetPrice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRICE$4) != 0;
        }
    }
    
    /**
     * Sets the "Price" element
     */
    public void setPrice(java.math.BigDecimal price)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRICE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRICE$4);
            }
            target.setBigDecimalValue(price);
        }
    }
    
    /**
     * Sets (as xml) the "Price" element
     */
    public void xsetPrice(com.cibeg.www.esb.common.v6_0.simpletypes.ND202Type price)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND202Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND202Type)get_store().find_element_user(PRICE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND202Type)get_store().add_element_user(PRICE$4);
            }
            target.set(price);
        }
    }
    
    /**
     * Unsets the "Price" element
     */
    public void unsetPrice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRICE$4, 0);
        }
    }
    
    /**
     * Gets the "DealerCode" element
     */
    public java.lang.String getDealerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEALERCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DealerCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetDealerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(DEALERCODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "DealerCode" element
     */
    public boolean isSetDealerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEALERCODE$6) != 0;
        }
    }
    
    /**
     * Sets the "DealerCode" element
     */
    public void setDealerCode(java.lang.String dealerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEALERCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEALERCODE$6);
            }
            target.setStringValue(dealerCode);
        }
    }
    
    /**
     * Sets (as xml) the "DealerCode" element
     */
    public void xsetDealerCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type dealerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(DEALERCODE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(DEALERCODE$6);
            }
            target.set(dealerCode);
        }
    }
    
    /**
     * Unsets the "DealerCode" element
     */
    public void unsetDealerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEALERCODE$6, 0);
        }
    }
    
    /**
     * Gets the "LTVRatio" element
     */
    public java.lang.String getLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LTVRATIO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LTVRatio" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(LTVRATIO$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "LTVRatio" element
     */
    public boolean isSetLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LTVRATIO$8) != 0;
        }
    }
    
    /**
     * Sets the "LTVRatio" element
     */
    public void setLTVRatio(java.lang.String ltvRatio)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LTVRATIO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LTVRATIO$8);
            }
            target.setStringValue(ltvRatio);
        }
    }
    
    /**
     * Sets (as xml) the "LTVRatio" element
     */
    public void xsetLTVRatio(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type ltvRatio)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(LTVRATIO$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().add_element_user(LTVRATIO$8);
            }
            target.set(ltvRatio);
        }
    }
    
    /**
     * Unsets the "LTVRatio" element
     */
    public void unsetLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LTVRATIO$8, 0);
        }
    }
    
    /**
     * Gets the "MotorNum" element
     */
    public java.lang.String getMotorNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOTORNUM$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MotorNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetMotorNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MOTORNUM$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "MotorNum" element
     */
    public boolean isSetMotorNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MOTORNUM$10) != 0;
        }
    }
    
    /**
     * Sets the "MotorNum" element
     */
    public void setMotorNum(java.lang.String motorNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOTORNUM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MOTORNUM$10);
            }
            target.setStringValue(motorNum);
        }
    }
    
    /**
     * Sets (as xml) the "MotorNum" element
     */
    public void xsetMotorNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type motorNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MOTORNUM$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(MOTORNUM$10);
            }
            target.set(motorNum);
        }
    }
    
    /**
     * Unsets the "MotorNum" element
     */
    public void unsetMotorNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MOTORNUM$10, 0);
        }
    }
    
    /**
     * Gets the "ChasseNum" element
     */
    public java.lang.String getChasseNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHASSENUM$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChasseNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetChasseNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CHASSENUM$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChasseNum" element
     */
    public boolean isSetChasseNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHASSENUM$12) != 0;
        }
    }
    
    /**
     * Sets the "ChasseNum" element
     */
    public void setChasseNum(java.lang.String chasseNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHASSENUM$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHASSENUM$12);
            }
            target.setStringValue(chasseNum);
        }
    }
    
    /**
     * Sets (as xml) the "ChasseNum" element
     */
    public void xsetChasseNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type chasseNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CHASSENUM$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CHASSENUM$12);
            }
            target.set(chasseNum);
        }
    }
    
    /**
     * Unsets the "ChasseNum" element
     */
    public void unsetChasseNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHASSENUM$12, 0);
        }
    }
    
    /**
     * Gets the "PlatNum" element
     */
    public java.lang.String getPlatNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLATNUM$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PlatNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetPlatNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(PLATNUM$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PlatNum" element
     */
    public boolean isSetPlatNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLATNUM$14) != 0;
        }
    }
    
    /**
     * Sets the "PlatNum" element
     */
    public void setPlatNum(java.lang.String platNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLATNUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLATNUM$14);
            }
            target.setStringValue(platNum);
        }
    }
    
    /**
     * Sets (as xml) the "PlatNum" element
     */
    public void xsetPlatNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type platNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(PLATNUM$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(PLATNUM$14);
            }
            target.set(platNum);
        }
    }
    
    /**
     * Unsets the "PlatNum" element
     */
    public void unsetPlatNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLATNUM$14, 0);
        }
    }
    
    /**
     * Gets the "InsurCompCode" element
     */
    public java.lang.String getInsurCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURCOMPCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InsurCompCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetInsurCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(INSURCOMPCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "InsurCompCode" element
     */
    public boolean isSetInsurCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSURCOMPCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "InsurCompCode" element
     */
    public void setInsurCompCode(java.lang.String insurCompCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURCOMPCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSURCOMPCODE$16);
            }
            target.setStringValue(insurCompCode);
        }
    }
    
    /**
     * Sets (as xml) the "InsurCompCode" element
     */
    public void xsetInsurCompCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type insurCompCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(INSURCOMPCODE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().add_element_user(INSURCOMPCODE$16);
            }
            target.set(insurCompCode);
        }
    }
    
    /**
     * Unsets the "InsurCompCode" element
     */
    public void unsetInsurCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSURCOMPCODE$16, 0);
        }
    }
    
    /**
     * Gets the "InsurPolicyNum" element
     */
    public java.lang.String getInsurPolicyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURPOLICYNUM$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InsurPolicyNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type xgetInsurPolicyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(INSURPOLICYNUM$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "InsurPolicyNum" element
     */
    public boolean isSetInsurPolicyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSURPOLICYNUM$18) != 0;
        }
    }
    
    /**
     * Sets the "InsurPolicyNum" element
     */
    public void setInsurPolicyNum(java.lang.String insurPolicyNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURPOLICYNUM$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSURPOLICYNUM$18);
            }
            target.setStringValue(insurPolicyNum);
        }
    }
    
    /**
     * Sets (as xml) the "InsurPolicyNum" element
     */
    public void xsetInsurPolicyNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type insurPolicyNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(INSURPOLICYNUM$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().add_element_user(INSURPOLICYNUM$18);
            }
            target.set(insurPolicyNum);
        }
    }
    
    /**
     * Unsets the "InsurPolicyNum" element
     */
    public void unsetInsurPolicyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSURPOLICYNUM$18, 0);
        }
    }
    
    /**
     * Gets the "InsurPolicyExpDt" element
     */
    public java.lang.String getInsurPolicyExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURPOLICYEXPDT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InsurPolicyExpDt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType xgetInsurPolicyExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(INSURPOLICYEXPDT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "InsurPolicyExpDt" element
     */
    public boolean isSetInsurPolicyExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSURPOLICYEXPDT$20) != 0;
        }
    }
    
    /**
     * Sets the "InsurPolicyExpDt" element
     */
    public void setInsurPolicyExpDt(java.lang.String insurPolicyExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURPOLICYEXPDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSURPOLICYEXPDT$20);
            }
            target.setStringValue(insurPolicyExpDt);
        }
    }
    
    /**
     * Sets (as xml) the "InsurPolicyExpDt" element
     */
    public void xsetInsurPolicyExpDt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType insurPolicyExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(INSURPOLICYEXPDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().add_element_user(INSURPOLICYEXPDT$20);
            }
            target.set(insurPolicyExpDt);
        }
    }
    
    /**
     * Unsets the "InsurPolicyExpDt" element
     */
    public void unsetInsurPolicyExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSURPOLICYEXPDT$20, 0);
        }
    }
    
    /**
     * Gets the "MemoList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.MemoListType getMemoList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.MemoListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.MemoListType)get_store().find_element_user(MEMOLIST$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MemoList" element
     */
    public boolean isSetMemoList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMOLIST$22) != 0;
        }
    }
    
    /**
     * Sets the "MemoList" element
     */
    public void setMemoList(com.cibeg.www.esb.financial.objects.v6_0.loans.MemoListType memoList)
    {
        generatedSetterHelperImpl(memoList, MEMOLIST$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MemoList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.MemoListType addNewMemoList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.MemoListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.MemoListType)get_store().add_element_user(MEMOLIST$22);
            return target;
        }
    }
    
    /**
     * Unsets the "MemoList" element
     */
    public void unsetMemoList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMOLIST$22, 0);
        }
    }
}
