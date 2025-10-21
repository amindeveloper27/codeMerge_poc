/*
 * XML Type:  AuthorizationStatusType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.transactions.AuthorizationStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.transactions.impl;
/**
 * An XML AuthorizationStatusType(@http://www.cibeg.com/esb/financial/objects/v5.0/transactions).
 *
 * This is a complex type.
 */
public class AuthorizationStatusTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.transactions.AuthorizationStatusType
{
    private static final long serialVersionUID = 1L;
    
    public AuthorizationStatusTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ATHSTATUSCODE$0 = 
        new javax.xml.namespace.QName("", "AthStatusCode");
    private static final javax.xml.namespace.QName STATUSDESC$2 = 
        new javax.xml.namespace.QName("", "StatusDesc");
    private static final javax.xml.namespace.QName EFFDT$4 = 
        new javax.xml.namespace.QName("", "EffDt");
    private static final javax.xml.namespace.QName APPROVALIDENT$6 = 
        new javax.xml.namespace.QName("", "ApprovalIdent");
    private static final javax.xml.namespace.QName STATUSMODBY$8 = 
        new javax.xml.namespace.QName("", "StatusModBy");
    private static final javax.xml.namespace.QName ATHRESPONSE$10 = 
        new javax.xml.namespace.QName("", "AthResponse");
    private static final javax.xml.namespace.QName DECLINEREASON$12 = 
        new javax.xml.namespace.QName("", "DeclineReason");
    private static final javax.xml.namespace.QName ATHCLEARINGSTAT$14 = 
        new javax.xml.namespace.QName("", "AthClearingStat");
    
    
    /**
     * Gets the "AthStatusCode" element
     */
    public java.lang.String getAthStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHSTATUSCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AthStatusCode" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusOpenEnumType xgetAthStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusOpenEnumType)get_store().find_element_user(ATHSTATUSCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AthStatusCode" element
     */
    public boolean isSetAthStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHSTATUSCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "AthStatusCode" element
     */
    public void setAthStatusCode(java.lang.String athStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ATHSTATUSCODE$0);
            }
            target.setStringValue(athStatusCode);
        }
    }
    
    /**
     * Sets (as xml) the "AthStatusCode" element
     */
    public void xsetAthStatusCode(com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusOpenEnumType athStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusOpenEnumType)get_store().find_element_user(ATHSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusOpenEnumType)get_store().add_element_user(ATHSTATUSCODE$0);
            }
            target.set(athStatusCode);
        }
    }
    
    /**
     * Unsets the "AthStatusCode" element
     */
    public void unsetAthStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHSTATUSCODE$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C255Type xgetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$2, 0);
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
            return get_store().count_elements(STATUSDESC$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSDESC$2);
            }
            target.setStringValue(statusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    public void xsetStatusDesc(com.cibeg.www.esb.common.v5_0.simpletypes.C255Type statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().add_element_user(STATUSDESC$2);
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
            get_store().remove_element(STATUSDESC$2, 0);
        }
    }
    
    /**
     * Gets the "EffDt" element
     */
    public java.util.Calendar getEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType xgetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().find_element_user(EFFDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "EffDt" element
     */
    public boolean isSetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EFFDT$4) != 0;
        }
    }
    
    /**
     * Sets the "EffDt" element
     */
    public void setEffDt(java.util.Calendar effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFFDT$4);
            }
            target.setCalendarValue(effDt);
        }
    }
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    public void xsetEffDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().add_element_user(EFFDT$4);
            }
            target.set(effDt);
        }
    }
    
    /**
     * Unsets the "EffDt" element
     */
    public void unsetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EFFDT$4, 0);
        }
    }
    
    /**
     * Gets the "ApprovalIdent" element
     */
    public java.lang.String getApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALIDENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApprovalIdent" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(APPROVALIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApprovalIdent" element
     */
    public boolean isSetApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPROVALIDENT$6) != 0;
        }
    }
    
    /**
     * Sets the "ApprovalIdent" element
     */
    public void setApprovalIdent(java.lang.String approvalIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPROVALIDENT$6);
            }
            target.setStringValue(approvalIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ApprovalIdent" element
     */
    public void xsetApprovalIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type approvalIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(APPROVALIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(APPROVALIDENT$6);
            }
            target.set(approvalIdent);
        }
    }
    
    /**
     * Unsets the "ApprovalIdent" element
     */
    public void unsetApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPROVALIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "StatusModBy" element
     */
    public java.lang.String getStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSMODBY$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusModBy" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusModefeidByOpenEnumType xgetStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusModefeidByOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusModefeidByOpenEnumType)get_store().find_element_user(STATUSMODBY$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusModBy" element
     */
    public boolean isSetStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSMODBY$8) != 0;
        }
    }
    
    /**
     * Sets the "StatusModBy" element
     */
    public void setStatusModBy(java.lang.String statusModBy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSMODBY$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSMODBY$8);
            }
            target.setStringValue(statusModBy);
        }
    }
    
    /**
     * Sets (as xml) the "StatusModBy" element
     */
    public void xsetStatusModBy(com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusModefeidByOpenEnumType statusModBy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusModefeidByOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusModefeidByOpenEnumType)get_store().find_element_user(STATUSMODBY$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationStatusModefeidByOpenEnumType)get_store().add_element_user(STATUSMODBY$8);
            }
            target.set(statusModBy);
        }
    }
    
    /**
     * Unsets the "StatusModBy" element
     */
    public void unsetStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSMODBY$8, 0);
        }
    }
    
    /**
     * Gets the "AthResponse" element
     */
    public java.lang.String getAthResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHRESPONSE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AthResponse" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AuthorizationResponseOpenEnumType xgetAthResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AuthorizationResponseOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationResponseOpenEnumType)get_store().find_element_user(ATHRESPONSE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "AthResponse" element
     */
    public boolean isSetAthResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHRESPONSE$10) != 0;
        }
    }
    
    /**
     * Sets the "AthResponse" element
     */
    public void setAthResponse(java.lang.String athResponse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHRESPONSE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ATHRESPONSE$10);
            }
            target.setStringValue(athResponse);
        }
    }
    
    /**
     * Sets (as xml) the "AthResponse" element
     */
    public void xsetAthResponse(com.cibeg.www.esb.common.v5_0.enums.AuthorizationResponseOpenEnumType athResponse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AuthorizationResponseOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationResponseOpenEnumType)get_store().find_element_user(ATHRESPONSE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AuthorizationResponseOpenEnumType)get_store().add_element_user(ATHRESPONSE$10);
            }
            target.set(athResponse);
        }
    }
    
    /**
     * Unsets the "AthResponse" element
     */
    public void unsetAthResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHRESPONSE$10, 0);
        }
    }
    
    /**
     * Gets array of all "DeclineReason" elements
     */
    public java.lang.String[] getDeclineReasonArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DECLINEREASON$12, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "DeclineReason" element
     */
    public java.lang.String getDeclineReasonArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECLINEREASON$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "DeclineReason" elements
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type[] xgetDeclineReasonArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DECLINEREASON$12, targetList);
            com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type[] result = new com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "DeclineReason" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type xgetDeclineReasonArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type)get_store().find_element_user(DECLINEREASON$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "DeclineReason" element
     */
    public int sizeOfDeclineReasonArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DECLINEREASON$12);
        }
    }
    
    /**
     * Sets array of all "DeclineReason" element
     */
    public void setDeclineReasonArray(java.lang.String[] declineReasonArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(declineReasonArray, DECLINEREASON$12);
        }
    }
    
    /**
     * Sets ith "DeclineReason" element
     */
    public void setDeclineReasonArray(int i, java.lang.String declineReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECLINEREASON$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(declineReason);
        }
    }
    
    /**
     * Sets (as xml) array of all "DeclineReason" element
     */
    public void xsetDeclineReasonArray(com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type[]declineReasonArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(declineReasonArray, DECLINEREASON$12);
        }
    }
    
    /**
     * Sets (as xml) ith "DeclineReason" element
     */
    public void xsetDeclineReasonArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type declineReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type)get_store().find_element_user(DECLINEREASON$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(declineReason);
        }
    }
    
    /**
     * Inserts the value as the ith "DeclineReason" element
     */
    public void insertDeclineReason(int i, java.lang.String declineReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(DECLINEREASON$12, i);
            target.setStringValue(declineReason);
        }
    }
    
    /**
     * Appends the value as the last "DeclineReason" element
     */
    public void addDeclineReason(java.lang.String declineReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DECLINEREASON$12);
            target.setStringValue(declineReason);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "DeclineReason" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type insertNewDeclineReason(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type)get_store().insert_element_user(DECLINEREASON$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "DeclineReason" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type addNewDeclineReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC100Type)get_store().add_element_user(DECLINEREASON$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "DeclineReason" element
     */
    public void removeDeclineReason(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DECLINEREASON$12, i);
        }
    }
    
    /**
     * Gets the "AthClearingStat" element
     */
    public java.lang.String getAthClearingStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHCLEARINGSTAT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AthClearingStat" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C40Type xgetAthClearingStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().find_element_user(ATHCLEARINGSTAT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "AthClearingStat" element
     */
    public boolean isSetAthClearingStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHCLEARINGSTAT$14) != 0;
        }
    }
    
    /**
     * Sets the "AthClearingStat" element
     */
    public void setAthClearingStat(java.lang.String athClearingStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHCLEARINGSTAT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ATHCLEARINGSTAT$14);
            }
            target.setStringValue(athClearingStat);
        }
    }
    
    /**
     * Sets (as xml) the "AthClearingStat" element
     */
    public void xsetAthClearingStat(com.cibeg.www.esb.common.v5_0.simpletypes.C40Type athClearingStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().find_element_user(ATHCLEARINGSTAT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().add_element_user(ATHCLEARINGSTAT$14);
            }
            target.set(athClearingStat);
        }
    }
    
    /**
     * Unsets the "AthClearingStat" element
     */
    public void unsetAthClearingStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHCLEARINGSTAT$14, 0);
        }
    }
}
