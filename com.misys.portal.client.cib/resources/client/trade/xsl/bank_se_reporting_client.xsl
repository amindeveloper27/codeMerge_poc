<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 Shipping Guarantee (SE) Form, Bank Side.

Copyright (c) 2000-2008 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      12/03/08
author:    Cormac Flynn
email:     cormac.flynn@misys.com
##########################################################
-->
<!DOCTYPE xsl:stylesheet [
  <!ENTITY nbsp "&#160;">
]>
<xsl:stylesheet 
    version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
    exclude-result-prefixes="localization">
  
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
  <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/TradeAdminScreen</xsl:param>
  
   <!-- Global Imports. -->
  <xsl:include href="../../../core/xsl/common/bank_common.xsl" />
   <xsl:include href="../../../core/xsl/common/beneficiary_advices_common.xsl" />
 	<xsl:include href="../../../core/xsl/common/bank_fx_common.xsl" />
 	<xsl:include href="../../../collaboration/xsl/collaboration.xsl" />
 	
 <!-- 
   SE TNX FORM TEMPLATE.
  -->

  <xsl:template match="se_tnx_record">
   <!-- Preloader  -->
   <xsl:call-template name="loading-message"/>
   <div>
    <xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute>
    <!-- Display common reporting area -->
    <xsl:call-template name="bank-reporting-area"/>
    <!-- Attachments 
    <xsl:if test="$displaymode = 'edit' or ($displaymode != 'edit' and $mode = 'UNSIGNED')">
     <xsl:call-template name="attachments-file-dojo"> -->
