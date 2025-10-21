<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Internal Fund Transfer (FT-MF) Form.

Copyright (c) 2000-2012 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      21/11/2012
author:    Satyanarayana Raghupathi
changes: Syed Muhammad Imad  
##########################################################
-->

<!DOCTYPE xsl:stylesheet [ 
	<!ENTITY nbsp "&#160;">
]>

<xsl:stylesheet version="1.0" 
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:xmlRender="xalan://com.misys.portal.product.util.XMLProductRender"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
    xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
	xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
	xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
	xmlns:ftProcessing="xalan://com.misys.portal.cash.common.services.FTProcessing"
	xmlns:collabutils="xalan://com.misys.portal.common.tools.CollaborationUtils"
	xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
	exclude-result-prefixes="xmlRender localization ftProcessing securitycheck utils security collabutils defaultresource">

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
	<xsl:param name="optionmode">edit</xsl:param>
	<xsl:param name="option"></xsl:param>
	<xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/MutualFundScreen</xsl:param>
	
	<!-- Global Imports. -->
	<xsl:include href="../../core/xsl/common/trade_common.xsl" />
	<xsl:include href="../../cash/xsl/common/ft_common.xsl" />
	<!-- xsl:include href="../../core/xsl/common/fx_common.xsl" /> -->
	<xsl:include href="../../core/xsl/common/fx_common_multibank.xsl" />
	<xsl:include href="../../core/xsl/common/e2ee_common.xsl" />
	<xsl:include href="../../core/xsl/system/sy_reauthenticationdialog.xsl" />
	<xsl:include href="../../Audit/audittrail.xsl"/>
  
	<xsl:output method="html" version="4.01" indent="no" encoding="UTF-8" omit-xml-declaration="yes" />
	<xsl:template match="/">
		<xsl:apply-templates select="ft_tnx_record"/>
	</xsl:template>
	
	<xsl:template match="ft_tnx_record">
		<!-- Preloader -->
		<xsl:call-template name="loading-message"/>
		<div>
			<xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute>
			<!-- Form #0 : Main Form -->
			<xsl:call-template name="form-wrapper">
				<xsl:with-param name="name" select="$main-form-name" />
				<xsl:with-param name="validating">Y</xsl:with-param>
				<xsl:with-param name="content">
					<!-- Disclaimer Notice -->
					<xsl:call-template name="disclaimer" />
					<xsl:call-template name="hidden-fields" />
					<xsl:if test="$displaymode='edit'">
