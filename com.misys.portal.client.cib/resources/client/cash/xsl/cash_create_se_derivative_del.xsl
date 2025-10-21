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
	     
	
 <!-- Secure Email  - EDIT DERIVATIVE Deliverable Options Start -->
  <xsl:template name="fx-derivative-del-opt-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='edit'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		</xsl:if>
		
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_DEL_OPT_DEALS</xsl:with-param>
			<xsl:with-param name="content"> 				
			
			<xsl:call-template name="input-field-customize">
					<xsl:with-param name="label">XSL_DEL_OPT_STRIKE_RATE</xsl:with-param>
				   	<xsl:with-param name="name">del_opt_strike_rate</xsl:with-param>
				   	<xsl:with-param name="required">Y</xsl:with-param>
				   	<xsl:with-param name="type">sixdec</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="del_opt_strike_rate"/></xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
			</xsl:call-template>
			
			<!-- <xsl:call-template name="currency-field">
		     <xsl:with-param name="fieldsize">large</xsl:with-param>
		     <xsl:with-param name="product-code">se</xsl:with-param>
		     <xsl:with-param name="show-currency">Y</xsl:with-param>
		     <xsl:with-param name="show-button">Y</xsl:with-param>
		     <xsl:with-param name="value"><xsl:value-of select="put_ccy"/></xsl:with-param>
		     <xsl:with-param name="show-amt">N</xsl:with-param>
		     <xsl:with-param name="override-amt-name">put_ccy</xsl:with-param>
		      <xsl:with-param name="label">PUT_CURRENCY</xsl:with-param>
		     <xsl:with-param name="required">N</xsl:with-param>
		     <xsl:with-param name="name">put_ccy_currr</xsl:with-param>
		     <xsl:with-param name="maxsize">3</xsl:with-param>
	     </xsl:call-template> -->


			<xsl:call-template name="amt-details-custom_currency_only">
             <xsl:with-param name="prefix">put_ccy_currr</xsl:with-param>
             <xsl:with-param name="name">put_ccy_currr</xsl:with-param>
             <xsl:with-param name="label">PUT_CURRENCY</xsl:with-param>
             <xsl:with-param name="required">N</xsl:with-param>
                </xsl:call-template>

