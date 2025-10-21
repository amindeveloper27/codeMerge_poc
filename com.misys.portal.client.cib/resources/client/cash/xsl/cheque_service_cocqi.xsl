<xsl:stylesheet
    version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:xmlRender="xalan://com.misys.portal.product.util.XMLProductRender"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
    xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
	xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
	xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
	xmlns:ftProcessing="xalan://com.misys.portal.cash.common.services.FTProcessing"
	xmlns:collabutils="xalan://com.misys.portal.common.tools.CollaborationUtils"
	xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
	exclude-result-prefixes="xmlRender localization ftProcessing securitycheck utils security collabutils defaultresource">
    <!-- Global Parameters. -->
    <!-- These are used in the XSL, and to set global params in the JS -->
    <xsl:param name="language">en</xsl:param>
    <xsl:param name="url"/>
    <xsl:param name="context-path"/>
    <xsl:param name="action"/>
    <xsl:param name="mode"/>
    <xsl:param name="displaymode">view</xsl:param>
    <xsl:param name="collaborationmode">none</xsl:param>
    <xsl:param name="logoutAction"/>
    <xsl:param name="main-form-name">advise</xsl:param>
     
 
    <xsl:include href="../../../core/xsl/common/system_common.xsl" />
     
        <xsl:template match="cheque_tnx">
            <!-- Form #0 : Main Form -->
		  	
            <xsl:call-template name="form-wrapper">
                <xsl:with-param name="name" select="$main-form-name"/>
                <xsl:with-param name="action" select="$url"/>
                <xsl:with-param name="method">post</xsl:with-param>
                <xsl:with-param name="content">

					<div id="ChequeInquiry">
					<table border="1" style="width: 100%;padding: 0;margin: 0;border: 1px solid #eee;">
					<xsl:for-each select="cheques">
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_NO')"/></td>
							<td><xsl:value-of select="cheque_number"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_DATE')"/></td>
							<td><xsl:value-of select="cheque_date"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_INPUT_DATE')"/></td>
							<td><xsl:value-of select="input_date"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_VALUE_DATE')"/></td>
							<td><xsl:value-of select="value_date"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_STATUS')"/></td>
							<td><xsl:value-of select="cheque_status"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ACCOUNT_NO')"/></td>
							<td><xsl:value-of select="account_number"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_CCY')"/></td>
							<td><xsl:value-of select="cheque_currency"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_AMOUNT')"/></td>
							<td><xsl:value-of select="cheque_amount"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_CUSTOMER_NO')"/></td>
							<td><xsl:value-of select="customer_number"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_REFERENCE_NO')"/></td>
							<td><xsl:value-of select="reference_number"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_MATURITY_DATE')"/></td>
							<td><xsl:value-of select="maturity_date"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_IMMEDIAT')"/></td>
							<td><xsl:value-of select="immediate"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_RETURN_FLAG')"/></td>
							<td><xsl:value-of select="return_flag"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_RETURN_REASON')"/></td>
							<td><xsl:value-of select="return_reason"/></td>
						</tr>
						<!-- New Fields FK Start -->
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BRANCH_CODE')"/></td>
							<td><xsl:value-of select="branchCode"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BRANCH_NAME')"/></td>
							<td><xsl:value-of select="branchName"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CUST_NAME')"/></td>
							<td><xsl:value-of select="custName"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_AMT')"/></td>
							<td><xsl:value-of select="chqAmt"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_BANK')"/></td>
							<td><xsl:value-of select="draweeBank"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_BANK_NAME')"/></td>
							<td><xsl:value-of select="draweeBankName"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_BANK_CODE')"/></td>
							<td><xsl:value-of select="draweeCodeNo"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_NAME_CODE')"/></td>
							<td><xsl:value-of select="draweeCodeName"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_TENOR')"/></td>
							<td><xsl:value-of select="chqTenor"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_TENOR_MATURITY')"/></td>
							<td><xsl:value-of select="chqTenorMat"/></td>
						</tr>
						
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_TNX_NO')"/></td>
							<td><xsl:value-of select="tnxNumber"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ENTRY_BRCH')"/></td>
							<td><xsl:value-of select="entryBranch"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BATCH_NUM')"/></td>
							<td><xsl:value-of select="batchNumber"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BATCH_DATE')"/></td>
							<td><xsl:value-of select="batchDate"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_PROD_TYPE')"/></td>
							<td><xsl:value-of select="prodType"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_COLL_TYPE')"/></td>
							<td><xsl:value-of select="collType"/></td>
						</tr>
						
						
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CONT_ACCT')"/></td>
							<td><xsl:value-of select="conAcct"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ACCT_CCY')"/></td>
							<td><xsl:value-of select="acctCcy"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_PRESENT_BANK')"/></td>
							<td><xsl:value-of select="presentBank"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_PRESENT_NAME')"/></td>
							<td><xsl:value-of select="presentName"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CASH')"/></td>
							<td><xsl:value-of select="chqCash"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_REMARK1')"/></td>
							<td><xsl:value-of select="chqRemark1"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ENTRY_SRC')"/></td>
							<td><xsl:value-of select="entrySrc"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAWEE_ACCT')"/></td>
							<td><xsl:value-of select="draweeAcct"/></td>
						</tr>
						
						
						
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_WITHDRAWN')"/></td>
							<td><xsl:value-of select="withDrawn"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_EXCHG_RATE')"/></td>
							<td><xsl:value-of select="exchgRate"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_EXMD')"/></td>
							<td><xsl:value-of select="chqEXMD"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_SETTLE_TYPE')"/></td>
							<td><xsl:value-of select="settleType"/></td>
						</tr>
						<tr>
							<td style="font-weight: bold;"><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_SETTLE_DISC')"/></td>
							<td><xsl:value-of select="settleDesc"/></td>
							<td><xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_REMARK2')"/></td>
							<td><xsl:value-of select="chqRemark2"/></td>
						</tr>
						<!-- New Fields FK End -->
					</xsl:for-each>
					</table>
					</div>

                </xsl:with-param>
            </xsl:call-template>
    </xsl:template>
   
</xsl:stylesheet>