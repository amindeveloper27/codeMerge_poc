<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 Inward Remittance (IR) Form, Bank Side.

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
    xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
    xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
    exclude-result-prefixes="localization utils">
  
  <!-- 
   Global Parameters.
   These are used in the imported XSL, and to set global params in the JS 
  -->
  <xsl:param name="rundata"/>
  <xsl:param name="language">en</xsl:param>
  <xsl:param name="mode">DRAFT</xsl:param>
  <xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
  <xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
  <xsl:param name="product-code">IR</xsl:param> 
  <xsl:param name="main-form-name">fakeform1</xsl:param>
  <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/TradeAdminScreen</xsl:param>
  
  <!-- Global Imports. -->
  <xsl:include href="../../../core/xsl/common/bank_common.xsl" />
  <xsl:include href="../../../Audit/audittrail.xsl"/>
 
 
 <!-- 
   IR TNX FORM TEMPLATE.
  -->
  <xsl:template match="ir_tnx_record">
   <!-- Preloader  -->
   <xsl:call-template name="loading-message"/>

   <div>
    <xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute>
    
    <!-- Display common reporting area -->
    <xsl:call-template name="bank-reporting-area"/>
    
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

    <!-- Transcation details link and control -->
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
     <xsl:if test="tnx_type_code[.='01']">
      <xsl:attribute name="style">position:relative;left:0;</xsl:attribute>
     </xsl:if>
     <xsl:call-template name="form-wrapper">
      <xsl:with-param name="name" select="$main-form-name"/>
      <xsl:with-param name="validating">Y</xsl:with-param>
      <xsl:with-param name="content">
       <xsl:if test="tnx_type_code[.!='01']">
        <h2 class="toplevel-title"><xsl:value-of select="localization:getGTPString($language, 'XSL_REPORTINGDETAILS_SHOW_TRANSACTION')"/></h2>
       </xsl:if>
       
       <!-- Disclaimer Notice -->
       <xsl:call-template name="disclaimer"/>
       
       <xsl:call-template name="hidden-fields"/>
       <xsl:call-template name="general-details"/>
       <xsl:call-template name="amt-details"/>
      <xsl:choose>
	       <xsl:when test="$displaymode='view'">
		       <!-- Shown in view mode only -->
		        <xsl:call-template name="fieldset-wrapper">
		         <xsl:with-param name="legend">XSL_BANKDETAILS_INWARD_REMITTANCE_TAB_REMITTANCE_BANK</xsl:with-param>
		         <xsl:with-param name="content">
		         <xsl:if test="remitting_bank/name[.!='']">
		          <xsl:apply-templates select="remitting_bank">
		           <xsl:with-param name="prefix">remitting_bank</xsl:with-param>
		          </xsl:apply-templates>
		          </xsl:if>
		         </xsl:with-param>
		        </xsl:call-template>
	       </xsl:when>
	       <xsl:otherwise>
	       <!-- Shown in edit mode only -->
	          <xsl:apply-templates select="remitting_bank">
	            <xsl:with-param name="prefix">remitting_bank</xsl:with-param>
		      </xsl:apply-templates>
	       </xsl:otherwise>
       </xsl:choose>
  <xsl:call-template name="fieldset-wrapper">
        <xsl:with-param name="legend">XSL_BANKDETAILS_INWARD_REMITTANCE_TAB_ISSUING_BANK</xsl:with-param>
        <xsl:with-param name="button-type">issuing_bank</xsl:with-param>
        <xsl:with-param name="content">
        <xsl:if test="issuing_bank/name[.!='']">
         <xsl:apply-templates select="issuing_bank">
          <xsl:with-param name="theNodeName">issuing_bank</xsl:with-param>
          <xsl:with-param name="show-button">N</xsl:with-param>
         </xsl:apply-templates>
         </xsl:if>
        </xsl:with-param>
       </xsl:call-template>
       
       <!-- Payment Details -->
       <xsl:call-template name="fieldset-wrapper">
        <xsl:with-param name="legend">XSL_HEADER_PAYMENT_DETAILS</xsl:with-param>
        <xsl:with-param name="content">
        <xsl:if test="$displaymode='edit' or ($displaymode='view' and narrative_payment_details[.!=''])">
         <div>
          <xsl:call-template name="big-textarea-wrapper">
           <xsl:with-param name="id">narrative_payment_details</xsl:with-param>
           <xsl:with-param name="type">textarea</xsl:with-param>
           <xsl:with-param name="content">
            <xsl:call-template name="textarea-field">
             <xsl:with-param name="name">narrative_payment_details</xsl:with-param>
             <xsl:with-param name="rows">4</xsl:with-param>
             <xsl:with-param name="cols">45</xsl:with-param>
            </xsl:call-template>
           </xsl:with-param>
          </xsl:call-template>
         </div>
         </xsl:if>
        </xsl:with-param>
       </xsl:call-template>
       <xsl:if test="$displaymode='edit' or ($displaymode='view' and (act_no[.!=''] or fwd_contract_no[.!='']))">
       <xsl:call-template name="settlement-details"/>
       </xsl:if>
      </xsl:with-param>
     </xsl:call-template>
    </div>
    
    <xsl:call-template name="menu">
     <xsl:with-param name="show-template">N</xsl:with-param>
     <xsl:with-param name="second-menu">Y</xsl:with-param>
    </xsl:call-template>
   </div>
   
  <!-- Table of Contents -->
  <xsl:call-template name="toc"/>
 
<!-- CIB Customization Audit Trail -->
	<xsl:call-template name="audittrail"/>
  <!-- Javascript imports  -->
  <xsl:call-template name="js-imports"/>
 </xsl:template>
 
</xsl:stylesheet>
