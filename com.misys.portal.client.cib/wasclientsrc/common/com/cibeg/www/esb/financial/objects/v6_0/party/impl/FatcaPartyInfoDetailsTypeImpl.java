/*
 * XML Type:  FatcaPartyInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPartyInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML FatcaPartyInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class FatcaPartyInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPartyInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public FatcaPartyInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FATCAPRIMINFO$0 = 
        new javax.xml.namespace.QName("", "FatcaPrimInfo");
    private static final javax.xml.namespace.QName FATCAEXTRAINFO$2 = 
        new javax.xml.namespace.QName("", "FatcaExtraInfo");
    private static final javax.xml.namespace.QName ORGEXEMPTCATEGORY$4 = 
        new javax.xml.namespace.QName("", "OrgExemptCategory");
    private static final javax.xml.namespace.QName ORGCATEGORY$6 = 
        new javax.xml.namespace.QName("", "OrgCategory");
    private static final javax.xml.namespace.QName GIIN$8 = 
        new javax.xml.namespace.QName("", "GIIN");
    private static final javax.xml.namespace.QName STOCKHOLDER$10 = 
        new javax.xml.namespace.QName("", "StockHolder");
    
    
    /**
     * Gets the "FatcaPrimInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType getFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType)get_store().find_element_user(FATCAPRIMINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FatcaPrimInfo" element
     */
    public boolean isSetFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FATCAPRIMINFO$0) != 0;
        }
    }
    
    /**
     * Sets the "FatcaPrimInfo" element
     */
    public void setFatcaPrimInfo(com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType fatcaPrimInfo)
    {
        generatedSetterHelperImpl(fatcaPrimInfo, FATCAPRIMINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FatcaPrimInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType addNewFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType)get_store().add_element_user(FATCAPRIMINFO$0);
            return target;
        }
    }
    
    /**
     * Unsets the "FatcaPrimInfo" element
     */
    public void unsetFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FATCAPRIMINFO$0, 0);
        }
    }
    
    /**
     * Gets the "FatcaExtraInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType getFatcaExtraInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType)get_store().find_element_user(FATCAEXTRAINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FatcaExtraInfo" element
     */
    public boolean isSetFatcaExtraInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FATCAEXTRAINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "FatcaExtraInfo" element
     */
    public void setFatcaExtraInfo(com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType fatcaExtraInfo)
    {
        generatedSetterHelperImpl(fatcaExtraInfo, FATCAEXTRAINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FatcaExtraInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType addNewFatcaExtraInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType)get_store().add_element_user(FATCAEXTRAINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "FatcaExtraInfo" element
     */
    public void unsetFatcaExtraInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FATCAEXTRAINFO$2, 0);
        }
    }
    
    /**
     * Gets the "OrgExemptCategory" element
     */
    public java.lang.String getOrgExemptCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGEXEMPTCATEGORY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgExemptCategory" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetOrgExemptCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(ORGEXEMPTCATEGORY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgExemptCategory" element
     */
    public boolean isSetOrgExemptCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGEXEMPTCATEGORY$4) != 0;
        }
    }
    
    /**
     * Sets the "OrgExemptCategory" element
     */
    public void setOrgExemptCategory(java.lang.String orgExemptCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGEXEMPTCATEGORY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGEXEMPTCATEGORY$4);
            }
            target.setStringValue(orgExemptCategory);
        }
    }
    
    /**
     * Sets (as xml) the "OrgExemptCategory" element
     */
    public void xsetOrgExemptCategory(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type orgExemptCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(ORGEXEMPTCATEGORY$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(ORGEXEMPTCATEGORY$4);
            }
            target.set(orgExemptCategory);
        }
    }
    
    /**
     * Unsets the "OrgExemptCategory" element
     */
    public void unsetOrgExemptCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGEXEMPTCATEGORY$4, 0);
        }
    }
    
    /**
     * Gets the "OrgCategory" element
     */
    public java.lang.String getOrgCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGCATEGORY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgCategory" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetOrgCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(ORGCATEGORY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgCategory" element
     */
    public boolean isSetOrgCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGCATEGORY$6) != 0;
        }
    }
    
    /**
     * Sets the "OrgCategory" element
     */
    public void setOrgCategory(java.lang.String orgCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGCATEGORY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGCATEGORY$6);
            }
            target.setStringValue(orgCategory);
        }
    }
    
    /**
     * Sets (as xml) the "OrgCategory" element
     */
    public void xsetOrgCategory(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type orgCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(ORGCATEGORY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(ORGCATEGORY$6);
            }
            target.set(orgCategory);
        }
    }
    
    /**
     * Unsets the "OrgCategory" element
     */
    public void unsetOrgCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGCATEGORY$6, 0);
        }
    }
    
    /**
     * Gets the "GIIN" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.GIINType getGIIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.GIINType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.GIINType)get_store().find_element_user(GIIN$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "GIIN" element
     */
    public boolean isSetGIIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GIIN$8) != 0;
        }
    }
    
    /**
     * Sets the "GIIN" element
     */
    public void setGIIN(com.cibeg.www.esb.financial.objects.v6_0.party.GIINType giin)
    {
        generatedSetterHelperImpl(giin, GIIN$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "GIIN" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.GIINType addNewGIIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.GIINType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.GIINType)get_store().add_element_user(GIIN$8);
            return target;
        }
    }
    
    /**
     * Unsets the "GIIN" element
     */
    public void unsetGIIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GIIN$8, 0);
        }
    }
    
    /**
     * Gets array of all "StockHolder" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType[] getStockHolderArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(STOCKHOLDER$10, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "StockHolder" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType getStockHolderArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType)get_store().find_element_user(STOCKHOLDER$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "StockHolder" element
     */
    public int sizeOfStockHolderArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOCKHOLDER$10);
        }
    }
    
    /**
     * Sets array of all "StockHolder" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setStockHolderArray(com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType[] stockHolderArray)
    {
        check_orphaned();
        arraySetterHelper(stockHolderArray, STOCKHOLDER$10);
    }
    
    /**
     * Sets ith "StockHolder" element
     */
    public void setStockHolderArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType stockHolder)
    {
        generatedSetterHelperImpl(stockHolder, STOCKHOLDER$10, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "StockHolder" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType insertNewStockHolder(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType)get_store().insert_element_user(STOCKHOLDER$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "StockHolder" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType addNewStockHolder()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.StockHolderType)get_store().add_element_user(STOCKHOLDER$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "StockHolder" element
     */
    public void removeStockHolder(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOCKHOLDER$10, i);
        }
    }
}
