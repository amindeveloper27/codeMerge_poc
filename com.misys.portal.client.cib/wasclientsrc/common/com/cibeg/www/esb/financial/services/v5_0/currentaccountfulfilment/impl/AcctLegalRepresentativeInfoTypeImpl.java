/*
 * XML Type:  AcctLegalRepresentativeInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * An XML AcctLegalRepresentativeInfoType(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment).
 *
 * This is a complex type.
 */
public class AcctLegalRepresentativeInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType
{
    private static final long serialVersionUID = 1L;
    
    public AcctLegalRepresentativeInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REPRESENTATIVEIDENT$0 = 
        new javax.xml.namespace.QName("", "RepresentativeIdent");
    private static final javax.xml.namespace.QName REPRESENTATIVENAME$2 = 
        new javax.xml.namespace.QName("", "RepresentativeName");
    private static final javax.xml.namespace.QName REPRESENTATIVETYPE$4 = 
        new javax.xml.namespace.QName("", "RepresentativeType");
    private static final javax.xml.namespace.QName LEGALIDENT$6 = 
        new javax.xml.namespace.QName("", "LegalIdent");
    private static final javax.xml.namespace.QName ISSUEDT$8 = 
        new javax.xml.namespace.QName("", "IssueDt");
    private static final javax.xml.namespace.QName EXPDT$10 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName DURATION$12 = 
        new javax.xml.namespace.QName("", "Duration");
    
    
    /**
     * Gets the "RepresentativeIdent" element
     */
    public java.lang.String getRepresentativeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPRESENTATIVEIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepresentativeIdent" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetRepresentativeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(REPRESENTATIVEIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RepresentativeIdent" element
     */
    public void setRepresentativeIdent(java.lang.String representativeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPRESENTATIVEIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPRESENTATIVEIDENT$0);
            }
            target.setStringValue(representativeIdent);
        }
    }
    
    /**
     * Sets (as xml) the "RepresentativeIdent" element
     */
    public void xsetRepresentativeIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type representativeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(REPRESENTATIVEIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(REPRESENTATIVEIDENT$0);
            }
            target.set(representativeIdent);
        }
    }
    
    /**
     * Gets the "RepresentativeName" element
     */
    public java.lang.String getRepresentativeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPRESENTATIVENAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepresentativeName" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetRepresentativeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(REPRESENTATIVENAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepresentativeName" element
     */
    public boolean isSetRepresentativeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPRESENTATIVENAME$2) != 0;
        }
    }
    
    /**
     * Sets the "RepresentativeName" element
     */
    public void setRepresentativeName(java.lang.String representativeName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPRESENTATIVENAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPRESENTATIVENAME$2);
            }
            target.setStringValue(representativeName);
        }
    }
    
    /**
     * Sets (as xml) the "RepresentativeName" element
     */
    public void xsetRepresentativeName(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type representativeName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(REPRESENTATIVENAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(REPRESENTATIVENAME$2);
            }
            target.set(representativeName);
        }
    }
    
    /**
     * Unsets the "RepresentativeName" element
     */
    public void unsetRepresentativeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPRESENTATIVENAME$2, 0);
        }
    }
    
    /**
     * Gets the "RepresentativeType" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType getRepresentativeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType)get_store().find_element_user(REPRESENTATIVETYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RepresentativeType" element
     */
    public boolean isSetRepresentativeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPRESENTATIVETYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "RepresentativeType" element
     */
    public void setRepresentativeType(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType representativeType)
    {
        generatedSetterHelperImpl(representativeType, REPRESENTATIVETYPE$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RepresentativeType" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType addNewRepresentativeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType)get_store().add_element_user(REPRESENTATIVETYPE$4);
            return target;
        }
    }
    
    /**
     * Unsets the "RepresentativeType" element
     */
    public void unsetRepresentativeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPRESENTATIVETYPE$4, 0);
        }
    }
    
    /**
     * Gets the "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes getLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes)get_store().find_element_user(LEGALIDENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdent" element
     */
    public boolean isSetLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENT$6) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdent" element
     */
    public void setLegalIdent(com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes legalIdent)
    {
        generatedSetterHelperImpl(legalIdent, LEGALIDENT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes addNewLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes)get_store().add_element_user(LEGALIDENT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdent" element
     */
    public void unsetLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "IssueDt" element
     */
    public java.util.Calendar getIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssueDt" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssueDt" element
     */
    public boolean isSetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUEDT$8) != 0;
        }
    }
    
    /**
     * Sets the "IssueDt" element
     */
    public void setIssueDt(java.util.Calendar issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEDT$8);
            }
            target.setCalendarValue(issueDt);
        }
    }
    
    /**
     * Sets (as xml) the "IssueDt" element
     */
    public void xsetIssueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().add_element_user(ISSUEDT$8);
            }
            target.set(issueDt);
        }
    }
    
    /**
     * Unsets the "IssueDt" element
     */
    public void unsetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUEDT$8, 0);
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.util.Calendar getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(EXPDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpDt" element
     */
    public boolean isSetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPDT$10) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.util.Calendar expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$10);
            }
            target.setCalendarValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(EXPDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().add_element_user(EXPDT$10);
            }
            target.set(expDt);
        }
    }
    
    /**
     * Unsets the "ExpDt" element
     */
    public void unsetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPDT$10, 0);
        }
    }
    
    /**
     * Gets the "Duration" element
     */
    public java.lang.String getDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DURATION$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Duration" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType xgetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType)get_store().find_element_user(DURATION$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Duration" element
     */
    public boolean isSetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DURATION$12) != 0;
        }
    }
    
    /**
     * Sets the "Duration" element
     */
    public void setDuration(java.lang.String duration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DURATION$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DURATION$12);
            }
            target.setStringValue(duration);
        }
    }
    
    /**
     * Sets (as xml) the "Duration" element
     */
    public void xsetDuration(com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType duration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType)get_store().find_element_user(DURATION$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType)get_store().add_element_user(DURATION$12);
            }
            target.set(duration);
        }
    }
    
    /**
     * Unsets the "Duration" element
     */
    public void unsetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DURATION$12, 0);
        }
    }
}
