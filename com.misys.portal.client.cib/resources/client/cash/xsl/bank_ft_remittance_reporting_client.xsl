<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 Fund Transfer (FT) Form, Bank Side.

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
    xmlns:xmlRender="xalan://com.misys.portal.product.util.XMLProductRender"
    xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
	xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
	xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
    xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
    exclude-result-prefixes="localization xmlRender defaultresource">

  <!-- 
   Global Parameters.
   These are used in the imported XSL, and to set global params in the JS 
  -->
  <xsl:param name="rundata"/>
  <xsl:param name="language">en</xsl:param>
  <xsl:param name="mode">DRAFT</xsl:param>
  <xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
  <xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
  <xsl:param name="product-code">FT</xsl:param> 
  <xsl:param name="main-form-name">fakeform1</xsl:param>
  <xsl:param name="newPaymentFromScratch">false</xsl:param>
  <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/TradeAdminScreen</xsl:param>
 
  <!-- Global Imports. -->
  <xsl:include href="../../../core/xsl/common/bank_common.xsl" /> 
  <xsl:include href="../../../cash/xsl/common/ft_common.xsl" />
  <xsl:include href="../../../cash/xsl/common/remittance_common.xsl" />
  <xsl:include href="../../../core/xsl/common/beneficiary_advices_common.xsl" />
  <xsl:include href="../../../core/xsl/common/bank_fx_common.xsl" />
  <xsl:include href="../../../collaboration/xsl/collaboration.xsl" />
 
  <xsl:output method="html" version="4.01" indent="no" encoding="UTF-8" omit-xml-declaration="yes" />
  <xsl:template match="/">
    <xsl:apply-templates select="ft_tnx_record"/>
  </xsl:template>
 
 <!-- 
   FT TNX FORM TEMPLATE.
  -->
  <xsl:template match="ft_tnx_record">
   <!-- Preloader  -->
   <xsl:call-template name="loading-message"/>
	    <script>
			dojo.ready(function(){
			
				misys._config = misys._config || {};
				dojo.mixin(misys._config, {
						productCode: '<xsl:value-of select="$product-code"/>',
						clearingCodes :  new Array(),
						countryCcy :  new Array(),
						clearingCodesDescription : new Array(),
						clearingCodesFormat : new Array(),
						clearingCodesRegExp : new Array(),
						clearingCodesMandatory : new Array(),
						countryCurrencyPair :  new Array(),
						ibanMandatory : new Array()
						
				});
				<xsl:for-each select="clearing_codes/clearing_code_set">
					<xsl:variable name="countryCcyPosition" select="position() - 1" />
					<xsl:variable name="country_currency"><xsl:value-of select="country_currency"/></xsl:variable>
						misys._config.clearingCodes["<xsl:value-of select="$country_currency"/>"] = new Array(<xsl:value-of select="count(codes_set/clearing_code)"/>);
						misys._config.clearingCodesDescription["<xsl:value-of select="$country_currency"/>"] = new Array(<xsl:value-of select="count(codes_set/clearing_code)"/>);
						<xsl:for-each select="codes_set/clearing_code">
							<xsl:variable name="position" select="position() - 1" />
							misys._config.clearingCodes["<xsl:value-of select="$country_currency"/>"][<xsl:value-of select="$position"/>]="<xsl:value-of select="code"/>";
	        				misys._config.clearingCodesDescription["<xsl:value-of select="$country_currency"/>"][<xsl:value-of select="$position"/>]="<xsl:value-of select="description"/>";
						</xsl:for-each>
						misys._config.countryCurrencyPair["<xsl:value-of select="$country_currency"/>"]="Y";
						misys._config.countryCcy[<xsl:value-of select="$countryCcyPosition"/>]= "<xsl:value-of select="$country_currency"/>";
						
				</xsl:for-each>
				
				<xsl:for-each select="clearing_codes/clearing_code_set/codes_set/clearing_code">
					misys._config.clearingCodesFormat["<xsl:value-of select="code"/>"] = "<xsl:value-of select="format"/>";
					misys._config.clearingCodesRegExp["<xsl:value-of select="code"/>"] = "<xsl:value-of select="regExp"/>";
					misys._config.clearingCodesMandatory["<xsl:value-of select="code"/>"] = "<xsl:value-of select="mandatoryIndicator"/>";
				</xsl:for-each>
				<xsl:for-each select="iban_codes/iban_set">
					misys._config.ibanMandatory["<xsl:value-of select="code"/>"] = "<xsl:value-of select="mandatoryIndicator"/>";
				</xsl:for-each>
				 //Call Template to initialize the recurring payment details related configuration
				 <xsl:call-template name="recurring_payment_details_script" />
			});
	</script>

   <div>
    <xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute>
    <xsl:variable name="ftFinancialRemittanceflag" select="defaultresource:getResource('FT_FR_DISPLAY')"></xsl:variable>

    <!-- Display common reporting area -->
    		<xsl:call-template name="bank-reporting-area">
    		<xsl:with-param name="hide-reporting-message-details"><xsl:if test="tnx_type_code='54' or bulk_ref_id[.!='']">Y</xsl:if></xsl:with-param>
    		<xsl:with-param name="hide-charge-details"><xsl:if test="tnx_type_code='54'or bulk_ref_id[.!='']">Y</xsl:if></xsl:with-param>
    		 <xsl:with-param name="ftbulk-bank-cancel"><xsl:if test="tnx_type_code='54'or bulk_ref_id[.!=''] ">Y</xsl:if></xsl:with-param>
    		</xsl:call-template>
    		
    		<!-- Attachments -->
    		<xsl:if test="tnx_type_code!='54' and bulk_ref_id[.='']">
			    	<!-- AB Customization Start  -->
						<!-- Edit Mode -->
			<xsl:if test="$displaymode = 'edit' ">
	         <xsl:call-template name="attachments-file-dojo">
	             <xsl:with-param name="callback">misys.toggleFields(misys._config.customerBanksMT798Channel[dijit.byId("issuing_bank_abbv_name")] == true &amp;&amp; misys.hasAttachments() &amp;&amp; dijit.byId("adv_send_mode").get("value") == '01', null, ["delivery_channel"], false, false)</xsl:with-param>
	             <xsl:with-param name="title-size">35</xsl:with-param>
	      	</xsl:call-template>
         </xsl:if> 
    				<!-- View Mode -->
			<xsl:if test="$displaymode = 'view'">
	         <xsl:call-template name="attachments-file-dojo">
	             <xsl:with-param name="callback">misys.toggleFields(misys._config.customerBanksMT798Channel[dijit.byId("issuing_bank_abbv_name")] == true &amp;&amp; misys.hasAttachments() &amp;&amp; dijit.byId("adv_send_mode").get("value") == '01', null, ["delivery_channel"], false, false)</xsl:with-param>
	             <xsl:with-param name="title-size">35</xsl:with-param>
	      	</xsl:call-template>
         </xsl:if> 
						<!-- end -->
			</xsl:if>
    
    <!--
    The <xsl:choose> below was present in v3, handling customer-specific requests to enable transaction editing. 
    The link should always be shown by default in v4, but the logic is kept as a comment, for reference 
    -->
    <!-- 
    <xsl:choose>
     
    -->
      <!-- Link to display transaction contents -->
      <xsl:call-template name="transaction-details-link"/>
      
      <div id="transactionDetails">
       <xsl:call-template name="form-wrapper">
        <xsl:with-param name="name" select="$main-form-name"/>
        <xsl:with-param name="validating">Y</xsl:with-param>
        <xsl:with-param name="content">
         <h2 class="toplevel-title"><xsl:value-of select="localization:getGTPString($language, 'XSL_REPORTINGDETAILS_SHOW_TRANSACTION')"/></h2>
         
         <!-- Disclaimer Notice -->
         <xsl:call-template name="disclaimer"/>
         
         <xsl:call-template name="hidden-fields"/>