<!--        <xsl:with-param name="existing-attachments" select="attachments/attachment[type = '02']"/>  -->
       <!-- <xsl:with-param name="legend">XSL_HEADER_FILE_UPLOAD</xsl:with-param>
       <xsl:with-param name="override-displaymode">view</xsl:with-param>
      </xsl:call-template> 
	</xsl:if> -->
	
	
	<!-- AB Customization Start  -->
						<!-- Edit Mode -->
			<xsl:if test="$displaymode = 'edit' ">
	         <xsl:call-template name="attachments-file-dojo">
	             <xsl:with-param name="callback">misys.toggleFields(misys._config.customerBanksMT798Channel[dijit.byId("issuing_bank_abbv_name")] == true &amp;&amp; misys.hasAttachments() &amp;&amp; dijit.byId("adv_send_mode").get("value") == '01', null, ["delivery_channel"], false, false)</xsl:with-param>
	             <xsl:with-param name="title-size">35</xsl:with-param>
	      	</xsl:call-template>
         </xsl:if> 
    										
						<!-- ends -->
         
      <!-- The form that is submitted -->
    <!-- <xsl:call-template name="realform"/> -->
    <!--
    The <xsl:choose> below was present in v3, handling customer-specific requests to enable transaction editing. 
    The link should always be shown by default in v4, but the logic is kept as a comment, for reference 
    -->
    <!-- 
    <xsl:choose>
     <xsl:when test="tnx_type_code[.='15' or .='13']">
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
         <xsl:call-template name="general-details" />
         <xsl:call-template name="spot-details" /> 
         <xsl:call-template name="fx-swap" />       
         <xsl:call-template name="fx-fwd" />  
         <xsl:call-template name="fx-deliv" /> 
         <xsl:call-template name="fx-tbsa" />
         <xsl:call-template name="fx-tbso" />
         <xsl:call-template name="fx-tbss" />
         <xsl:call-template name="fx-tbonds" />
         <xsl:call-template name="fx-eurobuying" />
         <xsl:call-template name="fx-euroselling" />
         <xsl:call-template name="fx-sharesub" />
        
   <!--        <xsl:if test="$displaymode = 'edit' or ($displaymode != 'edit' and $mode = 'UNSIGNED')">
    			<xsl:call-template name="attachments-file-dojo">
    			<xsl:with-param name="callback">misys.toggleFields(misys._config.customerBanksMT798Channel[dijit.byId("issuing_bank_abbv_name")] == true &amp;&amp; misys.hasAttachments() &amp;&amp; dijit.byId("adv_send_mode").get("value") == '01', null, ["delivery_channel"], false, false)</xsl:with-param>
    		    <xsl:with-param name="title-size">35</xsl:with-param>
    		    <xsl:with-param name="max-files">10</xsl:with-param>
    		    <xsl:with-param name="required">Y</xsl:with-param>
    		    
    		
    			</xsl:call-template>
    		</xsl:if>-->
  
  
         <!-- <xsl:call-template name="free-format-message"/> -->
         </xsl:with-param>
        </xsl:call-template>
       </div>

     <xsl:call-template name="menu">
      <xsl:with-param name="show-template">N</xsl:with-param>
      <xsl:with-param name="second-menu">Y</xsl:with-param>
     </xsl:call-template>
    </div>
   <!-- Javascript imports  -->
   <xsl:call-template name="js-imports"/>
  </xsl:template>
 
 
  <!-- Spot Details Start-->
  <xsl:template name="spot-details">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_REQUEST_FOR_QUOTE_DETAILS</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="se-spot-details"/>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
  <xsl:template name="se-spot-details">
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_GENERALDETAILS_VALUE_DATE_CHQ</xsl:with-param>
			<xsl:with-param name="name">val_date</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="val_date"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		<!-- Value Date End -->									
		<xsl:call-template name="input-field">
		  	<xsl:with-param name="label">XSL_SPOT_DEBIT_ACCOUNT_LABEL</xsl:with-param>
		  	<xsl:with-param name="name">cus_debitacc_act_name</xsl:with-param>
		    <xsl:with-param name="value"><xsl:value-of select="cus_debitacc_act_name"/></xsl:with-param>
		    <xsl:with-param name="override-displaymode">view</xsl:with-param>
		  </xsl:call-template>

		<xsl:call-template name="input-field">
		  	<xsl:with-param name="label">XSL_SPOT_CREDIT_ACCOUNT_LABEL</xsl:with-param>
		  	<xsl:with-param name="name">sefi_credit_account_act_name</xsl:with-param>
		    <xsl:with-param name="value"><xsl:value-of select="sefi_credit_account_act_name"/></xsl:with-param>
		    <xsl:with-param name="override-displaymode">view</xsl:with-param>
		  </xsl:call-template>


								
		  <xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
		   	<xsl:with-param name="name">dealer_name_sefi</xsl:with-param>
		   	<xsl:with-param name="value"><xsl:value-of select="dealer_name_sefi"/></xsl:with-param>
		   	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		  <xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_RATE_SEFI</xsl:with-param>
		   	<xsl:with-param name="name">rate_sefi</xsl:with-param>
		   	<xsl:with-param name="value"><xsl:value-of select="rate_sefi"/></xsl:with-param>
		   	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		
	

   
  </xsl:template>
  
  <!-- Spot Details End -->
  
  
  <!-- FX SWAP -->
  
  <xsl:template name="fx-swap">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_SWAP_DEALS</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="fx-derivative-view-details"/>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
  <xsl:template name="fx-derivative-view-details">
  
  					<xsl:call-template name="input-field">
				  	<xsl:with-param name="label">XSL_SWAP_DEBIT_ACCOUNT_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_debit_account_act_name</xsl:with-param>
				    <xsl:with-param name="value"><xsl:value-of select="swap_debit_account_act_name"/></xsl:with-param>
				  	<xsl:with-param name="override-displaymode">view</xsl:with-param>
				  	</xsl:call-template>


				<xsl:call-template name="input-field">
				  	<xsl:with-param name="label">XSL_SWAP_CREDIT_ACCOUNT_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_credit_account_act_name</xsl:with-param>
				    <xsl:with-param name="value"><xsl:value-of select="swap_credit_account_act_name"/></xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
				
						
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_VALUE_DATE_FX_LABEL</xsl:with-param>
					<xsl:with-param name="name">value_date_swap_near</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="value_date_swap_near"/></xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
				
								
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_RATE_SEFI_NEAR</xsl:with-param>
				   	<xsl:with-param name="name">rate_swap_near</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="rate_swap_near"/></xsl:with-param>				   					   	
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>   

				<xsl:call-template name="input-field">
				  	<xsl:with-param name="label">XSL_SWAP_CREDIT_ACCOUNT_FAR_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_credit_account_far_act_name</xsl:with-param>				 
				  	<xsl:with-param name="value"><xsl:value-of select="swap_credit_account_far_act_name"/></xsl:with-param>   
				  	<xsl:with-param name="override-displaymode">view</xsl:with-param>
				  	</xsl:call-template>
				  
				  <xsl:call-template name="input-field">
				  	<xsl:with-param name="label">XSL_SWAP_DEBIT_ACCOUNT_FAR_LABEL</xsl:with-param>
				  	<xsl:with-param name="name">swap_debit_account_far_act_name</xsl:with-param>
				  	<xsl:with-param name="value"><xsl:value-of select="swap_debit_account_far_act_name"/></xsl:with-param>				   
				  	<xsl:with-param name="override-displaymode">view</xsl:with-param>
				  	</xsl:call-template>
				  
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_SWAP_VALUE_FAR_LABEL</xsl:with-param>
					<xsl:with-param name="name">value_date_swap_far</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="value_date_swap_far"/></xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_SWAP_RATE_FAR_LABEL</xsl:with-param>
				   	<xsl:with-param name="name">rate_swap_far</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="rate_swap_far"/></xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
										
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_swap</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="dealer_name_swap"/></xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>	
  
  </xsl:template>
  
  <!-- FX FWD Details -->
  
   
  <xsl:template name="fx-fwd">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_FORWARD_DEALS</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="fx-derivative-fwd-view-details"/>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
  <xsl:template name="fx-derivative-fwd-view-details">
  
 	
			
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_FWD_CREDIT_ACCOUNT_LABEL</xsl:with-param>
				   	<xsl:with-param name="name">fwd_credit</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="fwd_credit_act_name"/></xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_FWD_DEBIT_ACCOUNT_LABEL</xsl:with-param>
				   	<xsl:with-param name="name">fwd_debit</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="fwd_debit_act_name"/></xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>

				
				<!-- Value Date -->					
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_VALUE_DATE_FWD_LABEL</xsl:with-param>
				<xsl:with-param name="name">fwd_value_date</xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				<!-- Value Date End -->									
				  <xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_RATE_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">rate_fwd_deal</xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>   

				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEALERNAME_SEFI</xsl:with-param>
				   	<xsl:with-param name="name">dealer_name_fwd_deal</xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_CONTRACT_FX_NOT_FOR_PAYMENT')"/>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template> 
  
  </xsl:template>
  
  <!-- FX Deliverable Details -->
  
    <xsl:template name="fx-deliv">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_DEL_OPT_DEALS</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="fx-derivative-del-opt-view-details"/>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
  <xsl:template name="fx-derivative-del-opt-view-details">
  				
  				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEL_OPT_STRIKE_RATE</xsl:with-param>
				   	<xsl:with-param name="name">del_opt_strike_rate</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="del_opt_strike_rate"/></xsl:with-param>
				   	<xsl:with-param name="maxsize">70</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
			
			
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">PUT_CURRENCY</xsl:with-param>
				   	<xsl:with-param name="name">put_ccy</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="put_ccy_currr_cur_code"/>
				   	<xsl:value-of select="put_ccy_currr_amt"/>
				   	</xsl:with-param>	   
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
			
			
	
	     
	     <xsl:call-template name="input-field">
					<xsl:with-param name="label">CALL_CURRENCY</xsl:with-param>
				   	<xsl:with-param name="name">call_ccy</xsl:with-param>
				   	<xsl:with-param name="value"><xsl:value-of select="call_ccy_cur_code"/>
				   	<xsl:value-of select="call_ccy_amt"/>
				   	</xsl:with-param>
				 <xsl:with-param name="override-displaymode">view</xsl:with-param>  
			</xsl:call-template>
			

			<!-- Expiry Date Start-->					
			<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_EXPIRY_DEL_OPT</xsl:with-param>
				<xsl:with-param name="name">del_opt_exp_date</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="del_opt_exp_date"/></xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="fieldsize">small</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
			<!-- Expiry Date End -->
			
			<!-- Value Date Start-->					
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_PREMIUM_DEL_OPT</xsl:with-param>
			<xsl:with-param name="name">del_opt_pre_date</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="del_opt_pre_date"/></xsl:with-param>
			<xsl:with-param name="size">10</xsl:with-param>
			<xsl:with-param name="maxsize">10</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="fieldsize">small</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
		
			<!-- Option Start -->
				<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option"/></xsl:with-param>
		      	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      	</xsl:call-template>
		      	
			<!-- Option End -->
			
			
			
			<!-- Premium Amount -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="name">premium_del_amount</xsl:with-param>
             <xsl:with-param name="label">PREMIUM_AMOUNT_DEL</xsl:with-param>
             <xsl:with-param name="value"><xsl:value-of select="premium_del_amount"/>
              <xsl:value-of select="premium_del_amount_amt"/>
           </xsl:with-param>
                <xsl:with-param name="override-displaymode">view</xsl:with-param>
                </xsl:call-template>
                
                
			<!-- Transaction Amount -->
			<xsl:call-template name="input-field">
             <xsl:with-param name="name">transaction_amount_derivative</xsl:with-param>
             <xsl:with-param name="label">XSL_TRANSACTION_AMOUNT</xsl:with-param>
           <xsl:with-param name="value"><xsl:value-of select="transaction_amount_derivative"/>
           <xsl:value-of select="transaction_amount_derivative_amt"/>
           </xsl:with-param>
              <xsl:with-param name="override-displaymode">view</xsl:with-param>
              </xsl:call-template>
			
			<!-- Account -->
			
				 <xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_DEBIT_ACCOUNT_LABEL</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_debit_account</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_debit_account_act_name"/></xsl:with-param>
		      	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      	</xsl:call-template>
		      	

				  <xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_CREDIT_ACCOUNT_LABEL</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_credit_account</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_credit_account"/></xsl:with-param>
		      	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      	</xsl:call-template>
			<!-- Option Type Start -->
			
				<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_TYPE</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_type</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_type"/></xsl:with-param>
		      	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      	</xsl:call-template>

			<!-- Option Style Start -->
			
				<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_STYLE</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_style</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_style"/></xsl:with-param>
		      	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      	</xsl:call-template>
		      	
		
			
			<!-- Cut Off Start -->
			<xsl:call-template name="input-field">
		      	<xsl:with-param name="label">XSL_DEL_OPT_OPTION_CUTOFF</xsl:with-param>
		      	<xsl:with-param name="name">del_opt_option_cutoff</xsl:with-param>
		      	<xsl:with-param name="value"><xsl:value-of select="del_opt_option_cutoff"/></xsl:with-param>
		      	<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      	</xsl:call-template>
  </xsl:template>
  
  <!-- Fix Income Treasury Bills Auction -->
  
    <xsl:template name="fx-tbsa">
    <xsl:if test="sub_product_code='TBIA'">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_DETAILS_KM</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="treasury_view_bills"/>
    </xsl:with-param>
   </xsl:call-template>
   </xsl:if>
  </xsl:template>
  
  <xsl:template name="treasury_view_bills">
  
					<!-- Maturity Date Start-->                            
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
					<xsl:with-param name="name">date_maturity</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="date_maturity"/></xsl:with-param>                                                       
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
					<!-- Maturity Date End --> 
					
					<!-- Issue Date  Start-->                              
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">ISS_DATE</xsl:with-param>
					<xsl:with-param name="name">date_issue</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="date_issue"/></xsl:with-param>                                                          
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					</xsl:call-template>
					   <!-- Issue Date End -->    
					
					<!-- Face Value Start -->
					
					<xsl:call-template name="input-field">
					<xsl:with-param name="prefix">face_value_treasury_bills</xsl:with-param>
					<xsl:with-param name="name">face_value_amt</xsl:with-param>
					<xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="face_value_treasury_bills_cur_code"/>
					<xsl:value-of select="face_value_treasury_bills_amt"/>
					</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
					
					
					                                                <!-- Face Value End-->
					
					<!-- Rate Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
					<xsl:with-param name="name">rate_bill_auc</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="rate_bill_auc"/></xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					      </xsl:call-template>
					
					<!-- Rate End -->
					
					<!-- Debit Account Start -->
					                                                       
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEBIT_ACCOUNT</xsl:with-param>
					<xsl:with-param name="name">deb_accnt_tbills</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="account_types">03</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="deb_accnt_tbills_act_name"/></xsl:with-param>&nbsp;
					<xsl:with-param name="ccy-code-fields">cust_payment_cur_code_fx_temp1</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					  </xsl:call-template>
					<!-- Debit Account End -->
					
					<!-- Email Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
					<xsl:with-param name="name">email_fx_bill_auc</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="email_fx_bill_auc"/></xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					 <xsl:with-param name="override-displaymode">view</xsl:with-param>
					      </xsl:call-template>
					
					<!-- Email End -->
					
					<!-- Tel Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
					<xsl:with-param name="name">tel_fx_bill_auc</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="tel_fx_bill_auc"/></xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>      </xsl:call-template>
					
					<!-- Tel End -->
					
					<!-- Remarks Start-->
					
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
					<xsl:with-param name="name">remarks_tr_fx_inc</xsl:with-param>
					<xsl:with-param name="cols">35</xsl:with-param>
					<xsl:with-param name="maxlength">140</xsl:with-param>
					<xsl:with-param name="rows">4</xsl:with-param>      
					<xsl:with-param name="value"><xsl:value-of select="remarks_tr_fx_inc"/></xsl:with-param>                                                                                                
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>   
  </xsl:template>
  
  <!-- Fix Income Treasury Bonds Auction -->
  
   <xsl:template name="fx-tbso">
   <xsl:if test="sub_product_code = 'TBOA'">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bonds</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="treasury_bonds_view"/>
    </xsl:with-param>
   </xsl:call-template></xsl:if>
  </xsl:template>
  
  <xsl:template name="treasury_bonds_view">
					<!-- Drowp Down Type Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_TREASURY_BONDS_TYPE_KM</xsl:with-param>
					<xsl:with-param name="name">bonds_type_km</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="bonds_type_km"/></xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
					
					                      
					                      
					                      
					                      <!-- Issue Date  Start-->                              
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">AUCTION_DATE</xsl:with-param>
					<xsl:with-param name="name">issue_date_km_fx_temp2</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="issue_date_km_fx_temp2"/></xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
					<!-- Issue Date End -->    
					
					<!-- Face Value Start -->
					
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
					<xsl:with-param name="prefix">face_value_km_fi</xsl:with-param>
					<xsl:with-param name="name">face_value_km_fi</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="_cur_code"/>&nbsp;
					<xsl:value-of select="_amt"/>
					</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
					                                          <!-- Face Value End-->
					                                         
					<!-- Rate Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
					<xsl:with-param name="name">arate_km_fx_temp2</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="arate_km_fx_temp2"/></xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					 <xsl:with-param name="override-displaymode">view</xsl:with-param>
					      </xsl:call-template>
					
					<!-- Rate End -->
					
					<!-- Debit Account Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_DEBIT_ACCOUNT</xsl:with-param>
					<xsl:with-param name="name">deb_accnt_treasury_bills</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="deb_accnt_treasury_bills_act_name"/></xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					 <xsl:with-param name="override-displaymode">view</xsl:with-param>
					                    </xsl:call-template>                    
					
					<!-- Debit Account End --> 
					
					<!-- Unified Code Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_Unified_Code_KM</xsl:with-param>
					<xsl:with-param name="name">unif_code_treasury_bills</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="unif_code_treasury_bills"/></xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					 <xsl:with-param name="override-displaymode">view</xsl:with-param>     </xsl:call-template>
					<!-- Unified Code End -->
					
					
					<!-- Book Keeper Name Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_Book_Keeper_Name_KM</xsl:with-param>
					<xsl:with-param name="name">book_keep_name_treasury_bills</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="book_keep_name_treasury_bills"/>
					<xsl:value-of select="book_keep_name_line2_treasury_bills"/>
					 </xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					 <xsl:with-param name="override-displaymode">view</xsl:with-param>     </xsl:call-template>
					      
					      
					<!-- Book Keeper Name End -->
					
					<!-- Book Keeper Unified Code Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_Book_Keeper_Unified_KM</xsl:with-param>
					<xsl:with-param name="name">book_keep_code_treasury_bills</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="book_keep_code_treasury_bills"/></xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					 <xsl:with-param name="override-displaymode">view</xsl:with-param>     </xsl:call-template>
					      
					<!-- Book Keeper Unified Code End -->
					       
					<!-- Treasury Bond Email Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
					<xsl:with-param name="name">email_fx_bond_auc</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="email_fx_bond_auc"/></xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>      </xsl:call-template>
					
					<!-- Treasury Bond Email End -->
					
					<!-- Tel Start -->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
					<xsl:with-param name="name">tel_fx_bond_auc</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="tel_fx_bond_auction"/></xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					 <xsl:with-param name="override-displaymode">view</xsl:with-param>     </xsl:call-template>
					
					<!-- Tel End -->    
					
					
					<!-- Treasury Bond Remarks Start-->
					<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
					<xsl:with-param name="name">remarks_bond_auc_treasury_bills</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="remarks_bond_auc_treasury_bills"/></xsl:with-param>
					<xsl:with-param name="cols">35</xsl:with-param>
					<xsl:with-param name="maxlength">140</xsl:with-param>
					<xsl:with-param name="rows">4</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>   
  </xsl:template>
  
  
  <!-- Fix Income Treasury Bills Secondary -->
  
  <xsl:template name="fx-tbss"> 
  <xsl:if test="sub_product_code ='TBSI'">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bills_Secondary</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="treasury_bills_secondary_view"/>
    </xsl:with-param>
    
   </xsl:call-template>
   </xsl:if>
  </xsl:template>
 
  
