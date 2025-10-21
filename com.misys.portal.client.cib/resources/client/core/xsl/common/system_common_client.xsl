<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
XSLT templates that are common to all system pages (profile,user, bank, company etc).

Copyright (c) 2000-2008 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      12/03/08
author:    Cormac Flynn
email:     cormac.flynn@misys.com
##########################################################
-->
<xsl:stylesheet 
    version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
    xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
    xmlns:securityCheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
    xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
    exclude-result-prefixes="localization security securityCheck">
    
   
 <xsl:strip-space elements="*"/>

 <!-- Empty global params -->
 <xsl:param name="lowercase-product-code"/>
 <xsl:param name="realform-action"/>
 <xsl:param name="product-code"/>
 <xsl:param name="rundata"/>
 <xsl:param name="mode"/>
 <xsl:param name="hideMasterViewLink" />
 <xsl:param name="dojo-mode"><xsl:value-of select="securityCheck:getDojoMode()" /></xsl:param>
 <xsl:param name="companyCaseSensitive">false</xsl:param>
 <xsl:param name="redirect"/>
 <xsl:param name="queryString"/>
 <xsl:param name="nextscreen"/>
 <xsl:param name="isCounterparty">false</xsl:param>

 <!--                                                  -->
 <!-- Common templates for system forms .              -->
 <!--                                                  -->

<!-- Dropdown list to select psml templates for a company -->
<xsl:template name="psml-template-field-customize">
	<xsl:call-template name="hidden-field">
		<xsl:with-param name="label">XSL_JURISDICTION_PSML_TEMPLATE</xsl:with-param>
		<xsl:with-param name="name">psml_template</xsl:with-param>
<!-- FA Start -->
		<xsl:with-param name="value">template_silver</xsl:with-param>
<!-- FA End -->										
		
	</xsl:call-template>

</xsl:template>

</xsl:stylesheet>
