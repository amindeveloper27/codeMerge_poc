/*
 * XML Type:  HoldInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.HoldInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML HoldInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class HoldInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.HoldInfoType
{
    private static final long serialVersionUID = 1L;
    
    public HoldInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDAMT$0 = 
        new javax.xml.namespace.QName("", "HoldAmt");
    private static final javax.xml.namespace.QName HOLDTYPE$2 = 
        new javax.xml.namespace.QName("", "HoldType");
    private static final javax.xml.namespace.QName HOLDREASON$4 = 
        new javax.xml.namespace.QName("", "HoldReason");
    private static final javax.xml.namespace.QName GUARPARTYIDENT$6 = 
        new javax.xml.namespace.QName("", "GuarPartyIdent");
    private static final javax.xml.namespace.QName MEMO$8 = 
        new javax.xml.namespace.QName("", "Memo");
    
    
    /**
     * Gets the "HoldAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getHoldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(HOLDAMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "HoldAmt" element
     */
    public void setHoldAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType holdAmt)
    {
        generatedSetterHelperImpl(holdAmt, HOLDAMT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "HoldAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewHoldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(HOLDAMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "HoldType" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType.Enum getHoldType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "HoldType" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType xgetHoldType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType)get_store().find_element_user(HOLDTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "HoldType" element
     */
    public boolean isSetHoldType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "HoldType" element
     */
    public void setHoldType(com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType.Enum holdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDTYPE$2);
            }
            target.setEnumValue(holdType);
        }
    }
    
    /**
     * Sets (as xml) the "HoldType" element
     */
    public void xsetHoldType(com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType holdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType)get_store().find_element_user(HOLDTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.HoldTypeEnumType)get_store().add_element_user(HOLDTYPE$2);
            }
            target.set(holdType);
        }
    }
    
    /**
     * Unsets the "HoldType" element
     */
    public void unsetHoldType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "HoldReason" element
     */
    public java.lang.String getHoldReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDREASON$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HoldReason" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type xgetHoldReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().find_element_user(HOLDREASON$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "HoldReason" element
     */
    public boolean isSetHoldReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDREASON$4) != 0;
        }
    }
    
    /**
     * Sets the "HoldReason" element
     */
    public void setHoldReason(java.lang.String holdReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDREASON$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDREASON$4);
            }
            target.setStringValue(holdReason);
        }
    }
    
    /**
     * Sets (as xml) the "HoldReason" element
     */
    public void xsetHoldReason(com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type holdReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().find_element_user(HOLDREASON$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().add_element_user(HOLDREASON$4);
            }
            target.set(holdReason);
        }
    }
    
    /**
     * Unsets the "HoldReason" element
     */
    public void unsetHoldReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDREASON$4, 0);
        }
    }
    
    /**
     * Gets the "GuarPartyIdent" element
     */
    public java.lang.String getGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARPARTYIDENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GuarPartyIdent" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(GUARPARTYIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "GuarPartyIdent" element
     */
    public boolean isSetGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GUARPARTYIDENT$6) != 0;
        }
    }
    
    /**
     * Sets the "GuarPartyIdent" element
     */
    public void setGuarPartyIdent(java.lang.String guarPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARPARTYIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GUARPARTYIDENT$6);
            }
            target.setStringValue(guarPartyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "GuarPartyIdent" element
     */
    public void xsetGuarPartyIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type guarPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(GUARPARTYIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(GUARPARTYIDENT$6);
            }
            target.set(guarPartyIdent);
        }
    }
    
    /**
     * Unsets the "GuarPartyIdent" element
     */
    public void unsetGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GUARPARTYIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "Memo" element
     */
    public java.lang.String getMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Memo" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Memo" element
     */
    public boolean isSetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$8) != 0;
        }
    }
    
    /**
     * Sets the "Memo" element
     */
    public void setMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$8);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$8);
            }
            target.set(memo);
        }
    }
    
    /**
     * Unsets the "Memo" element
     */
    public void unsetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$8, 0);
        }
    }
}
