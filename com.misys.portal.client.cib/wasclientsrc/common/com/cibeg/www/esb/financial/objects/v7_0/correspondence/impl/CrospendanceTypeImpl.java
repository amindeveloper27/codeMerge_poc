/*
 * XML Type:  CrospendanceType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/correspondence
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.correspondence.impl;
/**
 * An XML CrospendanceType(@http://www.cibeg.com/esb/financial/objects/v7.0/correspondence).
 *
 * This is a complex type.
 */
public class CrospendanceTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType
{
    private static final long serialVersionUID = 1L;
    
    public CrospendanceTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYNAME$0 = 
        new javax.xml.namespace.QName("", "PartyName");
    private static final javax.xml.namespace.QName CORRESPONDENCEIDENT$2 = 
        new javax.xml.namespace.QName("", "CorrespondenceIdent");
    private static final javax.xml.namespace.QName DESC$4 = 
        new javax.xml.namespace.QName("", "Desc");
    private static final javax.xml.namespace.QName VERSION$6 = 
        new javax.xml.namespace.QName("", "Version");
    private static final javax.xml.namespace.QName SUBJECT$8 = 
        new javax.xml.namespace.QName("", "Subject");
    private static final javax.xml.namespace.QName MESSAGEBODY$10 = 
        new javax.xml.namespace.QName("", "MessageBody");
    private static final javax.xml.namespace.QName CORRESPONDENCETYPE$12 = 
        new javax.xml.namespace.QName("", "CorrespondenceType");
    private static final javax.xml.namespace.QName DELIVERYMETHOD$14 = 
        new javax.xml.namespace.QName("", "DeliveryMethod");
    private static final javax.xml.namespace.QName DELIVERYDATA$16 = 
        new javax.xml.namespace.QName("", "DeliveryData");
    private static final javax.xml.namespace.QName DELIVERYDTTM$18 = 
        new javax.xml.namespace.QName("", "DeliveryDtTm");
    private static final javax.xml.namespace.QName CAMPAIGNIDENT$20 = 
        new javax.xml.namespace.QName("", "CampaignIdent");
    private static final javax.xml.namespace.QName FORMIMGLOC$22 = 
        new javax.xml.namespace.QName("", "FormImgLoc");
    private static final javax.xml.namespace.QName BATCHNUM$24 = 
        new javax.xml.namespace.QName("", "BatchNum");
    
    
    /**
     * Gets the "PartyName" element
     */
    public java.lang.String getPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyName" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYNAME$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyName" element
     */
    public void setPartyName(java.lang.String partyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYNAME$0);
            }
            target.setStringValue(partyName);
        }
    }
    
    /**
     * Sets (as xml) the "PartyName" element
     */
    public void xsetPartyName(org.apache.xmlbeans.XmlString partyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYNAME$0);
            }
            target.set(partyName);
        }
    }
    
    /**
     * Gets the "CorrespondenceIdent" element
     */
    public java.lang.String getCorrespondenceIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENCEIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CorrespondenceIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCorrespondenceIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CORRESPONDENCEIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CorrespondenceIdent" element
     */
    public boolean isSetCorrespondenceIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORRESPONDENCEIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "CorrespondenceIdent" element
     */
    public void setCorrespondenceIdent(java.lang.String correspondenceIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENCEIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENCEIDENT$2);
            }
            target.setStringValue(correspondenceIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CorrespondenceIdent" element
     */
    public void xsetCorrespondenceIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type correspondenceIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CORRESPONDENCEIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CORRESPONDENCEIDENT$2);
            }
            target.set(correspondenceIdent);
        }
    }
    
    /**
     * Unsets the "CorrespondenceIdent" element
     */
    public void unsetCorrespondenceIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORRESPONDENCEIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(DESC$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$4) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$4);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(DESC$4);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$4, 0);
        }
    }
    
    /**
     * Gets the "Version" element
     */
    public java.lang.String getVersion()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VERSION$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Version" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetVersion()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(VERSION$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Version" element
     */
    public boolean isSetVersion()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VERSION$6) != 0;
        }
    }
    
    /**
     * Sets the "Version" element
     */
    public void setVersion(java.lang.String version)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VERSION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VERSION$6);
            }
            target.setStringValue(version);
        }
    }
    
    /**
     * Sets (as xml) the "Version" element
     */
    public void xsetVersion(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type version)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(VERSION$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(VERSION$6);
            }
            target.set(version);
        }
    }
    
    /**
     * Unsets the "Version" element
     */
    public void unsetVersion()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VERSION$6, 0);
        }
    }
    
    /**
     * Gets the "Subject" element
     */
    public java.lang.String getSubject()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Subject" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetSubject()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(SUBJECT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Subject" element
     */
    public boolean isSetSubject()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBJECT$8) != 0;
        }
    }
    
    /**
     * Sets the "Subject" element
     */
    public void setSubject(java.lang.String subject)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBJECT$8);
            }
            target.setStringValue(subject);
        }
    }
    
    /**
     * Sets (as xml) the "Subject" element
     */
    public void xsetSubject(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type subject)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(SUBJECT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(SUBJECT$8);
            }
            target.set(subject);
        }
    }
    
    /**
     * Unsets the "Subject" element
     */
    public void unsetSubject()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBJECT$8, 0);
        }
    }
    
    /**
     * Gets the "MessageBody" element
     */
    public java.lang.String getMessageBody()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEBODY$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MessageBody" element
     */
    public org.apache.xmlbeans.XmlString xgetMessageBody()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGEBODY$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "MessageBody" element
     */
    public void setMessageBody(java.lang.String messageBody)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MESSAGEBODY$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MESSAGEBODY$10);
            }
            target.setStringValue(messageBody);
        }
    }
    
    /**
     * Sets (as xml) the "MessageBody" element
     */
    public void xsetMessageBody(org.apache.xmlbeans.XmlString messageBody)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MESSAGEBODY$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MESSAGEBODY$10);
            }
            target.set(messageBody);
        }
    }
    
    /**
     * Gets the "CorrespondenceType" element
     */
    public java.lang.String getCorrespondenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENCETYPE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CorrespondenceType" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCorrespondenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CORRESPONDENCETYPE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CorrespondenceType" element
     */
    public boolean isSetCorrespondenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORRESPONDENCETYPE$12) != 0;
        }
    }
    
    /**
     * Sets the "CorrespondenceType" element
     */
    public void setCorrespondenceType(java.lang.String correspondenceType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORRESPONDENCETYPE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORRESPONDENCETYPE$12);
            }
            target.setStringValue(correspondenceType);
        }
    }
    
    /**
     * Sets (as xml) the "CorrespondenceType" element
     */
    public void xsetCorrespondenceType(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type correspondenceType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CORRESPONDENCETYPE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CORRESPONDENCETYPE$12);
            }
            target.set(correspondenceType);
        }
    }
    
    /**
     * Unsets the "CorrespondenceType" element
     */
    public void unsetCorrespondenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORRESPONDENCETYPE$12, 0);
        }
    }
    
    /**
     * Gets the "DeliveryMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType.Enum getDeliveryMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYMETHOD$14, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType xgetDeliveryMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType)get_store().find_element_user(DELIVERYMETHOD$14, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DeliveryMethod" element
     */
    public void setDeliveryMethod(com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType.Enum deliveryMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYMETHOD$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYMETHOD$14);
            }
            target.setEnumValue(deliveryMethod);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryMethod" element
     */
    public void xsetDeliveryMethod(com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType deliveryMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType)get_store().find_element_user(DELIVERYMETHOD$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.DeliveryMethodEnumType)get_store().add_element_user(DELIVERYMETHOD$14);
            }
            target.set(deliveryMethod);
        }
    }
    
    /**
     * Gets the "DeliveryData" element
     */
    public java.lang.String getDeliveryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDATA$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryData" element
     */
    public org.apache.xmlbeans.XmlString xgetDeliveryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DELIVERYDATA$16, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DeliveryData" element
     */
    public void setDeliveryData(java.lang.String deliveryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDATA$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYDATA$16);
            }
            target.setStringValue(deliveryData);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryData" element
     */
    public void xsetDeliveryData(org.apache.xmlbeans.XmlString deliveryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DELIVERYDATA$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DELIVERYDATA$16);
            }
            target.set(deliveryData);
        }
    }
    
    /**
     * Gets the "DeliveryDtTm" element
     */
    public java.util.Calendar getDeliveryDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDTTM$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryDtTm" element
     */
    public org.apache.xmlbeans.XmlDateTime xgetDeliveryDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(DELIVERYDTTM$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "DeliveryDtTm" element
     */
    public boolean isSetDeliveryDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DELIVERYDTTM$18) != 0;
        }
    }
    
    /**
     * Sets the "DeliveryDtTm" element
     */
    public void setDeliveryDtTm(java.util.Calendar deliveryDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDTTM$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYDTTM$18);
            }
            target.setCalendarValue(deliveryDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryDtTm" element
     */
    public void xsetDeliveryDtTm(org.apache.xmlbeans.XmlDateTime deliveryDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(DELIVERYDTTM$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDateTime)get_store().add_element_user(DELIVERYDTTM$18);
            }
            target.set(deliveryDtTm);
        }
    }
    
    /**
     * Unsets the "DeliveryDtTm" element
     */
    public void unsetDeliveryDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DELIVERYDTTM$18, 0);
        }
    }
    
    /**
     * Gets the "CampaignIdent" element
     */
    public java.lang.String getCampaignIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNIDENT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CampaignIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCampaignIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CAMPAIGNIDENT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "CampaignIdent" element
     */
    public boolean isSetCampaignIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAMPAIGNIDENT$20) != 0;
        }
    }
    
    /**
     * Sets the "CampaignIdent" element
     */
    public void setCampaignIdent(java.lang.String campaignIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNIDENT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAMPAIGNIDENT$20);
            }
            target.setStringValue(campaignIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CampaignIdent" element
     */
    public void xsetCampaignIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type campaignIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CAMPAIGNIDENT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CAMPAIGNIDENT$20);
            }
            target.set(campaignIdent);
        }
    }
    
    /**
     * Unsets the "CampaignIdent" element
     */
    public void unsetCampaignIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAMPAIGNIDENT$20, 0);
        }
    }
    
    /**
     * Gets the "FormImgLoc" element
     */
    public java.lang.String getFormImgLoc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMIMGLOC$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FormImgLoc" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetFormImgLoc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(FORMIMGLOC$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "FormImgLoc" element
     */
    public boolean isSetFormImgLoc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FORMIMGLOC$22) != 0;
        }
    }
    
    /**
     * Sets the "FormImgLoc" element
     */
    public void setFormImgLoc(java.lang.String formImgLoc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORMIMGLOC$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORMIMGLOC$22);
            }
            target.setStringValue(formImgLoc);
        }
    }
    
    /**
     * Sets (as xml) the "FormImgLoc" element
     */
    public void xsetFormImgLoc(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type formImgLoc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(FORMIMGLOC$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().add_element_user(FORMIMGLOC$22);
            }
            target.set(formImgLoc);
        }
    }
    
    /**
     * Unsets the "FormImgLoc" element
     */
    public void unsetFormImgLoc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FORMIMGLOC$22, 0);
        }
    }
    
    /**
     * Gets the "BatchNum" element
     */
    public java.lang.String getBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHNUM$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BatchNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(BATCHNUM$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "BatchNum" element
     */
    public boolean isSetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BATCHNUM$24) != 0;
        }
    }
    
    /**
     * Sets the "BatchNum" element
     */
    public void setBatchNum(java.lang.String batchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHNUM$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BATCHNUM$24);
            }
            target.setStringValue(batchNum);
        }
    }
    
    /**
     * Sets (as xml) the "BatchNum" element
     */
    public void xsetBatchNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type batchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(BATCHNUM$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(BATCHNUM$24);
            }
            target.set(batchNum);
        }
    }
    
    /**
     * Unsets the "BatchNum" element
     */
    public void unsetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BATCHNUM$24, 0);
        }
    }
}
