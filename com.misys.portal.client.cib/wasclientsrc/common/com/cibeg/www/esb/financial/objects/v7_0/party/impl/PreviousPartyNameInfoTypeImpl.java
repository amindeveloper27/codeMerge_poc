/*
 * XML Type:  PreviousPartyNameInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML PreviousPartyNameInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class PreviousPartyNameInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PreviousPartyNameInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PREVIOUSNAME$0 = 
        new javax.xml.namespace.QName("", "PreviousName");
    private static final javax.xml.namespace.QName CHANGEDT$2 = 
        new javax.xml.namespace.QName("", "ChangeDt");
    private static final javax.xml.namespace.QName CHANGEREASON$4 = 
        new javax.xml.namespace.QName("", "ChangeReason");
    
    
    /**
     * Gets the "PreviousName" element
     */
    public java.lang.String getPreviousName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREVIOUSNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreviousName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPreviousName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PREVIOUSNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PreviousName" element
     */
    public boolean isSetPreviousName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREVIOUSNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "PreviousName" element
     */
    public void setPreviousName(java.lang.String previousName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREVIOUSNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREVIOUSNAME$0);
            }
            target.setStringValue(previousName);
        }
    }
    
    /**
     * Sets (as xml) the "PreviousName" element
     */
    public void xsetPreviousName(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type previousName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PREVIOUSNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(PREVIOUSNAME$0);
            }
            target.set(previousName);
        }
    }
    
    /**
     * Unsets the "PreviousName" element
     */
    public void unsetPreviousName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREVIOUSNAME$0, 0);
        }
    }
    
    /**
     * Gets the "ChangeDt" element
     */
    public java.util.Calendar getChangeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANGEDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChangeDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetChangeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(CHANGEDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChangeDt" element
     */
    public boolean isSetChangeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHANGEDT$2) != 0;
        }
    }
    
    /**
     * Sets the "ChangeDt" element
     */
    public void setChangeDt(java.util.Calendar changeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANGEDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHANGEDT$2);
            }
            target.setCalendarValue(changeDt);
        }
    }
    
    /**
     * Sets (as xml) the "ChangeDt" element
     */
    public void xsetChangeDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType changeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(CHANGEDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(CHANGEDT$2);
            }
            target.set(changeDt);
        }
    }
    
    /**
     * Unsets the "ChangeDt" element
     */
    public void unsetChangeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHANGEDT$2, 0);
        }
    }
    
    /**
     * Gets the "ChangeReason" element
     */
    public java.lang.String getChangeReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANGEREASON$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChangeReason" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetChangeReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CHANGEREASON$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChangeReason" element
     */
    public boolean isSetChangeReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHANGEREASON$4) != 0;
        }
    }
    
    /**
     * Sets the "ChangeReason" element
     */
    public void setChangeReason(java.lang.String changeReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANGEREASON$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHANGEREASON$4);
            }
            target.setStringValue(changeReason);
        }
    }
    
    /**
     * Sets (as xml) the "ChangeReason" element
     */
    public void xsetChangeReason(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type changeReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CHANGEREASON$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(CHANGEREASON$4);
            }
            target.set(changeReason);
        }
    }
    
    /**
     * Unsets the "ChangeReason" element
     */
    public void unsetChangeReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHANGEREASON$4, 0);
        }
    }
}
