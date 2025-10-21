/*
 * An XML document type.
 * Localname: GetMT940Message
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetMT940MessageDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one GetMT940Message(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetMT940MessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetMT940MessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetMT940MessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETMT940MESSAGE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "GetMT940Message");
    
    
    /**
     * Gets the "GetMT940Message" element
     */
    public org.tempuri.GetMT940MessageDocument.GetMT940Message getGetMT940Message()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetMT940MessageDocument.GetMT940Message target = null;
            target = (org.tempuri.GetMT940MessageDocument.GetMT940Message)get_store().find_element_user(GETMT940MESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "GetMT940Message" element
     */
    public void setGetMT940Message(org.tempuri.GetMT940MessageDocument.GetMT940Message getMT940Message)
    {
        generatedSetterHelperImpl(getMT940Message, GETMT940MESSAGE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "GetMT940Message" element
     */
    public org.tempuri.GetMT940MessageDocument.GetMT940Message addNewGetMT940Message()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetMT940MessageDocument.GetMT940Message target = null;
            target = (org.tempuri.GetMT940MessageDocument.GetMT940Message)get_store().add_element_user(GETMT940MESSAGE$0);
            return target;
        }
    }
    /**
     * An XML GetMT940Message(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetMT940MessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetMT940MessageDocument.GetMT940Message
    {
        private static final long serialVersionUID = 1L;
        
        public GetMT940MessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ACCOUNTNO$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "accountNo");
        private static final javax.xml.namespace.QName DATEFROM$2 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "DateFrom");
        private static final javax.xml.namespace.QName DATETO$4 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "DateTo");
        
        
        /**
         * Gets the "accountNo" element
         */
        public java.lang.String getAccountNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "accountNo" element
         */
        public org.apache.xmlbeans.XmlString xgetAccountNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTNO$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "accountNo" element
         */
        public boolean isSetAccountNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCOUNTNO$0) != 0;
            }
        }
        
        /**
         * Sets the "accountNo" element
         */
        public void setAccountNo(java.lang.String accountNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNO$0);
                }
                target.setStringValue(accountNo);
            }
        }
        
        /**
         * Sets (as xml) the "accountNo" element
         */
        public void xsetAccountNo(org.apache.xmlbeans.XmlString accountNo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTNO$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTNO$0);
                }
                target.set(accountNo);
            }
        }
        
        /**
         * Unsets the "accountNo" element
         */
        public void unsetAccountNo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCOUNTNO$0, 0);
            }
        }
        
        /**
         * Gets the "DateFrom" element
         */
        public java.lang.String getDateFrom()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATEFROM$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DateFrom" element
         */
        public org.apache.xmlbeans.XmlString xgetDateFrom()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DATEFROM$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "DateFrom" element
         */
        public boolean isSetDateFrom()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(DATEFROM$2) != 0;
            }
        }
        
        /**
         * Sets the "DateFrom" element
         */
        public void setDateFrom(java.lang.String dateFrom)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATEFROM$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DATEFROM$2);
                }
                target.setStringValue(dateFrom);
            }
        }
        
        /**
         * Sets (as xml) the "DateFrom" element
         */
        public void xsetDateFrom(org.apache.xmlbeans.XmlString dateFrom)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DATEFROM$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DATEFROM$2);
                }
                target.set(dateFrom);
            }
        }
        
        /**
         * Unsets the "DateFrom" element
         */
        public void unsetDateFrom()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(DATEFROM$2, 0);
            }
        }
        
        /**
         * Gets the "DateTo" element
         */
        public java.lang.String getDateTo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATETO$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DateTo" element
         */
        public org.apache.xmlbeans.XmlString xgetDateTo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DATETO$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "DateTo" element
         */
        public boolean isSetDateTo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(DATETO$4) != 0;
            }
        }
        
        /**
         * Sets the "DateTo" element
         */
        public void setDateTo(java.lang.String dateTo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATETO$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DATETO$4);
                }
                target.setStringValue(dateTo);
            }
        }
        
        /**
         * Sets (as xml) the "DateTo" element
         */
        public void xsetDateTo(org.apache.xmlbeans.XmlString dateTo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DATETO$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DATETO$4);
                }
                target.set(dateTo);
            }
        }
        
        /**
         * Unsets the "DateTo" element
         */
        public void unsetDateTo()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(DATETO$4, 0);
            }
        }
    }
}
