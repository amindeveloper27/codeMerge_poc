/*
 * XML Type:  ReportSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReportSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML ReportSelKeysType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class ReportSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReportSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public ReportSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REPORTIDENT$0 = 
        new javax.xml.namespace.QName("", "ReportIdent");
    private static final javax.xml.namespace.QName SUBJECTTYPE$2 = 
        new javax.xml.namespace.QName("", "SubjectType");
    private static final javax.xml.namespace.QName RESPONSETYPE$4 = 
        new javax.xml.namespace.QName("", "ResponseType");
    private static final javax.xml.namespace.QName RESPONSELANG$6 = 
        new javax.xml.namespace.QName("", "ResponseLang");
    private static final javax.xml.namespace.QName INQREASONCODE$8 = 
        new javax.xml.namespace.QName("", "InqReasonCode");
    
    
    /**
     * Gets the "ReportIdent" element
     */
    public java.lang.String getReportIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReportIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.ReportIdentOpenEnumType xgetReportIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ReportIdentOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ReportIdentOpenEnumType)get_store().find_element_user(REPORTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ReportIdent" element
     */
    public void setReportIdent(java.lang.String reportIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPORTIDENT$0);
            }
            target.setStringValue(reportIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ReportIdent" element
     */
    public void xsetReportIdent(com.cibeg.www.esb.common.v6_0.enums.ReportIdentOpenEnumType reportIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ReportIdentOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ReportIdentOpenEnumType)get_store().find_element_user(REPORTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.ReportIdentOpenEnumType)get_store().add_element_user(REPORTIDENT$0);
            }
            target.set(reportIdent);
        }
    }
    
    /**
     * Gets the "SubjectType" element
     */
    public java.lang.String getSubjectType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubjectType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.N1Type xgetSubjectType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().find_element_user(SUBJECTTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SubjectType" element
     */
    public void setSubjectType(java.lang.String subjectType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBJECTTYPE$2);
            }
            target.setStringValue(subjectType);
        }
    }
    
    /**
     * Sets (as xml) the "SubjectType" element
     */
    public void xsetSubjectType(com.cibeg.www.esb.common.v6_0.simpletypes.N1Type subjectType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().find_element_user(SUBJECTTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().add_element_user(SUBJECTTYPE$2);
            }
            target.set(subjectType);
        }
    }
    
    /**
     * Gets the "ResponseType" element
     */
    public java.lang.String getResponseType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESPONSETYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ResponseType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.N1Type xgetResponseType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().find_element_user(RESPONSETYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ResponseType" element
     */
    public void setResponseType(java.lang.String responseType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESPONSETYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESPONSETYPE$4);
            }
            target.setStringValue(responseType);
        }
    }
    
    /**
     * Sets (as xml) the "ResponseType" element
     */
    public void xsetResponseType(com.cibeg.www.esb.common.v6_0.simpletypes.N1Type responseType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().find_element_user(RESPONSETYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().add_element_user(RESPONSETYPE$4);
            }
            target.set(responseType);
        }
    }
    
    /**
     * Gets the "ResponseLang" element
     */
    public java.lang.String getResponseLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESPONSELANG$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ResponseLang" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetResponseLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(RESPONSELANG$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ResponseLang" element
     */
    public void setResponseLang(java.lang.String responseLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESPONSELANG$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESPONSELANG$6);
            }
            target.setStringValue(responseLang);
        }
    }
    
    /**
     * Sets (as xml) the "ResponseLang" element
     */
    public void xsetResponseLang(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type responseLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(RESPONSELANG$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(RESPONSELANG$6);
            }
            target.set(responseLang);
        }
    }
    
    /**
     * Gets the "InqReasonCode" element
     */
    public java.lang.String getInqReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INQREASONCODE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InqReasonCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.N1Type xgetInqReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().find_element_user(INQREASONCODE$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "InqReasonCode" element
     */
    public void setInqReasonCode(java.lang.String inqReasonCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INQREASONCODE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INQREASONCODE$8);
            }
            target.setStringValue(inqReasonCode);
        }
    }
    
    /**
     * Sets (as xml) the "InqReasonCode" element
     */
    public void xsetInqReasonCode(com.cibeg.www.esb.common.v6_0.simpletypes.N1Type inqReasonCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().find_element_user(INQREASONCODE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.N1Type)get_store().add_element_user(INQREASONCODE$8);
            }
            target.set(inqReasonCode);
        }
    }
}
