/*
 * XML Type:  DeliveryInstructionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.DeliveryInstructionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML DeliveryInstructionType(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class DeliveryInstructionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.DeliveryInstructionType
{
    
    public DeliveryInstructionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DELIVERYMETHOD$0 = 
        new javax.xml.namespace.QName("", "DeliveryMethod");
    private static final javax.xml.namespace.QName DELIVERYMEDIA$2 = 
        new javax.xml.namespace.QName("", "DeliveryMedia");
    private static final javax.xml.namespace.QName DELIVERYDESTINATION$4 = 
        new javax.xml.namespace.QName("", "DeliveryDestination");
    private static final javax.xml.namespace.QName CONTACT$6 = 
        new javax.xml.namespace.QName("", "Contact");
    
    
    /**
     * Gets the "DeliveryMethod" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType.Enum getDeliveryMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYMETHOD$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryMethod" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType xgetDeliveryMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType)get_store().find_element_user(DELIVERYMETHOD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "DeliveryMethod" element
     */
    public boolean isSetDeliveryMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DELIVERYMETHOD$0) != 0;
        }
    }
    
    /**
     * Sets the "DeliveryMethod" element
     */
    public void setDeliveryMethod(com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType.Enum deliveryMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYMETHOD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYMETHOD$0);
            }
            target.setEnumValue(deliveryMethod);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryMethod" element
     */
    public void xsetDeliveryMethod(com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType deliveryMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType)get_store().find_element_user(DELIVERYMETHOD$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType)get_store().add_element_user(DELIVERYMETHOD$0);
            }
            target.set(deliveryMethod);
        }
    }
    
    /**
     * Unsets the "DeliveryMethod" element
     */
    public void unsetDeliveryMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DELIVERYMETHOD$0, 0);
        }
    }
    
    /**
     * Gets the "DeliveryMedia" element
     */
    public java.lang.String getDeliveryMedia()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYMEDIA$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryMedia" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.DeliveryMediaOpenEnumType xgetDeliveryMedia()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.DeliveryMediaOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryMediaOpenEnumType)get_store().find_element_user(DELIVERYMEDIA$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DeliveryMedia" element
     */
    public boolean isSetDeliveryMedia()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DELIVERYMEDIA$2) != 0;
        }
    }
    
    /**
     * Sets the "DeliveryMedia" element
     */
    public void setDeliveryMedia(java.lang.String deliveryMedia)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYMEDIA$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYMEDIA$2);
            }
            target.setStringValue(deliveryMedia);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryMedia" element
     */
    public void xsetDeliveryMedia(com.cibeg.www.esb.common.v2_0.enums.DeliveryMediaOpenEnumType deliveryMedia)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.DeliveryMediaOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryMediaOpenEnumType)get_store().find_element_user(DELIVERYMEDIA$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryMediaOpenEnumType)get_store().add_element_user(DELIVERYMEDIA$2);
            }
            target.set(deliveryMedia);
        }
    }
    
    /**
     * Unsets the "DeliveryMedia" element
     */
    public void unsetDeliveryMedia()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DELIVERYMEDIA$2, 0);
        }
    }
    
    /**
     * Gets the "DeliveryDestination" element
     */
    public java.lang.String getDeliveryDestination()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDESTINATION$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryDestination" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.DeliveryDestinationOpenEnumType xgetDeliveryDestination()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.DeliveryDestinationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryDestinationOpenEnumType)get_store().find_element_user(DELIVERYDESTINATION$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "DeliveryDestination" element
     */
    public boolean isSetDeliveryDestination()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DELIVERYDESTINATION$4) != 0;
        }
    }
    
    /**
     * Sets the "DeliveryDestination" element
     */
    public void setDeliveryDestination(java.lang.String deliveryDestination)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDESTINATION$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYDESTINATION$4);
            }
            target.setStringValue(deliveryDestination);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryDestination" element
     */
    public void xsetDeliveryDestination(com.cibeg.www.esb.common.v2_0.enums.DeliveryDestinationOpenEnumType deliveryDestination)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.DeliveryDestinationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryDestinationOpenEnumType)get_store().find_element_user(DELIVERYDESTINATION$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.DeliveryDestinationOpenEnumType)get_store().add_element_user(DELIVERYDESTINATION$4);
            }
            target.set(deliveryDestination);
        }
    }
    
    /**
     * Unsets the "DeliveryDestination" element
     */
    public void unsetDeliveryDestination()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DELIVERYDESTINATION$4, 0);
        }
    }
    
    /**
     * Gets array of all "Contact" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType[] getContactArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CONTACT$6, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType[] result = new com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType getContactArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType)get_store().find_element_user(CONTACT$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Contact" element
     */
    public int sizeOfContactArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACT$6);
        }
    }
    
    /**
     * Sets array of all "Contact" element
     */
    public void setContactArray(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType[] contactArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(contactArray, CONTACT$6);
        }
    }
    
    /**
     * Sets ith "Contact" element
     */
    public void setContactArray(int i, com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType contact)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType)get_store().find_element_user(CONTACT$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(contact);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType insertNewContact(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType)get_store().insert_element_user(CONTACT$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType addNewContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType)get_store().add_element_user(CONTACT$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "Contact" element
     */
    public void removeContact(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACT$6, i);
        }
    }
}
