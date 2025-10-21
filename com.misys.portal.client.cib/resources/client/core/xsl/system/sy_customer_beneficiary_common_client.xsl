<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 User Screen, System Form.

Copyright (c) 2000-2012 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      29/04/08
author:    Laure Blin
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
		xmlns:gtpsecurity="xalan://com.misys.portal.security.GTPSecurity"
		xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
		xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
		exclude-result-prefixes="localization securitycheck utils defaultresource gtpsecurity">

	<xsl:template name="beneficiary-details">
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_BENEFICIARY_DETAILS</xsl:with-param>
	   		<xsl:with-param name="content">
		   		<xsl:call-template name="column-container">
					<xsl:with-param name="content">
						<xsl:call-template name="column-wrapper">
							<xsl:with-param name="appendClass">beneficiary-details-column-wrapper</xsl:with-param>
							<xsl:with-param name="content">
								<!-- Active Flag -->
					    		<div id="active_flag_div">
					    			 <xsl:call-template name="multichoice-field">
							     		<xsl:with-param name="type">checkbox</xsl:with-param>
							       	 	<xsl:with-param name="label">XSL_ACTIVE_FLAG</xsl:with-param>
							  	  		<xsl:with-param name="name">active_flag</xsl:with-param>
							   		 </xsl:call-template>
					    		</div>
								<!-- Left Column Section -->
								<!-- SWIFT BIC Code -->
					    		<div id="iso_code_div">
							  		<xsl:call-template name="input-field">
						      			<xsl:with-param name="label">XSL_BENEFICIARY_SWIFT_BIC_CODE</xsl:with-param>
						      			<xsl:with-param name="name">iso_code</xsl:with-param>
						      			<xsl:with-param name="value"><xsl:value-of select="./iso_code"/></xsl:with-param>
						      			<xsl:with-param name="size">11</xsl:with-param>
						       			<xsl:with-param name="maxsize">11</xsl:with-param>
						       			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
						       			<xsl:with-param name="swift-validate">N</xsl:with-param>
						    		</xsl:call-template>
						    		<xsl:if  test= "$displaymode = 'edit'">
							    		<xsl:call-template name="button-wrapper">
											<xsl:with-param name="label">XSL_ALT_BANK</xsl:with-param>
											<xsl:with-param name="show-image">Y</xsl:with-param>
											<xsl:with-param name="show-border">N</xsl:with-param>
											<xsl:with-param name="onclick">misys.setExecuteClientPassBack(true);misys.showSearchDialog('bank',"['counterparty_name', 'address_line_1', 'address_line_2', 'dom', 'iso_code', 'bank_contact_name', 'bank_phone']", {swiftcode: false, bankcode: false}, '', '', 'width:710px;height:350px;', '<xsl:value-of select="localization:getGTPString($language, 'LIST_TITLE_SDATA_LIST_OF_BANKS')"/>');return false;</xsl:with-param>
											<xsl:with-param name="id">iso_img</xsl:with-param>
											<xsl:with-param name="non-dijit-button">N</xsl:with-param>
											<xsl:with-param name="swift-validate">N</xsl:with-param>
									     </xsl:call-template>
								     </xsl:if>
					    		</div>
					    				    		<!-- AB Customization STarts -->
					    				    		<!-- Clearing SYstem -->
					    		<xsl:choose>
					    		  <xsl:when test="$displaymode ='edit')"> 
									    		  <xsl:call-template name="hidden-field">
				     <xsl:with-param name="name">swiftBicCodeRegexValue</xsl:with-param>
					 <xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('BIC_CHARSET')"/></xsl:with-param>
					</xsl:call-template>
									<xsl:call-template name="select-field">
						                        <xsl:with-param name="label">XSL_CLEARING_SYS</xsl:with-param>
						                        <xsl:with-param name="name">clearing_system</xsl:with-param>
						                        <xsl:with-param name="value"><xsl:value-of select="clearing_system"/></xsl:with-param>
						                        <xsl:with-param name="options">
						                              <xsl:call-template name="code-data-options">
						                                    <xsl:with-param name="paramId">BM01</xsl:with-param>
						                                    <xsl:with-param name="productCode">*</xsl:with-param>
						                              </xsl:call-template>
						                        </xsl:with-param>
						                  </xsl:call-template>
						            </xsl:when>
						            <xsl:otherwise>
						                  <xsl:variable name="product_type_code"><xsl:value-of select="clearing_system"></xsl:value-of></xsl:variable>
						                  <xsl:variable name="parameterId">BM01</xsl:variable>
						                  <xsl:call-template name="input-field">
						                        <xsl:with-param name="label">XSL_CLEARING_SYS</xsl:with-param>
						                        <xsl:with-param name="name">clearing_system</xsl:with-param>
						                        <xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language,'*','*', $parameterId, $product_type_code)"/></xsl:with-param>
						                  </xsl:call-template>
						            </xsl:otherwise>
		     					 </xsl:choose>     
		
					    		<!-- Beneficiary Name -->
					   			<div id="counterparty_name_div">
							  		<xsl:call-template name="input-field">
						      			<xsl:with-param name="label">XSL_BENEFICIARY_NAME_SHORT</xsl:with-param>
						      			<xsl:with-param name="name">counterparty_name</xsl:with-param>
						      			<xsl:with-param name="value"><xsl:value-of select="./counterparty_name"/></xsl:with-param>
						      			<xsl:with-param name="size">35</xsl:with-param>
						       			<xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('MAXIMUM_ALLOWED_BENEFICIARY_NAME')"/></xsl:with-param>
						       			<!-- <xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_VALIDATION_REGEX')"/></xsl:with-param> -->
						       			<xsl:with-param name="required">Y</xsl:with-param>
						       			<xsl:with-param name="swift-validate">N</xsl:with-param>
						    		</xsl:call-template>
					    		</div>
					    		<!-- Edit here change the max size from 35 to 70 for DD -->
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and (product_type[.='DD']))">
						    		<div id="counterparty_name_2_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">counterparty_name_2</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./counterparty_name_2"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<!-- <xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_VALIDATION_REGEX')"/></xsl:with-param> -->
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="counterparty_name_3_div">
							    		<xsl:call-template name="input-field">
							    			<xsl:with-param name="label">XSL_DD_NOT_APPLICABLE_LABEL</xsl:with-param>
							      			<xsl:with-param name="name">counterparty_name_3</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./counterparty_name_3"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<!-- <xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_VALIDATION_REGEX')"/></xsl:with-param> -->
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<!-- End -->
					    		<!-- Beneficiary Address -->
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and (product_type[.='MT101' or .='MT103' or .='FI103' or .='FI202' or .='DD' or .='TTPT' or .='TRSRY']))">
						    		<div id="address_line_1_div">
								  		<xsl:call-template name="input-field">
							      			<xsl:with-param name="label">XSL_PARTIESDETAILS_ADDRESS</xsl:with-param>
							      			<xsl:with-param name="name">address_line_1</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./address_line_1"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_VALIDATION_ADDRESS_REGEX')"/></xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="address_line_2_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">address_line_2</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./address_line_2"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_VALIDATION_ADDRESS_REGEX')"/></xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='DD' or .='TTPT' or .='TRSRY'])">
						    		<div id="address_line_3_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">address_line_3</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./address_line_3"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_VALIDATION_ADDRESS_REGEX')"/></xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and (product_type[.='MT101' or .='MT103' or .='FI103' or .='FI202' or .='DD' or .='TTPT' or .='TRSRY']))">
					    		<div id="dom_div">
					    		<xsl:call-template name="input-field">
					      			<xsl:with-param name="name">dom</xsl:with-param>
					      			<xsl:with-param name="value"><xsl:value-of select="./dom"/></xsl:with-param>
					      			<xsl:with-param name="size">35</xsl:with-param>
					       			<xsl:with-param name="maxsize">35</xsl:with-param>
					       			<xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_VALIDATION_ADDRESS_REGEX')"/></xsl:with-param>
					       			<xsl:with-param name="swift-validate">N</xsl:with-param>
					    		</xsl:call-template>
					    		</div>
					    		</xsl:if>
					    		<!-- Beneficiary Account -->
						    	<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='TPT' or .='DOM' or .='MT101' or .='MT103' or .='FI103' or .='TTPT' or .='TRSRY'])">
					    		<div id="account_no_div">
					    			<xsl:call-template name="input-field">
					    				<xsl:with-param name="label">XSL_BENEFICIARY_ACCOUNT</xsl:with-param>
						      			<xsl:with-param name="name">account_no</xsl:with-param>
						      			<xsl:with-param name="value"><xsl:value-of select="./account_no"/></xsl:with-param>
						      			<xsl:with-param name="size">34</xsl:with-param>
						       			<xsl:with-param name="maxsize">34</xsl:with-param>
						       			<xsl:with-param name="fieldsize">bene-acc-medium</xsl:with-param>
						      			<xsl:with-param name="maxlength"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX')"/></xsl:with-param>
