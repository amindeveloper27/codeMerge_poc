/*
 * XML Type:  CommissionWaiverType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionWaiverType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML CommissionWaiverType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class CommissionWaiverTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionWaiverType
{
    private static final long serialVersionUID = 1L;
    
    public CommissionWaiverTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INSTRUCTIONBASIS$0 = 
        new javax.xml.namespace.QName("", "InstructionBasis");
    private static final javax.xml.namespace.QName WAIVEDRATE$2 = 
        new javax.xml.namespace.QName("", "WaivedRate");
    private static final javax.xml.namespace.QName NONWAIVEDRATE$4 = 
        new javax.xml.namespace.QName("", "NonWaivedRate");
    
    
    /**
     * Gets the "InstructionBasis" element
     */
    public java.lang.String getInstructionBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTIONBASIS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstructionBasis" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.WaivingInstructionCodeOpenEnumType xgetInstructionBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.WaivingInstructionCodeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.WaivingInstructionCodeOpenEnumType)get_store().find_element_user(INSTRUCTIONBASIS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstructionBasis" element
     */
    public boolean isSetInstructionBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTRUCTIONBASIS$0) != 0;
        }
    }
    
    /**
     * Sets the "InstructionBasis" element
     */
    public void setInstructionBasis(java.lang.String instructionBasis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTIONBASIS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTRUCTIONBASIS$0);
            }
            target.setStringValue(instructionBasis);
        }
    }
    
    /**
     * Sets (as xml) the "InstructionBasis" element
     */
    public void xsetInstructionBasis(com.cibeg.www.esb.common.v6_0.enums.WaivingInstructionCodeOpenEnumType instructionBasis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.WaivingInstructionCodeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.WaivingInstructionCodeOpenEnumType)get_store().find_element_user(INSTRUCTIONBASIS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.WaivingInstructionCodeOpenEnumType)get_store().add_element_user(INSTRUCTIONBASIS$0);
            }
            target.set(instructionBasis);
        }
    }
    
    /**
     * Unsets the "InstructionBasis" element
     */
    public void unsetInstructionBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTRUCTIONBASIS$0, 0);
        }
    }
    
    /**
     * Gets the "WaivedRate" element
     */
    public java.math.BigDecimal getWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAIVEDRATE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "WaivedRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(WAIVEDRATE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "WaivedRate" element
     */
    public boolean isSetWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WAIVEDRATE$2) != 0;
        }
    }
    
    /**
     * Sets the "WaivedRate" element
     */
    public void setWaivedRate(java.math.BigDecimal waivedRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAIVEDRATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WAIVEDRATE$2);
            }
            target.setBigDecimalValue(waivedRate);
        }
    }
    
    /**
     * Sets (as xml) the "WaivedRate" element
     */
    public void xsetWaivedRate(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type waivedRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(WAIVEDRATE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(WAIVEDRATE$2);
            }
            target.set(waivedRate);
        }
    }
    
    /**
     * Unsets the "WaivedRate" element
     */
    public void unsetWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WAIVEDRATE$2, 0);
        }
    }
    
    /**
     * Gets the "NonWaivedRate" element
     */
    public java.math.BigDecimal getNonWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONWAIVEDRATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NonWaivedRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetNonWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(NONWAIVEDRATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "NonWaivedRate" element
     */
    public boolean isSetNonWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NONWAIVEDRATE$4) != 0;
        }
    }
    
    /**
     * Sets the "NonWaivedRate" element
     */
    public void setNonWaivedRate(java.math.BigDecimal nonWaivedRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONWAIVEDRATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NONWAIVEDRATE$4);
            }
            target.setBigDecimalValue(nonWaivedRate);
        }
    }
    
    /**
     * Sets (as xml) the "NonWaivedRate" element
     */
    public void xsetNonWaivedRate(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type nonWaivedRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(NONWAIVEDRATE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(NONWAIVEDRATE$4);
            }
            target.set(nonWaivedRate);
        }
    }
    
    /**
     * Unsets the "NonWaivedRate" element
     */
    public void unsetNonWaivedRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NONWAIVEDRATE$4, 0);
        }
    }
}
