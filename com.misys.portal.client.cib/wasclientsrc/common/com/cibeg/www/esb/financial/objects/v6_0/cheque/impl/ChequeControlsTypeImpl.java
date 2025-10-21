/*
 * XML Type:  ChequeControlsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML ChequeControlsType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class ChequeControlsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType
{
    private static final long serialVersionUID = 1L;
    
    public ChequeControlsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AUTHFLAG$0 = 
        new javax.xml.namespace.QName("", "AUTH_FLAG");
    private static final javax.xml.namespace.QName GTSCONTROL$2 = 
        new javax.xml.namespace.QName("", "GTS_CONTROL");
    private static final javax.xml.namespace.QName FUNCTIONID$4 = 
        new javax.xml.namespace.QName("", "FUNCTIONID");
    
    
    /**
     * Gets the "AUTH_FLAG" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG.Enum getAUTHFLAG()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AUTH_FLAG" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG xgetAUTHFLAG()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG)get_store().find_element_user(AUTHFLAG$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AUTH_FLAG" element
     */
    public boolean isSetAUTHFLAG()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHFLAG$0) != 0;
        }
    }
    
    /**
     * Sets the "AUTH_FLAG" element
     */
    public void setAUTHFLAG(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG.Enum authflag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHFLAG$0);
            }
            target.setEnumValue(authflag);
        }
    }
    
    /**
     * Sets (as xml) the "AUTH_FLAG" element
     */
    public void xsetAUTHFLAG(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG authflag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG)get_store().find_element_user(AUTHFLAG$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG)get_store().add_element_user(AUTHFLAG$0);
            }
            target.set(authflag);
        }
    }
    
    /**
     * Unsets the "AUTH_FLAG" element
     */
    public void unsetAUTHFLAG()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHFLAG$0, 0);
        }
    }
    
    /**
     * Gets the "GTS_CONTROL" element
     */
    public boolean getGTSCONTROL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$2, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "GTS_CONTROL" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetGTSCONTROL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(GTSCONTROL$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "GTS_CONTROL" element
     */
    public boolean isSetGTSCONTROL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GTSCONTROL$2) != 0;
        }
    }
    
    /**
     * Sets the "GTS_CONTROL" element
     */
    public void setGTSCONTROL(boolean gtscontrol)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GTSCONTROL$2);
            }
            target.setBooleanValue(gtscontrol);
        }
    }
    
    /**
     * Sets (as xml) the "GTS_CONTROL" element
     */
    public void xsetGTSCONTROL(org.apache.xmlbeans.XmlBoolean gtscontrol)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(GTSCONTROL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(GTSCONTROL$2);
            }
            target.set(gtscontrol);
        }
    }
    
    /**
     * Unsets the "GTS_CONTROL" element
     */
    public void unsetGTSCONTROL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GTSCONTROL$2, 0);
        }
    }
    
    /**
     * Gets the "FUNCTIONID" element
     */
    public boolean getFUNCTIONID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "FUNCTIONID" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetFUNCTIONID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(FUNCTIONID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "FUNCTIONID" element
     */
    public boolean isSetFUNCTIONID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNCTIONID$4) != 0;
        }
    }
    
    /**
     * Sets the "FUNCTIONID" element
     */
    public void setFUNCTIONID(boolean functionid)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNCTIONID$4);
            }
            target.setBooleanValue(functionid);
        }
    }
    
    /**
     * Sets (as xml) the "FUNCTIONID" element
     */
    public void xsetFUNCTIONID(org.apache.xmlbeans.XmlBoolean functionid)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(FUNCTIONID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(FUNCTIONID$4);
            }
            target.set(functionid);
        }
    }
    
    /**
     * Unsets the "FUNCTIONID" element
     */
    public void unsetFUNCTIONID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNCTIONID$4, 0);
        }
    }
    /**
     * An XML AUTH_FLAG(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType$AUTHFLAG.
     */
    public static class AUTHFLAGImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG
    {
        private static final long serialVersionUID = 1L;
        
        public AUTHFLAGImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected AUTHFLAGImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
