/*
 * XML Type:  ContextRequestHeaderType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header.impl;
/**
 * An XML ContextRequestHeaderType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public class ContextRequestHeaderTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType
{
    private static final long serialVersionUID = 1L;
    
    public ContextRequestHeaderTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RQMODE$0 = 
        new javax.xml.namespace.QName("", "RqMode");
    private static final javax.xml.namespace.QName OPMODE$2 = 
        new javax.xml.namespace.QName("", "OpMode");
    private static final javax.xml.namespace.QName LANGPREF$4 = 
        new javax.xml.namespace.QName("", "LangPref");
    private static final javax.xml.namespace.QName ISRETRY$6 = 
        new javax.xml.namespace.QName("", "IsRetry");
    private static final javax.xml.namespace.QName APPLYRETRY$8 = 
        new javax.xml.namespace.QName("", "applyRetry");
    private static final javax.xml.namespace.QName RETRYCOUNT$10 = 
        new javax.xml.namespace.QName("", "retryCount");
    
    
    /**
     * Gets the "RqMode" element
     */
    public java.lang.String getRqMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RQMODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RqMode" element
     */
    public org.apache.xmlbeans.XmlString xgetRqMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RQMODE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RqMode" element
     */
    public void setRqMode(java.lang.String rqMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RQMODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RQMODE$0);
            }
            target.setStringValue(rqMode);
        }
    }
    
    /**
     * Sets (as xml) the "RqMode" element
     */
    public void xsetRqMode(org.apache.xmlbeans.XmlString rqMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RQMODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RQMODE$0);
            }
            target.set(rqMode);
        }
    }
    
    /**
     * Gets the "OpMode" element
     */
    public java.lang.String getOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPMODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpMode" element
     */
    public org.apache.xmlbeans.XmlString xgetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OPMODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OpMode" element
     */
    public boolean isSetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPMODE$2) != 0;
        }
    }
    
    /**
     * Sets the "OpMode" element
     */
    public void setOpMode(java.lang.String opMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPMODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPMODE$2);
            }
            target.setStringValue(opMode);
        }
    }
    
    /**
     * Sets (as xml) the "OpMode" element
     */
    public void xsetOpMode(org.apache.xmlbeans.XmlString opMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OPMODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OPMODE$2);
            }
            target.set(opMode);
        }
    }
    
    /**
     * Unsets the "OpMode" element
     */
    public void unsetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPMODE$2, 0);
        }
    }
    
    /**
     * Gets the "LangPref" element
     */
    public java.lang.String getLangPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGPREF$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LangPref" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref xgetLangPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref)get_store().find_element_user(LANGPREF$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LangPref" element
     */
    public boolean isSetLangPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LANGPREF$4) != 0;
        }
    }
    
    /**
     * Sets the "LangPref" element
     */
    public void setLangPref(java.lang.String langPref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGPREF$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LANGPREF$4);
            }
            target.setStringValue(langPref);
        }
    }
    
    /**
     * Sets (as xml) the "LangPref" element
     */
    public void xsetLangPref(com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref langPref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref)get_store().find_element_user(LANGPREF$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref)get_store().add_element_user(LANGPREF$4);
            }
            target.set(langPref);
        }
    }
    
    /**
     * Unsets the "LangPref" element
     */
    public void unsetLangPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LANGPREF$4, 0);
        }
    }
    
    /**
     * Gets the "IsRetry" element
     */
    public boolean getIsRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISRETRY$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsRetry" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIsRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISRETRY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsRetry" element
     */
    public boolean isSetIsRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISRETRY$6) != 0;
        }
    }
    
    /**
     * Sets the "IsRetry" element
     */
    public void setIsRetry(boolean isRetry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISRETRY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISRETRY$6);
            }
            target.setBooleanValue(isRetry);
        }
    }
    
    /**
     * Sets (as xml) the "IsRetry" element
     */
    public void xsetIsRetry(org.apache.xmlbeans.XmlBoolean isRetry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISRETRY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISRETRY$6);
            }
            target.set(isRetry);
        }
    }
    
    /**
     * Unsets the "IsRetry" element
     */
    public void unsetIsRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISRETRY$6, 0);
        }
    }
    
    /**
     * Gets the "applyRetry" element
     */
    public boolean getApplyRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYRETRY$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "applyRetry" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetApplyRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(APPLYRETRY$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "applyRetry" element
     */
    public boolean isSetApplyRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLYRETRY$8) != 0;
        }
    }
    
    /**
     * Sets the "applyRetry" element
     */
    public void setApplyRetry(boolean applyRetry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYRETRY$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLYRETRY$8);
            }
            target.setBooleanValue(applyRetry);
        }
    }
    
    /**
     * Sets (as xml) the "applyRetry" element
     */
    public void xsetApplyRetry(org.apache.xmlbeans.XmlBoolean applyRetry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(APPLYRETRY$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(APPLYRETRY$8);
            }
            target.set(applyRetry);
        }
    }
    
    /**
     * Unsets the "applyRetry" element
     */
    public void unsetApplyRetry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLYRETRY$8, 0);
        }
    }
    
    /**
     * Gets the "retryCount" element
     */
    public java.lang.String getRetryCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETRYCOUNT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "retryCount" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount xgetRetryCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount)get_store().find_element_user(RETRYCOUNT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "retryCount" element
     */
    public boolean isSetRetryCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETRYCOUNT$10) != 0;
        }
    }
    
    /**
     * Sets the "retryCount" element
     */
    public void setRetryCount(java.lang.String retryCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETRYCOUNT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETRYCOUNT$10);
            }
            target.setStringValue(retryCount);
        }
    }
    
    /**
     * Sets (as xml) the "retryCount" element
     */
    public void xsetRetryCount(com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount retryCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount)get_store().find_element_user(RETRYCOUNT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount)get_store().add_element_user(RETRYCOUNT$10);
            }
            target.set(retryCount);
        }
    }
    
    /**
     * Unsets the "retryCount" element
     */
    public void unsetRetryCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETRYCOUNT$10, 0);
        }
    }
    /**
     * An XML LangPref(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType$LangPref.
     */
    public static class LangPrefImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref
    {
        private static final long serialVersionUID = 1L;
        
        public LangPrefImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected LangPrefImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML retryCount(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType$RetryCount.
     */
    public static class RetryCountImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount
    {
        private static final long serialVersionUID = 1L;
        
        public RetryCountImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected RetryCountImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
