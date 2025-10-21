<?xml version="1.0" encoding="UTF-8"?>
<!--

##########################################################
Fund Transfer (FT-MF) Form.

Copyright (c) 2000-2012 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      08/01/2013
author:    Achyut Behera
##########################################################
-->
<!DOCTYPE xsl:stylesheet [
	<!ENTITY nbsp "&#160;">
]>
<xsl:stylesheet
xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
xmlns:xmlRender="xalan://com.misys.portal.product.util.XMLProductRender" 
xmlns:localization="xalan://com.misys.portal.common.localization.Localization" 
xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck" 
xmlns:utils="xalan://com.misys.portal.common.tools.Utils" 
xmlns:security="xalan://com.misys.portal.security.GTPSecurity" 
xmlns:ftProcessing="xalan://com.misys.portal.cash.common.services.FTProcessing" version="1.0" 
exclude-result-prefixes="xmlRender localization ftProcessing securitycheck utils security">

<!--
 
	Global Parameters.
	These are used in the imported XSL, and to set global params in the JS 
	
-->
<xsl:param name="rundata"/>
<xsl:param name="language">en</xsl:param>
<xsl:param name="mode">DRAFT</xsl:param>
<xsl:param name="displaymode">edit</xsl:param>
<!--  set to edit for form, view to view data.  -->
<xsl:param name="collaborationmode">none</xsl:param>
<!--
 set to none, counterparty or bank, depending on whether we are in a collab summary screen  
-->
<xsl:param name="product-code">FT</xsl:param>
<xsl:param name="main-form-name">fakeform1</xsl:param>
	<xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/TradeAdminScreen</xsl:param>
<!--  Global Imports.  -->
<xsl:include href="../../core/xsl/common/bank_common.xsl"/>
<xsl:include href="../../cash/xsl/common/ft_common.xsl"/>
<xsl:include href="../../core/xsl/common/beneficiary_advices_common.xsl"/>
<xsl:include href="../../core/xsl/common/bank_fx_common.xsl"/>
<xsl:output method="html" version="4.01" indent="no" encoding="UTF-8" omit-xml-declaration="yes"/>
<xsl:template match="/">
<xsl:apply-templates select="ft_tnx_record"/>
</xsl:template>
<xsl:template match="ft_tnx_record">
<xsl:call-template name="loading-message"/>
<div>
<xsl:attribute name="id">
<xsl:value-of select="$displaymode"/>
</xsl:attribute>
<!--  Display common reporting area  -->
<xsl:call-template name="bank-reporting-area-mf"/>
<!--  Link to display transaction contents  -->
<xsl:call-template name="transaction-details-link"/>
<div id="transactionDetails">
<xsl:call-template name="form-wrapper">
<xsl:with-param name="name" select="$main-form-name"/>
<xsl:with-param name="validating">Y</xsl:with-param>
<xsl:with-param name="content">
<h2 class="toplevel-title">
<xsl:value-of select="localization:getGTPString($language, 'XSL_REPORTINGDETAILS_SHOW_TRANSACTION')"/>
</h2>
<!--  Disclaimer Notice  -->
<xsl:call-template name="disclaimer"/>
<xsl:call-template name="hidden-fields"/>
<!-- 
		 	 General Details Fieldset. 
		  	 -->
<xsl:call-template name="fieldset-wrapper">
<xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
<xsl:with-param name="content">
<xsl:call-template name="input-field">
<xsl:with-param name="label">ENTITY_LABEL</xsl:with-param>
<xsl:with-param name="disabled">Y</xsl:with-param>
<xsl:with-param name="fieldsize">small</xsl:with-param>
<xsl:with-param name="value" select="entity"/>
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="input-field">
<xsl:with-param name="label">BANK_LABEL</xsl:with-param>
<xsl:with-param name="name">issuing_bank_name</xsl:with-param>
<xsl:with-param name="fieldsize">small</xsl:with-param>
<xsl:with-param name="value" select="issuing_bank/name"/>
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_PRODUCT_TYPE</xsl:with-param>
<xsl:with-param name="name">product_type</xsl:with-param>
<xsl:with-param name="value">
<xsl:value-of select="localization:getDecode($language, 'N047', sub_product_code[.])"/>
</xsl:with-param>
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_MF_MODE</xsl:with-param>
<xsl:with-param name="name">mf_mode</xsl:with-param>
<xsl:with-param name="value"><xsl:value-of select="mf_mode"/></xsl:with-param>
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template> 
<xsl:call-template name="common-general-details">
<xsl:with-param name="show-template-id">N</xsl:with-param>
<xsl:with-param name="show-cust-ref-id">N</xsl:with-param>
</xsl:call-template>
</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="instruction-details-mf"/>