<xsl:template name="treasury_bills_secondary_view">
 
				<!-- Drowp Down Type Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_Bills_maturity_mkt_req</xsl:with-param>
				<xsl:with-param name="name">bills_maturity_mkt_req</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="bills_maturity_mkt_req"/></xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				               
				
						<!-- Settlement Date  Start-->                                
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
				<xsl:with-param name="name">settle_date</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="settle_date"/></xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				<!-- Settlement Date End -->      
				
				<!-- Face Value Start -->
				
			
				<xsl:call-template name="input-field">
				<xsl:with-param name="prefix">face_value_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="name">face_value_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="face_value_secondary_bond_cur_code"/>&nbsp;
				<xsl:value-of select="face_value_mkt_req_secondary_bills_amt"/>
				</xsl:with-param>
				<xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template> 
				                                                                 
				     <!-- Rate Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
				<xsl:with-param name="name">rate_mkt_req</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="rate_mkt_req"/></xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				              
				              <!-- Rate End -->
				
				  <!-- Debit Account Start -->                                             
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_debit_credit-acc_mkt_req</xsl:with-param>
				<xsl:with-param name="name">debit_acc_mkt_req_act_name</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="debit_acc_mkt_req_act_name"/></xsl:with-param>
				 <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				</xsl:call-template>
				<!-- Debit Account End -->
				
				<!-- Credit Account Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_credit_acc_mkt_req</xsl:with-param>
				<xsl:with-param name="name">credit_acc_mkt_req_act_name</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="credit_acc_mkt_req_act_name"/></xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>                             </xsl:call-template>            
				<!-- Credit Account End -->
				
				<!-- Bills Secondary DropDown Sell / Buye Type Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_Select_sb</xsl:with-param>
				<xsl:with-param name="name">select_sb_bills_secondary</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="select_sb_bills_secondary"/></xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				<!-- Bills Secondary DropDown Sell / Buye Type End -->
				
				<!-- Email Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
				<xsl:with-param name="name">email_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="email_mkt_req_secondary_bills"/></xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				          
				          <!-- Email End -->
				
				<!-- Tel Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
				<xsl:with-param name="name">tel_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="tel_mkt_req_secondary_bills"/></xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				 
				 <!-- Tel End -->
				
				<!-- Remarks Start-->
				<xsl:call-template name="input-field">
				      <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
				       <xsl:with-param name="name">remarks_mkt_req</xsl:with-param>
				       <xsl:with-param name="value"><xsl:value-of select="remarks_mkt_req"/></xsl:with-param>
				       <xsl:with-param name="cols">33</xsl:with-param>
				       <xsl:with-param name="rows">8</xsl:with-param>
				         <xsl:with-param name="override-displaymode">view</xsl:with-param>    
				                               </xsl:call-template>   
				                            
  </xsl:template>
  
  <!-- Fix Income Treasury Bonds Secondary -->
  
    <xsl:template name="fx-tbonds"> 
  <xsl:if test="sub_product_code ='TBSO'">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bonds_Secondary</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="treasury_bonds_secondary_view"/>
    </xsl:with-param>
   </xsl:call-template>
   </xsl:if>
  </xsl:template>
  
				<xsl:template name="treasury_bonds_secondary_view">
				
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">ISS_DATE</xsl:with-param>
				<xsl:with-param name="name">date_issue_tbonds_sec</xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="date_issue_tbonds_sec"/></xsl:with-param>                                                       
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>    
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
				<xsl:with-param name="name">maturity_date_bond_type</xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="maturity_date_bond_type"/></xsl:with-param>                                                       
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>    
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">DEAL_DATE_TBONDS</xsl:with-param>
				<xsl:with-param name="name">date_deal_tbonds_sec</xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="date_deal_tbonds_sec"/></xsl:with-param>                                                       
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param>    
				</xsl:call-template>
				
				 <xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
				<xsl:with-param name="name">date_settle</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="date_settle"/></xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param> 
				</xsl:call-template>
				<!-- Settlement Date End -->
				            
				                   
				<!-- Face Value Startmus -->
				
				 
				
				<xsl:call-template name="input-field">
				  <xsl:with-param name="prefix">face_value_secondary_bond</xsl:with-param>
				  <xsl:with-param name="name">face_value_secondary_bonds</xsl:with-param>
				  <xsl:with-param name="value"><xsl:value-of select="face_value_secondary_bond_cur_code"/>
				  <xsl:value-of select="face_value_secondary_bond_amt"/>
				  </xsl:with-param>
				  <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param> 
				</xsl:call-template>
				                                                <!-- Face Value End-->
				                                               
				                                               <!-- Rate Start -->
				     <!--  <xsl:call-template name="input-field">
				      <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
				      <xsl:with-param name="name">deb_accnt</xsl:with-param>
				      <xsl:with-param name="value"><xsl:value-of select="deb_accnt"/></xsl:with-param>
				      <xsl:with-param name="required">Y</xsl:with-param>
				     <xsl:with-param name="maxsize">34</xsl:with-param>
				     <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				      </xsl:call-template> -->
				
				<!-- Rate End -->
				
				  <!-- Debit Account Start -->                                            
				 
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_debit_credit-acc_mkt_req</xsl:with-param>
				<xsl:with-param name="name">deb_accnt_secondary_bonds</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="deb_accnt_secondary_bonds_act_name"/></xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param> 
				           </xsl:call-template>
				 
				<!-- Debit Account End -->
				
				<!-- Credit Account Startmusa -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_credit_acc_mkt_req</xsl:with-param>
				<xsl:with-param name="name">cred_accnt</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="cred_accnt_act_name"/></xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param> 
				                                  </xsl:call-template>
				                                  
				
				<!-- Bonds Secondary DropDown Sell / Buye Type Start -->
				
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_Select_sb</xsl:with-param>
				<xsl:with-param name="name">select_sb</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="select_sb"/></xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				<xsl:with-param name="override-displaymode">view</xsl:with-param> 
				                             </xsl:call-template>
				                           
				                
				<!-- Unified Code Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_Unified_Code_KM</xsl:with-param>
				<xsl:with-param name="name">unif_code_bonds_secondary</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="unif_code_bonds_secondary"/></xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				 <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				                    </xsl:call-template>
				
				
				<!-- Book Keeper Name Start -->
				      <xsl:call-template name="input-field">
				      <xsl:with-param name="label">XSL_Book_Keeper_Name_KM</xsl:with-param>
				      <xsl:with-param name="name">book_keep_name_bonds_secondary</xsl:with-param>
				      <xsl:with-param name="value"><xsl:value-of select="book_keep_name_bonds_secondary"/></xsl:with-param>
				     <xsl:with-param name="maxsize">34</xsl:with-param>
				     <xsl:with-param name="required">Y</xsl:with-param>
				     <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				     </xsl:call-template>
				     
				     <xsl:call-template name="input-field">
				      <xsl:with-param name="name">book_keep_name_line2_secondary_bond</xsl:with-param>
				      <xsl:with-param name="value"><xsl:value-of select="book_keep_name_line2_secondary_bond"/></xsl:with-param>
				     <xsl:with-param name="maxsize">34</xsl:with-param>
				     <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				                    </xsl:call-template>
				            
				
				<!-- Book Keeper Unified Code Start -->
				      <xsl:call-template name="input-field">
				      <xsl:with-param name="label">XSL_Book_Keeper_Unified_KM</xsl:with-param>
				      <xsl:with-param name="name">book_keep_code_bonds_secondary</xsl:with-param>
				      <xsl:with-param name="value"><xsl:value-of select="book_keep_code_bonds_secondary"/></xsl:with-param>
				     <xsl:with-param name="maxsize">34</xsl:with-param>
				     <xsl:with-param name="required">Y</xsl:with-param>
				     <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				      </xsl:call-template>
				      
				               
				                    
				                    
				<!-- Email Start -->
				      <xsl:call-template name="input-field">
				      <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
				      <xsl:with-param name="name">email_fx_bond_auc_bonds_secondary</xsl:with-param>
				      <xsl:with-param name="value"><xsl:value-of select="email_fx_bond_auc_bonds_secondary"/></xsl:with-param>
				     <xsl:with-param name="maxsize">34</xsl:with-param>
				     <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				      </xsl:call-template>
				
				 
				
				<!-- Tel Start -->
				      <xsl:call-template name="input-field">
				      <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
				      <xsl:with-param name="name">tel_fx_bond_auc_sec</xsl:with-param>
				      <xsl:with-param name="value"><xsl:value-of select="tel_fx_bond_auc_sec"/></xsl:with-param>
				      <xsl:with-param name="override-displaymode">view</xsl:with-param> 
				     <xsl:with-param name="maxsize">34</xsl:with-param>
				      </xsl:call-template>
				
				
				
				<!-- Remarks Start-->
				<xsl:call-template name="textarea-field">
				      <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
				       <xsl:with-param name="name">remarks_bond_auc</xsl:with-param>
				       <xsl:with-param name="value"><xsl:value-of select="remarks_bond_auc"/></xsl:with-param>
				       <xsl:with-param name="cols">33</xsl:with-param>
				       <xsl:with-param name="rows">8</xsl:with-param>
				     <xsl:with-param name="required">Y</xsl:with-param>
				     <xsl:with-param name="override-displaymode">view</xsl:with-param>         
				                               </xsl:call-template>  
                           
                         
 </xsl:template>
  
  <!-- Fix Income Euro Bonds Buying -->
  
  <xsl:template name="fx-eurobuying"> 
  <xsl:if test="sub_product_code ='EBBO'">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_DETAILS_Euro_Bond_Buying</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="treasury_euro_bonds_buying_view"/>
    </xsl:with-param>
   </xsl:call-template>
   </xsl:if>
  </xsl:template>
  
