/*
 * XML Type:  InqDetailsListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML InqDetailsListType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class InqDetailsListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsListType
{
    private static final long serialVersionUID = 1L;
    
    public InqDetailsListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INQUIRY$0 = 
        new javax.xml.namespace.QName("", "Inquiry");
    
    
    /**
     * Gets array of all "Inquiry" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType[] getInquiryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INQUIRY$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType[] result = new com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Inquiry" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType getInquiryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType)get_store().find_element_user(INQUIRY$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Inquiry" element
     */
    public int sizeOfInquiryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INQUIRY$0);
        }
    }
    
    /**
     * Sets array of all "Inquiry" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setInquiryArray(com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType[] inquiryArray)
    {
        check_orphaned();
        arraySetterHelper(inquiryArray, INQUIRY$0);
    }
    
    /**
     * Sets ith "Inquiry" element
     */
    public void setInquiryArray(int i, com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType inquiry)
    {
        generatedSetterHelperImpl(inquiry, INQUIRY$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Inquiry" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType insertNewInquiry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType)get_store().insert_element_user(INQUIRY$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Inquiry" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType addNewInquiry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType)get_store().add_element_user(INQUIRY$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Inquiry" element
     */
    public void removeInquiry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INQUIRY$0, i);
        }
    }
}
