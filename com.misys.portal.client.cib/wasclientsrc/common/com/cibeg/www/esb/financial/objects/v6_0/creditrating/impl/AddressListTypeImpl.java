/*
 * XML Type:  AddressListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML AddressListType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class AddressListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressListType
{
    private static final long serialVersionUID = 1L;
    
    public AddressListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDRESS$0 = 
        new javax.xml.namespace.QName("", "Address");
    
    
    /**
     * Gets array of all "Address" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType[] getAddressArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDRESS$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType[] result = new com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Address" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType getAddressArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType)get_store().find_element_user(ADDRESS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Address" element
     */
    public int sizeOfAddressArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESS$0);
        }
    }
    
    /**
     * Sets array of all "Address" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAddressArray(com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType[] addressArray)
    {
        check_orphaned();
        arraySetterHelper(addressArray, ADDRESS$0);
    }
    
    /**
     * Sets ith "Address" element
     */
    public void setAddressArray(int i, com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType address)
    {
        generatedSetterHelperImpl(address, ADDRESS$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Address" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType insertNewAddress(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType)get_store().insert_element_user(ADDRESS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Address" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType addNewAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType)get_store().add_element_user(ADDRESS$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Address" element
     */
    public void removeAddress(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESS$0, i);
        }
    }
}