<xsl:template name="treasury_euro_bonds_buying_view">
			
			
			                    <!-- Security Name --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_SECURITY_NAME</xsl:with-param>
                        <xsl:with-param name="name">secure_name_euro_buy</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="secure_name_euro_buy"/></xsl:with-param>
                      <xsl:with-param name="override-displaymode">view</xsl:with-param>
							</xsl:call-template>
                     
                     					<!-- END -->
                     
                                   
                                   <!-- ISIN Number --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_ISIN_NO</xsl:with-param>
                        <xsl:with-param name="name">isin_no_euro_buy</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="isin_no_euro_buy"/></xsl:with-param>
                       <xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
                     
                     					<!-- END -->
                     					
                     		<!-- Face Amount --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_FACE_AMT</xsl:with-param>
                        <xsl:with-param name="name">face_amt_euro_buy</xsl:with-param>
                       <xsl:with-param name="override-displaymode">view</xsl:with-param>
                        <xsl:with-param name="value"><xsl:value-of select="face_amt_euro_buy"/></xsl:with-param>
                       </xsl:call-template>
                     
                     					<!-- END -->	
                     					
                     					<!-- Trade Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">XSL_TRADE_DATE</xsl:with-param>
                           <xsl:with-param name="name">date_trade_euro_buy</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
							<xsl:with-param name="override-displaymode">view</xsl:with-param>
                            <xsl:with-param name="value"><xsl:value-of select="date_trade_euro_buy"/></xsl:with-param>
                           </xsl:call-template>
                           <!-- Trade Date End -->	
                           		
                     				<!-- Settlement Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
                           <xsl:with-param name="name">date_settle_euro_buy</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
							<xsl:with-param name="override-displaymode">view</xsl:with-param>
                           <xsl:with-param name="value"><xsl:value-of select="date_settle_euro_buy"/></xsl:with-param>
                           </xsl:call-template>
                           <!-- Settlement Date End -->	
                           
                           
			<!-- Maturity Date Start-->                            
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
			<xsl:with-param name="name">maturity_date_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="maturity_date_euro_buy"/></xsl:with-param>                                                       
			<xsl:with-param name="fieldsize">small</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			      </xsl:call-template>
			   
			
			<!-- Coupon Start -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_Coupon_euro_buy</xsl:with-param>
			<xsl:with-param name="name">coupon_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="coupon_euro_buy"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			     </xsl:call-template>
			     
			     
			   <!-- DEAL PRICE Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_DEAL_PRICE</xsl:with-param>
                        <xsl:with-param name="name">deal_price_euro_buy</xsl:with-param>
                        <xsl:with-param name="override-displaymode">view</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="deal_price_euro_buy"/></xsl:with-param>
                       </xsl:call-template>              
                         
                         <!-- Settlement Amount --> 
                         
                     <xsl:call-template name="input-field">
                     <xsl:with-param name="prefix">settle_amt_euro_buy</xsl:with-param>
                        <xsl:with-param name="label">XSL_SETTLE_AMT</xsl:with-param>
                        <xsl:with-param name="name">settle_amt_euro_buy</xsl:with-param>
                      <xsl:with-param name="value"><xsl:value-of select="settle_amt_euro_buy"/></xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="settle_amt_euro_buy_cur_code"/>&nbsp;
					<xsl:value-of select="settle_amt_euro_buy_amt"/>
					</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
                     
                     					<!-- END -->
                                         
                    <!-- CounterParty Details Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_NAME</xsl:with-param>
                        <xsl:with-param name="name">counterparty_name_euro_buy</xsl:with-param>
                        <xsl:with-param name="override-displaymode">view</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="counterparty_name_euro_buy"/></xsl:with-param>
                       </xsl:call-template>              
                         
                        
                       <xsl:call-template name="textarea-field">
				     			<xsl:with-param name="label">XSL_COUNTERPARTY_DETAILS</xsl:with-param>	
						        <xsl:with-param name="name">cpty_settle_details_euro_buy</xsl:with-param>
						        <xsl:with-param name="override-displaymode">view</xsl:with-param>
						       	<xsl:with-param name="value"><xsl:value-of select="cpty_settle_details_euro_buy"/></xsl:with-param>					       	
						    </xsl:call-template>    
                                   
                       	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_CONTACT_DETAIL</xsl:with-param>
                        <xsl:with-param name="name">cpty_contact_details_euro_buy</xsl:with-param>
                        <xsl:with-param name="override-displaymode">view</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="cpty_contact_details_euro_buy"/></xsl:with-param>
                       </xsl:call-template>                   
			                         
			                    
			                         
			<!-- Rating Start -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_Rating_euro_buy</xsl:with-param>
			<xsl:with-param name="name">rating_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="rating_euro_buy"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			        </xsl:call-template>
			                           
			                         
			                           
			                           
			<!-- Order Clean Price Radio Button -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XML_ORDER_CLEAN_PRICE</xsl:with-param>
			<xsl:with-param name="name">mrkt_price_fi</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="mrkt_price_fi"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			                </xsl:call-template>
			                           
			
			<xsl:call-template name="input-field">
			<xsl:with-param name="name">other_price</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="other_price"/></xsl:with-param>
			 <xsl:with-param name="override-displaymode">view</xsl:with-param>
			      </xsl:call-template>
			                        
			<!-- Phone Fields Start -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">xsl_Cust_phone_euro_buy</xsl:with-param>
			<xsl:with-param name="name">cust_phone_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="cust_phone_euro_buy"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			      </xsl:call-template>
			
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">xsl_Cust_mob_euro_buy</xsl:with-param>
			<xsl:with-param name="name">cust_mob_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="cust_mob_euro_buy"/></xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			       </xsl:call-template>
			
			                         
			<!-- Account Number -->
			                    
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">xsl_Cust_acc_euro_buy</xsl:with-param>
			<xsl:with-param name="name">cust_acc_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="cust_acc_euro_buy_act_name"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
			                                   
			                                   
			             <!-- Max Cost Start -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="prefix">max_cost_euro_buy</xsl:with-param>
			<xsl:with-param name="name">max_cost_euro_buy</xsl:with-param>
			<xsl:with-param name="label">xsl_Max_cost_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="max_cost_euro_buy_cur_code"/>&nbsp;
			<xsl:value-of select="max_cost_euro_buy_amt"/>
			</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
			
			       <!-- purchased remarks Start-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">xsl_purchased_remarks</xsl:with-param>    
			<xsl:with-param name="name">custody_name_euro_buy</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="custody_name_euro_buy"/></xsl:with-param>
			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			               </xsl:call-template>   
			               
