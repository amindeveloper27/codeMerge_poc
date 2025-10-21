/*
 * XML Type:  EppBatchList
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML EppBatchList(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class EppBatchListImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList
{
    private static final long serialVersionUID = 1L;
    
    public EppBatchListImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BATCHNUM$0 = 
        new javax.xml.namespace.QName("", "BatchNum");
    private static final javax.xml.namespace.QName BATCHSEQ$2 = 
        new javax.xml.namespace.QName("", "BatchSeq");
    private static final javax.xml.namespace.QName PAYNUM$4 = 
        new javax.xml.namespace.QName("", "PayNum");
    private static final javax.xml.namespace.QName PAYSEQ$6 = 
        new javax.xml.namespace.QName("", "PaySeq");
    
    
    /**
     * Gets the "BatchNum" element
     */
    public java.lang.String getBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BatchNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(BATCHNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BatchNum" element
     */
    public boolean isSetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BATCHNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "BatchNum" element
     */
    public void setBatchNum(java.lang.String batchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BATCHNUM$0);
            }
            target.setStringValue(batchNum);
        }
    }
    
    /**
     * Sets (as xml) the "BatchNum" element
     */
    public void xsetBatchNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type batchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(BATCHNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(BATCHNUM$0);
            }
            target.set(batchNum);
        }
    }
    
    /**
     * Unsets the "BatchNum" element
     */
    public void unsetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BATCHNUM$0, 0);
        }
    }
    
    /**
     * Gets the "BatchSeq" element
     */
    public java.lang.String getBatchSeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHSEQ$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BatchSeq" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetBatchSeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(BATCHSEQ$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BatchSeq" element
     */
    public boolean isSetBatchSeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BATCHSEQ$2) != 0;
        }
    }
    
    /**
     * Sets the "BatchSeq" element
     */
    public void setBatchSeq(java.lang.String batchSeq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHSEQ$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BATCHSEQ$2);
            }
            target.setStringValue(batchSeq);
        }
    }
    
    /**
     * Sets (as xml) the "BatchSeq" element
     */
    public void xsetBatchSeq(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type batchSeq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(BATCHSEQ$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(BATCHSEQ$2);
            }
            target.set(batchSeq);
        }
    }
    
    /**
     * Unsets the "BatchSeq" element
     */
    public void unsetBatchSeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BATCHSEQ$2, 0);
        }
    }
    
    /**
     * Gets the "PayNum" element
     */
    public java.lang.String getPayNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYNUM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PayNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetPayNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(PAYNUM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PayNum" element
     */
    public boolean isSetPayNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYNUM$4) != 0;
        }
    }
    
    /**
     * Sets the "PayNum" element
     */
    public void setPayNum(java.lang.String payNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYNUM$4);
            }
            target.setStringValue(payNum);
        }
    }
    
    /**
     * Sets (as xml) the "PayNum" element
     */
    public void xsetPayNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type payNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(PAYNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(PAYNUM$4);
            }
            target.set(payNum);
        }
    }
    
    /**
     * Unsets the "PayNum" element
     */
    public void unsetPayNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYNUM$4, 0);
        }
    }
    
    /**
     * Gets the "PaySeq" element
     */
    public java.lang.String getPaySeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYSEQ$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaySeq" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetPaySeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(PAYSEQ$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaySeq" element
     */
    public boolean isSetPaySeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYSEQ$6) != 0;
        }
    }
    
    /**
     * Sets the "PaySeq" element
     */
    public void setPaySeq(java.lang.String paySeq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYSEQ$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYSEQ$6);
            }
            target.setStringValue(paySeq);
        }
    }
    
    /**
     * Sets (as xml) the "PaySeq" element
     */
    public void xsetPaySeq(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type paySeq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(PAYSEQ$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(PAYSEQ$6);
            }
            target.set(paySeq);
        }
    }
    
    /**
     * Unsets the "PaySeq" element
     */
    public void unsetPaySeq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYSEQ$6, 0);
        }
    }
}
