/*
 * XML Type:  TerminateCorprateLoanFulfillmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.corprateloans.impl;
/**
 * An XML TerminateCorprateLoanFulfillmentResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans).
 *
 * This is a complex type.
 */
public class TerminateCorprateLoanFulfillmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentResponseType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCorprateLoanFulfillmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName TRNREF$2 = 
        new javax.xml.namespace.QName("", "TrnRef");
    private static final javax.xml.namespace.QName STATUSDESC$4 = 
        new javax.xml.namespace.QName("", "StatusDesc");
    private static final javax.xml.namespace.QName OVERRIDEEXCEPTION$6 = 
        new javax.xml.namespace.QName("", "OverrideException");
    
    
    /**
     * Gets the "ProductIdent" element
     */
    public java.lang.String getProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProductIdent" element
     */
    public boolean isSetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRODUCTIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "ProductIdent" element
     */
    public void setProductIdent(java.lang.String productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.set(productIdent);
        }
    }
    
    /**
     * Unsets the "ProductIdent" element
     */
    public void unsetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRODUCTIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "TrnRef" element
     */
    public java.lang.String getTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TRNREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnRef" element
     */
    public boolean isSetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNREF$2) != 0;
        }
    }
    
    /**
     * Sets the "TrnRef" element
     */
    public void setTrnRef(java.lang.String trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNREF$2);
            }
            target.setStringValue(trnRef);
        }
    }
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    public void xsetTrnRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(TRNREF$2);
            }
            target.set(trnRef);
        }
    }
    
    /**
     * Unsets the "TrnRef" element
     */
    public void unsetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNREF$2, 0);
        }
    }
    
    /**
     * Gets the "StatusDesc" element
     */
    public java.lang.String getStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATUSDESC$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusDesc" element
     */
    public boolean isSetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSDESC$4) != 0;
        }
    }
    
    /**
     * Sets the "StatusDesc" element
     */
    public void setStatusDesc(java.lang.String statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSDESC$4);
            }
            target.setStringValue(statusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    public void xsetStatusDesc(org.apache.xmlbeans.XmlString statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATUSDESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STATUSDESC$4);
            }
            target.set(statusDesc);
        }
    }
    
    /**
     * Unsets the "StatusDesc" element
     */
    public void unsetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSDESC$4, 0);
        }
    }
    
    /**
     * Gets array of all "OverrideException" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] getOverrideExceptionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OVERRIDEEXCEPTION$6, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType getOverrideExceptionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType)get_store().find_element_user(OVERRIDEEXCEPTION$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OverrideException" element
     */
    public int sizeOfOverrideExceptionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDEEXCEPTION$6);
        }
    }
    
    /**
     * Sets array of all "OverrideException" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setOverrideExceptionArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] overrideExceptionArray)
    {
        check_orphaned();
        arraySetterHelper(overrideExceptionArray, OVERRIDEEXCEPTION$6);
    }
    
    /**
     * Sets ith "OverrideException" element
     */
    public void setOverrideExceptionArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType overrideException)
    {
        generatedSetterHelperImpl(overrideException, OVERRIDEEXCEPTION$6, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType insertNewOverrideException(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType)get_store().insert_element_user(OVERRIDEEXCEPTION$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType addNewOverrideException()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType)get_store().add_element_user(OVERRIDEEXCEPTION$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "OverrideException" element
     */
    public void removeOverrideException(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDEEXCEPTION$6, i);
        }
    }
}