</xsl:template>
  
  <!-- Fix Income Euro Bonds Selling -->
 
   <xsl:template name="fx-euroselling"> 
  <xsl:if test="sub_product_code ='EBSO'">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_DETAILS_EURO_BONDS_SELLING</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="treasury_euro_bonds_selling_view"/>
    </xsl:with-param>
   </xsl:call-template>
   </xsl:if>
  </xsl:template>
  
<xsl:template name="treasury_euro_bonds_selling_view">
		
		 <!-- Security Name --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_SECURITY_NAME</xsl:with-param>
                        <xsl:with-param name="name">secure_name_euro_sell</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="secure_name_euro_sell"/></xsl:with-param>
                      <xsl:with-param name="override-displaymode">view</xsl:with-param>
							</xsl:call-template>
                     
                     					<!-- END -->
                     
                                   
                                   <!-- ISIN Number --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_ISIN_NO</xsl:with-param>
                        <xsl:with-param name="name">isin_no_euro_sell</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="isin_no_euro_sell"/></xsl:with-param>
                       <xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
                     
                     					<!-- END -->
                     					
                     		<!-- Face Amount --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_FACE_AMT</xsl:with-param>
                        <xsl:with-param name="name">face_amt_euro_sell</xsl:with-param>
                       <xsl:with-param name="override-displaymode">view</xsl:with-param>
                        <xsl:with-param name="value"><xsl:value-of select="face_amt_euro_sell"/></xsl:with-param>
                       </xsl:call-template>
                     
                     					<!-- END -->	
                     					
                     					<!-- Trade Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">XSL_TRADE_DATE</xsl:with-param>
                           <xsl:with-param name="name">date_trade_euro_sell</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
							<xsl:with-param name="override-displaymode">view</xsl:with-param>
                            <xsl:with-param name="value"><xsl:value-of select="date_trade_euro_sell"/></xsl:with-param>
                           </xsl:call-template>
                           <!-- Trade Date End -->	
                           		
                     				<!-- Settlement Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
                           <xsl:with-param name="name">date_settle_euro_sell</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
							<xsl:with-param name="override-displaymode">view</xsl:with-param>
                           <xsl:with-param name="value"><xsl:value-of select="date_settle_euro_sell"/></xsl:with-param>
                           </xsl:call-template>
                           <!-- Settlement Date End -->	
                           
		<!-- Maturity Date Start-->                            
		<xsl:call-template name="input-field">
		<xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
		<xsl:with-param name="name">maturity_date_euro_sell</xsl:with-param>
		<xsl:with-param name="size">10</xsl:with-param>
		<xsl:with-param name="maxsize">10</xsl:with-param>
		<xsl:with-param name="required">Y</xsl:with-param>
		<xsl:with-param name="value"><xsl:value-of select="maturity_date_euro_sell"/></xsl:with-param>                                                       
		<xsl:with-param name="fieldsize">small</xsl:with-param>
		<xsl:with-param name="override-displaymode">view</xsl:with-param>
		      </xsl:call-template>
		 
		<!-- Coupon Start -->
		<xsl:call-template name="input-field">
		<xsl:with-param name="label">XSL_Coupon_euro_buy</xsl:with-param>
		<xsl:with-param name="name">coupon_euro_sell</xsl:with-param>
		<xsl:with-param name="value"><xsl:value-of select="coupon_euro_sell"/></xsl:with-param>
		<xsl:with-param name="required">Y</xsl:with-param>
		<xsl:with-param name="maxsize">34</xsl:with-param>
		<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		                            
		  <!-- DEAL PRICE Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_DEAL_PRICE</xsl:with-param>
                        <xsl:with-param name="name">deal_price_euro_sell</xsl:with-param>
                        <xsl:with-param name="override-displaymode">view</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="deal_price_euro_sell"/></xsl:with-param>
                       </xsl:call-template>              
                         
                         <!-- Settlement Amount --> 
                         
                     <xsl:call-template name="input-field">
                     <xsl:with-param name="prefix">settle_amt_euro_sell</xsl:with-param>
                        <xsl:with-param name="label">XSL_SETTLE_AMT</xsl:with-param>
                        <xsl:with-param name="name">settle_amt_euro_sell</xsl:with-param>
                      <xsl:with-param name="value"><xsl:value-of select="settle_amt_euro_sell"/></xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="settle_amt_euro_sell_cur_code"/>&nbsp;
					<xsl:value-of select="settle_amt_euro_sell_amt"/>
					</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>
                     
                     					<!-- END -->
                                         
                    <!-- CounterParty Details Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_NAME</xsl:with-param>
                        <xsl:with-param name="name">counterparty_name_euro_sell</xsl:with-param>
                        <xsl:with-param name="override-displaymode">view</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="counterparty_name_euro_sell"/></xsl:with-param>
                       </xsl:call-template>              
                         
                        
                       <xsl:call-template name="textarea-field">
				     			<xsl:with-param name="label">XSL_COUNTERPARTY_DETAILS</xsl:with-param>	
						        <xsl:with-param name="name">cpty_settle_details_euro_sell</xsl:with-param>
						        <xsl:with-param name="override-displaymode">view</xsl:with-param>
						       	<xsl:with-param name="value"><xsl:value-of select="cpty_settle_details_euro_sell"/></xsl:with-param>					       	
						    </xsl:call-template>    
                                   
                       	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_CONTACT_DETAIL</xsl:with-param>
                        <xsl:with-param name="name">cpty_contact_details_euro_sell</xsl:with-param>
                        <xsl:with-param name="override-displaymode">view</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="cpty_contact_details_euro_sell"/></xsl:with-param>
                       </xsl:call-template> 
                                                  
		<!-- Rating Start -->
		<xsl:call-template name="input-field">
		<xsl:with-param name="label">XSL_Rating_euro_buy</xsl:with-param>
		<xsl:with-param name="name">rating_euro_sell</xsl:with-param>
		<xsl:with-param name="value"><xsl:value-of select="rating_euro_sell"/></xsl:with-param>
		<xsl:with-param name="required">Y</xsl:with-param>
		<xsl:with-param name="maxsize">34</xsl:with-param>
		<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		
		                       
		                      
		                      <!-- Order Clean Price Radio Button -->
		          
		          <xsl:call-template name="input-field">
		<xsl:with-param name="label">XML_ORDER_CLEAN_PRICE</xsl:with-param>
		<xsl:with-param name="name">mrkt_price_fi_sell</xsl:with-param>
		<xsl:with-param name="value"><xsl:value-of select="mrkt_price_fi_sell"/></xsl:with-param>
		<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		
	        <xsl:call-template name="input-field">
			<xsl:with-param name="name">other_price_sell</xsl:with-param>
		<xsl:with-param name="value"><xsl:value-of select="other_price_sell"/></xsl:with-param>
		<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		            
		                   
		    <!-- Phone Fields Start -->
		  <xsl:call-template name="input-field">
		  <xsl:with-param name="label">xsl_Cust_phone_euro_buy</xsl:with-param>
		  <xsl:with-param name="name">cust_phone_euro_sell</xsl:with-param>
		  <xsl:with-param name="value"><xsl:value-of select="cust_phone_euro_sell"/></xsl:with-param>
		 <xsl:with-param name="maxsize">34</xsl:with-param>
		 <xsl:with-param name="override-displaymode">view</xsl:with-param>
		      </xsl:call-template>
		
		<xsl:call-template name="input-field">
		  <xsl:with-param name="label">xsl_Cust_mob_euro_buy</xsl:with-param>
		  <xsl:with-param name="name">cust_mob_euro_sell</xsl:with-param>
		  <xsl:with-param name="value"><xsl:value-of select="cust_mob_euro_sell"/></xsl:with-param>
		 <xsl:with-param name="maxsize">34</xsl:with-param>
		 <xsl:with-param name="required">Y</xsl:with-param>
		 <xsl:with-param name="override-displaymode">view</xsl:with-param>
		   </xsl:call-template>
		   
		               
		       
		<!-- Account Number -->
		    
		<xsl:call-template name="input-field">
		<xsl:with-param name="label">xsl_Cust_acc_euro_buy</xsl:with-param>
		<xsl:with-param name="name">cust_acc_euro_sell</xsl:with-param>
		<xsl:with-param name="value"><xsl:value-of select="cust_acc_euro_sell_act_name"/></xsl:with-param>
		 <xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		
		                                   
		             <!-- Max Cost Start -->
		<xsl:call-template name="input-field">
		<xsl:with-param name="prefix">max_cost_euro_sell</xsl:with-param>
		<xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
		<xsl:with-param name="name">max_cost_euro_sell</xsl:with-param>
		<xsl:with-param name="value"><xsl:value-of select="max_cost_euro_sell_cur_code"/>&nbsp;
		<xsl:value-of select="max_cost_euro_sell_amt"/>
		</xsl:with-param>
		<xsl:with-param name="override-displaymode">view</xsl:with-param>
		</xsl:call-template>
		                  
		
