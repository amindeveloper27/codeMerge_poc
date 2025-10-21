<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Internal Fund Transfer (FT-MF) Form.

Copyright (c) 2000-2012 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      21/11/2012
author:    Satyanarayana Raghupathi
changes: Syed Muhammad Imad  
##########################################################
-->

<!DOCTYPE xsl:stylesheet [ 
	<!ENTITY nbsp "&#160;">
]>

<xsl:stylesheet version="1.0" 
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

	<!-- 
	Global Parameters.
	These are used in the imported XSL, and to set global params in the JS 
	-->
	<xsl:param name="rundata"/>
	<xsl:param name="language">en</xsl:param>
	<xsl:param name="mode">DRAFT</xsl:param>
	<xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
	<xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
	<xsl:param name="product-code">SE</xsl:param> 
	<xsl:param name="main-form-name">fakeform1</xsl:param>
	<xsl:param name="optionmode">edit</xsl:param>
	<xsl:param name="option"></xsl:param>
	 <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/MutualFundScreen</xsl:param>  
	
	<!-- Global Imports. -->
	 <xsl:include href="../../core/xsl/common/trade_common.xsl" /> 
	<xsl:include href="../../cash/xsl/common/ft_common.xsl" />
	<xsl:include href="../../cash/xsl/common/se_common.xsl" />
	
	<xsl:output method="html" version="4.01" indent="no" encoding="UTF-8" omit-xml-declaration="yes" />
	<xsl:template match="/">
	 <xsl:apply-templates select="se_tnx_record"/>
	</xsl:template>
	
	<xsl:template match="se_tnx_record">
		<div>
			<!-- <xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute> -->
			<!-- Form #0 : Main Form -->
			<xsl:call-template name="form-wrapper">
				<xsl:with-param name="content">
					<!-- Disclaimer Notice -->
					<xsl:call-template name="disclaimer" />
					<xsl:call-template name="hidden-fields" />
						<div style=" color: red; margin-left: 130px; font-weight: bold;">
							<xsl:call-template name="simple-disclaimer">
								<xsl:with-param name="label">XSL_SE_MF_REG</xsl:with-param>
							</xsl:call-template>
						</div> 
						</xsl:with-param>
			</xsl:call-template>
			</div>		 
	</xsl:template>
	<xsl:template name="realform">
		<xsl:call-template name="form-wrapper">
		    <xsl:with-param name="name">realform</xsl:with-param>		    
		</xsl:call-template>	
	</xsl:template>	
</xsl:stylesheet>