<!-- 						<div id="INT_DISCLAIMER">
							<xsl:call-template name="simple-disclaimer">
								<xsl:with-param name="label">XSL_FT_MF_DISCLAIMER</xsl:with-param>
							</xsl:call-template>
						</div> -->
					</xsl:if>
					<div>						
						<!-- Display common menu. -->
						<xsl:call-template name="menu">
							<xsl:with-param name="show-reject">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">Y</xsl:when>
									<xsl:otherwise>N</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<xsl:with-param name="show-return">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>Y</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<xsl:with-param name="show-submit">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>Y</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<xsl:with-param name="show-save">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>Y</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
						<xsl:with-param name="show-template">
								<xsl:choose>
									<xsl:when test="bulk_ref_id[.!='']">N</xsl:when>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>N</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param> 
						</xsl:call-template>
						<xsl:call-template name="server-message">
							<xsl:with-param name="name">server_message</xsl:with-param>
							<xsl:with-param name="content"><xsl:value-of select="message" /></xsl:with-param>
							<xsl:with-param name="appendClass">serverMessage</xsl:with-param>
						</xsl:call-template>
						<!-- Reauthentication -->
					<!-- Comment on 21 July 2016 	-->
					<xsl:call-template name="reauthentication" /> 
						<!-- Transfer sections -->						
						<xsl:call-template name="int-general-details"/>
						  <!-- Commented on 21 July 2016 - Field not required
						  <xsl:call-template name="recurring_content"/> -->
						<!-- <xsl:call-template name="int-transfer-to-details" /> -->
						<!--  Commented and replaced with the new MF template
						<xsl:call-template name="mf-transaction-details" /> -->
						<xsl:call-template name="mutual-funds-details" />
						
						<xsl:if test="$optionmode!='CANCEL'">
     						<xsl:call-template name="comments-for-return">
	  							<xsl:with-param name="value"><xsl:value-of select="return_comments"/></xsl:with-param>
	   							<xsl:with-param name="mode"><xsl:value-of select="$mode"/></xsl:with-param>
   	 						</xsl:call-template>
						</xsl:if>

						<!-- Display common menu, this time under the form -->
						<xsl:call-template name="menu">
							<xsl:with-param name="second-menu">Y</xsl:with-param>
							<xsl:with-param name="show-reject">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">Y</xsl:when>
									<xsl:otherwise>N</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<xsl:with-param name="show-return">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>Y</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<xsl:with-param name="show-template">
								<xsl:choose>
									<xsl:when test="bulk_ref_id[.='']">N</xsl:when>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>N</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<xsl:with-param name="show-submit">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>Y</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<xsl:with-param name="show-save">
								<xsl:choose>
									<xsl:when test="$optionmode='CANCEL'">N</xsl:when>
									<xsl:otherwise>Y</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
						</xsl:call-template>
					</div>
				</xsl:with-param>
			</xsl:call-template>
			<xsl:call-template name="realform" />    
		</div>
		
	   <!--  Collaboration Window -->   
	   <xsl:if test="$collaborationmode != 'none' and (not(bulk_ref_id) or bulk_ref_id[.=''])">
	   	<xsl:call-template name="collaboration">
		    <xsl:with-param name="editable">true</xsl:with-param>
		    <xsl:with-param name="productCode"><xsl:value-of select="$product-code"/></xsl:with-param>
		    <xsl:with-param name="contextPath"><xsl:value-of select="$contextPath"/></xsl:with-param>
		    <xsl:with-param name="bank_name_widget_id">issuing_bank_name</xsl:with-param>
			<xsl:with-param name="bank_abbv_name_widget_id">issuing_bank_abbv_name</xsl:with-param>
		</xsl:call-template>
		<script>
			dojo.ready(function(){			
         	  	misys._config = misys._config || {};			
				misys._config.task_mode = '<xsl:value-of select="collabutils:getProductTaskMode($rundata, $product-code, sub_product_code)"/>';
			});
	  	</script>
	   </xsl:if>
		   
		<!-- Audit Trail -->
		<xsl:call-template name="audittrail"/>
		
		<!-- Javascript imports  -->
		<xsl:call-template name="js-imports"/>
		 
	</xsl:template>
 
	<!--
	Real form for FT INT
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
					<xsl:if test="$option='CANCEL'">
						<xsl:call-template name="hidden-field">
							<xsl:with-param name="name">option</xsl:with-param>
							<xsl:with-param name="value" select="$option"/>
						</xsl:call-template>
					</xsl:if>
					<xsl:call-template name="hidden-field">
						<xsl:with-param name="name">mode</xsl:with-param>
						<xsl:with-param name="value" select="$mode"/>
					</xsl:call-template> 
					<xsl:call-template name="hidden-field">
						<xsl:with-param name="name">tnxtype</xsl:with-param>
						<xsl:with-param name="value">01</xsl:with-param>
					</xsl:call-template>
					<xsl:call-template name="hidden-field">
						<xsl:with-param name="name">attIds</xsl:with-param>
						<xsl:with-param name="value"/>
					</xsl:call-template>
					<xsl:call-template name="hidden-field">
						<xsl:with-param name="name">TransactionData</xsl:with-param>
						<xsl:with-param name="value"/>
					</xsl:call-template>
					<xsl:if test="$displaymode='edit' and banks_fx_rates/fx_bank_params and banks_fx_rates/fx_bank_params/fx_product/fx_assign_products[.='Y']">
						<xsl:call-template name="hidden-field">
							<xsl:with-param name="name">fxinteresttoken</xsl:with-param>
						</xsl:call-template>
					</xsl:if>
					<xsl:call-template name="hidden-field">
				      <xsl:with-param name="name">productcode</xsl:with-param>
				      <xsl:with-param name="value" select="$product-code"/>
				     </xsl:call-template>
				     <xsl:call-template name="hidden-field">
				    	<xsl:with-param name="name">subproductcode</xsl:with-param>
				    	<xsl:with-param name="value"><xsl:value-of select="sub_product_code"/></xsl:with-param>
				   	 </xsl:call-template>
					<xsl:call-template name="e2ee_transaction"/>
					<xsl:call-template name="reauth_params"/>
				</div>
			</xsl:with-param>
		</xsl:call-template>
	</xsl:template>
	
	<!-- Additional JS imports for this form are -->
	<!-- added here. -->
	<xsl:template name="js-imports">
		<xsl:call-template name="common-js-imports">
			<xsl:with-param name="binding">misys.client.binding.customer.cash.create_ft_mf</xsl:with-param>
			<xsl:with-param name="override-help-access-key">
			     <xsl:choose>
			       <xsl:when test="$option ='CANCEL'">FT_CANCEL</xsl:when>
			       <xsl:otherwise>FT_01</xsl:otherwise>
			     </xsl:choose>
 		  </xsl:with-param> 
		</xsl:call-template>
 	</xsl:template>
 	<!-- 
	<xsl:template name="int-transfer-to-details">
		<xsl:variable name="pre-approved_beneficiary_only" select="not(securitycheck:hasPermission(utils:getUserACL($rundata),'ft_regular_beneficiary_access',utils:getUserEntities($rundata)))"/>
	</xsl:template> -->
    
	<xsl:template name="mf-transaction-details">	 	
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_TRANSACTION_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
			  <xsl:call-template name="column-container">
			     <xsl:with-param name="content">
			       <xsl:call-template name="column-wrapper">
			             <xsl:with-param name="content">
			         <!-- Not required Amount Details
			         <xsl:call-template name="transaction-amt-details">
				       <xsl:with-param name="override-product-code">ft</xsl:with-param>
				     </xsl:call-template>			-->
				     <!--  Commented on 21 July 2016 Fields not required	
				<xsl:if test="bulk_ref_id[.!=''] and sub_product_code [.='IBG' or .='IBGEX']">
					<xsl:call-template name="input-field">
						<xsl:with-param name="label">XSL_BK_PARTICULARS</xsl:with-param>
						<xsl:with-param name="name">bk_particular</xsl:with-param>
						<xsl:with-param name="fieldsize">small</xsl:with-param>
						<xsl:with-param name="size">12</xsl:with-param>
						<xsl:with-param name="maxsize">12</xsl:with-param>	
					</xsl:call-template> 
				</xsl:if>  -->
				
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">iss_date_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="iss_date"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">sub_product_code_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="sub_product_code"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">display_entity_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="entity"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">ft_cur_code_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="ft_cur_code"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">applicant_act_cur_code_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="applicant_act_cur_code"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">ft_amt_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="ft_amt"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">recurring_start_date_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="recurring_start_date"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">recurring_end_date_unsigned</xsl:with-param>
			     	<xsl:with-param name="value" select="recurring_end_date"></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">				
					<xsl:with-param name="name">base_cur_code</xsl:with-param>
				    <xsl:with-param name="value" select="base_cur_code"></xsl:with-param>
				</xsl:call-template> 
				</xsl:with-param>
	    	</xsl:call-template>
		   </xsl:with-param>
	       </xsl:call-template>
	    </xsl:with-param>
	  </xsl:call-template>				
	</xsl:template>
	
	<xsl:template name="int-general-details">
		<xsl:param name="show-template-id">Y</xsl:param>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
			  <xsl:call-template name="column-container">
				 <xsl:with-param name="content">			 
			  <xsl:call-template name="column-wrapper">
			     <xsl:with-param name="content">
				<xsl:choose>
					<xsl:when test="bulk_ref_id[.!='']">
						<div id="display_bulk_ref_id_row" class="field">
							<span class="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_BK_REF_ID')"/></span>
							<div class="content"><xsl:value-of select="bulk_ref_id"/></div> 
						</div>
						<!-- Hide the Entity Field-->
						<xsl:if test="entities[number(.) &gt; 0]">
							<div id="display_entity_row" class="field">
								<span class="label"><xsl:value-of select="localization:getGTPString($language, 'ENTITY_LABEL')"/></span>
								<div class="content"><xsl:value-of select="entity"/></div> 
							</div>
							<xsl:call-template name="hidden-field">
						       <xsl:with-param name="name">entity</xsl:with-param>
						    </xsl:call-template>
						</xsl:if>-->
						
						<!-- 
						 <div id="display_sub_product_code_row" class="field">
							<span class="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_JURISDICTION_SUB_PRODUCT')"/></span>
							<div class="content"><xsl:if test="sub_product_code[.!='']"><xsl:value-of select="localization:getDecode($language, 'N047', concat(sub_product_code,'_BK'))"/></xsl:if></div> 
						</div> -->
					</xsl:when>
					<xsl:otherwise>
					<xsl:if test="$displaymode='view' and entities[number(.) &gt; 0]">                                     
 	 	 				 <!-- Hide Entity Fields -->
 	 	 				 <div id="display_entity_row" class="field">
 	 	 				 <span class="label"><xsl:value-of select="localization:getGTPString($language, 'ENTITY_LABEL')"/></span>
 	 	 				 <div class="content"><xsl:value-of select="entity"/></div> 
 	 	 				 </div> 
 	 	 				 <!-- -->
 	 	 				                                                   
 	 				 </xsl:if>
 	 				 <xsl:if test="$displaymode='view'">                                     
 	 	 				 <xsl:call-template name="hidden-field">
	   						 <xsl:with-param name="name">ref_id</xsl:with-param>
	   						 <xsl:with-param name="value" select="ref_id"/>
   						</xsl:call-template>
 	 				 </xsl:if>
 	 				
						<xsl:call-template name="input-field">
							<xsl:with-param name="label">XSL_JURISDICTION_SUB_PRODUCT</xsl:with-param>	
							<xsl:with-param name="id">sub_product_view</xsl:with-param>
							<xsl:with-param name="value"><xsl:value-of select="localization:getDecode($language, 'N047', 'MF')"/></xsl:with-param>
							<xsl:with-param name="override-displaymode">view</xsl:with-param>
						</xsl:call-template>
						
 						<xsl:call-template name="input-field">
							<xsl:with-param name="label">XSL_MF_MODE</xsl:with-param>
							<xsl:with-param name="name">mf_mode</xsl:with-param>
							<xsl:with-param name="value">
								<xsl:choose>
								<xsl:when test="$option='BUY_MF' and $displaymode='edit'"><xsl:value-of select="localization:getGTPString($language, 'BUY_MF')"/></xsl:when>
								<xsl:when test="$option='SELL_MF' and $displaymode='edit'"><xsl:value-of select="localization:getGTPString($language, 'SELL_MF')"/></xsl:when>							
								<xsl:otherwise>
									<xsl:if test="mf_mode[.='BUY']"><xsl:value-of select="localization:getGTPString($language, 'BUY_MF')"/></xsl:if>
									<xsl:if test="mf_mode[.='SELL']"><xsl:value-of select="localization:getGTPString($language, 'SELL_MF')"/></xsl:if>
								</xsl:otherwise>
								</xsl:choose>
							</xsl:with-param>
							<!--  <xsl:with-param name="value">BUY</xsl:with-param> -->
							<xsl:with-param name="override-displaymode">view</xsl:with-param>
						</xsl:call-template>
						<!-- Athar AK (Start) -->
						<xsl:call-template name="hidden-field">
							<xsl:with-param name="name">mf_mode</xsl:with-param>
							<xsl:with-param name="value">
								<xsl:choose>
								<xsl:when test="$option='BUY_MF' and $displaymode='edit'">BUY</xsl:when>
								<xsl:when test="$option='SELL_MF' and $displaymode='edit'">SELL</xsl:when>	
								<xsl:otherwise>
									<xsl:if test="mf_mode[.='BUY']">BUY</xsl:if>
									<xsl:if test="mf_mode[.='SELL']">SELL</xsl:if>
								</xsl:otherwise>						
								</xsl:choose>
							</xsl:with-param>							
							<!--  <xsl:with-param name="value">BUY</xsl:with-param> -->
						</xsl:call-template> 
					
						<!-- Athar AK (End) -->
						<!-- Entity Field -->
						<xsl:if test="entities[number(.) &gt; 0]">
							<xsl:call-template name="entity-field">
								<xsl:with-param name="required">Y</xsl:with-param>
							    <xsl:with-param name="button-type">entity</xsl:with-param>
							    <xsl:with-param name="prefix">applicant</xsl:with-param>
							    <xsl:with-param name="override-sub-product-code">FT:MF</xsl:with-param>
						    </xsl:call-template>
						</xsl:if> 
	<!-- Farhan MF Start 					
				    	<xsl:call-template name="user-account-field">
					     	<xsl:with-param name="label">XSL_TRANSFER_FROM</xsl:with-param>
						    <xsl:with-param name="name">applicant</xsl:with-param>
						    <xsl:with-param name="entity-field">entity</xsl:with-param>
						    <xsl:with-param name="dr-cr">debit</xsl:with-param>
						    <xsl:with-param name="show-product-types">N</xsl:with-param>
						    <xsl:with-param name="product_types">FT:MF</xsl:with-param>
						    <xsl:with-param name="product-types-required">Y</xsl:with-param>
						    <xsl:with-param name="required">Y</xsl:with-param>
				    	</xsl:call-template>
