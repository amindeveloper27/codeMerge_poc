/*
 * XML Type:  MatchedRecordsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.MatchedRecordsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML MatchedRecordsType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class MatchedRecordsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.MatchedRecordsType
{
    private static final long serialVersionUID = 1L;
    
    public MatchedRecordsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NAME$0 = 
        new javax.xml.namespace.QName("", "Name");
    private static final javax.xml.namespace.QName CONFIDENCESCORE$2 = 
        new javax.xml.namespace.QName("", "ConfidenceScore");
    private static final javax.xml.namespace.QName LEGALIDENTLIST$4 = 
        new javax.xml.namespace.QName("", "LegalIdentList");
    private static final javax.xml.namespace.QName SURROGATELIST$6 = 
        new javax.xml.namespace.QName("", "SurrogateList");
    private static final javax.xml.namespace.QName APPLICATIONNUM$8 = 
        new javax.xml.namespace.QName("", "ApplicationNum");
    private static final javax.xml.namespace.QName APPLICATIONDT$10 = 
        new javax.xml.namespace.QName("", "ApplicationDt");
    
    
    /**
     * Gets the "Name" element
     */
    public java.lang.String getName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name" element
     */
    public org.apache.xmlbeans.XmlString xgetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAME$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Name" element
     */
    public void setName(java.lang.String name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    /**
     * Sets (as xml) the "Name" element
     */
    public void xsetName(org.apache.xmlbeans.XmlString name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NAME$0);
            }
            target.set(name);
        }
    }
    
    /**
     * Gets the "ConfidenceScore" element
     */
    public java.lang.String getConfidenceScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIDENCESCORE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConfidenceScore" element
     */
    public org.apache.xmlbeans.XmlString xgetConfidenceScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONFIDENCESCORE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ConfidenceScore" element
     */
    public void setConfidenceScore(java.lang.String confidenceScore)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIDENCESCORE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONFIDENCESCORE$2);
            }
            target.setStringValue(confidenceScore);
        }
    }
    
    /**
     * Sets (as xml) the "ConfidenceScore" element
     */
    public void xsetConfidenceScore(org.apache.xmlbeans.XmlString confidenceScore)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONFIDENCESCORE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONFIDENCESCORE$2);
            }
            target.set(confidenceScore);
        }
    }
    
    /**
     * Gets the "LegalIdentList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType getLegalIdentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType)get_store().find_element_user(LEGALIDENTLIST$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentList" element
     */
    public boolean isSetLegalIdentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTLIST$4) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentList" element
     */
    public void setLegalIdentList(com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType legalIdentList)
    {
        generatedSetterHelperImpl(legalIdentList, LEGALIDENTLIST$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdentList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType addNewLegalIdentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType)get_store().add_element_user(LEGALIDENTLIST$4);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdentList" element
     */
    public void unsetLegalIdentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTLIST$4, 0);
        }
    }
    
    /**
     * Gets the "SurrogateList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType getSurrogateList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType)get_store().find_element_user(SURROGATELIST$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SurrogateList" element
     */
    public boolean isSetSurrogateList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SURROGATELIST$6) != 0;
        }
    }
    
    /**
     * Sets the "SurrogateList" element
     */
    public void setSurrogateList(com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType surrogateList)
    {
        generatedSetterHelperImpl(surrogateList, SURROGATELIST$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SurrogateList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType addNewSurrogateList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType)get_store().add_element_user(SURROGATELIST$6);
            return target;
        }
    }
    
    /**
     * Unsets the "SurrogateList" element
     */
    public void unsetSurrogateList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SURROGATELIST$6, 0);
        }
    }
    
    /**
     * Gets the "ApplicationNum" element
     */
    public java.lang.String getApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUM$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(APPLICATIONNUM$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationNum" element
     */
    public boolean isSetApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONNUM$8) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationNum" element
     */
    public void setApplicationNum(java.lang.String applicationNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONNUM$8);
            }
            target.setStringValue(applicationNum);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationNum" element
     */
    public void xsetApplicationNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type applicationNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(APPLICATIONNUM$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().add_element_user(APPLICATIONNUM$8);
            }
            target.set(applicationNum);
        }
    }
    
    /**
     * Unsets the "ApplicationNum" element
     */
    public void unsetApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONNUM$8, 0);
        }
    }
    
    /**
     * Gets the "ApplicationDt" element
     */
    public java.lang.String getApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationDt" element
     */
    public org.apache.xmlbeans.XmlString xgetApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPLICATIONDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationDt" element
     */
    public boolean isSetApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONDT$10) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationDt" element
     */
    public void setApplicationDt(java.lang.String applicationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONDT$10);
            }
            target.setStringValue(applicationDt);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationDt" element
     */
    public void xsetApplicationDt(org.apache.xmlbeans.XmlString applicationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPLICATIONDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(APPLICATIONDT$10);
            }
            target.set(applicationDt);
        }
    }
    
    /**
     * Unsets the "ApplicationDt" element
     */
    public void unsetApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONDT$10, 0);
        }
    }
}