</xsl:with-param>

</xsl:call-template>

</div>
<xsl:call-template name="menu">
<xsl:with-param name="show-template">N</xsl:with-param>
<xsl:with-param name="show-submit">N</xsl:with-param>
<xsl:with-param name="show-save">N</xsl:with-param>
<xsl:with-param name="second-menu">Y</xsl:with-param>
</xsl:call-template>
</div>
<!--  Table of Contents  -->
<xsl:call-template name="toc"/>
<!--  Javascript imports   -->
<xsl:call-template name="js-imports"/>
<!--
 Bene Advice Dialog and GridMultipleItem Template Node 
-->
<xsl:call-template name="bene-advices-dialog-template"/>
</xsl:template>
<!--  Additional JS imports for this form are  -->
<!--  added here.  -->
<xsl:template name="js-imports">
<xsl:call-template name="common-js-imports">
<xsl:with-param name="binding">misys.binding.bank.report_ft_int</xsl:with-param>
</xsl:call-template>
<script>
dojo.ready(function(){ misys._config = (misys._config) || {}; misys._config.offset = misys._config.offset || [{
<xsl:for-each select="start_dt_offset/offset">
'
<xsl:value-of select="sub_prod_type_offset"/>
':[
<xsl:value-of select="minimum_offset"/>
,
<xsl:value-of select="maximum_offset"/>
]
<xsl:if test="position()!=last()">,</xsl:if>
</xsl:for-each>
}]; 
}; misys._config.frequency_mode = misys._config.frequency_mode || [ {
<xsl:for-each select="frequency/frequency_mode">
'
<xsl:value-of select="frequency_type"/>
':['
<xsl:value-of select="exact_flag"/>
','
<xsl:value-of select="last_flag"/>
','
<xsl:value-of select="transfer_limit"/>
']
<xsl:if test="position()!=last()">,</xsl:if>
</xsl:for-each>
} ];	});
</script>
</xsl:template>
<xsl:template name="instruction-details-mf">
<xsl:variable name="pre-approved_beneficiary_only" select="not(securitycheck:hasPermission(utils:getUserACL($rundata),'ft_regular_beneficiary_access',utils:getUserEntities($rundata)))"/>
<!--  Transfer to options for 3rd party transfer  -->
<xsl:call-template name="fieldset-wrapper">
<xsl:with-param name="legend">XSL_BALANCE_CERTIFICATE_DETAILS</xsl:with-param>
<xsl:with-param name="content">
<xsl:call-template name="column-container">
<xsl:with-param name="content">
<xsl:call-template name="column-wrapper">
<xsl:with-param name="content">
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_MF_CUSTOMER_NUMBER</xsl:with-param>	
<xsl:with-param name="id">cust_ref_id</xsl:with-param>
<xsl:with-param name="fieldsize">medium</xsl:with-param>
<xsl:with-param name="value" select="cust_ref_id" />
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>

<xsl:call-template name="select-field">
<xsl:with-param name="label">XSL_FUND_MF</xsl:with-param>
<xsl:with-param name="name">fund_mf</xsl:with-param>
<xsl:with-param name="override-displaymode">view</xsl:with-param>
<xsl:with-param name="options">
<xsl:choose>
<xsl:when test="fund_mf = '2'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_FND_OSL')"/></xsl:when>
<xsl:when test="fund_mf = '3'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_ISTET')"/></xsl:when>
<xsl:when test="fund_mf = '4'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_AMN')"/></xsl:when>
<xsl:when test="fund_mf = '5'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_HEMY')"/></xsl:when>
<xsl:when test="fund_mf = '6'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_THAB')"/></xsl:when>
<xsl:when test="fund_mf = '7'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_MISR')"/></xsl:when>
<xsl:when test="fund_mf = '8'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_TAKA')"/></xsl:when>
</xsl:choose>
</xsl:with-param>
<xsl:with-param name="required">Y</xsl:with-param>
</xsl:call-template>

