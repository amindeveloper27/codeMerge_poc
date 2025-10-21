<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
 Transaction Bulk (BK) Form, Customer Side.

Copyright (c) 2000-2011 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      23/03/2012
author:    Pavan Kumar
##########################################################
-->

<!DOCTYPE xsl:stylesheet [
  <!ENTITY nbsp "&#160;">
]>

<xsl:stylesheet 
		version="1.0" 
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
        xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
        xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
        xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
        xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
        exclude-result-prefixes="localization securitycheck utils defaultresource">
        
	<!-- Additional hidden fields for this form are  -->
	<!-- added here. -->
	<xsl:template name="bk-hidden-fields">
		<xsl:call-template name="common-hidden-fields">
			<xsl:with-param name="show-cust_ref_id">N</xsl:with-param>
			<xsl:with-param name="show-type">N</xsl:with-param>
			<xsl:with-param name="additional-fields">	
				<xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">entity_hidden</xsl:with-param>
				   <xsl:with-param name="value"><xsl:value-of select="entity"/></xsl:with-param>
				</xsl:call-template>	
				<xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">applicant_act_nickname</xsl:with-param>
				   <xsl:with-param name="value"><xsl:value-of select="applicant_act_nickname"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">applicant_collection_act_nickname</xsl:with-param>
				   <xsl:with-param name="value"><xsl:value-of select="applicant_collection_act_nickname"/></xsl:with-param>
				</xsl:call-template>	
				<xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">bulk_template_id</xsl:with-param>
				</xsl:call-template>
			    <xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">bulk_ref_id</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">bulk_tnx_id</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">issuing_bank_name</xsl:with-param>
			       <xsl:with-param name="value"><xsl:value-of select="issuing_bank/name"/></xsl:with-param>
			    </xsl:call-template>
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">issuing_bank_abbv_name</xsl:with-param>
			       <xsl:with-param name="value"><xsl:value-of select="issuing_bank/abbv_name"/></xsl:with-param>
			    </xsl:call-template>
			    <xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">issuing_bank_iso_code</xsl:with-param>
			       <xsl:with-param name="value"><xsl:value-of select="issuing_bank/iso_code"/></xsl:with-param>
			    </xsl:call-template>
			    <xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">counterparty_details_name_1</xsl:with-param>
			       <xsl:with-param name="value"><xsl:value-of select="counterparties/counterparty/counterparty_name"/></xsl:with-param>
			    </xsl:call-template>
			    <xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">counterparty_details_position_1</xsl:with-param>
			       <xsl:with-param name="value">1</xsl:with-param>
			    </xsl:call-template>	
				<xsl:call-template name="hidden-field">
					<xsl:with-param name="name">beneficiary_mode</xsl:with-param>
				</xsl:call-template>
				<!-- >xsl:call-template name="hidden-field">
					<xsl:with-param name="name">child_sub_product_code</xsl:with-param>
				</xsl:call-template-->
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">applicant_abbv_name</xsl:with-param>
			    </xsl:call-template>
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">applicant_name</xsl:with-param>
			    </xsl:call-template>
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">applicant_address_line_1</xsl:with-param>
			    </xsl:call-template>
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">applicant_address_line_2</xsl:with-param>
			    </xsl:call-template>
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">applicant_dom</xsl:with-param>
			    </xsl:call-template>
				<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">applicant_reference</xsl:with-param>
			    </xsl:call-template>
			    <xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">product_code</xsl:with-param>
				   <xsl:with-param name="value">BK</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">sub_product_code</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
				   <xsl:with-param name="name">child_product_code</xsl:with-param>
				   <xsl:with-param name="value">FT</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
		       	   <xsl:with-param name="name">pre_approved_status</xsl:with-param>
		   		</xsl:call-template>
		   		<!-- Following fields are being used after implementaion of
		   			 entity level permission for product group and pay roll type
		   			 drop down on the UI, As these drop down are populated
		   			 dynamically so use these fields to when we reitrive
		   			 from draft and access in JS -->
		   		<xsl:call-template name="hidden-field">
		       	   <xsl:with-param name="name">bk_type_hidden</xsl:with-param>
		       	   <xsl:with-param name="value"><xsl:value-of select="bk_type"/></xsl:with-param>
		   		</xsl:call-template>
		   		<xsl:call-template name="hidden-field">
		       	   <xsl:with-param name="name">payroll_type_hidden</xsl:with-param>
		       	   <xsl:with-param name="value"><xsl:value-of select="payroll_type"/></xsl:with-param>
		   		</xsl:call-template>
		   		<xsl:call-template name="hidden-field">
			       <xsl:with-param name="name">bank_base_currency</xsl:with-param>
			       <xsl:with-param name="value"><xsl:value-of select="bank_base_currency"/></xsl:with-param>
			    </xsl:call-template>
		   		<!-- Include cross-references -->
		   		<xsl:apply-templates select="cross_references" mode="hidden_form"/>
			</xsl:with-param>
		</xsl:call-template>
	</xsl:template>
	
	<xsl:template name="bulk-general-details">
		<xsl:param name="show-child-transactions"/>
		<xsl:param name="show-eligible-bulks-for-merge"/>
		<xsl:param name="child-product-code"/>
		<xsl:if test="$child-product-code='FT' or $child-product-code=''">
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
				<xsl:call-template name="column-container">
					<xsl:with-param name="content">
						<xsl:call-template name="column-wrapper">
							<xsl:with-param name="content">
							   <xsl:if test="entities[number(.) &gt; 0]">
									<div id="display_entity_row" class="field">
										<span class="label"><xsl:value-of select="localization:getGTPString($language, 'ENTITY_LABEL')"/></span>
										<div class="content" id="display_entity"><xsl:value-of select="entity"/></div> 
									</div>
								</xsl:if>
								<!-- Bank to which Bulk-order needs to be linked to. -->
								<div id="display_customer_bank_row" class="field">
									<span class="label"><xsl:value-of select="localization:getGTPString($language, 'BANK_LABEL')"/>&nbsp;</span>
									<div class="content" id="display_customer_bank"><xsl:value-of select="issuing_bank/name"/></div> 
								</div>
								<xsl:if test="$displaymode='edit' or ($displaymode='view' and (bk_type='PAYMT' or bk_type='PAYRL'))">
								<div id="display_account_row" class="field">
									<span class="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_TRANSFER_FROM')"/>&nbsp;</span>
									<div class="content" id="display_account"><xsl:value-of select="applicant_act_name"/></div> 
								</div>
								</xsl:if>
								<xsl:if test="$displaymode='edit' or ($displaymode='view' and bk_type='COLLE')">
								<div id="display_to_account_row" class="field">
									<span class="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_TRANSFER_TO')"/>&nbsp;</span>
									<div class="content" id="display_to_account"><xsl:value-of select="applicant_act_name"/></div> 
								</div>
								</xsl:if>
								<xsl:call-template name="nickname-field-template"/>
								<div id="display_child_sub_product_code_row" class="field">
									<span class="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_JURISDICTION_SUB_PRODUCT')"/>&nbsp;</span>
									<div class="content" id="display_child_sub_product_code"><xsl:if test="child_sub_product_code[.!='']"><xsl:value-of select="localization:getDecode($language, 'N047', concat(child_sub_product_code,'_BK'))"/></xsl:if></div> 
								</div>
								<div id="product_group_row" class="field">
									<span class="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_BK_PRODUCT_GROUP')"/>&nbsp;</span>
									<xsl:if test="$displaymode='edit' or $displaymode='view'">
										<div class="content" id="product_group"><xsl:value-of select="localization:getDecode($language, 'N089',bk_type)"/></div>
										<xsl:if test="$displaymode='edit' or ($displaymode='view' and bk_type='PAYRL')">
											<div id="display_payroll_row" >
												<span class="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_BK_PAYROLL_TYPE_LABEL')"/>&nbsp;</span>
												<div class="content" id="display_payroll_type"><xsl:value-of select="localization:getDecode($language, 'N090', payroll_type)"/></div> 
											</div>
										</xsl:if>	
									</xsl:if>
								</div>
								<xsl:call-template name="input-field">	
								  <xsl:with-param name="label">XSL_GENERALDETAILS_BULK_DESCRIPTION</xsl:with-param>
								  <xsl:with-param name="name">narrative_additional_instructions</xsl:with-param>
								  <xsl:with-param name="size">50</xsl:with-param>
								  <xsl:with-param name="maxsize">50</xsl:with-param>
								  <xsl:with-param name="swift-validate">Y</xsl:with-param>
								</xsl:call-template>
								<div id="pre_approved_display_row" class="field">
								  <span class="label"/>
							        <div id="PAB" class="content">
							   	       <xsl:attribute name="style">
							   	         <xsl:choose>
							   	 	         <xsl:when test="pre_approved_status[.='Y']">display:inline</xsl:when>
							   	 	         <xsl:otherwise>display:none</xsl:otherwise>
							   	         </xsl:choose>
							   	       </xsl:attribute>
								      <xsl:value-of select="localization:getGTPString($language,'XSL_BULK_PAB_ONLY')"/>
							       </div> 
								</div>
						  </xsl:with-param>
						</xsl:call-template>
						<xsl:call-template name="column-wrapper">
						  <xsl:with-param name="appendClass">bulk-general-details-column-wrapper</xsl:with-param>
							<xsl:with-param name="content">
								<!-- xsl:call-template name="input-field">
									<xsl:with-param name="label">BANK_LABEL</xsl:with-param>
									<xsl:with-param name="fieldsize">small</xsl:with-param>
									<xsl:with-param name="value" select="issuing_bank/name" />
									<xsl:with-param name="override-displaymode">view</xsl:with-param>
								</xsl:call-template-->
							  	<xsl:call-template name="common-general-details">
						     		<xsl:with-param name="show-cust-ref-id">N</xsl:with-param>
						     		<xsl:with-param name="cross-ref-summary-option">FILE_DETAILS</xsl:with-param>
						  		</xsl:call-template><!--
								 TODO identify is sub_product_code or child subproduct code needs to be sent
								--><xsl:call-template name="business-date-field">
									<xsl:with-param name="label">XSL_GENERALDETAILS_TRANSFER_DATE</xsl:with-param>
									<xsl:with-param name="name">value_date</xsl:with-param>
									<xsl:with-param name="size">10</xsl:with-param>
									<xsl:with-param name="maxsize">10</xsl:with-param>
									<xsl:with-param name="required">Y</xsl:with-param>
									<xsl:with-param name="fieldsize">small</xsl:with-param>
									<xsl:with-param name="sub-product-code-widget-id">sub_product_code</xsl:with-param>
									<xsl:with-param name="bank-abbv-name-widget-id">issuing_bank_abbv_name</xsl:with-param>
									<xsl:with-param name="cur-code-widget-id">bk_total_amt_cur_code</xsl:with-param>									
								</xsl:call-template>
							  <xsl:if test="$displaymode ='view'">	
								<xsl:call-template name="hidden-field">
									<xsl:with-param name="name">value_date_unsigned</xsl:with-param>
									<xsl:with-param name="value" select="value_date"></xsl:with-param>
								</xsl:call-template>
							  </xsl:if>
								<xsl:choose>
				   	 	         <xsl:when test="cust_ref_id[.='']">
				   	 	         <xsl:call-template name="input-field">
									  <xsl:with-param name="label">XSL_GENERALDETAILS_BULK_REF_ID</xsl:with-param>	
									  <xsl:with-param name="name">cust_ref_id</xsl:with-param>
									  <xsl:with-param name="size">16</xsl:with-param>
									  <xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_LENGTH')"/></xsl:with-param>
									  <xsl:with-param name="regular-expression">
									  			<xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_VALIDATION_REGEX')"/>
									  </xsl:with-param>
									  <xsl:with-param name="value" select="ref_id"></xsl:with-param>
									  <xsl:with-param name="fieldsize">small</xsl:with-param>
								</xsl:call-template>				   	 	         
				   	 	         </xsl:when>
							   	 <xsl:otherwise>
							   	 <xsl:call-template name="input-field">
									  <xsl:with-param name="label">XSL_GENERALDETAILS_BULK_REF_ID</xsl:with-param>	
									  <xsl:with-param name="name">cust_ref_id</xsl:with-param>
									  <xsl:with-param name="size">16</xsl:with-param>
									  <xsl:with-param name="maxsize">64</xsl:with-param>
									  <xsl:with-param name="regular-expression">
									  			<xsl:value-of select="defaultresource:getResource('CUSTOMER_REFERENCE_CASH_VALIDATION_REGEX')"/>
									  </xsl:with-param>
									  <xsl:with-param name="fieldsize">small</xsl:with-param>
								</xsl:call-template>
							   	 </xsl:otherwise>
							   </xsl:choose>
								<div id="dialogTransaction" />
								<div dojoType="dijit.form.Form" id="transactionForm" method="post" />
								<div dojoType="dijit.form.Form" id="existingForm" method="post" >
								  <!--  Hidden field used to store list of Child transactions's ref id which has to be moved to other bulk when selected
								        Move to option
								        This is set from merge_demerge_bk.js -->
									<xsl:call-template name="hidden-field">
				 						<xsl:with-param name="name">list_keys</xsl:with-param>
									</xsl:call-template>
									<xsl:call-template name="hidden-field">
				 						<xsl:with-param name="name">merge_fts</xsl:with-param>
				 						 <xsl:with-param name="value"><xsl:value-of select="list_keys"/></xsl:with-param>
									</xsl:call-template>
								  <!-- 
								         Hidden field used to set destination bulk ref id, when destination bulk is selected for de merge.
								         This is set from merge_demerge_bk.js
								      -->
								    <xsl:call-template name="hidden-field">
				 						<xsl:with-param name="name">destination_bulk_ref_id</xsl:with-param>
									</xsl:call-template>
									<xsl:call-template name="hidden-field">
				 						<xsl:with-param name="name">destination_bulk_tnx_id</xsl:with-param>
									</xsl:call-template>
								</div>
							
						 </xsl:with-param>
						</xsl:call-template>
					</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="bulk-summary-details"/>
				<p>&nbsp;</p>
	      		<xsl:if test="$displaymode='edit'">
	      			<xsl:if test="not(item_access) or  (item_access[.='true'])  ">
	      				<div id="addTransactionButtonContainer">
							<xsl:call-template name="button-wrapper">
								<xsl:with-param name="label">XSL_BK_ADD_TRANSACTION</xsl:with-param>
								<xsl:with-param name="id">button_addtnx</xsl:with-param>
								<xsl:with-param name="onclick">misys.addTransaction();return false;</xsl:with-param>
								<xsl:with-param name="show-text-label">Y</xsl:with-param>
							</xsl:call-template>
						</div>
					</xsl:if>
				</xsl:if>
				<xsl:choose>
				<!--  This template is used from open from draft and open for merge
				      When from draft show the child transactions in the current bulk
				      when from open from merge show eligible bulks along with current bulk header info  -->
			    <xsl:when test="$show-child-transactions='Y'">     
					<xsl:if test="not(item_access) or  (item_access[.='true'])  ">
						<xsl:call-template name="topic-transaction-grid" />
					</xsl:if>
					 <xsl:if test="$displaymode = 'edit' and (not(item_access) or  (item_access[.='true'])) and ((bulk_copy_access[.='true']))">	
						<xsl:call-template name="move-items-button"/>
					  </xsl:if>	
				</xsl:when>	 
				<xsl:when test="$show-eligible-bulks-for-merge ='Y'">
				   <xsl:call-template name="topic-eligible-bulk-grid" />
				   <xsl:call-template name="move-items-new-bulk-button"/>
				</xsl:when>
				<xsl:otherwise>
				</xsl:otherwise>
				</xsl:choose>
			</xsl:with-param>
		</xsl:call-template>
		</xsl:if>
		<xsl:if test="$child-product-code='IN'">
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
					<xsl:call-template name="row-wrapper">
						<xsl:with-param name="label">XSL_BK_REF_ID</xsl:with-param>	
						<xsl:with-param name="content">
							<xsl:call-template name="input-field">
								  <xsl:with-param name="name">ref_id</xsl:with-param>
								  <xsl:with-param name="override-displaymode">view</xsl:with-param>
							</xsl:call-template>
							<xsl:call-template name="hidden-field">
								  <xsl:with-param name="name">ref_id</xsl:with-param>
								  <xsl:with-param name="value"><xsl:value-of select="ref_id"/></xsl:with-param>
							</xsl:call-template>
							<xsl:call-template name="hidden-field">
								<xsl:with-param name="name">bk_total_amt_cur_code</xsl:with-param>
								<xsl:with-param name="value"><xsl:value-of select="bk_total_amt_cur_code"/></xsl:with-param>
							</xsl:call-template>
							<xsl:call-template name="hidden-field">
								<xsl:with-param name="name">bk_total_amt</xsl:with-param>
								<xsl:with-param name="value"><xsl:value-of select="bk_total_amt"/></xsl:with-param>
							</xsl:call-template>
						</xsl:with-param>
					</xsl:call-template>
					<xsl:call-template name="bank-details" />
					<xsl:call-template name="bulk-summary-invoice-details"/>
					<p>&nbsp;</p>
					<xsl:if test="$show-child-transactions='Y'">     
						<xsl:call-template name="bulk-invoice-show-grid" />
					</xsl:if>
			</xsl:with-param>
		</xsl:call-template>
		<xsl:call-template name="bk-fscm-hidden-fields">
			     <xsl:with-param name="childProductCode">IN</xsl:with-param>
		</xsl:call-template>
		</xsl:if>
		<xsl:if test="$child-product-code='IP'">
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
			<xsl:with-param name="content">
					<xsl:call-template name="row-wrapper">
					<xsl:with-param name="label">XSL_BK_REF_ID</xsl:with-param>
						<xsl:with-param name="content">
							<xsl:call-template name="input-field">
								  <xsl:with-param name="name">ref_id</xsl:with-param>
								  <xsl:with-param name="override-displaymode">view</xsl:with-param>
							</xsl:call-template>
							<xsl:call-template name="hidden-field">
								  <xsl:with-param name="name">ref_id</xsl:with-param>
								  <xsl:with-param name="value"><xsl:value-of select="ref_id"/></xsl:with-param>
							</xsl:call-template>
							<xsl:call-template name="hidden-field">
								<xsl:with-param name="name">bk_total_amt_cur_code</xsl:with-param>
								<xsl:with-param name="value"><xsl:value-of select="bk_total_amt_cur_code"/></xsl:with-param>
							</xsl:call-template>
							<xsl:call-template name="hidden-field">
								<xsl:with-param name="name">bk_total_amt</xsl:with-param>
								<xsl:with-param name="value"><xsl:value-of select="bk_total_amt"/></xsl:with-param>
							</xsl:call-template>
						</xsl:with-param>
					</xsl:call-template>
					<xsl:call-template name="bank-details" />
					<xsl:call-template name="bulk-summary-invoice-details"/>
					<p>&nbsp;</p>
					<xsl:if test="$show-child-transactions='Y'">     
						<xsl:call-template name="bulk-invoice-payable-show-grid" />
					</xsl:if>
			</xsl:with-param>
		</xsl:call-template>
		<xsl:call-template name="bk-fscm-hidden-fields">
			     <xsl:with-param name="childProductCode">IP</xsl:with-param>
		</xsl:call-template>
		</xsl:if>
	</xsl:template>


	
	<xsl:template name="topic-transaction-grid">
		<p>&nbsp;</p>
		<div id="transactionGridContainer" class="widgetContainer">
			<div>
				<xsl:call-template name="animatedFieldSetHeader">
			   		<xsl:with-param name="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_HELPSEARCH_OPTIONS')"/></xsl:with-param>
			   		<xsl:with-param name="animateDivId">searchCriteria</xsl:with-param>
			   		<xsl:with-param name="prefix">searchCriteria</xsl:with-param>
			   		<xsl:with-param name="show">N</xsl:with-param>
			   	</xsl:call-template>
				<div>
				  <xsl:attribute name="id">searchCriteria</xsl:attribute>
					<xsl:attribute name="style">display:none;width:100%;padding-left:5px; </xsl:attribute>
					<div class="widgetContainer clear">
						<!--  <small><xsl:value-of select="localization:getGTPString($language, 'LIST_HELP_SDATA')"/></small>  -->
						<div name="TransactionSearchForm" id="TransactionSearchForm" dojoType="dijit.form.Form">
							<div id="search_ref_id_row" class="field">
								<label for="search_ref_id"><xsl:value-of select="localization:getGTPString($language, 'REFERENCEID_LABEL')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="search_ref_id" name="search_ref_id" dojoType="dijit.form.TextBox" maxlength="20" value="" size="14" />
								<input type="hidden" name="bulk_ref_id" id="search_bulk_ref_id" value="{ref_id}" dojoType="dijit.form.TextBox"/>
								<input type="hidden" name="bulk_tnx_id" id="search_bulk_tnx_id" value="{tnx_id}" dojoType="dijit.form.TextBox"/>
							</div>
							<!--CIB Customization-->
							<!--<xsl:if test="child_sub_product_code!='TPT' and child_sub_product_code!='INT' and child_sub_product_code!= 'MT103'"> -->
							<div id="bank_code_row" class="field">
								<label for="bank_code"><xsl:value-of select="localization:getGTPString($language, 'XSL_BANK_CODE')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="bank_code" name="bank_code" dojoType="dijit.form.TextBox" maxlength="20" value="" size="14" />
							</div>
							<div id="branch_code_row" class="field">
								<label for="branch_code"><xsl:value-of select="localization:getGTPString($language, 'XSL_BRANCH_CODE')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="branch_code" name="branch_code" dojoType="dijit.form.TextBox" maxlength="20" value="" size="14" />
							</div>
							<!--</xsl:if>-->
							<div id="ben_account_no_row" class="field">
								<label for="ben_account_no"><xsl:value-of select="localization:getGTPString($language, 'ACCOUNTNO_LABEL')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="ben_account_no" name="ben_account_no" dojoType="dijit.form.TextBox" maxlength="32" value="" size="14" />
							</div>
							<div id="ben_account_name_row" class="field">
								<label for="ben_account_name"><xsl:value-of select="localization:getGTPString($language, 'BENEFICIARY_NAME_LABEL')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="ben_account_name" name="ben_account_name" dojoType="dijit.form.TextBox" maxlength="35" value="" size="14" />
							</div>
							<div id="tnx_stat_code_row" class="field" >
								<label for="tnx_stat_code"><xsl:value-of select="localization:getGTPString($language, 'STATUS_LABEL')"/></label>
								<select name="tnx_stat_code" id="tnx_stat_code" dojoType="dijit.form.FilteringSelect">
									<option value=""> </option>
									<option value="01"><xsl:value-of select="localization:getDecode(language, 'N004', '01')" /> </option>
									<option value="02"><xsl:value-of select="localization:getDecode(language, 'N004', '02')" /> </option>
									<option value="03"><xsl:value-of select="localization:getDecode(language, 'N004', '03')" /> </option>
									<option value="04"><xsl:value-of select="localization:getDecode(language, 'N004', '04')" /> </option>
									<option value="07"><xsl:value-of select="localization:getDecode(language, 'N004', '07')" /> </option>
									<option value="09"><xsl:value-of select="localization:getDecode(language, 'N004', '09')" /> </option>
								</select>
							</div>
							<div id="searchSubmitButton_row" class="field">
								<label for="searchSubmitButton"></label>
								<button dojoType="dijit.form.Button" id="searchSubmitButton" onClick="misys.grid.setListKey(dijit.byId('gridBulkTransaction'));" type="submit">
									<xsl:value-of select="localization:getGTPString($language, 'ACTION_USER_SEARCH')"/>
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>
				<p/>
				<div>
					<script type="text/javascript">
						var gridLayoutBulkTransaction, pluginsData;
						dojo.ready(function(){
					    	gridLayoutBulkTransaction = {"cells" : [ 
					                  [{ "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'REFERENCEID')"/>", "field": "ref_id", "width": "10em", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                  <xsl:choose>
						                  <xsl:when test="(bk_type='PAYMT' or bk_type='PAYRL' or bk_type='COLLE') and sub_product_code[.='DOM']">
						                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'HEADER_BANK_CODE')"/>", "field": "Counterparty@cpty_bank_code", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
						                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'HEADER_BRANCH_CODE')"/>", "field": "Counterparty@cpty_branch_code", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
						                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'ACCOUNTNO')"/>", "field": "Counterparty@counterparty_act_no", "width": "20%", "styles":"white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
						                   </xsl:when>
							                   <xsl:otherwise>
								                   <xsl:if test="bk_type='PAYMT' or bk_type='PAYRL' or bk_type='COLLE'">
								                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'ACCOUNTNO')"/>", "field": "Counterparty@counterparty_act_no", "width": "20%", "styles":"white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
								                   </xsl:if>
							                   </xsl:otherwise>
					                   </xsl:choose>
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'BENEFICIARY_NAME')"/>", "field": "Counterparty@counterparty_name", "width": "28%", "styles":"white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'CURCODE')"/>", "field": "ft_cur_code", "width": "4em", "styles":"text-align: center;white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'AMOUNT')"/>", "field": "ft_amt", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'STATUS')"/>", "field": "status", "width": "10%", "styles":"text-align: center;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'PRODUCT_STATUS')"/>", "field": "prod_stat_code", "width": "10%", "styles":"text-align: center;", "headerStyles":"white-space:prewrap;text-align: center"}
					                   <xsl:if test="$displaymode='edit'">
					                   		,{ "noresize":"true", "name": "&nbsp;", "field": "action", "width": "5em", "styles": "text-align:center;", "headerStyles": "text-align: center", "get":misys.grid.getActions, "formatter": misys.grid.formatActions}
					                    ]
					                   </xsl:if>
					                  <xsl:if test="$displaymode!='edit'">
					                   		,{ "noresize":"true", "name": "&nbsp;", "field": "transaction_detail_view", "width": "6em", "styles": "text-align:center;", "headerStyles": "text-align: center","get":misys.grid.getActions,"formatter": misys.grid.formatActions}
					                   ]
					                   </xsl:if>
					              ]};
							pluginsData = {indirectSelection: {headerSelector: "true",width: "30px",styles: "text-align: center;"}, paginationEnhanced: {pageSizes: ["10","25","50","100"], description: true, sizeSwitch: true, pageStepper: true, gotoButton: true, maxPageStep: 7, position: " top "}}						
						});
					</script>
		
					<div style="width:100%;height:100%;" class="widgetContainer clear">
						<div dojoType="dojox.data.QueryReadStore" jsId="storeBulkTransaction" requestMethod="post">
							<xsl:attribute name="url">
								<xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/AjaxScreen/action/GetJSONData?listdef=core/listdef/customer/BK/listTransactionsInBK.xml&amp;bulk_ref_id=<xsl:value-of select='ref_id'/>&amp;bulk_tnx_id=<xsl:value-of select='tnx_id'/>&amp;bk_type=<xsl:value-of select='bk_type'/>&amp;payroll_type=<xsl:value-of select='payroll_type'/>
							</xsl:attribute>
						</div>
						<!-- not sure why, but this div is required in the Pagination.js in the dojox/enhanced as an intermittence one especially on the bulk reporting popup. case: 44/179 -->
						<div id="table-page-size-instructions"><xsl:value-of select="localization:getGTPString($language, 'A11Y_TABLE_PAGE_INST')"/></div>
						<!--  When bulk is is draft (01) allow to move items else do not show selection for child transaction -->
					<xsl:choose>

					 <xsl:when test="tnx_stat_code[.='01'] and $mode='DRAFT' and  $displaymode = 'edit' and (not(bulk_copy_access) or (bulk_copy_access[.='true'])) and child_sub_product_code[.!='DOM']">
						<table rowsPerPage="50" 
							plugins="pluginsData" 
							canSort="misys.grid.noSortOnSeventhColumn"
							store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
							autoHeight="true" id="gridBulkTransaction" dojoType="dojox.grid.EnhancedGrid" 
							noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="multiple" selectable="true" 
							escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
							<thead>
								<tr></tr>
							</thead>
							<tfoot>
								<tr><td></td></tr>
							</tfoot>
							<tbody>
								<tr><td></td></tr>
							</tbody>
						</table>
					</xsl:when>
					 <xsl:when test="tnx_stat_code[.='01'] and $mode='DRAFT' and  $displaymode = 'edit' and (not(bulk_copy_access) or (bulk_copy_access[.='true']))">
						<table rowsPerPage="50" 
							plugins="pluginsData" 
							canSort="misys.grid.noSortOnNinthColumn"
							store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
							autoHeight="true" id="gridBulkTransaction" dojoType="dojox.grid.EnhancedGrid" 
							noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="multiple" selectable="true" 
							escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
							<thead>
								<tr></tr>
							</thead>
							<tfoot>
								<tr><td></td></tr>
							</tfoot>
							<tbody>
								<tr><td></td></tr>
							</tbody>
						</table>
					</xsl:when>
					<xsl:when test=" $displaymode = 'view' and child_sub_product_code[.!='DOM']">
					    <table rowsPerPage="50" 
							plugins="pluginsData" 
							canSort="misys.grid.noSortOnSixthColumn"
							store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
							autoHeight="true" id="gridBulkTransaction" dojoType="dojox.grid.EnhancedGrid" 
							noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="none" selectable="true" 
							escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
							<thead>
								<tr></tr>
							</thead>
							<tfoot>
								<tr><td></td></tr>
							</tfoot>
							<tbody>
								<tr><td></td></tr>
							</tbody>
						</table>
					</xsl:when>
					<xsl:otherwise>
					    <table rowsPerPage="50" 
							plugins="pluginsData" 
							canSort="misys.grid.noSortOnEighthColumn"
							store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
							autoHeight="true" id="gridBulkTransaction" dojoType="dojox.grid.EnhancedGrid" 
							noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="none" selectable="true" 
							escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
							<thead>
								<tr></tr>
							</thead>
							<tfoot>
								<tr><td></td></tr>
							</tfoot>
							<tbody>
								<tr><td></td></tr>
							</tbody>
						</table>
					</xsl:otherwise>
					</xsl:choose>
						<div class="clear" style="height:1px">&nbsp;</div>
					</div>
				</div>
			</div>
	</xsl:template>
	<xsl:template name="move-items-button">
	    <div id="move-items" class="widgetContainer">
	    <xsl:variable name="se_ref_id" select='upload_file_id'></xsl:variable>
	    <xsl:variable name="mergeanddemerge" select="utils:checkMergeDeMergeForSE($se_ref_id)"></xsl:variable>
	     <xsl:variable name="amendable" select="utils:getAmendable($se_ref_id)"></xsl:variable>
	    <xsl:choose>
	    <xsl:when test="$mergeanddemerge = 'true'"> <!-- unchecked -->
	      <xsl:call-template name="button-wrapper">
		         <xsl:with-param name="label">XSL_ACTION_MOVE</xsl:with-param>
		         <xsl:with-param name="id" >move_button_id</xsl:with-param>
		         <xsl:with-param name="show-text-label">Y</xsl:with-param>
		         <xsl:with-param name="onclick">misys.moveItems('gridBulkTransaction')</xsl:with-param>
		  </xsl:call-template>
		  </xsl:when>
		  <xsl:otherwise>
		  <xsl:choose>
		  <xsl:when test="$amendable = 'true'">
		  <xsl:call-template name="button-wrapper">
		         <xsl:with-param name="label">XSL_ACTION_MOVE</xsl:with-param>
		         <xsl:with-param name="id" >move_button_id</xsl:with-param>
		         <xsl:with-param name="show-text-label">Y</xsl:with-param>
		         <xsl:with-param name="onclick">misys.moveItems('gridBulkTransaction')</xsl:with-param>
		  </xsl:call-template>
		  </xsl:when>
		  </xsl:choose>
		  </xsl:otherwise>
		  </xsl:choose>
	    </div>
   </xsl:template>
   <xsl:template name="move-items-new-bulk-button">
    <div id="move-items-new-bulk" class="widgetContainer">
      <xsl:call-template name="button-wrapper">
	         <xsl:with-param name="label">XSL_MOVE_ITEMS_TO_NEW_BULK</xsl:with-param>
	         <xsl:with-param name="id" >move_item_new_bulk_button_id</xsl:with-param>
	         <xsl:with-param name="show-text-label">Y</xsl:with-param>
	         <xsl:with-param name="onclick">misys.moveItemsToNewBulk('gridBulkTransactionForDemerge')</xsl:with-param>
	  </xsl:call-template>
    </div>
   </xsl:template>
	
	<xsl:template name="bulk-invoice-show-grid">
		<xsl:param name="product"/>
		<p>&nbsp;</p>
		<div id="invoiceGridContainer" class="widgetContainer">
			<div>
				<xsl:call-template name="animatedFieldSetHeader">
			   		<xsl:with-param name="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_HELPSEARCH_OPTIONS')"/></xsl:with-param>
			   		<xsl:with-param name="animateDivId">searchCriteria</xsl:with-param>
			   		<xsl:with-param name="prefix">searchCriteria</xsl:with-param>
			   		<xsl:with-param name="show">N</xsl:with-param>
			   	</xsl:call-template>
				<div>
				  <xsl:attribute name="id">searchCriteria</xsl:attribute>
					<xsl:attribute name="style">display:none;width:100%;padding-left:5px; </xsl:attribute>
					<div class="widgetContainer clear">
						<div name="TransactionSearchForm" id="TransactionSearchForm" dojoType="dijit.form.Form">
							<div id="search_ref_id_row" class="field">
								<label for="search_ref_id"><xsl:value-of select="localization:getGTPString($language, 'REFERENCEID_LABEL')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="search_ref_id" name="search_ref_id" dojoType="dijit.form.TextBox" maxlength="20" value="" size="14" />
								
								<input type="hidden" name="bulk_ref_id" id="search_bulk_ref_id" value="{ref_id}" dojoType="dijit.form.TextBox"/>
								
							</div>
							<xsl:choose>
								<xsl:when test="entities and entities = '1'">
									<div id="entity_row" class="field">
										<span class="label"><xsl:value-of select="localization:getGTPString($language, 'ENTITY_LABEL')"/></span>
										<div class="content" id="display_entity"><xsl:value-of select="entity"/></div> 
									</div>
								</xsl:when>
								<xsl:when test="entities and entities > '1'">
									<div id="entity_row" class="field">
										<xsl:call-template name="entity-field">
									    <xsl:with-param name="required">N</xsl:with-param>
									    <xsl:with-param name="readonly">N</xsl:with-param>
									    <xsl:with-param name="button-type">entity</xsl:with-param>
									    <xsl:with-param name="prefix">applicant</xsl:with-param>
								    </xsl:call-template> 
									</div>
								</xsl:when>
							</xsl:choose>
							<div id="buyer_name_row" class="field">
								<label for="buyer_name"><xsl:value-of select="localization:getGTPString($language, 'BUYER_NAME_LABEL')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="buyer_name" name="buyer_name" dojoType="dijit.form.TextBox" maxlength="35" value="" size="35" />
							</div>
							<xsl:if test="$displaymode = 'edit'">
								<div id="total_cur_code_row" class="field">
									<xsl:call-template name="currency-field">
										<xsl:with-param name="label">CURCODE</xsl:with-param>
										<xsl:with-param name="product-code">total</xsl:with-param>
										<xsl:with-param name="override-currency-name">total_cur_code</xsl:with-param>									
										<xsl:with-param name="required">
											<xsl:choose>
												<xsl:when test="amount_from != '' or amount_to !=''">Y</xsl:when>
												<xsl:otherwise>N</xsl:otherwise>
											</xsl:choose>
										</xsl:with-param>
										<xsl:with-param name="show-amt">N</xsl:with-param>
										<xsl:with-param name="currency-readonly">N</xsl:with-param>
										<xsl:with-param name="show-button">Y</xsl:with-param>									
									</xsl:call-template>
									<xsl:call-template name="hidden-field">
										<xsl:with-param name="name">amount_from_cur</xsl:with-param>
									</xsl:call-template>
									<xsl:call-template name="hidden-field">
										<xsl:with-param name="name">amount_to_cur</xsl:with-param>
									</xsl:call-template>
								</div>
							</xsl:if>
							<div id="amount_row" class="field">
								<label for="amount_from"><xsl:value-of select="localization:getGTPString($language, 'FinAmountFrom')"/></label>
								<input trim="true" style="width: 10em" class="small" id="AmountRange" name="AmountRange" dojoType="dijit.form.CurrencyTextBox" maxlength="35" value="" size="10" />
								<label for="amount_to"><xsl:value-of select="localization:getGTPString($language, 'FinAmountTo')"/></label>
								<input trim="true" style="width: 10em" class="small" id="AmountRange2" name="AmountRange2" dojoType="dijit.form.CurrencyTextBox" maxlength="35" value="" size="10" />
							</div>
							<div id="invoice_date_row" class="field">
								<label for="invoice_date_from"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DATE_FROM')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_date_from" name="invoice_date_from" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
								
								<label for="invoice_date_to"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DATE_TO')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_date_to" name="invoice_date_to" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
							</div>
							<div id="invoice_due_date_row" class="field">
								<label for="invoice_due_date_from"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DUE_DATE_FROM')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_due_date_from" name="invoice_due_date_from" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
								
								<label for="invoice_due_date_to"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DUE_DATE_TO')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_due_date_to" name="invoice_due_date_to" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
							</div>
							<div id="searchSubmitButton_row" class="field">
								<label for="searchSubmitButton"></label>
								<button dojoType="dijit.form.Button" id="searchSubmitButton" onClick="misys.grid.setListKey(dijit.byId('gridBulkTransaction'));" type="submit">
									<xsl:value-of select="localization:getGTPString($language, 'ACTION_USER_SEARCH')"/>
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>
				<p/>
				<div name="invoiceGridList" id="invoiceGridList">
					<script type="text/javascript">
						var gridLayoutBulkTransaction, pluginsData;
						dojo.ready(function(){
					    	gridLayoutBulkTransaction = {"cells" : [ 
					                  [{ "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'REFERENCEID')"/>", "field": "ref_id", "width": "10em", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                  <xsl:if test="entity and entity!=''">
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'ENTITY')"/>", "field": "entity", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                  </xsl:if>
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'PROGRAM_NAME')"/>", "field": "fscm_prog@program_name", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'SELLER_NAME')"/>", "field": "seller_name", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'BUYER_NAME')"/>", "field": "buyer_name", "width": "20%", "styles":"white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'CURCODE')"/>", "field": "total_net_cur_code", "width": "4em", "styles":"text-align: center;white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_AMOUNT')"/>", "field": "total_net_amt", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'FINANCED_AMNT')"/>", "field": "finance_amt", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'OS_AMOUNT')"/>", "field": "liab_total_net_amt", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_DATE')"/>", "field": "iss_date", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_DUE_DATE')"/>", "field": "due_date", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'STATUS')"/>", "field": "prod_stat_code", "width": "10%", "styles":"text-align: center;", "headerStyles":"white-space:prewrap;text-align: center"}]
					                  
					              ]};
							pluginsData = {indirectSelection: {headerSelector: "true",width: "30px",styles: "text-align: center;"}, paginationEnhanced: {pageSizes: ["10","25","50","100"], description: true, sizeSwitch: true, pageStepper: true, gotoButton: true, maxPageStep: 7, position: " top "}}						
						});
					</script>
		
					<div style="width:100%;height:100%;" class="widgetContainer clear">
						<div dojoType="dojox.data.QueryReadStore" jsId="storeBulkTransaction" requestMethod="post">
							<xsl:attribute name="url">
										<xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/AjaxScreen/action/GetJSONData?listdef=openaccount/listdef/customer/IN/showInvoiceTransactionsInBK.xml&amp;bulk_ref_id=<xsl:value-of select='ref_id'/>
							</xsl:attribute>
						</div>
					    <table rowsPerPage="50" 
							plugins="pluginsData" 
							store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
							autoHeight="true" id="gridBulkTransaction" dojoType="dojox.grid.EnhancedGrid" 
							noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="none" selectable="true" 
							escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
							<thead>
								<tr></tr>
							</thead>
							<tfoot>
								<tr><td></td></tr>
							</tfoot>
							<tbody>
								<tr><td></td></tr>
							</tbody>
						</table>

						<div class="clear" style="height:1px">&nbsp;</div>
					</div>
				</div>
			</div>
	</xsl:template>
	
	<xsl:template name="bulk-invoice-payable-show-grid">
		<xsl:param name="product"/>
		<p>&nbsp;</p>
		<div id="invoiceGridContainer" class="widgetContainer">
			<div>
				<xsl:call-template name="animatedFieldSetHeader">
			   		<xsl:with-param name="label"><xsl:value-of select="localization:getGTPString($language, 'XSL_HELPSEARCH_OPTIONS')"/></xsl:with-param>
			   		<xsl:with-param name="animateDivId">searchCriteria</xsl:with-param>
			   		<xsl:with-param name="prefix">searchCriteria</xsl:with-param>
			   		<xsl:with-param name="show">N</xsl:with-param>
			   	</xsl:call-template>
				<div>
				  <xsl:attribute name="id">searchCriteria</xsl:attribute>
					<xsl:attribute name="style">display:none;width:100%;padding-left:5px; </xsl:attribute>
					<div class="widgetContainer clear">
						<div name="TransactionSearchForm" id="TransactionSearchForm" dojoType="dijit.form.Form">
							<div id="search_ref_id_row" class="field">
								<label for="search_ref_id"><xsl:value-of select="localization:getGTPString($language, 'REFERENCEID_LABEL')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="search_ref_id" name="search_ref_id" dojoType="dijit.form.TextBox" maxlength="20" value="" size="14" />
								
								<input type="hidden" name="bulk_ref_id" id="search_bulk_ref_id" value="{ref_id}" dojoType="dijit.form.TextBox"/>
								
							</div>
							<xsl:choose>
								<xsl:when test="entities and entities = '1'">
									<div id="entity_row" class="field">
										<span class="label"><xsl:value-of select="localization:getGTPString($language, 'ENTITY_LABEL')"/></span>
										<div class="content" id="display_entity"><xsl:value-of select="entity"/></div> 
									</div>
								</xsl:when>
								<xsl:when test="entities and entities > '1'">
									<div id="entity_row" class="field">
										<xsl:call-template name="entity-field">
									    <xsl:with-param name="required">N</xsl:with-param>
									    <xsl:with-param name="readonly">N</xsl:with-param>
									    <xsl:with-param name="button-type">entity</xsl:with-param>
									    <xsl:with-param name="prefix">applicant</xsl:with-param>
								    </xsl:call-template> 
									</div>
								</xsl:when>
							</xsl:choose>
							<div id="buyer_name_row" class="field">
								<label for="buyer_name"><xsl:value-of select="localization:getGTPString($language, 'BUYER_NAME_LABEL')"/></label>
								<input trim="true" style="width: 14em" class="medium" id="buyer_name" name="buyer_name" dojoType="dijit.form.TextBox" maxlength="35" value="" size="35" />
							</div>				
							<div id="amount_row" class="field">
								<label for="amount_from"><xsl:value-of select="localization:getGTPString($language, 'FinAmountFrom')"/></label>
								<input trim="true" style="width: 10em" class="small" id="AmountRange" name="AmountRange" dojoType="dijit.form.CurrencyTextBox" maxlength="35" value="" size="10" />

								<label for="amount_to"><xsl:value-of select="localization:getGTPString($language, 'FinAmountTo')"/></label>
								<input trim="true" style="width: 10em" class="small" id="AmountRange2" name="AmountRange2" dojoType="dijit.form.CurrencyTextBox" maxlength="35" value="" size="10" />
							</div> 
							<div id="invoice_date_row" class="field">
								<label for="invoice_date_from"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DATE_FROM')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_date_from" name="invoice_date_from" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
								
								<label for="invoice_date_to"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DATE_TO')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_date_to" name="invoice_date_to" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
							</div>
							<div id="invoice_due_date_row" class="field">
								<label for="invoice_due_date_from"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DUE_DATE_FROM')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_due_date_from" name="invoice_due_date_from" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
								
								<label for="invoice_due_date_to"><xsl:value-of select="localization:getGTPString($language, 'INVOICE_DUE_DATE_TO')"/></label>
								<input trim="true" style="width: 10em" class="small" id="invoice_due_date_to" name="invoice_due_date_to" dojoType="dijit.form.DateTextBox" maxlength="35" value="" size="35" />
							</div>
							<div id="searchSubmitButton_row" class="field">
								<label for="searchSubmitButton"></label>
								<button dojoType="dijit.form.Button" id="searchSubmitButton" onClick="misys.grid.setListKey(dijit.byId('gridBulkTransaction'));" type="submit">
									<xsl:value-of select="localization:getGTPString($language, 'ACTION_USER_SEARCH')"/>
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>
				<p/>
				<div name="invoiceGridList" id="invoiceGridList">
					<script type="text/javascript">
						var gridLayoutBulkTransaction, pluginsData;
						dojo.ready(function(){
					    	gridLayoutBulkTransaction = {"cells" : [ 
					                  [{ "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'REFERENCEID')"/>", "field": "ref_id", "width": "10em", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                  <xsl:if test="entity and entity!=''">
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'ENTITY')"/>", "field": "entity", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                  </xsl:if>
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'PROGRAM_NAME')"/>", "field": "fscm_prog@program_name", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'SELLER_NAME')"/>", "field": "seller_name", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'BUYER_NAME')"/>", "field": "buyer_name", "width": "20%", "styles":"white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'CURCODE')"/>", "field": "total_net_cur_code", "width": "4em", "styles":"text-align: center;white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
              						   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_AMOUNT')"/>", "field": "total_net_amt", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},					                   
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'FINANCED_AMNT')"/>", "field": "finance_amt", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'OS_AMOUNT')"/>", "field": "liab_total_net_amt", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_DATE')"/>", "field": "iss_date", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_DUE_DATE')"/>", "field": "due_date", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'STATUS')"/>", "field": "prod_stat_code", "width": "10%", "styles":"text-align: center;", "headerStyles":"white-space:prewrap;text-align: center"}]
					                  
					              ]};
							pluginsData = {indirectSelection: {headerSelector: "true",width: "30px",styles: "text-align: center;"}, paginationEnhanced: {pageSizes: ["10","25","50","100"], description: true, sizeSwitch: true, pageStepper: true, gotoButton: true, maxPageStep: 7, position: " top "}}						
						});
					</script>
		
					<div style="width:100%;height:100%;" class="widgetContainer clear">
						<div dojoType="dojox.data.QueryReadStore" jsId="storeBulkTransaction" requestMethod="post">
							<xsl:attribute name="url">							
								<xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/AjaxScreen/action/GetJSONData?listdef=openaccount/listdef/customer/IP/showInvoicePayableTransactionsInBK.xml&amp;bulk_ref_id=<xsl:value-of select='ref_id'/>		
							</xsl:attribute>
						</div>
					    <table rowsPerPage="50" 
							plugins="pluginsData" 
							store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
							autoHeight="true" id="gridBulkTransaction" dojoType="dojox.grid.EnhancedGrid" 
							noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="none" selectable="true" 
							escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
							<thead>
								<tr></tr>
							</thead>
							<tfoot>
								<tr><td></td></tr>
							</tfoot>
							<tbody>
								<tr><td></td></tr>
							</tbody>
						</table>

						<div class="clear" style="height:1px">&nbsp;</div>
					</div>
				</div>
			</div>
	</xsl:template>
	
	<xsl:template name="bulk-invoice-grid-view">
		<xsl:param name="product"/>
		<p>&nbsp;</p>
		<div id="invoiceGridContainer" class="widgetContainer">
				<p/>
				<div name="invoiceGridList" id="invoiceGridList">
					<script type="text/javascript">
						var gridLayoutBulkTransaction, pluginsData;
						dojo.ready(function(){
					    	gridLayoutBulkTransaction = {"cells" : [ 
					                  [{ "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'REFERENCEID')"/>", "field": "REFERENCEID", "width": "10em", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                  <xsl:if test="entity and entity!=''">
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'ENTITY')"/>", "field": "ENTITY", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
					                  </xsl:if>
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'PROGRAM_NAME')"/>", "field": "PROGRAM_NAME", "width": "12%", "styles":"white-space:prewrap;text-align: center;", "headerStyles":"white-space:prewrap;"},
									   <xsl:if test="$product = 'IN'">
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'BUYER_NAME')"/>", "field": "BUYER_NAME", "width": "20%", "styles":"white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
									   </xsl:if>
									   <xsl:if test="$product = 'IP'">
									   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'SELLER_NAME')"/>", "field": "SELLER_NAME", "width": "20%", "styles":"white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
									   </xsl:if>
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'CURCODE')"/>", "field": "CURCODE", "width": "4em", "styles":"text-align: center;white-space:prewrap;", "headerStyles":"white-space:prewrap;"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'AMOUNT')"/>", "field": "AMOUNT", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'OS_AMOUNT')"/>", "field": "OS_AMOUNT", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_DATE')"/>", "field": "INVOICE_DATE", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'INVOICE_DUE_DATE')"/>", "field": "INVOICE_DUE_DATE", "width": "15%", "styles":"text-align: right;", "headerStyles":"white-space:prewrap;text-align: center"},
					                   { "noresize":"true", "name": "<xsl:value-of select="localization:getGTPString($language, 'STATUS')"/>", "field": "STATUS", "width": "10%", "styles":"text-align: center;", "headerStyles":"white-space:prewrap;text-align: center"}]
					                  
					              ]};
							pluginsData = {indirectSelection: {headerSelector: "true",width: "30px",styles: "text-align: center;"}, paginationEnhanced: {pageSizes: ["10","25","50","100"], description: true, sizeSwitch: true, pageStepper: true, gotoButton: true, maxPageStep: 7, position: " top "}}						
						});
					</script>
		
					<div style="width:100%;height:100%;" class="widgetContainer clear">
						<div dojoType="dojox.data.QueryReadStore" jsId="storeBulkTransaction" requestMethod="post">
							<xsl:attribute name="url">
								<xsl:if test="$product = 'IN'">
									<xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/AjaxScreen/action/GetJSONData?listdef=openaccount/listdef/customer/IN/showInvoiceTransactionsInBK.xml&amp;bulk_ref_id=<xsl:value-of select='ref_id'/>
								</xsl:if>
								<xsl:if test="$product = 'IP'">
									<xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/AjaxScreen/action/GetJSONData?listdef=openaccount/listdef/customer/IP/showInvoicePayableTransactionsInBK.xml&amp;bulk_ref_id=<xsl:value-of select='ref_id'/>
								</xsl:if>
							</xsl:attribute>
						</div>
						
						<xsl:if test="$product = 'IN'">
						    <table rowsPerPage="50" 
								plugins="pluginsData" 
								store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
								autoHeight="true" id="invoicesGrid" dojoType="dojox.grid.EnhancedGrid" 
								noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="none" selectable="true" 
								escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
								<thead>
									<tr></tr>
								</thead>
								<tfoot>
									<tr><td></td></tr>
								</tfoot>
								<tbody>
									<tr><td></td></tr>
								</tbody>
							</table>
						</xsl:if>
						<xsl:if test="$product = 'IP'">
							<table rowsPerPage="50" 
								plugins="pluginsData" 
								store="storeBulkTransaction" structure="gridLayoutBulkTransaction" class="grid" 
								autoHeight="true" id="invoicePayablesGrid" dojoType="dojox.grid.EnhancedGrid" 
								noDataMessage="{localization:getGTPString($language, 'TABLE_NO_DATA')}" selectionMode="none" selectable="true" 
								escapeHTMLInData="true" loadingMessage="{localization:getGTPString($language, 'TABLE_LOADING_RECORDS_LIST')}" >
								<thead>
									<tr></tr>
								</thead>
								<tfoot>
									<tr><td></td></tr>
								</tfoot>
								<tbody>
									<tr><td></td></tr>
								</tbody>
							</table>						
						</xsl:if>
						<div class="clear" style="height:1px">&nbsp;</div>
					</div>
				</div>
			</div>
	</xsl:template>
	
	

</xsl:stylesheet>