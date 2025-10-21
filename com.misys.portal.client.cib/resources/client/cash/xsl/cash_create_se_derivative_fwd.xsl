<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for the details of

 Fund Transfer (FT) Form, Customer Side.

Copyright (c) 2000-2011 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      10/02/12
author:    Raja Rao
##########################################################
-->

<xsl:stylesheet 
  version="1.0" 
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
  exclude-result-prefixes="localization">
	     
	
 <!-- Secure Email  - Edit DERIVATIVE Forward Start -->
  <xsl:template name="fx-derivative-fwd-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='edit'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		</xsl:if>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_FORWARD_DEALS</xsl:with-param>
			<xsl:with-param name="content"> 				
				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_FWD_CREDIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">fwd_credit</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_FWD_DEBIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">fwd_debit</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				<!-- Value Date -->					
				<xsl:call-template name="business-date-field">
									<xsl:with-param name="label">XSL_VALUE_DATE_FWD_LABEL</xsl:with-param>
									<xsl:with-param name="name">fwd_value_date</xsl:with-param>
									<xsl:with-param name="size">10</xsl:with-param>
									<xsl:with-param name="maxsize">10</xsl:with-param>
									<xsl:with-param name="required">Y</xsl:with-param>
									<xsl:with-param name="fieldsize">small</xsl:with-param>
				</xsl:call-template>
				<!-- RATE -->									
				  <xsl:call-template name="input-field-customize">
					<xsl:with-param name="label">XSL_RATE_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">rate_fwd_deal</xsl:with-param>
				   	<xsl:with-param name="required">Y</xsl:with-param>
				   	<xsl:with-param name="type">sixdec</xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
				</xsl:call-template>   

				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_fwd_deal</xsl:with-param>
				   	<xsl:with-param name="maxsize">35</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_CONTRACT_FX_NOT_FOR_PAYMENT')"/>
				</xsl:call-template> 
				
			</xsl:with-param>
		</xsl:call-template>
	</div>
  </xsl:template>
  <!-- Secure Email  - EDIT DERIVATIVE Forward End -->

 
 	
	 <!-- Secure Email  - VIEW DERIVATIVE Forward Start -->
  <xsl:template name="fx-derivative-fwd-view-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='view' and sub_product_code='SFWD'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		</xsl:if>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_FORWARD_DEALS</xsl:with-param>
			<xsl:with-param name="content"> 		
			
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_FWD_CREDIT_ACCOUNT_LABEL</xsl:with-param>
				   	<xsl:with-param name="name">fwd_credit</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="fwd_credit_act_name"/></xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_FWD_DEBIT_ACCOUNT_LABEL</xsl:with-param>
				   	<xsl:with-param name="name">fwd_debit</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="fwd_debit_act_name"/></xsl:with-param>
				</xsl:call-template>

				
				<!-- Value Date -->					
				<xsl:call-template name="business-date-field">
				<xsl:with-param name="label">XSL_VALUE_DATE_FWD_LABEL</xsl:with-param>
				<xsl:with-param name="name">fwd_value_date</xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				</xsl:call-template>
				<!-- Value Date End -->									
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_RATE_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">rate_fwd_deal</xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
				</xsl:call-template>   

				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_fwd_deal</xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_CONTRACT_FX_NOT_FOR_PAYMENT')"/>
				</xsl:call-template> 
				
			</xsl:with-param>
		</xsl:call-template>
	</div>
  </xsl:template>
  <!-- Secure Email  - VIEW DERIVATIVE Forward End -->
  
</xsl:stylesheet>
  

