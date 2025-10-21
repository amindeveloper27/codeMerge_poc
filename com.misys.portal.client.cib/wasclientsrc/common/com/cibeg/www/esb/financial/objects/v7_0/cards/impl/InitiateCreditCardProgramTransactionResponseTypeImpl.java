/*
 * XML Type:  InitiateCreditCardProgramTransactionResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML InitiateCreditCardProgramTransactionResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class InitiateCreditCardProgramTransactionResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCreditCardProgramTransactionResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REFID$0 = 
        new javax.xml.namespace.QName("", "RefID");
    private static final javax.xml.namespace.QName CONFIRMATIONID$2 = 
        new javax.xml.namespace.QName("", "ConfirmationID");
    private static final javax.xml.namespace.QName MODEFLAG$4 = 
        new javax.xml.namespace.QName("", "ModeFlag");
    private static final javax.xml.namespace.QName EPPBATCHLIST$6 = 
        new javax.xml.namespace.QName("", "EppBatchList");
    
    
    /**
     * Gets the "RefID" element
     */
    public java.lang.String getRefID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RefID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type xgetRefID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type)get_store().find_element_user(REFID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "RefID" element
     */
    public boolean isSetRefID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFID$0) != 0;
        }
    }
    
    /**
     * Sets the "RefID" element
     */
    public void setRefID(java.lang.String refID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFID$0);
            }
            target.setStringValue(refID);
        }
    }
    
    /**
     * Sets (as xml) the "RefID" element
     */
    public void xsetRefID(com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type refID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type)get_store().find_element_user(REFID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type)get_store().add_element_user(REFID$0);
            }
            target.set(refID);
        }
    }
    
    /**
     * Unsets the "RefID" element
     */
    public void unsetRefID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFID$0, 0);
        }
    }
    
    /**
     * Gets the "ConfirmationID" element
     */
    public java.lang.String getConfirmationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIRMATIONID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConfirmationID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetConfirmationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(CONFIRMATIONID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ConfirmationID" element
     */
    public boolean isSetConfirmationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONFIRMATIONID$2) != 0;
        }
    }
    
    /**
     * Sets the "ConfirmationID" element
     */
    public void setConfirmationID(java.lang.String confirmationID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIRMATIONID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONFIRMATIONID$2);
            }
            target.setStringValue(confirmationID);
        }
    }
    
    /**
     * Sets (as xml) the "ConfirmationID" element
     */
    public void xsetConfirmationID(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type confirmationID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(CONFIRMATIONID$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(CONFIRMATIONID$2);
            }
            target.set(confirmationID);
        }
    }
    
    /**
     * Unsets the "ConfirmationID" element
     */
    public void unsetConfirmationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONFIRMATIONID$2, 0);
        }
    }
    
    /**
     * Gets the "ModeFlag" element
     */
    public java.lang.String getModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MODEFLAG$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ModeFlag" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(MODEFLAG$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ModeFlag" element
     */
    public boolean isSetModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MODEFLAG$4) != 0;
        }
    }
    
    /**
     * Sets the "ModeFlag" element
     */
    public void setModeFlag(java.lang.String modeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MODEFLAG$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MODEFLAG$4);
            }
            target.setStringValue(modeFlag);
        }
    }
    
    /**
     * Sets (as xml) the "ModeFlag" element
     */
    public void xsetModeFlag(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type modeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(MODEFLAG$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(MODEFLAG$4);
            }
            target.set(modeFlag);
        }
    }
    
    /**
     * Unsets the "ModeFlag" element
     */
    public void unsetModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MODEFLAG$4, 0);
        }
    }
    
    /**
     * Gets the "EppBatchList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList getEppBatchList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList)get_store().find_element_user(EPPBATCHLIST$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "EppBatchList" element
     */
    public boolean isSetEppBatchList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EPPBATCHLIST$6) != 0;
        }
    }
    
    /**
     * Sets the "EppBatchList" element
     */
    public void setEppBatchList(com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList eppBatchList)
    {
        generatedSetterHelperImpl(eppBatchList, EPPBATCHLIST$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "EppBatchList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList addNewEppBatchList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList)get_store().add_element_user(EPPBATCHLIST$6);
            return target;
        }
    }
    
    /**
     * Unsets the "EppBatchList" element
     */
    public void unsetEppBatchList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EPPBATCHLIST$6, 0);
        }
    }
}
