/*
 * XML Type:  ChkNumRangeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML ChkNumRangeType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class ChkNumRangeTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType
{
    private static final long serialVersionUID = 1L;
    
    public ChkNumRangeTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHKNUMSTART$0 = 
        new javax.xml.namespace.QName("", "ChkNumStart");
    private static final javax.xml.namespace.QName CHKNUMEND$2 = 
        new javax.xml.namespace.QName("", "ChkNumEnd");
    
    
    /**
     * Gets the "ChkNumStart" element
     */
    public java.lang.String getChkNumStart()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUMSTART$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkNumStart" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetChkNumStart()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUMSTART$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkNumStart" element
     */
    public boolean isSetChkNumStart()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKNUMSTART$0) != 0;
        }
    }
    
    /**
     * Sets the "ChkNumStart" element
     */
    public void setChkNumStart(java.lang.String chkNumStart)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUMSTART$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKNUMSTART$0);
            }
            target.setStringValue(chkNumStart);
        }
    }
    
    /**
     * Sets (as xml) the "ChkNumStart" element
     */
    public void xsetChkNumStart(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type chkNumStart)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUMSTART$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(CHKNUMSTART$0);
            }
            target.set(chkNumStart);
        }
    }
    
    /**
     * Unsets the "ChkNumStart" element
     */
    public void unsetChkNumStart()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKNUMSTART$0, 0);
        }
    }
    
    /**
     * Gets the "ChkNumEnd" element
     */
    public java.lang.String getChkNumEnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUMEND$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkNumEnd" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetChkNumEnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUMEND$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkNumEnd" element
     */
    public boolean isSetChkNumEnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKNUMEND$2) != 0;
        }
    }
    
    /**
     * Sets the "ChkNumEnd" element
     */
    public void setChkNumEnd(java.lang.String chkNumEnd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUMEND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKNUMEND$2);
            }
            target.setStringValue(chkNumEnd);
        }
    }
    
    /**
     * Sets (as xml) the "ChkNumEnd" element
     */
    public void xsetChkNumEnd(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type chkNumEnd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUMEND$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(CHKNUMEND$2);
            }
            target.set(chkNumEnd);
        }
    }
    
    /**
     * Unsets the "ChkNumEnd" element
     */
    public void unsetChkNumEnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKNUMEND$2, 0);
        }
    }
}
