<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE xsl:stylesheet [
	<!ENTITY nbsp "&#160;">
]>
<!--
##########################################################
Templates for

 Import Collection (IC) Form, Bank Side.

Copyright (c) 2000-2008 Misys (http://www.misys.com),
All Rights Reserved. 

##########################################################
-->
<xsl:stylesheet 
    version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
    xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
    xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
	xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
    exclude-result-prefixes="security securitycheck localization utils">

  <!-- 
   Global Parameters.
   These are used in the imported XSL, and to set global params in the JS 
  -->
  <xsl:param name="rundata"/>
  <xsl:param name="language">en</xsl:param>
  <xsl:param name="mode">DRAFT</xsl:param>
  <xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
  <xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
  <xsl:param name="product-code">IC</xsl:param> 
  <xsl:param name="companyType" />
  <xsl:param name="main-form-name">fakeform1</xsl:param>
  <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/TradeAdminScreen</xsl:param>
  
  <!-- Global Imports. -->
  <xsl:include href="../../core/xsl/common/bank_common.xsl" />
  <xsl:include href="../../core/xsl/common/ls_common.xsl" />
<xsl:include href="../../../Audit/audittrail.xsl"/>
 
  
 
  <!-- 
   IC TNX FORM TEMPLATE.
  -->
  <xsl:template match="ic_tnx_record">
   <!-- Preloader  -->
   <xsl:call-template name="loading-message"/>

   <div>
    <xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute>

    <!-- Display common reporting area -->
    <xsl:call-template name="bank-reporting-area"/>
      <xsl:call-template name="build-inco-terms-data"/>
    <!-- Attachments -->
    <xsl:if test="$displaymode = 'edit' or ($displaymode != 'edit' and $mode = 'UNSIGNED')">
  		<xsl:choose>
			<xsl:when test ="sub_tnx_stat_code[.='17']">
				     <xsl:call-template name="attachments-file-dojo">
				       <xsl:with-param name="legend">XSL_HEADER_FILE_UPLOAD</xsl:with-param>
				       <xsl:with-param name="title-size">35</xsl:with-param>
				      </xsl:call-template> 
			</xsl:when>
			<xsl:otherwise>
				     <xsl:call-template name="attachments-file-dojo">
				       <xsl:with-param name="legend">XSL_HEADER_FILE_UPLOAD</xsl:with-param>
				       <xsl:with-param name="existing-attachments" select="attachments/attachment[type = '02']"/>
				       <xsl:with-param name="title-size">35</xsl:with-param>
				      </xsl:call-template> 
			</xsl:otherwise>
		</xsl:choose>
	</xsl:if>
    
    <!-- Transaction details link and control -->
    <xsl:call-template name="transaction-details-link">
     <xsl:with-param name="show-transaction">
      <xsl:choose>
       <xsl:when test="tnx_type_code[.!='01'] and $displaymode='edit'">N</xsl:when>
       <xsl:otherwise>Y</xsl:otherwise>
      </xsl:choose>
     </xsl:with-param>
	 <xsl:with-param name="show-hyperlink">
		<xsl:choose>
			<xsl:when test="tnx_type_code[.='01'] and defaultresource:getResource('ENABLE_EDITING_INIT_AMEND_TNX_DETAILS_BY_BANK')='true'">Y</xsl:when>
			<xsl:when test="tnx_type_code[.='13'] and defaultresource:getResource('ENABLE_EDITING_MSG_TNX_DETAILS_BY_BANK')='true'">Y</xsl:when>
			<xsl:when test="tnx_type_code[.='15']">Y</xsl:when>
			<xsl:otherwise>N</xsl:otherwise>
		</xsl:choose>
	</xsl:with-param>
    </xsl:call-template>
    
    <div id="transactionDetails">
  <!--    CIB Customization  <xsl:if test="tnx_type_code[.='01']">
      <xsl:attribute name="style">position:relative;left:0;</xsl:attribute>
     </xsl:if>
      -->
     <!-- Form #0 : Main Form -->
     <xsl:call-template name="form-wrapper">
      <xsl:with-param name="name" select="$main-form-name"/>
      <xsl:with-param name="validating">Y</xsl:with-param>
      <xsl:with-param name="content">
<!-- 
       <xsl:if test="tnx_type_code[.!='01']">
        -->
        <h2 class="toplevel-title"><xsl:value-of select="localization:getGTPString($language, 'XSL_REPORTINGDETAILS_SHOW_TRANSACTION')"/></h2>
<!-- 
       </xsl:if>
      -->  

       <!-- Disclaimer Notice -->
       <xsl:call-template name="disclaimer"/>
       
       <xsl:call-template name="hidden-fields"/>
       <xsl:call-template name="general-details"/>
       <xsl:call-template name="amt-details"/>
       <xsl:if test="(securitycheck:hasPermission($rundata,'tradeadmin_ls_access') = 'true' or
       				securitycheck:hasPermission($rundata,'ls_access') = 'true') and defaultresource:getResource('SHOW_LICENSE_SECTION_FOR_TRADE_PRODUCTS') = 'true'">
			<xsl:call-template name="linked-ls-declaration"/>
	 		<xsl:call-template name="linked-licenses"/>
	   </xsl:if>
       <xsl:call-template name="bank-details"/>
       <xsl:call-template name="description-goods"/>
       <xsl:call-template name="ec-shipment-details-ic"/>
       <xsl:call-template name="ec-collection-instructions">
        <xsl:with-param name="show-need">N</xsl:with-param>
       </xsl:call-template>
        <xsl:if test="$displaymode='edit'">
         <script>
         	dojo.ready(function(){
         		misys._config = misys._config || {};
				dojo.mixin(misys._config,  {
				isDocumentMandatory : <xsl:value-of select="defaultresource:getResource('COLLECTION_DOCUMENT_MANDATORY')"/>
			});
			});
		 </script>
        </xsl:if>
       <xsl:call-template name="attachments-documents">
      	<xsl:with-param name="product_code">IC</xsl:with-param>
      </xsl:call-template>
      </xsl:with-param>
     </xsl:call-template>
    
     <!-- Bank Details -->
    </div>
    
    <xsl:call-template name="menu">
     <xsl:with-param name="show-template">N</xsl:with-param>
     <xsl:with-param name="second-menu">Y</xsl:with-param>
    </xsl:call-template>
   </div>
   
  <!-- Table of Contents -->
  <xsl:call-template name="toc"/>
  
	<!--CIB Customization Audit Trail -->
	<xsl:call-template name="audittrail"/>
  <!-- Javascript imports  -->
  <xsl:call-template name="js-imports"/>
 </xsl:template>
 
 <!--                                     -->  
 <!-- BEGIN LOCAL TEMPLATES FOR THIS FORM -->
 <!--                                     -->
 
 
 <!--
  IC General Details 
  -->
 <xsl:template name="general-details">
  <xsl:call-template name="fieldset-wrapper">
   <xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
   <xsl:with-param name="content">
   
   
    <!-- Show in consolidated view. -->
    <xsl:if test="$displaymode='view'">
    <xsl:call-template name="input-field">
	  <xsl:with-param name="label">XSL_GENERALDETAILS_REF_ID</xsl:with-param>
	  <xsl:with-param name="name">ref_id</xsl:with-param>
	</xsl:call-template>
    
	 <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_GENERALDETAILS_CREATION_DATE</xsl:with-param>
      <xsl:with-param name="name">appl_date</xsl:with-param>
     </xsl:call-template>
    </xsl:if>
	<xsl:call-template name="tenor-details"/>

    <!-- Beneficiary Details -->
    <xsl:call-template name="fieldset-wrapper">
     <xsl:with-param name="legend">XSL_HEADER_DRAWEE_DETAILS</xsl:with-param>
     <xsl:with-param name="legend-type">indented-header</xsl:with-param>
     <xsl:with-param name="content">
      <xsl:call-template name="address">
       <xsl:with-param name="show-entity">Y</xsl:with-param>
       <xsl:with-param name="show-entity-button">Y</xsl:with-param>
       <xsl:with-param name="entity-required">N</xsl:with-param>
       <xsl:with-param name="search-button-type">bank-drawee</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param> 
	   <xsl:with-param name="readonly">Y</xsl:with-param> 
	   <xsl:with-param name="address-readonly">N</xsl:with-param>
	   <xsl:with-param name="prefix">drawee</xsl:with-param>
      </xsl:call-template>
     <!-- <xsl:if test="$displaymode='view' and drawee_reference[.!='']">
      <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_PARTIESDETAILS_REFERENCE</xsl:with-param>
      <xsl:with-param name="value" select="drawee_reference"/>
      </xsl:call-template>
      </xsl:if> -->
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">drawee_abbv_name</xsl:with-param>
      </xsl:call-template>
	  <!-- CIB Customization -->
	  <xsl:choose>
	  	<xsl:when test="$displaymode='edit'">
	      	<xsl:call-template name="input-field">
			    <xsl:with-param name="label">XSL_PARTIESDETAILS_CUST_REFERENCE</xsl:with-param>
			    <xsl:with-param name="name">drawee_reference</xsl:with-param>
			    <xsl:with-param name="id">drawee_reference</xsl:with-param>
			    <xsl:with-param name="value"><xsl:value-of select="drawee_reference"/></xsl:with-param>
		   </xsl:call-template>
		</xsl:when>
		<xsl:otherwise>
			<xsl:variable name="drawee_ref"><xsl:value-of select="drawee_reference" /></xsl:variable>
			<xsl:call-template name="row-wrapper">
				<xsl:with-param name="label">XSL_PARTIESDETAILS_CUST_REFERENCE</xsl:with-param>
				<xsl:with-param name="content">
					<div class="content">
						<xsl:choose>
		                     <xsl:when test="count(//*/avail_main_banks/bank/entity/customer_reference[reference=$drawee_ref]) >= 1">
		                          <xsl:value-of select="//*/avail_main_banks/bank/entity/customer_reference[reference=$drawee_ref]/description"/>
		                     </xsl:when>
		                     <xsl:when test="count(//*/avail_main_banks/bank/entity/customer_reference[reference=$drawee_ref]) = 0">
		                          <xsl:value-of select="//*/avail_main_banks/bank/customer_reference[reference=$drawee_ref]/description"/>
		                     </xsl:when>
		             	</xsl:choose>
					</div>
				</xsl:with-param>
			</xsl:call-template>
		</xsl:otherwise>
	</xsl:choose>
	   <xsl:call-template name="input-field">
	    <xsl:with-param name="label">XSL_TAX_CARD_NO</xsl:with-param>
	    <xsl:with-param name="name">tax_card_no</xsl:with-param>
	    <xsl:with-param name="value" select="tax_card_no"/>
	    <xsl:with-param name="required">N</xsl:with-param>
	   </xsl:call-template>
      
     </xsl:with-param>
    </xsl:call-template>
    
    <!-- CIB Customization Remitter Details -->
    <xsl:call-template name="fieldset-wrapper">
     <xsl:with-param name="legend">XSL_HEADER_DRAWER_DETAILS</xsl:with-param>
     <xsl:with-param name="legend-type">indented-header</xsl:with-param>
     <xsl:with-param name="button-type">drawer</xsl:with-param>
     <xsl:with-param name="content">
      <xsl:call-template name="address">
       <xsl:with-param name="show-reference">Y</xsl:with-param>
       <xsl:with-param name="prefix">drawer</xsl:with-param>
      </xsl:call-template>
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_IBAN_AC_NO</xsl:with-param>
      <xsl:with-param name="name">iban_ac_no</xsl:with-param>
      <xsl:with-param name="value" select="iban_ac_no"/>
      <xsl:with-param name="required">N</xsl:with-param>
     </xsl:call-template>

     </xsl:with-param>
    </xsl:call-template>
   </xsl:with-param>
  </xsl:call-template>
 </xsl:template>
 
  
  
  
  
 
 <!-- 
  IC Bank Details
  -->
 <xsl:template name="bank-details">
  <xsl:call-template name="tabgroup-wrapper">
    <xsl:with-param name="tabgroup-label">XSL_HEADER_BANK_DETAILS</xsl:with-param>
    <xsl:with-param name="tabgroup-id">bank-details-tabcontainer</xsl:with-param>
     <!-- Tab 0_0 - Remitting Bank  -->
    <xsl:with-param name="tab0-label">XSL_BANKDETAILS_TAB_REMITTING_BANK</xsl:with-param>
    <xsl:with-param name="tab0-content">
     <xsl:apply-templates select="remitting_bank">
      <xsl:with-param name="prefix" select="'remitting_bank'"/>
     </xsl:apply-templates>
           <!-- CIB Customization -->
	   <xsl:call-template name="input-field">
            <xsl:with-param name="label">XSL_BIC_CODE</xsl:with-param>
            <xsl:with-param name="name">bic_code</xsl:with-param>
            <xsl:with-param name="value" select="bic_code"/>
            <xsl:with-param name="required">N</xsl:with-param>
           </xsl:call-template>
     
    </xsl:with-param>
     
    <!-- Tab 0_1 - Collecting Bank -->
    <xsl:with-param name="tab1-label">XSL_BANKDETAILS_TAB_COLLECTING_BANK</xsl:with-param>
    <xsl:with-param name="tab1-content">
     <xsl:apply-templates select="collecting_bank">
      <xsl:with-param name="prefix" select="'collecting_bank'"/>
     </xsl:apply-templates>      
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
 
  
  <!-- CIB Customization -->
  <xsl:template name="ec-shipment-details-ic">
   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_SHIPMENT_DETAILS</xsl:with-param>
    <xsl:with-param name="content">
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_SHIPMENTDETAILS_BOL_NUMBER</xsl:with-param>
      <xsl:with-param name="name">bol_number</xsl:with-param>
      <xsl:with-param name="size">20</xsl:with-param>
      <xsl:with-param name="maxsize">20</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_CARRIER_DETAIL</xsl:with-param>
      <xsl:with-param name="name">shipping_by</xsl:with-param>
      <xsl:with-param name="maxsize">65</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_SHIPMENTDETAILS_SHIP_FROM</xsl:with-param>
      <xsl:with-param name="name">ship_from</xsl:with-param>
      <xsl:with-param name="maxsize">65</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_SHIPMENTDETAILS_SHIP_TO</xsl:with-param>
      <xsl:with-param name="name">ship_to</xsl:with-param>
      <xsl:with-param name="maxsize">65</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="select-field">
      <xsl:with-param name="label">XSL_SHIPMENTDETAILS_INCO_TERM</xsl:with-param>
      <xsl:with-param name="name">inco_term</xsl:with-param>
      <xsl:with-param name="fieldsize">small</xsl:with-param>
      <xsl:with-param name="options">
       <xsl:call-template name="purchase-terms-options"/>
      </xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_PLACE_OF_ORIGION</xsl:with-param>
      <xsl:with-param name="name">inco_place</xsl:with-param>
      <xsl:with-param name="maxsize">255</xsl:with-param>
     </xsl:call-template>
    <xsl:call-template name="input-field">
     <xsl:with-param name="label">XSL_INSTRUCTIONS_IMPORTATION_CARD_LABEL</xsl:with-param>
     <xsl:with-param name="name">fwd_contract_no</xsl:with-param>
     <xsl:with-param name="size">35</xsl:with-param>
     <xsl:with-param name="maxsize">35</xsl:with-param>
     </xsl:call-template>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
 <!--
  Remitting or collecting bank  
 -->
 <xsl:template match="remitting_bank | collecting_bank">
  <xsl:param name="prefix"/>
   <!-- Name. -->
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_PARTIESDETAILS_BANK_NAME</xsl:with-param>
    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_name</xsl:with-param>
    <xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('NAME_TRADE_LENGTH')"/></xsl:with-param>
    <xsl:with-param name="value" select="name"/>
    <xsl:with-param name="type"><xsl:value-of select="$prefix"/></xsl:with-param>
	<xsl:with-param name="button-type"><xsl:value-of select="$prefix"/></xsl:with-param>
	<xsl:with-param name="override-product-code"><xsl:value-of select="product-code"/></xsl:with-param>
    <xsl:with-param name="required">N</xsl:with-param>
   </xsl:call-template>
   
   <!-- Address Lines -->
   <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_PARTIESDETAILS_ADDRESS</xsl:with-param>
    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_address_line_1</xsl:with-param>
    <xsl:with-param name="max-size"><xsl:value-of select="defaultresource:getResource('ADDRESS1_TRADE_LENGTH')"/></xsl:with-param>
    <xsl:with-param name="value" select="address_line_1"/>
    <xsl:with-param name="required">N</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="input-field">
    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_address_line_2</xsl:with-param>
    <xsl:with-param name="max-size"><xsl:value-of select="defaultresource:getResource('ADDRESS2_TRADE_LENGTH')"/></xsl:with-param>
    <xsl:with-param name="value" select="address_line_2"/>
   </xsl:call-template>
   <xsl:call-template name="input-field">
    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_dom</xsl:with-param>
    <xsl:with-param name="max-size"><xsl:value-of select="defaultresource:getResource('DOM_TRADE_LENGTH')"/></xsl:with-param>
    <xsl:with-param name="value" select="dom"/>
   </xsl:call-template>
   <xsl:call-template name="input-field">
    <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_address_line_4</xsl:with-param>
    <xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('ADDRESS4_TRADE_LENGTH')"/></xsl:with-param>
    <xsl:with-param name="value" select="address_line_4"/>
   </xsl:call-template>
   <div>
    <xsl:call-template name="hidden-field">
     <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_iso_code</xsl:with-param>
     <xsl:with-param name="value" select="iso_code"></xsl:with-param>
    </xsl:call-template>
    <xsl:call-template name="hidden-field">
     <xsl:with-param name="name"><xsl:value-of select="$prefix"/>_reference</xsl:with-param>
     <xsl:with-param name="value" select="reference"></xsl:with-param>
    </xsl:call-template>
   </div>
 </xsl:template>
</xsl:stylesheet>
