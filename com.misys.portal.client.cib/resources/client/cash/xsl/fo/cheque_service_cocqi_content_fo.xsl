<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools"
	xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
	xmlns:fo="http://www.w3.org/1999/XSL/Format" xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">

	<xsl:import href="../../../../core/xsl/fo/fo_common.xsl" />
	<xsl:import href="../../../../core/xsl/fo/fo_summary.xsl" />

	<xsl:variable name="headerFontSize">
		7
	</xsl:variable>
	<xsl:variable name="blockFontSize">
		7
	</xsl:variable>
	<xsl:variable name="isdynamiclogo">
		<xsl:value-of select="defaultresource:getResource('PDF_LOGO_ISDYNAMIC')" />
	</xsl:variable>

	<xsl:template match="cheque_tnx">
		<!-- BODY -->
		<xsl:call-template name="body" />
	</xsl:template>


	<xsl:template name="body">
		<fo:flow flow-name="xsl-region-body" font-size="8.0pt">
			<fo:block id="accountStatement" />
			<fo:block xmlns:colorresource="xalan://com.misys.portal.common.resources.ColorResourceProvider" white-space-collapse="false">
				<fo:table width="{$pdfTableWidth}" font-family="{$pdfFontData}" table-layout="fixed">
					<fo:table-column column-width="25%"/>
					<fo:table-column column-width="25%"/>
					<fo:table-column column-width="25%"/>
					<fo:table-column column-width="25%"/>
					<fo:table-body>
						<xsl:for-each select="cheques">
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_NO')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="cheque_number"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_DATE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="cheque_date"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_INPUT_DATE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="input_date"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_VALUE_DATE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="value_date"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_STATUS')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="cheque_status"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ACCOUNT_NO')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="account_number"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_CCY')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="cheque_currency"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_AMOUNT')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="cheque_amount"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_CUSTOMER_NO')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="customer_number"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CHEQUE_REFERENCE_NO')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="reference_number"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_MATURITY_DATE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="maturity_date"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_IMMEDIAT')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="immediate"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_RETURN_FLAG')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="return_flag"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_RETURN_REASON')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="return_reason"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BRANCH_CODE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="branchCode"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BRANCH_NAME')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="branchName"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<!-- start -->
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CUST_NAME')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="custName"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_AMT')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="chqAmt"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_BANK')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="draweeBank"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_BANK_NAME')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="draweeBankName"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_BANK_CODE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="draweeCodeNo"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAW_NAME_CODE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="draweeCodeName"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_TENOR')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="chqTenor"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_TENOR_MATURITY')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="chqTenorMat"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_TNX_NO')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="tnxNumber"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ENTRY_BRCH')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="entryBranch"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BATCH_NUM')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="batchNumber"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_BATCH_DATE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="batchDate"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_PROD_TYPE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="prodType"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_COLL_TYPE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="collType"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CONT_ACCT')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="conAcct"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ACCT_CCY')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="acctCcy"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_PRESENT_BANK')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="presentBank"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_PRESENT_NAME')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="presentName"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_CASH')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="chqCash"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_REMARK1')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="chqRemark1"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_ENTRY_SRC')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="entrySrc"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_DRAWEE_ACCT')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="draweeAcct"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							
							
							
							
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_WITHDRAWN')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="withDrawn"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_EXCHG_RATE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="exchgRate"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_EXMD')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="chqEXMD"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_SETTLE_TYPE')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="settleType"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_SETTLE_DISC')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="settleDesc"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="localization:getGTPString($language, 'XSL_CHQ_REMARK2')"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block>
										<xsl:value-of select="chqRemark2"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
							<!-- end -->
						</xsl:for-each>
					</fo:table-body>
				</fo:table>
			</fo:block>
			<xsl:element name="fo:block">
				<xsl:attribute name="font-size">1pt</xsl:attribute>
				<xsl:attribute name="id">
	                   <xsl:value-of select="concat('LastPage_',../@section)"/>
	               </xsl:attribute>
			</xsl:element>	
		</fo:flow>
	</xsl:template>
  <xsl:template name="footer">
    <fo:static-content flow-name="xsl-region-after">
			<fo:block font-family="{$pdfFont}" font-size="8.0pt" keep-together="always">
				<!-- Page number -->
				<fo:block color="#7692B7" font-weight="bold" text-align="start">
					<fo:page-number/> /
					<fo:page-number-citation>
						<xsl:attribute name="ref-id">
                                        <xsl:value-of select="concat('LastPage_',../@section)"/>
                                        </xsl:attribute>
					</fo:page-number-citation>
				</fo:block>
				<fo:block text-align="start" color="#7692B7">
					<xsl:attribute name="end-indent"><xsl:value-of select="number($pdfMargin)" />pt</xsl:attribute>
					<xsl:value-of
						select="convertTools:internalDateToStringDate($systemDate,$language)" />
				</fo:block>
			</fo:block>
		</fo:static-content>
  </xsl:template>
</xsl:stylesheet>
