/*
 * An XML document type.
 * Localname: fundTransfer
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.FundTransferDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * A document containing one fundTransfer(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public interface FundTransferDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FundTransferDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("fundtransfer91fcdoctype");
    
    /**
     * Gets the "fundTransfer" element
     */
    org.tempuri.FundTransferDocument.FundTransfer getFundTransfer();
    
    /**
     * Sets the "fundTransfer" element
     */
    void setFundTransfer(org.tempuri.FundTransferDocument.FundTransfer fundTransfer);
    
    /**
     * Appends and returns a new empty "fundTransfer" element
     */
    org.tempuri.FundTransferDocument.FundTransfer addNewFundTransfer();
    
    /**
     * An XML fundTransfer(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public interface FundTransfer extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FundTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("fundtransfer0c10elemtype");
        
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
         * Gets the "TRG_ACC_ID" element
         */
        java.lang.String getTRGACCID();
        
        /**
         * Gets (as xml) the "TRG_ACC_ID" element
         */
        org.apache.xmlbeans.XmlString xgetTRGACCID();
        
        /**
         * True if has "TRG_ACC_ID" element
         */
        boolean isSetTRGACCID();
        
        /**
         * Sets the "TRG_ACC_ID" element
         */
        void setTRGACCID(java.lang.String trgaccid);
        
        /**
         * Sets (as xml) the "TRG_ACC_ID" element
         */
        void xsetTRGACCID(org.apache.xmlbeans.XmlString trgaccid);
        
        /**
         * Unsets the "TRG_ACC_ID" element
         */
        void unsetTRGACCID();
        
        /**
         * Gets the "TRG_CURR" element
         */
        java.lang.String getTRGCURR();
        
        /**
         * Gets (as xml) the "TRG_CURR" element
         */
        org.apache.xmlbeans.XmlString xgetTRGCURR();
        
        /**
         * True if has "TRG_CURR" element
         */
        boolean isSetTRGCURR();
        
        /**
         * Sets the "TRG_CURR" element
         */
        void setTRGCURR(java.lang.String trgcurr);
        
        /**
         * Sets (as xml) the "TRG_CURR" element
         */
        void xsetTRGCURR(org.apache.xmlbeans.XmlString trgcurr);
        
        /**
         * Unsets the "TRG_CURR" element
         */
        void unsetTRGCURR();
        
        /**
         * Gets the "TRG_AMT" element
         */
        java.lang.String getTRGAMT();
        
        /**
         * Gets (as xml) the "TRG_AMT" element
         */
        org.apache.xmlbeans.XmlString xgetTRGAMT();
        
        /**
         * True if has "TRG_AMT" element
         */
        boolean isSetTRGAMT();
        
        /**
         * Sets the "TRG_AMT" element
         */
        void setTRGAMT(java.lang.String trgamt);
        
        /**
         * Sets (as xml) the "TRG_AMT" element
         */
        void xsetTRGAMT(org.apache.xmlbeans.XmlString trgamt);
        
        /**
         * Unsets the "TRG_AMT" element
         */
        void unsetTRGAMT();
        
        /**
         * Gets the "TRG_NARR" element
         */
        java.lang.String getTRGNARR();
        
        /**
         * Gets (as xml) the "TRG_NARR" element
         */
        org.apache.xmlbeans.XmlString xgetTRGNARR();
        
        /**
         * True if has "TRG_NARR" element
         */
        boolean isSetTRGNARR();
        
        /**
         * Sets the "TRG_NARR" element
         */
        void setTRGNARR(java.lang.String trgnarr);
        
        /**
         * Sets (as xml) the "TRG_NARR" element
         */
        void xsetTRGNARR(org.apache.xmlbeans.XmlString trgnarr);
        
        /**
         * Unsets the "TRG_NARR" element
         */
        void unsetTRGNARR();
        
        /**
         * Gets the "UTIL_COMPANY" element
         */
        java.lang.String getUTILCOMPANY();
        
        /**
         * Gets (as xml) the "UTIL_COMPANY" element
         */
        org.apache.xmlbeans.XmlString xgetUTILCOMPANY();
        
        /**
         * True if has "UTIL_COMPANY" element
         */
        boolean isSetUTILCOMPANY();
        
        /**
         * Sets the "UTIL_COMPANY" element
         */
        void setUTILCOMPANY(java.lang.String utilcompany);
        
        /**
         * Sets (as xml) the "UTIL_COMPANY" element
         */
        void xsetUTILCOMPANY(org.apache.xmlbeans.XmlString utilcompany);
        
        /**
         * Unsets the "UTIL_COMPANY" element
         */
        void unsetUTILCOMPANY();
        
        /**
         * Gets the "UTIL_ACC" element
         */
        java.lang.String getUTILACC();
        
        /**
         * Gets (as xml) the "UTIL_ACC" element
         */
        org.apache.xmlbeans.XmlString xgetUTILACC();
        
        /**
         * True if has "UTIL_ACC" element
         */
        boolean isSetUTILACC();
        
        /**
         * Sets the "UTIL_ACC" element
         */
        void setUTILACC(java.lang.String utilacc);
        
        /**
         * Sets (as xml) the "UTIL_ACC" element
         */
        void xsetUTILACC(org.apache.xmlbeans.XmlString utilacc);
        
        /**
         * Unsets the "UTIL_ACC" element
         */
        void unsetUTILACC();
        
        /**
         * Gets the "BILL_REF" element
         */
        java.lang.String getBILLREF();
        
        /**
         * Gets (as xml) the "BILL_REF" element
         */
        org.apache.xmlbeans.XmlString xgetBILLREF();
        
        /**
         * True if has "BILL_REF" element
         */
        boolean isSetBILLREF();
        
        /**
         * Sets the "BILL_REF" element
         */
        void setBILLREF(java.lang.String billref);
        
        /**
         * Sets (as xml) the "BILL_REF" element
         */
        void xsetBILLREF(org.apache.xmlbeans.XmlString billref);
        
        /**
         * Unsets the "BILL_REF" element
         */
        void unsetBILLREF();
        
        /**
         * Gets the "CH_TYPE" element
         */
        java.lang.String getCHTYPE();
        
        /**
         * Gets (as xml) the "CH_TYPE" element
         */
        org.apache.xmlbeans.XmlString xgetCHTYPE();
        
        /**
         * True if has "CH_TYPE" element
         */
        boolean isSetCHTYPE();
        
        /**
         * Sets the "CH_TYPE" element
         */
        void setCHTYPE(java.lang.String chtype);
        
        /**
         * Sets (as xml) the "CH_TYPE" element
         */
        void xsetCHTYPE(org.apache.xmlbeans.XmlString chtype);
        
        /**
         * Unsets the "CH_TYPE" element
         */
        void unsetCHTYPE();
        
        /**
         * Gets the "CH_AMT" element
         */
        java.lang.String getCHAMT();
        
        /**
         * Gets (as xml) the "CH_AMT" element
         */
        org.apache.xmlbeans.XmlString xgetCHAMT();
        
        /**
         * True if has "CH_AMT" element
         */
        boolean isSetCHAMT();
        
        /**
         * Sets the "CH_AMT" element
         */
        void setCHAMT(java.lang.String chamt);
        
        /**
         * Sets (as xml) the "CH_AMT" element
         */
        void xsetCHAMT(org.apache.xmlbeans.XmlString chamt);
        
        /**
         * Unsets the "CH_AMT" element
         */
        void unsetCHAMT();
        
        /**
         * Gets the "CH_FOR" element
         */
        java.lang.String getCHFOR();
        
        /**
         * Gets (as xml) the "CH_FOR" element
         */
        org.apache.xmlbeans.XmlString xgetCHFOR();
        
        /**
         * True if has "CH_FOR" element
         */
        boolean isSetCHFOR();
        
        /**
         * Sets the "CH_FOR" element
         */
        void setCHFOR(java.lang.String chfor);
        
        /**
         * Sets (as xml) the "CH_FOR" element
         */
        void xsetCHFOR(org.apache.xmlbeans.XmlString chfor);
        
        /**
         * Unsets the "CH_FOR" element
         */
        void unsetCHFOR();
        
        /**
         * Gets the "CH_CODE" element
         */
        java.lang.String getCHCODE();
        
        /**
         * Gets (as xml) the "CH_CODE" element
         */
        org.apache.xmlbeans.XmlString xgetCHCODE();
        
        /**
         * True if has "CH_CODE" element
         */
        boolean isSetCHCODE();
        
        /**
         * Sets the "CH_CODE" element
         */
        void setCHCODE(java.lang.String chcode);
        
        /**
         * Sets (as xml) the "CH_CODE" element
         */
        void xsetCHCODE(org.apache.xmlbeans.XmlString chcode);
        
        /**
         * Unsets the "CH_CODE" element
         */
        void unsetCHCODE();
        
        /**
         * Gets the "CH_COMISSION" element
         */
        java.lang.String getCHCOMISSION();
        
        /**
         * Gets (as xml) the "CH_COMISSION" element
         */
        org.apache.xmlbeans.XmlString xgetCHCOMISSION();
        
        /**
         * True if has "CH_COMISSION" element
         */
        boolean isSetCHCOMISSION();
        
        /**
         * Sets the "CH_COMISSION" element
         */
        void setCHCOMISSION(java.lang.String chcomission);
        
        /**
         * Sets (as xml) the "CH_COMISSION" element
         */
        void xsetCHCOMISSION(org.apache.xmlbeans.XmlString chcomission);
        
        /**
         * Unsets the "CH_COMISSION" element
         */
        void unsetCHCOMISSION();
        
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
         * Gets the "FUNCTION_ID" element
         */
        java.lang.String getFUNCTIONID();
        
        /**
         * Gets (as xml) the "FUNCTION_ID" element
         */
        org.apache.xmlbeans.XmlString xgetFUNCTIONID();
        
        /**
         * True if has "FUNCTION_ID" element
         */
        boolean isSetFUNCTIONID();
        
        /**
         * Sets the "FUNCTION_ID" element
         */
        void setFUNCTIONID(java.lang.String functionid);
        
        /**
         * Sets (as xml) the "FUNCTION_ID" element
         */
        void xsetFUNCTIONID(org.apache.xmlbeans.XmlString functionid);
        
        /**
         * Unsets the "FUNCTION_ID" element
         */
        void unsetFUNCTIONID();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static org.tempuri.FundTransferDocument.FundTransfer newInstance() {
              return (org.tempuri.FundTransferDocument.FundTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static org.tempuri.FundTransferDocument.FundTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (org.tempuri.FundTransferDocument.FundTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.FundTransferDocument newInstance() {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.FundTransferDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.FundTransferDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.FundTransferDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.FundTransferDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.FundTransferDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.FundTransferDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.FundTransferDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.FundTransferDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.FundTransferDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.FundTransferDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.FundTransferDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.FundTransferDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.FundTransferDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.FundTransferDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.FundTransferDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.FundTransferDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.FundTransferDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.FundTransferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
