/*
 * XML Type:  AppReviewerInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.AppReviewerInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML AppReviewerInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class AppReviewerInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.AppReviewerInfoType
{
    private static final long serialVersionUID = 1L;
    
    public AppReviewerInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRESCRIDENT$0 = 
        new javax.xml.namespace.QName("", "PreScrIdent");
    private static final javax.xml.namespace.QName CREDITREVIDENT$2 = 
        new javax.xml.namespace.QName("", "CreditRevIdent");
    private static final javax.xml.namespace.QName OTH1$4 = 
        new javax.xml.namespace.QName("", "Oth1");
    private static final javax.xml.namespace.QName OTH2$6 = 
        new javax.xml.namespace.QName("", "Oth2");
    private static final javax.xml.namespace.QName OTH3$8 = 
        new javax.xml.namespace.QName("", "Oth3");
    
    
    /**
     * Gets the "PreScrIdent" element
     */
    public java.lang.String getPreScrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRESCRIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreScrIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetPreScrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(PRESCRIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PreScrIdent" element
     */
    public boolean isSetPreScrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRESCRIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "PreScrIdent" element
     */
    public void setPreScrIdent(java.lang.String preScrIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRESCRIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRESCRIDENT$0);
            }
            target.setStringValue(preScrIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PreScrIdent" element
     */
    public void xsetPreScrIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type preScrIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(PRESCRIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(PRESCRIDENT$0);
            }
            target.set(preScrIdent);
        }
    }
    
    /**
     * Unsets the "PreScrIdent" element
     */
    public void unsetPreScrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRESCRIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "CreditRevIdent" element
     */
    public java.lang.String getCreditRevIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITREVIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditRevIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetCreditRevIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CREDITREVIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditRevIdent" element
     */
    public boolean isSetCreditRevIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITREVIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "CreditRevIdent" element
     */
    public void setCreditRevIdent(java.lang.String creditRevIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITREVIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITREVIDENT$2);
            }
            target.setStringValue(creditRevIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CreditRevIdent" element
     */
    public void xsetCreditRevIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type creditRevIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CREDITREVIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CREDITREVIDENT$2);
            }
            target.set(creditRevIdent);
        }
    }
    
    /**
     * Unsets the "CreditRevIdent" element
     */
    public void unsetCreditRevIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITREVIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "Oth1" element
     */
    public java.lang.String getOth1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTH1$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Oth1" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetOth1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTH1$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Oth1" element
     */
    public boolean isSetOth1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTH1$4) != 0;
        }
    }
    
    /**
     * Sets the "Oth1" element
     */
    public void setOth1(java.lang.String oth1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTH1$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTH1$4);
            }
            target.setStringValue(oth1);
        }
    }
    
    /**
     * Sets (as xml) the "Oth1" element
     */
    public void xsetOth1(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type oth1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTH1$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(OTH1$4);
            }
            target.set(oth1);
        }
    }
    
    /**
     * Unsets the "Oth1" element
     */
    public void unsetOth1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTH1$4, 0);
        }
    }
    
    /**
     * Gets the "Oth2" element
     */
    public java.lang.String getOth2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTH2$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Oth2" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetOth2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTH2$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Oth2" element
     */
    public boolean isSetOth2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTH2$6) != 0;
        }
    }
    
    /**
     * Sets the "Oth2" element
     */
    public void setOth2(java.lang.String oth2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTH2$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTH2$6);
            }
            target.setStringValue(oth2);
        }
    }
    
    /**
     * Sets (as xml) the "Oth2" element
     */
    public void xsetOth2(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type oth2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTH2$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(OTH2$6);
            }
            target.set(oth2);
        }
    }
    
    /**
     * Unsets the "Oth2" element
     */
    public void unsetOth2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTH2$6, 0);
        }
    }
    
    /**
     * Gets the "Oth3" element
     */
    public java.lang.String getOth3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTH3$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Oth3" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetOth3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTH3$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Oth3" element
     */
    public boolean isSetOth3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTH3$8) != 0;
        }
    }
    
    /**
     * Sets the "Oth3" element
     */
    public void setOth3(java.lang.String oth3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTH3$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTH3$8);
            }
            target.setStringValue(oth3);
        }
    }
    
    /**
     * Sets (as xml) the "Oth3" element
     */
    public void xsetOth3(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type oth3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTH3$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(OTH3$8);
            }
            target.set(oth3);
        }
    }
    
    /**
     * Unsets the "Oth3" element
     */
    public void unsetOth3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTH3$8, 0);
        }
    }
}
