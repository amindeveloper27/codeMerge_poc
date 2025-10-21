<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for : TO DO : CANCEL + PASSBACK ENTITY

 Company Screen, System Form.

Copyright (c) 2000-2008 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      12/03/08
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
		xmlns:jetspeedresources="xalan://com.misys.portal.core.util.JetspeedResources"
		xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
		xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
		exclude-result-prefixes="localization securitycheck utils defaultresource jetspeedresources">
		
	 <xsl:template match="static_company">
	  <xsl:variable name="bank"><xsl:value-of select="//static_company/bank"/></xsl:variable>
	  	<script>
	   dojo.ready(function(){
	  		misys._config = misys._config || {};
	  		misys._config.attachedBanks = [];
	  		misys._config.custRefPerBank = {};
	  		misys._config.isOpenDialog = false;
	  		misys._config.userAccountValidationEnabled = '<xsl:value-of select="defaultresource:getResource('USER_ACCOUNTNUMBER_VALIDATION_ENABLED')"></xsl:value-of>';
	  		misys._config.userAccountValidationRegex = '<xsl:value-of select="defaultresource:getResource('USER_ACCCOUNTNUMBER_VALIDATION_REGEX')"></xsl:value-of>';
	  		dojo.mixin(misys._config, {
	  			accountTypesPerBank : {
		    			<xsl:if test="count(/static_company/account_type_per_banks) > 0" >
			        		<xsl:for-each select="/static_company/account_type_per_banks/account_type_per_bank/bank_abbv_name" >
			        			<xsl:variable name="bankAbbvName" select="self::node()/text()" />
		   						"<xsl:value-of select="."/>": [
			   						<xsl:for-each select="/static_company/account_type_per_banks/account_type_per_bank[bank_abbv_name=$bankAbbvName]/account_types" >
			   						<xsl:if test="bank_account_type != ''">
			   							{ value:"<xsl:value-of select="bank_account_type"/>",
					         				name:"<xsl:value-of select="bank_account_type"/>"},
					         		</xsl:if>
			   						</xsl:for-each>
		   								]<xsl:if test="not(position()=last())">,</xsl:if>
			         		</xsl:for-each>
		         		</xsl:if>
					},
					<!-- this object contains all the sweeping(FCM) fields -->
					liquidityFileds:{fields:["structuretype", "executiontype", "eventtriggertype", "accounts","entitytype","multibank", "interaccounttrack", "nonlive", "crossborder", "multicurrency", "currency", "activity","sweepback"]},
					bankCustomerReference:{
						<xsl:if test="count(/static_company/bank_liquidity/bank)>0">
							<xsl:for-each select="/static_company/bank_liquidity/bank">
								<xsl:variable name="bankName" select="./bank_name"/>
								"<xsl:value-of select="./bank_name"/>":[
									<xsl:for-each select="/static_company/bank_liquidity/bank[bank_name=$bankName]/reference">
										{name:"<xsl:value-of select="./reference_name"/>",
										value:"<xsl:value-of select="./reference_name"/>"},
									</xsl:for-each>
								]<xsl:if test="not(position()=last())">,</xsl:if>
							</xsl:for-each>
						</xsl:if>
					},
					customerAccountTypesPerBank : {
		    			<xsl:if test="count(/static_company/customer_account_types_per_bank) > 0" >
			        		<xsl:for-each select="/static_company/customer_account_types_per_bank/customer_account_type_per_bank/bank" >
			        			<xsl:variable name="bankAbbvName" select="self::node()/text()" />
		   						"<xsl:value-of select="."/>": [
			   						<xsl:for-each select="/static_company/customer_account_types_per_bank/customer_account_type_per_bank[bank=$bankAbbvName]/customer_account_types" >
			   						<xsl:if test="customer_account_type != ''">
			   							{ value:"<xsl:value-of select="customer_account_type"/>",
					         				name:"<xsl:value-of select="customer_account_type"/>"},
					         		</xsl:if>
			   						</xsl:for-each>
		   								]<xsl:if test="not(position()=last())">,</xsl:if>
			         		</xsl:for-each>
		         		</xsl:if>
					},
					productTypesPerBank : {
		    			<xsl:if test="count(/static_company/account_type_per_banks) > 0" >
			        		<xsl:for-each select="/static_company/account_type_per_banks/account_type_per_bank/bank_abbv_name" >
			        			<xsl:variable name="bankAbbvName" select="self::node()/text()" />
		   						"<xsl:value-of select="."/>": [
			   						<xsl:for-each select="/static_company/account_type_per_banks/account_type_per_bank[bank_abbv_name=$bankAbbvName]/account_types" >
			   						<xsl:if test="account_product_type != ''">
			   							{ value:"<xsl:value-of select="account_product_type"/>",
					         				name:"<xsl:value-of select="account_product_type"/>"},
					         		</xsl:if>
			   						</xsl:for-each>
		   								]<xsl:if test="not(position()=last())">,</xsl:if>
			         		</xsl:for-each>
		         		</xsl:if>
					}
				});
	   		});
	   		
	  </script>
	   <!-- Loading message  -->
	   <xsl:call-template name="loading-message"/>
	
		<div>
	    <xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute>
	    
	    <!-- Form #0 : Main Form -->
	    <xsl:call-template name="form-wrapper">
	     <xsl:with-param name="name" select="$main-form-name"/>
	     <xsl:with-param name="validating">Y</xsl:with-param>
	     <xsl:with-param name="content">
	      <xsl:call-template name="hidden-fields"/>
	      <xsl:call-template name="display-dates"></xsl:call-template>
	      <!-- Template in "system_common.xsl": same template as "sy_company.xsl" 
	 		To deal with Main details (Tabs for SWIFT and POSTAL address -->
	 	   <xsl:call-template name="main-details">
	 	  	<xsl:with-param name="addressMandatory">N</xsl:with-param>
	 	  	<xsl:with-param name="addressFieldExtended"><xsl:value-of select="defaultresource:getResource('CUSTOMER_ADDRESSFIELD_DISPLAY_EXTENDED')"/></xsl:with-param>
	 	  </xsl:call-template> 
	      <!-- Template in "system_common.xsl": To deal with the password part -->
	     
	     <!-- Additional Field Starts Company  -->
	     
	         	<xsl:if test="$displaymode='edit'">
			 	 <div id="request-details">
						<xsl:attribute name="style">display:block</xsl:attribute>
						<xsl:call-template name="fieldset-wrapper">
							<xsl:with-param name="legend">XSL_HEADER_ADDITIONAL_FIELD</xsl:with-param>
							<xsl:with-param name="content"> 
	    							<xsl:call-template name="input-field">
						      		<xsl:with-param name="label">XSL_OFFICER_NAME</xsl:with-param>
						      		<xsl:with-param name="name">officer_name</xsl:with-param>
						      		<xsl:with-param name="size">35</xsl:with-param>
						      		<xsl:with-param name="maxsize">70</xsl:with-param>
			     					</xsl:call-template>
			     					
			     					<xsl:call-template name="input-field">
						      		<xsl:with-param name="label">XSL_EMAIL</xsl:with-param>
						      		<xsl:with-param name="name">email_add</xsl:with-param>
						      		<xsl:with-param name="id">email_address</xsl:with-param>
						      		<xsl:with-param name="size">34</xsl:with-param>
						      		<xsl:with-param name="maxsize">100</xsl:with-param>
						      		</xsl:call-template>
			     					
								    <xsl:call-template name="business-date-field">
										<xsl:with-param name="label">XSL_PROFILE_DATE</xsl:with-param>
										<xsl:with-param name="name">date_creation</xsl:with-param>
										<xsl:with-param name="size">10</xsl:with-param>
										<xsl:with-param name="maxsize">10</xsl:with-param>
										<xsl:with-param name="required">N</xsl:with-param>
										<xsl:with-param name="fieldsize">small</xsl:with-param>	
								     </xsl:call-template>
	    					</xsl:with-param>
	    					</xsl:call-template>
	    		</div>
	    	</xsl:if>
	    	<xsl:if test="$displaymode='view'">			
				<div id="request-details">
						<xsl:attribute name="style">display:block</xsl:attribute>
							<xsl:call-template name="fieldset-wrapper">
							<xsl:with-param name="legend">XSL_HEADER_ADDITIONAL_FIELD</xsl:with-param>
							<xsl:with-param name="content"> 	
								<xsl:call-template name="input-field">
							     <xsl:with-param name="label">XSL_OFFICER_NAME</xsl:with-param>
							     <xsl:with-param name="id">officer_name</xsl:with-param>
							     <xsl:with-param name="value"><xsl:value-of select="officer_name"/></xsl:with-param>
							     <xsl:with-param name="override-displaymode">view</xsl:with-param>
							    </xsl:call-template>
							    <xsl:call-template name="input-field">
							     <xsl:with-param name="label">XSL_EMAIL</xsl:with-param>
							     <xsl:with-param name="id">email_add</xsl:with-param>
							     <xsl:with-param name="value"><xsl:value-of select="email_add"/></xsl:with-param>
							     <xsl:with-param name="override-displaymode">view</xsl:with-param>
							    </xsl:call-template>
							     <xsl:call-template name="input-field">
							     <xsl:with-param name="label">XSL_PROFILE_DATE</xsl:with-param>
							     <xsl:with-param name="id">date_creation_view</xsl:with-param>
							     <xsl:with-param name="value"><xsl:value-of select="date_creation"/></xsl:with-param>
							     <xsl:with-param name="override-displaymode">view</xsl:with-param>
							    </xsl:call-template>	
	    					</xsl:with-param>
	    					</xsl:call-template>
	    			</div>		
	    	</xsl:if>
	     
	     
	     <!-- End Additional Field -->
	      <xsl:call-template name="control-settings">
	      	<xsl:with-param name="is-counterparty"><xsl:value-of select="$isCounterparty"/></xsl:with-param>
	      </xsl:call-template>
	 	  <!--
	 	  <xsl:if test="$isMakerCheckerMode=false">
	 	  	<xsl:call-template name="initial-admin-password"/>
	 	  </xsl:if>
	 	  -->
	 	  <!-- 
	 	  <xsl:call-template name="initial-admin-password">
	 	  	<xsl:with-param name="password_autogenerated"><xsl:value-of select="$password_autogenerated"/></xsl:with-param>
	 	  </xsl:call-template>
	 	  -->
	 	  <xsl:if test="$password_autogenerated='true' or $password_display_disabled='true'">
	 	  	<xsl:call-template name="initial-admin-password">
	 	  		<xsl:with-param name="password_autogenerated"><xsl:value-of select="$password_autogenerated"/></xsl:with-param>
	 	  	</xsl:call-template>
	 	  </xsl:if>
		  
	      <xsl:call-template name="company-prefs">
			<xsl:with-param name="is-counterparty"><xsl:value-of select="$isCounterparty"/></xsl:with-param>
	      </xsl:call-template>
	      <xsl:call-template name="company-other-details">
	      	<xsl:with-param name="is-counterparty"><xsl:value-of select="$isCounterparty"></xsl:value-of></xsl:with-param>
	      </xsl:call-template>      
	      <div>
		      <xsl:if test="$isCounterparty = 'true'">
		      	<xsl:attribute name="style">display:none</xsl:attribute>
		      </xsl:if>
	<!-- 	    <xsl:if test="$companyType != '02'">
	 -->    		<xsl:call-template name="account-details"/>
	<!--     	</xsl:if>
	 -->      </div>
	      <!-- Display Accounts section at customer profile level -->
	     
	      <!--Display system settings -->     
	       	<xsl:call-template name="system-settings">
	       		<xsl:with-param name="is-counterparty"><xsl:value-of select="$isCounterparty"/></xsl:with-param>
	       	</xsl:call-template>
	      <!-- End -->
	      
	      <!-- Liquidity Settings -->
	      <xsl:if test="securitycheck:hasPermission($rundata,'liquidity_setting_access') and $isCounterparty != 'true'">
	      	<xsl:call-template name="liquidity-settings"/>
	       </xsl:if>
	       	<xsl:if test="defaultresource:getResource('LIQUIDITY_BACK_OFFICE_KTP') ='false' and $liquidityEnabled='Y'">
	       	<xsl:call-template name="pooling-features"/>
	       	</xsl:if>
	       <xsl:call-template name="company-roles"/>
	       <xsl:if test="entity_role_access[.='Y'] and $isCounterparty != 'true'">
	     	  <xsl:call-template name="entity-roles"/>
	      </xsl:if>
	      
	      <!-- <xsl:if test="$companyType='02'">
	       <xsl:call-template name="bankcompany-details"/>
	      </xsl:if> -->
	       
	      <!--  Display common menu. -->
	      <xsl:if test="$canCheckerReturnComments = 'true'">
	      	<xsl:call-template name="comments-for-return-mc">
	      		<xsl:with-param name="value"><xsl:value-of select="static_company/return_comments"/></xsl:with-param>
	      	</xsl:call-template>
	      </xsl:if>
	      <xsl:call-template name="maker-checker-menu"/>
	      
	     </xsl:with-param>
	    </xsl:call-template>
	    <xsl:call-template name="realform"/>
	    <xsl:call-template name="account-dialog-template"/>
	   </div>
	   <script>
	     dojo.ready(function(){
	  		misys._config = misys._config || {};
	  		dojo.mixin(misys._config, {
			  		bankAccountTypeMapping: {
			  			<xsl:for-each select="/static_company/account_types">
								<xsl:variable name="account_type_mapping"><xsl:value-of select="account_type_mapping"/></xsl:variable>
			         			<xsl:variable name="account_type_description"><xsl:value-of select="account_type_description"/></xsl:variable>
								"<xsl:value-of select="$account_type_mapping"/>":{
								"accountTypeMapping":"<xsl:value-of select="$account_type_mapping"/>",
								"accountDescription":"<xsl:value-of select="$account_type_description"/>"
									},
							</xsl:for-each>
							 "*":{}
						},
						perBankAccountProductTypeMappingDesc: {
			  			<xsl:for-each select="/static_company/account_type_per_banks/account_type_per_bank/account_types">
								<xsl:variable name="account_type_mapping"><xsl:value-of select="account_type_mapping"/></xsl:variable>
			         			<xsl:variable name="account_type_description"><xsl:value-of select="account_type_description"/></xsl:variable>
								"<xsl:value-of select="$account_type_mapping"/>":{
								"accountTypeMapping":"<xsl:value-of select="$account_type_mapping"/>",
								"accountDescription":"<xsl:value-of select="$account_type_description"/>"
									},
							</xsl:for-each>
							 "*":{}
						},
						
				duplicateCustomerReference: {
	                        <xsl:for-each select="/static_company/back_office_duplicate_reference">
	                        "<xsl:value-of select="back_office"/>":{
	                        "duplicate_allowed":"<xsl:value-of select="duplicate_allowed"/>"
		                        },
		                        </xsl:for-each>
	                },
					
				   accountTypeCodeMapping: {
			  			<xsl:for-each select="/static_company/account_types">
								<xsl:variable name="account_type_mapping"><xsl:value-of select="account_type_mapping"/></xsl:variable>
			         			<xsl:variable name="account_type_code"><xsl:value-of select="account_type_code"/></xsl:variable>
								"<xsl:value-of select="$account_type_mapping"/>":{
								"accountTypeMapping":"<xsl:value-of select="$account_type_mapping"/>",
								"accountTypeCode":"<xsl:value-of select="$account_type_code"/>"
									},
							</xsl:for-each>
							 "*":{}
				    	
				    	},
				   perBankAccountTypeCodeMapping: {
			  			<xsl:for-each select="/static_company/account_type_per_banks/account_type_per_bank/account_types">
								<xsl:variable name="account_type_mapping"><xsl:value-of select="account_type_mapping"/></xsl:variable>
			         			<xsl:variable name="account_type_code"><xsl:value-of select="account_type_code"/></xsl:variable>
								"<xsl:value-of select="$account_type_mapping"/>":{
								"accountTypeMapping":"<xsl:value-of select="$account_type_mapping"/>",
								"accountTypeCode":"<xsl:value-of select="$account_type_code"/>"
									},
							</xsl:for-each>
							 "*":{}
						},
				     backOfficeConfig: {
			  			<xsl:for-each select="/static_company/backoffices/backoffice">
								<xsl:variable name="name"><xsl:value-of select="name"/></xsl:variable>
			         			<xsl:variable name="type"><xsl:value-of select="type"/></xsl:variable>
								"<xsl:value-of select="$name"/>":
								"<xsl:value-of select="$type"/>"
								,
							</xsl:for-each>
							 "*":""
				    	
				    	},
				    	
					 backOfficeIndexConfig: {
			  			<xsl:for-each select="/static_company/backoffices/backoffice">
								<xsl:variable name="name"><xsl:value-of select="name"/></xsl:variable>
			         			<xsl:variable name="type"><xsl:value-of select="type"/></xsl:variable>
								"<xsl:value-of select="$type"/>":
								"<xsl:value-of select="$name"/>"
								,
							</xsl:for-each>
							 "*":""
				    	
				    	},			    	
				    	
				    isBankGroupLogin : <xsl:choose><xsl:when test="$companyType='02'">true</xsl:when><xsl:otherwise>false</xsl:otherwise></xsl:choose>	
		    	
		    	});
	   		});
	   		
	
	  </script>
	   <!-- Javascript imports  -->
	   <xsl:call-template name="js-imports"/>
	   <!-- Password Policy Fields -->
	   <xsl:call-template name="e2ee-password-policy">
		   	<xsl:with-param name="password_mimimum_length"><xsl:value-of select="$password_mimimum_length"/></xsl:with-param>
		   	<xsl:with-param name="password_maximum_length"><xsl:value-of select="$password_maximum_length"/></xsl:with-param>
		   	<xsl:with-param name="password_charset"><xsl:value-of select="$password_charset"/></xsl:with-param>
		   	<xsl:with-param name="allowUserNameInPasswordValue"><xsl:value-of select="defaultresource:getResource('ALLOW_USERNAME_IN_PASSWORD_VALUE')"/></xsl:with-param>
	   </xsl:call-template>
	   <script>
	  	dojo.ready(function(){
	  		misys.toggleLiqReferenceSection('bank','up');
	  	});
	  </script>
	  </xsl:template>

	<xsl:template name="company-other-details">
  	<xsl:param name="is-counterparty">false</xsl:param>
  
  	<xsl:call-template name="fieldset-wrapper">
   		<xsl:with-param name="legend">XSL_HEADER_OTHER_DETAILS</xsl:with-param>
   		<xsl:with-param name="content">
   			 <div>
     		  <xsl:call-template name="select-field">
	     			<xsl:with-param name="label"></xsl:with-param>
	     			<xsl:with-param name="label">XSL_ENTITY_LEGAL_ID_TYPE</xsl:with-param>
	     			<xsl:with-param name="name">legal_id_type</xsl:with-param>
	     			<xsl:with-param name="fieldsize">small</xsl:with-param>
	     			<xsl:with-param name="value"><xsl:value-of select="legal_id_type"/></xsl:with-param>
	     			<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
	     			<xsl:with-param name="required">N</xsl:with-param>
	     			<xsl:with-param name="options">
	     				<xsl:call-template name="legal-id-types"/>
	     			</xsl:with-param>
	   			 </xsl:call-template>
	   			  <xsl:call-template name="input-field">
	      			<xsl:with-param name="label"></xsl:with-param>
	      			<xsl:with-param name="name">legal_id_no</xsl:with-param>
	      			<xsl:with-param name="type">text</xsl:with-param>
	      			<xsl:with-param name="maxsize">30</xsl:with-param>
	      			<xsl:with-param name="appendClass">inlineBlock legalType</xsl:with-param>
	      			<xsl:with-param name="required">N</xsl:with-param>
	     		</xsl:call-template>
	     		 <xsl:call-template name="input-field">
			      <xsl:with-param name="name">country_legalid</xsl:with-param>
			      <xsl:with-param name="size">2</xsl:with-param>
			      <xsl:with-param name="maxsize">2</xsl:with-param>
			      <xsl:with-param name="fieldsize">xx-small</xsl:with-param>
			      <xsl:with-param name="uppercase">Y</xsl:with-param>
			      <xsl:with-param name="required"><xsl:choose><xsl:when test="subscriptionenable='true'">Y</xsl:when><xsl:otherwise>N</xsl:otherwise></xsl:choose></xsl:with-param>
			      <xsl:with-param name="appendClass">inlineBlock legalType</xsl:with-param>
		     	</xsl:call-template>
	     		<xsl:choose>
					 <xsl:when test="$displaymode='edit'"> 
					 	<xsl:call-template name="button-wrapper">
					      <xsl:with-param name="label">XSL_ALT_COUNTRY</xsl:with-param>
					      <xsl:with-param name="show-image">Y</xsl:with-param>
					      <xsl:with-param name="show-border">N</xsl:with-param>
					      <xsl:with-param name="onclick">misys.showCountryCodeDialog('codevalue', "['country_legalid']", 'C006', '', '','', 'width:400px;height:400px', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_COUNTRY_LIST')"/>', 'legal' === 'popup');return false;</xsl:with-param>
					      <xsl:with-param name="id">legal_country_img</xsl:with-param>
					      <xsl:with-param name="non-dijit-button">N</xsl:with-param>
					     </xsl:call-template>
					 </xsl:when>
				</xsl:choose>&nbsp;
				
			<xsl:variable name="isRMFunEnabled">
    			<xsl:value-of select="defaultresource:getResource('RM_GROUP_ENABLED')"/>
    		</xsl:variable>
    		<xsl:if test="$isRMFunEnabled='true'">
	     		<xsl:call-template name="input-field">
	    			<xsl:with-param name="button-type">rmGroup</xsl:with-param>
	    			<xsl:with-param name="label">XSL_PARA_RM_GROUP_LBL</xsl:with-param>
	    			<xsl:with-param name="name">rmGroup</xsl:with-param>
	    			<xsl:with-param name="value"><xsl:value-of select="./rmGroup"/></xsl:with-param>
	    			<xsl:with-param name="id">rmGroup</xsl:with-param>
	   			</xsl:call-template>
   			</xsl:if>
				
     		</div>
   			<xsl:call-template name="input-field">
      			<xsl:with-param name="label">XSL_JURISDICTION_CONTACT_NAME</xsl:with-param>
      			<xsl:with-param name="name">contact_name</xsl:with-param>
    		</xsl:call-template>
    		
    		<xsl:call-template name="input-field">
      			<xsl:with-param name="label">XSL_JURISDICTION_PHONE</xsl:with-param>
      			<xsl:with-param name="name">phone</xsl:with-param>
      			<xsl:with-param name="size">32</xsl:with-param>
       			<xsl:with-param name="maxsize">32</xsl:with-param>
    		</xsl:call-template>
    		
    		<xsl:call-template name="input-field">
      			<xsl:with-param name="label">XSL_JURISDICTION_FAX</xsl:with-param>
      			<xsl:with-param name="name">fax</xsl:with-param>
      			<xsl:with-param name="size">32</xsl:with-param>
       			<xsl:with-param name="maxsize">32</xsl:with-param>
    		</xsl:call-template>
    		
    		<xsl:call-template name="input-field">
      			<xsl:with-param name="label">XSL_JURISDICTION_TELEX</xsl:with-param>
      			<xsl:with-param name="name">telex</xsl:with-param>
      			<xsl:with-param name="size">32</xsl:with-param>
       			<xsl:with-param name="maxsize">32</xsl:with-param>
    		</xsl:call-template>
    		
    		<xsl:call-template name="input-field">
      			<xsl:with-param name="label">XSL_JURISDICTION_ADDRESS_BEI</xsl:with-param>
      			<xsl:with-param name="name">bei</xsl:with-param>
      			<xsl:with-param name="size">11</xsl:with-param>
       			<xsl:with-param name="maxsize">11</xsl:with-param>
                <xsl:with-param name="uppercase">Y</xsl:with-param>
                <xsl:with-param name="fieldsize">small</xsl:with-param>
    		</xsl:call-template>

		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_JURISDICTION_EMAIL</xsl:with-param>
			<xsl:with-param name="name">email</xsl:with-param>
			<xsl:with-param name="size">40</xsl:with-param>
			<xsl:with-param name="maxsize">255</xsl:with-param>
			<xsl:with-param name="required">
				<xsl:choose>
					<xsl:when test="$email_required = 'true'">Y</xsl:when>
					<xsl:otherwise>N</xsl:otherwise>
				</xsl:choose>
			</xsl:with-param>
		</xsl:call-template>

   		<xsl:call-template name="input-field">
     			<xsl:with-param name="label">XSL_JURISDICTION_WEB</xsl:with-param>
     			<xsl:with-param name="name">web_address</xsl:with-param>
     			<xsl:with-param name="size">40</xsl:with-param>
      			<xsl:with-param name="maxsize">40</xsl:with-param>
   		</xsl:call-template>
   		
   		<xsl:call-template name="input-field">
     			<xsl:with-param name="label">XSL_JURISDICTION_CRM_EMAIL</xsl:with-param>
     			<xsl:with-param name="name">crm_email</xsl:with-param>
     			<xsl:with-param name="size">35</xsl:with-param>
      			<xsl:with-param name="maxsize">35</xsl:with-param>
   		</xsl:call-template>
   		
   		<!-- Show PSML template selection if enabled in property file -->
   		<!--  
   		<xsl:variable name="showPSMLTemplate">
   			<xsl:value-of select="defaultresource:getResource('COMPANY_PROFILE_PSML_TEMPLATE_SELECTION')"/>
   		</xsl:variable>
   		<xsl:if test="$showPSMLTemplate='true'">
   			<xsl:call-template name="psml-template-field-customize"/>
   		</xsl:if>
		-->
   		<div>
	    <!-- Display customer references for each bank -->
   		<xsl:call-template name="attachments-customer-references">
   			<xsl:with-param name="companyType"><xsl:value-of select="$companyType"/></xsl:with-param>
   		</xsl:call-template>
   		<!-- Default Reference -->
   		<xsl:if test="$companyType != '02'">
   		<xsl:choose>
    		<xsl:when test="$displaymode='edit'">
	            <xsl:call-template name="select-field">
					<xsl:with-param name="label">XSL_DEFAULT_REFERENCE</xsl:with-param>
					<xsl:with-param name="name">default_reference</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="default_reference"/></xsl:with-param>
					<xsl:with-param name="required">N</xsl:with-param>
				</xsl:call-template>
			</xsl:when>
			<xsl:otherwise>
				<xsl:call-template name="input-field">
	      			<xsl:with-param name="label">XSL_DEFAULT_REFERENCE</xsl:with-param>
	       			<xsl:with-param name="value">
			    		<xsl:for-each select="bank/customer_reference">
			    			<xsl:variable name="default"><xsl:value-of select="default_reference"/></xsl:variable>
			    			<xsl:variable name="ref"><xsl:value-of select="reference"/></xsl:variable>
			    			<xsl:if test="$default = 'Y'">
			    				<xsl:value-of select="utils:decryptApplicantReference($ref)"/>
			    			</xsl:if>
			    		</xsl:for-each>
			    	</xsl:with-param>
	    		</xsl:call-template>
			</xsl:otherwise>
		</xsl:choose>
		</xsl:if>

	      </div>
   		</xsl:with-param>
   	</xsl:call-template>
  </xsl:template>
	
  <xsl:template name="build-account-dojo-items">
	<xsl:param name="items"/>
		<div>&nbsp;</div>
		 <div dojoType="misys.system.widget.Accounts" dialogId="account-dialog-template" gridId="accounts-grid" id="accounts">
			<xsl:attribute name="headers">
				<xsl:value-of select="localization:getGTPString($language, 'ACCOUNTNUMBER')"/>,
				<xsl:if test="$companyType = '02' or owner_is_group[.='Y']">
					<xsl:value-of select="localization:getGTPString($language, 'BANK')"/>,
				</xsl:if>
				<xsl:value-of select="localization:getGTPString($language, 'ACCOUNT_OWNER_TYPE')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'ACCOUNTTYPE')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'ACCOUNT_PRODUCT_TYPE')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'ACCOUNTCCY')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'ACCOUNTDESCRIPTION')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'CUST_ACCOUNT_TYPE')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'BANKID')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'BRANCHNO')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'XSL_ENTITY_ACCOUNT_NRA')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'CUST_REFERENCE')"/>,
				<xsl:value-of select="localization:getGTPString($language, 'ACTIVE')"/>
			</xsl:attribute>
			<xsl:if test="$displaymode = 'edit'">
				<xsl:attribute name="dialogAddItemTitle"><xsl:value-of select="localization:getGTPString($language, 'XSL_ENTITY_ADD_ACCOUNT')"/></xsl:attribute>
			</xsl:if>
			<xsl:attribute name="viewMode">
    				<xsl:value-of select="$displaymode"/>
    		</xsl:attribute>
			<xsl:for-each select="$items">
				<xsl:variable name="account" select="."/>
				<xsl:variable name="position" select="position()" />
				<div dojoType="misys.system.widget.Account">
					<!--<xsl:attribute name="id">account_<xsl:value-of select="$position"/></xsl:attribute>
					--><xsl:attribute name="account_number"><xsl:value-of select="$account/account_no"/></xsl:attribute>
					<xsl:attribute name="nickname"><xsl:value-of select="$account/nickname"/></xsl:attribute>
					<xsl:attribute name="account_name"><xsl:value-of select="$account/acct_name"/></xsl:attribute>
					<xsl:attribute name="bank_abbv_name"><xsl:value-of select="$account/bank_abbv_name"/></xsl:attribute>
					<xsl:attribute name="old_account_id"><xsl:value-of select="$account/old_account_id"/></xsl:attribute>
					<xsl:attribute name="bo_card_id"><xsl:value-of select="$account/bo_card_id"/></xsl:attribute>
					<xsl:attribute name="cc_card_type"><xsl:value-of select="$account/cc_card_type"/></xsl:attribute>
					<xsl:attribute name="bo_owner_number"><xsl:value-of select="$account/bo_owner_number"/></xsl:attribute>
					<xsl:attribute name="bo_sema_number"><xsl:value-of select="$account/bo_sema_number"/></xsl:attribute>
					<xsl:attribute name="exp_renewal_date"><xsl:value-of select="$account/exp_renewal_date"/></xsl:attribute>
					<xsl:attribute name="group_limit"><xsl:value-of select="$account/group_limit"/></xsl:attribute>
					<xsl:attribute name="held_amount"><xsl:value-of select="$account/held_amount"/></xsl:attribute>
					<xsl:attribute name="online_actual_bal"><xsl:value-of select="$account/online_actual_bal"/></xsl:attribute>
					<xsl:attribute name="limit_utilization"><xsl:value-of select="$account/limit_utilization"/></xsl:attribute>
					<xsl:attribute name="available_balance"><xsl:value-of select="$account/available_balance"/></xsl:attribute>
					<xsl:attribute name="type"><xsl:value-of select="$account/bank_account_type"/></xsl:attribute>
					<xsl:attribute name="ccy"><xsl:value-of select="$account/cur_code"/></xsl:attribute>
					<xsl:attribute name="description"><xsl:value-of select="$account/description"/></xsl:attribute>
					<xsl:attribute name="nra"><xsl:value-of select="$account/nra"/></xsl:attribute>
					<xsl:attribute name="account_product_type"><xsl:value-of select="$account/bank_account_product_type"/></xsl:attribute>
					<xsl:attribute name="cust_account_type"><xsl:value-of select="$account/customer_account_type"/></xsl:attribute>
					<xsl:attribute name="bank_id"><xsl:value-of select="$account/bank_id"/></xsl:attribute>
					<xsl:attribute name="branch_code"><xsl:value-of select="$account/branch_no"/></xsl:attribute>
					<xsl:attribute name="account_type"><xsl:value-of select="$account/account_type"/></xsl:attribute>
					<xsl:attribute name="customer_reference"><xsl:value-of select="$account/customer_account_ref"/></xsl:attribute>
					<xsl:attribute name="routing_bic"><xsl:value-of select="$account/routing_bic"/></xsl:attribute>
					<xsl:attribute name="created_dttm"><xsl:value-of select="$account/created_dttm"/></xsl:attribute>
					<xsl:attribute name="actv_flag"><xsl:value-of select="$account/actv_flag"/></xsl:attribute>
					<xsl:attribute name="start_date"><xsl:value-of select="$account/start_date"/></xsl:attribute>
					<xsl:attribute name="end_date"><xsl:value-of select="$account/end_date"/></xsl:attribute>
					<xsl:attribute name="principal_amount"><xsl:value-of select="$account/principal_amount"/></xsl:attribute>
					<xsl:attribute name="maturity_amount"><xsl:value-of select="$account/maturity_amount"/></xsl:attribute>
					<xsl:attribute name="interest_rate_credit"><xsl:value-of select="$account/interest_rate_credit"/></xsl:attribute>
					<xsl:attribute name="interest_rate_debit"><xsl:value-of select="$account/interest_rate_debit"/></xsl:attribute>
					<xsl:attribute name="interest_on_maturity"><xsl:value-of select="$account/interest_on_maturity"/></xsl:attribute>
					<xsl:attribute name="owner_type"><xsl:value-of select="$account/owner_type"/></xsl:attribute>
					<xsl:attribute name="displayed_owner_type"><xsl:value-of select="localization:getDecode($language, 'N081', $account/owner_type)"/></xsl:attribute>
					<xsl:attribute name="settlement_means"><xsl:value-of select="$account/settlement_means"/></xsl:attribute>
					<xsl:attribute name="sweeping_enabled"><xsl:value-of select="$account/sweeping_enabled"/></xsl:attribute>
					<xsl:attribute name="pooling_enabled"><xsl:value-of select="$account/pooling_enabled"/></xsl:attribute>
					<xsl:attribute name="charge_account_for_liq"><xsl:value-of select="$account/charge_account_for_liq"/></xsl:attribute>
					<xsl:attribute name="td_type"><xsl:value-of select="$account/td_type"/></xsl:attribute>
				
				</div>
				
			</xsl:for-each>
		</div> 
	</xsl:template>

	<xsl:template name="account-dialog-template">
		<div id="account-dialog-template" style="display:none" class="widgetContainer">
			<xsl:attribute name="title">Confirmation</xsl:attribute>
				<!-- Customer entity -->
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">ACCOUNTNUMBER</xsl:with-param>
					<xsl:with-param name="name">account_number</xsl:with-param>
					<xsl:with-param name="maxsize">34</xsl:with-param>
					<xsl:with-param name="required" >Y</xsl:with-param>
					<xsl:with-param name="regular-expression">^[^&lt;&gt;]*</xsl:with-param>
				</xsl:call-template>
				
				<xsl:if test="$companyType = '02' or owner_is_group[.='Y']">
					<xsl:call-template name="select-field">
	   					<xsl:with-param name="label">BANK</xsl:with-param>
	   					<xsl:with-param name="name">bank_abbv_name</xsl:with-param>
	   					<xsl:with-param name="required">Y</xsl:with-param>
	   					<xsl:with-param name="options">
	   						<xsl:value-of select="bank_abbv_name"/>
	   					</xsl:with-param>
	  				 </xsl:call-template>
  				 </xsl:if>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_OLD_ACCT_ID</xsl:with-param>
					<xsl:with-param name="name">old_account_id</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="old_account_id"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_BO_CRD_ID</xsl:with-param>
					<xsl:with-param name="name">bo_card_id</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="bo_card_id"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_CC_CRD_TYPE</xsl:with-param>
					<xsl:with-param name="name">cc_card_type</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="cc_card_type"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_BO_OWNER_NUMBER</xsl:with-param>
					<xsl:with-param name="name">bo_owner_number</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="bo_owner_number"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_BO_SEMA_NUMBER</xsl:with-param>
					<xsl:with-param name="name">bo_sema_number</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="bo_sema_number"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_EXP_RENEW_DATE</xsl:with-param>
					<xsl:with-param name="name">exp_renewal_date</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="exp_renewal_date"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_GROUP_LIMIT</xsl:with-param>
					<xsl:with-param name="name">group_limit</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="group_limit"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_HELD_AMT</xsl:with-param>
					<xsl:with-param name="name">held_amount</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="held_amount"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_ACTUAL_BAL</xsl:with-param>
					<xsl:with-param name="name">online_actual_bal</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="online_actual_bal"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_LIMIT_UTILIZE</xsl:with-param>
					<xsl:with-param name="name">limit_utilization</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="limit_utilization"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_AVAIL_BAL</xsl:with-param>
					<xsl:with-param name="name">available_balance</xsl:with-param>
					<xsl:with-param name="maxsize">19</xsl:with-param>
					<xsl:with-param name="value"><xsl:value-of select="available_balance"/></xsl:with-param>
				</xsl:call-template>
				<xsl:if test="$companyType != '02'">
				<xsl:call-template name="select-field">
   					<xsl:with-param name="label">ACCOUNTTYPE</xsl:with-param>
   					<xsl:with-param name="name">bank_account_type</xsl:with-param>
   					<xsl:with-param name="value"><xsl:value-of select="bank_account_type"/></xsl:with-param>
   					<xsl:with-param name="required">Y</xsl:with-param>
   					<xsl:with-param name="options">
   						<xsl:call-template name="account_types"/>
   					</xsl:with-param>
  				 </xsl:call-template>
  				 </xsl:if>
  				 <xsl:if test="$companyType = '02'">
					<xsl:call-template name="select-field">
	   					<xsl:with-param name="label">ACCOUNTTYPE</xsl:with-param>
	   					<xsl:with-param name="name">bank_account_type</xsl:with-param>
	   					<xsl:with-param name="required">Y</xsl:with-param>
	   					<xsl:with-param name="options">
		   						<xsl:call-template name="account_types"/>
	   					</xsl:with-param>
	  				 </xsl:call-template>
  				 </xsl:if>
  				 <!-- <xsl:if test="$companyType = '02'">
					<xsl:call-template name="select-field">
	   					<xsl:with-param name="label">ACCOUNTTYPE</xsl:with-param>
	   					<xsl:with-param name="name">bank_account_type</xsl:with-param>
	   					<xsl:with-param name="required">Y</xsl:with-param>
	   					<xsl:with-param name="value"><xsl:value-of select="bank_account_type"/></xsl:with-param>
	   					<xsl:with-param name="options">
		   						<xsl:value-of select="bank_account_type"/>
	   					</xsl:with-param>
	  				 </xsl:call-template>
  				 </xsl:if> -->
  				 <xsl:if test="$companyType != '02'">
	  				 <xsl:call-template name="select-field">
	   					<xsl:with-param name="label">XSL_ACCOUNT_PRODUCT_TYPE</xsl:with-param>
	   					<xsl:with-param name="name">account_product_type</xsl:with-param>
	   					<xsl:with-param name="value"><xsl:value-of select="account_product_type"/></xsl:with-param>
	   					<xsl:with-param name="required">Y</xsl:with-param>
	   					<xsl:with-param name="options">
		   						<xsl:call-template name="account_product_types"/>
	   					</xsl:with-param>
	 				 </xsl:call-template>
 				 </xsl:if>
 				  <xsl:if test="$companyType = '02'">
	  				 <xsl:call-template name="select-field">
	   					<xsl:with-param name="label">XSL_ACCOUNT_PRODUCT_TYPE</xsl:with-param>
	   					<xsl:with-param name="name">account_product_type</xsl:with-param>
	   					<xsl:with-param name="required">Y</xsl:with-param>
	   					<!-- <xsl:with-param name="value"><xsl:value-of select="account_product_type"/></xsl:with-param> -->
	   					<xsl:with-param name="options">
		   						<xsl:value-of select="account_product_type"/>
	   					</xsl:with-param>
	 				 </xsl:call-template>
 				 </xsl:if>
 				 
 				  <xsl:call-template name="select-field">
   					<xsl:with-param name="label">XSL_ACCOUNT_OWNER_TYPE</xsl:with-param>
   					<xsl:with-param name="name">owner_type</xsl:with-param>
   					<xsl:with-param name="value"><xsl:value-of select="owner_type"/></xsl:with-param>
   					<xsl:with-param name="required">Y</xsl:with-param>
   					<xsl:with-param name="options">
			    		<option value="01"><xsl:value-of select="localization:getDecode($language, 'N081', '01')"/></option>
			    		<option value="10"><xsl:value-of select="localization:getDecode($language, 'N081', '10')"/></option>
			    	</xsl:with-param>
 				 </xsl:call-template>
 				 
 				 <xsl:call-template name="hidden-field">
 						  <xsl:with-param name="name">displayed_owner_type</xsl:with-param>
   				 </xsl:call-template>
 				 
				<xsl:call-template name="input-field">
		  		   <xsl:with-param name="button-type">currency</xsl:with-param>
		    	   <xsl:with-param name="label">XSL_JURISDICTION_CURRENCY</xsl:with-param>
		     	   <xsl:with-param name="name">account_ccy_cur_code</xsl:with-param>
		     	   <xsl:with-param name="override-product-code">account_ccy</xsl:with-param>
		     	   <xsl:with-param name="size">3</xsl:with-param>
		     	   <xsl:with-param name="fieldsize">x-small</xsl:with-param>
		     	   <xsl:with-param name="maxsize">3</xsl:with-param>
		     	   <xsl:with-param name="required">Y</xsl:with-param>
		           <xsl:with-param name="uppercase">Y</xsl:with-param>
		  	  	</xsl:call-template>
		  	  	 <xsl:if test="$companyType != '02'">
				 	<xsl:call-template name="select-field">
	  					<xsl:with-param name="label">XSL_CUSTOMER_ACCOUNT_TYPE</xsl:with-param>
	  					<xsl:with-param name="name">cust_account_type</xsl:with-param>
	  					<xsl:with-param name="value"><xsl:value-of select="cust_account_type"/></xsl:with-param>
	  					<xsl:with-param name="required">Y</xsl:with-param>
	  					<xsl:with-param name="options">
	  						<xsl:call-template name="customer_account_types"/>
	  					</xsl:with-param>
					</xsl:call-template>
				</xsl:if>
				<xsl:if test="$companyType = '02'">
				 	<xsl:call-template name="select-field">
	  					<xsl:with-param name="label">XSL_CUSTOMER_ACCOUNT_TYPE</xsl:with-param>
	  					<xsl:with-param name="name">cust_account_type</xsl:with-param>
	  					<xsl:with-param name="required">Y</xsl:with-param>
	  					<xsl:with-param name="options">
	  						<xsl:call-template name="customer_account_types"/>
	  					</xsl:with-param>
					</xsl:call-template>
				</xsl:if>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_BANK_ID</xsl:with-param>
					<xsl:with-param name="name">bank_id</xsl:with-param>
					<xsl:with-param name="required" >N</xsl:with-param>
					<xsl:with-param name="maxsize">9</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_BRANCH_NO</xsl:with-param>
					<xsl:with-param name="name">branch_code</xsl:with-param>
					<xsl:with-param name="required" >N</xsl:with-param>
					<xsl:with-param name="maxsize">9</xsl:with-param>
				</xsl:call-template>
  				 	<xsl:call-template name="input-field">
					<xsl:with-param name="label">ACCOUNT_DESCRIPTION</xsl:with-param>
					<xsl:with-param name="name">account_desc</xsl:with-param>
					<xsl:with-param name="readonly">Y</xsl:with-param>
					<xsl:with-param name="required" >Y</xsl:with-param>
					<xsl:with-param name="maxsize">40</xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="input-field">
       	  			<xsl:with-param name="label">XSL_ROUTING_CODE</xsl:with-param>
            		<xsl:with-param name="name">routing_bic</xsl:with-param>
            		<xsl:with-param name="maxsize">20</xsl:with-param>
        	 	</xsl:call-template>
				<xsl:call-template name="select-field">
   					<xsl:with-param name="label">XSL_GENERALDETAILS_CUST_REF_ID</xsl:with-param>
   					<xsl:with-param name="name">customer_reference</xsl:with-param>
   					<xsl:with-param name="value">
   						<xsl:value-of select="customer_reference"/>
   					</xsl:with-param>
   					<xsl:with-param name="required">Y</xsl:with-param>
 				 </xsl:call-template>
 		     	<xsl:call-template name="input-field">
       	  			<xsl:with-param name="label">XSL_ACTV_FLAG</xsl:with-param>
            		<xsl:with-param name="name">act_actv_flag</xsl:with-param>
            		<xsl:with-param name="maxsize">2</xsl:with-param>
            		<xsl:with-param name="readonly">Y</xsl:with-param>
        	 	</xsl:call-template>
	        	 	<xsl:call-template name="input-field">
		      			 <xsl:with-param name="label">XSL_SWEEPING_ENABLED</xsl:with-param>
		      			 <xsl:with-param name="id">sweeping_enabled</xsl:with-param>
		      			 <xsl:with-param name="value">
		      			 <xsl:choose>
			      			 <xsl:when test="sweeping_enabled[.='Y']"><xsl:value-of select="localization:getGTPString($language, 'XSL_YES')"/></xsl:when>
			      			 <xsl:otherwise><xsl:value-of select="localization:getGTPString($language, 'XSL_NO')"/></xsl:otherwise>
		      			 </xsl:choose>
		      			 </xsl:with-param>
		      			 <xsl:with-param name="disabled">Y</xsl:with-param>
		      			 <xsl:with-param name="override-displaymode">edit</xsl:with-param>
	     			</xsl:call-template>
		     		<xsl:call-template name="input-field">
		      			 <xsl:with-param name="label">XSL_POOLING_ENABLED</xsl:with-param>
		      			 <xsl:with-param name="id">pooling_enabled</xsl:with-param>
		      			 <xsl:with-param name="value">
		      			 <xsl:choose>
			      			 <xsl:when test="pooling_enabled[.='Y']"><xsl:value-of select="localization:getGTPString($language, 'XSL_YES')"/></xsl:when>
			      			 <xsl:otherwise><xsl:value-of select="localization:getGTPString($language, 'XSL_NO')"/></xsl:otherwise>
		      			 </xsl:choose>
		      			 </xsl:with-param>
		      			 <xsl:with-param name="disabled">Y</xsl:with-param>
		      			 <xsl:with-param name="override-displaymode">edit</xsl:with-param>
		     		</xsl:call-template>
		     		<xsl:call-template name="input-field">
		      			 <xsl:with-param name="label">XSL_CHARGE_ACCOUNT_FOR_LIQUIDITY</xsl:with-param>
		      			 <xsl:with-param name="id">charge_account_for_liq</xsl:with-param>
		      			 <xsl:with-param name="value">
		      			 <xsl:choose>
			      			 <xsl:when test="charge_account_for_liq[.='Y']"><xsl:value-of select="localization:getGTPString($language, 'XSL_YES')"/></xsl:when>
			      			 <xsl:otherwise><xsl:value-of select="localization:getGTPString($language, 'XSL_NO')"/></xsl:otherwise>
		      			 </xsl:choose>
		      			 </xsl:with-param>
		      			 <xsl:with-param name="disabled">Y</xsl:with-param>
		      			 <xsl:with-param name="override-displaymode">edit</xsl:with-param>
		     		</xsl:call-template> 
				<xsl:call-template name="multichoice-field">
    			 		<xsl:with-param name="type">checkbox</xsl:with-param>
     				 	<xsl:with-param name="label">XSL_ENTITY_ACCOUNT_NRA</xsl:with-param>
 	  					 <xsl:with-param name="name">account_nra</xsl:with-param>
    				 </xsl:call-template>
    				 <xsl:call-template name="hidden-field">
 						  <xsl:with-param name="name">account_type</xsl:with-param>
   				 </xsl:call-template>
   				 <xsl:call-template name="hidden-field">
 						  <xsl:with-param name="name">bank_previous_account_type</xsl:with-param>
 						  <xsl:with-param name="value"><xsl:value-of select="bank_account_type"/></xsl:with-param>
   				 </xsl:call-template>
   				 <div class="dijitDialogPaneActionBar">
					<xsl:call-template name="label-wrapper">
						<xsl:with-param name="content">
							<button dojoType="dijit.form.Button" type="button" id="accountOkButton">
								<xsl:attribute name="onClick">misys.fncValidateAccountPopup();</xsl:attribute>
								<xsl:value-of select="localization:getGTPString($language, 'XSL_SYSTEMFEATURES_OK')"/>
							</button>
							<button dojoType="dijit.form.Button" type="button" id="accountCancelButton">
								<xsl:attribute name="onClick">dijit.byId('account-dialog-template').hide();</xsl:attribute>
								<xsl:value-of select="localization:getGTPString($language, 'XSL_SYSTEMFEATURES_CANCEL')"/>
							</button>
						</xsl:with-param>
					</xsl:call-template>
				</div>

		</div>
		<!-- Dialog End -->
		<div id="accounts-template" style="display:none">
			<div class="clear">
				<p dojoAttachPoint="noItemLabelNode" class="empty-list-notice">
					<xsl:value-of select="localization:getGTPString($language, 'XSL_NO_ACCOUNT_DETAILS')"/>
				</p>
				<div dojoAttachPoint="itemsNode">
					<div dojoAttachPoint="containerNode"/>
				</div>
				<xsl:if test="$displaymode = 'edit' and  securitycheck:hasPermission(utils:getUserACL($rundata),'sy_account_maintain_access',utils:getUserEntities($rundata))">
				<button dojoType="dijit.form.Button" type="button" id="addCustomerButton" dojoAttachEvent="onClick: addItem " dojoAttachPoint="addButtonNode">
					<xsl:value-of select="localization:getGTPString($language, 'XSL_ENTITY_ADD_ACCOUNT')"/>
				</button>
				</xsl:if>
			</div>
		</div>
	</xsl:template>

</xsl:stylesheet>