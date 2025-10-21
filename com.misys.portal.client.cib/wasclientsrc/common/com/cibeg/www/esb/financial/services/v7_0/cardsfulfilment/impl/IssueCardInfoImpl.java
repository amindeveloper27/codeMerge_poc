/*
 * XML Type:  IssueCardInfo
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * An XML IssueCardInfo(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class IssueCardInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo
{
    private static final long serialVersionUID = 1L;
    
    public IssueCardInfoImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName RELATEDACCT$2 = 
        new javax.xml.namespace.QName("", "RelatedAcct");
    private static final javax.xml.namespace.QName EMBOSSNAME$4 = 
        new javax.xml.namespace.QName("", "EmbossName");
    private static final javax.xml.namespace.QName EMBOSSNAME2$6 = 
        new javax.xml.namespace.QName("", "EmbossName2");
    private static final javax.xml.namespace.QName OWNERPARTY$8 = 
        new javax.xml.namespace.QName("", "OwnerParty");
    private static final javax.xml.namespace.QName CARDTYPE$10 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName FEECALCIND$12 = 
        new javax.xml.namespace.QName("", "FeeCalcInd");
    private static final javax.xml.namespace.QName FEECUSCOMPIND$14 = 
        new javax.xml.namespace.QName("", "FeeCusCompInd");
    private static final javax.xml.namespace.QName DEBITACCT$16 = 
        new javax.xml.namespace.QName("", "DebitAcct");
    private static final javax.xml.namespace.QName CARDIDENT$18 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName BRANCHID$20 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName IDTYPE$22 = 
        new javax.xml.namespace.QName("", "IDType");
    private static final javax.xml.namespace.QName IDNUMBER$24 = 
        new javax.xml.namespace.QName("", "IDNumber");
    private static final javax.xml.namespace.QName IDISSUANCEPLACE$26 = 
        new javax.xml.namespace.QName("", "IDIssuancePlace");
    private static final javax.xml.namespace.QName IDISSUANCEDATE$28 = 
        new javax.xml.namespace.QName("", "IDIssuanceDate");
    private static final javax.xml.namespace.QName IDEXPIRYDATE$30 = 
        new javax.xml.namespace.QName("", "IDExpiryDate");
    private static final javax.xml.namespace.QName CUSTOMERINFO$32 = 
        new javax.xml.namespace.QName("", "CustomerInfo");
    private static final javax.xml.namespace.QName PURPOSEOFISSUANCE$34 = 
        new javax.xml.namespace.QName("", "PurposeOfIssuance");
    private static final javax.xml.namespace.QName RISKCATEGORY$36 = 
        new javax.xml.namespace.QName("", "RiskCategory");
    private static final javax.xml.namespace.QName BRANCHNO$38 = 
        new javax.xml.namespace.QName("", "BranchNo");
    private static final javax.xml.namespace.QName CONTROLS$40 = 
        new javax.xml.namespace.QName("", "Controls");
    
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctNum" element
     */
    public boolean isSetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$0);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Unsets the "AcctNum" element
     */
    public void unsetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTNUM$0, 0);
        }
    }
    
    /**
     * Gets array of all "RelatedAcct" elements
     */
    public java.lang.String[] getRelatedAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATEDACCT$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "RelatedAcct" element
     */
    public java.lang.String getRelatedAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDACCT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "RelatedAcct" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[] xgetRelatedAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATEDACCT$2, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "RelatedAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetRelatedAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(RELATEDACCT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RelatedAcct" element
     */
    public int sizeOfRelatedAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATEDACCT$2);
        }
    }
    
    /**
     * Sets array of all "RelatedAcct" element
     */
    public void setRelatedAcctArray(java.lang.String[] relatedAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(relatedAcctArray, RELATEDACCT$2);
        }
    }
    
    /**
     * Sets ith "RelatedAcct" element
     */
    public void setRelatedAcctArray(int i, java.lang.String relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDACCT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(relatedAcct);
        }
    }
    
    /**
     * Sets (as xml) array of all "RelatedAcct" element
     */
    public void xsetRelatedAcctArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[]relatedAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(relatedAcctArray, RELATEDACCT$2);
        }
    }
    
    /**
     * Sets (as xml) ith "RelatedAcct" element
     */
    public void xsetRelatedAcctArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(RELATEDACCT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(relatedAcct);
        }
    }
    
    /**
     * Inserts the value as the ith "RelatedAcct" element
     */
    public void insertRelatedAcct(int i, java.lang.String relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(RELATEDACCT$2, i);
            target.setStringValue(relatedAcct);
        }
    }
    
    /**
     * Appends the value as the last "RelatedAcct" element
     */
    public void addRelatedAcct(java.lang.String relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDACCT$2);
            target.setStringValue(relatedAcct);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType insertNewRelatedAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().insert_element_user(RELATEDACCT$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType addNewRelatedAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().add_element_user(RELATEDACCT$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "RelatedAcct" element
     */
    public void removeRelatedAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATEDACCT$2, i);
        }
    }
    
    /**
     * Gets the "EmbossName" element
     */
    public java.lang.String getEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmbossName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(EMBOSSNAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmbossName" element
     */
    public boolean isSetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMBOSSNAME$4) != 0;
        }
    }
    
    /**
     * Sets the "EmbossName" element
     */
    public void setEmbossName(java.lang.String embossName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSNAME$4);
            }
            target.setStringValue(embossName);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossName" element
     */
    public void xsetEmbossName(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type embossName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(EMBOSSNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().add_element_user(EMBOSSNAME$4);
            }
            target.set(embossName);
        }
    }
    
    /**
     * Unsets the "EmbossName" element
     */
    public void unsetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMBOSSNAME$4, 0);
        }
    }
    
    /**
     * Gets the "EmbossName2" element
     */
    public java.lang.String getEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME2$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmbossName2" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(EMBOSSNAME2$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmbossName2" element
     */
    public boolean isSetEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMBOSSNAME2$6) != 0;
        }
    }
    
    /**
     * Sets the "EmbossName2" element
     */
    public void setEmbossName2(java.lang.String embossName2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME2$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSNAME2$6);
            }
            target.setStringValue(embossName2);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossName2" element
     */
    public void xsetEmbossName2(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type embossName2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(EMBOSSNAME2$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().add_element_user(EMBOSSNAME2$6);
            }
            target.set(embossName2);
        }
    }
    
    /**
     * Unsets the "EmbossName2" element
     */
    public void unsetEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMBOSSNAME2$6, 0);
        }
    }
    
    /**
     * Gets the "OwnerParty" element
     */
    public java.lang.String getOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OwnerParty" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType xgetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "OwnerParty" element
     */
    public boolean isSetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OWNERPARTY$8) != 0;
        }
    }
    
    /**
     * Sets the "OwnerParty" element
     */
    public void setOwnerParty(java.lang.String ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OWNERPARTY$8);
            }
            target.setStringValue(ownerParty);
        }
    }
    
    /**
     * Sets (as xml) the "OwnerParty" element
     */
    public void xsetOwnerParty(com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().add_element_user(OWNERPARTY$8);
            }
            target.set(ownerParty);
        }
    }
    
    /**
     * Unsets the "OwnerParty" element
     */
    public void unsetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OWNERPARTY$8, 0);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public java.lang.String getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().find_element_user(CARDTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(java.lang.String cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$10);
            }
            target.setStringValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().find_element_user(CARDTYPE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().add_element_user(CARDTYPE$10);
            }
            target.set(cardType);
        }
    }
    
    /**
     * Gets the "FeeCalcInd" element
     */
    public java.lang.String getFeeCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEECALCIND$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FeeCalcInd" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetFeeCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(FEECALCIND$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "FeeCalcInd" element
     */
    public boolean isSetFeeCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FEECALCIND$12) != 0;
        }
    }
    
    /**
     * Sets the "FeeCalcInd" element
     */
    public void setFeeCalcInd(java.lang.String feeCalcInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEECALCIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEECALCIND$12);
            }
            target.setStringValue(feeCalcInd);
        }
    }
    
    /**
     * Sets (as xml) the "FeeCalcInd" element
     */
    public void xsetFeeCalcInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type feeCalcInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(FEECALCIND$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(FEECALCIND$12);
            }
            target.set(feeCalcInd);
        }
    }
    
    /**
     * Unsets the "FeeCalcInd" element
     */
    public void unsetFeeCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FEECALCIND$12, 0);
        }
    }
    
    /**
     * Gets the "FeeCusCompInd" element
     */
    public java.lang.String getFeeCusCompInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEECUSCOMPIND$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FeeCusCompInd" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetFeeCusCompInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(FEECUSCOMPIND$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "FeeCusCompInd" element
     */
    public boolean isSetFeeCusCompInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FEECUSCOMPIND$14) != 0;
        }
    }
    
    /**
     * Sets the "FeeCusCompInd" element
     */
    public void setFeeCusCompInd(java.lang.String feeCusCompInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEECUSCOMPIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEECUSCOMPIND$14);
            }
            target.setStringValue(feeCusCompInd);
        }
    }
    
    /**
     * Sets (as xml) the "FeeCusCompInd" element
     */
    public void xsetFeeCusCompInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type feeCusCompInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(FEECUSCOMPIND$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(FEECUSCOMPIND$14);
            }
            target.set(feeCusCompInd);
        }
    }
    
    /**
     * Unsets the "FeeCusCompInd" element
     */
    public void unsetFeeCusCompInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FEECUSCOMPIND$14, 0);
        }
    }
    
    /**
     * Gets the "DebitAcct" element
     */
    public java.lang.String getDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITACCT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DebitAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(DEBITACCT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "DebitAcct" element
     */
    public boolean isSetDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEBITACCT$16) != 0;
        }
    }
    
    /**
     * Sets the "DebitAcct" element
     */
    public void setDebitAcct(java.lang.String debitAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITACCT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITACCT$16);
            }
            target.setStringValue(debitAcct);
        }
    }
    
    /**
     * Sets (as xml) the "DebitAcct" element
     */
    public void xsetDebitAcct(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType debitAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(DEBITACCT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().add_element_user(DEBITACCT$16);
            }
            target.set(debitAcct);
        }
    }
    
    /**
     * Unsets the "DebitAcct" element
     */
    public void unsetDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEBITACCT$16, 0);
        }
    }
    
    /**
     * Gets the "CardIdent" element
     */
    public java.lang.String getCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CARDIDENT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardIdent" element
     */
    public boolean isSetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDIDENT$18) != 0;
        }
    }
    
    /**
     * Sets the "CardIdent" element
     */
    public void setCardIdent(java.lang.String cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$18);
            }
            target.setStringValue(cardIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    public void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CARDIDENT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(CARDIDENT$18);
            }
            target.set(cardIdent);
        }
    }
    
    /**
     * Unsets the "CardIdent" element
     */
    public void unsetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDIDENT$18, 0);
        }
    }
    
    /**
     * Gets the "BranchId" element
     */
    public java.lang.String getBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(BRANCHID$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchId" element
     */
    public boolean isSetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHID$20) != 0;
        }
    }
    
    /**
     * Sets the "BranchId" element
     */
    public void setBranchId(java.lang.String branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$20);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(BRANCHID$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(BRANCHID$20);
            }
            target.set(branchId);
        }
    }
    
    /**
     * Unsets the "BranchId" element
     */
    public void unsetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHID$20, 0);
        }
    }
    
    /**
     * Gets the "IDType" element
     */
    public java.lang.String getIDType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDTYPE$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IDType" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.N1Type xgetIDType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.N1Type)get_store().find_element_user(IDTYPE$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "IDType" element
     */
    public boolean isSetIDType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDTYPE$22) != 0;
        }
    }
    
    /**
     * Sets the "IDType" element
     */
    public void setIDType(java.lang.String idType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDTYPE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDTYPE$22);
            }
            target.setStringValue(idType);
        }
    }
    
    /**
     * Sets (as xml) the "IDType" element
     */
    public void xsetIDType(com.cibeg.www.esb.common.v7_0.simpletypes.N1Type idType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.N1Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.N1Type)get_store().find_element_user(IDTYPE$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.N1Type)get_store().add_element_user(IDTYPE$22);
            }
            target.set(idType);
        }
    }
    
    /**
     * Unsets the "IDType" element
     */
    public void unsetIDType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDTYPE$22, 0);
        }
    }
    
    /**
     * Gets the "IDNumber" element
     */
    public java.lang.String getIDNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDNUMBER$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IDNumber" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetIDNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(IDNUMBER$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "IDNumber" element
     */
    public boolean isSetIDNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDNUMBER$24) != 0;
        }
    }
    
    /**
     * Sets the "IDNumber" element
     */
    public void setIDNumber(java.lang.String idNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDNUMBER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDNUMBER$24);
            }
            target.setStringValue(idNumber);
        }
    }
    
    /**
     * Sets (as xml) the "IDNumber" element
     */
    public void xsetIDNumber(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type idNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(IDNUMBER$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(IDNUMBER$24);
            }
            target.set(idNumber);
        }
    }
    
    /**
     * Unsets the "IDNumber" element
     */
    public void unsetIDNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDNUMBER$24, 0);
        }
    }
    
    /**
     * Gets the "IDIssuancePlace" element
     */
    public java.lang.String getIDIssuancePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDISSUANCEPLACE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IDIssuancePlace" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetIDIssuancePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(IDISSUANCEPLACE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "IDIssuancePlace" element
     */
    public boolean isSetIDIssuancePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDISSUANCEPLACE$26) != 0;
        }
    }
    
    /**
     * Sets the "IDIssuancePlace" element
     */
    public void setIDIssuancePlace(java.lang.String idIssuancePlace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDISSUANCEPLACE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDISSUANCEPLACE$26);
            }
            target.setStringValue(idIssuancePlace);
        }
    }
    
    /**
     * Sets (as xml) the "IDIssuancePlace" element
     */
    public void xsetIDIssuancePlace(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type idIssuancePlace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(IDISSUANCEPLACE$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(IDISSUANCEPLACE$26);
            }
            target.set(idIssuancePlace);
        }
    }
    
    /**
     * Unsets the "IDIssuancePlace" element
     */
    public void unsetIDIssuancePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDISSUANCEPLACE$26, 0);
        }
    }
    
    /**
     * Gets the "IDIssuanceDate" element
     */
    public java.util.Calendar getIDIssuanceDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDISSUANCEDATE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IDIssuanceDate" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetIDIssuanceDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(IDISSUANCEDATE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "IDIssuanceDate" element
     */
    public boolean isSetIDIssuanceDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDISSUANCEDATE$28) != 0;
        }
    }
    
    /**
     * Sets the "IDIssuanceDate" element
     */
    public void setIDIssuanceDate(java.util.Calendar idIssuanceDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDISSUANCEDATE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDISSUANCEDATE$28);
            }
            target.setCalendarValue(idIssuanceDate);
        }
    }
    
    /**
     * Sets (as xml) the "IDIssuanceDate" element
     */
    public void xsetIDIssuanceDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType idIssuanceDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(IDISSUANCEDATE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(IDISSUANCEDATE$28);
            }
            target.set(idIssuanceDate);
        }
    }
    
    /**
     * Unsets the "IDIssuanceDate" element
     */
    public void unsetIDIssuanceDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDISSUANCEDATE$28, 0);
        }
    }
    
    /**
     * Gets the "IDExpiryDate" element
     */
    public java.util.Calendar getIDExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDEXPIRYDATE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IDExpiryDate" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetIDExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(IDEXPIRYDATE$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "IDExpiryDate" element
     */
    public boolean isSetIDExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDEXPIRYDATE$30) != 0;
        }
    }
    
    /**
     * Sets the "IDExpiryDate" element
     */
    public void setIDExpiryDate(java.util.Calendar idExpiryDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDEXPIRYDATE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDEXPIRYDATE$30);
            }
            target.setCalendarValue(idExpiryDate);
        }
    }
    
    /**
     * Sets (as xml) the "IDExpiryDate" element
     */
    public void xsetIDExpiryDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType idExpiryDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(IDEXPIRYDATE$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(IDEXPIRYDATE$30);
            }
            target.set(idExpiryDate);
        }
    }
    
    /**
     * Unsets the "IDExpiryDate" element
     */
    public void unsetIDExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDEXPIRYDATE$30, 0);
        }
    }
    
    /**
     * Gets the "CustomerInfo" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType getCustomerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType)get_store().find_element_user(CUSTOMERINFO$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerInfo" element
     */
    public boolean isSetCustomerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERINFO$32) != 0;
        }
    }
    
    /**
     * Sets the "CustomerInfo" element
     */
    public void setCustomerInfo(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType customerInfo)
    {
        generatedSetterHelperImpl(customerInfo, CUSTOMERINFO$32, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerInfo" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType addNewCustomerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType)get_store().add_element_user(CUSTOMERINFO$32);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerInfo" element
     */
    public void unsetCustomerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERINFO$32, 0);
        }
    }
    
    /**
     * Gets the "PurposeOfIssuance" element
     */
    public java.lang.String getPurposeOfIssuance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSEOFISSUANCE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PurposeOfIssuance" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPurposeOfIssuance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PURPOSEOFISSUANCE$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "PurposeOfIssuance" element
     */
    public boolean isSetPurposeOfIssuance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PURPOSEOFISSUANCE$34) != 0;
        }
    }
    
    /**
     * Sets the "PurposeOfIssuance" element
     */
    public void setPurposeOfIssuance(java.lang.String purposeOfIssuance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSEOFISSUANCE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURPOSEOFISSUANCE$34);
            }
            target.setStringValue(purposeOfIssuance);
        }
    }
    
    /**
     * Sets (as xml) the "PurposeOfIssuance" element
     */
    public void xsetPurposeOfIssuance(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type purposeOfIssuance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PURPOSEOFISSUANCE$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(PURPOSEOFISSUANCE$34);
            }
            target.set(purposeOfIssuance);
        }
    }
    
    /**
     * Unsets the "PurposeOfIssuance" element
     */
    public void unsetPurposeOfIssuance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PURPOSEOFISSUANCE$34, 0);
        }
    }
    
    /**
     * Gets the "RiskCategory" element
     */
    public java.lang.String getRiskCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKCATEGORY$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RiskCategory" element
     */
    public org.apache.xmlbeans.XmlString xgetRiskCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKCATEGORY$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "RiskCategory" element
     */
    public boolean isSetRiskCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RISKCATEGORY$36) != 0;
        }
    }
    
    /**
     * Sets the "RiskCategory" element
     */
    public void setRiskCategory(java.lang.String riskCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKCATEGORY$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RISKCATEGORY$36);
            }
            target.setStringValue(riskCategory);
        }
    }
    
    /**
     * Sets (as xml) the "RiskCategory" element
     */
    public void xsetRiskCategory(org.apache.xmlbeans.XmlString riskCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKCATEGORY$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RISKCATEGORY$36);
            }
            target.set(riskCategory);
        }
    }
    
    /**
     * Unsets the "RiskCategory" element
     */
    public void unsetRiskCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RISKCATEGORY$36, 0);
        }
    }
    
    /**
     * Gets the "BranchNo" element
     */
    public java.lang.String getBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchNo" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchNo" element
     */
    public boolean isSetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHNO$38) != 0;
        }
    }
    
    /**
     * Sets the "BranchNo" element
     */
    public void setBranchNo(java.lang.String branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNO$38);
            }
            target.setStringValue(branchNo);
        }
    }
    
    /**
     * Sets (as xml) the "BranchNo" element
     */
    public void xsetBranchNo(org.apache.xmlbeans.XmlString branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHNO$38);
            }
            target.set(branchNo);
        }
    }
    
    /**
     * Unsets the "BranchNo" element
     */
    public void unsetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHNO$38, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType)get_store().find_element_user(CONTROLS$40, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$40) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$40, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType)get_store().add_element_user(CONTROLS$40);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$40, 0);
        }
    }
}
