/*
 * XML Type:  RelationshipMgrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML RelationshipMgrType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class RelationshipMgrTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType
{
    private static final long serialVersionUID = 1L;
    
    public RelationshipMgrTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RELATIONSHIPMGRIDENT$0 = 
        new javax.xml.namespace.QName("", "RelationshipMgrIdent");
    private static final javax.xml.namespace.QName DESC$2 = 
        new javax.xml.namespace.QName("", "Desc");
    private static final javax.xml.namespace.QName RELATIONSHIPROLE$4 = 
        new javax.xml.namespace.QName("", "RelationshipRole");
    private static final javax.xml.namespace.QName DEPCODE$6 = 
        new javax.xml.namespace.QName("", "DepCode");
    
    
    /**
     * Gets the "RelationshipMgrIdent" element
     */
    public java.lang.String getRelationshipMgrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATIONSHIPMGRIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RelationshipMgrIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetRelationshipMgrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(RELATIONSHIPMGRIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "RelationshipMgrIdent" element
     */
    public boolean isSetRelationshipMgrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONSHIPMGRIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "RelationshipMgrIdent" element
     */
    public void setRelationshipMgrIdent(java.lang.String relationshipMgrIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATIONSHIPMGRIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATIONSHIPMGRIDENT$0);
            }
            target.setStringValue(relationshipMgrIdent);
        }
    }
    
    /**
     * Sets (as xml) the "RelationshipMgrIdent" element
     */
    public void xsetRelationshipMgrIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type relationshipMgrIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(RELATIONSHIPMGRIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(RELATIONSHIPMGRIDENT$0);
            }
            target.set(relationshipMgrIdent);
        }
    }
    
    /**
     * Unsets the "RelationshipMgrIdent" element
     */
    public void unsetRelationshipMgrIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONSHIPMGRIDENT$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$2, 0);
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
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc)get_store().find_element_user(DESC$2, 0);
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
            return get_store().count_elements(DESC$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$2);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc)get_store().add_element_user(DESC$2);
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
            get_store().remove_element(DESC$2, 0);
        }
    }
    
    /**
     * Gets the "RelationshipRole" element
     */
    public java.lang.String getRelationshipRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATIONSHIPROLE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RelationshipRole" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole xgetRelationshipRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole)get_store().find_element_user(RELATIONSHIPROLE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RelationshipRole" element
     */
    public boolean isSetRelationshipRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONSHIPROLE$4) != 0;
        }
    }
    
    /**
     * Sets the "RelationshipRole" element
     */
    public void setRelationshipRole(java.lang.String relationshipRole)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATIONSHIPROLE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATIONSHIPROLE$4);
            }
            target.setStringValue(relationshipRole);
        }
    }
    
    /**
     * Sets (as xml) the "RelationshipRole" element
     */
    public void xsetRelationshipRole(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole relationshipRole)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole)get_store().find_element_user(RELATIONSHIPROLE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole)get_store().add_element_user(RELATIONSHIPROLE$4);
            }
            target.set(relationshipRole);
        }
    }
    
    /**
     * Unsets the "RelationshipRole" element
     */
    public void unsetRelationshipRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONSHIPROLE$4, 0);
        }
    }
    
    /**
     * Gets the "DepCode" element
     */
    public java.lang.String getDepCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DepCode" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode xgetDepCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode)get_store().find_element_user(DEPCODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "DepCode" element
     */
    public boolean isSetDepCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEPCODE$6) != 0;
        }
    }
    
    /**
     * Sets the "DepCode" element
     */
    public void setDepCode(java.lang.String depCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEPCODE$6);
            }
            target.setStringValue(depCode);
        }
    }
    
    /**
     * Sets (as xml) the "DepCode" element
     */
    public void xsetDepCode(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode depCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode)get_store().find_element_user(DEPCODE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode)get_store().add_element_user(DEPCODE$6);
            }
            target.set(depCode);
        }
    }
    
    /**
     * Unsets the "DepCode" element
     */
    public void unsetDepCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEPCODE$6, 0);
        }
    }
    /**
     * An XML Desc(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType$Desc.
     */
    public static class DescImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc
    {
        private static final long serialVersionUID = 1L;
        
        public DescImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected DescImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML RelationshipRole(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType$RelationshipRole.
     */
    public static class RelationshipRoleImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole
    {
        private static final long serialVersionUID = 1L;
        
        public RelationshipRoleImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected RelationshipRoleImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML DepCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType$DepCode.
     */
    public static class DepCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode
    {
        private static final long serialVersionUID = 1L;
        
        public DepCodeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected DepCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
