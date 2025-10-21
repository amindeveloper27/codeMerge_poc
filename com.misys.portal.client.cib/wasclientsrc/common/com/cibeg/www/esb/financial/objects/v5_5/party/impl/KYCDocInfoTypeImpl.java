/*
 * XML Type:  KYCDocInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.KYCDocInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML KYCDocInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class KYCDocInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.KYCDocInfoType
{
    private static final long serialVersionUID = 1L;
    
    public KYCDocInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONTACTDT$0 = 
        new javax.xml.namespace.QName("", "ContactDt");
    private static final javax.xml.namespace.QName INTRODUCER$2 = 
        new javax.xml.namespace.QName("", "Introducer");
    private static final javax.xml.namespace.QName KYCRELATIONSHIP$4 = 
        new javax.xml.namespace.QName("", "KycRelationship");
    private static final javax.xml.namespace.QName KYCCOMMPLETEFLAG$6 = 
        new javax.xml.namespace.QName("", "KycCommpleteFlag");
    private static final javax.xml.namespace.QName KYCREVIEWDT$8 = 
        new javax.xml.namespace.QName("", "KycReviewDt");
    private static final javax.xml.namespace.QName KYCNEXTREVIEWINFO$10 = 
        new javax.xml.namespace.QName("", "KycNextReviewInfo");
    private static final javax.xml.namespace.QName SUITREVIEWDT$12 = 
        new javax.xml.namespace.QName("", "SuitReviewDt");
    private static final javax.xml.namespace.QName SUITNEXTREVIEWINFO$14 = 
        new javax.xml.namespace.QName("", "SuitNextReviewInfo");
    private static final javax.xml.namespace.QName RISKINFO$16 = 
        new javax.xml.namespace.QName("", "RiskInfo");
    private static final javax.xml.namespace.QName AMLINFO$18 = 
        new javax.xml.namespace.QName("", "AMLInfo");
    private static final javax.xml.namespace.QName COMPANYLETTERIND$20 = 
        new javax.xml.namespace.QName("", "CompanyLetterInd");
    private static final javax.xml.namespace.QName SPECIALNATUREACCTIND$22 = 
        new javax.xml.namespace.QName("", "SpecialNatureAcctInd");
    private static final javax.xml.namespace.QName COMPLIANCEAPPRIND$24 = 
        new javax.xml.namespace.QName("", "ComplianceApprInd");
    private static final javax.xml.namespace.QName NAGATIVECHKIND$26 = 
        new javax.xml.namespace.QName("", "NagativeChkInd");
    private static final javax.xml.namespace.QName CALCRISKCLASS$28 = 
        new javax.xml.namespace.QName("", "CalcRiskClass");
    private static final javax.xml.namespace.QName MANUALRISKCLASS$30 = 
        new javax.xml.namespace.QName("", "ManualRiskClass");
    private static final javax.xml.namespace.QName OVERRIDEREASON$32 = 
        new javax.xml.namespace.QName("", "OverrideReason");
    
    
    /**
     * Gets the "ContactDt" element
     */
    public java.util.Calendar getContactDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTDT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ContactDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetContactDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(CONTACTDT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ContactDt" element
     */
    public boolean isSetContactDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTDT$0) != 0;
        }
    }
    
    /**
     * Sets the "ContactDt" element
     */
    public void setContactDt(java.util.Calendar contactDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTDT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTACTDT$0);
            }
            target.setCalendarValue(contactDt);
        }
    }
    
    /**
     * Sets (as xml) the "ContactDt" element
     */
    public void xsetContactDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType contactDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(CONTACTDT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(CONTACTDT$0);
            }
            target.set(contactDt);
        }
    }
    
    /**
     * Unsets the "ContactDt" element
     */
    public void unsetContactDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTDT$0, 0);
        }
    }
    
    /**
     * Gets the "Introducer" element
     */
    public java.lang.String getIntroducer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRODUCER$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Introducer" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetIntroducer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(INTRODUCER$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Introducer" element
     */
    public boolean isSetIntroducer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRODUCER$2) != 0;
        }
    }
    
    /**
     * Sets the "Introducer" element
     */
    public void setIntroducer(java.lang.String introducer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRODUCER$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRODUCER$2);
            }
            target.setStringValue(introducer);
        }
    }
    
    /**
     * Sets (as xml) the "Introducer" element
     */
    public void xsetIntroducer(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type introducer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(INTRODUCER$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(INTRODUCER$2);
            }
            target.set(introducer);
        }
    }
    
    /**
     * Unsets the "Introducer" element
     */
    public void unsetIntroducer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRODUCER$2, 0);
        }
    }
    
    /**
     * Gets the "KycRelationship" element
     */
    public java.lang.String getKycRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(KYCRELATIONSHIP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "KycRelationship" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetKycRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(KYCRELATIONSHIP$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "KycRelationship" element
     */
    public boolean isSetKycRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(KYCRELATIONSHIP$4) != 0;
        }
    }
    
    /**
     * Sets the "KycRelationship" element
     */
    public void setKycRelationship(java.lang.String kycRelationship)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(KYCRELATIONSHIP$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(KYCRELATIONSHIP$4);
            }
            target.setStringValue(kycRelationship);
        }
    }
    
    /**
     * Sets (as xml) the "KycRelationship" element
     */
    public void xsetKycRelationship(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type kycRelationship)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(KYCRELATIONSHIP$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(KYCRELATIONSHIP$4);
            }
            target.set(kycRelationship);
        }
    }
    
    /**
     * Unsets the "KycRelationship" element
     */
    public void unsetKycRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(KYCRELATIONSHIP$4, 0);
        }
    }
    
    /**
     * Gets the "KycCommpleteFlag" element
     */
    public java.lang.String getKycCommpleteFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(KYCCOMMPLETEFLAG$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "KycCommpleteFlag" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetKycCommpleteFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(KYCCOMMPLETEFLAG$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "KycCommpleteFlag" element
     */
    public boolean isSetKycCommpleteFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(KYCCOMMPLETEFLAG$6) != 0;
        }
    }
    
    /**
     * Sets the "KycCommpleteFlag" element
     */
    public void setKycCommpleteFlag(java.lang.String kycCommpleteFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(KYCCOMMPLETEFLAG$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(KYCCOMMPLETEFLAG$6);
            }
            target.setStringValue(kycCommpleteFlag);
        }
    }
    
    /**
     * Sets (as xml) the "KycCommpleteFlag" element
     */
    public void xsetKycCommpleteFlag(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type kycCommpleteFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(KYCCOMMPLETEFLAG$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().add_element_user(KYCCOMMPLETEFLAG$6);
            }
            target.set(kycCommpleteFlag);
        }
    }
    
    /**
     * Unsets the "KycCommpleteFlag" element
     */
    public void unsetKycCommpleteFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(KYCCOMMPLETEFLAG$6, 0);
        }
    }
    
    /**
     * Gets the "KycReviewDt" element
     */
    public java.util.Calendar getKycReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(KYCREVIEWDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "KycReviewDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetKycReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(KYCREVIEWDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "KycReviewDt" element
     */
    public boolean isSetKycReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(KYCREVIEWDT$8) != 0;
        }
    }
    
    /**
     * Sets the "KycReviewDt" element
     */
    public void setKycReviewDt(java.util.Calendar kycReviewDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(KYCREVIEWDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(KYCREVIEWDT$8);
            }
            target.setCalendarValue(kycReviewDt);
        }
    }
    
    /**
     * Sets (as xml) the "KycReviewDt" element
     */
    public void xsetKycReviewDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType kycReviewDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(KYCREVIEWDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(KYCREVIEWDT$8);
            }
            target.set(kycReviewDt);
        }
    }
    
    /**
     * Unsets the "KycReviewDt" element
     */
    public void unsetKycReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(KYCREVIEWDT$8, 0);
        }
    }
    
    /**
     * Gets array of all "KycNextReviewInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[] getKycNextReviewInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(KYCNEXTREVIEWINFO$10, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[] result = new com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "KycNextReviewInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType getKycNextReviewInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType)get_store().find_element_user(KYCNEXTREVIEWINFO$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "KycNextReviewInfo" element
     */
    public int sizeOfKycNextReviewInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(KYCNEXTREVIEWINFO$10);
        }
    }
    
    /**
     * Sets array of all "KycNextReviewInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setKycNextReviewInfoArray(com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[] kycNextReviewInfoArray)
    {
        check_orphaned();
        arraySetterHelper(kycNextReviewInfoArray, KYCNEXTREVIEWINFO$10);
    }
    
    /**
     * Sets ith "KycNextReviewInfo" element
     */
    public void setKycNextReviewInfoArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType kycNextReviewInfo)
    {
        generatedSetterHelperImpl(kycNextReviewInfo, KYCNEXTREVIEWINFO$10, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "KycNextReviewInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType insertNewKycNextReviewInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType)get_store().insert_element_user(KYCNEXTREVIEWINFO$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "KycNextReviewInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType addNewKycNextReviewInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType)get_store().add_element_user(KYCNEXTREVIEWINFO$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "KycNextReviewInfo" element
     */
    public void removeKycNextReviewInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(KYCNEXTREVIEWINFO$10, i);
        }
    }
    
    /**
     * Gets the "SuitReviewDt" element
     */
    public java.util.Calendar getSuitReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUITREVIEWDT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "SuitReviewDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetSuitReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(SUITREVIEWDT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "SuitReviewDt" element
     */
    public boolean isSetSuitReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUITREVIEWDT$12) != 0;
        }
    }
    
    /**
     * Sets the "SuitReviewDt" element
     */
    public void setSuitReviewDt(java.util.Calendar suitReviewDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUITREVIEWDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUITREVIEWDT$12);
            }
            target.setCalendarValue(suitReviewDt);
        }
    }
    
    /**
     * Sets (as xml) the "SuitReviewDt" element
     */
    public void xsetSuitReviewDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType suitReviewDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(SUITREVIEWDT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(SUITREVIEWDT$12);
            }
            target.set(suitReviewDt);
        }
    }
    
    /**
     * Unsets the "SuitReviewDt" element
     */
    public void unsetSuitReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUITREVIEWDT$12, 0);
        }
    }
    
    /**
     * Gets array of all "SuitNextReviewInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[] getSuitNextReviewInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SUITNEXTREVIEWINFO$14, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[] result = new com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SuitNextReviewInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType getSuitNextReviewInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType)get_store().find_element_user(SUITNEXTREVIEWINFO$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SuitNextReviewInfo" element
     */
    public int sizeOfSuitNextReviewInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUITNEXTREVIEWINFO$14);
        }
    }
    
    /**
     * Sets array of all "SuitNextReviewInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setSuitNextReviewInfoArray(com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType[] suitNextReviewInfoArray)
    {
        check_orphaned();
        arraySetterHelper(suitNextReviewInfoArray, SUITNEXTREVIEWINFO$14);
    }
    
    /**
     * Sets ith "SuitNextReviewInfo" element
     */
    public void setSuitNextReviewInfoArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType suitNextReviewInfo)
    {
        generatedSetterHelperImpl(suitNextReviewInfo, SUITNEXTREVIEWINFO$14, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SuitNextReviewInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType insertNewSuitNextReviewInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType)get_store().insert_element_user(SUITNEXTREVIEWINFO$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SuitNextReviewInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType addNewSuitNextReviewInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NextReviewInfoType)get_store().add_element_user(SUITNEXTREVIEWINFO$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "SuitNextReviewInfo" element
     */
    public void removeSuitNextReviewInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUITNEXTREVIEWINFO$14, i);
        }
    }
    
    /**
     * Gets array of all "RiskInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType[] getRiskInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RISKINFO$16, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType[] result = new com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RiskInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType getRiskInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType)get_store().find_element_user(RISKINFO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RiskInfo" element
     */
    public int sizeOfRiskInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RISKINFO$16);
        }
    }
    
    /**
     * Sets array of all "RiskInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRiskInfoArray(com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType[] riskInfoArray)
    {
        check_orphaned();
        arraySetterHelper(riskInfoArray, RISKINFO$16);
    }
    
    /**
     * Sets ith "RiskInfo" element
     */
    public void setRiskInfoArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType riskInfo)
    {
        generatedSetterHelperImpl(riskInfo, RISKINFO$16, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RiskInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType insertNewRiskInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType)get_store().insert_element_user(RISKINFO$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RiskInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType addNewRiskInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType)get_store().add_element_user(RISKINFO$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "RiskInfo" element
     */
    public void removeRiskInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RISKINFO$16, i);
        }
    }
    
    /**
     * Gets the "AMLInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType getAMLInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType)get_store().find_element_user(AMLINFO$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AMLInfo" element
     */
    public boolean isSetAMLInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMLINFO$18) != 0;
        }
    }
    
    /**
     * Sets the "AMLInfo" element
     */
    public void setAMLInfo(com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType amlInfo)
    {
        generatedSetterHelperImpl(amlInfo, AMLINFO$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AMLInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType addNewAMLInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType)get_store().add_element_user(AMLINFO$18);
            return target;
        }
    }
    
    /**
     * Unsets the "AMLInfo" element
     */
    public void unsetAMLInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMLINFO$18, 0);
        }
    }
    
    /**
     * Gets the "CompanyLetterInd" element
     */
    public boolean getCompanyLetterInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYLETTERIND$20, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompanyLetterInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCompanyLetterInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPANYLETTERIND$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompanyLetterInd" element
     */
    public boolean isSetCompanyLetterInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYLETTERIND$20) != 0;
        }
    }
    
    /**
     * Sets the "CompanyLetterInd" element
     */
    public void setCompanyLetterInd(boolean companyLetterInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYLETTERIND$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYLETTERIND$20);
            }
            target.setBooleanValue(companyLetterInd);
        }
    }
    
    /**
     * Sets (as xml) the "CompanyLetterInd" element
     */
    public void xsetCompanyLetterInd(org.apache.xmlbeans.XmlBoolean companyLetterInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPANYLETTERIND$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(COMPANYLETTERIND$20);
            }
            target.set(companyLetterInd);
        }
    }
    
    /**
     * Unsets the "CompanyLetterInd" element
     */
    public void unsetCompanyLetterInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYLETTERIND$20, 0);
        }
    }
    
    /**
     * Gets the "SpecialNatureAcctInd" element
     */
    public boolean getSpecialNatureAcctInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALNATUREACCTIND$22, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SpecialNatureAcctInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSpecialNatureAcctInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SPECIALNATUREACCTIND$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "SpecialNatureAcctInd" element
     */
    public boolean isSetSpecialNatureAcctInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPECIALNATUREACCTIND$22) != 0;
        }
    }
    
    /**
     * Sets the "SpecialNatureAcctInd" element
     */
    public void setSpecialNatureAcctInd(boolean specialNatureAcctInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALNATUREACCTIND$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SPECIALNATUREACCTIND$22);
            }
            target.setBooleanValue(specialNatureAcctInd);
        }
    }
    
    /**
     * Sets (as xml) the "SpecialNatureAcctInd" element
     */
    public void xsetSpecialNatureAcctInd(org.apache.xmlbeans.XmlBoolean specialNatureAcctInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SPECIALNATUREACCTIND$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SPECIALNATUREACCTIND$22);
            }
            target.set(specialNatureAcctInd);
        }
    }
    
    /**
     * Unsets the "SpecialNatureAcctInd" element
     */
    public void unsetSpecialNatureAcctInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPECIALNATUREACCTIND$22, 0);
        }
    }
    
    /**
     * Gets the "ComplianceApprInd" element
     */
    public boolean getComplianceApprInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLIANCEAPPRIND$24, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ComplianceApprInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetComplianceApprInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPLIANCEAPPRIND$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "ComplianceApprInd" element
     */
    public boolean isSetComplianceApprInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPLIANCEAPPRIND$24) != 0;
        }
    }
    
    /**
     * Sets the "ComplianceApprInd" element
     */
    public void setComplianceApprInd(boolean complianceApprInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLIANCEAPPRIND$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPLIANCEAPPRIND$24);
            }
            target.setBooleanValue(complianceApprInd);
        }
    }
    
    /**
     * Sets (as xml) the "ComplianceApprInd" element
     */
    public void xsetComplianceApprInd(org.apache.xmlbeans.XmlBoolean complianceApprInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPLIANCEAPPRIND$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(COMPLIANCEAPPRIND$24);
            }
            target.set(complianceApprInd);
        }
    }
    
    /**
     * Unsets the "ComplianceApprInd" element
     */
    public void unsetComplianceApprInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPLIANCEAPPRIND$24, 0);
        }
    }
    
    /**
     * Gets the "NagativeChkInd" element
     */
    public boolean getNagativeChkInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAGATIVECHKIND$26, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "NagativeChkInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetNagativeChkInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NAGATIVECHKIND$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "NagativeChkInd" element
     */
    public boolean isSetNagativeChkInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAGATIVECHKIND$26) != 0;
        }
    }
    
    /**
     * Sets the "NagativeChkInd" element
     */
    public void setNagativeChkInd(boolean nagativeChkInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAGATIVECHKIND$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAGATIVECHKIND$26);
            }
            target.setBooleanValue(nagativeChkInd);
        }
    }
    
    /**
     * Sets (as xml) the "NagativeChkInd" element
     */
    public void xsetNagativeChkInd(org.apache.xmlbeans.XmlBoolean nagativeChkInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NAGATIVECHKIND$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(NAGATIVECHKIND$26);
            }
            target.set(nagativeChkInd);
        }
    }
    
    /**
     * Unsets the "NagativeChkInd" element
     */
    public void unsetNagativeChkInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAGATIVECHKIND$26, 0);
        }
    }
    
    /**
     * Gets the "CalcRiskClass" element
     */
    public java.lang.String getCalcRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCRISKCLASS$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CalcRiskClass" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetCalcRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(CALCRISKCLASS$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "CalcRiskClass" element
     */
    public boolean isSetCalcRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CALCRISKCLASS$28) != 0;
        }
    }
    
    /**
     * Sets the "CalcRiskClass" element
     */
    public void setCalcRiskClass(java.lang.String calcRiskClass)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCRISKCLASS$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CALCRISKCLASS$28);
            }
            target.setStringValue(calcRiskClass);
        }
    }
    
    /**
     * Sets (as xml) the "CalcRiskClass" element
     */
    public void xsetCalcRiskClass(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type calcRiskClass)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(CALCRISKCLASS$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(CALCRISKCLASS$28);
            }
            target.set(calcRiskClass);
        }
    }
    
    /**
     * Unsets the "CalcRiskClass" element
     */
    public void unsetCalcRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CALCRISKCLASS$28, 0);
        }
    }
    
    /**
     * Gets the "ManualRiskClass" element
     */
    public java.lang.String getManualRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MANUALRISKCLASS$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ManualRiskClass" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetManualRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(MANUALRISKCLASS$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "ManualRiskClass" element
     */
    public boolean isSetManualRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MANUALRISKCLASS$30) != 0;
        }
    }
    
    /**
     * Sets the "ManualRiskClass" element
     */
    public void setManualRiskClass(java.lang.String manualRiskClass)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MANUALRISKCLASS$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MANUALRISKCLASS$30);
            }
            target.setStringValue(manualRiskClass);
        }
    }
    
    /**
     * Sets (as xml) the "ManualRiskClass" element
     */
    public void xsetManualRiskClass(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type manualRiskClass)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(MANUALRISKCLASS$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(MANUALRISKCLASS$30);
            }
            target.set(manualRiskClass);
        }
    }
    
    /**
     * Unsets the "ManualRiskClass" element
     */
    public void unsetManualRiskClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MANUALRISKCLASS$30, 0);
        }
    }
    
    /**
     * Gets the "OverrideReason" element
     */
    public java.lang.String getOverrideReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDEREASON$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverrideReason" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetOverrideReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(OVERRIDEREASON$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "OverrideReason" element
     */
    public boolean isSetOverrideReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDEREASON$32) != 0;
        }
    }
    
    /**
     * Sets the "OverrideReason" element
     */
    public void setOverrideReason(java.lang.String overrideReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDEREASON$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERRIDEREASON$32);
            }
            target.setStringValue(overrideReason);
        }
    }
    
    /**
     * Sets (as xml) the "OverrideReason" element
     */
    public void xsetOverrideReason(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type overrideReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(OVERRIDEREASON$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(OVERRIDEREASON$32);
            }
            target.set(overrideReason);
        }
    }
    
    /**
     * Unsets the "OverrideReason" element
     */
    public void unsetOverrideReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDEREASON$32, 0);
        }
    }
}
