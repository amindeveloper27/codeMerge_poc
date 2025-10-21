<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 User Screen, System Form.

Copyright (c) 2000-2008 Misys (http://www.misys.com),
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
        xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
        xmlns:rundataservice="xalan://com.misys.portal.services.rundata.GTPRunDataService"
        xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
        xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
        exclude-result-prefixes="localization securitycheck security rundataservice utils defaultresource">
 
  
   <!-- Additional hidden fields for this form are  -->
 <!-- added here. -->
 <xsl:template name="hidden-fields">
  <div class="widgetContainer">
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">brch_code</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">user_id</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">company_id</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">company_abbv_name</xsl:with-param>
   </xsl:call-template>
   <xsl:if test="login_id[.!=''] and $displaymode='edit'">
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">login_id</xsl:with-param>
    <xsl:with-param name="id">login_id_hidden</xsl:with-param>
   </xsl:call-template>
   </xsl:if>
   <xsl:call-template name="hidden-field">
	 <xsl:with-param name="name">userNameRegexValue</xsl:with-param>
	 <xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('LOGINID_VALIDATION_REGEX')"/></xsl:with-param>
   </xsl:call-template>
   <!-- Security token -->
  <!--  <xsl:call-template name="hidden-field">
     <xsl:with-param name="name">token</xsl:with-param>
   </xsl:call-template> -->
   <xsl:call-template name="hidden-field">
   	<xsl:with-param name="name">email_mandatory</xsl:with-param>
   	<xsl:with-param name="value"><xsl:value-of select="$email_required"/></xsl:with-param>
   </xsl:call-template>
      <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">entitlement_code</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">entitlement_id</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">subsidiary_id</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">subsidiary_code</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">default_subsidiary</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">subsidiary_code_List</xsl:with-param>
   </xsl:call-template>
   <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">subsidiary_id_List</xsl:with-param>
   </xsl:call-template>
   
   
 </div>
 </xsl:template>
 
 <!--
  Main Details of the Company 
  -->
 <xsl:template name="user-main-details">
  <xsl:call-template name="fieldset-wrapper">
   <xsl:with-param name="legend">XSL_HEADER_MAIN_DETAILS</xsl:with-param>
  <!--  <xsl:with-param name="button-type">
   		<xsl:if test="$hideMasterViewLink!='true'">mc-master-details</xsl:if>
   </xsl:with-param> -->
   <xsl:with-param name="override-displaymode">edit</xsl:with-param>
   <xsl:with-param name="content">
   	<!-- Company -->
    <xsl:call-template name="input-field">
     <xsl:with-param name="label">XSL_JURISDICTION_COMPANY</xsl:with-param>
      <xsl:with-param name="name">company_abbv_name</xsl:with-param>
      <xsl:with-param name="readonly">Y</xsl:with-param>
      <!-- To modify the mode from "Edit" to "View" -->
      <xsl:with-param name="override-displaymode">view</xsl:with-param>
     </xsl:call-template>
     <!-- Company is passing for customer or bank side -->
    <xsl:if test="$option='USER_ACCOUNT_MAINTENANCE_MC' or $option='BANK_USER_PROFILE_MAINTENANCE_MC'">
	  	<xsl:call-template name="hidden-field">
      		<xsl:with-param name="name">company</xsl:with-param>
      		<xsl:with-param name="value"><xsl:value-of select="company_abbv_name"/></xsl:with-param>
      	</xsl:call-template>
	</xsl:if>
    <!-- Login Id -->
    <xsl:if test="login_id[.!=''] and $displaymode='edit'">
      <xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_JURISDICTION_LOGIN_ID</xsl:with-param>
       <xsl:with-param name="name">login_id</xsl:with-param>
       <xsl:with-param name="size">32</xsl:with-param>
       <xsl:with-param name="maxsize">32</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
        <xsl:with-param name="override-displaymode">view</xsl:with-param>  
      </xsl:call-template>
      <xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_JURISDICTION_ORIG_LOGIN_ID</xsl:with-param>
       <xsl:with-param name="name">org_login_id</xsl:with-param>
       <xsl:with-param name="size">32</xsl:with-param>
       <xsl:with-param name="maxsize">32</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
        <xsl:with-param name="override-displaymode">view</xsl:with-param>  
      </xsl:call-template>      
   </xsl:if>

     
     <xsl:if test="login_id[.=''] or $displaymode='view'">

      <xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_JURISDICTION_LOGIN_ID</xsl:with-param>
       <xsl:with-param name="name">login_id</xsl:with-param>
       <xsl:with-param name="size">32</xsl:with-param>
       <xsl:with-param name="maxsize">32</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
       <xsl:with-param name="regular-expression"><xsl:value-of select="defaultresource:getResource('LOGINID_VALIDATION_REGEX')"/></xsl:with-param>
       <xsl:with-param name="uppercase">
	       <xsl:choose>
				<xsl:when test="$userCaseSensitive = 'true'">N</xsl:when>
				<xsl:otherwise>Y</xsl:otherwise>
			</xsl:choose>
       </xsl:with-param>
      </xsl:call-template>
      <xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_JURISDICTION_ORIG_LOGIN_ID</xsl:with-param>
       <xsl:with-param name="name">org_login_id</xsl:with-param>
       <xsl:with-param name="size">32</xsl:with-param>
       <xsl:with-param name="maxsize">32</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
        <xsl:with-param name="override-displaymode">view</xsl:with-param>  
      </xsl:call-template>
	  
	  <!-- Password -->
	  <xsl:if test= "$password_autogenerated != 'true' and $password_display_disabled != 'true' ">
		  <xsl:call-template name="input-field">
		   <xsl:with-param name="label">XSL_JURISDICTION_PASSWORD</xsl:with-param>
		   <xsl:with-param name="id">password_value</xsl:with-param>
	       <xsl:with-param name="name">password_value</xsl:with-param>
		   <xsl:with-param name="type">password</xsl:with-param>
		   <xsl:with-param name="size">12</xsl:with-param>
		   <xsl:with-param name="maxsize">24</xsl:with-param>
		   <xsl:with-param name="required">Y</xsl:with-param>
		  </xsl:call-template>
		
	   	  <!-- Confirm Password -->
	   	  <xsl:call-template name="input-field">
		   <xsl:with-param name="label">XSL_JURISDICTION_CONFIRM_PASSWORD</xsl:with-param>
		   <xsl:with-param name="id">password_confirm</xsl:with-param>
	       <xsl:with-param name="name">password_confirm</xsl:with-param>
		   <xsl:with-param name="type">password</xsl:with-param>
		   <xsl:with-param name="size">12</xsl:with-param>
		   <xsl:with-param name="maxsize">25</xsl:with-param>
		   <xsl:with-param name="required">Y</xsl:with-param>
	   	  </xsl:call-template>
   	 </xsl:if>
   	 </xsl:if>

     <!-- First Name -->
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_JURISDICTION_FIRST_NAME</xsl:with-param>
      <xsl:with-param name="name">first_name</xsl:with-param>
      <xsl:with-param name="required">Y</xsl:with-param>
     </xsl:call-template>
     
     <!-- Last Name -->
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">XSL_JURISDICTION_LAST_NAME</xsl:with-param>
      <xsl:with-param name="name">last_name</xsl:with-param>
      <xsl:with-param name="required">Y</xsl:with-param>
     </xsl:call-template>
     
 
    <!-- CIB Customization Date of Birth Kazim Customization -->
     <xsl:call-template name="input-field">
		<xsl:with-param name="label">XSL_DATE_OF_BIRTH</xsl:with-param>
		<xsl:with-param name="name">date_of_birth</xsl:with-param>
		<xsl:with-param name="size">10</xsl:with-param>
		<xsl:with-param name="maxsize">10</xsl:with-param>
		<xsl:with-param name="required">N</xsl:with-param>
		<xsl:with-param name="fieldsize">small</xsl:with-param>	
  	    <xsl:with-param name="type">date</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
    <xsl:with-param name="label">XSL_GENERALDETAILS_APPLICATION_DATE</xsl:with-param>
    <xsl:with-param name="name">appl_date</xsl:with-param>
		<xsl:with-param name="size">10</xsl:with-param>
		<xsl:with-param name="maxsize">10</xsl:with-param>
		<xsl:with-param name="readonly">Y</xsl:with-param>
        <!-- To modify the mode from "Edit" to "View" -->
       <!--  <xsl:with-param name="override-displaymode">view</xsl:with-param> -->
		<xsl:with-param name="required">N</xsl:with-param>
		<xsl:with-param name="fieldsize">small</xsl:with-param>	
     </xsl:call-template> 

	<div id="vasco_div">
     <xsl:call-template name="input-field">
      <xsl:with-param name="label">VASCO_TOEK_REGISTER_STEP_ONE</xsl:with-param>
      <xsl:with-param name="name">vasco_token_reg_step_one</xsl:with-param>
	   	<xsl:with-param name="value"><xsl:value-of select="vasco_token_reg_step_one"/></xsl:with-param>
     </xsl:call-template>

     <xsl:call-template name="input-field">
      <xsl:with-param name="label">VASCO_TOEK_REGISTER_STEP_TWO</xsl:with-param>
      <xsl:with-param name="name">vasco_token_reg_step_two</xsl:with-param>
	   	<xsl:with-param name="value"><xsl:value-of select="vasco_token_reg_step_two"/></xsl:with-param>
     </xsl:call-template>
	</div>

     
  	<xsl:if test="static_company/type [. = '03']">
	  	<div>
	  		 <xsl:call-template name="country-field">
		      <xsl:with-param name="label">XSL_JURISDICTION_USER_ID_NO</xsl:with-param>
		      <xsl:with-param name="prefix">legal</xsl:with-param>
		      <xsl:with-param name="name">legal_country</xsl:with-param>
		      <xsl:with-param name="size">2</xsl:with-param>
		      <xsl:with-param name="maxsize">2</xsl:with-param>
		      <xsl:with-param name="fieldsize">xx-small</xsl:with-param>
		      <xsl:with-param name="uppercase">Y</xsl:with-param>
		      <xsl:with-param name="required">N</xsl:with-param>
		      <xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
	     	</xsl:call-template>
	     	<xsl:text>&nbsp;</xsl:text>
	     	<xsl:call-template name="select-field">
		     	<xsl:with-param name="label"></xsl:with-param>
		     	<xsl:with-param name="name">legal_type</xsl:with-param>
		     	<xsl:with-param name="fieldsize">small</xsl:with-param>
		     	<xsl:with-param name="required">N</xsl:with-param>
		     	<xsl:with-param name="appendClass">inlineBlock legalType</xsl:with-param>
		     	<xsl:with-param name="options">
		     		<xsl:call-template name="legal_type_options"/>
		    	</xsl:with-param>
		    </xsl:call-template>
		    <xsl:call-template name="input-field">
		      <xsl:with-param name="label"></xsl:with-param>
		      <xsl:with-param name="maxsize"><xsl:value-of select="defaultresource:getResource('LEGAL_NO_FIELD_SIZE')"/></xsl:with-param>
		      <xsl:with-param name="name">legal_no</xsl:with-param>
		      <xsl:with-param name="required">N</xsl:with-param>
		      <xsl:with-param name="appendClass">inlineBlock legalType</xsl:with-param>
		    </xsl:call-template>
	  	</div>
	 </xsl:if>
	 <xsl:if test="static_bank/type [. = '02'] or static_bank/type [. = '01'] ">
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_JURISDICTION_EMPLOYEE_NO</xsl:with-param>
			<xsl:with-param name="name">employee_no</xsl:with-param>
			<xsl:with-param name="required">
			<xsl:choose>
				<xsl:when test="$employee_number_required = 'true'">Y</xsl:when>
					<xsl:otherwise>N</xsl:otherwise>
				</xsl:choose>
			</xsl:with-param>
	    </xsl:call-template>
		<xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_JURISDICTION_EMPLOYEE_DEPARTMENT</xsl:with-param>
			<xsl:with-param name="name">employee_department</xsl:with-param>
			<xsl:with-param name="required">
				<xsl:choose>
					<xsl:when test="$department_required = 'true'">Y</xsl:when>
					<xsl:otherwise>N</xsl:otherwise>
				</xsl:choose>
			</xsl:with-param>
		</xsl:call-template>
	 </xsl:if>
     <!-- Address -->
     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_JURISDICTION_ADDRESS</xsl:with-param>
	      <xsl:with-param name="name">address_line_1</xsl:with-param>
	      <xsl:with-param name="value"><xsl:value-of select="./address_line_1"/></xsl:with-param>
	      <xsl:with-param name="size">35</xsl:with-param>
	      <xsl:with-param name="maxsize">35</xsl:with-param>
	      <xsl:with-param name="required">N</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
	      <xsl:with-param name="name">address_line_2</xsl:with-param>
	      <xsl:with-param name="value"><xsl:value-of select="./address_line_2"/></xsl:with-param>
	      <xsl:with-param name="size">35</xsl:with-param>
	      <xsl:with-param name="maxsize">35</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
         <xsl:with-param name="name">country_sub_div</xsl:with-param>
         <xsl:with-param name="value"><xsl:value-of select="./country_sub_div"/></xsl:with-param>
         <xsl:with-param name="size">35</xsl:with-param>
         <xsl:with-param name="maxsize">35</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
         <xsl:with-param name="name">county</xsl:with-param>
         <xsl:with-param name="value"><xsl:value-of select="./county"/></xsl:with-param>
          <xsl:with-param name="size">35</xsl:with-param>
         <xsl:with-param name="maxsize">35</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
         <xsl:with-param name="name">country_name</xsl:with-param>
         <xsl:with-param name="value"><xsl:value-of select="./country_name"/></xsl:with-param>
         <xsl:with-param name="size">35</xsl:with-param>
         <xsl:with-param name="maxsize">35</xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_JURISDICTION_ADDRESS_POST_CODE</xsl:with-param>
	      <xsl:with-param name="name">dom</xsl:with-param>
	      <xsl:with-param name="value"><xsl:value-of select="./dom"/></xsl:with-param>
	      <xsl:with-param name="size">16</xsl:with-param>
	      <xsl:with-param name="maxsize">16</xsl:with-param>
	      <xsl:with-param name="fieldsize">small</xsl:with-param>
      <xsl:with-param name="required">N</xsl:with-param>
     </xsl:call-template>
     <!-- <xsl:call-template name="input-field">
      <xsl:with-param name="name">dom</xsl:with-param>
      <xsl:with-param name="value"><xsl:value-of select="./dom"/></xsl:with-param>
     </xsl:call-template> -->

    <xsl:variable name="defaultUserStatus"><xsl:value-of select="defaultresource:getResource('DEFAULT_CUSTOMER_USER_STATUS')"/></xsl:variable>
   	<xsl:variable name="defaultUserStatusFlag">
   		<xsl:choose>
   		<xsl:when test="$defaultUserStatus = 'active' or $defaultUserStatus = 'ACTIVE'">A</xsl:when>
   		<xsl:otherwise>I</xsl:otherwise>
   		</xsl:choose>
   	</xsl:variable>
   	<xsl:variable name="userStatusAcess"><xsl:value-of select="defaultresource:getResource('NEW_USER_STATUS_ENABLED')"/></xsl:variable>
   	<xsl:variable name="userStatusAccessFlag">
   		<xsl:choose>
   		<xsl:when test="$userStatusAcess = 'true' or $userStatusAcess = 'TRUE'">N</xsl:when>
   		<xsl:otherwise>Y</xsl:otherwise>
   		</xsl:choose>
	</xsl:variable>

	 <!-- Status -->     
	 <xsl:call-template name="select-field">
     	<xsl:with-param name="label">XSL_JURISDICTION_ACTIVE_LABEL</xsl:with-param>
     	<xsl:with-param name="name">actv_flag</xsl:with-param>
     	<xsl:with-param name="fieldsize">small</xsl:with-param>
     	<xsl:with-param name="required">Y</xsl:with-param>
     	<xsl:with-param name="readonly">
     			<xsl:choose>
	     			<xsl:when test="login_id[.=''] or (login_id[.!='']and $makerCheckerState='01')"><xsl:value-of select="$userStatusAccessFlag"/></xsl:when>
	     		</xsl:choose>
     	</xsl:with-param>
     	<xsl:with-param name="value">
	     		<xsl:choose>
	     			<xsl:when test="login_id[.='']"><xsl:value-of select="$defaultUserStatusFlag"/></xsl:when>
	     			<xsl:otherwise><xsl:value-of select="actv_flag"/></xsl:otherwise>
	     		</xsl:choose>
	    </xsl:with-param>
     	<xsl:with-param name="options">
     		<xsl:call-template name="actv_flag-options"/>
    	</xsl:with-param>
	</xsl:call-template>
    <xsl:if test="company_type[.='01' or .='02' or .='03' or .='06']">
    	<xsl:call-template name="authentication_mode"/>
    </xsl:if>
   </xsl:with-param>
  </xsl:call-template>
 </xsl:template>
 
 
  <xsl:template name="legal_type_options">
   <xsl:choose>
    <xsl:when test="$displaymode='edit'">
     <!-- CIB Customization option value="NRIC">
       	<xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_NRIC')"/>
     </option-->
     <option value="PASSPORT">
      	<xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_PASSPORT')"/>
     </option>
     <!--option value="FIN">
      	<xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_FIN')"/>
     </option-->
     <option value="NID">
      	<xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_NID')"/>
     </option>
    </xsl:when>
    <xsl:otherwise>
      	<xsl:if test="legal_type[. = 'NRIC']"><xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_NRIC')"/></xsl:if>
      	<xsl:if test="legal_type[. = 'PASSPORT']"><xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_PASSPORT')"/></xsl:if>
      	<xsl:if test="legal_type[. = 'FIN']"><xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_FIN')"/></xsl:if>
      	<xsl:if test="legal_type[. = 'NID']"><xsl:value-of select="localization:getGTPString($language, 'XSL_LEGAL_TYPE_NID')"/></xsl:if>
    </xsl:otherwise>
   </xsl:choose>
  </xsl:template>
	
	<!-- =========================================================================== -->
  	<!-- =================== Template STATIC USER/COMPANY TYPE 3  ================== -->
  	<!-- =========================================================================== -->
	<xsl:template name="static_user_type_3">
   		
   		<xsl:call-template name="fieldset-wrapper">
		<xsl:with-param name="legend">XSL_HEADER_LEVELS</xsl:with-param>
		<xsl:with-param name="content">
	   		 <xsl:for-each select="group_record[group_name!='global']">
	   		  <xsl:variable name="isAuthLevelSpecified" select="existing_roles/role" />
		   		<div style="width:100%;">
					<div class="userAccountsTableCell userAccountsTableCellOdd alignLeftWithPadding" style="width:95%;">
						<xsl:value-of select="group_name"/> (<xsl:value-of select="group_abbv_name"/>)&nbsp;:
					</div>
					<div class="userAccountsTableCell userAccountsTableCellOdd alignCenterWithPadding" style="width:3%;">
						<span>
							<xsl:attribute name="style">
									<xsl:choose>
									    <xsl:when test="count($isAuthLevelSpecified) > 0">
									     	 display:none;cursor:pointer;vertical-align:middle;
									    </xsl:when>
									    <xsl:otherwise>display:inline;cursor:pointer;vertical-align:middle;</xsl:otherwise>
									</xsl:choose>
							</xsl:attribute>
							<xsl:attribute name="id">auth_list_down_<xsl:value-of select="group_abbv_name"/></xsl:attribute>
							<a>
								<xsl:attribute name="onClick">misys.toggleAuthLevelSection("<xsl:value-of select="group_abbv_name"/>","down");</xsl:attribute>
								<img>
									<xsl:attribute name="src"><xsl:value-of select="$images_path"/>action-down.png</xsl:attribute>
									<xsl:attribute name="alt"><xsl:value-of select="localization:getGTPString($language, 'OPEN_PRODUCTS_ASSIGNMENT')"/></xsl:attribute>
								</img>
							</a>
						</span>
						<span>
							<xsl:attribute name="style">
									<xsl:choose>
									   <!--  <xsl:when test="($displaymode !='edit') and ($account_record/account_enabled[.='Y']) and (count($account_record/existing_products/product) > 0)"> -->
									    <xsl:when test="count($isAuthLevelSpecified) > 0">
									     	display:inline;cursor:pointer;vertical-align:middle;
									    </xsl:when>
									    <xsl:otherwise>display:none;cursor:pointer;vertical-align:middle;</xsl:otherwise>
									</xsl:choose>
							</xsl:attribute>
							<xsl:attribute name="id">auth_list_up_<xsl:value-of select="group_abbv_name"/></xsl:attribute>
							<a>
								<xsl:attribute name="onClick">misys.toggleAuthLevelSection("<xsl:value-of select="group_abbv_name"/>","up");</xsl:attribute>
								<img>
									<xsl:attribute name="src"><xsl:value-of select="$images_path"/>action-up.png</xsl:attribute>
									<xsl:attribute name="alt"><xsl:value-of select="localization:getGTPString($language, 'CLOSE_PRODUCTS_ASSIGNMENT')"/></xsl:attribute>
								</img>
							</a>
						</span>
					</div>
				</div>
				<xsl:variable name="bank_grp_rec">grp_rec_<xsl:value-of select="group_abbv_name"/></xsl:variable>
				<div  id="{$bank_grp_rec}" style="display:none;"> 
					<xsl:attribute name="style">
						<xsl:choose>
							<xsl:when test="count($isAuthLevelSpecified) > 0">display:inline;</xsl:when>
							<xsl:otherwise>display:none;</xsl:otherwise>
						</xsl:choose>
					</xsl:attribute>
					<xsl:call-template name="populateAuthLevels">
						<xsl:with-param name="dest">03</xsl:with-param>
						<xsl:with-param name="dest_bis">*</xsl:with-param>
						<xsl:with-param name="type">02</xsl:with-param>
					</xsl:call-template>
				</div>
			</xsl:for-each>
			
		</xsl:with-param>
		</xsl:call-template>
    
		<!-- Header for global roles -->
		<xsl:call-template name="fieldset-wrapper">
   			<xsl:with-param name="legend">XSL_HEADER_ROLES</xsl:with-param>
   			<xsl:with-param name="content">
   				<xsl:apply-templates select="group_record[group_name='global']" mode="role_input">
					<xsl:with-param name="dest">03</xsl:with-param>
					<xsl:with-param name="dest_bis">*</xsl:with-param>
					<xsl:with-param name="type">01</xsl:with-param>
				</xsl:apply-templates>
   			</xsl:with-param>
   		</xsl:call-template>
	</xsl:template>
	
	

	

</xsl:stylesheet>