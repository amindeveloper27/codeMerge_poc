/*
 * XML Type:  POSAgentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML POSAgentType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class POSAgentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType
{
    private static final long serialVersionUID = 1L;
    
    public POSAgentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AGENTTYPE$0 = 
        new javax.xml.namespace.QName("", "AgentType");
    private static final javax.xml.namespace.QName AGENTIDENT$2 = 
        new javax.xml.namespace.QName("", "AgentIdent");
    private static final javax.xml.namespace.QName INPUTDT$4 = 
        new javax.xml.namespace.QName("", "InputDt");
    
    
    /**
     * Gets the "AgentType" element
     */
    public java.lang.String getAgentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AgentType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.AgentTypeOpenEnumType xgetAgentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AgentTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AgentTypeOpenEnumType)get_store().find_element_user(AGENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AgentType" element
     */
    public boolean isSetAgentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AGENTTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "AgentType" element
     */
    public void setAgentType(java.lang.String agentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AGENTTYPE$0);
            }
            target.setStringValue(agentType);
        }
    }
    
    /**
     * Sets (as xml) the "AgentType" element
     */
    public void xsetAgentType(com.cibeg.www.esb.common.v6_0.enums.AgentTypeOpenEnumType agentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AgentTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AgentTypeOpenEnumType)get_store().find_element_user(AGENTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.AgentTypeOpenEnumType)get_store().add_element_user(AGENTTYPE$0);
            }
            target.set(agentType);
        }
    }
    
    /**
     * Unsets the "AgentType" element
     */
    public void unsetAgentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AGENTTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "AgentIdent" element
     */
    public java.lang.String getAgentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGENTIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AgentIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetAgentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(AGENTIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AgentIdent" element
     */
    public boolean isSetAgentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AGENTIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "AgentIdent" element
     */
    public void setAgentIdent(java.lang.String agentIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGENTIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AGENTIDENT$2);
            }
            target.setStringValue(agentIdent);
        }
    }
    
    /**
     * Sets (as xml) the "AgentIdent" element
     */
    public void xsetAgentIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type agentIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(AGENTIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(AGENTIDENT$2);
            }
            target.set(agentIdent);
        }
    }
    
    /**
     * Unsets the "AgentIdent" element
     */
    public void unsetAgentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AGENTIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "InputDt" element
     */
    public java.util.Calendar getInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "InputDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType xgetInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().find_element_user(INPUTDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "InputDt" element
     */
    public boolean isSetInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INPUTDT$4) != 0;
        }
    }
    
    /**
     * Sets the "InputDt" element
     */
    public void setInputDt(java.util.Calendar inputDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INPUTDT$4);
            }
            target.setCalendarValue(inputDt);
        }
    }
    
    /**
     * Sets (as xml) the "InputDt" element
     */
    public void xsetInputDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType inputDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().find_element_user(INPUTDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().add_element_user(INPUTDT$4);
            }
            target.set(inputDt);
        }
    }
    
    /**
     * Unsets the "InputDt" element
     */
    public void unsetInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INPUTDT$4, 0);
        }
    }
}