<!--         <xsl:call-template name="general-details"/>-->
			<!--
		 	 General Details Fieldset. 
		  	-->
		  		<xsl:call-template name="fieldset-wrapper">   		
			   		<xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
			   		<xsl:with-param name="content">
			   		<xsl:call-template name="input-field">
				     	<xsl:with-param name="label">ENTITY_LABEL</xsl:with-param>	
				     	<xsl:with-param name="disabled">Y</xsl:with-param>	
						<xsl:with-param name="id">entity_view</xsl:with-param>
						<xsl:with-param name="fieldsize">small</xsl:with-param>
			   			<xsl:with-param name="value" select="entity" />
			   			<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
						
					<xsl:call-template name="input-field">
				     	<xsl:with-param name="label">XSL_TRANSFER_FROM</xsl:with-param>	
				     	<xsl:with-param name="id">transfer_from_view</xsl:with-param>
						<xsl:with-param name="fieldsize">small</xsl:with-param>
		    			<xsl:with-param name="value" select="applicant_act_name" />
		    			<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
					
					<xsl:call-template name="input-field">
				     	<xsl:with-param name="label">BANK_LABEL</xsl:with-param>
				     	<xsl:with-param name="name">issuing_bank_name</xsl:with-param>	
						<xsl:with-param name="fieldsize">small</xsl:with-param>
			   			<xsl:with-param name="value" select="issuing_bank/name" />
			   			<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>	
					
					<xsl:call-template name="input-field">
				     	<xsl:with-param name="label">XSL_PRODUCT_TYPE</xsl:with-param>			
					    <xsl:with-param name="name">product_type</xsl:with-param>
			   			<xsl:with-param name="value"><xsl:value-of select="localization:getDecode($language, 'N047', sub_product_code[.])"/></xsl:with-param>
			   			<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
				  	<xsl:call-template name="common-general-details">
				  		<xsl:with-param name="show-template-id">N</xsl:with-param>
			     		<xsl:with-param name="show-cust-ref-id">N</xsl:with-param>			     		
			  		</xsl:call-template>
					</xsl:with-param>
		  		</xsl:call-template>		  		
		  		 <xsl:call-template name="recurring_content">
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="isBankReporting">view</xsl:with-param>
				 </xsl:call-template>
				<xsl:if test="sub_product_code[.='MT101']">
	     			<xsl:call-template name="customized-remittance-beneficiary-details" /> 
	     			<xsl:variable name="displayInterbankDetailsflag" select="defaultresource:getResource('MT101_INTER_BANK_DETAILS_DISPLAY')"/>
	     			<xsl:if test="$displayInterbankDetailsflag = 'true'">
		      			<xsl:call-template name="intermediary-bank-details"/>
		      		</xsl:if>  
		      		<xsl:call-template name="transaction-details">	      					
		    			<xsl:with-param name="show-request-date">Y</xsl:with-param>
		    			 <xsl:with-param name="override-displaymode">view</xsl:with-param> 
		      		</xsl:call-template>    
		      		<!-- <xsl:call-template name="forex-details" /> -->
		      		<!-- bulk amount access handling -->
	      			<xsl:if test="not(amount_access) or  (amount_access[.='true'])  ">
			      		<xsl:if test="fx_rates_type and fx_rates_type[.!='']">
	        				<xsl:call-template name="bank-fx-template">
	        					<xsl:with-param name="override-displaymode">view</xsl:with-param>
	        				</xsl:call-template>
	        			</xsl:if> 
        			</xsl:if>    
		      		<xsl:call-template name="instruction-to-bank-details">
		      			<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      		</xsl:call-template>  
		      		<xsl:call-template name="transaction-remarks-details" >
						<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
	     		</xsl:if>
	     		
	     		<xsl:if test="sub_product_code[.='MT103']">
	     			<xsl:variable name="displayInterbankDetailsflag" select="defaultresource:getResource('MT103_INTER_BANK_DETAILS_DISPLAY')"/>
			      	<xsl:call-template name="customized-remittance-beneficiary-details">   				
