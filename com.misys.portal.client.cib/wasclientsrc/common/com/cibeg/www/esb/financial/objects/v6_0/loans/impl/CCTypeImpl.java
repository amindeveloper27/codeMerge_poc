/*
 * XML Type:  CCType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.CCType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML CCType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class CCTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.CCType
{
    private static final long serialVersionUID = 1L;
    
    public CCTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CCNUM$0 = 
        new javax.xml.namespace.QName("", "CCNum");
    private static final javax.xml.namespace.QName CCCCY$2 = 
        new javax.xml.namespace.QName("", "CCCcy");
    private static final javax.xml.namespace.QName CCPERCENTAGE$4 = 
        new javax.xml.namespace.QName("", "CCPercentage");
    private static final javax.xml.namespace.QName CCAMT$6 = 
        new javax.xml.namespace.QName("", "CCAmt");
    
    
    /**
     * Gets the "CCNum" element
     */
    public java.lang.String getCCNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CCNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetCCNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CCNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CCNum" element
     */
    public boolean isSetCCNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "CCNum" element
     */
    public void setCCNum(java.lang.String ccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCNUM$0);
            }
            target.setStringValue(ccNum);
        }
    }
    
    /**
     * Sets (as xml) the "CCNum" element
     */
    public void xsetCCNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type ccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CCNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CCNUM$0);
            }
            target.set(ccNum);
        }
    }
    
    /**
     * Unsets the "CCNum" element
     */
    public void unsetCCNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCNUM$0, 0);
        }
    }
    
    /**
     * Gets the "CCCcy" element
     */
    public java.lang.String getCCCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCCCY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CCCcy" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetCCCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CCCCY$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CCCcy" element
     */
    public boolean isSetCCCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCCCY$2) != 0;
        }
    }
    
    /**
     * Sets the "CCCcy" element
     */
    public void setCCCcy(java.lang.String ccCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCCCY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCCCY$2);
            }
            target.setStringValue(ccCcy);
        }
    }
    
    /**
     * Sets (as xml) the "CCCcy" element
     */
    public void xsetCCCcy(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type ccCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CCCCY$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CCCCY$2);
            }
            target.set(ccCcy);
        }
    }
    
    /**
     * Unsets the "CCCcy" element
     */
    public void unsetCCCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCCCY$2, 0);
        }
    }
    
    /**
     * Gets the "CCPercentage" element
     */
    public java.lang.String getCCPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCPERCENTAGE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CCPercentage" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetCCPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(CCPERCENTAGE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CCPercentage" element
     */
    public boolean isSetCCPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCPERCENTAGE$4) != 0;
        }
    }
    
    /**
     * Sets the "CCPercentage" element
     */
    public void setCCPercentage(java.lang.String ccPercentage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCPERCENTAGE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCPERCENTAGE$4);
            }
            target.setStringValue(ccPercentage);
        }
    }
    
    /**
     * Sets (as xml) the "CCPercentage" element
     */
    public void xsetCCPercentage(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type ccPercentage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(CCPERCENTAGE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(CCPERCENTAGE$4);
            }
            target.set(ccPercentage);
        }
    }
    
    /**
     * Unsets the "CCPercentage" element
     */
    public void unsetCCPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCPERCENTAGE$4, 0);
        }
    }
    
    /**
     * Gets the "CCAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCCAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CCAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CCAmt" element
     */
    public boolean isSetCCAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "CCAmt" element
     */
    public void setCCAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType ccAmt)
    {
        generatedSetterHelperImpl(ccAmt, CCAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CCAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCCAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CCAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CCAmt" element
     */
    public void unsetCCAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCAMT$6, 0);
        }
    }
}