<!-- 						       			<xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX')"/></xsl:with-param>
 -->						       			<xsl:with-param name="swift-validate">N</xsl:with-param>
						       			<xsl:with-param name="required">Y</xsl:with-param>
						    		</xsl:call-template>
						    		<!-- 
						    		<xsl:if test="$displaymode = 'edit'">
						    		<div id="validate_account_div">
						    		<xsl:call-template name="button-wrapper">
							         <xsl:with-param name="label">XSL_ACTION_VALIDATE_CUSTOM</xsl:with-param>
							         <xsl:with-param name="id">validate_account</xsl:with-param>
							          <xsl:with-param name="show-text-label">Y</xsl:with-param>
							        </xsl:call-template>
						    		</div>
						    		</xsl:if>
						    		 -->
					    			<xsl:call-template name="currency-field">
					    				<xsl:with-param name="label">XSL_BENEFICIARY_CURRENCY</xsl:with-param>
						      			<xsl:with-param name="product-code">account</xsl:with-param>
						      			<xsl:with-param name="show-amt">N</xsl:with-param>
						      			<xsl:with-param name="show-button">Y</xsl:with-param>
						      			<xsl:with-param name="required">Y</xsl:with-param>
						      			<xsl:with-param name="override-currency-value"><xsl:value-of select="./cur_code"/></xsl:with-param>
						      			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
						      			<xsl:with-param name="currency-readonly">Y</xsl:with-param>
						      			<xsl:with-param name="swift-validate">N</xsl:with-param>
						    		</xsl:call-template> 					    			
						    		<!-- This is needed for reauthentication -->
						    		<xsl:if test="$displaymode = 'view' ">
							    		<xsl:call-template name="hidden-field">
											<xsl:with-param name="name">account_no</xsl:with-param>
											<xsl:with-param name="value"><xsl:value-of select="./account_no"/></xsl:with-param>
										</xsl:call-template>
										</xsl:if>
									<xsl:call-template name="hidden-field">
											<xsl:with-param name="name">beneficiary_account_regex_mups</xsl:with-param>
											<xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX_MUPS')"/></xsl:with-param>
									</xsl:call-template>
									<xsl:call-template name="hidden-field">
											<xsl:with-param name="name">beneficiary_account_regex</xsl:with-param>
											<xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX')"/></xsl:with-param>
									</xsl:call-template>
									<xsl:call-template name="hidden-field">
											<xsl:with-param name="name">beneficiary_account_regex_meps</xsl:with-param>
											<xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX_MEPS')"/></xsl:with-param>
									</xsl:call-template>									
									<xsl:call-template name="hidden-field">
											<xsl:with-param name="name">beneficiary_account_regex_rtgs</xsl:with-param>
											<xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX_RTGS')"/></xsl:with-param>
									</xsl:call-template>
									
					    		</div>
					    		</xsl:if>
					    		
					    	   <xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='FI202'])">
						    		<div id="account_no_mt202_div">
						    			<xsl:call-template name="input-field">
						    				<xsl:with-param name="label">XSL_BENEFICIARY_INSTITUTION_ACCOUNT</xsl:with-param>
							      			<xsl:with-param name="name">account_no_mt202</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./account_no"/></xsl:with-param>
							      			<xsl:with-param name="size">34</xsl:with-param>
							       			<xsl:with-param name="maxsize">34</xsl:with-param>
							       			<xsl:with-param name="swift-validate">Y</xsl:with-param>
							       			<xsl:with-param name="required">N</xsl:with-param>
							       			<xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX')"/></xsl:with-param>
							    		</xsl:call-template>
							    		<!-- This is needed for reauthentication -->
							    		<xsl:if test="$displaymode = 'view' ">
							    		<xsl:call-template name="hidden-field">
											<xsl:with-param name="name">account_no_mt202</xsl:with-param>
											<xsl:with-param name="value"><xsl:value-of select="./account_no"/></xsl:with-param>
										</xsl:call-template>
										</xsl:if>
						    		</div>
					    	   </xsl:if>
					    			
					    			<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[ .='DOM' or .='MT101' or .='MT103' or .='FI103'])">
						    		<xsl:call-template name="input-field">
					    				<xsl:with-param name="label">XSL_BENEFICIARY_IBAN_NO</xsl:with-param>
						      			<xsl:with-param name="name">sy_iban_no_mt202</xsl:with-param>
						      			<xsl:with-param name="size">34</xsl:with-param>
						       			<xsl:with-param name="maxsize">34</xsl:with-param>
						       			<xsl:with-param name="required">N</xsl:with-param>
						       			<xsl:with-param name="value"><xsl:value-of select="sy_iban_no_mt202"/></xsl:with-param>
						    		</xsl:call-template> 
						    		</xsl:if>					    			
						    		 			
					    			
					    			
					    			
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='DD' or .='TRSRY'])">	
							    	<div id="bene_details_country_div">
					    				<xsl:call-template name="country-field">
							    			<xsl:with-param name="label">XSL_BENEFICIARY_COUNTRY</xsl:with-param>
							      			<xsl:with-param name="name">bene_details_country</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bene_details_country"/></xsl:with-param>
							      			<xsl:with-param name="prefix">bene_details</xsl:with-param>
							      			<xsl:with-param name="appendClass">inlineBlock beneAdvCountry</xsl:with-param>
							    		</xsl:call-template>
							    	</div>	
							    	</xsl:if>
							    	<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='DD'])">	
							    	<div id="bene_details_postal_code_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="label">XSL_BENEFICIARY_POSTAL_CODE</xsl:with-param>
							      			<xsl:with-param name="name">bene_details_postal_code</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bene_details_postal_code"/></xsl:with-param>
							      			<xsl:with-param name="size">15</xsl:with-param>
							       			<xsl:with-param name="maxsize">15</xsl:with-param>
							       			<xsl:with-param name="fieldsize">small</xsl:with-param>
							       			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
							    		</xsl:call-template>
							    	</div>	
							    </xsl:if>
							    <xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='TRSRY'])">
						    		<!-- bank routing number -->
						    		<div id="bank_routing_no_div">
									<xsl:call-template name="input-field">
										<xsl:with-param name="name">bank_routing_no</xsl:with-param>
										<xsl:with-param name="label">XSL_SETTLEMENT_DETAILS_BENEFICIARY_BANK_ACCOUNT</xsl:with-param>
										<xsl:with-param name="value"><xsl:value-of select="./bank_routing_no"/></xsl:with-param>
										<xsl:with-param name="maxsize">33</xsl:with-param>
									</xsl:call-template>
									</div>
									<div id="ordering_customer_name_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">ordering_customer_name</xsl:with-param>
							      			<xsl:with-param name="label">XSL_SETTLEMENT_DETAILS_ORDERING</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./ordering_customer_name"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="ordering_customer_address_1_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">ordering_customer_address_1</xsl:with-param>
							      			<xsl:with-param name="label">XSL_SETTLEMENT_DETAILS_ORDERING_ADDRESS</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./ordering_customer_address_1"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="ordering_customer_dom_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">ordering_customer_dom</xsl:with-param>
							      			<xsl:with-param name="label">XSL_SETTLEMENT_DETAILS_ORDERING_CITY</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./ordering_customer_dom"/></xsl:with-param>
							      			<xsl:with-param name="size">32</xsl:with-param>
							       			<xsl:with-param name="maxsize">32</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="ordering_customer_country_div">
							    		<xsl:call-template name="country-field">
							    			<xsl:with-param name="label">XSL_BENEFICIARY_COUNTRY</xsl:with-param>
							      			<xsl:with-param name="prefix">ordering_customer</xsl:with-param>
							      			<xsl:with-param name="name">ordering_customer_country</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./ordering_customer_country"/></xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<!-- ordering customer account number -->
									<div id="order_customer_act_no_div">
										<xsl:call-template name="input-field">
											<xsl:with-param name="name">ordering_customer_act_no</xsl:with-param>
											<xsl:with-param name="label">XSL_SI_FREE_FORMAT_INSTRUCTIONS_ORDERING_ACCOUNT_NO</xsl:with-param>
											<xsl:with-param name="value"><xsl:value-of select="./ordering_customer_act_no"/></xsl:with-param>
											<xsl:with-param name="maxsize">33</xsl:with-param>
										</xsl:call-template>
									</div>
									<!--  swift charges type -->
									<div id="swift_charges_type_div">
									    <xsl:call-template name="multioption-group">
									     <xsl:with-param name="group-label">XSL_SI_FREE_FORMAT_INSTRUCTIONS_SWIFT_CHARGE_RADIO_FIELDS_ACTION_LABEL</xsl:with-param>
									     <xsl:with-param name="content">
									      <xsl:call-template name="radio-field">
									       <xsl:with-param name="label">XSL_SI_FREE_FORMAT_INSTRUCTIONS_APPLICANT_LABEL</xsl:with-param>
									       <xsl:with-param name="name">swift_charges_type</xsl:with-param>
									       <xsl:with-param name="id">swift_charges_type_1</xsl:with-param>
									       <xsl:with-param name="value">01</xsl:with-param>
									       <xsl:with-param name="checked"><xsl:if test="swift_charges_type = '01' or not(swift_charges_type)">Y</xsl:if></xsl:with-param>
									      </xsl:call-template>
									      <xsl:call-template name="radio-field">
									       <xsl:with-param name="label">XSL_SI_FREE_FORMAT_INSTRUCTIONS_BENEFICIARY_LABEL</xsl:with-param>
									       <xsl:with-param name="name">swift_charges_type</xsl:with-param>
									       <xsl:with-param name="id">swift_charges_type_2</xsl:with-param>
									       <xsl:with-param name="value">02</xsl:with-param>
									       <xsl:with-param name="checked"><xsl:if test="swift_charges_type = '02'">Y</xsl:if></xsl:with-param>
									      </xsl:call-template>
										  <xsl:call-template name="radio-field">
									       <xsl:with-param name="label">XSL_SI_FREE_FORMAT_INSTRUCTIONS_SHARED_LABEL</xsl:with-param>
									       <xsl:with-param name="name">swift_charges_type</xsl:with-param>
									       <xsl:with-param name="id">swift_charges_type_3</xsl:with-param>
									       <xsl:with-param name="value">05</xsl:with-param>
									       <xsl:with-param name="checked"><xsl:if test="swift_charges_type = '05'">Y</xsl:if></xsl:with-param>
									      </xsl:call-template>
										</xsl:with-param>
									   </xsl:call-template>
									</div>
						    	</xsl:if>
							</xsl:with-param>
						</xsl:call-template>
						<xsl:call-template name="column-wrapper">
							<xsl:with-param name="appendClass">width50per</xsl:with-param>
							<xsl:with-param name="content">
								<xsl:variable name="label">XSL_BENEFICIARY_ACCOUNT_WITH_INSTITUTION</xsl:variable>
								<!-- Right Column Section -->
								<!-- Account With Institution Header -->
								<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='FI202'])">
									<div class="field" id="account_with_institution_div">
										<strong><xsl:value-of select="localization:getGTPString($language, 'XSL_BENEFICIARY_ACCOUNT_WITH_INSTITUTION')"/></strong>
									</div>
								</xsl:if>
								<!-- BANK SWIFT BIC Code -->
								<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and (product_type[.='MT101' or .='MT103' or .='FI103' or .='FI202'  or .='TRSRY']))">
						    		<div id="bank_iso_code_div">
								  		<xsl:call-template name="input-field">
							      			<xsl:with-param name="label">XSL_BENEFICIARY_SWIFT_BIC_CODE</xsl:with-param>
							      			<xsl:with-param name="name">bank_iso_code</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bank_iso_code"/></xsl:with-param>
							      			<xsl:with-param name="size">11</xsl:with-param>
							       			<xsl:with-param name="maxsize">11</xsl:with-param>
							       			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
							    		<xsl:if  test= "$displaymode = 'edit'">
								    		<xsl:call-template name="button-wrapper">
												<xsl:with-param name="label">XSL_ALT_BANK</xsl:with-param>
												<xsl:with-param name="show-image">Y</xsl:with-param>
												<xsl:with-param name="show-border">N</xsl:with-param>
												<xsl:with-param name="onclick"> misys.showProductBasedListOfBanks();return false;</xsl:with-param>
												<xsl:with-param name="id">bank_iso_img</xsl:with-param>
												<xsl:with-param name="non-dijit-button">N</xsl:with-param>
												<xsl:with-param name="swift-validate">N</xsl:with-param>
											</xsl:call-template>
										</xsl:if>
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="label">XSL_BENEFICIARY_CLEARING_SYSTEM_ID</xsl:with-param>
							      			<xsl:with-param name="name">beneficiary_clearing_system_id</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./beneficiary_clearing_system_id"/></xsl:with-param>
							      			<xsl:with-param name="size">15</xsl:with-param>
							       			<xsl:with-param name="maxsize">15</xsl:with-param>
							       			<xsl:with-param name="fieldsize">small</xsl:with-param>
							       			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
						    			</xsl:call-template>
										
						    		</div>
					    		</xsl:if>
					    		<!-- BRANCH BANK CODE -->
					    		<xsl:if test="$displaymode = 'edit'">
						    		<div id="bank_code_div">
								  		<xsl:call-template name="input-field">
							      			<xsl:with-param name="label">XSL_BENEFICIARY_BRANCH_BANK_CODE</xsl:with-param>
							      			<xsl:with-param name="name">bank_code</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bank_code"/></xsl:with-param>
							      			<xsl:with-param name="size">8</xsl:with-param>
							       			<xsl:with-param name="maxsize">8</xsl:with-param>
							       			<xsl:with-param name="fieldsize">xx-small</xsl:with-param>
							       			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
							       			<xsl:with-param name="readonly">N</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
							    		<xsl:call-template name="input-field">
							    			<xsl:with-param name="label"></xsl:with-param>
							      			<xsl:with-param name="name">brch_code</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./brch_code"/></xsl:with-param>
							      			<xsl:with-param name="size">6</xsl:with-param>
							       			<xsl:with-param name="maxsize">6</xsl:with-param>
							       			<xsl:with-param name="fieldsize">xx-small</xsl:with-param>
							       			<xsl:with-param name="appendClass">inlineBlock inlineBlockNoLabel</xsl:with-param>
							       			<xsl:with-param name="readonly">N</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
							    		<xsl:if  test= "$displaymode = 'edit'">
								    		<xsl:call-template name="button-wrapper">
												<xsl:with-param name="show-image">Y</xsl:with-param>
												<xsl:with-param name="show-border">N</xsl:with-param>
												<xsl:with-param name="onclick">misys.showBankBranchCodeDialog('bank_branch_code', "['bank_code', 'brch_code', 'branch_name','bank_name']", '', '', 'N', '', 'width:710px;height:350px;', '<xsl:value-of select="localization:getGTPString($language, 'LIST_TITLE_SDATA_LIST_OF_BANKS')"/>',false);return false;</xsl:with-param>
												<xsl:with-param name="id">beneficiary_img</xsl:with-param>
												<xsl:with-param name="non-dijit-button">N</xsl:with-param>
											</xsl:call-template>
										</xsl:if>
						    		</div>
					    		</xsl:if>
					    		<!-- BANK NAME -->
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='MT101' or .='MT103' or .='FI103' or .='FI202' or .='TRSRY'])">
						    		<div id="bank_name_div">
								  		<xsl:call-template name="input-field">
							      			<xsl:with-param name="label">XSL_BENEFICIARY_BANK_NAME</xsl:with-param>
							      			<xsl:with-param name="name">bank_name</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bank_name"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<!-- BANK ADDRESS -->
					    		<xsl:if test="$displaymode = 'edit'">
						    		<div id="branch_name_div">
							    		<xsl:call-template name="input-field">
							    			<xsl:with-param name="label">XSL_BRANCH_NAME</xsl:with-param>
							      			<xsl:with-param name="name">branch_name</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./branch_name"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<!-- BANK ADDRESS -->
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='MT101' or .='MT103' or .='FI103' or .='FI202' or .='TRSRY'])">
						    		<div id="bank_address_line_1_div">
							    		<xsl:call-template name="input-field">
							    			<xsl:with-param name="label">XSL_PARTIESDETAILS_ADDRESS</xsl:with-param>
							      			<xsl:with-param name="name">bank_address_line_1</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bank_address_line_1"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="bank_address_line_2_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">bank_address_line_2</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bank_address_line_2"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="bank_dom_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">bank_dom</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./bank_dom"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<!-- Beneficiary Country -->
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='MT101' or .='MT103' or .='FI103' or .='FI202' or .='TRSRY'])">
						    		<div id="bank_country_div">
							    		<xsl:call-template name="country-field">
							    			<xsl:with-param name="label">XSL_BENEFICIARY_COUNTRY</xsl:with-param>
							      			<xsl:with-param name="name">country</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./country"/></xsl:with-param>
							      			<xsl:with-param name="prefix">bank</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<!-- BRANCH ADDRESS -->
					    		<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view' and product_type[.='MT101' or .='MT103' or .='FI103' or .='FI202'  or .='TRSRY'])">
						    		<div id="branch_address_div">
							    		<xsl:call-template name="multichoice-field">
								    		<xsl:with-param name="label">XSL_BRANCH_ADDRESS_CHECKBOX</xsl:with-param>
								    	    <xsl:with-param name="name">branch_address</xsl:with-param>
								    	    <xsl:with-param name="type">checkbox</xsl:with-param>
								    	</xsl:call-template>
						    		</div>
						    		<div id="branch_address_line_1_div">
								  		<xsl:call-template name="input-field">
							      			<xsl:with-param name="label">XSL_BENEFICIARY_BRANCH_ADDRESS</xsl:with-param>
							      			<xsl:with-param name="name">branch_address_line_1</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./branch_address_line_1"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="branch_address_line_2_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">branch_address_line_2</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./branch_address_line_2"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
						    		<div id="branch_dom_div">
							    		<xsl:call-template name="input-field">
							      			<xsl:with-param name="name">branch_dom</xsl:with-param>
							      			<xsl:with-param name="value"><xsl:value-of select="./branch_dom"/></xsl:with-param>
							      			<xsl:with-param name="size">35</xsl:with-param>
							       			<xsl:with-param name="maxsize">35</xsl:with-param>
							       			<xsl:with-param name="swift-validate">N</xsl:with-param>
							    		</xsl:call-template>
						    		</div>
					    		</xsl:if>
					    		<xsl:if test="$displaymode='edit' or ($displaymode='view' and product_type[.!='TRSRY'])">
					    		<div id= "pre-approved-beneficiary_beneficiary_div">
					    		<!-- Show Pre Approved Beneficiary Section Fields -->
					    		<xsl:call-template name="beneficiary-preapproved-details"/>
					    		</div>
					    		</xsl:if>
							</xsl:with-param>
						</xsl:call-template>
					</xsl:with-param>
				</xsl:call-template>
			</xsl:with-param>
		</xsl:call-template>
	</xsl:template>

</xsl:stylesheet>		