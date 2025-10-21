/*
 * XML Type:  RecCtrlOutType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML RecCtrlOutType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class RecCtrlOutTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType
{
    private static final long serialVersionUID = 1L;
    
    public RecCtrlOutTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SENTRECCOUNT$0 = 
        new javax.xml.namespace.QName("", "SentRecCount");
    private static final javax.xml.namespace.QName MATCHEDRECCOUNT$2 = 
        new javax.xml.namespace.QName("", "MatchedRecCount");
    private static final javax.xml.namespace.QName REMAINRECCOUNT$4 = 
        new javax.xml.namespace.QName("", "RemainRecCount");
    private static final javax.xml.namespace.QName CURSOR$6 = 
        new javax.xml.namespace.QName("", "Cursor");
    
    
    /**
     * Gets the "SentRecCount" element
     */
    public int getSentRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENTRECCOUNT$0, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "SentRecCount" element
     */
    public org.apache.xmlbeans.XmlInt xgetSentRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(SENTRECCOUNT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SentRecCount" element
     */
    public void setSentRecCount(int sentRecCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENTRECCOUNT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENTRECCOUNT$0);
            }
            target.setIntValue(sentRecCount);
        }
    }
    
    /**
     * Sets (as xml) the "SentRecCount" element
     */
    public void xsetSentRecCount(org.apache.xmlbeans.XmlInt sentRecCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(SENTRECCOUNT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(SENTRECCOUNT$0);
            }
            target.set(sentRecCount);
        }
    }
    
    /**
     * Gets the "MatchedRecCount" element
     */
    public int getMatchedRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATCHEDRECCOUNT$2, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "MatchedRecCount" element
     */
    public org.apache.xmlbeans.XmlInt xgetMatchedRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(MATCHEDRECCOUNT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "MatchedRecCount" element
     */
    public boolean isSetMatchedRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MATCHEDRECCOUNT$2) != 0;
        }
    }
    
    /**
     * Sets the "MatchedRecCount" element
     */
    public void setMatchedRecCount(int matchedRecCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATCHEDRECCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATCHEDRECCOUNT$2);
            }
            target.setIntValue(matchedRecCount);
        }
    }
    
    /**
     * Sets (as xml) the "MatchedRecCount" element
     */
    public void xsetMatchedRecCount(org.apache.xmlbeans.XmlInt matchedRecCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(MATCHEDRECCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(MATCHEDRECCOUNT$2);
            }
            target.set(matchedRecCount);
        }
    }
    
    /**
     * Unsets the "MatchedRecCount" element
     */
    public void unsetMatchedRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MATCHEDRECCOUNT$2, 0);
        }
    }
    
    /**
     * Gets the "RemainRecCount" element
     */
    public int getRemainRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMAINRECCOUNT$4, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "RemainRecCount" element
     */
    public org.apache.xmlbeans.XmlInt xgetRemainRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(REMAINRECCOUNT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RemainRecCount" element
     */
    public boolean isSetRemainRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REMAINRECCOUNT$4) != 0;
        }
    }
    
    /**
     * Sets the "RemainRecCount" element
     */
    public void setRemainRecCount(int remainRecCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMAINRECCOUNT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REMAINRECCOUNT$4);
            }
            target.setIntValue(remainRecCount);
        }
    }
    
    /**
     * Sets (as xml) the "RemainRecCount" element
     */
    public void xsetRemainRecCount(org.apache.xmlbeans.XmlInt remainRecCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(REMAINRECCOUNT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(REMAINRECCOUNT$4);
            }
            target.set(remainRecCount);
        }
    }
    
    /**
     * Unsets the "RemainRecCount" element
     */
    public void unsetRemainRecCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REMAINRECCOUNT$4, 0);
        }
    }
    
    /**
     * Gets the "Cursor" element
     */
    public long getCursor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURSOR$6, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "Cursor" element
     */
    public org.apache.xmlbeans.XmlLong xgetCursor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(CURSOR$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Cursor" element
     */
    public void setCursor(long cursor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURSOR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURSOR$6);
            }
            target.setLongValue(cursor);
        }
    }
    
    /**
     * Sets (as xml) the "Cursor" element
     */
    public void xsetCursor(org.apache.xmlbeans.XmlLong cursor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(CURSOR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(CURSOR$6);
            }
            target.set(cursor);
        }
    }
}
