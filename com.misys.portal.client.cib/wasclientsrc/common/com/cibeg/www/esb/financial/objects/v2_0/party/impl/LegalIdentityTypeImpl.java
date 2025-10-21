/*
 * XML Type:  LegalIdentityType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML LegalIdentityType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class LegalIdentityTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType
{
    
    public LegalIdentityTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALIDENTTYPE$0 = 
        new javax.xml.namespace.QName("", "LegalIdentType");
    private static final javax.xml.namespace.QName LEGALIDENTVALUE$2 = 
        new javax.xml.namespace.QName("", "LegalIdentValue");
    private static final javax.xml.namespace.QName LEGALIDENTISSUEDT$4 = 
        new javax.xml.namespace.QName("", "LegalIdentIssueDt");
    private static final javax.xml.namespace.QName LEGALIDENTEXPDT$6 = 
        new javax.xml.namespace.QName("", "LegalIdentExpDt");
    
    
    /**
     * Gets the "LegalIdentType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType.Enum getLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType xgetLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentType" element
     */
    public void setLegalIdentType(com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType.Enum legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.setEnumValue(legalIdentType);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentType" element
     */
    public void xsetLegalIdentType(com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.set(legalIdentType);
        }
    }
    
    /**
     * Gets the "LegalIdentValue" element
     */
    public java.lang.String getLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentValue" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C32Type xgetLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C32Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentValue" element
     */
    public void setLegalIdentValue(java.lang.String legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.setStringValue(legalIdentValue);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentValue" element
     */
    public void xsetLegalIdentValue(com.cibeg.www.esb.common.v2_0.simpletypes.C32Type legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C32Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C32Type)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.set(legalIdentValue);
        }
    }
    
    /**
     * Gets the "LegalIdentIssueDt" element
     */
    public java.util.Calendar getLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentIssueDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentIssueDt" element
     */
    public boolean isSetLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTISSUEDT$4) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentIssueDt" element
     */
    public void setLegalIdentIssueDt(java.util.Calendar legalIdentIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTISSUEDT$4);
            }
            target.setCalendarValue(legalIdentIssueDt);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentIssueDt" element
     */
    public void xsetLegalIdentIssueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType legalIdentIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(LEGALIDENTISSUEDT$4);
            }
            target.set(legalIdentIssueDt);
        }
    }
    
    /**
     * Unsets the "LegalIdentIssueDt" element
     */
    public void unsetLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTISSUEDT$4, 0);
        }
    }
    
    /**
     * Gets the "LegalIdentExpDt" element
     */
    public java.lang.String getLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentExpDt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType xgetLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentExpDt" element
     */
    public boolean isSetLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTEXPDT$6) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentExpDt" element
     */
    public void setLegalIdentExpDt(java.lang.String legalIdentExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTEXPDT$6);
            }
            target.setStringValue(legalIdentExpDt);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentExpDt" element
     */
    public void xsetLegalIdentExpDt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType legalIdentExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().add_element_user(LEGALIDENTEXPDT$6);
            }
            target.set(legalIdentExpDt);
        }
    }
    
    /**
     * Unsets the "LegalIdentExpDt" element
     */
    public void unsetLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTEXPDT$6, 0);
        }
    }
}
