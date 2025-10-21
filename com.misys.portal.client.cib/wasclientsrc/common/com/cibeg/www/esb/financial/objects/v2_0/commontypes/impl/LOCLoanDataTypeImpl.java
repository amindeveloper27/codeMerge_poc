/*
 * XML Type:  LOCLoanDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.LOCLoanDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML LOCLoanDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class LOCLoanDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.LOCLoanDataType
{
    
    public LOCLoanDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOCLIMIT$0 = 
        new javax.xml.namespace.QName("", "LOCLimit");
    private static final javax.xml.namespace.QName MINPMT$2 = 
        new javax.xml.namespace.QName("", "MinPmt");
    private static final javax.xml.namespace.QName INTRATE$4 = 
        new javax.xml.namespace.QName("", "IntRate");
    private static final javax.xml.namespace.QName TOTALINT$6 = 
        new javax.xml.namespace.QName("", "TotalInt");
    private static final javax.xml.namespace.QName EXPDT$8 = 
        new javax.xml.namespace.QName("", "ExpDt");
    
    
    /**
     * Gets the "LOCLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getLOCLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(LOCLIMIT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LOCLimit" element
     */
    public boolean isSetLOCLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOCLIMIT$0) != 0;
        }
    }
    
    /**
     * Sets the "LOCLimit" element
     */
    public void setLOCLimit(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType locLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(LOCLIMIT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(LOCLIMIT$0);
            }
            target.set(locLimit);
        }
    }
    
    /**
     * Appends and returns a new empty "LOCLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewLOCLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(LOCLIMIT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "LOCLimit" element
     */
    public void unsetLOCLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOCLIMIT$0, 0);
        }
    }
    
    /**
     * Gets the "MinPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getMinPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(MINPMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MinPmt" element
     */
    public boolean isSetMinPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MINPMT$2) != 0;
        }
    }
    
    /**
     * Sets the "MinPmt" element
     */
    public void setMinPmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType minPmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(MINPMT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(MINPMT$2);
            }
            target.set(minPmt);
        }
    }
    
    /**
     * Appends and returns a new empty "MinPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewMinPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(MINPMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "MinPmt" element
     */
    public void unsetMinPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MINPMT$2, 0);
        }
    }
    
    /**
     * Gets the "IntRate" element
     */
    public java.math.BigDecimal getIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntRate" element
     */
    public boolean isSetIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRATE$4) != 0;
        }
    }
    
    /**
     * Sets the "IntRate" element
     */
    public void setIntRate(java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATE$4);
            }
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Sets (as xml) the "IntRate" element
     */
    public void xsetIntRate(org.apache.xmlbeans.XmlDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(INTRATE$4);
            }
            target.set(intRate);
        }
    }
    
    /**
     * Unsets the "IntRate" element
     */
    public void unsetIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRATE$4, 0);
        }
    }
    
    /**
     * Gets the "TotalInt" element
     */
    public java.math.BigDecimal getTotalInt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALINT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotalInt" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetTotalInt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(TOTALINT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotalInt" element
     */
    public boolean isSetTotalInt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALINT$6) != 0;
        }
    }
    
    /**
     * Sets the "TotalInt" element
     */
    public void setTotalInt(java.math.BigDecimal totalInt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALINT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALINT$6);
            }
            target.setBigDecimalValue(totalInt);
        }
    }
    
    /**
     * Sets (as xml) the "TotalInt" element
     */
    public void xsetTotalInt(org.apache.xmlbeans.XmlDecimal totalInt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(TOTALINT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(TOTALINT$6);
            }
            target.set(totalInt);
        }
    }
    
    /**
     * Unsets the "TotalInt" element
     */
    public void unsetTotalInt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALINT$6, 0);
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.util.Calendar getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(EXPDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpDt" element
     */
    public boolean isSetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPDT$8) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.util.Calendar expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$8);
            }
            target.setCalendarValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(EXPDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().add_element_user(EXPDT$8);
            }
            target.set(expDt);
        }
    }
    
    /**
     * Unsets the "ExpDt" element
     */
    public void unsetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPDT$8, 0);
        }
    }
}