<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_UNIT_PRICE_MF</xsl:with-param>	
<xsl:with-param name="id">unit_price</xsl:with-param>
<xsl:with-param name="fieldsize">small</xsl:with-param>
<xsl:with-param name="value" select="unit_price" />
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_UNITS_HELD_MF</xsl:with-param>	
<xsl:with-param name="id">units_held</xsl:with-param>
<xsl:with-param name="fieldsize">small</xsl:with-param>
<xsl:with-param name="value" select="units_held" />
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
<xsl:if test="$option = 'BUY_MF'">
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_DEBIT_ACCOUNT_MF</xsl:with-param>	
<xsl:with-param name="id">applicant</xsl:with-param>
<xsl:with-param name="fieldsize">medium</xsl:with-param>
<xsl:with-param name="value" select="applicant_act_name" />
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
</xsl:if>
<xsl:if test="$option = 'SELL_MF'">
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_CREDIT_ACCOUNT_MF</xsl:with-param>	
<xsl:with-param name="id">applicant</xsl:with-param>
<xsl:with-param name="fieldsize">medium</xsl:with-param>
<xsl:with-param name="value" select="applicant_act_name" />
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
</xsl:if>
<xsl:call-template name="transaction-amt-details">
<xsl:with-param name="override-product-code">ft</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_TOTAL_NUMBER_MF</xsl:with-param>	
<xsl:with-param name="id">total_number</xsl:with-param>
<xsl:with-param name="fieldsize">small</xsl:with-param>
<xsl:with-param name="value" select="total_number" />
<xsl:with-param name="override-displaymode">view</xsl:with-param>
</xsl:call-template>
<!--
 This Empty div is to show inline for NEFT product , used in JS 
-->
<div class="CUR"/>
<div id="pre_approved_row" class="field">
<span class="label"/>
<div id="PAB" class="content">
<xsl:attribute name="style">
<xsl:choose>
<xsl:when test="pre_approved_status[.='Y']">display:inline</xsl:when>
<xsl:otherwise>display:none</xsl:otherwise>
</xsl:choose>
</xsl:attribute>
</div>
</div>
<xsl:call-template name="hidden-field">
<xsl:with-param name="name">bk_sub_product_code</xsl:with-param>
</xsl:call-template>
</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="column-wrapper">
<xsl:with-param name="content">
<xsl:call-template name="input-field">
<xsl:with-param name="label">XSL_PARTIESDETAILS_BANK_BRANCH_CODE</xsl:with-param>
<xsl:with-param name="name">cpty_bank_code</xsl:with-param>
<xsl:with-param name="maxsize">4</xsl:with-param>
<xsl:with-param name="fieldsize">xx-small</xsl:with-param>
<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
<xsl:with-param name="required">N</xsl:with-param>
<xsl:with-param name="value">
<xsl:if test="sub_product_code = 'MF'">
<xsl:value-of select="counterparties/counterparty/cpty_bank_code"/>
</xsl:if>
</xsl:with-param>
<!--
 <xsl:with-param name="readonly"><xsl:if test="$pre-approved_beneficiary_only or pre_approved_status ='Y'">Y</xsl:if></xsl:with-param>	 
-->
<xsl:with-param name="override-displaymode">
<xsl:if test="$pre-approved_beneficiary_only or pre_approved_status ='Y'">view</xsl:if>
</xsl:with-param>
</xsl:call-template>
<xsl:call-template name="input-field">
<xsl:with-param name="name">cpty_branch_code</xsl:with-param>
<xsl:with-param name="maxsize">3</xsl:with-param>
<xsl:with-param name="fieldsize">xx-small</xsl:with-param>
<xsl:with-param name="appendClass">inlineBlock inlineBlockNoLabel</xsl:with-param>
<xsl:with-param name="required">N</xsl:with-param>
<xsl:with-param name="value">
<xsl:if test="sub_product_code = 'NEFT'">
<xsl:value-of select="counterparties/counterparty/cpty_branch_code"/>
</xsl:if>
</xsl:with-param>
<!--
  <xsl:with-param name="readonly"><xsl:if test="$pre-approved_beneficiary_only or pre_approved_status ='Y'">Y</xsl:if></xsl:with-param> 
