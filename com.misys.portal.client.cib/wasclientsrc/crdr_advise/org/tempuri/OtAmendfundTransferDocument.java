/*
 * An XML document type.
 * Localname: otAmendfundTransfer
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.OtAmendfundTransferDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * A document containing one otAmendfundTransfer(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public interface OtAmendfundTransferDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OtAmendfundTransferDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("otamendfundtransferbd34doctype");
    
    /**
     * Gets the "otAmendfundTransfer" element
     */
    org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer getOtAmendfundTransfer();
    
    /**
     * Sets the "otAmendfundTransfer" element
     */
    void setOtAmendfundTransfer(org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer otAmendfundTransfer);
    
    /**
     * Appends and returns a new empty "otAmendfundTransfer" element
     */
    org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer addNewOtAmendfundTransfer();
    
    /**
     * An XML otAmendfundTransfer(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public interface OtAmendfundTransfer extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OtAmendfundTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("otamendfundtransfer273aelemtype");
        
        /**
         * Gets the "SRVC_ID" element
         */
        java.lang.String getSRVCID();
        
        /**
         * Gets (as xml) the "SRVC_ID" element
         */
        org.apache.xmlbeans.XmlString xgetSRVCID();
        
        /**
         * True if has "SRVC_ID" element
         */
        boolean isSetSRVCID();
        
        /**
         * Sets the "SRVC_ID" element
         */
        void setSRVCID(java.lang.String srvcid);
        
        /**
         * Sets (as xml) the "SRVC_ID" element
         */
        void xsetSRVCID(org.apache.xmlbeans.XmlString srvcid);
        
        /**
         * Unsets the "SRVC_ID" element
         */
        void unsetSRVCID();
        
        /**
         * Gets the "CHNL_CODE" element
         */
        java.lang.String getCHNLCODE();
        
        /**
         * Gets (as xml) the "CHNL_CODE" element
         */
        org.apache.xmlbeans.XmlString xgetCHNLCODE();
        
        /**
         * True if has "CHNL_CODE" element
         */
        boolean isSetCHNLCODE();
        
        /**
         * Sets the "CHNL_CODE" element
         */
        void setCHNLCODE(java.lang.String chnlcode);
        
        /**
         * Sets (as xml) the "CHNL_CODE" element
         */
        void xsetCHNLCODE(org.apache.xmlbeans.XmlString chnlcode);
        
        /**
         * Unsets the "CHNL_CODE" element
         */
        void unsetCHNLCODE();
        
        /**
         * Gets the "MSG_ID" element
         */
        java.lang.String getMSGID();
        
        /**
         * Gets (as xml) the "MSG_ID" element
         */
        org.apache.xmlbeans.XmlString xgetMSGID();
        
        /**
         * True if has "MSG_ID" element
         */
        boolean isSetMSGID();
        
        /**
         * Sets the "MSG_ID" element
         */
        void setMSGID(java.lang.String msgid);
        
        /**
         * Sets (as xml) the "MSG_ID" element
         */
        void xsetMSGID(org.apache.xmlbeans.XmlString msgid);
        
        /**
         * Unsets the "MSG_ID" element
         */
        void unsetMSGID();
        
        /**
         * Gets the "TOKEN_ID" element
         */
        java.lang.String getTOKENID();
        
        /**
         * Gets (as xml) the "TOKEN_ID" element
         */
        org.apache.xmlbeans.XmlString xgetTOKENID();
        
        /**
         * True if has "TOKEN_ID" element
         */
        boolean isSetTOKENID();
        
        /**
         * Sets the "TOKEN_ID" element
         */
        void setTOKENID(java.lang.String tokenid);
        
        /**
         * Sets (as xml) the "TOKEN_ID" element
         */
        void xsetTOKENID(org.apache.xmlbeans.XmlString tokenid);
        
        /**
         * Unsets the "TOKEN_ID" element
         */
        void unsetTOKENID();
        
        /**
         * Gets the "FT_ID" element
         */
        java.lang.String getFTID();
        
        /**
         * Gets (as xml) the "FT_ID" element
         */
        org.apache.xmlbeans.XmlString xgetFTID();
        
        /**
         * True if has "FT_ID" element
         */
        boolean isSetFTID();
        
        /**
         * Sets the "FT_ID" element
         */
        void setFTID(java.lang.String ftid);
        
        /**
         * Sets (as xml) the "FT_ID" element
         */
        void xsetFTID(org.apache.xmlbeans.XmlString ftid);
        
        /**
         * Unsets the "FT_ID" element
         */
        void unsetFTID();
        
        /**
         * Gets the "TXN_TYPE" element
         */
        java.lang.String getTXNTYPE();
        
        /**
         * Gets (as xml) the "TXN_TYPE" element
         */
        org.apache.xmlbeans.XmlString xgetTXNTYPE();
        
        /**
         * True if has "TXN_TYPE" element
         */
        boolean isSetTXNTYPE();
        
        /**
         * Sets the "TXN_TYPE" element
         */
        void setTXNTYPE(java.lang.String txntype);
        
        /**
         * Sets (as xml) the "TXN_TYPE" element
         */
        void xsetTXNTYPE(org.apache.xmlbeans.XmlString txntype);
        
        /**
         * Unsets the "TXN_TYPE" element
         */
        void unsetTXNTYPE();
        
        /**
         * Gets the "BOOK_DATE" element
         */
        java.lang.String getBOOKDATE();
        
        /**
         * Gets (as xml) the "BOOK_DATE" element
         */
        org.apache.xmlbeans.XmlString xgetBOOKDATE();
        
        /**
         * True if has "BOOK_DATE" element
         */
        boolean isSetBOOKDATE();
        
        /**
         * Sets the "BOOK_DATE" element
         */
        void setBOOKDATE(java.lang.String bookdate);
        
        /**
         * Sets (as xml) the "BOOK_DATE" element
         */
        void xsetBOOKDATE(org.apache.xmlbeans.XmlString bookdate);
        
        /**
         * Unsets the "BOOK_DATE" element
         */
        void unsetBOOKDATE();
        
        /**
         * Gets the "VALUE_DATE" element
         */
        java.lang.String getVALUEDATE();
        
        /**
         * Gets (as xml) the "VALUE_DATE" element
         */
        org.apache.xmlbeans.XmlString xgetVALUEDATE();
        
        /**
         * True if has "VALUE_DATE" element
         */
        boolean isSetVALUEDATE();
        
        /**
         * Sets the "VALUE_DATE" element
         */
        void setVALUEDATE(java.lang.String valuedate);
        
        /**
         * Sets (as xml) the "VALUE_DATE" element
         */
        void xsetVALUEDATE(org.apache.xmlbeans.XmlString valuedate);
        
        /**
         * Unsets the "VALUE_DATE" element
         */
        void unsetVALUEDATE();
        
        /**
         * Gets the "BRANCH" element
         */
        java.lang.String getBRANCH();
        
        /**
         * Gets (as xml) the "BRANCH" element
         */
        org.apache.xmlbeans.XmlString xgetBRANCH();
        
        /**
         * True if has "BRANCH" element
         */
        boolean isSetBRANCH();
        
        /**
         * Sets the "BRANCH" element
         */
        void setBRANCH(java.lang.String branch);
        
        /**
         * Sets (as xml) the "BRANCH" element
         */
        void xsetBRANCH(org.apache.xmlbeans.XmlString branch);
        
        /**
         * Unsets the "BRANCH" element
         */
        void unsetBRANCH();
        
        /**
         * Gets the "PROFIT_CNTR" element
         */
        java.lang.String getPROFITCNTR();
        
        /**
         * Gets (as xml) the "PROFIT_CNTR" element
         */
        org.apache.xmlbeans.XmlString xgetPROFITCNTR();
        
        /**
         * True if has "PROFIT_CNTR" element
         */
        boolean isSetPROFITCNTR();
        
        /**
         * Sets the "PROFIT_CNTR" element
         */
        void setPROFITCNTR(java.lang.String profitcntr);
        
        /**
         * Sets (as xml) the "PROFIT_CNTR" element
         */
        void xsetPROFITCNTR(org.apache.xmlbeans.XmlString profitcntr);
        
        /**
         * Unsets the "PROFIT_CNTR" element
         */
        void unsetPROFITCNTR();
        
        /**
         * Gets the "SRC_ACC_ID" element
         */
        java.lang.String getSRCACCID();
        
        /**
         * Gets (as xml) the "SRC_ACC_ID" element
         */
        org.apache.xmlbeans.XmlString xgetSRCACCID();
        
        /**
         * True if has "SRC_ACC_ID" element
         */
        boolean isSetSRCACCID();
        
        /**
         * Sets the "SRC_ACC_ID" element
         */
        void setSRCACCID(java.lang.String srcaccid);
        
        /**
         * Sets (as xml) the "SRC_ACC_ID" element
         */
        void xsetSRCACCID(org.apache.xmlbeans.XmlString srcaccid);
        
        /**
         * Unsets the "SRC_ACC_ID" element
         */
        void unsetSRCACCID();
        
        /**
         * Gets the "SRC_CURR" element
         */
        java.lang.String getSRCCURR();
        
        /**
         * Gets (as xml) the "SRC_CURR" element
         */
        org.apache.xmlbeans.XmlString xgetSRCCURR();
        
        /**
         * True if has "SRC_CURR" element
         */
        boolean isSetSRCCURR();
        
        /**
         * Sets the "SRC_CURR" element
         */
        void setSRCCURR(java.lang.String srccurr);
        
        /**
         * Sets (as xml) the "SRC_CURR" element
         */
        void xsetSRCCURR(org.apache.xmlbeans.XmlString srccurr);
        
        /**
         * Unsets the "SRC_CURR" element
         */
        void unsetSRCCURR();
        
        /**
         * Gets the "SRC_AMT" element
         */
        java.lang.String getSRCAMT();
        
        /**
         * Gets (as xml) the "SRC_AMT" element
         */
        org.apache.xmlbeans.XmlString xgetSRCAMT();
        
        /**
         * True if has "SRC_AMT" element
         */
        boolean isSetSRCAMT();
        
        /**
         * Sets the "SRC_AMT" element
         */
        void setSRCAMT(java.lang.String srcamt);
        
        /**
         * Sets (as xml) the "SRC_AMT" element
         */
        void xsetSRCAMT(org.apache.xmlbeans.XmlString srcamt);
        
        /**
         * Unsets the "SRC_AMT" element
         */
        void unsetSRCAMT();
        
        /**
         * Gets the "SRC_NARR" element
         */
        java.lang.String getSRCNARR();
        
        /**
         * Gets (as xml) the "SRC_NARR" element
         */
        org.apache.xmlbeans.XmlString xgetSRCNARR();
        
        /**
         * True if has "SRC_NARR" element
         */
        boolean isSetSRCNARR();
        
        /**
         * Sets the "SRC_NARR" element
         */
        void setSRCNARR(java.lang.String srcnarr);
        
        /**
         * Sets (as xml) the "SRC_NARR" element
         */
        void xsetSRCNARR(org.apache.xmlbeans.XmlString srcnarr);
        
        /**
         * Unsets the "SRC_NARR" element
         */
        void unsetSRCNARR();
        
        /**
         * Gets the "BEN_NAME" element
         */
        java.lang.String getBENNAME();
        
        /**
         * Gets (as xml) the "BEN_NAME" element
         */
        org.apache.xmlbeans.XmlString xgetBENNAME();
        
        /**
         * True if has "BEN_NAME" element
         */
        boolean isSetBENNAME();
        
        /**
         * Sets the "BEN_NAME" element
         */
        void setBENNAME(java.lang.String benname);
        
        /**
         * Sets (as xml) the "BEN_NAME" element
         */
        void xsetBENNAME(org.apache.xmlbeans.XmlString benname);
        
        /**
         * Unsets the "BEN_NAME" element
         */
        void unsetBENNAME();
        
        /**
         * Gets the "BEN_ACC" element
         */
        java.lang.String getBENACC();
        
        /**
         * Gets (as xml) the "BEN_ACC" element
         */
        org.apache.xmlbeans.XmlString xgetBENACC();
        
        /**
         * True if has "BEN_ACC" element
         */
        boolean isSetBENACC();
        
        /**
         * Sets the "BEN_ACC" element
         */
        void setBENACC(java.lang.String benacc);
        
        /**
         * Sets (as xml) the "BEN_ACC" element
         */
        void xsetBENACC(org.apache.xmlbeans.XmlString benacc);
        
        /**
         * Unsets the "BEN_ACC" element
         */
        void unsetBENACC();
        
        /**
         * Gets the "BEN_ADDR_1" element
         */
        java.lang.String getBENADDR1();
        
        /**
         * Gets (as xml) the "BEN_ADDR_1" element
         */
        org.apache.xmlbeans.XmlString xgetBENADDR1();
        
        /**
         * True if has "BEN_ADDR_1" element
         */
        boolean isSetBENADDR1();
        
        /**
         * Sets the "BEN_ADDR_1" element
         */
        void setBENADDR1(java.lang.String benaddr1);
        
        /**
         * Sets (as xml) the "BEN_ADDR_1" element
         */
        void xsetBENADDR1(org.apache.xmlbeans.XmlString benaddr1);
        
        /**
         * Unsets the "BEN_ADDR_1" element
         */
        void unsetBENADDR1();
        
        /**
         * Gets the "BEN_ADDR_2" element
         */
        java.lang.String getBENADDR2();
        
        /**
         * Gets (as xml) the "BEN_ADDR_2" element
         */
        org.apache.xmlbeans.XmlString xgetBENADDR2();
        
        /**
         * True if has "BEN_ADDR_2" element
         */
        boolean isSetBENADDR2();
        
        /**
         * Sets the "BEN_ADDR_2" element
         */
        void setBENADDR2(java.lang.String benaddr2);
        
        /**
         * Sets (as xml) the "BEN_ADDR_2" element
         */
        void xsetBENADDR2(org.apache.xmlbeans.XmlString benaddr2);
        
        /**
         * Unsets the "BEN_ADDR_2" element
         */
        void unsetBENADDR2();
        
        /**
         * Gets the "BEN_ADDR_3" element
         */
        java.lang.String getBENADDR3();
        
        /**
         * Gets (as xml) the "BEN_ADDR_3" element
         */
        org.apache.xmlbeans.XmlString xgetBENADDR3();
        
        /**
         * True if has "BEN_ADDR_3" element
         */
        boolean isSetBENADDR3();
        
        /**
         * Sets the "BEN_ADDR_3" element
         */
        void setBENADDR3(java.lang.String benaddr3);
        
        /**
         * Sets (as xml) the "BEN_ADDR_3" element
         */
        void xsetBENADDR3(org.apache.xmlbeans.XmlString benaddr3);
        
        /**
         * Unsets the "BEN_ADDR_3" element
         */
        void unsetBENADDR3();
        
        /**
         * Gets the "BEN_ADDR_CITY" element
         */
        java.lang.String getBENADDRCITY();
        
        /**
         * Gets (as xml) the "BEN_ADDR_CITY" element
         */
        org.apache.xmlbeans.XmlString xgetBENADDRCITY();
        
        /**
         * True if has "BEN_ADDR_CITY" element
         */
        boolean isSetBENADDRCITY();
        
        /**
         * Sets the "BEN_ADDR_CITY" element
         */
        void setBENADDRCITY(java.lang.String benaddrcity);
        
        /**
         * Sets (as xml) the "BEN_ADDR_CITY" element
         */
        void xsetBENADDRCITY(org.apache.xmlbeans.XmlString benaddrcity);
        
        /**
         * Unsets the "BEN_ADDR_CITY" element
         */
        void unsetBENADDRCITY();
        
        /**
         * Gets the "BEN_ADDR_CNTRY" element
         */
        java.lang.String getBENADDRCNTRY();
        
        /**
         * Gets (as xml) the "BEN_ADDR_CNTRY" element
         */
        org.apache.xmlbeans.XmlString xgetBENADDRCNTRY();
        
        /**
         * True if has "BEN_ADDR_CNTRY" element
         */
        boolean isSetBENADDRCNTRY();
        
        /**
         * Sets the "BEN_ADDR_CNTRY" element
         */
        void setBENADDRCNTRY(java.lang.String benaddrcntry);
        
        /**
         * Sets (as xml) the "BEN_ADDR_CNTRY" element
         */
        void xsetBENADDRCNTRY(org.apache.xmlbeans.XmlString benaddrcntry);
        
        /**
         * Unsets the "BEN_ADDR_CNTRY" element
         */
        void unsetBENADDRCNTRY();
        
        /**
         * Gets the "CHARGE_IND" element
         */
        java.lang.String getCHARGEIND();
        
        /**
         * Gets (as xml) the "CHARGE_IND" element
         */
        org.apache.xmlbeans.XmlString xgetCHARGEIND();
        
        /**
         * True if has "CHARGE_IND" element
         */
        boolean isSetCHARGEIND();
        
        /**
         * Sets the "CHARGE_IND" element
         */
        void setCHARGEIND(java.lang.String chargeind);
        
        /**
         * Sets (as xml) the "CHARGE_IND" element
         */
        void xsetCHARGEIND(org.apache.xmlbeans.XmlString chargeind);
        
        /**
         * Unsets the "CHARGE_IND" element
         */
        void unsetCHARGEIND();
        
        /**
         * Gets the "BEN_BK_NAME" element
         */
        java.lang.String getBENBKNAME();
        
        /**
         * Gets (as xml) the "BEN_BK_NAME" element
         */
        org.apache.xmlbeans.XmlString xgetBENBKNAME();
        
        /**
         * True if has "BEN_BK_NAME" element
         */
        boolean isSetBENBKNAME();
        
        /**
         * Sets the "BEN_BK_NAME" element
         */
        void setBENBKNAME(java.lang.String benbkname);
        
        /**
         * Sets (as xml) the "BEN_BK_NAME" element
         */
        void xsetBENBKNAME(org.apache.xmlbeans.XmlString benbkname);
        
        /**
         * Unsets the "BEN_BK_NAME" element
         */
        void unsetBENBKNAME();
        
        /**
         * Gets the "BEN_BIC_CD" element
         */
        java.lang.String getBENBICCD();
        
        /**
         * Gets (as xml) the "BEN_BIC_CD" element
         */
        org.apache.xmlbeans.XmlString xgetBENBICCD();
        
        /**
         * True if has "BEN_BIC_CD" element
         */
        boolean isSetBENBICCD();
        
        /**
         * Sets the "BEN_BIC_CD" element
         */
        void setBENBICCD(java.lang.String benbiccd);
        
        /**
         * Sets (as xml) the "BEN_BIC_CD" element
         */
        void xsetBENBICCD(org.apache.xmlbeans.XmlString benbiccd);
        
        /**
         * Unsets the "BEN_BIC_CD" element
         */
        void unsetBENBICCD();
        
        /**
         * Gets the "BEN_BK_SORT_CD" element
         */
        java.lang.String getBENBKSORTCD();
        
        /**
         * Gets (as xml) the "BEN_BK_SORT_CD" element
         */
        org.apache.xmlbeans.XmlString xgetBENBKSORTCD();
        
        /**
         * True if has "BEN_BK_SORT_CD" element
         */
        boolean isSetBENBKSORTCD();
        
        /**
         * Sets the "BEN_BK_SORT_CD" element
         */
        void setBENBKSORTCD(java.lang.String benbksortcd);
        
        /**
         * Sets (as xml) the "BEN_BK_SORT_CD" element
         */
        void xsetBENBKSORTCD(org.apache.xmlbeans.XmlString benbksortcd);
        
        /**
         * Unsets the "BEN_BK_SORT_CD" element
         */
        void unsetBENBKSORTCD();
        
        /**
         * Gets the "BEN_BK_BRANCH" element
         */
        java.lang.String getBENBKBRANCH();
        
        /**
         * Gets (as xml) the "BEN_BK_BRANCH" element
         */
        org.apache.xmlbeans.XmlString xgetBENBKBRANCH();
        
        /**
         * True if has "BEN_BK_BRANCH" element
         */
        boolean isSetBENBKBRANCH();
        
        /**
         * Sets the "BEN_BK_BRANCH" element
         */
        void setBENBKBRANCH(java.lang.String benbkbranch);
        
        /**
         * Sets (as xml) the "BEN_BK_BRANCH" element
         */
        void xsetBENBKBRANCH(org.apache.xmlbeans.XmlString benbkbranch);
        
        /**
         * Unsets the "BEN_BK_BRANCH" element
         */
        void unsetBENBKBRANCH();
        
        /**
         * Gets the "BEN_BK_BRN_CD" element
         */
        java.lang.String getBENBKBRNCD();
        
        /**
         * Gets (as xml) the "BEN_BK_BRN_CD" element
         */
        org.apache.xmlbeans.XmlString xgetBENBKBRNCD();
        
        /**
         * True if has "BEN_BK_BRN_CD" element
         */
        boolean isSetBENBKBRNCD();
        
        /**
         * Sets the "BEN_BK_BRN_CD" element
         */
        void setBENBKBRNCD(java.lang.String benbkbrncd);
        
        /**
         * Sets (as xml) the "BEN_BK_BRN_CD" element
         */
        void xsetBENBKBRNCD(org.apache.xmlbeans.XmlString benbkbrncd);
        
        /**
         * Unsets the "BEN_BK_BRN_CD" element
         */
        void unsetBENBKBRNCD();
        
        /**
         * Gets the "BEN_NARRATIVE" element
         */
        java.lang.String getBENNARRATIVE();
        
        /**
         * Gets (as xml) the "BEN_NARRATIVE" element
         */
        org.apache.xmlbeans.XmlString xgetBENNARRATIVE();
        
        /**
         * True if has "BEN_NARRATIVE" element
         */
        boolean isSetBENNARRATIVE();
        
        /**
         * Sets the "BEN_NARRATIVE" element
         */
        void setBENNARRATIVE(java.lang.String bennarrative);
        
        /**
         * Sets (as xml) the "BEN_NARRATIVE" element
         */
        void xsetBENNARRATIVE(org.apache.xmlbeans.XmlString bennarrative);
        
        /**
         * Unsets the "BEN_NARRATIVE" element
         */
        void unsetBENNARRATIVE();
        
        /**
         * Gets the "BEN_OUR_CHARGES" element
         */
        java.lang.String getBENOURCHARGES();
        
        /**
         * Gets (as xml) the "BEN_OUR_CHARGES" element
         */
        org.apache.xmlbeans.XmlString xgetBENOURCHARGES();
        
        /**
         * True if has "BEN_OUR_CHARGES" element
         */
        boolean isSetBENOURCHARGES();
        
        /**
         * Sets the "BEN_OUR_CHARGES" element
         */
        void setBENOURCHARGES(java.lang.String benourcharges);
        
        /**
         * Sets (as xml) the "BEN_OUR_CHARGES" element
         */
        void xsetBENOURCHARGES(org.apache.xmlbeans.XmlString benourcharges);
        
        /**
         * Unsets the "BEN_OUR_CHARGES" element
         */
        void unsetBENOURCHARGES();
        
        /**
         * Gets the "COMMISSION_CODE" element
         */
        java.lang.String getCOMMISSIONCODE();
        
        /**
         * Gets (as xml) the "COMMISSION_CODE" element
         */
        org.apache.xmlbeans.XmlString xgetCOMMISSIONCODE();
        
        /**
         * True if has "COMMISSION_CODE" element
         */
        boolean isSetCOMMISSIONCODE();
        
        /**
         * Sets the "COMMISSION_CODE" element
         */
        void setCOMMISSIONCODE(java.lang.String commissioncode);
        
        /**
         * Sets (as xml) the "COMMISSION_CODE" element
         */
        void xsetCOMMISSIONCODE(org.apache.xmlbeans.XmlString commissioncode);
        
        /**
         * Unsets the "COMMISSION_CODE" element
         */
        void unsetCOMMISSIONCODE();
        
        /**
         * Gets the "COMMISSION_TYPE" element
         */
        java.lang.String getCOMMISSIONTYPE();
        
        /**
         * Gets (as xml) the "COMMISSION_TYPE" element
         */
        org.apache.xmlbeans.XmlString xgetCOMMISSIONTYPE();
        
        /**
         * True if has "COMMISSION_TYPE" element
         */
        boolean isSetCOMMISSIONTYPE();
        
        /**
         * Sets the "COMMISSION_TYPE" element
         */
        void setCOMMISSIONTYPE(java.lang.String commissiontype);
        
        /**
         * Sets (as xml) the "COMMISSION_TYPE" element
         */
        void xsetCOMMISSIONTYPE(org.apache.xmlbeans.XmlString commissiontype);
        
        /**
         * Unsets the "COMMISSION_TYPE" element
         */
        void unsetCOMMISSIONTYPE();
        
        /**
         * Gets the "COMMISSION_AMOUNT" element
         */
        java.lang.String getCOMMISSIONAMOUNT();
        
        /**
         * Gets (as xml) the "COMMISSION_AMOUNT" element
         */
        org.apache.xmlbeans.XmlString xgetCOMMISSIONAMOUNT();
        
        /**
         * True if has "COMMISSION_AMOUNT" element
         */
        boolean isSetCOMMISSIONAMOUNT();
        
        /**
         * Sets the "COMMISSION_AMOUNT" element
         */
        void setCOMMISSIONAMOUNT(java.lang.String commissionamount);
        
        /**
         * Sets (as xml) the "COMMISSION_AMOUNT" element
         */
        void xsetCOMMISSIONAMOUNT(org.apache.xmlbeans.XmlString commissionamount);
        
        /**
         * Unsets the "COMMISSION_AMOUNT" element
         */
        void unsetCOMMISSIONAMOUNT();
        
        /**
         * Gets the "GTS_CONTROL" element
         */
        java.lang.String getGTSCONTROL();
        
        /**
         * Gets (as xml) the "GTS_CONTROL" element
         */
        org.apache.xmlbeans.XmlString xgetGTSCONTROL();
        
        /**
         * True if has "GTS_CONTROL" element
         */
        boolean isSetGTSCONTROL();
        
        /**
         * Sets the "GTS_CONTROL" element
         */
        void setGTSCONTROL(java.lang.String gtscontrol);
        
        /**
         * Sets (as xml) the "GTS_CONTROL" element
         */
        void xsetGTSCONTROL(org.apache.xmlbeans.XmlString gtscontrol);
        
        /**
         * Unsets the "GTS_CONTROL" element
         */
        void unsetGTSCONTROL();
        
        /**
         * Gets the "AUTH_FLAG" element
         */
        java.lang.String getAUTHFLAG();
        
        /**
         * Gets (as xml) the "AUTH_FLAG" element
         */
        org.apache.xmlbeans.XmlString xgetAUTHFLAG();
        
        /**
         * True if has "AUTH_FLAG" element
         */
        boolean isSetAUTHFLAG();
        
        /**
         * Sets the "AUTH_FLAG" element
         */
        void setAUTHFLAG(java.lang.String authflag);
        
        /**
         * Sets (as xml) the "AUTH_FLAG" element
         */
        void xsetAUTHFLAG(org.apache.xmlbeans.XmlString authflag);
        
        /**
         * Unsets the "AUTH_FLAG" element
         */
        void unsetAUTHFLAG();
        
        /**
         * Gets the "OD_TYPE" element
         */
        java.lang.String getODTYPE();
        
        /**
         * Gets (as xml) the "OD_TYPE" element
         */
        org.apache.xmlbeans.XmlString xgetODTYPE();
        
        /**
         * True if has "OD_TYPE" element
         */
        boolean isSetODTYPE();
        
        /**
         * Sets the "OD_TYPE" element
         */
        void setODTYPE(java.lang.String odtype);
        
        /**
         * Sets (as xml) the "OD_TYPE" element
         */
        void xsetODTYPE(org.apache.xmlbeans.XmlString odtype);
        
        /**
         * Unsets the "OD_TYPE" element
         */
        void unsetODTYPE();
        
        /**
         * Gets the "ORDERING_CUST" element
         */
        java.lang.String getORDERINGCUST();
        
        /**
         * Gets (as xml) the "ORDERING_CUST" element
         */
        org.apache.xmlbeans.XmlString xgetORDERINGCUST();
        
        /**
         * True if has "ORDERING_CUST" element
         */
        boolean isSetORDERINGCUST();
        
        /**
         * Sets the "ORDERING_CUST" element
         */
        void setORDERINGCUST(java.lang.String orderingcust);
        
        /**
         * Sets (as xml) the "ORDERING_CUST" element
         */
        void xsetORDERINGCUST(org.apache.xmlbeans.XmlString orderingcust);
        
        /**
         * Unsets the "ORDERING_CUST" element
         */
        void unsetORDERINGCUST();
        
        /**
         * Gets the "ORDERING_BANK" element
         */
        java.lang.String getORDERINGBANK();
        
        /**
         * Gets (as xml) the "ORDERING_BANK" element
         */
        org.apache.xmlbeans.XmlString xgetORDERINGBANK();
        
        /**
         * True if has "ORDERING_BANK" element
         */
        boolean isSetORDERINGBANK();
        
        /**
         * Sets the "ORDERING_BANK" element
         */
        void setORDERINGBANK(java.lang.String orderingbank);
        
        /**
         * Sets (as xml) the "ORDERING_BANK" element
         */
        void xsetORDERINGBANK(org.apache.xmlbeans.XmlString orderingbank);
        
        /**
         * Unsets the "ORDERING_BANK" element
         */
        void unsetORDERINGBANK();
        
        /**
         * Gets the "CREDIT_ACCT_NO" element
         */
        java.lang.String getCREDITACCTNO();
        
        /**
         * Gets (as xml) the "CREDIT_ACCT_NO" element
         */
        org.apache.xmlbeans.XmlString xgetCREDITACCTNO();
        
        /**
         * True if has "CREDIT_ACCT_NO" element
         */
        boolean isSetCREDITACCTNO();
        
        /**
         * Sets the "CREDIT_ACCT_NO" element
         */
        void setCREDITACCTNO(java.lang.String creditacctno);
        
        /**
         * Sets (as xml) the "CREDIT_ACCT_NO" element
         */
        void xsetCREDITACCTNO(org.apache.xmlbeans.XmlString creditacctno);
        
        /**
         * Unsets the "CREDIT_ACCT_NO" element
         */
        void unsetCREDITACCTNO();
        
        /**
         * Gets the "CUSTOMER_SPREAD" element
         */
        java.lang.String getCUSTOMERSPREAD();
        
        /**
         * Gets (as xml) the "CUSTOMER_SPREAD" element
         */
        org.apache.xmlbeans.XmlString xgetCUSTOMERSPREAD();
        
        /**
         * True if has "CUSTOMER_SPREAD" element
         */
        boolean isSetCUSTOMERSPREAD();
        
        /**
         * Sets the "CUSTOMER_SPREAD" element
         */
        void setCUSTOMERSPREAD(java.lang.String customerspread);
        
        /**
         * Sets (as xml) the "CUSTOMER_SPREAD" element
         */
        void xsetCUSTOMERSPREAD(org.apache.xmlbeans.XmlString customerspread);
        
        /**
         * Unsets the "CUSTOMER_SPREAD" element
         */
        void unsetCUSTOMERSPREAD();
        
        /**
         * Gets the "CUSTOMER_RATE" element
         */
        java.lang.String getCUSTOMERRATE();
        
        /**
         * Gets (as xml) the "CUSTOMER_RATE" element
         */
        org.apache.xmlbeans.XmlString xgetCUSTOMERRATE();
        
        /**
         * True if has "CUSTOMER_RATE" element
         */
        boolean isSetCUSTOMERRATE();
        
        /**
         * Sets the "CUSTOMER_RATE" element
         */
        void setCUSTOMERRATE(java.lang.String customerrate);
        
        /**
         * Sets (as xml) the "CUSTOMER_RATE" element
         */
        void xsetCUSTOMERRATE(org.apache.xmlbeans.XmlString customerrate);
        
        /**
         * Unsets the "CUSTOMER_RATE" element
         */
        void unsetCUSTOMERRATE();
        
        /**
         * Gets the "FREE_MARKT_CODE" element
         */
        java.lang.String getFREEMARKTCODE();
        
        /**
         * Gets (as xml) the "FREE_MARKT_CODE" element
         */
        org.apache.xmlbeans.XmlString xgetFREEMARKTCODE();
        
        /**
         * True if has "FREE_MARKT_CODE" element
         */
        boolean isSetFREEMARKTCODE();
        
        /**
         * Sets the "FREE_MARKT_CODE" element
         */
        void setFREEMARKTCODE(java.lang.String freemarktcode);
        
        /**
         * Sets (as xml) the "FREE_MARKT_CODE" element
         */
        void xsetFREEMARKTCODE(org.apache.xmlbeans.XmlString freemarktcode);
        
        /**
         * Unsets the "FREE_MARKT_CODE" element
         */
        void unsetFREEMARKTCODE();
        
        /**
         * Gets the "FT_NARRATIVE" element
         */
        java.lang.String getFTNARRATIVE();
        
        /**
         * Gets (as xml) the "FT_NARRATIVE" element
         */
        org.apache.xmlbeans.XmlString xgetFTNARRATIVE();
        
        /**
         * True if has "FT_NARRATIVE" element
         */
        boolean isSetFTNARRATIVE();
        
        /**
         * Sets the "FT_NARRATIVE" element
         */
        void setFTNARRATIVE(java.lang.String ftnarrative);
        
        /**
         * Sets (as xml) the "FT_NARRATIVE" element
         */
        void xsetFTNARRATIVE(org.apache.xmlbeans.XmlString ftnarrative);
        
        /**
         * Unsets the "FT_NARRATIVE" element
         */
        void unsetFTNARRATIVE();
        
        /**
         * Gets the "INTERMED_BANK_ACCT" element
         */
        java.lang.String getINTERMEDBANKACCT();
        
        /**
         * Gets (as xml) the "INTERMED_BANK_ACCT" element
         */
        org.apache.xmlbeans.XmlString xgetINTERMEDBANKACCT();
        
        /**
         * True if has "INTERMED_BANK_ACCT" element
         */
        boolean isSetINTERMEDBANKACCT();
        
        /**
         * Sets the "INTERMED_BANK_ACCT" element
         */
        void setINTERMEDBANKACCT(java.lang.String intermedbankacct);
        
        /**
         * Sets (as xml) the "INTERMED_BANK_ACCT" element
         */
        void xsetINTERMEDBANKACCT(org.apache.xmlbeans.XmlString intermedbankacct);
        
        /**
         * Unsets the "INTERMED_BANK_ACCT" element
         */
        void unsetINTERMEDBANKACCT();
        
        /**
         * Gets the "INTERMED_BANK" element
         */
        java.lang.String getINTERMEDBANK();
        
        /**
         * Gets (as xml) the "INTERMED_BANK" element
         */
        org.apache.xmlbeans.XmlString xgetINTERMEDBANK();
        
        /**
         * True if has "INTERMED_BANK" element
         */
        boolean isSetINTERMEDBANK();
        
        /**
         * Sets the "INTERMED_BANK" element
         */
        void setINTERMEDBANK(java.lang.String intermedbank);
        
        /**
         * Sets (as xml) the "INTERMED_BANK" element
         */
        void xsetINTERMEDBANK(org.apache.xmlbeans.XmlString intermedbank);
        
        /**
         * Unsets the "INTERMED_BANK" element
         */
        void unsetINTERMEDBANK();
        
        /**
         * Gets the "ACCT_WITH_BANK_ACC" element
         */
        java.lang.String getACCTWITHBANKACC();
        
        /**
         * Gets (as xml) the "ACCT_WITH_BANK_ACC" element
         */
        org.apache.xmlbeans.XmlString xgetACCTWITHBANKACC();
        
        /**
         * True if has "ACCT_WITH_BANK_ACC" element
         */
        boolean isSetACCTWITHBANKACC();
        
        /**
         * Sets the "ACCT_WITH_BANK_ACC" element
         */
        void setACCTWITHBANKACC(java.lang.String acctwithbankacc);
        
        /**
         * Sets (as xml) the "ACCT_WITH_BANK_ACC" element
         */
        void xsetACCTWITHBANKACC(org.apache.xmlbeans.XmlString acctwithbankacc);
        
        /**
         * Unsets the "ACCT_WITH_BANK_ACC" element
         */
        void unsetACCTWITHBANKACC();
        
        /**
         * Gets the "ACCT_WITH_BANK" element
         */
        java.lang.String getACCTWITHBANK();
        
        /**
         * Gets (as xml) the "ACCT_WITH_BANK" element
         */
        org.apache.xmlbeans.XmlString xgetACCTWITHBANK();
        
        /**
         * True if has "ACCT_WITH_BANK" element
         */
        boolean isSetACCTWITHBANK();
        
        /**
         * Sets the "ACCT_WITH_BANK" element
         */
        void setACCTWITHBANK(java.lang.String acctwithbank);
        
        /**
         * Sets (as xml) the "ACCT_WITH_BANK" element
         */
        void xsetACCTWITHBANK(org.apache.xmlbeans.XmlString acctwithbank);
        
        /**
         * Unsets the "ACCT_WITH_BANK" element
         */
        void unsetACCTWITHBANK();
        
        /**
         * Gets the "PAYMENT_DETAILS" element
         */
        java.lang.String getPAYMENTDETAILS();
        
        /**
         * Gets (as xml) the "PAYMENT_DETAILS" element
         */
        org.apache.xmlbeans.XmlString xgetPAYMENTDETAILS();
        
        /**
         * True if has "PAYMENT_DETAILS" element
         */
        boolean isSetPAYMENTDETAILS();
        
        /**
         * Sets the "PAYMENT_DETAILS" element
         */
        void setPAYMENTDETAILS(java.lang.String paymentdetails);
        
        /**
         * Sets (as xml) the "PAYMENT_DETAILS" element
         */
        void xsetPAYMENTDETAILS(org.apache.xmlbeans.XmlString paymentdetails);
        
        /**
         * Unsets the "PAYMENT_DETAILS" element
         */
        void unsetPAYMENTDETAILS();
        
        /**
         * Gets the "BK_TO_BK_OUT" element
         */
        java.lang.String getBKTOBKOUT();
        
        /**
         * Gets (as xml) the "BK_TO_BK_OUT" element
         */
        org.apache.xmlbeans.XmlString xgetBKTOBKOUT();
        
        /**
         * True if has "BK_TO_BK_OUT" element
         */
        boolean isSetBKTOBKOUT();
        
        /**
         * Sets the "BK_TO_BK_OUT" element
         */
        void setBKTOBKOUT(java.lang.String bktobkout);
        
        /**
         * Sets (as xml) the "BK_TO_BK_OUT" element
         */
        void xsetBKTOBKOUT(org.apache.xmlbeans.XmlString bktobkout);
        
        /**
         * Unsets the "BK_TO_BK_OUT" element
         */
        void unsetBKTOBKOUT();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer newInstance() {
              return (org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.OtAmendfundTransferDocument newInstance() {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.OtAmendfundTransferDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.OtAmendfundTransferDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.OtAmendfundTransferDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.OtAmendfundTransferDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.OtAmendfundTransferDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.OtAmendfundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
