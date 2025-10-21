/*
 * XML Type:  CorporatePartyInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML CorporatePartyInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class CorporatePartyInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CorporatePartyInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CUSTOMERNAME$0 = 
        new javax.xml.namespace.QName("", "CustomerName");
    private static final javax.xml.namespace.QName CUSTOMERRISKRATING$2 = 
        new javax.xml.namespace.QName("", "CustomerRiskRating");
    private static final javax.xml.namespace.QName CBEREFERENCECODE$4 = 
        new javax.xml.namespace.QName("", "CBEReferenceCode");
    private static final javax.xml.namespace.QName BORROWERIDENTIFIER$6 = 
        new javax.xml.namespace.QName("", "BorrowerIdentifier");
    private static final javax.xml.namespace.QName PHONELISTDTLS$8 = 
        new javax.xml.namespace.QName("", "PhoneListDtls");
    
    
    /**
     * Gets the "CustomerName" element
     */
    public java.lang.String getCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CustomerName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type xgetCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type)get_store().find_element_user(CUSTOMERNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CustomerName" element
     */
    public boolean isSetCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "CustomerName" element
     */
    public void setCustomerName(java.lang.String customerName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERNAME$0);
            }
            target.setStringValue(customerName);
        }
    }
    
    /**
     * Sets (as xml) the "CustomerName" element
     */
    public void xsetCustomerName(com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type customerName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type)get_store().find_element_user(CUSTOMERNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type)get_store().add_element_user(CUSTOMERNAME$0);
            }
            target.set(customerName);
        }
    }
    
    /**
     * Unsets the "CustomerName" element
     */
    public void unsetCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERNAME$0, 0);
        }
    }
    
    /**
     * Gets the "CustomerRiskRating" element
     */
    public java.lang.String getCustomerRiskRating()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERRISKRATING$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CustomerRiskRating" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetCustomerRiskRating()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CUSTOMERRISKRATING$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CustomerRiskRating" element
     */
    public boolean isSetCustomerRiskRating()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERRISKRATING$2) != 0;
        }
    }
    
    /**
     * Sets the "CustomerRiskRating" element
     */
    public void setCustomerRiskRating(java.lang.String customerRiskRating)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERRISKRATING$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERRISKRATING$2);
            }
            target.setStringValue(customerRiskRating);
        }
    }
    
    /**
     * Sets (as xml) the "CustomerRiskRating" element
     */
    public void xsetCustomerRiskRating(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type customerRiskRating)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CUSTOMERRISKRATING$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(CUSTOMERRISKRATING$2);
            }
            target.set(customerRiskRating);
        }
    }
    
    /**
     * Unsets the "CustomerRiskRating" element
     */
    public void unsetCustomerRiskRating()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERRISKRATING$2, 0);
        }
    }
    
    /**
     * Gets the "CBEReferenceCode" element
     */
    public java.lang.String getCBEReferenceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CBEREFERENCECODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CBEReferenceCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCBEReferenceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CBEREFERENCECODE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CBEReferenceCode" element
     */
    public boolean isSetCBEReferenceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CBEREFERENCECODE$4) != 0;
        }
    }
    
    /**
     * Sets the "CBEReferenceCode" element
     */
    public void setCBEReferenceCode(java.lang.String cbeReferenceCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CBEREFERENCECODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CBEREFERENCECODE$4);
            }
            target.setStringValue(cbeReferenceCode);
        }
    }
    
    /**
     * Sets (as xml) the "CBEReferenceCode" element
     */
    public void xsetCBEReferenceCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cbeReferenceCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CBEREFERENCECODE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CBEREFERENCECODE$4);
            }
            target.set(cbeReferenceCode);
        }
    }
    
    /**
     * Unsets the "CBEReferenceCode" element
     */
    public void unsetCBEReferenceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CBEREFERENCECODE$4, 0);
        }
    }
    
    /**
     * Gets the "BorrowerIdentifier" element
     */
    public java.lang.String getBorrowerIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWERIDENTIFIER$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BorrowerIdentifier" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetBorrowerIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(BORROWERIDENTIFIER$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "BorrowerIdentifier" element
     */
    public boolean isSetBorrowerIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BORROWERIDENTIFIER$6) != 0;
        }
    }
    
    /**
     * Sets the "BorrowerIdentifier" element
     */
    public void setBorrowerIdentifier(java.lang.String borrowerIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWERIDENTIFIER$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWERIDENTIFIER$6);
            }
            target.setStringValue(borrowerIdentifier);
        }
    }
    
    /**
     * Sets (as xml) the "BorrowerIdentifier" element
     */
    public void xsetBorrowerIdentifier(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type borrowerIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(BORROWERIDENTIFIER$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(BORROWERIDENTIFIER$6);
            }
            target.set(borrowerIdentifier);
        }
    }
    
    /**
     * Unsets the "BorrowerIdentifier" element
     */
    public void unsetBorrowerIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BORROWERIDENTIFIER$6, 0);
        }
    }
    
    /**
     * Gets array of all "PhoneListDtls" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] getPhoneListDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PHONELISTDTLS$8, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PhoneListDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType getPhoneListDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().find_element_user(PHONELISTDTLS$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PhoneListDtls" element
     */
    public int sizeOfPhoneListDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONELISTDTLS$8);
        }
    }
    
    /**
     * Sets array of all "PhoneListDtls" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPhoneListDtlsArray(com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] phoneListDtlsArray)
    {
        check_orphaned();
        arraySetterHelper(phoneListDtlsArray, PHONELISTDTLS$8);
    }
    
    /**
     * Sets ith "PhoneListDtls" element
     */
    public void setPhoneListDtlsArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType phoneListDtls)
    {
        generatedSetterHelperImpl(phoneListDtls, PHONELISTDTLS$8, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PhoneListDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType insertNewPhoneListDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().insert_element_user(PHONELISTDTLS$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PhoneListDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType addNewPhoneListDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().add_element_user(PHONELISTDTLS$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "PhoneListDtls" element
     */
    public void removePhoneListDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONELISTDTLS$8, i);
        }
    }
}
