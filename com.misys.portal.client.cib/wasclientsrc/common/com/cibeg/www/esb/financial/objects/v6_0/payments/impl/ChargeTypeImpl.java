/*
 * XML Type:  ChargeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments.impl;
/**
 * An XML ChargeType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public class ChargeTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType
{
    private static final long serialVersionUID = 1L;
    
    public ChargeTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHARGEREGULATION$0 = 
        new javax.xml.namespace.QName("", "ChargeRegulation");
    private static final javax.xml.namespace.QName CHARGETYPE$2 = 
        new javax.xml.namespace.QName("", "ChargeType");
    private static final javax.xml.namespace.QName CHARGESOURCE$4 = 
        new javax.xml.namespace.QName("", "ChargeSource");
    private static final javax.xml.namespace.QName CHARGEAMT$6 = 
        new javax.xml.namespace.QName("", "ChargeAmt");
    private static final javax.xml.namespace.QName CHARGEFOR$8 = 
        new javax.xml.namespace.QName("", "ChargeFor");
    private static final javax.xml.namespace.QName CHARGECODE$10 = 
        new javax.xml.namespace.QName("", "ChargeCode");
    private static final javax.xml.namespace.QName CHARGECOMMISSION$12 = 
        new javax.xml.namespace.QName("", "ChargeCommission");
    private static final javax.xml.namespace.QName CHARGEDT$14 = 
        new javax.xml.namespace.QName("", "ChargeDt");
    private static final javax.xml.namespace.QName CHARGEBOOKDT$16 = 
        new javax.xml.namespace.QName("", "ChargeBookDt");
    private static final javax.xml.namespace.QName DUEDT$18 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName CHARGECAPIND$20 = 
        new javax.xml.namespace.QName("", "ChargeCapInd");
    private static final javax.xml.namespace.QName CHARGEDEBITACCT$22 = 
        new javax.xml.namespace.QName("", "ChargeDebitAcct");
    private static final javax.xml.namespace.QName CHARGEFREQ$24 = 
        new javax.xml.namespace.QName("", "ChargeFreq");
    private static final javax.xml.namespace.QName CHARGECALCBASE$26 = 
        new javax.xml.namespace.QName("", "ChargeCalcBase");
    
    
    /**
     * Gets the "ChargeRegulation" element
     */
    public java.lang.String getChargeRegulation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEREGULATION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeRegulation" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.ChargeRegulationOpenEnumType xgetChargeRegulation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChargeRegulationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChargeRegulationOpenEnumType)get_store().find_element_user(CHARGEREGULATION$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeRegulation" element
     */
    public boolean isSetChargeRegulation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEREGULATION$0) != 0;
        }
    }
    
    /**
     * Sets the "ChargeRegulation" element
     */
    public void setChargeRegulation(java.lang.String chargeRegulation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEREGULATION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEREGULATION$0);
            }
            target.setStringValue(chargeRegulation);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeRegulation" element
     */
    public void xsetChargeRegulation(com.cibeg.www.esb.common.v6_0.enums.ChargeRegulationOpenEnumType chargeRegulation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChargeRegulationOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChargeRegulationOpenEnumType)get_store().find_element_user(CHARGEREGULATION$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.ChargeRegulationOpenEnumType)get_store().add_element_user(CHARGEREGULATION$0);
            }
            target.set(chargeRegulation);
        }
    }
    
    /**
     * Unsets the "ChargeRegulation" element
     */
    public void unsetChargeRegulation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEREGULATION$0, 0);
        }
    }
    
    /**
     * Gets array of all "ChargeType" elements
     */
    public java.lang.String[] getChargeTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGETYPE$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ChargeType" element
     */
    public java.lang.String getChargeTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGETYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ChargeType" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[] xgetChargeTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGETYPE$2, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ChargeType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type xgetChargeTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(CHARGETYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ChargeType" element
     */
    public int sizeOfChargeTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGETYPE$2);
        }
    }
    
    /**
     * Sets array of all "ChargeType" element
     */
    public void setChargeTypeArray(java.lang.String[] chargeTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(chargeTypeArray, CHARGETYPE$2);
        }
    }
    
    /**
     * Sets ith "ChargeType" element
     */
    public void setChargeTypeArray(int i, java.lang.String chargeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGETYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(chargeType);
        }
    }
    
    /**
     * Sets (as xml) array of all "ChargeType" element
     */
    public void xsetChargeTypeArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[]chargeTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(chargeTypeArray, CHARGETYPE$2);
        }
    }
    
    /**
     * Sets (as xml) ith "ChargeType" element
     */
    public void xsetChargeTypeArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type chargeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(CHARGETYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(chargeType);
        }
    }
    
    /**
     * Inserts the value as the ith "ChargeType" element
     */
    public void insertChargeType(int i, java.lang.String chargeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CHARGETYPE$2, i);
            target.setStringValue(chargeType);
        }
    }
    
    /**
     * Appends the value as the last "ChargeType" element
     */
    public void addChargeType(java.lang.String chargeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGETYPE$2);
            target.setStringValue(chargeType);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChargeType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type insertNewChargeType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().insert_element_user(CHARGETYPE$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChargeType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type addNewChargeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().add_element_user(CHARGETYPE$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "ChargeType" element
     */
    public void removeChargeType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGETYPE$2, i);
        }
    }
    
    /**
     * Gets the "ChargeSource" element
     */
    public java.lang.String getChargeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGESOURCE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeSource" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetChargeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(CHARGESOURCE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeSource" element
     */
    public boolean isSetChargeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGESOURCE$4) != 0;
        }
    }
    
    /**
     * Sets the "ChargeSource" element
     */
    public void setChargeSource(java.lang.String chargeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGESOURCE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGESOURCE$4);
            }
            target.setStringValue(chargeSource);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeSource" element
     */
    public void xsetChargeSource(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type chargeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(CHARGESOURCE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(CHARGESOURCE$4);
            }
            target.set(chargeSource);
        }
    }
    
    /**
     * Unsets the "ChargeSource" element
     */
    public void unsetChargeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGESOURCE$4, 0);
        }
    }
    
    /**
     * Gets array of all "ChargeAmt" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType[] getChargeAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGEAMT$6, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ChargeAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getChargeAmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CHARGEAMT$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ChargeAmt" element
     */
    public int sizeOfChargeAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEAMT$6);
        }
    }
    
    /**
     * Sets array of all "ChargeAmt" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setChargeAmtArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType[] chargeAmtArray)
    {
        check_orphaned();
        arraySetterHelper(chargeAmtArray, CHARGEAMT$6);
    }
    
    /**
     * Sets ith "ChargeAmt" element
     */
    public void setChargeAmtArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType chargeAmt)
    {
        generatedSetterHelperImpl(chargeAmt, CHARGEAMT$6, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChargeAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType insertNewChargeAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().insert_element_user(CHARGEAMT$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChargeAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewChargeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CHARGEAMT$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "ChargeAmt" element
     */
    public void removeChargeAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEAMT$6, i);
        }
    }
    
    /**
     * Gets the "ChargeFor" element
     */
    public java.lang.String getChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEFOR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeFor" element
     */
    public org.apache.xmlbeans.XmlString xgetChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEFOR$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeFor" element
     */
    public boolean isSetChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEFOR$8) != 0;
        }
    }
    
    /**
     * Sets the "ChargeFor" element
     */
    public void setChargeFor(java.lang.String chargeFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEFOR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEFOR$8);
            }
            target.setStringValue(chargeFor);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeFor" element
     */
    public void xsetChargeFor(org.apache.xmlbeans.XmlString chargeFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEFOR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGEFOR$8);
            }
            target.set(chargeFor);
        }
    }
    
    /**
     * Unsets the "ChargeFor" element
     */
    public void unsetChargeFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEFOR$8, 0);
        }
    }
    
    /**
     * Gets array of all "ChargeCode" elements
     */
    public java.lang.String[] getChargeCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGECODE$10, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ChargeCode" element
     */
    public java.lang.String getChargeCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ChargeCode" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[] xgetChargeCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGECODE$10, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ChargeCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type xgetChargeCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(CHARGECODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ChargeCode" element
     */
    public int sizeOfChargeCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGECODE$10);
        }
    }
    
    /**
     * Sets array of all "ChargeCode" element
     */
    public void setChargeCodeArray(java.lang.String[] chargeCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(chargeCodeArray, CHARGECODE$10);
        }
    }
    
    /**
     * Sets ith "ChargeCode" element
     */
    public void setChargeCodeArray(int i, java.lang.String chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(chargeCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "ChargeCode" element
     */
    public void xsetChargeCodeArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type[]chargeCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(chargeCodeArray, CHARGECODE$10);
        }
    }
    
    /**
     * Sets (as xml) ith "ChargeCode" element
     */
    public void xsetChargeCodeArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(CHARGECODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(chargeCode);
        }
    }
    
    /**
     * Inserts the value as the ith "ChargeCode" element
     */
    public void insertChargeCode(int i, java.lang.String chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CHARGECODE$10, i);
            target.setStringValue(chargeCode);
        }
    }
    
    /**
     * Appends the value as the last "ChargeCode" element
     */
    public void addChargeCode(java.lang.String chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGECODE$10);
            target.setStringValue(chargeCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChargeCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type insertNewChargeCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().insert_element_user(CHARGECODE$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChargeCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type addNewChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().add_element_user(CHARGECODE$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "ChargeCode" element
     */
    public void removeChargeCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGECODE$10, i);
        }
    }
    
    /**
     * Gets the "ChargeCommission" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeCommissionType getChargeCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeCommissionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeCommissionType)get_store().find_element_user(CHARGECOMMISSION$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChargeCommission" element
     */
    public boolean isSetChargeCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGECOMMISSION$12) != 0;
        }
    }
    
    /**
     * Sets the "ChargeCommission" element
     */
    public void setChargeCommission(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeCommissionType chargeCommission)
    {
        generatedSetterHelperImpl(chargeCommission, CHARGECOMMISSION$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ChargeCommission" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeCommissionType addNewChargeCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeCommissionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeCommissionType)get_store().add_element_user(CHARGECOMMISSION$12);
            return target;
        }
    }
    
    /**
     * Unsets the "ChargeCommission" element
     */
    public void unsetChargeCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGECOMMISSION$12, 0);
        }
    }
    
    /**
     * Gets the "ChargeDt" element
     */
    public java.util.Calendar getChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CHARGEDT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeDt" element
     */
    public boolean isSetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEDT$14) != 0;
        }
    }
    
    /**
     * Sets the "ChargeDt" element
     */
    public void setChargeDt(java.util.Calendar chargeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEDT$14);
            }
            target.setCalendarValue(chargeDt);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeDt" element
     */
    public void xsetChargeDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType chargeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CHARGEDT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(CHARGEDT$14);
            }
            target.set(chargeDt);
        }
    }
    
    /**
     * Unsets the "ChargeDt" element
     */
    public void unsetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEDT$14, 0);
        }
    }
    
    /**
     * Gets the "ChargeBookDt" element
     */
    public java.util.Calendar getChargeBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEBOOKDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeBookDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetChargeBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CHARGEBOOKDT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeBookDt" element
     */
    public boolean isSetChargeBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEBOOKDT$16) != 0;
        }
    }
    
    /**
     * Sets the "ChargeBookDt" element
     */
    public void setChargeBookDt(java.util.Calendar chargeBookDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEBOOKDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEBOOKDT$16);
            }
            target.setCalendarValue(chargeBookDt);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeBookDt" element
     */
    public void xsetChargeBookDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType chargeBookDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CHARGEBOOKDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(CHARGEBOOKDT$16);
            }
            target.set(chargeBookDt);
        }
    }
    
    /**
     * Unsets the "ChargeBookDt" element
     */
    public void unsetChargeBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEBOOKDT$16, 0);
        }
    }
    
    /**
     * Gets the "DueDt" element
     */
    public java.util.Calendar getDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "DueDt" element
     */
    public boolean isSetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEDT$18) != 0;
        }
    }
    
    /**
     * Sets the "DueDt" element
     */
    public void setDueDt(java.util.Calendar dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$18);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(DUEDT$18);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Unsets the "DueDt" element
     */
    public void unsetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEDT$18, 0);
        }
    }
    
    /**
     * Gets the "ChargeCapInd" element
     */
    public boolean getChargeCapInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECAPIND$20, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeCapInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetChargeCapInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CHARGECAPIND$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeCapInd" element
     */
    public boolean isSetChargeCapInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGECAPIND$20) != 0;
        }
    }
    
    /**
     * Sets the "ChargeCapInd" element
     */
    public void setChargeCapInd(boolean chargeCapInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECAPIND$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGECAPIND$20);
            }
            target.setBooleanValue(chargeCapInd);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeCapInd" element
     */
    public void xsetChargeCapInd(org.apache.xmlbeans.XmlBoolean chargeCapInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CHARGECAPIND$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CHARGECAPIND$20);
            }
            target.set(chargeCapInd);
        }
    }
    
    /**
     * Unsets the "ChargeCapInd" element
     */
    public void unsetChargeCapInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGECAPIND$20, 0);
        }
    }
    
    /**
     * Gets the "ChargeDebitAcct" element
     */
    public java.lang.String getChargeDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDEBITACCT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeDebitAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetChargeDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(CHARGEDEBITACCT$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeDebitAcct" element
     */
    public boolean isSetChargeDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEDEBITACCT$22) != 0;
        }
    }
    
    /**
     * Sets the "ChargeDebitAcct" element
     */
    public void setChargeDebitAcct(java.lang.String chargeDebitAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDEBITACCT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEDEBITACCT$22);
            }
            target.setStringValue(chargeDebitAcct);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeDebitAcct" element
     */
    public void xsetChargeDebitAcct(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType chargeDebitAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(CHARGEDEBITACCT$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(CHARGEDEBITACCT$22);
            }
            target.set(chargeDebitAcct);
        }
    }
    
    /**
     * Unsets the "ChargeDebitAcct" element
     */
    public void unsetChargeDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEDEBITACCT$22, 0);
        }
    }
    
    /**
     * Gets the "ChargeFreq" element
     */
    public java.lang.String getChargeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEFREQ$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeFreq" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType xgetChargeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().find_element_user(CHARGEFREQ$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeFreq" element
     */
    public boolean isSetChargeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEFREQ$24) != 0;
        }
    }
    
    /**
     * Sets the "ChargeFreq" element
     */
    public void setChargeFreq(java.lang.String chargeFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEFREQ$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEFREQ$24);
            }
            target.setStringValue(chargeFreq);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeFreq" element
     */
    public void xsetChargeFreq(com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType chargeFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().find_element_user(CHARGEFREQ$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().add_element_user(CHARGEFREQ$24);
            }
            target.set(chargeFreq);
        }
    }
    
    /**
     * Unsets the "ChargeFreq" element
     */
    public void unsetChargeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEFREQ$24, 0);
        }
    }
    
    /**
     * Gets the "ChargeCalcBase" element
     */
    public java.lang.String getChargeCalcBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECALCBASE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeCalcBase" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.ChargeCalcBaseOpenEnum xgetChargeCalcBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChargeCalcBaseOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChargeCalcBaseOpenEnum)get_store().find_element_user(CHARGECALCBASE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeCalcBase" element
     */
    public boolean isSetChargeCalcBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGECALCBASE$26) != 0;
        }
    }
    
    /**
     * Sets the "ChargeCalcBase" element
     */
    public void setChargeCalcBase(java.lang.String chargeCalcBase)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECALCBASE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGECALCBASE$26);
            }
            target.setStringValue(chargeCalcBase);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeCalcBase" element
     */
    public void xsetChargeCalcBase(com.cibeg.www.esb.common.v6_0.enums.ChargeCalcBaseOpenEnum chargeCalcBase)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChargeCalcBaseOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChargeCalcBaseOpenEnum)get_store().find_element_user(CHARGECALCBASE$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.ChargeCalcBaseOpenEnum)get_store().add_element_user(CHARGECALCBASE$26);
            }
            target.set(chargeCalcBase);
        }
    }
    
    /**
     * Unsets the "ChargeCalcBase" element
     */
    public void unsetChargeCalcBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGECALCBASE$26, 0);
        }
    }
}
