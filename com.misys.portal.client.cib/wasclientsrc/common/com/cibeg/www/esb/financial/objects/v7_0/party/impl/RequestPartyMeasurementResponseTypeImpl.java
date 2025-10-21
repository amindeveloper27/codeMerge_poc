/*
 * XML Type:  RequestPartyMeasurementResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML RequestPartyMeasurementResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class RequestPartyMeasurementResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RequestPartyMeasurementResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYRISKINFO$0 = 
        new javax.xml.namespace.QName("", "PartyRiskInfo");
    
    
    /**
     * Gets the "PartyRiskInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo getPartyRiskInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo)get_store().find_element_user(PARTYRISKINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyRiskInfo" element
     */
    public boolean isSetPartyRiskInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYRISKINFO$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyRiskInfo" element
     */
    public void setPartyRiskInfo(com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo partyRiskInfo)
    {
        generatedSetterHelperImpl(partyRiskInfo, PARTYRISKINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyRiskInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo addNewPartyRiskInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo)get_store().add_element_user(PARTYRISKINFO$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyRiskInfo" element
     */
    public void unsetPartyRiskInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYRISKINFO$0, 0);
        }
    }
    /**
     * An XML PartyRiskInfo(@).
     *
     * This is a complex type.
     */
    public static class PartyRiskInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo
    {
        private static final long serialVersionUID = 1L;
        
        public PartyRiskInfoImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName RISKRATING$0 = 
            new javax.xml.namespace.QName("", "RiskRating");
        private static final javax.xml.namespace.QName NEXTKYCDATE$2 = 
            new javax.xml.namespace.QName("", "NextKYCDate");
        private static final javax.xml.namespace.QName SANCTIONED$4 = 
            new javax.xml.namespace.QName("", "Sanctioned");
        private static final javax.xml.namespace.QName RISKSCORE$6 = 
            new javax.xml.namespace.QName("", "RiskScore");
        private static final javax.xml.namespace.QName RISKFACTOR$8 = 
            new javax.xml.namespace.QName("", "RiskFactor");
        
        
        /**
         * Gets the "RiskRating" element
         */
        public java.lang.String getRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKRATING$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "RiskRating" element
         */
        public org.apache.xmlbeans.XmlString xgetRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKRATING$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "RiskRating" element
         */
        public boolean isSetRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RISKRATING$0) != 0;
            }
        }
        
        /**
         * Sets the "RiskRating" element
         */
        public void setRiskRating(java.lang.String riskRating)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKRATING$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RISKRATING$0);
                }
                target.setStringValue(riskRating);
            }
        }
        
        /**
         * Sets (as xml) the "RiskRating" element
         */
        public void xsetRiskRating(org.apache.xmlbeans.XmlString riskRating)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKRATING$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RISKRATING$0);
                }
                target.set(riskRating);
            }
        }
        
        /**
         * Unsets the "RiskRating" element
         */
        public void unsetRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RISKRATING$0, 0);
            }
        }
        
        /**
         * Gets the "NextKYCDate" element
         */
        public java.util.Calendar getNextKYCDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTKYCDATE$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "NextKYCDate" element
         */
        public org.apache.xmlbeans.XmlDate xgetNextKYCDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(NEXTKYCDATE$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "NextKYCDate" element
         */
        public boolean isSetNextKYCDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NEXTKYCDATE$2) != 0;
            }
        }
        
        /**
         * Sets the "NextKYCDate" element
         */
        public void setNextKYCDate(java.util.Calendar nextKYCDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTKYCDATE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTKYCDATE$2);
                }
                target.setCalendarValue(nextKYCDate);
            }
        }
        
        /**
         * Sets (as xml) the "NextKYCDate" element
         */
        public void xsetNextKYCDate(org.apache.xmlbeans.XmlDate nextKYCDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(NEXTKYCDATE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(NEXTKYCDATE$2);
                }
                target.set(nextKYCDate);
            }
        }
        
        /**
         * Unsets the "NextKYCDate" element
         */
        public void unsetNextKYCDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NEXTKYCDATE$2, 0);
            }
        }
        
        /**
         * Gets the "Sanctioned" element
         */
        public boolean getSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONED$4, 0);
                if (target == null)
                {
                    return false;
                }
                return target.getBooleanValue();
            }
        }
        
        /**
         * Gets (as xml) the "Sanctioned" element
         */
        public org.apache.xmlbeans.XmlBoolean xgetSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SANCTIONED$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "Sanctioned" element
         */
        public boolean isSetSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SANCTIONED$4) != 0;
            }
        }
        
        /**
         * Sets the "Sanctioned" element
         */
        public void setSanctioned(boolean sanctioned)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONED$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SANCTIONED$4);
                }
                target.setBooleanValue(sanctioned);
            }
        }
        
        /**
         * Sets (as xml) the "Sanctioned" element
         */
        public void xsetSanctioned(org.apache.xmlbeans.XmlBoolean sanctioned)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SANCTIONED$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SANCTIONED$4);
                }
                target.set(sanctioned);
            }
        }
        
        /**
         * Unsets the "Sanctioned" element
         */
        public void unsetSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SANCTIONED$4, 0);
            }
        }
        
        /**
         * Gets the "RiskScore" element
         */
        public java.lang.String getRiskScore()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKSCORE$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "RiskScore" element
         */
        public org.apache.xmlbeans.XmlString xgetRiskScore()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKSCORE$6, 0);
                return target;
            }
        }
        
        /**
         * True if has "RiskScore" element
         */
        public boolean isSetRiskScore()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RISKSCORE$6) != 0;
            }
        }
        
        /**
         * Sets the "RiskScore" element
         */
        public void setRiskScore(java.lang.String riskScore)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKSCORE$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RISKSCORE$6);
                }
                target.setStringValue(riskScore);
            }
        }
        
        /**
         * Sets (as xml) the "RiskScore" element
         */
        public void xsetRiskScore(org.apache.xmlbeans.XmlString riskScore)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKSCORE$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RISKSCORE$6);
                }
                target.set(riskScore);
            }
        }
        
        /**
         * Unsets the "RiskScore" element
         */
        public void unsetRiskScore()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RISKSCORE$6, 0);
            }
        }
        
        /**
         * Gets array of all "RiskFactor" elements
         */
        public com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor[] getRiskFactorArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(RISKFACTOR$8, targetList);
                com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets ith "RiskFactor" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor getRiskFactorArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor)get_store().find_element_user(RISKFACTOR$8, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "RiskFactor" element
         */
        public int sizeOfRiskFactorArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RISKFACTOR$8);
            }
        }
        
        /**
         * Sets array of all "RiskFactor" element  WARNING: This method is not atomicaly synchronized.
         */
        public void setRiskFactorArray(com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor[] riskFactorArray)
        {
            check_orphaned();
            arraySetterHelper(riskFactorArray, RISKFACTOR$8);
        }
        
        /**
         * Sets ith "RiskFactor" element
         */
        public void setRiskFactorArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor riskFactor)
        {
            generatedSetterHelperImpl(riskFactor, RISKFACTOR$8, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "RiskFactor" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor insertNewRiskFactor(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor)get_store().insert_element_user(RISKFACTOR$8, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "RiskFactor" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor addNewRiskFactor()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor)get_store().add_element_user(RISKFACTOR$8);
                return target;
            }
        }
        
        /**
         * Removes the ith "RiskFactor" element
         */
        public void removeRiskFactor(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RISKFACTOR$8, i);
            }
        }
        /**
         * An XML RiskFactor(@).
         *
         * This is a complex type.
         */
        public static class RiskFactorImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor
        {
            private static final long serialVersionUID = 1L;
            
            public RiskFactorImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName FACTORCODE$0 = 
                new javax.xml.namespace.QName("", "FactorCode");
            private static final javax.xml.namespace.QName SCORE$2 = 
                new javax.xml.namespace.QName("", "Score");
            private static final javax.xml.namespace.QName RATING$4 = 
                new javax.xml.namespace.QName("", "Rating");
            private static final javax.xml.namespace.QName SANCTIONED$6 = 
                new javax.xml.namespace.QName("", "Sanctioned");
            private static final javax.xml.namespace.QName FACTORSCALE$8 = 
                new javax.xml.namespace.QName("", "FactorScale");
            private static final javax.xml.namespace.QName FACTORWEIGHT$10 = 
                new javax.xml.namespace.QName("", "FactorWeight");
            
            
            /**
             * Gets the "FactorCode" element
             */
            public java.lang.String getFactorCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACTORCODE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "FactorCode" element
             */
            public org.apache.xmlbeans.XmlString xgetFactorCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FACTORCODE$0, 0);
                    return target;
                }
            }
            
            /**
             * True if has "FactorCode" element
             */
            public boolean isSetFactorCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(FACTORCODE$0) != 0;
                }
            }
            
            /**
             * Sets the "FactorCode" element
             */
            public void setFactorCode(java.lang.String factorCode)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACTORCODE$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACTORCODE$0);
                    }
                    target.setStringValue(factorCode);
                }
            }
            
            /**
             * Sets (as xml) the "FactorCode" element
             */
            public void xsetFactorCode(org.apache.xmlbeans.XmlString factorCode)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FACTORCODE$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FACTORCODE$0);
                    }
                    target.set(factorCode);
                }
            }
            
            /**
             * Unsets the "FactorCode" element
             */
            public void unsetFactorCode()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(FACTORCODE$0, 0);
                }
            }
            
            /**
             * Gets the "Score" element
             */
            public java.lang.String getScore()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCORE$2, 0);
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
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCORE$2, 0);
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
                    return get_store().count_elements(SCORE$2) != 0;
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
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCORE$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCORE$2);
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
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCORE$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SCORE$2);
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
                    get_store().remove_element(SCORE$2, 0);
                }
            }
            
            /**
             * Gets the "Rating" element
             */
            public java.lang.String getRating()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATING$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "Rating" element
             */
            public org.apache.xmlbeans.XmlString xgetRating()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RATING$4, 0);
                    return target;
                }
            }
            
            /**
             * True if has "Rating" element
             */
            public boolean isSetRating()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(RATING$4) != 0;
                }
            }
            
            /**
             * Sets the "Rating" element
             */
            public void setRating(java.lang.String rating)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATING$4, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATING$4);
                    }
                    target.setStringValue(rating);
                }
            }
            
            /**
             * Sets (as xml) the "Rating" element
             */
            public void xsetRating(org.apache.xmlbeans.XmlString rating)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RATING$4, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RATING$4);
                    }
                    target.set(rating);
                }
            }
            
            /**
             * Unsets the "Rating" element
             */
            public void unsetRating()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(RATING$4, 0);
                }
            }
            
            /**
             * Gets the "Sanctioned" element
             */
            public boolean getSanctioned()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONED$6, 0);
                    if (target == null)
                    {
                      return false;
                    }
                    return target.getBooleanValue();
                }
            }
            
            /**
             * Gets (as xml) the "Sanctioned" element
             */
            public org.apache.xmlbeans.XmlBoolean xgetSanctioned()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlBoolean target = null;
                    target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SANCTIONED$6, 0);
                    return target;
                }
            }
            
            /**
             * True if has "Sanctioned" element
             */
            public boolean isSetSanctioned()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SANCTIONED$6) != 0;
                }
            }
            
            /**
             * Sets the "Sanctioned" element
             */
            public void setSanctioned(boolean sanctioned)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONED$6, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SANCTIONED$6);
                    }
                    target.setBooleanValue(sanctioned);
                }
            }
            
            /**
             * Sets (as xml) the "Sanctioned" element
             */
            public void xsetSanctioned(org.apache.xmlbeans.XmlBoolean sanctioned)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlBoolean target = null;
                    target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SANCTIONED$6, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SANCTIONED$6);
                    }
                    target.set(sanctioned);
                }
            }
            
            /**
             * Unsets the "Sanctioned" element
             */
            public void unsetSanctioned()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SANCTIONED$6, 0);
                }
            }
            
            /**
             * Gets the "FactorScale" element
             */
            public java.lang.String getFactorScale()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACTORSCALE$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "FactorScale" element
             */
            public org.apache.xmlbeans.XmlString xgetFactorScale()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FACTORSCALE$8, 0);
                    return target;
                }
            }
            
            /**
             * True if has "FactorScale" element
             */
            public boolean isSetFactorScale()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(FACTORSCALE$8) != 0;
                }
            }
            
            /**
             * Sets the "FactorScale" element
             */
            public void setFactorScale(java.lang.String factorScale)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACTORSCALE$8, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACTORSCALE$8);
                    }
                    target.setStringValue(factorScale);
                }
            }
            
            /**
             * Sets (as xml) the "FactorScale" element
             */
            public void xsetFactorScale(org.apache.xmlbeans.XmlString factorScale)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FACTORSCALE$8, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FACTORSCALE$8);
                    }
                    target.set(factorScale);
                }
            }
            
            /**
             * Unsets the "FactorScale" element
             */
            public void unsetFactorScale()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(FACTORSCALE$8, 0);
                }
            }
            
            /**
             * Gets the "FactorWeight" element
             */
            public java.lang.String getFactorWeight()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACTORWEIGHT$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "FactorWeight" element
             */
            public org.apache.xmlbeans.XmlString xgetFactorWeight()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FACTORWEIGHT$10, 0);
                    return target;
                }
            }
            
            /**
             * True if has "FactorWeight" element
             */
            public boolean isSetFactorWeight()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(FACTORWEIGHT$10) != 0;
                }
            }
            
            /**
             * Sets the "FactorWeight" element
             */
            public void setFactorWeight(java.lang.String factorWeight)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACTORWEIGHT$10, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACTORWEIGHT$10);
                    }
                    target.setStringValue(factorWeight);
                }
            }
            
            /**
             * Sets (as xml) the "FactorWeight" element
             */
            public void xsetFactorWeight(org.apache.xmlbeans.XmlString factorWeight)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FACTORWEIGHT$10, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FACTORWEIGHT$10);
                    }
                    target.set(factorWeight);
                }
            }
            
            /**
             * Unsets the "FactorWeight" element
             */
            public void unsetFactorWeight()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(FACTORWEIGHT$10, 0);
                }
            }
        }
    }
}
