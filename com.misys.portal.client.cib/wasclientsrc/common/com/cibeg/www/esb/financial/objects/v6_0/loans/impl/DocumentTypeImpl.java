/*
 * XML Type:  DocumentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.DocumentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML DocumentType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DOCUMENTIDENT$0 = 
        new javax.xml.namespace.QName("", "DocumentIdent");
    private static final javax.xml.namespace.QName DOCUMENTNAME$2 = 
        new javax.xml.namespace.QName("", "DocumentName");
    private static final javax.xml.namespace.QName DOCUMENTLINK$4 = 
        new javax.xml.namespace.QName("", "DocumentLink");
    private static final javax.xml.namespace.QName DOCUMENTDESCRIPTION$6 = 
        new javax.xml.namespace.QName("", "DocumentDescription");
    
    
    /**
     * Gets the "DocumentIdent" element
     */
    public java.lang.String getDocumentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DocumentIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC7Type xgetDocumentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC7Type)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DocumentIdent" element
     */
    public void setDocumentIdent(java.lang.String documentIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOCUMENTIDENT$0);
            }
            target.setStringValue(documentIdent);
        }
    }
    
    /**
     * Sets (as xml) the "DocumentIdent" element
     */
    public void xsetDocumentIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC7Type documentIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC7Type)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC7Type)get_store().add_element_user(DOCUMENTIDENT$0);
            }
            target.set(documentIdent);
        }
    }
    
    /**
     * Gets the "DocumentName" element
     */
    public java.lang.String getDocumentName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DocumentName" element
     */
    public org.apache.xmlbeans.XmlString xgetDocumentName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOCUMENTNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DocumentName" element
     */
    public boolean isSetDocumentName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENTNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "DocumentName" element
     */
    public void setDocumentName(java.lang.String documentName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOCUMENTNAME$2);
            }
            target.setStringValue(documentName);
        }
    }
    
    /**
     * Sets (as xml) the "DocumentName" element
     */
    public void xsetDocumentName(org.apache.xmlbeans.XmlString documentName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOCUMENTNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DOCUMENTNAME$2);
            }
            target.set(documentName);
        }
    }
    
    /**
     * Unsets the "DocumentName" element
     */
    public void unsetDocumentName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENTNAME$2, 0);
        }
    }
    
    /**
     * Gets the "DocumentLink" element
     */
    public java.lang.String getDocumentLink()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTLINK$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DocumentLink" element
     */
    public org.apache.xmlbeans.XmlString xgetDocumentLink()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOCUMENTLINK$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "DocumentLink" element
     */
    public boolean isSetDocumentLink()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENTLINK$4) != 0;
        }
    }
    
    /**
     * Sets the "DocumentLink" element
     */
    public void setDocumentLink(java.lang.String documentLink)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTLINK$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOCUMENTLINK$4);
            }
            target.setStringValue(documentLink);
        }
    }
    
    /**
     * Sets (as xml) the "DocumentLink" element
     */
    public void xsetDocumentLink(org.apache.xmlbeans.XmlString documentLink)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOCUMENTLINK$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DOCUMENTLINK$4);
            }
            target.set(documentLink);
        }
    }
    
    /**
     * Unsets the "DocumentLink" element
     */
    public void unsetDocumentLink()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENTLINK$4, 0);
        }
    }
    
    /**
     * Gets the "DocumentDescription" element
     */
    public java.lang.String getDocumentDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTDESCRIPTION$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DocumentDescription" element
     */
    public org.apache.xmlbeans.XmlString xgetDocumentDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOCUMENTDESCRIPTION$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "DocumentDescription" element
     */
    public boolean isSetDocumentDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENTDESCRIPTION$6) != 0;
        }
    }
    
    /**
     * Sets the "DocumentDescription" element
     */
    public void setDocumentDescription(java.lang.String documentDescription)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTDESCRIPTION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOCUMENTDESCRIPTION$6);
            }
            target.setStringValue(documentDescription);
        }
    }
    
    /**
     * Sets (as xml) the "DocumentDescription" element
     */
    public void xsetDocumentDescription(org.apache.xmlbeans.XmlString documentDescription)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOCUMENTDESCRIPTION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DOCUMENTDESCRIPTION$6);
            }
            target.set(documentDescription);
        }
    }
    
    /**
     * Unsets the "DocumentDescription" element
     */
    public void unsetDocumentDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENTDESCRIPTION$6, 0);
        }
    }
}