</xsl:template> 
  
  
  <!-- Secure Email Shares Subscribtion -->
  
   <xsl:template name="fx-sharesub"> 
  <xsl:if test="sub_product_code ='SSUB'">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_SHARE_SUB</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="se-share-subs-view"/>
    </xsl:with-param>
   </xsl:call-template>
   </xsl:if>
  </xsl:template>
  
<xsl:template name="se-share-subs-view">
  
			<!--Ordering Account-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SSUBS_ORDERING_ACCOUNT</xsl:with-param>
			<xsl:with-param name="name">share_order_acc</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="share_order_acc"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
			
			
			<!-- Full Name -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_FULL_NAME_SSUBS</xsl:with-param>
			<xsl:with-param name="name">ssubs_name</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="ssubs_name"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
			
			
				<!-- Address -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_ADDRESS</xsl:with-param>
			<xsl:with-param name="name">shares_address</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_address"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
			
				<xsl:call-template name="input-field">
			<xsl:with-param name="name">shares_address_line_2</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_address_line_2"/></xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			    </xsl:call-template>
			     
			
			<!-- Telephone Number -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_TEL_NUMBER</xsl:with-param>
			<xsl:with-param name="name">shares_tel_num</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_tel_num"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			     </xsl:call-template>
			
			
			<!-- Unified Code-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_UNIFIED_CODE_SHARES</xsl:with-param>
			<xsl:with-param name="name">shares_uni_code</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_uni_code"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			     </xsl:call-template>
			
			
			<!-- Stock Name-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_STOCK_NAME</xsl:with-param>
			<xsl:with-param name="name">shares_stock_name</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_stock_name"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			     </xsl:call-template>
			     
			<!-- Stock Symbol-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_STOCK_SYMBOL</xsl:with-param>
			<xsl:with-param name="name">shares_stock_symbol</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_stock_symbol"/></xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			    </xsl:call-template>
			
			
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">CURRENCY</xsl:with-param>
			<xsl:with-param name="name">currency_shares</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="se_cur_code"/></xsl:with-param>
			 <xsl:with-param name="override-displaymode">view</xsl:with-param>   
			    </xsl:call-template>
			
			
			<!-- Total Subscription Amount -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_SUBSC_AMOUNT</xsl:with-param>
			<xsl:with-param name="name">shares_total_sub_amt</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_total_sub_amt"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			    </xsl:call-template>
			
			
			<!-- Capital Increase -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_CAPITAL_INCREASE</xsl:with-param>
			<xsl:with-param name="name">capital_incr</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="capital_incr"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			 <xsl:with-param name="override-displaymode">view</xsl:with-param>
			     </xsl:call-template>
			
			
			
			<!-- Subscribe Number of Shares-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_SUBSCRIBE_NUMBER</xsl:with-param>
			<xsl:with-param name="name">no_share_sub</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="no_share_sub"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			      </xsl:call-template>
			
			
			
			<!-- Paid Amount-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_PAID_AMOUNT</xsl:with-param>
			<xsl:with-param name="name">paid_amt</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="paid_amt"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			    </xsl:call-template>
			    
			    
			    
			<!-- Method of Payment-->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SHARES_PAYMENT_METHOD</xsl:with-param>
			<xsl:with-param name="name">shares_paymt_method</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="shares_paymt_method"/></xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
			 <xsl:with-param name="override-displaymode">view</xsl:with-param>
			      </xsl:call-template>
			 
				
			<!-- Customer Unicode -->
			
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SSUBS_CUSTOMER_UNICODE</xsl:with-param>
			<xsl:with-param name="name">share_cust_unicode</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="share_cust_unicode"/></xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>
			
			
			   <!-- Remarks -->
			<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_SSUBS_REMARKS</xsl:with-param>	
			<xsl:with-param name="name">share_remarks</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="share_remarks"/></xsl:with-param>
			<xsl:with-param name="cols">35</xsl:with-param>
			<xsl:with-param name="rows">4</xsl:with-param>
			<xsl:with-param name="maxlines">4</xsl:with-param>
			<xsl:with-param name="maxlength">140</xsl:with-param>
			<xsl:with-param name="swift-validate">Y</xsl:with-param>
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>  
  
  </xsl:template>
  

  <!-- End Forms -->
  
  <xsl:template name="se-general-details">
   <!-- Hidden fields. -->
   <div>
    <xsl:call-template name="hidden-field">
     <xsl:with-param name="name">ref_id</xsl:with-param>
    </xsl:call-template>
    <!-- Don't display this in unsigned mode. -->
    <xsl:if test="$displaymode='edit'">
     <xsl:call-template name="hidden-field">
      <xsl:with-param name="name">appl_date</xsl:with-param>
     </xsl:call-template>
    </xsl:if>
   </div>
   
   <!--  System ID. -->
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_GENERALDETAILS_REF_ID</xsl:with-param>
    <xsl:with-param name="id">general_ref_id_view</xsl:with-param>
    <xsl:with-param name="value" select="ref_id" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   
   <!--  Application date. -->
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_GENERALDETAILS_APPLICATION_DATE</xsl:with-param>
    <xsl:with-param name="id">appl_date_view</xsl:with-param>
    <xsl:with-param name="value" select="appl_date" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>

   <xsl:call-template name="input-field">
	<xsl:with-param name="label">XSL_PRODUCT_TYPE</xsl:with-param>			
	<xsl:with-param name="name">product_type</xsl:with-param>
	<xsl:with-param name="value"><xsl:value-of select="localization:getDecode($language, 'N047', sub_product_code[.])"/></xsl:with-param>
	<xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>

   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_PARTIESDETAILS_ENTITY</xsl:with-param>
    <xsl:with-param name="id">general_entity_view</xsl:with-param>
    <xsl:with-param name="value" select="entity" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   


   
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_PARTIESDETAILS_BANK_NAME</xsl:with-param>
    <xsl:with-param name="id">issuing_bank_name_view</xsl:with-param>
    <xsl:with-param name="value" select="issuing_bank/name" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   

   
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_PARTIESDETAILS_CUST_REFERENCE</xsl:with-param>
    <xsl:with-param name="id">issuing_bank_abbv_name_view</xsl:with-param>
    <xsl:with-param name="value" select="issuing_bank_abbv_name" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   

   
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">UPLOAD_FILE_TYPE</xsl:with-param>
    <xsl:with-param name="id">upload_file_type_view</xsl:with-param>
    <xsl:with-param name="value" select="upload_file_type" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   

   
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_ACCOUNT_LABEL</xsl:with-param>
    <xsl:with-param name="id">margin_account_view</xsl:with-param>
    <xsl:with-param name="value" select="margin_account" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>  

   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_PARTIESDETAILS_FT_AMT_LABEL</xsl:with-param>
    <xsl:with-param name="id">se_amt</xsl:with-param>
    <xsl:with-param name="value" select="se_amt" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_ACCOUNT_LABEL</xsl:with-param>
    <xsl:with-param name="id">applicant_act_name</xsl:with-param>
    <xsl:with-param name="value" select="applicant_act_name" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_HEADER_FREE_FORMAT</xsl:with-param>
    <xsl:with-param name="id">free_format_text</xsl:with-param>
    <xsl:with-param name="value" select="free_format_text" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   
   
   
   
   
   
   

 
