/*
 * XML Type:  BusinessLoanAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML BusinessLoanAppInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class BusinessLoanAppInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType
{
    private static final long serialVersionUID = 1L;
    
    public BusinessLoanAppInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COMPANYINFO$0 = 
        new javax.xml.namespace.QName("", "CompanyInfo");
    private static final javax.xml.namespace.QName LOANADDITIONALINFO$2 = 
        new javax.xml.namespace.QName("", "LoanAdditionalInfo");
    private static final javax.xml.namespace.QName COMPANYSUPPLIERS$4 = 
        new javax.xml.namespace.QName("", "CompanySuppliers");
    private static final javax.xml.namespace.QName COMPANYBUYERS$6 = 
        new javax.xml.namespace.QName("", "CompanyBuyers");
    private static final javax.xml.namespace.QName SISTERCOMPANIES$8 = 
        new javax.xml.namespace.QName("", "SisterCompanies");
    
    
    /**
     * Gets the "CompanyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getCompanyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().find_element_user(COMPANYINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CompanyInfo" element
     */
    public boolean isSetCompanyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYINFO$0) != 0;
        }
    }
    
    /**
     * Sets the "CompanyInfo" element
     */
    public void setCompanyInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType companyInfo)
    {
        generatedSetterHelperImpl(companyInfo, COMPANYINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CompanyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewCompanyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().add_element_user(COMPANYINFO$0);
            return target;
        }
    }
    
    /**
     * Unsets the "CompanyInfo" element
     */
    public void unsetCompanyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYINFO$0, 0);
        }
    }
    
    /**
     * Gets the "LoanAdditionalInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType getLoanAdditionalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType)get_store().find_element_user(LOANADDITIONALINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LoanAdditionalInfo" element
     */
    public boolean isSetLoanAdditionalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANADDITIONALINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "LoanAdditionalInfo" element
     */
    public void setLoanAdditionalInfo(com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType loanAdditionalInfo)
    {
        generatedSetterHelperImpl(loanAdditionalInfo, LOANADDITIONALINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanAdditionalInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType addNewLoanAdditionalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType)get_store().add_element_user(LOANADDITIONALINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LoanAdditionalInfo" element
     */
    public void unsetLoanAdditionalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANADDITIONALINFO$2, 0);
        }
    }
    
    /**
     * Gets the "CompanySuppliers" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers getCompanySuppliers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers)get_store().find_element_user(COMPANYSUPPLIERS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CompanySuppliers" element
     */
    public boolean isSetCompanySuppliers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYSUPPLIERS$4) != 0;
        }
    }
    
    /**
     * Sets the "CompanySuppliers" element
     */
    public void setCompanySuppliers(com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers companySuppliers)
    {
        generatedSetterHelperImpl(companySuppliers, COMPANYSUPPLIERS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CompanySuppliers" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers addNewCompanySuppliers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers)get_store().add_element_user(COMPANYSUPPLIERS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CompanySuppliers" element
     */
    public void unsetCompanySuppliers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYSUPPLIERS$4, 0);
        }
    }
    
    /**
     * Gets the "CompanyBuyers" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers getCompanyBuyers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers)get_store().find_element_user(COMPANYBUYERS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CompanyBuyers" element
     */
    public boolean isSetCompanyBuyers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYBUYERS$6) != 0;
        }
    }
    
    /**
     * Sets the "CompanyBuyers" element
     */
    public void setCompanyBuyers(com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers companyBuyers)
    {
        generatedSetterHelperImpl(companyBuyers, COMPANYBUYERS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CompanyBuyers" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers addNewCompanyBuyers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers)get_store().add_element_user(COMPANYBUYERS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CompanyBuyers" element
     */
    public void unsetCompanyBuyers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYBUYERS$6, 0);
        }
    }
    
    /**
     * Gets the "SisterCompanies" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies getSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies)get_store().find_element_user(SISTERCOMPANIES$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SisterCompanies" element
     */
    public boolean isSetSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SISTERCOMPANIES$8) != 0;
        }
    }
    
    /**
     * Sets the "SisterCompanies" element
     */
    public void setSisterCompanies(com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies sisterCompanies)
    {
        generatedSetterHelperImpl(sisterCompanies, SISTERCOMPANIES$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SisterCompanies" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies addNewSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies)get_store().add_element_user(SISTERCOMPANIES$8);
            return target;
        }
    }
    
    /**
     * Unsets the "SisterCompanies" element
     */
    public void unsetSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SISTERCOMPANIES$8, 0);
        }
    }
    /**
     * An XML CompanySuppliers(@).
     *
     * This is a complex type.
     */
    public static class CompanySuppliersImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers
    {
        private static final long serialVersionUID = 1L;
        
        public CompanySuppliersImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName SUPPLIER$0 = 
            new javax.xml.namespace.QName("", "Supplier");
        
        
        /**
         * Gets array of all "Supplier" elements
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] getSupplierArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(SUPPLIER$0, targetList);
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] result = new com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets ith "Supplier" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getSupplierArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().find_element_user(SUPPLIER$0, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "Supplier" element
         */
        public int sizeOfSupplierArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SUPPLIER$0);
            }
        }
        
        /**
         * Sets array of all "Supplier" element  WARNING: This method is not atomicaly synchronized.
         */
        public void setSupplierArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] supplierArray)
        {
            check_orphaned();
            arraySetterHelper(supplierArray, SUPPLIER$0);
        }
        
        /**
         * Sets ith "Supplier" element
         */
        public void setSupplierArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType supplier)
        {
            generatedSetterHelperImpl(supplier, SUPPLIER$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "Supplier" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType insertNewSupplier(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().insert_element_user(SUPPLIER$0, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "Supplier" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewSupplier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().add_element_user(SUPPLIER$0);
                return target;
            }
        }
        
        /**
         * Removes the ith "Supplier" element
         */
        public void removeSupplier(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SUPPLIER$0, i);
            }
        }
    }
    /**
     * An XML CompanyBuyers(@).
     *
     * This is a complex type.
     */
    public static class CompanyBuyersImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers
    {
        private static final long serialVersionUID = 1L;
        
        public CompanyBuyersImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName BUYER$0 = 
            new javax.xml.namespace.QName("", "Buyer");
        
        
        /**
         * Gets array of all "Buyer" elements
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] getBuyerArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(BUYER$0, targetList);
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] result = new com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets ith "Buyer" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getBuyerArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().find_element_user(BUYER$0, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "Buyer" element
         */
        public int sizeOfBuyerArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BUYER$0);
            }
        }
        
        /**
         * Sets array of all "Buyer" element  WARNING: This method is not atomicaly synchronized.
         */
        public void setBuyerArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] buyerArray)
        {
            check_orphaned();
            arraySetterHelper(buyerArray, BUYER$0);
        }
        
        /**
         * Sets ith "Buyer" element
         */
        public void setBuyerArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType buyer)
        {
            generatedSetterHelperImpl(buyer, BUYER$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "Buyer" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType insertNewBuyer(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().insert_element_user(BUYER$0, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "Buyer" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewBuyer()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().add_element_user(BUYER$0);
                return target;
            }
        }
        
        /**
         * Removes the ith "Buyer" element
         */
        public void removeBuyer(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BUYER$0, i);
            }
        }
    }
    /**
     * An XML SisterCompanies(@).
     *
     * This is a complex type.
     */
    public static class SisterCompaniesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies
    {
        private static final long serialVersionUID = 1L;
        
        public SisterCompaniesImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName SISTERCOMPANY$0 = 
            new javax.xml.namespace.QName("", "SisterCompany");
        
        
        /**
         * Gets array of all "SisterCompany" elements
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] getSisterCompanyArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(SISTERCOMPANY$0, targetList);
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] result = new com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets ith "SisterCompany" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getSisterCompanyArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().find_element_user(SISTERCOMPANY$0, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "SisterCompany" element
         */
        public int sizeOfSisterCompanyArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SISTERCOMPANY$0);
            }
        }
        
        /**
         * Sets array of all "SisterCompany" element  WARNING: This method is not atomicaly synchronized.
         */
        public void setSisterCompanyArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] sisterCompanyArray)
        {
            check_orphaned();
            arraySetterHelper(sisterCompanyArray, SISTERCOMPANY$0);
        }
        
        /**
         * Sets ith "SisterCompany" element
         */
        public void setSisterCompanyArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType sisterCompany)
        {
            generatedSetterHelperImpl(sisterCompany, SISTERCOMPANY$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "SisterCompany" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType insertNewSisterCompany(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().insert_element_user(SISTERCOMPANY$0, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "SisterCompany" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewSisterCompany()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType)get_store().add_element_user(SISTERCOMPANY$0);
                return target;
            }
        }
        
        /**
         * Removes the ith "SisterCompany" element
         */
        public void removeSisterCompany(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SISTERCOMPANY$0, i);
            }
        }
    }
}