-->
<xsl:with-param name="override-displaymode">
<xsl:if test="$pre-approved_beneficiary_only or pre_approved_status ='Y'">view</xsl:if>
</xsl:with-param>
</xsl:call-template>
<xsl:choose>
<xsl:when test="bulk_ref_id[.!='']">
<xsl:if test="not($pre-approved_beneficiary_only) and $displaymode='edit'">
<xsl:call-template name="button-wrapper">
<xsl:with-param name="show-image">Y</xsl:with-param>
<xsl:with-param name="show-border">N</xsl:with-param>
<xsl:with-param name="onclick">
misys.showBankBranchCodeDialog('bank_branch_code', "['cpty_bank_code', 'cpty_branch_code', 'cpty_branch_name','cpty_bank_name']", '', '', '', '', 'width:710px;height:350px;', '
<xsl:value-of select="localization:getGTPString($language, 'LIST_TITLE_SDATA_LIST_OF_BANKS')"/>
',false);return false;
</xsl:with-param>
<xsl:with-param name="id">bank_img</xsl:with-param>
<xsl:with-param name="non-dijit-button">N</xsl:with-param>
</xsl:call-template>
</xsl:if>
</xsl:when>
<xsl:otherwise>
<xsl:if test="not($pre-approved_beneficiary_only) and $displaymode='edit'">
<xsl:call-template name="button-wrapper">
<xsl:with-param name="show-image">Y</xsl:with-param>
<xsl:with-param name="show-border">N</xsl:with-param>
<xsl:with-param name="onclick">
misys.showBankBranchCodeDialog('bank_branch_code', "['cpty_bank_code', 'cpty_branch_code', 'cpty_branch_name','cpty_bank_name']", '', '', 'N', '', 'width:710px;height:350px;', '
<xsl:value-of select="localization:getGTPString($language, 'LIST_TITLE_SDATA_LIST_OF_BANKS')"/>
',false);return false;
</xsl:with-param>
<xsl:with-param name="id">bank_img</xsl:with-param>
<xsl:with-param name="non-dijit-button">N</xsl:with-param>
</xsl:call-template>
</xsl:if>
</xsl:otherwise>
</xsl:choose>

</xsl:with-param>
</xsl:call-template>
</xsl:with-param>
</xsl:call-template>
</xsl:with-param>
</xsl:call-template>
</xsl:template>
	<xsl:template name="transaction-amt-details">
	  <xsl:param name="override-product-code" select="$lowercase-product-code"/>
	  <xsl:variable name="field-name"><xsl:value-of select="$override-product-code"/>_amt</xsl:variable>
	      <xsl:call-template name="input-field">
	       <xsl:with-param name="label">XSL_AMOUNTDETAILS_TRANSFER</xsl:with-param>
	       <xsl:with-param name="name"><xsl:value-of select="$override-product-code"/>_amt</xsl:with-param>
	       <xsl:with-param name="override-displaymode">view</xsl:with-param>
	       <xsl:with-param name="value">
	         <xsl:variable name="field-value"><xsl:value-of select="//*[name()=$field-name]"/></xsl:variable>
	         <xsl:variable name="curcode-field-name"><xsl:value-of select="$override-product-code"/>_cur_code</xsl:variable>
	         <xsl:variable name="curcode-field-value"><xsl:value-of select="//*[name()=$curcode-field-name]"/></xsl:variable>
		     <xsl:if test="$field-value !=''">
		      <xsl:value-of select="$curcode-field-value"></xsl:value-of>&nbsp;<xsl:value-of select="$field-value"></xsl:value-of>
		     </xsl:if>
		   </xsl:with-param>
	      </xsl:call-template>
		  <xsl:call-template name="hidden-field">
		      <xsl:with-param name="name">ft_amt</xsl:with-param>
		      <xsl:with-param name="value" select="ft_amt"/>
		  </xsl:call-template>
		  <xsl:call-template name="hidden-field">
		      <xsl:with-param name="name">ft_cur_code</xsl:with-param>
		      <xsl:with-param name="value" select="ft_cur_code"/>
	  </xsl:call-template>
	  </xsl:template>
	  
	  <!-- Customization Starts -->	
		<xsl:template name="bank-reporting-area-mf">
 <xsl:param name="hide-reporting-message-details">N</xsl:param>
 <xsl:param name="hide-charge-details">N</xsl:param>
 <xsl:param name="ftbulk-bank-cancel">N</xsl:param>
  <xsl:param name="option"/>
  <xsl:param name="forward">N</xsl:param>
  <xsl:if test="security:isBank($rundata)">
 
  <xsl:call-template name="form-wrapper">
   <xsl:with-param name="name">fakeform0</xsl:with-param>
   <xsl:with-param name="validating">Y</xsl:with-param>
   <xsl:with-param name="content">
   
   
   <xsl:choose>
    <xsl:when test="$forward='Y'">
	    <!--  Display forward menu. -->
	    <xsl:call-template name="menu">
	      <xsl:with-param name="show-template">N</xsl:with-param>
     	  <xsl:with-param name="show-submit">N</xsl:with-param>
     	  <xsl:with-param name="show-save">N</xsl:with-param>
   		  <xsl:with-param name="show-forward">Y</xsl:with-param>
   		  <xsl:with-param name="show-reject">Y</xsl:with-param>
	    </xsl:call-template>
    </xsl:when>
    <xsl:otherwise>
        <!--  Display common menu. -->
        
        <xsl:choose>
	        <xsl:when test="$ftbulk-bank-cancel='Y'">
	        	<xsl:call-template name="menu">
				  <xsl:with-param name="show-template">N</xsl:with-param>
				  <xsl:with-param name="show-submit">N</xsl:with-param>
				  <xsl:with-param name="show-save">N</xsl:with-param>
				     <xsl:with-param name="cash-bankft-bulk-cancel">Y</xsl:with-param>
				  </xsl:call-template>
		    </xsl:when>
		    <xsl:otherwise>
			    <xsl:call-template name="menu">
			     	<xsl:with-param name="show-template">N</xsl:with-param>
			     	<xsl:with-param name="show-submit">N</xsl:with-param>
			     	<xsl:with-param name="show-save">N</xsl:with-param>
			    </xsl:call-template>
		    </xsl:otherwise>
	    </xsl:choose>
    </xsl:otherwise>
   </xsl:choose>
   
    <!-- Transaction Details Fieldset -->
    <xsl:call-template name="fieldset-wrapper">
     <xsl:with-param name="legend"> <xsl:choose>
				<xsl:when test="security:isBank($rundata) and (product_code[.='LN'])">XSL_HEADER_GENERAL_DETAILS</xsl:when>
				<xsl:otherwise>XSL_HEADER_TRANSACTION_DETAILS</xsl:otherwise>
			</xsl:choose>
	</xsl:with-param>
     <xsl:with-param name="button-type">
      <xsl:choose>
       <!-- Uncomment the following to always show/allow the edition from the customer -->
       <!--
       <xsl:when test="tnx_type_code[.!='15'] and not(tnx_type_code[.='01'] and product_code[.='EL' or .='SR' or .='IC' or .='IR' or .='BR']) and not(product_code[.='LC'] and release_dttm[.=''])">-->
       <xsl:when test="tnx_type_code[.!='15'] and not(tnx_type_code[.='01'] and product_code[.='EL' or .='SR' or .='IC' or .='IR' or .='BR'])">
        <xsl:choose>
         <xsl:when test="tnx_type_code[.='01']">summary-full</xsl:when>
           <xsl:when test="product_code[.='LN'] and tnx_type_code[.='03']">summary-full</xsl:when>
           <xsl:when test="product_code[.='LN'] and tnx_type_code[.='13']">summary-full</xsl:when>
         <xsl:when test="product_code[.='TD']">summary-full</xsl:when>
         <xsl:otherwise>summary</xsl:otherwise>
        </xsl:choose>
       </xsl:when>
       <xsl:when test="tnx_type_code[.='15']">summary-details</xsl:when>
      </xsl:choose>
     </xsl:with-param>
     <xsl:with-param name="content">
      <!-- Hidden cross references -->
      <xsl:apply-templates select="cross_references" mode="hidden_form"/>
      
      <!-- Display the company name in certain instances. -->
      <xsl:if test="$displaymode='view' or (product_code[.!='EL' and .!='SR' and .!='IC' and .!='IR' and .!='BR'] or tnx_type_code[.!='01'])">
       <xsl:call-template name="input-field">
        <xsl:with-param name="label">XSL_TRANSACTIONDETAILS_COMPANY_NAME</xsl:with-param>
        <xsl:with-param name="id">company_name_view</xsl:with-param>
        <xsl:with-param name="value" select="company_name" />
        <xsl:with-param name="override-displaymode">view</xsl:with-param>
       </xsl:call-template>
      </xsl:if>
      
     <xsl:if test="security:isBank($rundata) and (product_code[.='LN'])">
	      <xsl:call-template name="input-field">
	        <xsl:with-param name="label">XSL_FACILITYDETAILS_DEAL</xsl:with-param>
			<xsl:with-param name="name">bo_deal_name</xsl:with-param>
	        <xsl:with-param name="override-displaymode">view</xsl:with-param>
	       </xsl:call-template>
	       <xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_FACILITYDETAILS_FACILITY</xsl:with-param>
		    <xsl:with-param name="name">bo_facility_name</xsl:with-param>
		     <xsl:with-param name="override-displaymode">view</xsl:with-param>
			</xsl:call-template>	
  </xsl:if>
      
      
      <xsl:variable name="product-code"><xsl:value-of select="product_code"/></xsl:variable>
      <xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_TRANSACTIONDETAILS_PRODUCT_CODE</xsl:with-param>
       <xsl:with-param name="id">product_code_view</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="localization:getDecode($language, 'N001', $product-code)"/></xsl:with-param>
       <xsl:with-param name="override-displaymode">view</xsl:with-param>
      </xsl:call-template>
      <xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_GENERALDETAILS_REF_ID</xsl:with-param>
       <xsl:with-param name="id">tnx_ref_id_view</xsl:with-param>
       <xsl:with-param name="value" select="ref_id"/>
       <xsl:with-param name="override-displaymode">view</xsl:with-param>
      </xsl:call-template>
      <xsl:call-template name="input-field">
      	  <xsl:with-param name="label">XSL_GENERALDETAILS_CUST_REF_ID</xsl:with-param>
          <xsl:with-param name="id">tnx_cust_ref_id_view</xsl:with-param>
          <xsl:with-param name="value"><xsl:value-of select="cust_ref_id"/></xsl:with-param>
          <xsl:with-param name="override-displaymode">view</xsl:with-param>
       </xsl:call-template>
      <xsl:if test="product_code[.='EL' or .='SR']">
       <xsl:call-template name="input-field">
        <xsl:with-param name="label">XSL_GENERALDETAILS_IMPORT_LC_REF_ID</xsl:with-param>
        <xsl:with-param name="id">tnx_lc_ref_id_view</xsl:with-param>
        <xsl:with-param name="value" select="lc_ref_id"/>
        <xsl:with-param name="override-displaymode">view</xsl:with-param>
       </xsl:call-template>
      </xsl:if>
      <xsl:if test="not(tnx_id) or tnx_type_code[.!='01']">
       <xsl:call-template name="input-field">
        <xsl:with-param name="label"> 
            <xsl:choose>
				<xsl:when test="security:isBank($rundata) and (product_code[.='LN'])">XSL_GENERALDETAILS_BO_REF_ID_LN</xsl:when>
				<xsl:otherwise>XSL_GENERALDETAILS_BO_REF_ID</xsl:otherwise>
			</xsl:choose>
		</xsl:with-param>
        <xsl:with-param name="id">tnx_bo_ref_id_view</xsl:with-param>
        <xsl:with-param name="value" select="bo_ref_id"/>
        <xsl:with-param name="override-displaymode">view</xsl:with-param>
       </xsl:call-template>
       <xsl:if test="product_code[.!='IP' and .!='IN']">
       <xsl:call-template name="hidden-field">
        <xsl:with-param name="name">bo_ref_id</xsl:with-param>
        <xsl:with-param name="value" select="bo_ref_id"/>
       </xsl:call-template>
       </xsl:if>
      </xsl:if>
     
     </xsl:with-param>
    </xsl:call-template>
	</xsl:with-param>
  </xsl:call-template>
  
  <!-- Realform -->
  <xsl:call-template name="bank-reporting-realform">
  	<xsl:with-param name="option"><xsl:value-of select="$option"/></xsl:with-param>
  </xsl:call-template>
  </xsl:if>
 </xsl:template>

</xsl:stylesheet>