/*
 * XML Type:  InstalmentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML InstalmentType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class InstalmentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentType
{
    private static final long serialVersionUID = 1L;
    
    public InstalmentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NUMBER$0 = 
        new javax.xml.namespace.QName("", "Number");
    private static final javax.xml.namespace.QName PRINCIBLEAMT$2 = 
        new javax.xml.namespace.QName("", "PrincibleAmt");
    private static final javax.xml.namespace.QName INTERESTAMT$4 = 
        new javax.xml.namespace.QName("", "InterestAmt");
    private static final javax.xml.namespace.QName MONTHLYPMTAMT$6 = 
        new javax.xml.namespace.QName("", "MonthlyPmtAmt");
    
    
    /**
     * Gets the "Number" element
     */
    public java.math.BigDecimal getNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Number" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(NUMBER$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Number" element
     */
    public boolean isSetNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMBER$0) != 0;
        }
    }
    
    /**
     * Sets the "Number" element
     */
    public void setNumber(java.math.BigDecimal number)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMBER$0);
            }
            target.setBigDecimalValue(number);
        }
    }
    
    /**
     * Sets (as xml) the "Number" element
     */
    public void xsetNumber(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type number)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(NUMBER$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().add_element_user(NUMBER$0);
            }
            target.set(number);
        }
    }
    
    /**
     * Unsets the "Number" element
     */
    public void unsetNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMBER$0, 0);
        }
    }
    
    /**
     * Gets the "PrincibleAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getPrincibleAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(PRINCIBLEAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrincibleAmt" element
     */
    public boolean isSetPrincibleAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRINCIBLEAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "PrincibleAmt" element
     */
    public void setPrincibleAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType princibleAmt)
    {
        generatedSetterHelperImpl(princibleAmt, PRINCIBLEAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PrincibleAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewPrincibleAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(PRINCIBLEAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrincibleAmt" element
     */
    public void unsetPrincibleAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRINCIBLEAMT$2, 0);
        }
    }
    
    /**
     * Gets the "InterestAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(INTERESTAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InterestAmt" element
     */
    public boolean isSetInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "InterestAmt" element
     */
    public void setInterestAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType interestAmt)
    {
        generatedSetterHelperImpl(interestAmt, INTERESTAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InterestAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(INTERESTAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "InterestAmt" element
     */
    public void unsetInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTAMT$4, 0);
        }
    }
    
    /**
     * Gets the "MonthlyPmtAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getMonthlyPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(MONTHLYPMTAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MonthlyPmtAmt" element
     */
    public boolean isSetMonthlyPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MONTHLYPMTAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "MonthlyPmtAmt" element
     */
    public void setMonthlyPmtAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType monthlyPmtAmt)
    {
        generatedSetterHelperImpl(monthlyPmtAmt, MONTHLYPMTAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MonthlyPmtAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewMonthlyPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(MONTHLYPMTAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "MonthlyPmtAmt" element
     */
    public void unsetMonthlyPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MONTHLYPMTAMT$6, 0);
        }
    }
}
