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
	     
	
 <!-- Secure Email  - DERIVATIVE SWAP Start -->
  <xsl:template name="fx-derivative-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='edit'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		</xsl:if>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_SWAP_DEALS</xsl:with-param>
			<xsl:with-param name="content"> 				
				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_SWAP_DEBIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">swap_debit_account</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">counterparty_cur_code</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">cust_payment_cur_code</xsl:with-param>
					<xsl:with-param name="value">USD</xsl:with-param>
				</xsl:call-template>

				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_SWAP_CREDIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">swap_credit_account</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				<!-- Value Date -->					
				<xsl:call-template name="business-date-field">
									<xsl:with-param name="label">XSL_VALUE_DATE_FX_LABEL</xsl:with-param>
									<xsl:with-param name="name">value_date_swap_near</xsl:with-param>
									<xsl:with-param name="size">10</xsl:with-param>
									<xsl:with-param name="maxsize">10</xsl:with-param>
									<xsl:with-param name="required">Y</xsl:with-param>
									<xsl:with-param name="fieldsize">small</xsl:with-param>
				</xsl:call-template>
				<!-- Value Date End -->									
				  <xsl:call-template name="input-field-customize">
					<xsl:with-param name="label">XSL_RATE_SEFI_NEAR</xsl:with-param>
				   	<xsl:with-param name="name">rate_swap_near</xsl:with-param>
				   	<xsl:with-param name="maxsize">34</xsl:with-param>
				   	<xsl:with-param name="type">sixdec</xsl:with-param>
				   	<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>   

					<xsl:call-template name="user-account-field">
						<xsl:with-param name="label">XSL_SWAP_CREDIT_ACCOUNT_FAR_LABEL</xsl:with-param>
						<xsl:with-param name="name">swap_credit_account_far</xsl:with-param>
						<xsl:with-param name="entity-field">entity</xsl:with-param>
						<xsl:with-param name="show-product-types">N</xsl:with-param>
						<xsl:with-param name="product_types">FT:INT</xsl:with-param>
						<xsl:with-param name="product-types-required">Y</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param>						    
					</xsl:call-template>
				  
				  <xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_SWAP_DEBIT_ACCOUNT_FAR_LABEL</xsl:with-param>
					<xsl:with-param name="name">swap_debit_account_far</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				<xsl:call-template name="business-date-field">
									<xsl:with-param name="label">XSL_SWAP_VALUE_FAR_LABEL</xsl:with-param>
									<xsl:with-param name="name">value_date_swap_far</xsl:with-param>
									<xsl:with-param name="size">10</xsl:with-param>
									<xsl:with-param name="maxsize">10</xsl:with-param>
									<xsl:with-param name="required">Y</xsl:with-param>
									<xsl:with-param name="fieldsize">small</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="input-field-customize">
					<xsl:with-param name="label">XSL_SWAP_RATE_FAR_LABEL</xsl:with-param>
				   	<xsl:with-param name="name">rate_swap_far</xsl:with-param>
				   	<xsl:with-param name="type">sixdec</xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
				</xsl:call-template>
										
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_swap</xsl:with-param>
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
  <!-- Secure Email  - EDIT DERIVATIVE SWAP End -->
 
	
	
	
<!-- Secure Email  - VIEW  DERIVATIVE SWAP Start -->
  <xsl:template name="fx-derivative-view-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='view' and sub_product_code='SSWAP'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		</xsl:if>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_SWAP_DEALS</xsl:with-param>
			<xsl:with-param name="content"> 				
				<xsl:call-template name="user-account-field">
				  	<xsl:with-param name="label">XSL_SWAP_DEBIT_ACCOUNT_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_debit_account_act_name</xsl:with-param>
				    <xsl:with-param name="value"><xsl:value-of select="swap_debit_account_act_name"/></xsl:with-param>
				  </xsl:call-template>


				<xsl:call-template name="user-account-field">
				  	<xsl:with-param name="label">XSL_SWAP_CREDIT_ACCOUNT_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_credit_account_act_name</xsl:with-param>
				    <xsl:with-param name="value"><xsl:value-of select="swap_credit_account_act_name"/></xsl:with-param>
				</xsl:call-template>
				
				
				<!-- Value Date -->					
				<xsl:call-template name="business-date-field">
					<xsl:with-param name="label">XSL_VALUE_DATE_FX_LABEL</xsl:with-param>
					<xsl:with-param name="name">value_date_swap_near</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="value_date_swap_near"/></xsl:with-param>
				</xsl:call-template>
				<!-- Value Date End -->									
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_RATE_SEFI_NEAR</xsl:with-param>
				   	<xsl:with-param name="name">rate_swap_near</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="rate_swap_near"/></xsl:with-param>				   					   	
				</xsl:call-template>   

				<xsl:call-template name="user-account-field">
				  	<xsl:with-param name="label">XSL_SWAP_CREDIT_ACCOUNT_FAR_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_credit_account_far_act_name</xsl:with-param>				 
				  	<xsl:with-param name="value"><xsl:value-of select="swap_credit_account_far_act_name"/></xsl:with-param>   
				  </xsl:call-template>
				  
				  <xsl:call-template name="user-account-field">
				  	<xsl:with-param name="label">XSL_SWAP_DEBIT_ACCOUNT_FAR_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_debit_account_far_act_name</xsl:with-param>
				  	<xsl:with-param name="value"><xsl:value-of select="swap_debit_account_far_act_name"/></xsl:with-param>				   
				  </xsl:call-template>
				  
				<xsl:call-template name="business-date-field">
					<xsl:with-param name="label">XSL_SWAP_VALUE_FAR_LABEL</xsl:with-param>
					<xsl:with-param name="name">value_date_swap_far</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="value_date_swap_far"/></xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_SWAP_RATE_FAR_LABEL</xsl:with-param>
				   	<xsl:with-param name="name">rate_swap_far</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="rate_swap_far"/></xsl:with-param>
				</xsl:call-template>
										
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_swap</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="dealer_name_swap"/></xsl:with-param>
				</xsl:call-template>				
			</xsl:with-param>
		</xsl:call-template>
	</div>
  </xsl:template>
  <!-- Secure Email  - DERIVATIVE SWAP End -->
 	
	
	
  
</xsl:stylesheet>
  

