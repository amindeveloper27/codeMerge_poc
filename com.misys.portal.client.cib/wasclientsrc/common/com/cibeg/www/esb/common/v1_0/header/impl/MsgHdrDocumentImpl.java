/*
 * An XML document type.
 * Localname: MsgHdr
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header.impl;
/**
 * A document containing one MsgHdr(@http://www.cibeg.com/esb/common/v1.0/header) element.
 *
 * This is a complex type.
 */
public class MsgHdrDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument
{
    private static final long serialVersionUID = 1L;
    
    public MsgHdrDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MSGHDR$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/common/v1.0/header", "MsgHdr");
    
    
    /**
     * Gets the "MsgHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType getMsgHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType)get_store().find_element_user(MSGHDR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "MsgHdr" element
     */
    public void setMsgHdr(com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType msgHdr)
    {
        generatedSetterHelperImpl(msgHdr, MSGHDR$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MsgHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType addNewMsgHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType)get_store().add_element_user(MSGHDR$0);
            return target;
        }
    }
}
