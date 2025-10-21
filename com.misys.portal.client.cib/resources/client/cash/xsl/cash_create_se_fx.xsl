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
	     
	
<!-- Secure Email  - SPOT Start -->
  <xsl:template name="fx-spot-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='edit'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		</xsl:if>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_REQUEST_FOR_QUOTE_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
			
 
						
						
						
						
						
						
				<!-- Value Date -->					
							<xsl:call-template name="business-date-field">
									<xsl:with-param name="label">DATERANGE_LABEL2</xsl:with-param>
									<xsl:with-param name="name">val_date</xsl:with-param>
									<xsl:with-param name="size">10</xsl:with-param>
									<xsl:with-param name="maxsize">10</xsl:with-param>
									<xsl:with-param name="required">Y</xsl:with-param>
									<xsl:with-param name="fieldsize">small</xsl:with-param>
				</xsl:call-template>
				<!-- Value Date End -->	
												
				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_SPOT_DEBIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">cus_debitacc</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>

				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_SPOT_CREDIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">sefi_credit_account</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				  <xsl:call-template name="input-field-customize">
					<xsl:with-param name="label">XSL_RATE_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">rate_sefi</xsl:with-param>
				   	<xsl:with-param name="required">Y</xsl:with-param>
				   	<xsl:with-param name="type">sixdec</xsl:with-param>
				   	<xsl:with-param name="maxsize">34</xsl:with-param>
				   
				   
				</xsl:call-template>
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_sefi</xsl:with-param>
				   	<xsl:with-param name="maxsize">35</xsl:with-param>
				</xsl:call-template>   
				
				
				
			</xsl:with-param>
		</xsl:call-template>
	</div>
  </xsl:template>
  <!-- Secure Email  - SPOT End -->
  
    <!-- Secure Email  - SPOT View Start -->
  <xsl:template name="fx-spot-view-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='view' and sub_product_code='SSPOT'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_REQUEST_FOR_QUOTE_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
			
			
			
				<!-- Value Date -->					
				<xsl:call-template name="business-date-field">
					<xsl:with-param name="label">DATERANGE_LABEL2</xsl:with-param>
					<xsl:with-param name="name">val_date</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="val_date"/></xsl:with-param>
				</xsl:call-template>
				<!-- Value Date End -->									
				<xsl:call-template name="user-account-field">
				  	<xsl:with-param name="label">XSL_SPOT_DEBIT_ACCOUNT_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">cus_debitacc_act_name</xsl:with-param>
				    <xsl:with-param name="value"><xsl:value-of select="cus_debitacc_act_name"/></xsl:with-param>
				  </xsl:call-template>

				<xsl:call-template name="user-account-field">
				  	<xsl:with-param name="label">XSL_SPOT_CREDIT_ACCOUNT_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">sefi_credit_account_act_name</xsl:with-param>
				    <xsl:with-param name="value"><xsl:value-of select="sefi_credit_account_act_name"/></xsl:with-param>
				  </xsl:call-template>


										
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_sefi</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="dealer_name_sefi"/></xsl:with-param>
				</xsl:call-template>
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_RATE_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">rate_sefi</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="rate_sefi"/></xsl:with-param>
				</xsl:call-template>   
			</xsl:with-param>
		</xsl:call-template>
		</xsl:if>
	</div>
  </xsl:template>
  <!-- Secure Email  - SPOT Edit End -->
 
	
	
	
  
</xsl:stylesheet>
  

