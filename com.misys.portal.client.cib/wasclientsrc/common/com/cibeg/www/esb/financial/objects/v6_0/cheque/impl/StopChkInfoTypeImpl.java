/*
 * XML Type:  StopChkInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML StopChkInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class StopChkInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType
{
    private static final long serialVersionUID = 1L;
    
    public StopChkInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHKNUM$0 = 
        new javax.xml.namespace.QName("", "ChkNum");
    private static final javax.xml.namespace.QName CHKNUMRANGE$2 = 
        new javax.xml.namespace.QName("", "ChkNumRange");
    private static final javax.xml.namespace.QName BENEFICIARYNAME$4 = 
        new javax.xml.namespace.QName("", "BeneficiaryName");
    private static final javax.xml.namespace.QName DESC$6 = 
        new javax.xml.namespace.QName("", "Desc");
    private static final javax.xml.namespace.QName WAIVEFEEIND$8 = 
        new javax.xml.namespace.QName("", "WaiveFeeInd");
    private static final javax.xml.namespace.QName CURAMTFROM$10 = 
        new javax.xml.namespace.QName("", "CurAmtFrom");
    private static final javax.xml.namespace.QName CURAMTTO$12 = 
        new javax.xml.namespace.QName("", "CurAmtTo");
    private static final javax.xml.namespace.QName CHEQUETYPE$14 = 
        new javax.xml.namespace.QName("", "ChequeType");
    private static final javax.xml.namespace.QName PAYMENTSTOPTYPE$16 = 
        new javax.xml.namespace.QName("", "PaymentStopType");
    private static final javax.xml.namespace.QName CHARGE$18 = 
        new javax.xml.namespace.QName("", "Charge");
    private static final javax.xml.namespace.QName STOPENDIND$20 = 
        new javax.xml.namespace.QName("", "StopEndInd");
    private static final javax.xml.namespace.QName RAISEACTIVITY$22 = 
        new javax.xml.namespace.QName("", "RaiseActivity");
    private static final javax.xml.namespace.QName STOPDT$24 = 
        new javax.xml.namespace.QName("", "StopDt");
    private static final javax.xml.namespace.QName APPLYDT$26 = 
        new javax.xml.namespace.QName("", "ApplyDt");
    
    
    /**
     * Gets the "ChkNum" element
     */
    public java.lang.String getChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkNum" element
     */
    public boolean isSetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "ChkNum" element
     */
    public void setChkNum(java.lang.String chkNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKNUM$0);
            }
            target.setStringValue(chkNum);
        }
    }
    
    /**
     * Sets (as xml) the "ChkNum" element
     */
    public void xsetChkNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type chkNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(CHKNUM$0);
            }
            target.set(chkNum);
        }
    }
    
    /**
     * Unsets the "ChkNum" element
     */
    public void unsetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKNUM$0, 0);
        }
    }
    
    /**
     * Gets the "ChkNumRange" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType getChkNumRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType)get_store().find_element_user(CHKNUMRANGE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChkNumRange" element
     */
    public boolean isSetChkNumRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKNUMRANGE$2) != 0;
        }
    }
    
    /**
     * Sets the "ChkNumRange" element
     */
    public void setChkNumRange(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType chkNumRange)
    {
        generatedSetterHelperImpl(chkNumRange, CHKNUMRANGE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ChkNumRange" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType addNewChkNumRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType)get_store().add_element_user(CHKNUMRANGE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ChkNumRange" element
     */
    public void unsetChkNumRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKNUMRANGE$2, 0);
        }
    }
    
    /**
     * Gets the "BeneficiaryName" element
     */
    public java.lang.String getBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BeneficiaryName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C40Type xgetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C40Type)get_store().find_element_user(BENEFICIARYNAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryName" element
     */
    public boolean isSetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYNAME$4) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryName" element
     */
    public void setBeneficiaryName(java.lang.String beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYNAME$4);
            }
            target.setStringValue(beneficiaryName);
        }
    }
    
    /**
     * Sets (as xml) the "BeneficiaryName" element
     */
    public void xsetBeneficiaryName(com.cibeg.www.esb.common.v6_0.simpletypes.C40Type beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C40Type)get_store().find_element_user(BENEFICIARYNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C40Type)get_store().add_element_user(BENEFICIARYNAME$4);
            }
            target.set(beneficiaryName);
        }
    }
    
    /**
     * Unsets the "BeneficiaryName" element
     */
    public void unsetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYNAME$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$6, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(DESC$6, 0);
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
            return get_store().count_elements(DESC$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$6);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(DESC$6);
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
            get_store().remove_element(DESC$6, 0);
        }
    }
    
    /**
     * Gets the "WaiveFeeInd" element
     */
    public boolean getWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAIVEFEEIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "WaiveFeeInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(WAIVEFEEIND$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "WaiveFeeInd" element
     */
    public boolean isSetWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WAIVEFEEIND$8) != 0;
        }
    }
    
    /**
     * Sets the "WaiveFeeInd" element
     */
    public void setWaiveFeeInd(boolean waiveFeeInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAIVEFEEIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WAIVEFEEIND$8);
            }
            target.setBooleanValue(waiveFeeInd);
        }
    }
    
    /**
     * Sets (as xml) the "WaiveFeeInd" element
     */
    public void xsetWaiveFeeInd(org.apache.xmlbeans.XmlBoolean waiveFeeInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(WAIVEFEEIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(WAIVEFEEIND$8);
            }
            target.set(waiveFeeInd);
        }
    }
    
    /**
     * Unsets the "WaiveFeeInd" element
     */
    public void unsetWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WAIVEFEEIND$8, 0);
        }
    }
    
    /**
     * Gets the "CurAmtFrom" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmtFrom()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CURAMTFROM$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurAmtFrom" element
     */
    public boolean isSetCurAmtFrom()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURAMTFROM$10) != 0;
        }
    }
    
    /**
     * Sets the "CurAmtFrom" element
     */
    public void setCurAmtFrom(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmtFrom)
    {
        generatedSetterHelperImpl(curAmtFrom, CURAMTFROM$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmtFrom" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmtFrom()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CURAMTFROM$10);
            return target;
        }
    }
    
    /**
     * Unsets the "CurAmtFrom" element
     */
    public void unsetCurAmtFrom()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURAMTFROM$10, 0);
        }
    }
    
    /**
     * Gets the "CurAmtTo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmtTo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CURAMTTO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurAmtTo" element
     */
    public boolean isSetCurAmtTo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURAMTTO$12) != 0;
        }
    }
    
    /**
     * Sets the "CurAmtTo" element
     */
    public void setCurAmtTo(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmtTo)
    {
        generatedSetterHelperImpl(curAmtTo, CURAMTTO$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmtTo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmtTo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CURAMTTO$12);
            return target;
        }
    }
    
    /**
     * Unsets the "CurAmtTo" element
     */
    public void unsetCurAmtTo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURAMTTO$12, 0);
        }
    }
    
    /**
     * Gets the "ChequeType" element
     */
    public java.lang.String getChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHEQUETYPE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChequeType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(CHEQUETYPE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChequeType" element
     */
    public boolean isSetChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHEQUETYPE$14) != 0;
        }
    }
    
    /**
     * Sets the "ChequeType" element
     */
    public void setChequeType(java.lang.String chequeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHEQUETYPE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHEQUETYPE$14);
            }
            target.setStringValue(chequeType);
        }
    }
    
    /**
     * Sets (as xml) the "ChequeType" element
     */
    public void xsetChequeType(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type chequeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(CHEQUETYPE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(CHEQUETYPE$14);
            }
            target.set(chequeType);
        }
    }
    
    /**
     * Unsets the "ChequeType" element
     */
    public void unsetChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHEQUETYPE$14, 0);
        }
    }
    
    /**
     * Gets the "PaymentStopType" element
     */
    public java.lang.String getPaymentStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTSTOPTYPE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaymentStopType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type xgetPaymentStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type)get_store().find_element_user(PAYMENTSTOPTYPE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaymentStopType" element
     */
    public boolean isSetPaymentStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTSTOPTYPE$16) != 0;
        }
    }
    
    /**
     * Sets the "PaymentStopType" element
     */
    public void setPaymentStopType(java.lang.String paymentStopType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTSTOPTYPE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTSTOPTYPE$16);
            }
            target.setStringValue(paymentStopType);
        }
    }
    
    /**
     * Sets (as xml) the "PaymentStopType" element
     */
    public void xsetPaymentStopType(com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type paymentStopType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type)get_store().find_element_user(PAYMENTSTOPTYPE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type)get_store().add_element_user(PAYMENTSTOPTYPE$16);
            }
            target.set(paymentStopType);
        }
    }
    
    /**
     * Unsets the "PaymentStopType" element
     */
    public void unsetPaymentStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTSTOPTYPE$16, 0);
        }
    }
    
    /**
     * Gets the "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().find_element_user(CHARGE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Charge" element
     */
    public boolean isSetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGE$18) != 0;
        }
    }
    
    /**
     * Sets the "Charge" element
     */
    public void setCharge(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().add_element_user(CHARGE$18);
            return target;
        }
    }
    
    /**
     * Unsets the "Charge" element
     */
    public void unsetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGE$18, 0);
        }
    }
    
    /**
     * Gets the "StopEndInd" element
     */
    public boolean getStopEndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPENDIND$20, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopEndInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetStopEndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(STOPENDIND$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopEndInd" element
     */
    public boolean isSetStopEndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPENDIND$20) != 0;
        }
    }
    
    /**
     * Sets the "StopEndInd" element
     */
    public void setStopEndInd(boolean stopEndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPENDIND$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPENDIND$20);
            }
            target.setBooleanValue(stopEndInd);
        }
    }
    
    /**
     * Sets (as xml) the "StopEndInd" element
     */
    public void xsetStopEndInd(org.apache.xmlbeans.XmlBoolean stopEndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(STOPENDIND$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(STOPENDIND$20);
            }
            target.set(stopEndInd);
        }
    }
    
    /**
     * Unsets the "StopEndInd" element
     */
    public void unsetStopEndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPENDIND$20, 0);
        }
    }
    
    /**
     * Gets the "RaiseActivity" element
     */
    public boolean getRaiseActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RAISEACTIVITY$22, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "RaiseActivity" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetRaiseActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RAISEACTIVITY$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "RaiseActivity" element
     */
    public boolean isSetRaiseActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RAISEACTIVITY$22) != 0;
        }
    }
    
    /**
     * Sets the "RaiseActivity" element
     */
    public void setRaiseActivity(boolean raiseActivity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RAISEACTIVITY$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RAISEACTIVITY$22);
            }
            target.setBooleanValue(raiseActivity);
        }
    }
    
    /**
     * Sets (as xml) the "RaiseActivity" element
     */
    public void xsetRaiseActivity(org.apache.xmlbeans.XmlBoolean raiseActivity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RAISEACTIVITY$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(RAISEACTIVITY$22);
            }
            target.set(raiseActivity);
        }
    }
    
    /**
     * Unsets the "RaiseActivity" element
     */
    public void unsetRaiseActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RAISEACTIVITY$22, 0);
        }
    }
    
    /**
     * Gets the "StopDt" element
     */
    public java.util.Calendar getStopDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPDT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetStopDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(STOPDT$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopDt" element
     */
    public boolean isSetStopDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPDT$24) != 0;
        }
    }
    
    /**
     * Sets the "StopDt" element
     */
    public void setStopDt(java.util.Calendar stopDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPDT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPDT$24);
            }
            target.setCalendarValue(stopDt);
        }
    }
    
    /**
     * Sets (as xml) the "StopDt" element
     */
    public void xsetStopDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType stopDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(STOPDT$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(STOPDT$24);
            }
            target.set(stopDt);
        }
    }
    
    /**
     * Unsets the "StopDt" element
     */
    public void unsetStopDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPDT$24, 0);
        }
    }
    
    /**
     * Gets the "ApplyDt" element
     */
    public java.util.Calendar getApplyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYDT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplyDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetApplyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(APPLYDT$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplyDt" element
     */
    public boolean isSetApplyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLYDT$26) != 0;
        }
    }
    
    /**
     * Sets the "ApplyDt" element
     */
    public void setApplyDt(java.util.Calendar applyDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYDT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLYDT$26);
            }
            target.setCalendarValue(applyDt);
        }
    }
    
    /**
     * Sets (as xml) the "ApplyDt" element
     */
    public void xsetApplyDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType applyDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(APPLYDT$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(APPLYDT$26);
            }
            target.set(applyDt);
        }
    }
    
    /**
     * Unsets the "ApplyDt" element
     */
    public void unsetApplyDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLYDT$26, 0);
        }
    }
}