Farhan MF End	 -->			    	
					</xsl:otherwise>
				</xsl:choose>
				<xsl:if test="$displaymode='edit'">
			        <script>
			        	dojo.ready(function(){
			        		misys._config = misys._config || {};
							misys._config.customerReferences = {};
							<xsl:apply-templates select="avail_main_banks/bank" mode="customer_references"/>
						});
					</script>
				</xsl:if>
				<!-- Commented on 21 July - 2016 -Field not Required
					<xsl:if test="$displaymode='edit'">
					<xsl:call-template name="recurring_checkbox" />
				</xsl:if> --> 
			
				</xsl:with-param>
			 </xsl:call-template>
				 <xsl:call-template name="column-wrapper">
				 <xsl:with-param name="content">
				 <!-- 
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">BANK_LABEL</xsl:with-param>	
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="id">issuing_bank_name_view</xsl:with-param>
					<xsl:with-param name="value" select="issuing_bank/name" />
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
				</xsl:call-template>
				 -->
				<xsl:call-template name="common-general-details">
					<xsl:with-param name="show-cust-ref-id">N</xsl:with-param>
					 <xsl:with-param name="show-template-id">N</xsl:with-param>
						<!--<xsl:choose>
							<xsl:when test="bulk_ref_id[.!='']">N</xsl:when>
							<xsl:otherwise><xsl:value-of select="$show-template-id"/></xsl:otherwise>
						</xsl:choose>
					</xsl:with-param> -->
				</xsl:call-template>				  		
			</xsl:with-param>
		</xsl:call-template>
		</xsl:with-param>
		</xsl:call-template>
	  </xsl:with-param>
    </xsl:call-template>
	</xsl:template>
	   
	   
		
		    <xsl:template name="mutual-funds-details">
			<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_BALANCE_CERTIFICATE_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
		 	<div>
		 	
		 	<!-- Athar K (Start) - FIELDS FOR BUY MODE -->
		 	<xsl:choose>
		 	<xsl:when test="$option='BUY_MF' and $displaymode='edit'">
		 			 	
				<!-- 
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_ORDER_NUMBER_MF</xsl:with-param>
					<xsl:with-param name="name">order_number</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
				    <xsl:with-param name="disabled">Y</xsl:with-param> 
				</xsl:call-template>
				 -->
			
				<!-- Changes by Athar K (Start) -->
				<xsl:call-template name="select-field">
						<xsl:with-param name="label">XSL_MF_CUSTOMER_NUMBER</xsl:with-param>
						<xsl:with-param name="name">cust_ref_id</xsl:with-param>
						<xsl:with-param name="fieldsize">medium</xsl:with-param>
					    <xsl:with-param name="required">Y</xsl:with-param> 
				</xsl:call-template>	  					 
				
					<xsl:call-template name="hidden-field">
				      <xsl:with-param name="name">cust_ref_id_hidden</xsl:with-param>
				      <xsl:with-param name="value" select="cust_ref_id"/>
				     </xsl:call-template>

				<xsl:call-template name="select-field">
                    <xsl:with-param name="label">XSL_FUND_MF</xsl:with-param>
                    <xsl:with-param name="name">fund_mf</xsl:with-param>
                    <xsl:with-param name="options">
                	<xsl:choose>
	                    <xsl:when test="$displaymode='edit'">
	                     <option value="2">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_FND_OSL')"/>
	                        </option>
	                        <option value="3">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_ISTET')"/>
	                        </option>
	                     <option value="4">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_AMN')"/>
	                        </option>
	                     <option value="5">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_HEMY')"/>
	                        </option>
	                     <option value="6">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_THAB')"/>
	                        </option>
	                     <option value="7">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_MISR')"/>
	                        </option>
	                     <option value="8">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_TAKA')"/>
	                        </option>                                                                                                                        
	                    </xsl:when>
					<xsl:otherwise>
						<xsl:choose>
						       <xsl:when test="fund_mf = '2'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_FND_OSL')"/></xsl:when>
						       <xsl:when test="fund_mf = '3'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_ISTET')"/></xsl:when>
						       <xsl:when test="fund_mf = '4'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_AMN')"/></xsl:when>
						       <xsl:when test="fund_mf = '5'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_HEMY')"/></xsl:when>
						       <xsl:when test="fund_mf = '6'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_THAB')"/></xsl:when>
						       <xsl:when test="fund_mf = '7'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_MISR')"/></xsl:when>
						       <xsl:when test="fund_mf = '8'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_TAKA')"/></xsl:when>
						  
						</xsl:choose>
					</xsl:otherwise>
					</xsl:choose>
						</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param>
                    </xsl:call-template>
                   
			    <!-- Changes by Athar K (End) -->
	
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_UNIT_PRICE_MF</xsl:with-param>
					<xsl:with-param name="name">unit_price</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="disabled">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param> 
				</xsl:call-template>
	
		    	<xsl:call-template name="user-account-field-Custom">
			     	<xsl:with-param name="label">XSL_DEBIT_ACCOUNT_MF</xsl:with-param>
				    <xsl:with-param name="name">applicant</xsl:with-param>
				    <xsl:with-param name="entity-field">entity</xsl:with-param>
				    <xsl:with-param name="dr-cr">debit</xsl:with-param>
				    <xsl:with-param name="show-product-types">N</xsl:with-param>
				    <xsl:with-param name="product_types">FT:MF</xsl:with-param>
				    <xsl:with-param name="product-types-required">Y</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param>
		    	</xsl:call-template>
		    	
		    	<!-- section added here to display the account description -->
   										<xsl:call-template name="input-field">   
     											<xsl:with-param name="label">XSL_DESCRIPTION_CUST</xsl:with-param>  	 
	  											<xsl:with-param name="name">applicant_act_description</xsl:with-param>
	  											<xsl:with-param name="readonly">Y</xsl:with-param>
   										</xsl:call-template>
   										
   										<xsl:call-template name="input-field">   
     											<xsl:with-param name="label">XSL_ACCOUNT_BALANCE</xsl:with-param>  	 
	  											<xsl:with-param name="name">AccountBalance</xsl:with-param>
	  											<xsl:with-param name="fieldsize">small</xsl:with-param>
	  											<xsl:with-param name="readonly">Y</xsl:with-param>
   										</xsl:call-template>
   				
				    	<!--  -->
		    	
		    	<!--xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_CUSTOMER_NUMBER_MF</xsl:with-param>	
					<xsl:with-param name="name">cust_ref_id</xsl:with-param>
					<xsl:with-param name="size">16</xsl:with-param>
					<xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_LENGTH')"/></xsl:with-param>
					<xsl:with-param name="regular-expression">
							<xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_VALIDATION_REGEX')"/>
					</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="cust_ref_id"/></xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template-->
				
				<xsl:call-template name="currency-field">
					<xsl:with-param name="label">XSL_AMOUNTDETAILS_TRANSFER</xsl:with-param>
					<xsl:with-param name="name">ft_amt</xsl:with-param>
					<xsl:with-param name="product-code">ft</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="currency-readonly">Y</xsl:with-param>
					<xsl:with-param name="show-button">N</xsl:with-param>
   					<xsl:with-param name="override-currency-value">EGP</xsl:with-param>
				</xsl:call-template>
	
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_TOTAL_NUMBER_MF</xsl:with-param>
					<xsl:with-param name="name">total_number</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>
			
			</xsl:when>							
			<!-- Athar K (End) - FIELDS FOR BUY MODE -->
			
			<!-- Athar K (Start) - FIELDS FOR SELL MODE -->
			<xsl:when test="$option='SELL_MF' and $displaymode='edit'">
				
				<!--  
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_ORDER_NUMBER_MF</xsl:with-param>
					<xsl:with-param name="name">order_number</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
			    	<xsl:with-param name="disabled">Y</xsl:with-param> 
				</xsl:call-template>
				-->
				<xsl:call-template name="select-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_NUMBER</xsl:with-param>
					<xsl:with-param name="name">cust_ref_id</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
				</xsl:call-template>	  					 

				<xsl:call-template name="hidden-field">
			      <xsl:with-param name="name">cust_ref_id_hidden</xsl:with-param>
			      <xsl:with-param name="value" select="cust_ref_id"/>
			     </xsl:call-template>
				
				<!-- Changes by Athar K (Start) -->
		<xsl:call-template name="select-field">
                    <xsl:with-param name="label">XSL_FUND_MF</xsl:with-param>
                    <xsl:with-param name="name">fund_mf</xsl:with-param>
                    <xsl:with-param name="options">
                <xsl:choose>
                    <xsl:when test="$displaymode='edit'">
                     <option value="2">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_FND_OSL')"/>
                        </option>
                        <option value="3">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_ISTET')"/>
                        </option>
                     <option value="4">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_AMN')"/>
                        </option>
                     <option value="5">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_HEMY')"/>
                        </option>
                     <option value="6">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_THAB')"/>
                        </option>
                     <option value="7">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_MISR')"/>
                        </option>
                     <option value="8">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_TAKA')"/>
                        </option>                                                                                                                        
                    </xsl:when>
						<xsl:otherwise>
						<xsl:choose>
						       <xsl:when test="fund_mf = '2'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_FND_OSL')"/></xsl:when>
						       <xsl:when test="fund_mf = '3'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_ISTET')"/></xsl:when>
						       <xsl:when test="fund_mf = '4'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_AMN')"/></xsl:when>
						       <xsl:when test="fund_mf = '5'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_HEMY')"/></xsl:when>
						       <xsl:when test="fund_mf = '6'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_THAB')"/></xsl:when>
						       <xsl:when test="fund_mf = '7'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_MISR')"/></xsl:when>
						       <xsl:when test="fund_mf = '8'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_TAKA')"/></xsl:when>
						  
						</xsl:choose>
						</xsl:otherwise>
						</xsl:choose>
						</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param> 
                    </xsl:call-template>
				<!-- Changes by Athar K (End) -->
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_UNIT_PRICE_MF</xsl:with-param>
					<xsl:with-param name="name">unit_price</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param> 
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_UNITS_HELD_MF</xsl:with-param>
					<xsl:with-param name="name">units_held</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="user-account-field-Custom">
			     	<xsl:with-param name="label">XSL_CREDIT_ACCOUNT_MF</xsl:with-param>
				    <xsl:with-param name="name">applicant</xsl:with-param>
				    <xsl:with-param name="entity-field">entity</xsl:with-param>
				    <xsl:with-param name="dr-cr">credit</xsl:with-param>
				    <xsl:with-param name="show-product-types">N</xsl:with-param>
				    <xsl:with-param name="product_types">FT:MF</xsl:with-param>
				    <xsl:with-param name="product-types-required">Y</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>
				
				<!-- section added here to display the account description -->
   										<xsl:call-template name="input-field">   
     											<xsl:with-param name="label">XSL_DESCRIPTION_CUST</xsl:with-param>  	 
	  											<xsl:with-param name="name">applicant_act_description</xsl:with-param>
	  											<xsl:with-param name="readonly">Y</xsl:with-param>
   										</xsl:call-template>
				    	<!--  -->
				
				<!--xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_CUSTOMER_NUMBER_MF</xsl:with-param>	
					<xsl:with-param name="name">cust_ref_id</xsl:with-param>
					<xsl:with-param name="size">16</xsl:with-param>
					<xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_LENGTH')"/></xsl:with-param>
					<xsl:with-param name="regular-expression">
							<xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_VALIDATION_REGEX')"/>
					</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="cust_ref_id"/></xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template-->
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_NUMBER_UNIT_SOLD_MF</xsl:with-param>
					<xsl:with-param name="name">total_number</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>
				
			</xsl:when>
			
			<xsl:otherwise>
				
				<!--  
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_ORDER_NUMBER_MF</xsl:with-param>
					<xsl:with-param name="name">order_number</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
					<xsl:with-param name="disabled">Y</xsl:with-param>
				</xsl:call-template>
				-->
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_CUSTOMER_NUMBER_MF</xsl:with-param>	
					<xsl:with-param name="name">cust_ref_id</xsl:with-param>
					<xsl:with-param name="size">16</xsl:with-param>
					<xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_LENGTH')"/></xsl:with-param>
					<xsl:with-param name="regular-expression">
							<xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_VALIDATION_REGEX')"/>
					</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="cust_ref_id"/></xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="hidden-field">
			      <xsl:with-param name="name">cust_ref_id_hidden</xsl:with-param>
			      <xsl:with-param name="value" select="cust_ref_id"/>
			     </xsl:call-template>
				
				<!-- Changes by Athar K (Start) -->
		<xsl:call-template name="select-field">
                    <xsl:with-param name="label">XSL_FUND_MF</xsl:with-param>
                    <xsl:with-param name="name">fund_mf</xsl:with-param>
                    <xsl:with-param name="options">
                <xsl:choose>
                    <xsl:when test="$displaymode='edit'">
                     <option value="2">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_FND_OSL')"/>
                        </option>
                        <option value="3">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_ISTET')"/>
                        </option>
                     <option value="4">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_AMN')"/>
                        </option>
                     <option value="5">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_HEMY')"/>
                        </option>
                     <option value="6">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_THAB')"/>
                        </option>
                     <option value="7">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_MISR')"/>
                        </option>
                     <option value="8">
                            <xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_TAKA')"/>
                        </option>                                                                                                                        
                    </xsl:when>
						<xsl:otherwise>
						<xsl:choose>
						       <xsl:when test="fund_mf = '2'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_FND_OSL')"/></xsl:when>
						       <xsl:when test="fund_mf = '3'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_ISTET')"/></xsl:when>
						       <xsl:when test="fund_mf = '4'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_AMN')"/></xsl:when>
						       <xsl:when test="fund_mf = '5'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_HEMY')"/></xsl:when>
						       <xsl:when test="fund_mf = '6'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_THAB')"/></xsl:when>
						       <xsl:when test="fund_mf = '7'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_MISR')"/></xsl:when>
						       <xsl:when test="fund_mf = '8'"><xsl:value-of select="localization:getGTPString($language, 'XSL_FUND_MF_LNG_TAKA')"/></xsl:when>
						  
						</xsl:choose>
						</xsl:otherwise>
						</xsl:choose>
						</xsl:with-param>
                    </xsl:call-template>
				<!-- Changes by Athar K (End) -->
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_UNIT_PRICE_MF</xsl:with-param>
					<xsl:with-param name="name">unit_price</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="disabled">Y</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_UNITS_HELD_MF</xsl:with-param>
					<xsl:with-param name="name">units_held</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="disabled">Y</xsl:with-param>
				</xsl:call-template>
				
				<xsl:call-template name="user-account-field-Custom">
			     	<xsl:with-param name="label">
			     		<xsl:if test="mf_mode[.='BUY']">XSL_DEBIT_ACCOUNT_MF</xsl:if>
			     		<xsl:if test="mf_mode[.='SELL']">XSL_CREDIT_ACCOUNT_MF</xsl:if>
			     		</xsl:with-param>
				    <xsl:with-param name="name">applicant</xsl:with-param>
				    <xsl:with-param name="entity-field">entity</xsl:with-param>
				    <xsl:with-param name="show-product-types">N</xsl:with-param>
				    <xsl:with-param name="product_types">FT:MF</xsl:with-param>
				    <xsl:with-param name="product-types-required">Y</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>
				
				<!-- section added here to display the account description -->
   										<xsl:call-template name="input-field">   
     											<xsl:with-param name="label">XSL_DESCRIPTION_CUST</xsl:with-param>  	 
	  											<xsl:with-param name="name">applicant_act_description</xsl:with-param>
	  											<xsl:with-param name="readonly">Y</xsl:with-param>
   										</xsl:call-template>
				    	<!--  -->
				
				
				
				<!--xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_CUSTOMER_NUMBER_MF</xsl:with-param>	
					<xsl:with-param name="name">cust_ref_id</xsl:with-param>
					<xsl:with-param name="size">16</xsl:with-param>
					<xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_LENGTH')"/></xsl:with-param>
					<xsl:with-param name="regular-expression">
							<xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_VALIDATION_REGEX')"/>
					</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="cust_ref_id"/></xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
				</xsl:call-template-->
				
				<xsl:if test="mf_mode[.='BUY']">
				<xsl:call-template name="currency-field">
					<xsl:with-param name="label">XSL_AMOUNTDETAILS_TRANSFER</xsl:with-param>
					<xsl:with-param name="name">ft_amt</xsl:with-param>
					<xsl:with-param name="product-code">ft</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
					<xsl:with-param name="currency-readonly">Y</xsl:with-param>
					<xsl:with-param name="show-button">N</xsl:with-param>
				</xsl:call-template>
				</xsl:if>
				
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">
						<xsl:if test="mf_mode[.='BUY']">XSL_TOTAL_NUMBER_MF</xsl:if>
			     		<xsl:if test="mf_mode[.='SELL']">XSL_NUMBER_UNIT_SOLD_MF</xsl:if>
					</xsl:with-param>
					<xsl:with-param name="name">total_number</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>
				
			</xsl:otherwise>
			
			</xsl:choose>
			<!-- Athar K (End) - FIELDS FOR SELL MODE -->
			
			</div>
			<div style=" color: red; margin-left: 130px; font-weight: bold;">
				<xsl:value-of select="localization:getGTPString($language, 'XSL_MUTUAL_MSG_MF')"/>
			</div>
			
			</xsl:with-param>
			</xsl:call-template>
			</xsl:template>							   	
			
</xsl:stylesheet>