<!--		     			<xsl:with-param name="show-branch-address">Y</xsl:with-param>	      		-->
			      	</xsl:call-template> 
			      	<xsl:if test="$displayInterbankDetailsflag = 'true'">
			      		<xsl:call-template name="customized-intermediary-bank-details" />
			      	</xsl:if>  
			      	<xsl:call-template name="transaction-details">	      					
		     			 <xsl:with-param name="override-displaymode">view</xsl:with-param> 
			      	</xsl:call-template>    
			      	<xsl:if test="$ftFinancialRemittanceflag = 'true'">
						<xsl:call-template name="js-remittance-collections-view"/>
					</xsl:if>
			      	<!-- <xsl:call-template name="forex-details" /> -->
			      	<!-- bulk amount access handling -->
	      			<xsl:if test="not(amount_access) or  (amount_access[.='true'])  ">
			      		<xsl:if test="fx_rates_type and fx_rates_type[.!='']">
	        				<xsl:call-template name="bank-fx-template">
	        					<xsl:with-param name="override-displaymode">view</xsl:with-param>
	        				</xsl:call-template>
	        			</xsl:if>  
	        		</xsl:if>	  
			      	<xsl:call-template name="beneficiary-advice-details" /> 
			      	<xsl:call-template name="instruction-to-bank-details">
		      			<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      		</xsl:call-template>   
			      	<xsl:call-template name="transaction-remarks-details" >
						<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
	     		</xsl:if>
	     		<xsl:if test="sub_product_code[.='FI103']">
	     		<xsl:variable name="displayInterbankDetailsflag" select="defaultresource:getResource('FI103_INTER_BANK_DETAILS_DISPLAY')"/>
			      	<xsl:call-template name="ordering-customer-details" /> 
			      	<xsl:call-template name="remittance-beneficiary-details">   				
