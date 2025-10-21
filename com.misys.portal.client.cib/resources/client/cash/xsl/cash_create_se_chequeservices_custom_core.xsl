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
<!DOCTYPE xsl:stylesheet [
	<!ENTITY nbsp "&#160;">
]>

<xsl:stylesheet 
  version="1.0" 
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
  xmlns:securityCheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
  xmlns:jetspeed="xalan://com.misys.portal.core.util.JetspeedResources"
  exclude-result-prefixes="localization securityCheck jetspeed">

		<xsl:include href="../../../Audit/audittrail.xsl"/>


<!-- 
   SE TNX 
  -->
  <xsl:param name="rundata"/>
  <xsl:param name="option"/>
  <xsl:param name="language">en</xsl:param>
  <xsl:param name="mode">DRAFT</xsl:param>
  <xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
  <xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
  <xsl:param name="product-code">SE</xsl:param>
  <xsl:param name="main-form-name">fakeform1</xsl:param>
  <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/SecureEmailScreen</xsl:param>

  <xsl:template match="se_tnx_record"> 
   <!-- Preloader -->
   <xsl:call-template name="loading-message"/>
 
   <div>
    <!-- Form #0 : Main Form -->
    <xsl:call-template name="form-wrapper">
     <xsl:with-param name="name" select="$main-form-name"/>
     <xsl:with-param name="validating">Y</xsl:with-param>
     <xsl:with-param name="content">
	     <xsl:call-template name="menu">	     	
	     	<xsl:with-param name="show-template">N</xsl:with-param>    	     	
	     	<xsl:with-param name="show-return">Y</xsl:with-param>   	     	
	     	<xsl:with-param name="show-save">Y</xsl:with-param>  	     	
	     </xsl:call-template>     
	     
	     <!-- Reauthentication -->
		 <xsl:call-template name="server-message">
		 		<xsl:with-param name="name">server_message</xsl:with-param>
		 		<xsl:with-param name="content"><xsl:value-of select="message"/></xsl:with-param>
		 		<xsl:with-param name="appendClass">serverMessage</xsl:with-param>
		 </xsl:call-template>		 
		 <xsl:call-template name="reauthentication" />
	     <xsl:apply-templates select="cross_references" mode="hidden_form"/>
	     <xsl:call-template name="hidden-fields-se"/>	     
	     <xsl:call-template name="general-details" />
	   
	   
	   <!-- START FORM TEMPLATES CALL-->
	   <xsl:if test="securityCheck:hasPermission($rundata,'se_sspot_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_sspot_access')">
	     <div id="se_spot_section">
	     <xsl:if test="$displaymode='edit'">
	     <xsl:call-template name="fx-spot-details"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="fx-spot-view-details"/>
	     </xsl:if>
	    </xsl:if>
	   
	   <xsl:if test="securityCheck:hasPermission($rundata,'se_sswap_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_sswap_access')">  
	     <div id="se_derivative_swap_section">
	     <xsl:if test="$displaymode='edit'">
	     <xsl:call-template name="fx-derivative-details"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="fx-derivative-view-details"/>
	     </xsl:if>
	   </xsl:if>
	   
	   <xsl:if test="securityCheck:hasPermission($rundata,'se_sfwd_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_sfwd_access')">
	     <div id="se_derivate_fwd_section">
	     <xsl:if test="$displaymode='edit'">
	     <xsl:call-template name="fx-derivative-fwd-details"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="fx-derivative-fwd-view-details"/>
	     </xsl:if>
	     </xsl:if>
	     
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_del_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_del_access')">
	     <div id="fx_derivative_del_opt_section">
	     <xsl:if test="$displaymode='edit'">
	    <xsl:call-template name="fx-derivative-del-opt-details"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="fx-derivative-del-opt-view-details"/>
	     </xsl:if>
	    </xsl:if>
	    
	    <xsl:if test="securityCheck:hasPermission($rundata,'se_tbia_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_tbia_access')">
	     <div id="treasury_bills_fi">
	     <xsl:if test="$displaymode='edit'">
	    <xsl:call-template name="treasury_bills"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="treasury_view_bills"/>
	     </xsl:if>
	   </xsl:if>
	   <xsl:if test="securityCheck:hasPermission($rundata,'se_tboa_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_tboa_access')">
	   <div id="treasury_bonds_fi">
	     <xsl:if test="$displaymode='edit'">
	     <xsl:call-template name="treasury_bonds"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="treasury_bonds_view"/>
	     </xsl:if>
	   </xsl:if>
	   
	   <xsl:if test="securityCheck:hasPermission($rundata,'se_tbsi_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_tbsi_access')">
	   <div id="treasury_bills_secondary_fi">
	     <xsl:if test="$displaymode='edit'">
		     <xsl:call-template name="treasury_bills_secondary"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="treasury_bills_secondary_view"/>
	     </xsl:if>
	     </xsl:if>
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_tbso_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_tbso_access')">
	     <div id="treasury_bonds_secondary_fi">
	     <xsl:if test="$displaymode='edit'">
		  <xsl:call-template name="treasury_bonds_secondary"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="treasury_bonds_secondary_view"/>
	     </xsl:if>
	   </xsl:if>
	   <xsl:if test="securityCheck:hasPermission($rundata,'se_ebbo_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_ebbo_access')">
	    <div id="treasury_euro_bonds_buying_fi">
	     <xsl:if test="$displaymode='edit'">
		  <xsl:call-template name="treasury_euro_bonds_buying"/>
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="treasury_euro_bonds_buying_view"/>
	     </xsl:if>
	     </xsl:if>
	    
	    <xsl:if test="securityCheck:hasPermission($rundata,'se_ebso_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_ebso_access')">
	      <div id="treasury_euro_bonds_selling_fi">
	     <xsl:if test="$displaymode='edit'">
		  <xsl:call-template name="treasury_euro_bonds_selling"/>		
	     </xsl:if>		     	     
	     </div>
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="treasury_euro_bonds_selling_view"/>
	     </xsl:if>
	     </xsl:if>
	     
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_ssub_access') or securityCheck:hasPermission($rundata,'tradeadmin_se_ssub_access')">
	   <div id="se_share_subs">
	     <xsl:if test="$displaymode='edit'">
		  <xsl:call-template name="se-share-subs"/>
	     </xsl:if>		     	     
	     </div> 
	     <xsl:if test="$displaymode='view'">
	     <xsl:call-template name="se-share-subs-view"/>
	     </xsl:if>
	      </xsl:if>
	 <!-- END FORM TEMPLATES CALL-->
	 <div id="fileuploadse">
	 <xsl:if test="$displaymode = 'edit' or ($displaymode != 'edit' and $mode = 'UNSIGNED')">
    			<xsl:call-template name="attachments-file-dojo">
    			<xsl:with-param name="callback">misys.toggleFields(misys._config.customerBanksMT798Channel[dijit.byId("issuing_bank_abbv_name")] == true &amp;&amp; misys.hasAttachments() &amp;&amp; dijit.byId("adv_send_mode").get("value") == '01', null, ["delivery_channel"], false, false)</xsl:with-param>
    		    <xsl:with-param name="title-size">35</xsl:with-param>
    		    <xsl:with-param name="required">Y</xsl:with-param>
    			</xsl:call-template>
    </xsl:if>
    </div>
	     	  
	     	
  
   
    <div class="disclaimer">
     <h2><xsl:value-of select="jetspeed:getString('DISCLAIMER_HEADING')"/></h2>
     <p><xsl:value-of select="jetspeed:getString('SE_DISCLAIMER')"/></p>
    </div>
   
    	    
	     	    
     </xsl:with-param>
    </xsl:call-template>
    
    <!-- The form that is submitted -->
    <xsl:call-template name="realform"/>

    <!-- Display common menu, this time outside the form -->
    <xsl:call-template name="menu">
	     	<xsl:with-param name="second-menu">Y</xsl:with-param>
	     	<xsl:with-param name="show-template">N</xsl:with-param>   
	     	<xsl:with-param name="show-return">Y</xsl:with-param>     
	     	<xsl:with-param name="show-save">Y</xsl:with-param> 
	</xsl:call-template>  
   </div> 
   
    <!-- Audit Trail -->
	<xsl:call-template name="audittrail"/>
	
   <!-- Javascript and Dojo imports  -->
   <xsl:call-template name="js-imports"/>
  </xsl:template>
 
 
 
 
  <!--
   General Details Fieldset. 
   -->
  <xsl:template name="general-details">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
    <xsl:with-param name="content">
      <xsl:call-template name="se-general-details"/>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
  
  