<!--        <xsl:variable name="tmpFileTpe"><xsl:value-of select="upload_file_type"></xsl:value-of></xsl:variable>
       <xsl:value-of select="$tmpFileTpe"></xsl:value-of>
       <xsl:call-template name="select-field">
        <xsl:with-param name="label">UPLOAD_FILE_TYPE</xsl:with-param>
        <xsl:with-param name="name">upload_file_type</xsl:with-param>
			<xsl:with-param name="options">
				<xsl:for-each select="upload_file_type">
					<option>
					<xsl:attribute name="value"><xsl:value-of select="."></xsl:value-of></xsl:attribute>
					 <xsl:value-of select="." />
					</option>
				</xsl:for-each>
			</xsl:with-param>
		</xsl:call-template> -->

<!--      
       <xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_ACCOUNT_LABEL</xsl:with-param>
			<xsl:with-param name="name">margin_account</xsl:with-param>
			<xsl:with-param name="button-type">account</xsl:with-param>
			<xsl:with-param name="type">account</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>
			<xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>  -->
      
		<!-- SECURE EMAIL - MUTUAL FUND REGISTRATION (START) -->
		<xsl:if test="(product_code[.='SE'] and sub_product_code[.='MFREG'])">
		
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_NUMBER</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_number</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_NAME</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_name</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_ADDRESS</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_address</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_NAME_ARABIC</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_name_arabic</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_ADDRESS_ARABIC</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_address_arabic</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_EMAIL</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_email</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_MAILING_ADDRESS</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_mailing_address</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CITY</xsl:with-param>			
			<xsl:with-param name="name">mf_city</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language, '*', 'SE', 'C101', mf_city)"/></xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_ZIPCODE</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_zip_code</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_SECTOR</xsl:with-param>			
			<xsl:with-param name="name">mf_sector</xsl:with-param>
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language, '*', 'SE', 'C100', mf_sector)"/></xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_CR_NUMBER</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_cr_number</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_CR_PLACE_ISSUANCE</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_cr_place_issuance</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_CR_DATE</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_cr_issuance_date</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CITIZENSHIP_COUNTRY</xsl:with-param>			
			<xsl:with-param name="name">mf_citizenship_country</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language, '*', '*', 'C006', mf_citizenship_country)"/></xsl:with-param>
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_STATEMENT_FREQUENCY</xsl:with-param>			
			<xsl:with-param name="name">mf_statement_frequency</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language, '*', 'SE', 'C099', mf_statement_frequency)"/></xsl:with-param>	   
		</xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_MF_CUSTOMER_BRANCH</xsl:with-param>			
			<xsl:with-param name="name">mf_customer_branch</xsl:with-param>					   
			<xsl:with-param name="required">Y</xsl:with-param>		
			<xsl:with-param name="fieldsize">x-medium</xsl:with-param>			 
			<xsl:with-param name="override-displaymode">view</xsl:with-param>	   
		</xsl:call-template>
		
		</xsl:if>
		<!-- SECURE EMAIL - MUTUAL FUND REGISTRATION (END) -->
   
  </xsl:template>
  
  
  
  </xsl:stylesheet>