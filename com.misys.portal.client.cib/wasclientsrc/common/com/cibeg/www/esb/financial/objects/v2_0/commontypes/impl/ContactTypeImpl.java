/*
 * XML Type:  ContactType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML ContactType(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class ContactTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.ContactType
{
    
    public ContactTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOCATOR$0 = 
        new javax.xml.namespace.QName("", "Locator");
    private static final javax.xml.namespace.QName CONTACTTYPE$2 = 
        new javax.xml.namespace.QName("", "ContactType");
    private static final javax.xml.namespace.QName PREFERREDIND$4 = 
        new javax.xml.namespace.QName("", "PreferredInd");
    private static final javax.xml.namespace.QName CONTACTNAME$6 = 
        new javax.xml.namespace.QName("", "ContactName");
    private static final javax.xml.namespace.QName TIMEFRAME$8 = 
        new javax.xml.namespace.QName("", "TimeFrame");
    private static final javax.xml.namespace.QName JOBTITLE$10 = 
        new javax.xml.namespace.QName("", "JobTitle");
    private static final javax.xml.namespace.QName DONOTSOLICITIND$12 = 
        new javax.xml.namespace.QName("", "DoNotSolicitInd");
    
    
    /**
     * Gets the "Locator" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType getLocator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType)get_store().find_element_user(LOCATOR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Locator" element
     */
    public boolean isSetLocator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOCATOR$0) != 0;
        }
    }
    
    /**
     * Sets the "Locator" element
     */
    public void setLocator(com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType locator)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType)get_store().find_element_user(LOCATOR$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType)get_store().add_element_user(LOCATOR$0);
            }
            target.set(locator);
        }
    }
    
    /**
     * Appends and returns a new empty "Locator" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType addNewLocator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType)get_store().add_element_user(LOCATOR$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Locator" element
     */
    public void unsetLocator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOCATOR$0, 0);
        }
    }
    
    /**
     * Gets the "ContactType" element
     */
    public java.lang.String getContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ContactType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.ContactTypeOpenEnumType xgetContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ContactTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ContactTypeOpenEnumType)get_store().find_element_user(CONTACTTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ContactType" element
     */
    public boolean isSetContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "ContactType" element
     */
    public void setContactType(java.lang.String contactType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTACTTYPE$2);
            }
            target.setStringValue(contactType);
        }
    }
    
    /**
     * Sets (as xml) the "ContactType" element
     */
    public void xsetContactType(com.cibeg.www.esb.common.v2_0.enums.ContactTypeOpenEnumType contactType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ContactTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ContactTypeOpenEnumType)get_store().find_element_user(CONTACTTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.ContactTypeOpenEnumType)get_store().add_element_user(CONTACTTYPE$2);
            }
            target.set(contactType);
        }
    }
    
    /**
     * Unsets the "ContactType" element
     */
    public void unsetContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "PreferredInd" element
     */
    public boolean getPreferredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERREDIND$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreferredInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetPreferredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PREFERREDIND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PreferredInd" element
     */
    public boolean isSetPreferredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREFERREDIND$4) != 0;
        }
    }
    
    /**
     * Sets the "PreferredInd" element
     */
    public void setPreferredInd(boolean preferredInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERREDIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREFERREDIND$4);
            }
            target.setBooleanValue(preferredInd);
        }
    }
    
    /**
     * Sets (as xml) the "PreferredInd" element
     */
    public void xsetPreferredInd(org.apache.xmlbeans.XmlBoolean preferredInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PREFERREDIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(PREFERREDIND$4);
            }
            target.set(preferredInd);
        }
    }
    
    /**
     * Unsets the "PreferredInd" element
     */
    public void unsetPreferredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREFERREDIND$4, 0);
        }
    }
    
    /**
     * Gets the "ContactName" element
     */
    public java.lang.String getContactName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTNAME$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ContactName" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetContactName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(CONTACTNAME$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ContactName" element
     */
    public boolean isSetContactName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTNAME$6) != 0;
        }
    }
    
    /**
     * Sets the "ContactName" element
     */
    public void setContactName(java.lang.String contactName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTNAME$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTACTNAME$6);
            }
            target.setStringValue(contactName);
        }
    }
    
    /**
     * Sets (as xml) the "ContactName" element
     */
    public void xsetContactName(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type contactName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(CONTACTNAME$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().add_element_user(CONTACTNAME$6);
            }
            target.set(contactName);
        }
    }
    
    /**
     * Unsets the "ContactName" element
     */
    public void unsetContactName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTNAME$6, 0);
        }
    }
    
    /**
     * Gets the "TimeFrame" element
     */
    public java.util.Calendar getTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEFRAME$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TimeFrame" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType xgetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(TIMEFRAME$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "TimeFrame" element
     */
    public boolean isSetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIMEFRAME$8) != 0;
        }
    }
    
    /**
     * Sets the "TimeFrame" element
     */
    public void setTimeFrame(java.util.Calendar timeFrame)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEFRAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIMEFRAME$8);
            }
            target.setCalendarValue(timeFrame);
        }
    }
    
    /**
     * Sets (as xml) the "TimeFrame" element
     */
    public void xsetTimeFrame(com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType timeFrame)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(TIMEFRAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().add_element_user(TIMEFRAME$8);
            }
            target.set(timeFrame);
        }
    }
    
    /**
     * Unsets the "TimeFrame" element
     */
    public void unsetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIMEFRAME$8, 0);
        }
    }
    
    /**
     * Gets the "JobTitle" element
     */
    public java.lang.String getJobTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOBTITLE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "JobTitle" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C32Type xgetJobTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C32Type)get_store().find_element_user(JOBTITLE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "JobTitle" element
     */
    public boolean isSetJobTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(JOBTITLE$10) != 0;
        }
    }
    
    /**
     * Sets the "JobTitle" element
     */
    public void setJobTitle(java.lang.String jobTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOBTITLE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(JOBTITLE$10);
            }
            target.setStringValue(jobTitle);
        }
    }
    
    /**
     * Sets (as xml) the "JobTitle" element
     */
    public void xsetJobTitle(com.cibeg.www.esb.common.v2_0.simpletypes.C32Type jobTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C32Type)get_store().find_element_user(JOBTITLE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C32Type)get_store().add_element_user(JOBTITLE$10);
            }
            target.set(jobTitle);
        }
    }
    
    /**
     * Unsets the "JobTitle" element
     */
    public void unsetJobTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(JOBTITLE$10, 0);
        }
    }
    
    /**
     * Gets the "DoNotSolicitInd" element
     */
    public boolean getDoNotSolicitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DONOTSOLICITIND$12, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "DoNotSolicitInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetDoNotSolicitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(DONOTSOLICITIND$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "DoNotSolicitInd" element
     */
    public boolean isSetDoNotSolicitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DONOTSOLICITIND$12) != 0;
        }
    }
    
    /**
     * Sets the "DoNotSolicitInd" element
     */
    public void setDoNotSolicitInd(boolean doNotSolicitInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DONOTSOLICITIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DONOTSOLICITIND$12);
            }
            target.setBooleanValue(doNotSolicitInd);
        }
    }
    
    /**
     * Sets (as xml) the "DoNotSolicitInd" element
     */
    public void xsetDoNotSolicitInd(org.apache.xmlbeans.XmlBoolean doNotSolicitInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(DONOTSOLICITIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(DONOTSOLICITIND$12);
            }
            target.set(doNotSolicitInd);
        }
    }
    
    /**
     * Unsets the "DoNotSolicitInd" element
     */
    public void unsetDoNotSolicitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DONOTSOLICITIND$12, 0);
        }
    }
}
