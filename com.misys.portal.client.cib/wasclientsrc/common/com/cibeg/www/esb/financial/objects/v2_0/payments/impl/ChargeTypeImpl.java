/*
 * XML Type:  ChargeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML ChargeType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class ChargeTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType
{
    
    public ChargeTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHARGETYPE$0 = 
        new javax.xml.namespace.QName("", "ChargeType");
    private static final javax.xml.namespace.QName CHARGEAMT$2 = 
        new javax.xml.namespace.QName("", "ChargeAmt");
    private static final javax.xml.namespace.QName CHARGEFOR$4 = 
        new javax.xml.namespace.QName("", "ChargeFor");
    private static final javax.xml.namespace.QName CHARGECODE$6 = 
        new javax.xml.namespace.QName("", "ChargeCode");
    private static final javax.xml.namespace.QName CHARGECOMISSION$8 = 
        new javax.xml.namespace.QName("", "ChargeComission");
    
    
    /**
     * Gets the "ChargeType" element
     */
    public java.lang.String getChargeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGETYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeType" element
     */
    public org.apache.xmlbeans.XmlString xgetChargeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGETYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeType" element
     */
    public boolean isSetChargeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGETYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "ChargeType" element
     */
    public void setChargeType(java.lang.String chargeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGETYPE$0);
            }
            target.setStringValue(chargeType);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeType" element
     */
    public void xsetChargeType(org.apache.xmlbeans.XmlString chargeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGETYPE$0);
            }
            target.set(chargeType);
        }
    }
    
    /**
     * Unsets the "ChargeType" element
     */
    public void unsetChargeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGETYPE$0, 0);
        }
    }
    
    /**
     * Gets the "ChargeAmt" element
     */
    public java.lang.String getChargeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetChargeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEAMT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeAmt" element
     */
    public boolean isSetChargeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "ChargeAmt" element
     */
    public void setChargeAmt(java.lang.String chargeAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEAMT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEAMT$2);
            }
            target.setStringValue(chargeAmt);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeAmt" element
     */
    public void xsetChargeAmt(org.apache.xmlbeans.XmlString chargeAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEAMT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGEAMT$2);
            }
            target.set(chargeAmt);
        }
    }
    
    /**
     * Unsets the "ChargeAmt" element
     */
    public void unsetChargeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEAMT$2, 0);
        }
    }
    
    /**
     * Gets the "ChargeFor" element
     */
    public java.lang.String getChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEFOR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeFor" element
     */
    public org.apache.xmlbeans.XmlString xgetChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEFOR$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeFor" element
     */
    public boolean isSetChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEFOR$4) != 0;
        }
    }
    
    /**
     * Sets the "ChargeFor" element
     */
    public void setChargeFor(java.lang.String chargeFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEFOR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEFOR$4);
            }
            target.setStringValue(chargeFor);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeFor" element
     */
    public void xsetChargeFor(org.apache.xmlbeans.XmlString chargeFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEFOR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGEFOR$4);
            }
            target.set(chargeFor);
        }
    }
    
    /**
     * Unsets the "ChargeFor" element
     */
    public void unsetChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEFOR$4, 0);
        }
    }
    
    /**
     * Gets the "ChargeCode" element
     */
    public java.lang.String getChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeCode" element
     */
    public org.apache.xmlbeans.XmlString xgetChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGECODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeCode" element
     */
    public boolean isSetChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGECODE$6) != 0;
        }
    }
    
    /**
     * Sets the "ChargeCode" element
     */
    public void setChargeCode(java.lang.String chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGECODE$6);
            }
            target.setStringValue(chargeCode);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeCode" element
     */
    public void xsetChargeCode(org.apache.xmlbeans.XmlString chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGECODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGECODE$6);
            }
            target.set(chargeCode);
        }
    }
    
    /**
     * Unsets the "ChargeCode" element
     */
    public void unsetChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGECODE$6, 0);
        }
    }
    
    /**
     * Gets the "ChargeComission" element
     */
    public java.lang.String getChargeComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECOMISSION$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeComission" element
     */
    public org.apache.xmlbeans.XmlString xgetChargeComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGECOMISSION$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeComission" element
     */
    public boolean isSetChargeComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGECOMISSION$8) != 0;
        }
    }
    
    /**
     * Sets the "ChargeComission" element
     */
    public void setChargeComission(java.lang.String chargeComission)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECOMISSION$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGECOMISSION$8);
            }
            target.setStringValue(chargeComission);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeComission" element
     */
    public void xsetChargeComission(org.apache.xmlbeans.XmlString chargeComission)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGECOMISSION$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGECOMISSION$8);
            }
            target.set(chargeComission);
        }
    }
    
    /**
     * Unsets the "ChargeComission" element
     */
    public void unsetChargeComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGECOMISSION$8, 0);
        }
    }
}