<!--		     			<xsl:with-param name="show-branch-address">Y</xsl:with-param>	      		-->
			      	</xsl:call-template>  
			      	<xsl:if test="$displayInterbankDetailsflag = 'true'">
			      		<xsl:call-template name="intermediary-bank-details" />
			      	</xsl:if>  
			      	<xsl:call-template name="transaction-details">	      
			      		<xsl:with-param name="transaction-label">XSL_TRANSACTION_REFERENCE</xsl:with-param>	
			      		<xsl:with-param name="show-sender-to-receiver-info">Y</xsl:with-param>
		     			<xsl:with-param name="show-debit-account-for-charges">Y</xsl:with-param>
		     			<!-- <xsl:with-param name="override-displaymode">view</xsl:with-param> --> 
			      	</xsl:call-template>    
			      	<xsl:if test="$ftFinancialRemittanceflag = 'true'">
			      		<xsl:call-template name="js-remittance-collections-view"/>
					</xsl:if>
			      	<!-- <xsl:call-template name="forex-details" /> -->
		      		<xsl:if test="fx_rates_type and fx_rates_type[.!='']">
        				<xsl:call-template name="bank-fx-template"/>
        			</xsl:if>    
			      	<xsl:call-template name="beneficiary-advice-details" /> 
			      	<xsl:call-template name="instruction-to-bank-details">
		      			<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      		</xsl:call-template>   
			      	<xsl:call-template name="transaction-remarks-details" >
						<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
	     		</xsl:if>
	     		<xsl:if test="sub_product_code[.='FI202']">
	     		<xsl:variable name="displayInterbankDetailsflag" select="defaultresource:getResource('FI202_INTER_BANK_DETAILS_DISPLAY')"/>
			      	<xsl:call-template name="ordering-institution-details" /> 
					<xsl:call-template name="remittance-beneficiary-institution-details" />
					<xsl:if test="$displayInterbankDetailsflag = 'true'">
			      		<xsl:call-template name="intermediary-bank-details" />
			      	</xsl:if>  
			      	<xsl:call-template name="transaction-details">	      
			      		<xsl:with-param name="transaction-label">XSL_TRANSACTION_REFERENCE</xsl:with-param>	
			      		<xsl:with-param name="show-charge-option">N</xsl:with-param>
			      		<xsl:with-param name="show-related-reference">Y</xsl:with-param>
			      		<xsl:with-param name="show-sender-to-receiver-info">Y</xsl:with-param>
			      		<xsl:with-param name="show-payment-details-to-beneficiary">N</xsl:with-param>
			      		<!-- <xsl:with-param name="override-displaymode">view</xsl:with-param> -->
			      	</xsl:call-template>    
			      	<xsl:if test="$ftFinancialRemittanceflag = 'true'">
						<xsl:call-template name="js-remittance-collections-view"/>
					</xsl:if>
			      	<!-- <xsl:call-template name="forex-details" /> -->
		      		<xsl:if test="fx_rates_type and fx_rates_type[.!='']">
        				<xsl:call-template name="bank-fx-template">
        					<xsl:with-param name="override-displaymode">view</xsl:with-param>
        				</xsl:call-template>
        			</xsl:if>  
			      	<xsl:call-template name="beneficiary-advice-details" /> 
			      	<xsl:call-template name="instruction-to-bank-details">
		      			<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      		</xsl:call-template>  
			      	
			      	<xsl:call-template name="beneficiary-advices-section">
						<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template> 
			      	<xsl:call-template name="transaction-remarks-details" >
						<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
	     		</xsl:if>
        </xsl:with-param>
       </xsl:call-template>
      </div>
   
    <xsl:call-template name="menu">
     <xsl:with-param name="show-template">N</xsl:with-param>
     <xsl:with-param name="second-menu">Y</xsl:with-param>
      <xsl:with-param name="cash-bankft-bulk-cancel"><xsl:if test="tnx_type_code='54' or bulk_ref_id[.!='']">Y</xsl:if></xsl:with-param>
    </xsl:call-template>
   </div>
	
	<!--  Collaboration Window -->   
	   <xsl:if test="$collaborationmode != 'none'">
	   	<xsl:call-template name="collaboration">
		    <xsl:with-param name="editable">true</xsl:with-param>
		    <xsl:with-param name="productCode"><xsl:value-of select="$product-code"/></xsl:with-param>
		    <xsl:with-param name="contextPath"><xsl:value-of select="$contextPath"/></xsl:with-param>
		    <xsl:with-param name="bank_name_widget_id">issuing_bank_name</xsl:with-param>
			<xsl:with-param name="bank_abbv_name_widget_id">issuing_bank_abbv_name</xsl:with-param>
		</xsl:call-template>
	   </xsl:if>
	
  <!-- Javascript imports  -->
  <xsl:call-template name="js-imports"/>
  
  <!-- Bene Advice Dialog and GridMultipleItem Template Node -->
  <xsl:call-template name="bene-advices-dialog-template"/>
 </xsl:template>
 
 <!--                                     -->  
 <!-- BEGIN LOCAL TEMPLATES FOR THIS FORM -->
 <!--                                     -->
 
 <!-- Additional JS imports for this form are -->
 <!-- added here. -->
 <xsl:template name="js-imports">
  <xsl:call-template name="common-js-imports">
