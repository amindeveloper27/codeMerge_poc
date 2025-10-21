<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools"
	xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
	xmlns:fo="http://www.w3.org/1999/XSL/Format" xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">

	<xsl:import href="../../../core/xsl/fo/fo_common.xsl" />
	<xsl:import href="../../../core/xsl/fo/fo_summary.xsl" />

	<xsl:variable name="headerFontSize">
		7
	</xsl:variable>
	<xsl:variable name="blockFontSize">
		7
	</xsl:variable>
	<xsl:variable name="isdynamiclogo">
		<xsl:value-of select="defaultresource:getResource('PDF_LOGO_ISDYNAMIC')" />
	</xsl:variable>

	<xsl:template match="advice_tnx">
		<!-- BODY -->
		<xsl:call-template name="body" />
	</xsl:template>


	<xsl:template name="body">
		<fo:flow flow-name="xsl-region-body" font-size="8.0pt">
			<fo:block id="accountStatement" />
			<fo:block xmlns:colorresource="xalan://com.misys.portal.common.resources.ColorResourceProvider" white-space-collapse="false">
				<fo:table>
					<fo:table-column column-width="100%"/>
					<fo:table-body>
						<xsl:for-each select="advice/row">
							<fo:table-row>
								<fo:table-cell>
									<fo:block>
										<xsl:value-of select="value"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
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
