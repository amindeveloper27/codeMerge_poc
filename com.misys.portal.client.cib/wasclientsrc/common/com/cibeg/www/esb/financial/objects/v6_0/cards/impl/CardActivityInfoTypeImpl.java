/*
 * XML Type:  CardActivityInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML CardActivityInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CardActivityInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CardActivityInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACTIVITYUSERIDENT$0 = 
        new javax.xml.namespace.QName("", "ActivityUserIdent");
    private static final javax.xml.namespace.QName ACTIVITYTYPE$2 = 
        new javax.xml.namespace.QName("", "ActivityType");
    private static final javax.xml.namespace.QName ACTIVITYDESC$4 = 
        new javax.xml.namespace.QName("", "ActivityDesc");
    private static final javax.xml.namespace.QName ACTIVITYDT$6 = 
        new javax.xml.namespace.QName("", "ActivityDt");
    private static final javax.xml.namespace.QName ACTIVITYTM$8 = 
        new javax.xml.namespace.QName("", "ActivityTm");
    private static final javax.xml.namespace.QName ACTIVITYREASON$10 = 
        new javax.xml.namespace.QName("", "ActivityReason");
    private static final javax.xml.namespace.QName ACTIVITYSUPERUSERIDENT$12 = 
        new javax.xml.namespace.QName("", "ActivitySuperUserIdent");
    
    
    /**
     * Gets the "ActivityUserIdent" element
     */
    public java.lang.String getActivityUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYUSERIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityUserIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetActivityUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(ACTIVITYUSERIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityUserIdent" element
     */
    public boolean isSetActivityUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYUSERIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "ActivityUserIdent" element
     */
    public void setActivityUserIdent(java.lang.String activityUserIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYUSERIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYUSERIDENT$0);
            }
            target.setStringValue(activityUserIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityUserIdent" element
     */
    public void xsetActivityUserIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type activityUserIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(ACTIVITYUSERIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().add_element_user(ACTIVITYUSERIDENT$0);
            }
            target.set(activityUserIdent);
        }
    }
    
    /**
     * Unsets the "ActivityUserIdent" element
     */
    public void unsetActivityUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYUSERIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "ActivityType" element
     */
    public java.lang.String getActivityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityType" element
     */
    public org.apache.xmlbeans.XmlString xgetActivityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVITYTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityType" element
     */
    public boolean isSetActivityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "ActivityType" element
     */
    public void setActivityType(java.lang.String activityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYTYPE$2);
            }
            target.setStringValue(activityType);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityType" element
     */
    public void xsetActivityType(org.apache.xmlbeans.XmlString activityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVITYTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIVITYTYPE$2);
            }
            target.set(activityType);
        }
    }
    
    /**
     * Unsets the "ActivityType" element
     */
    public void unsetActivityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "ActivityDesc" element
     */
    public java.lang.String getActivityDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYDESC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityDesc" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetActivityDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(ACTIVITYDESC$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityDesc" element
     */
    public boolean isSetActivityDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYDESC$4) != 0;
        }
    }
    
    /**
     * Sets the "ActivityDesc" element
     */
    public void setActivityDesc(java.lang.String activityDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYDESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYDESC$4);
            }
            target.setStringValue(activityDesc);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityDesc" element
     */
    public void xsetActivityDesc(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type activityDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(ACTIVITYDESC$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(ACTIVITYDESC$4);
            }
            target.set(activityDesc);
        }
    }
    
    /**
     * Unsets the "ActivityDesc" element
     */
    public void unsetActivityDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYDESC$4, 0);
        }
    }
    
    /**
     * Gets the "ActivityDt" element
     */
    public java.util.Calendar getActivityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType xgetActivityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().find_element_user(ACTIVITYDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityDt" element
     */
    public boolean isSetActivityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYDT$6) != 0;
        }
    }
    
    /**
     * Sets the "ActivityDt" element
     */
    public void setActivityDt(java.util.Calendar activityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYDT$6);
            }
            target.setCalendarValue(activityDt);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityDt" element
     */
    public void xsetActivityDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType activityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().find_element_user(ACTIVITYDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().add_element_user(ACTIVITYDT$6);
            }
            target.set(activityDt);
        }
    }
    
    /**
     * Unsets the "ActivityDt" element
     */
    public void unsetActivityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYDT$6, 0);
        }
    }
    
    /**
     * Gets the "ActivityTm" element
     */
    public java.util.Calendar getActivityTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYTM$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityTm" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.TimeType xgetActivityTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.TimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.TimeType)get_store().find_element_user(ACTIVITYTM$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityTm" element
     */
    public boolean isSetActivityTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYTM$8) != 0;
        }
    }
    
    /**
     * Sets the "ActivityTm" element
     */
    public void setActivityTm(java.util.Calendar activityTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYTM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYTM$8);
            }
            target.setCalendarValue(activityTm);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityTm" element
     */
    public void xsetActivityTm(com.cibeg.www.esb.common.v6_0.simpletypes.TimeType activityTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.TimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.TimeType)get_store().find_element_user(ACTIVITYTM$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.TimeType)get_store().add_element_user(ACTIVITYTM$8);
            }
            target.set(activityTm);
        }
    }
    
    /**
     * Unsets the "ActivityTm" element
     */
    public void unsetActivityTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYTM$8, 0);
        }
    }
    
    /**
     * Gets the "ActivityReason" element
     */
    public java.lang.String getActivityReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYREASON$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityReason" element
     */
    public org.apache.xmlbeans.XmlString xgetActivityReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVITYREASON$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityReason" element
     */
    public boolean isSetActivityReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYREASON$10) != 0;
        }
    }
    
    /**
     * Sets the "ActivityReason" element
     */
    public void setActivityReason(java.lang.String activityReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYREASON$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYREASON$10);
            }
            target.setStringValue(activityReason);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityReason" element
     */
    public void xsetActivityReason(org.apache.xmlbeans.XmlString activityReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVITYREASON$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIVITYREASON$10);
            }
            target.set(activityReason);
        }
    }
    
    /**
     * Unsets the "ActivityReason" element
     */
    public void unsetActivityReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYREASON$10, 0);
        }
    }
    
    /**
     * Gets the "ActivitySuperUserIdent" element
     */
    public java.lang.String getActivitySuperUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYSUPERUSERIDENT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivitySuperUserIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetActivitySuperUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(ACTIVITYSUPERUSERIDENT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivitySuperUserIdent" element
     */
    public boolean isSetActivitySuperUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYSUPERUSERIDENT$12) != 0;
        }
    }
    
    /**
     * Sets the "ActivitySuperUserIdent" element
     */
    public void setActivitySuperUserIdent(java.lang.String activitySuperUserIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYSUPERUSERIDENT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYSUPERUSERIDENT$12);
            }
            target.setStringValue(activitySuperUserIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ActivitySuperUserIdent" element
     */
    public void xsetActivitySuperUserIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type activitySuperUserIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(ACTIVITYSUPERUSERIDENT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().add_element_user(ACTIVITYSUPERUSERIDENT$12);
            }
            target.set(activitySuperUserIdent);
        }
    }
    
    /**
     * Unsets the "ActivitySuperUserIdent" element
     */
    public void unsetActivitySuperUserIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYSUPERUSERIDENT$12, 0);
        }
    }
}
