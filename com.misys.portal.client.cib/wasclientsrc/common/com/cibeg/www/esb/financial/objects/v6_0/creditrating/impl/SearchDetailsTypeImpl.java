/*
 * XML Type:  SearchDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.SearchDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML SearchDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class SearchDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.SearchDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public SearchDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCORE$0 = 
        new javax.xml.namespace.QName("", "Score");
    private static final javax.xml.namespace.QName SCOREIMAGE$2 = 
        new javax.xml.namespace.QName("", "ScoreImage");
    private static final javax.xml.namespace.QName REPORTDATE$4 = 
        new javax.xml.namespace.QName("", "ReportDate");
    private static final javax.xml.namespace.QName REPORTTYPE$6 = 
        new javax.xml.namespace.QName("", "ReportType");
    private static final javax.xml.namespace.QName USERID$8 = 
        new javax.xml.namespace.QName("", "UserId");
    private static final javax.xml.namespace.QName SEARCHNAME$10 = 
        new javax.xml.namespace.QName("", "SearchName");
    private static final javax.xml.namespace.QName SEARCHBIRTHDT$12 = 
        new javax.xml.namespace.QName("", "SearchBirthDt");
    private static final javax.xml.namespace.QName SEARCHID$14 = 
        new javax.xml.namespace.QName("", "SearchId");
    private static final javax.xml.namespace.QName REASONLIST$16 = 
        new javax.xml.namespace.QName("", "ReasonList");
    
    
    /**
     * Gets the "Score" element
     */
    public java.lang.String getScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCORE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Score" element
     */
    public org.apache.xmlbeans.XmlString xgetScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCORE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Score" element
     */
    public boolean isSetScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCORE$0) != 0;
        }
    }
    
    /**
     * Sets the "Score" element
     */
    public void setScore(java.lang.String score)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCORE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCORE$0);
            }
            target.setStringValue(score);
        }
    }
    
    /**
     * Sets (as xml) the "Score" element
     */
    public void xsetScore(org.apache.xmlbeans.XmlString score)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCORE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SCORE$0);
            }
            target.set(score);
        }
    }
    
    /**
     * Unsets the "Score" element
     */
    public void unsetScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCORE$0, 0);
        }
    }
    
    /**
     * Gets the "ScoreImage" element
     */
    public java.lang.String getScoreImage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCOREIMAGE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ScoreImage" element
     */
    public org.apache.xmlbeans.XmlString xgetScoreImage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCOREIMAGE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ScoreImage" element
     */
    public boolean isSetScoreImage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCOREIMAGE$2) != 0;
        }
    }
    
    /**
     * Sets the "ScoreImage" element
     */
    public void setScoreImage(java.lang.String scoreImage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCOREIMAGE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCOREIMAGE$2);
            }
            target.setStringValue(scoreImage);
        }
    }
    
    /**
     * Sets (as xml) the "ScoreImage" element
     */
    public void xsetScoreImage(org.apache.xmlbeans.XmlString scoreImage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCOREIMAGE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SCOREIMAGE$2);
            }
            target.set(scoreImage);
        }
    }
    
    /**
     * Unsets the "ScoreImage" element
     */
    public void unsetScoreImage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCOREIMAGE$2, 0);
        }
    }
    
    /**
     * Gets the "ReportDate" element
     */
    public java.lang.String getReportDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTDATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReportDate" element
     */
    public org.apache.xmlbeans.XmlString xgetReportDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORTDATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReportDate" element
     */
    public boolean isSetReportDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPORTDATE$4) != 0;
        }
    }
    
    /**
     * Sets the "ReportDate" element
     */
    public void setReportDate(java.lang.String reportDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTDATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPORTDATE$4);
            }
            target.setStringValue(reportDate);
        }
    }
    
    /**
     * Sets (as xml) the "ReportDate" element
     */
    public void xsetReportDate(org.apache.xmlbeans.XmlString reportDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORTDATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPORTDATE$4);
            }
            target.set(reportDate);
        }
    }
    
    /**
     * Unsets the "ReportDate" element
     */
    public void unsetReportDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPORTDATE$4, 0);
        }
    }
    
    /**
     * Gets the "ReportType" element
     */
    public java.lang.String getReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReportType" element
     */
    public org.apache.xmlbeans.XmlString xgetReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORTTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReportType" element
     */
    public boolean isSetReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPORTTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "ReportType" element
     */
    public void setReportType(java.lang.String reportType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPORTTYPE$6);
            }
            target.setStringValue(reportType);
        }
    }
    
    /**
     * Sets (as xml) the "ReportType" element
     */
    public void xsetReportType(org.apache.xmlbeans.XmlString reportType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPORTTYPE$6);
            }
            target.set(reportType);
        }
    }
    
    /**
     * Unsets the "ReportType" element
     */
    public void unsetReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPORTTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "UserId" element
     */
    public java.lang.String getUserId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "UserId" element
     */
    public org.apache.xmlbeans.XmlString xgetUserId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(USERID$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "UserId" element
     */
    public boolean isSetUserId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(USERID$8) != 0;
        }
    }
    
    /**
     * Sets the "UserId" element
     */
    public void setUserId(java.lang.String userId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USERID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USERID$8);
            }
            target.setStringValue(userId);
        }
    }
    
    /**
     * Sets (as xml) the "UserId" element
     */
    public void xsetUserId(org.apache.xmlbeans.XmlString userId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(USERID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(USERID$8);
            }
            target.set(userId);
        }
    }
    
    /**
     * Unsets the "UserId" element
     */
    public void unsetUserId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(USERID$8, 0);
        }
    }
    
    /**
     * Gets the "SearchName" element
     */
    public java.lang.String getSearchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEARCHNAME$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SearchName" element
     */
    public org.apache.xmlbeans.XmlString xgetSearchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEARCHNAME$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "SearchName" element
     */
    public boolean isSetSearchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEARCHNAME$10) != 0;
        }
    }
    
    /**
     * Sets the "SearchName" element
     */
    public void setSearchName(java.lang.String searchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEARCHNAME$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEARCHNAME$10);
            }
            target.setStringValue(searchName);
        }
    }
    
    /**
     * Sets (as xml) the "SearchName" element
     */
    public void xsetSearchName(org.apache.xmlbeans.XmlString searchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEARCHNAME$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SEARCHNAME$10);
            }
            target.set(searchName);
        }
    }
    
    /**
     * Unsets the "SearchName" element
     */
    public void unsetSearchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEARCHNAME$10, 0);
        }
    }
    
    /**
     * Gets the "SearchBirthDt" element
     */
    public java.lang.String getSearchBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEARCHBIRTHDT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SearchBirthDt" element
     */
    public org.apache.xmlbeans.XmlString xgetSearchBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEARCHBIRTHDT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "SearchBirthDt" element
     */
    public boolean isSetSearchBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEARCHBIRTHDT$12) != 0;
        }
    }
    
    /**
     * Sets the "SearchBirthDt" element
     */
    public void setSearchBirthDt(java.lang.String searchBirthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEARCHBIRTHDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEARCHBIRTHDT$12);
            }
            target.setStringValue(searchBirthDt);
        }
    }
    
    /**
     * Sets (as xml) the "SearchBirthDt" element
     */
    public void xsetSearchBirthDt(org.apache.xmlbeans.XmlString searchBirthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEARCHBIRTHDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SEARCHBIRTHDT$12);
            }
            target.set(searchBirthDt);
        }
    }
    
    /**
     * Unsets the "SearchBirthDt" element
     */
    public void unsetSearchBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEARCHBIRTHDT$12, 0);
        }
    }
    
    /**
     * Gets the "SearchId" element
     */
    public java.lang.String getSearchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEARCHID$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SearchId" element
     */
    public org.apache.xmlbeans.XmlString xgetSearchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEARCHID$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "SearchId" element
     */
    public boolean isSetSearchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEARCHID$14) != 0;
        }
    }
    
    /**
     * Sets the "SearchId" element
     */
    public void setSearchId(java.lang.String searchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEARCHID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEARCHID$14);
            }
            target.setStringValue(searchId);
        }
    }
    
    /**
     * Sets (as xml) the "SearchId" element
     */
    public void xsetSearchId(org.apache.xmlbeans.XmlString searchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEARCHID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SEARCHID$14);
            }
            target.set(searchId);
        }
    }
    
    /**
     * Unsets the "SearchId" element
     */
    public void unsetSearchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEARCHID$14, 0);
        }
    }
    
    /**
     * Gets the "ReasonList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType getReasonList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType)get_store().find_element_user(REASONLIST$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ReasonList" element
     */
    public boolean isSetReasonList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REASONLIST$16) != 0;
        }
    }
    
    /**
     * Sets the "ReasonList" element
     */
    public void setReasonList(com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType reasonList)
    {
        generatedSetterHelperImpl(reasonList, REASONLIST$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ReasonList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType addNewReasonList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType)get_store().add_element_user(REASONLIST$16);
            return target;
        }
    }
    
    /**
     * Unsets the "ReasonList" element
     */
    public void unsetReasonList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REASONLIST$16, 0);
        }
    }
}
