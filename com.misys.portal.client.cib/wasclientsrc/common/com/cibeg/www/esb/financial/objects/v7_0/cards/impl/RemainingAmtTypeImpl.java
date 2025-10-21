/*
 * XML Type:  RemainingAmtType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.RemainingAmtType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML RemainingAmtType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class RemainingAmtTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.RemainingAmtType
{
    private static final long serialVersionUID = 1L;
    
    public RemainingAmtTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRINCIBLEAMT$0 = 
        new javax.xml.namespace.QName("", "PrincibleAmt");
    private static final javax.xml.namespace.QName INTERESTAMT$2 = 
        new javax.xml.namespace.QName("", "InterestAmt");
    private static final javax.xml.namespace.QName TOTALAMT$4 = 
        new javax.xml.namespace.QName("", "TotalAmt");
    
    
    /**
     * Gets the "PrincibleAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getPrincibleAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(PRINCIBLEAMT$0, 0);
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
            return get_store().count_elements(PRINCIBLEAMT$0) != 0;
        }
    }
    
    /**
     * Sets the "PrincibleAmt" element
     */
    public void setPrincibleAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType princibleAmt)
    {
        generatedSetterHelperImpl(princibleAmt, PRINCIBLEAMT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(PRINCIBLEAMT$0);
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
            get_store().remove_element(PRINCIBLEAMT$0, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(INTERESTAMT$2, 0);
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
            return get_store().count_elements(INTERESTAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "InterestAmt" element
     */
    public void setInterestAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType interestAmt)
    {
        generatedSetterHelperImpl(interestAmt, INTERESTAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(INTERESTAMT$2);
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
            get_store().remove_element(INTERESTAMT$2, 0);
        }
    }
    
    /**
     * Gets the "TotalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalAmt" element
     */
    public boolean isSetTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "TotalAmt" element
     */
    public void setTotalAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalAmt)
    {
        generatedSetterHelperImpl(totalAmt, TOTALAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalAmt" element
     */
    public void unsetTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALAMT$4, 0);
        }
    }
}
