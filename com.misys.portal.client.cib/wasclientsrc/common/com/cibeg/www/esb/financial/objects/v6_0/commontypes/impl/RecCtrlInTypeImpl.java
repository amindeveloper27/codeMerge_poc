/*
 * XML Type:  RecCtrlInType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML RecCtrlInType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class RecCtrlInTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType
{
    private static final long serialVersionUID = 1L;
    
    public RecCtrlInTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECCOUNTLIMIT$0 = 
        new javax.xml.namespace.QName("", "RecCountLimit");
    private static final javax.xml.namespace.QName MATCHEDRECCOUNT$2 = 
        new javax.xml.namespace.QName("", "MatchedRecCount");
    private static final javax.xml.namespace.QName CURSOR$4 = 
        new javax.xml.namespace.QName("", "Cursor");
    
    
    /**
     * Gets the "RecCountLimit" element
     */
    public int getRecCountLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECCOUNTLIMIT$0, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecCountLimit" element
     */
    public org.apache.xmlbeans.XmlInt xgetRecCountLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(RECCOUNTLIMIT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecCountLimit" element
     */
    public boolean isSetRecCountLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECCOUNTLIMIT$0) != 0;
        }
    }
    
    /**
     * Sets the "RecCountLimit" element
     */
    public void setRecCountLimit(int recCountLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECCOUNTLIMIT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECCOUNTLIMIT$0);
            }
            target.setIntValue(recCountLimit);
        }
    }
    
    /**
     * Sets (as xml) the "RecCountLimit" element
     */
    public void xsetRecCountLimit(org.apache.xmlbeans.XmlInt recCountLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(RECCOUNTLIMIT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(RECCOUNTLIMIT$0);
            }
            target.set(recCountLimit);
        }
    }
    
    /**
     * Unsets the "RecCountLimit" element
     */
    public void unsetRecCountLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECCOUNTLIMIT$0, 0);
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
     * Gets the "Cursor" element
     */
    public long getCursor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURSOR$4, 0);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(CURSOR$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Cursor" element
     */
    public boolean isSetCursor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURSOR$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURSOR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURSOR$4);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(CURSOR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(CURSOR$4);
            }
            target.set(cursor);
        }
    }
    
    /**
     * Unsets the "Cursor" element
     */
    public void unsetCursor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURSOR$4, 0);
        }
    }
}
