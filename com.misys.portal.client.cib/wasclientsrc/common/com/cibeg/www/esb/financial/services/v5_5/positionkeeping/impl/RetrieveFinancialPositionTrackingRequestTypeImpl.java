/*
 * XML Type:  RetrieveFinancialPositionTrackingRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrieveFinancialPositionTrackingRequestType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrieveFinancialPositionTrackingRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveFinancialPositionTrackingRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTSELKEYS$0 = 
        new javax.xml.namespace.QName("", "ProductSelKeys");
    private static final javax.xml.namespace.QName CARDSELKEYS$2 = 
        new javax.xml.namespace.QName("", "CardSelKeys");
    private static final javax.xml.namespace.QName MUTUALFUNDSELKEYS$4 = 
        new javax.xml.namespace.QName("", "MutualFundSelKeys");
    private static final javax.xml.namespace.QName LEGALSELKEY$6 = 
        new javax.xml.namespace.QName("", "LegalSelKey");
    
    
    /**
     * Gets the "ProductSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType getProductSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType)get_store().find_element_user(PRODUCTSELKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ProductSelKeys" element
     */
    public boolean isSetProductSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRODUCTSELKEYS$0) != 0;
        }
    }
    
    /**
     * Sets the "ProductSelKeys" element
     */
    public void setProductSelKeys(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType productSelKeys)
    {
        generatedSetterHelperImpl(productSelKeys, PRODUCTSELKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ProductSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType addNewProductSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType)get_store().add_element_user(PRODUCTSELKEYS$0);
            return target;
        }
    }
    
    /**
     * Unsets the "ProductSelKeys" element
     */
    public void unsetProductSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRODUCTSELKEYS$0, 0);
        }
    }
    
    /**
     * Gets the "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType getCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType)get_store().find_element_user(CARDSELKEYS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardSelKeys" element
     */
    public boolean isSetCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSELKEYS$2) != 0;
        }
    }
    
    /**
     * Sets the "CardSelKeys" element
     */
    public void setCardSelKeys(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType cardSelKeys)
    {
        generatedSetterHelperImpl(cardSelKeys, CARDSELKEYS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType addNewCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType)get_store().add_element_user(CARDSELKEYS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CardSelKeys" element
     */
    public void unsetCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSELKEYS$2, 0);
        }
    }
    
    /**
     * Gets the "MutualFundSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType getMutualFundSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType)get_store().find_element_user(MUTUALFUNDSELKEYS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MutualFundSelKeys" element
     */
    public boolean isSetMutualFundSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MUTUALFUNDSELKEYS$4) != 0;
        }
    }
    
    /**
     * Sets the "MutualFundSelKeys" element
     */
    public void setMutualFundSelKeys(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType mutualFundSelKeys)
    {
        generatedSetterHelperImpl(mutualFundSelKeys, MUTUALFUNDSELKEYS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MutualFundSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType addNewMutualFundSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType)get_store().add_element_user(MUTUALFUNDSELKEYS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "MutualFundSelKeys" element
     */
    public void unsetMutualFundSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MUTUALFUNDSELKEYS$4, 0);
        }
    }
    
    /**
     * Gets the "LegalSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.LegalSelKeyTypes getLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LegalSelKeyTypes)get_store().find_element_user(LEGALSELKEY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalSelKey" element
     */
    public boolean isSetLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALSELKEY$6) != 0;
        }
    }
    
    /**
     * Sets the "LegalSelKey" element
     */
    public void setLegalSelKey(com.cibeg.www.esb.financial.objects.v5_5.commontypes.LegalSelKeyTypes legalSelKey)
    {
        generatedSetterHelperImpl(legalSelKey, LEGALSELKEY$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.LegalSelKeyTypes addNewLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LegalSelKeyTypes)get_store().add_element_user(LEGALSELKEY$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalSelKey" element
     */
    public void unsetLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALSELKEY$6, 0);
        }
    }
}
