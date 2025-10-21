/*
 * XML Type:  PointOfServiceDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML PointOfServiceDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class PointOfServiceDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType
{
    
    public PointOfServiceDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName POSCAPABILITIES$0 = 
        new javax.xml.namespace.QName("", "POSCapabilities");
    private static final javax.xml.namespace.QName POSAGENT$2 = 
        new javax.xml.namespace.QName("", "POSAgent");
    private static final javax.xml.namespace.QName IDENTCHARACTERDATA$4 = 
        new javax.xml.namespace.QName("", "IdentCharacterData");
    private static final javax.xml.namespace.QName POSLOCATION$6 = 
        new javax.xml.namespace.QName("", "POSLocation");
    private static final javax.xml.namespace.QName POSENTRYMODE$8 = 
        new javax.xml.namespace.QName("", "POSEntryMode");
    
    
    /**
     * Gets the "POSCapabilities" element
     */
    public java.lang.String getPOSCapabilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSCAPABILITIES$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "POSCapabilities" element
     */
    public org.apache.xmlbeans.XmlString xgetPOSCapabilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSCAPABILITIES$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "POSCapabilities" element
     */
    public boolean isSetPOSCapabilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSCAPABILITIES$0) != 0;
        }
    }
    
    /**
     * Sets the "POSCapabilities" element
     */
    public void setPOSCapabilities(java.lang.String posCapabilities)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSCAPABILITIES$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSCAPABILITIES$0);
            }
            target.setStringValue(posCapabilities);
        }
    }
    
    /**
     * Sets (as xml) the "POSCapabilities" element
     */
    public void xsetPOSCapabilities(org.apache.xmlbeans.XmlString posCapabilities)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSCAPABILITIES$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(POSCAPABILITIES$0);
            }
            target.set(posCapabilities);
        }
    }
    
    /**
     * Unsets the "POSCapabilities" element
     */
    public void unsetPOSCapabilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSCAPABILITIES$0, 0);
        }
    }
    
    /**
     * Gets array of all "POSAgent" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType[] getPOSAgentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(POSAGENT$2, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType[] result = new com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "POSAgent" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType getPOSAgentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType)get_store().find_element_user(POSAGENT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "POSAgent" element
     */
    public int sizeOfPOSAgentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSAGENT$2);
        }
    }
    
    /**
     * Sets array of all "POSAgent" element
     */
    public void setPOSAgentArray(com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType[] posAgentArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(posAgentArray, POSAGENT$2);
        }
    }
    
    /**
     * Sets ith "POSAgent" element
     */
    public void setPOSAgentArray(int i, com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType posAgent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType)get_store().find_element_user(POSAGENT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(posAgent);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "POSAgent" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType insertNewPOSAgent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType)get_store().insert_element_user(POSAGENT$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "POSAgent" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType addNewPOSAgent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.POSAgentType)get_store().add_element_user(POSAGENT$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "POSAgent" element
     */
    public void removePOSAgent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSAGENT$2, i);
        }
    }
    
    /**
     * Gets the "IdentCharacterData" element
     */
    public java.lang.String getIdentCharacterData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTCHARACTERDATA$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IdentCharacterData" element
     */
    public org.apache.xmlbeans.XmlString xgetIdentCharacterData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTCHARACTERDATA$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IdentCharacterData" element
     */
    public boolean isSetIdentCharacterData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTCHARACTERDATA$4) != 0;
        }
    }
    
    /**
     * Sets the "IdentCharacterData" element
     */
    public void setIdentCharacterData(java.lang.String identCharacterData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTCHARACTERDATA$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDENTCHARACTERDATA$4);
            }
            target.setStringValue(identCharacterData);
        }
    }
    
    /**
     * Sets (as xml) the "IdentCharacterData" element
     */
    public void xsetIdentCharacterData(org.apache.xmlbeans.XmlString identCharacterData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTCHARACTERDATA$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(IDENTCHARACTERDATA$4);
            }
            target.set(identCharacterData);
        }
    }
    
    /**
     * Unsets the "IdentCharacterData" element
     */
    public void unsetIdentCharacterData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTCHARACTERDATA$4, 0);
        }
    }
    
    /**
     * Gets the "POSLocation" element
     */
    public java.lang.String getPOSLocation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSLOCATION$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "POSLocation" element
     */
    public org.apache.xmlbeans.XmlString xgetPOSLocation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSLOCATION$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "POSLocation" element
     */
    public boolean isSetPOSLocation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSLOCATION$6) != 0;
        }
    }
    
    /**
     * Sets the "POSLocation" element
     */
    public void setPOSLocation(java.lang.String posLocation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSLOCATION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSLOCATION$6);
            }
            target.setStringValue(posLocation);
        }
    }
    
    /**
     * Sets (as xml) the "POSLocation" element
     */
    public void xsetPOSLocation(org.apache.xmlbeans.XmlString posLocation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSLOCATION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(POSLOCATION$6);
            }
            target.set(posLocation);
        }
    }
    
    /**
     * Unsets the "POSLocation" element
     */
    public void unsetPOSLocation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSLOCATION$6, 0);
        }
    }
    
    /**
     * Gets the "POSEntryMode" element
     */
    public java.lang.String getPOSEntryMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSENTRYMODE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "POSEntryMode" element
     */
    public org.apache.xmlbeans.XmlString xgetPOSEntryMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSENTRYMODE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "POSEntryMode" element
     */
    public boolean isSetPOSEntryMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSENTRYMODE$8) != 0;
        }
    }
    
    /**
     * Sets the "POSEntryMode" element
     */
    public void setPOSEntryMode(java.lang.String posEntryMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSENTRYMODE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSENTRYMODE$8);
            }
            target.setStringValue(posEntryMode);
        }
    }
    
    /**
     * Sets (as xml) the "POSEntryMode" element
     */
    public void xsetPOSEntryMode(org.apache.xmlbeans.XmlString posEntryMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSENTRYMODE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(POSENTRYMODE$8);
            }
            target.set(posEntryMode);
        }
    }
    
    /**
     * Unsets the "POSEntryMode" element
     */
    public void unsetPOSEntryMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSENTRYMODE$8, 0);
        }
    }
}