<!--   <xsl:with-param name="binding">misys.binding.cash.BankReportingFtBinding</xsl:with-param>-->
	<xsl:with-param name="binding">misys.binding.bank.report_remittance</xsl:with-param>
	<xsl:with-param name="override-help-access-key">
	   <xsl:choose>
	   	<xsl:when test="$option ='EXISTING'">ER_01</xsl:when>
	   	<xsl:otherwise>PR_01</xsl:otherwise>
	   </xsl:choose>
	</xsl:with-param>
  </xsl:call-template>
 </xsl:template>
 <xsl:template name="ordering-customer-details">
   		<xsl:call-template name="fieldset-wrapper">
	     	<xsl:with-param name="legend">XSL_HEADER_ORDERING_CUSTOMER_DETAILS</xsl:with-param>
	     	<xsl:with-param name="button-type"></xsl:with-param>	
	     	<xsl:with-param name="content">
	     		<xsl:call-template name="column-container">
				<xsl:with-param name="content">			 
					<xsl:call-template name="column-wrapper">
						<xsl:with-param name="content">
		     	
			      	<xsl:call-template name="address">	      	
			       		<xsl:with-param name="prefix">ordering_customer</xsl:with-param>	
			       		<xsl:with-param name="show-name">Y</xsl:with-param>  			       		
			       		<xsl:with-param name="name-label">NAME_LABEL</xsl:with-param>
			       		<xsl:with-param name="show-reference">N</xsl:with-param>
			       		<xsl:with-param name="show-contact-name">N</xsl:with-param>
			       		<xsl:with-param name="show-contact-number">N</xsl:with-param>
			       		<xsl:with-param name="show-fax-number">N</xsl:with-param>
			       		<xsl:with-param name="show-email">N</xsl:with-param>
			       		<xsl:with-param name="swift-validate">N</xsl:with-param>
			       		<!-- <xsl:with-param name="override-displaymode">
							<xsl:choose>
								<xsl:when test="$bank_reporting='true'">
									edit
						  		</xsl:when>
						  		<xsl:otherwise>view</xsl:otherwise>
						  	</xsl:choose>
						</xsl:with-param> -->
			       		<xsl:with-param name="override-displaymode">view</xsl:with-param>
			      	</xsl:call-template>	
			      	
			       	<xsl:call-template name="account-field">
			       		<xsl:with-param name="prefix">ordering_customer</xsl:with-param>			       		
			       		<xsl:with-param name="required">Y</xsl:with-param>  			 
			       		<xsl:with-param name="override-displaymode">view</xsl:with-param>  
			       	</xsl:call-template>
		      	    </xsl:with-param>
		      	    </xsl:call-template>
		      	    <xsl:call-template name="column-wrapper">
					<xsl:with-param name="content">
		    		
					<xsl:call-template name="input-field">
	                  <xsl:with-param name="label">XSL_ORIGINATING_INSTITUTION_SWIFT_BIC_CODE</xsl:with-param>
	                  <xsl:with-param name="name">ordering_customer_bank_swift_bic_code</xsl:with-param>
	                  <xsl:with-param name="size">11</xsl:with-param>
	                  <xsl:with-param name="maxsize">11</xsl:with-param>
	                  <xsl:with-param name="fieldsize">small</xsl:with-param>
	                  <xsl:with-param name="override-displaymode">view</xsl:with-param> 
	                </xsl:call-template>
		    		
			      	<xsl:call-template name="address">	      	
			       		<xsl:with-param name="prefix">ordering_customer_bank</xsl:with-param>		
			       		<xsl:with-param name="show-name">Y</xsl:with-param>   
	          		 	<xsl:with-param name="name-label">XSL_PARTIESDETAILS_BANK_NAME_AND</xsl:with-param>
			       		<xsl:with-param name="show-reference">N</xsl:with-param>
			       		<xsl:with-param name="show-contact-name">N</xsl:with-param>
			       		<xsl:with-param name="show-contact-number">N</xsl:with-param>
			       		<xsl:with-param name="show-fax-number">N</xsl:with-param>
			       		<xsl:with-param name="show-email">N</xsl:with-param>	      		    		
			       		<xsl:with-param name="show-country">Y</xsl:with-param>
			       		<xsl:with-param name="swift-validate">N</xsl:with-param>	 
			       		<xsl:with-param name="required">Y</xsl:with-param>
			       		<xsl:with-param name="override-displaymode">view</xsl:with-param>
			      	</xsl:call-template>
			      	
			      	<xsl:call-template name="account-field">
			       		<xsl:with-param name="prefix">ordering_customer_bank</xsl:with-param>
			       		<xsl:with-param name="override-displaymode">view</xsl:with-param>			       			 
			       	</xsl:call-template>
			      </xsl:with-param> 	
    		    </xsl:call-template>
    		  </xsl:with-param>
    		</xsl:call-template>    
	    </xsl:with-param>
		</xsl:call-template>
	</xsl:template>
	<xsl:template name="clearing-code-desc-field">
		<xsl:param name="prefix"/>
		<xsl:param name="override-displaymode"/>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="id"><xsl:value-of select="$prefix"/>_clearing_code_section</xsl:with-param>
			<xsl:with-param name="content">
				<xsl:call-template name="input-field">
			     	<xsl:with-param name="label">XSL_CLEARING_CODE_DESCRIPTION</xsl:with-param>			
				    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_clearing_code</xsl:with-param>
			   		<xsl:with-param name="maxsize">34</xsl:with-param>
			   		<xsl:with-param name="readonly">N</xsl:with-param>
			   		<xsl:with-param name="size">10</xsl:with-param>
			   		<xsl:with-param name="override-displaymode" select="$override-displaymode"/>
			    </xsl:call-template>
			    <xsl:call-template name="input-field">
				    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_clearing_code_desc</xsl:with-param>
			   		<xsl:with-param name="maxsize">34</xsl:with-param>
			   		<xsl:with-param name="readonly">N</xsl:with-param>
			   		<xsl:with-param name="size">10</xsl:with-param>
			    	<xsl:with-param name="override-displaymode" select="$override-displaymode"/>
			    </xsl:call-template>
			    <!-- <xsl:call-template name="select-field">
				    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_clearing_code_desc</xsl:with-param>
				    <xsl:with-param name="fieldsize">s-medium</xsl:with-param>
				    <xsl:with-param name="content-after">
					   <xsl:if test="$displaymode='edit'"> 	
					   	<xsl:call-template name="button-wrapper">
						      <xsl:with-param name="label">XSL_CLEARING_CODE_FORMAT</xsl:with-param>
						      <xsl:with-param name="show-image">Y</xsl:with-param>
						      <xsl:with-param name="show-border">N</xsl:with-param>		      
		    		  				  <xsl:with-param name="img-src"><xsl:value-of select="utils:getImagePath($questionImage)"/></xsl:with-param>
				      		  <xsl:with-param name="onclick">misys.show<xsl:value-of select="$prefix"/>ClearingCodeFormat();return false;</xsl:with-param>
				      		  <xsl:with-param name="non-dijit-button">N</xsl:with-param>
						</xsl:call-template>
					   </xsl:if>
				    </xsl:with-param>
			   	</xsl:call-template> -->
			</xsl:with-param>
		</xsl:call-template>
    </xsl:template>
    <xsl:template name="intermediary-bank-details">
	   		<xsl:call-template name="fieldset-wrapper">
		     	<xsl:with-param name="legend">XSL_HEADER_INTERMEDIARY_BANK_DETAILS</xsl:with-param>
		     	<xsl:with-param name="button-type"></xsl:with-param>
		     	<xsl:with-param name="content">
		     	<xsl:call-template name="column-container">
				 <xsl:with-param name="content">			 
				  <xsl:call-template name="column-wrapper">
				   <xsl:with-param name="content">	
					<xsl:call-template name="input-field">
	                  <xsl:with-param name="label">XSL_SWIFT_BIC_CODE</xsl:with-param>
	                  <xsl:with-param name="name">intermediary_bank_swift_bic_code</xsl:with-param>
	                  <xsl:with-param name="size">11</xsl:with-param>
	                  <xsl:with-param name="maxsize">11</xsl:with-param>
	                  <xsl:with-param name="fieldsize">small</xsl:with-param>
	                  <xsl:with-param name="override-displaymode">view</xsl:with-param>
	                </xsl:call-template>
			   		
			      	<xsl:call-template name="address">	      	
			       		<xsl:with-param name="prefix">intermediary_bank</xsl:with-param>	
			       		<xsl:with-param name="show-name">Y</xsl:with-param>   
	          		 	<xsl:with-param name="name-label">XSL_PARTIESDETAILS_BANK_NAME_AND</xsl:with-param> 
			       		<xsl:with-param name="show-reference">N</xsl:with-param>
			       		<xsl:with-param name="show-contact-name">N</xsl:with-param>
			       		<xsl:with-param name="show-contact-number">N</xsl:with-param>
			       		<xsl:with-param name="show-fax-number">N</xsl:with-param>
			       		<xsl:with-param name="show-email">N</xsl:with-param>	       		    		
			       		<xsl:with-param name="show-country">Y</xsl:with-param>
			       		<xsl:with-param name="swift-validate">N</xsl:with-param>			       		
			       		<xsl:with-param name="required">N</xsl:with-param>
			       		<xsl:with-param name="override-displaymode">view</xsl:with-param>
			      	</xsl:call-template>
			      	</xsl:with-param>
			      	</xsl:call-template>
			      	
			       <xsl:call-template name="column-wrapper">
				   <xsl:with-param name="content">
			      	<xsl:call-template name="clearing-code-desc-field">
			   			<xsl:with-param name="prefix">intermediary_bank</xsl:with-param>	
			   		</xsl:call-template>
   				</xsl:with-param>
				</xsl:call-template>
			  </xsl:with-param>
			  </xsl:call-template>
			</xsl:with-param>
		</xsl:call-template>
   	</xsl:template>
   	
   
</xsl:stylesheet>