<!-- 
					<xsl:call-template name="amt-details-custom_cur">
                      <xsl:with-param name="prefix">put_ccy_currr</xsl:with-param>
                      <xsl:with-param name="name">put_ccy_currr</xsl:with-param>
                      <xsl:with-param name="label">PUT_CURRENCY</xsl:with-param>
                      <xsl:with-param name="required">N</xsl:with-param>
                   </xsl:call-template> -->
                      
                         
					<xsl:call-template name="amt-details-custom_currency_only">
                      <xsl:with-param name="prefix">call_ccy</xsl:with-param>
                      <xsl:with-param name="name">call_ccy</xsl:with-param>
                      <xsl:with-param name="label">CALL_CURRENCY</xsl:with-param>
                      <xsl:with-param name="required">N</xsl:with-param>
                   </xsl:call-template>
			
			
			
			
			
			 <!-- <xsl:call-template name="currency-field">
		     <xsl:with-param name="fieldsize">large</xsl:with-param>
		     <xsl:with-param name="product-code">se</xsl:with-param>
		     <xsl:with-param name="show-currency">Y</xsl:with-param>
		     <xsl:with-param name="show-button">Y</xsl:with-param>
		     <xsl:with-param name="value"><xsl:value-of select="call_ccy"/></xsl:with-param>
		     <xsl:with-param name="show-amt">N</xsl:with-param>
		     <xsl:with-param name="override-amt-name">call_ccy</xsl:with-param>
		      <xsl:with-param name="label">CALL_CURRENCY</xsl:with-param>
		     <xsl:with-param name="required">N</xsl:with-param>
		     <xsl:with-param name="name">call_ccy</xsl:with-param>
		     <xsl:with-param name="maxsize">3</xsl:with-param>
	     </xsl:call-template> -->
			
			
			
			<!-- 
			<xsl:call-template name="currency-field">
		     <xsl:with-param name="fieldsize">large</xsl:with-param>
		     <xsl:with-param name="prefix">put_ccy</xsl:with-param>
		     <xsl:with-param name="show-currency">Y</xsl:with-param>
		     <xsl:with-param name="show-button">Y</xsl:with-param>
		     <xsl:with-param name="id">put_ccy</xsl:with-param>
		     <xsl:with-param name="value"><xsl:value-of select="put_ccy"/></xsl:with-param>
		     <xsl:with-param name="show-amt">N</xsl:with-param>
		     <xsl:with-param name="required">N</xsl:with-param>
		     <xsl:with-param name="name">put_ccy</xsl:with-param>
		     <xsl:with-param name="maxsize">3</xsl:with-param>
	     </xsl:call-template>
	     
	     <xsl:call-template name="currency-field">
		     <xsl:with-param name="fieldsize">large</xsl:with-param>
		     <xsl:with-param name="prefix">call_ccy</xsl:with-param>
		     <xsl:with-param name="id">call_ccy</xsl:with-param>
		     <xsl:with-param name="show-currency">Y</xsl:with-param>
		     <xsl:with-param name="show-button">Y</xsl:with-param>
		     <xsl:with-param name="value"><xsl:value-of select="call_ccy"/></xsl:with-param>
		     <xsl:with-param name="show-amt">N</xsl:with-param>		     
		      <xsl:with-param name="label">CALL_CURRENCY</xsl:with-param>
		     <xsl:with-param name="required">N</xsl:with-param>
		     <xsl:with-param name="name">call_ccy</xsl:with-param>
		     <xsl:with-param name="maxsize">3</xsl:with-param>
	     </xsl:call-template>
			 -->

			<!-- Expiry Date Start-->					
			<xsl:call-template name="business-date-field">
			<xsl:with-param name="label">XSL_EXPIRY_DEL_OPT</xsl:with-param>
			<xsl:with-param name="name">del_opt_exp_date</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="del_opt_exp_date"/></xsl:with-param>
			<xsl:with-param name="size">10</xsl:with-param>
			<xsl:with-param name="maxsize">10</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="fieldsize">small</xsl:with-param>
			</xsl:call-template>
			<!-- Expiry Date End -->
			<!-- Value Date Start-->					
			<xsl:call-template name="business-date-field">
			<xsl:with-param name="label">XSL_PREMIUM_DEL_OPT</xsl:with-param>
			<xsl:with-param name="name">del_opt_pre_date</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="del_opt_pre_date"/></xsl:with-param>
			<xsl:with-param name="size">10</xsl:with-param>
			<xsl:with-param name="maxsize">10</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="fieldsize">small</xsl:with-param>
			</xsl:call-template>
			<!-- Value Date End -->
			
			<!-- SOLD / BOUGHT -->
			<xsl:call-template name="select-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option"/></xsl:with-param>
		      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
		      	<xsl:with-param name="required">Y</xsl:with-param>
		      	<xsl:with-param name="options">			
					<option>
			     		<xsl:attribute name="value">SOLD</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_SOLD')"/> 
			     	</option>
			     	<option>
			     		<xsl:attribute name="value">BOUGHT</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_BOUGHT')"/> 
			     	</option>
					
				</xsl:with-param>
			</xsl:call-template>
			
		
			<!-- Premium Amount -->
			<xsl:call-template name="input-field">
             <xsl:with-param name="prefix">premium_del_amount</xsl:with-param>
             <xsl:with-param name="name">premium_del_amount</xsl:with-param>
             <xsl:with-param name="label">PREMIUM_AMOUNT_DEL</xsl:with-param>
             <xsl:with-param name="required">Y</xsl:with-param>
              <xsl:with-param name="type">integer</xsl:with-param>
                </xsl:call-template>
                   
                   
			<!-- <xsl:call-template name="input-field">
			<xsl:with-param name="name">premium_del_amount</xsl:with-param>
			<xsl:with-param name="label">PREMIUM_AMOUNT_DEL</xsl:with-param>
			<xsl:with-param name="type">integer</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			</xsl:call-template> -->
			
			<!-- Transaction Amount -->
			<xsl:call-template name="input-field">
             <xsl:with-param name="prefix">transaction_amount_derivative</xsl:with-param>
             <xsl:with-param name="name">transaction_amount_derivative</xsl:with-param>
             <xsl:with-param name="label">XSL_TRANSACTION_AMOUNT</xsl:with-param>
             <xsl:with-param name="type">integer</xsl:with-param>
             <xsl:with-param name="required">Y</xsl:with-param>
          </xsl:call-template>
                      
			
			
			<!-- Transaction Amount -->
			<!-- <xsl:call-template name="input-field">
			<xsl:with-param name="name">transaction_amount_derivative</xsl:with-param>
			<xsl:with-param name="label">XSL_TRANSACTION_AMOUNT</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			</xsl:call-template> -->
			
			
			<!-- DEBIT ACCOUNT -->
				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_DEL_OPT_DEBIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">del_opt_debit_account</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				  
				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_DEL_OPT_CREDIT_ACCOUNT_LABEL</xsl:with-param>
					<xsl:with-param name="name">del_opt_credit_account</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				  
			<!-- Option Type -->
			<xsl:call-template name="select-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_TYPE</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_type</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_type"/></xsl:with-param>
		      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
		      	<xsl:with-param name="required">Y</xsl:with-param>
		      	<xsl:with-param name="options">			
					<option>
			     		<xsl:attribute name="value">European</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_EUROPEAN')"/> 
			     	</option>
			     	<option>
			     		<xsl:attribute name="value">American</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_AMERICAN')"/> 
			     	</option>
					<option>
			     		<xsl:attribute name="value">Asian</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_Asian')"/> 
			     	</option>
				</xsl:with-param>
			</xsl:call-template>
			<!-- Option Type End -->

			<!-- Option Style -->
			<xsl:call-template name="select-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_STYLE</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_style</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_style"/></xsl:with-param>
		      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
		      	<xsl:with-param name="required">Y</xsl:with-param>
		      	<xsl:with-param name="options">			
					<option>
			     		<xsl:attribute name="value">Plain Vanilla</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_Plain_Vanilla')"/> 
			     	</option>
			     	<option>
			     		<xsl:attribute name="value">Knock In</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_Knock_In')"/> 
			     	</option>
			     	<option>
			     		<xsl:attribute name="value">Knockout</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_Knockout')"/> 
			     	</option>
			     	<option>
			     		<xsl:attribute name="value">Other</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_Other')"/> 
			     	</option>
					
				</xsl:with-param>
			</xsl:call-template>
			<!-- Option STyle End -->
			
			<!-- Cut off Time Start -->
			<xsl:call-template name="select-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_CUTOFF</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_cutoff</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_cutoff"/></xsl:with-param>
		      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
		      	<xsl:with-param name="required">Y</xsl:with-param>
		      	<xsl:with-param name="options">			
					<option>
			     		<xsl:attribute name="value">New York</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_New_York')"/> 
			     	</option>
			     	<option>
			     		<xsl:attribute name="value">Tokyo</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_Tokyo')"/> 
			     	</option>
			     		<option>
			     		<xsl:attribute name="value">ECT</xsl:attribute>     		
			     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DEL_ECT')"/> 
			     	</option>
					
				</xsl:with-param>
			</xsl:call-template>
			<!-- Cut Off Time End -->										  
												
				<xsl:call-template name="input-field">
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_CONTRACT_FX_NOT_FOR_PAYMENT')"/>
				</xsl:call-template> 
				
				
				<!-- File Upload  Start  -->
						
		<!-- 	<xsl:if test="$displaymode = 'edit'">
    	<xsl:call-template name="attachments-file-dojo">
    		<xsl:with-param name="callback">misys.toggleFields(misys._config.customerBanksMT798Channel[dijit.byId("issuing_bank_abbv_name")] == true &amp;&amp; misys.hasAttachments() &amp;&amp; dijit.byId("adv_send_mode").get("value") == '01', null, ["delivery_channel"], false, false)</xsl:with-param>
    		<xsl:with-param name="title-size">35</xsl:with-param>
    	</xsl:call-template>
    </xsl:if> -->
    			
    		
						
						<!-- ends -->
				
				
				
			</xsl:with-param>
		</xsl:call-template>
	</div>
  </xsl:template>
  <!-- Secure Email  - EDIT DERIVATIVE Deliverable Options End -->
  
  
  
  <!-- Secure Email  - VIEW DERIVATIVE Deliverable Options Start -->
  <xsl:template name="fx-derivative-del-opt-view-details">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='view' and sub_product_code='DEL'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		
		
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_DEL_OPT_DEALS</xsl:with-param>
			<xsl:with-param name="content"> 				
			
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEL_OPT_STRIKE_RATE</xsl:with-param>
				   	<xsl:with-param name="name">del_opt_strike_rate</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="del_opt_strike_rate"/></xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
			</xsl:call-template>
			
			
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">PUT_CURRENCY</xsl:with-param>
				   	<xsl:with-param name="name">put_ccy</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="put_ccy_currr_cur_code"/>
				   	<xsl:value-of select="put_ccy_currr_amt"/>
				   	</xsl:with-param>	   
			</xsl:call-template>
			
			
	<!-- 		
		<xsl:call-template name="currency-field">
		     <xsl:with-param name="fieldsize">large</xsl:with-param>
		     <xsl:with-param name="product-code">se</xsl:with-param>
		     <xsl:with-param name="show-currency">Y</xsl:with-param>
		     <xsl:with-param name="show-button">Y</xsl:with-param>
		     <xsl:with-param name="value"><xsl:value-of select="put_ccy"/></xsl:with-param>
		     <xsl:with-param name="show-amt">N</xsl:with-param>
		     <xsl:with-param name="override-amt-name">put_ccy</xsl:with-param>
		      <xsl:with-param name="label">PUT_CURRENCY</xsl:with-param>
		     <xsl:with-param name="required">N</xsl:with-param>
		     <xsl:with-param name="name">put_ccy</xsl:with-param>
		     <xsl:with-param name="maxsize">3</xsl:with-param>
	     </xsl:call-template> -->
	     
	     <xsl:call-template name="input-field">
					<xsl:with-param name="label">CALL_CURRENCY</xsl:with-param>
				   	<xsl:with-param name="name">call_ccy</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="call_ccy_cur_code"/>
				   	<xsl:value-of select="call_ccy_amt"/>
				   	</xsl:with-param>
				   
			</xsl:call-template>
			
			
	   <!--   <xsl:call-template name="currency-field">
		     <xsl:with-param name="fieldsize">large</xsl:with-param>
		     <xsl:with-param name="product-code">se</xsl:with-param>
		     <xsl:with-param name="show-currency">Y</xsl:with-param>
		     <xsl:with-param name="show-button">Y</xsl:with-param>
		     <xsl:with-param name="value"><xsl:value-of select="call_ccy"/></xsl:with-param>
		     <xsl:with-param name="show-amt">N</xsl:with-param>
		     <xsl:with-param name="override-amt-name">call_ccy</xsl:with-param>
		      <xsl:with-param name="label">CALL_CURRENCY</xsl:with-param>
		     <xsl:with-param name="required">N</xsl:with-param>
		     <xsl:with-param name="name">call_ccy</xsl:with-param>
		     <xsl:with-param name="maxsize">3</xsl:with-param>
	     </xsl:call-template> -->
			

			<!-- Expiry Date Start-->					
			<xsl:call-template name="business-date-field">
				<xsl:with-param name="label">XSL_EXPIRY_DEL_OPT</xsl:with-param>
				<xsl:with-param name="name">del_opt_exp_date</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="del_opt_exp_date"/></xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="fieldsize">small</xsl:with-param>
			</xsl:call-template>
			<!-- Expiry Date End -->
			<!-- Value Date Start-->					
			<xsl:call-template name="business-date-field">
			<xsl:with-param name="label">XSL_PREMIUM_DEL_OPT</xsl:with-param>
			<xsl:with-param name="name">del_opt_pre_date</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="del_opt_pre_date"/></xsl:with-param>
			<xsl:with-param name="size">10</xsl:with-param>
			<xsl:with-param name="maxsize">10</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="fieldsize">small</xsl:with-param>
			</xsl:call-template>
		
			<!-- Option Start -->
				<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option"/></xsl:with-param>
		      	</xsl:call-template>
		      	
			<!-- Option End -->
			
			
			
			<!-- Premium Amount -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="name">premium_del_amount</xsl:with-param>
             <xsl:with-param name="label">PREMIUM_AMOUNT_DEL</xsl:with-param>
             <xsl:with-param name="value"><xsl:value-of select="premium_del_amount"/>
              <xsl:value-of select="premium_del_amount_amt"/>
           </xsl:with-param>
                </xsl:call-template>
                
                
			<!-- Transaction Amount -->
			<xsl:call-template name="input-field">
             <xsl:with-param name="name">transaction_amount_derivative</xsl:with-param>
             <xsl:with-param name="label">XSL_TRANSACTION_AMOUNT</xsl:with-param>
           <xsl:with-param name="value"><xsl:value-of select="transaction_amount_derivative"/>
           <xsl:value-of select="transaction_amount_derivative_amt"/>
           </xsl:with-param>
              </xsl:call-template>
			
			<!-- Account -->
			
				 <xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_DEBIT_ACCOUNT_LABEL</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_debit_account</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_debit_account_act_name"/></xsl:with-param>
		      	</xsl:call-template>
		      	

				  <xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_CREDIT_ACCOUNT_LABEL</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_credit_account</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_credit_account"/></xsl:with-param>
		      	</xsl:call-template>
			<!-- Option Type Start -->
			
				<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_TYPE</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_type</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_type"/></xsl:with-param>
		      	</xsl:call-template>

			<!-- Option Style Start -->
			
				<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_STYLE</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_style</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_style"/></xsl:with-param>
		      	</xsl:call-template>
		      	
		
			
			<!-- Cut Off Start -->
			<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_CUTOFF</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_cutoff</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_cutoff"/></xsl:with-param>
		      	</xsl:call-template>
		      	
			<!-- Option End -->										  
												
				<xsl:call-template name="input-field">
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_CONTRACT_FX_NOT_FOR_PAYMENT')"/>
				</xsl:call-template> 
				
			</xsl:with-param>
		</xsl:call-template>
		</xsl:if>
	</div>
  </xsl:template>
  <!-- Secure Email  - VIEW DERIVATIVE Deliverable Options End -->
  
  
  
</xsl:stylesheet>
  

