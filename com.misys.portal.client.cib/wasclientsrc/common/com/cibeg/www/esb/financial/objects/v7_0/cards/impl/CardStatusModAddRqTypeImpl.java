/*
 * XML Type:  CardStatusModAddRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CardStatusModAddRqType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CardStatusModAddRqTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRqType
{
    private static final long serialVersionUID = 1L;
    
    public CardStatusModAddRqTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STOPCODE$0 = 
        new javax.xml.namespace.QName("", "StopCode");
    private static final javax.xml.namespace.QName STOPREASON$2 = 
        new javax.xml.namespace.QName("", "StopReason");
    private static final javax.xml.namespace.QName ACTIONCODE$4 = 
        new javax.xml.namespace.QName("", "ActionCode");
    private static final javax.xml.namespace.QName REGIONCODE$6 = 
        new javax.xml.namespace.QName("", "RegionCode");
    private static final javax.xml.namespace.QName REISSUEIND$8 = 
        new javax.xml.namespace.QName("", "ReissueInd");
    private static final javax.xml.namespace.QName ACTIVATIONIND$10 = 
        new javax.xml.namespace.QName("", "ActivationInd");
    
    
    /**
     * Gets the "StopCode" element
     */
    public java.lang.String getStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(STOPCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopCode" element
     */
    public boolean isSetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "StopCode" element
     */
    public void setStopCode(java.lang.String stopCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPCODE$0);
            }
            target.setStringValue(stopCode);
        }
    }
    
    /**
     * Sets (as xml) the "StopCode" element
     */
    public void xsetStopCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type stopCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(STOPCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(STOPCODE$0);
            }
            target.set(stopCode);
        }
    }
    
    /**
     * Unsets the "StopCode" element
     */
    public void unsetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPCODE$0, 0);
        }
    }
    
    /**
     * Gets the "StopReason" element
     */
    public java.lang.String getStopReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPREASON$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopReason" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type xgetStopReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(STOPREASON$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopReason" element
     */
    public boolean isSetStopReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPREASON$2) != 0;
        }
    }
    
    /**
     * Sets the "StopReason" element
     */
    public void setStopReason(java.lang.String stopReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPREASON$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPREASON$2);
            }
            target.setStringValue(stopReason);
        }
    }
    
    /**
     * Sets (as xml) the "StopReason" element
     */
    public void xsetStopReason(com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type stopReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(STOPREASON$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().add_element_user(STOPREASON$2);
            }
            target.set(stopReason);
        }
    }
    
    /**
     * Unsets the "StopReason" element
     */
    public void unsetStopReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPREASON$2, 0);
        }
    }
    
    /**
     * Gets the "ActionCode" element
     */
    public java.lang.String getActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIONCODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActionCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(ACTIONCODE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ActionCode" element
     */
    public void setActionCode(java.lang.String actionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIONCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIONCODE$4);
            }
            target.setStringValue(actionCode);
        }
    }
    
    /**
     * Sets (as xml) the "ActionCode" element
     */
    public void xsetActionCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type actionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(ACTIONCODE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(ACTIONCODE$4);
            }
            target.set(actionCode);
        }
    }
    
    /**
     * Gets the "RegionCode" element
     */
    public java.lang.String getRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGIONCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RegionCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(REGIONCODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "RegionCode" element
     */
    public boolean isSetRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGIONCODE$6) != 0;
        }
    }
    
    /**
     * Sets the "RegionCode" element
     */
    public void setRegionCode(java.lang.String regionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGIONCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGIONCODE$6);
            }
            target.setStringValue(regionCode);
        }
    }
    
    /**
     * Sets (as xml) the "RegionCode" element
     */
    public void xsetRegionCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type regionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(REGIONCODE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(REGIONCODE$6);
            }
            target.set(regionCode);
        }
    }
    
    /**
     * Unsets the "RegionCode" element
     */
    public void unsetRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGIONCODE$6, 0);
        }
    }
    
    /**
     * Gets the "ReissueInd" element
     */
    public java.lang.String getReissueInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REISSUEIND$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReissueInd" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetReissueInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(REISSUEIND$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ReissueInd" element
     */
    public void setReissueInd(java.lang.String reissueInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REISSUEIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REISSUEIND$8);
            }
            target.setStringValue(reissueInd);
        }
    }
    
    /**
     * Sets (as xml) the "ReissueInd" element
     */
    public void xsetReissueInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type reissueInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(REISSUEIND$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(REISSUEIND$8);
            }
            target.set(reissueInd);
        }
    }
    
    /**
     * Gets the "ActivationInd" element
     */
    public boolean getActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$10, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ActivationInd" element
     */
    public void setActivationInd(boolean activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONIND$10);
            }
            target.setBooleanValue(activationInd);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationInd" element
     */
    public void xsetActivationInd(org.apache.xmlbeans.XmlBoolean activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ACTIVATIONIND$10);
            }
            target.set(activationInd);
        }
    }
}