<!-- Custom Template For Amount & Currency Start -->
  <xsl:template name="amt-details-custom">
   <xsl:param name="prefix"/>
   <xsl:param name="label"/>
   <xsl:param name="currency-readonly">N</xsl:param>
   <xsl:param name="show-button">Y</xsl:param>
     <xsl:call-template name="currency-field">
      <xsl:with-param name="label" select="$label"/>
      <xsl:with-param name="currency-readonly" select="$currency-readonly"/>
      <xsl:with-param name="show-button" select="$show-button"/>
      <xsl:with-param name="product-code"><xsl:value-of select="$prefix"/></xsl:with-param>
      <xsl:with-param name="required">Y</xsl:with-param>
     </xsl:call-template>
  </xsl:template>
 <!-- Custom Template For Amount & Currency End -->
  
  <!--  Start Custom Template For Curreny ReadOnly and Amount Inputable -->
  <xsl:template name="amt-details-custom-ccy-amt-fk">
   <xsl:param name="prefix"/>
   <xsl:param name="label"/>
   <xsl:param name="currency-readonly" />
     <xsl:call-template name="currency-field">
      <xsl:with-param name="label" select="$label"/>
      <xsl:with-param name="currency-readonly" select="$currency-readonly"/>
      <xsl:with-param name="show-button">N</xsl:with-param>
      <xsl:with-param name="product-code"><xsl:value-of select="$prefix"/></xsl:with-param>
      <xsl:with-param name="required">Y</xsl:with-param>
     </xsl:call-template>
  </xsl:template>
  <!-- Start Custom Template For Curreny ReadOnly and Amount Inputable -->
  
  <!-- Custom Template For Amount & Currency Start -->
  <xsl:template name="amt-details-custom_cur">
   <xsl:param name="prefix"/>
   <xsl:param name="label"/>
   <xsl:param name="currency-readonly">N</xsl:param>
   <xsl:param name="show-button">Y</xsl:param>
     <xsl:call-template name="currency-field">
      <xsl:with-param name="label" select="$label"/>
      <xsl:with-param name="currency-readonly" select="$currency-readonly"/>
      <xsl:with-param name="show-button" select="$show-button"/>
      <xsl:with-param name="product-code"><xsl:value-of select="$prefix"/></xsl:with-param>
      <xsl:with-param name="required">N</xsl:with-param>
     </xsl:call-template>
  </xsl:template>
 <!-- Custom Template For Amount & Currency End -->
  
  
   <!-- Custom Template For Amount & Currency Start -->
  <xsl:template name="amt-details-custom_currency_only">
   <xsl:param name="prefix"/>
   <xsl:param name="label"/>
   <xsl:param name="currency-readonly">N</xsl:param>
   <xsl:param name="show-button">Y</xsl:param>
     <xsl:call-template name="currency-field">
      <xsl:with-param name="label" select="$label"/>
      <xsl:with-param name="currency-readonly" select="$currency-readonly"/>
      <xsl:with-param name="show-button" select="$show-button"/>
      <xsl:with-param name="product-code"><xsl:value-of select="$prefix"/></xsl:with-param>
      <xsl:with-param name="required">N</xsl:with-param>
      <xsl:with-param name="show-amt">N</xsl:with-param>
     </xsl:call-template>
  </xsl:template>
 <!-- Custom Template For Amount & Currency End -->
 
 
 
  
    	<!-- Bank Details Start -->
  <xsl:template name="upload-bank-details">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_BANK_DETAILS</xsl:with-param>
    <xsl:with-param name="content">
        <xsl:call-template name="main-bank-selectbox">
	        <xsl:with-param name="main-bank-name">issuing_bank</xsl:with-param>
	        <xsl:with-param name="sender-name">applicant</xsl:with-param>
	        <xsl:with-param name="sender-reference-name">applicant_reference</xsl:with-param>
       </xsl:call-template>
       <xsl:call-template name="customer-reference-selectbox">
        <xsl:with-param name="main-bank-name">issuing_bank</xsl:with-param>
        <xsl:with-param name="sender-name">applicant</xsl:with-param>
        <xsl:with-param name="sender-reference-name">applicant_reference</xsl:with-param>        
       </xsl:call-template> 
     	<xsl:if test="$displaymode='edit'">
       		   <xsl:call-template name="hidden-field">
			       	<xsl:with-param name="name">issuing_bank_customer_reference_temp</xsl:with-param>
			       	<xsl:with-param name="value"><xsl:value-of select="issuing_bank/reference"/></xsl:with-param>
		       </xsl:call-template>
       	</xsl:if>
    </xsl:with-param>
   </xsl:call-template>
   <!-- <xsl:call-template name="free-format-message" /> -->
  </xsl:template>
  	
  	<!-- Bank Details End -->
  
  
  <xsl:template name="se-general-details">
  
  <xsl:call-template name="input-field">
     	<xsl:with-param name="label">BANK_LABEL</xsl:with-param>	
		<xsl:with-param name="fieldsize">small</xsl:with-param>
  			<xsl:with-param name="id">issuing_bank_name_view</xsl:with-param>
  			<xsl:with-param name="value" select="issuing_bank/name" />
  			<xsl:with-param name="override-displaymode">view</xsl:with-param>
	</xsl:call-template>
	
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
    <xsl:with-param name="id">ref_id_view</xsl:with-param>
    <xsl:with-param name="value" select="ref_id" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
   
    <xsl:if test="$displaymode='view' and cust_ref_id[.!=' ']">
   <xsl:call-template name="input-field">
     <xsl:with-param name="label">XSL_GENERALDETAILS_CUST_REF_ID</xsl:with-param>
     <xsl:with-param name="name">cust_ref_id</xsl:with-param>
     <xsl:with-param name="value" select="cust_ref_id"/>
   </xsl:call-template>
   </xsl:if>   
   
   <!--  Application date. -->
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_GENERALDETAILS_APPLICATION_DATE</xsl:with-param>
    <xsl:with-param name="id">appl_date_view</xsl:with-param>
    <xsl:with-param name="value" select="appl_date" />
    <xsl:with-param name="override-displaymode">view</xsl:with-param>
   </xsl:call-template>
	
	
	
	<!-- KM Musani -->
				
							
	
	<!-- Entity & Account Start -->
		 <xsl:call-template name="entity-field">
		    <xsl:with-param name="required">Y</xsl:with-param>
		    <xsl:with-param name="button-type">entity</xsl:with-param>
		    <xsl:with-param name="prefix">applicant</xsl:with-param>
	    </xsl:call-template>	 
	<!--     			   
    	<xsl:call-template name="user-account-field">
	     	<xsl:with-param name="label">XSL_SE_ACT_NO_LABEL</xsl:with-param>			
		    <xsl:with-param name="name">applicant</xsl:with-param>
		    <xsl:with-param name="entity-field">entity</xsl:with-param>
		    <xsl:with-param name="dr-cr">debit</xsl:with-param>
		    <xsl:with-param name="show-product-types">N</xsl:with-param>
		   <xsl:with-param name="product_types">FT:INT</xsl:with-param> 
		   <xsl:with-param name="required">Y</xsl:with-param>				
		   <xsl:with-param name="value"><xsl:value-of select="applicant_act_name"/></xsl:with-param>	   
    	</xsl:call-template>
    	
    	 -->
  	<!-- Entity & Account End -->
	<xsl:choose>
	<xsl:when test="$displaymode='edit'">
	<!-- Type Start -->
	<xsl:call-template name="select-field">
      	<xsl:with-param name="label">XSL_SE_TYPE_FK</xsl:with-param>
      	<xsl:with-param name="name">type_se</xsl:with-param>
      	<xsl:with-param name="required">Y</xsl:with-param>
      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
      	<xsl:with-param name="options">			
			<xsl:if test="securityCheck:hasPermission($rundata,'se_sspot_access')">
			<option>
	     		<xsl:attribute name="value">01</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FX_SPOT_SE')"/> 
	     	</option>
	     	</xsl:if>
	     	<xsl:if test="securityCheck:hasPermission($rundata,'se_deri_access')">
	     	<option>
	     		<xsl:attribute name="value">02</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DERIVATIVE_SE')"/> 
	     	</option>
	     	</xsl:if>
	     	
	     	<xsl:if test="securityCheck:hasPermission($rundata,'se_fxin_access')">
	     	<option>
	     		<xsl:attribute name="value">03</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FIXED_INCOME_SE')"/> 
	     	</option>
	     	</xsl:if>
	     	<xsl:if test="securityCheck:hasPermission($rundata,'se_ssub_access')">
	     	<option>
	     		<xsl:attribute name="value">04</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_SHARE_SSUBS_MAIN')"/> 
	     	</option>
			</xsl:if>
		</xsl:with-param>
	</xsl:call-template>
	</xsl:when>
	<xsl:otherwise>
			<xsl:call-template name="input-field">
      			 <xsl:with-param name="label">XSL_SE_TYPE_FK</xsl:with-param>
      			 <xsl:with-param name="id">type_se</xsl:with-param>
      			 <xsl:with-param name="value"><xsl:value-of select="localization:getDecode($language, 'N047', sub_product_code[.])"/></xsl:with-param>
      			 <xsl:with-param name="override-displaymode">view</xsl:with-param>
     		</xsl:call-template> 
		</xsl:otherwise>
	</xsl:choose>
		<!-- Type End -->
	<xsl:if test="$displaymode='edit'">
	<!-- Derivative Sub Type Start -->
	<div id="se_sub_type">
	<xsl:call-template name="select-field">
      	<xsl:with-param name="label">XSL_SE_SUB_TYPE_FK</xsl:with-param>
      	<xsl:with-param name="name">type_sub_se</xsl:with-param>
      	<xsl:with-param name="required">N</xsl:with-param>
      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
      	<xsl:with-param name="options">
      	<xsl:if test="securityCheck:hasPermission($rundata,'se_sswap_access')">			
			<option>
	     		<xsl:attribute name="value">01</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DERI_SWAP_SE')"/> 
	     	</option>
	     	</xsl:if>
	     	<xsl:if test="securityCheck:hasPermission($rundata,'se_sfwd_access')">
	     	<option>
	     		<xsl:attribute name="value">02</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DERI_FORWARD_SE')"/> 
	     	</option>
	     	</xsl:if>
	     	<xsl:if test="securityCheck:hasPermission($rundata,'se_del_access')">
	     	<option>	     	
	     		<xsl:attribute name="value">03</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_DERI_DELIV_SE')"/> 
	     	</option>
	     	</xsl:if>
			
		</xsl:with-param>
	</xsl:call-template>
	</div>
	<!-- Derivative Sub Type End -->

	<!-- Fixed Income Sub Type Start -->
	<div id="se_sub_type_fi">
	<xsl:call-template name="select-field">
      	<xsl:with-param name="label">XSL_SE_SUB_TYPE_FK</xsl:with-param>
      	<xsl:with-param name="name">type_sub_se_fi</xsl:with-param>
      	<xsl:with-param name="required">N</xsl:with-param>
      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
      	<xsl:with-param name="options">			
      	<xsl:if test="securityCheck:hasPermission($rundata,'se_tbia_access')">
			<option>
	     		<xsl:attribute name="value">01</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FIXED_TBIA')"/> 
	     	</option>
	     </xsl:if>
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_tboa_access')">
	     	<option>
	     		<xsl:attribute name="value">02</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FIXED_TBOA')"/> 
	     	</option>
	     </xsl:if>
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_tbsi_access')">
	     	<option>
	     		<xsl:attribute name="value">03</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FIXED_TBSI')"/> 
	     	</option>
	     </xsl:if>
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_tbso_access')">
	     	<option>
	     		<xsl:attribute name="value">04</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FIXED_TBSO')"/> 
	     	</option>
	     </xsl:if>
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_ebbo_access')">
	     	<option>
	     		<xsl:attribute name="value">05</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FIXED_EBBO')"/> 
	     	</option>
	     </xsl:if>
	     <xsl:if test="securityCheck:hasPermission($rundata,'se_ebso_access')">
	     	<option>
	     		<xsl:attribute name="value">06</xsl:attribute>     		
	     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_FIXED_EBSO')"/> 
	     	</option>	     		
	     </xsl:if>
		</xsl:with-param>
	</xsl:call-template>
	</div>
	<!-- Fixed Income Sub Type End -->
  	</xsl:if>
   </xsl:template>
  

  
  
  
  
  	<!-- for disclaimers -->
  
  <!--
   SE Realform.
   -->
  <xsl:template name="realform">
   <xsl:call-template name="form-wrapper">
    <xsl:with-param name="name">realform</xsl:with-param>
    <xsl:with-param name="method">POST</xsl:with-param>
    <xsl:with-param name="action" select="$realform-action"/>
    <xsl:with-param name="content">
     <div class="widgetContainer">
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">referenceid</xsl:with-param>
       <xsl:with-param name="value" select="ref_id"/>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">tnxid</xsl:with-param>
       <xsl:with-param name="value" select="tnx_id"/>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">operation</xsl:with-param>
       <xsl:with-param name="id">realform_operation</xsl:with-param>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">mode</xsl:with-param>
       <xsl:with-param name="value" select="$mode"/>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">tnxtype</xsl:with-param>
       <xsl:with-param name="value">01</xsl:with-param>
      </xsl:call-template>
      <xsl:value-of select="tnxtype"/>
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">attIds</xsl:with-param>
       <xsl:with-param name="value"/>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">TransactionData</xsl:with-param>
       <xsl:with-param name="value"/>
      </xsl:call-template>
      <xsl:call-template name="e2ee_transaction"/>
      <xsl:call-template name="reauth_params"/>
      
      
      
      
     </div>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
  
</xsl:stylesheet>
