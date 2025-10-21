<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 Request for Balance Certificate (BC) Form, Customer Side.

Copyright (c) 2000-2010 Misys (http://www.misys.com),
All Rights Reserved.  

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
  <xsl:param name="option"/>
  <xsl:param name="language">en</xsl:param>
  <xsl:param name="mode">DRAFT</xsl:param>
  <xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
  <xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
  <xsl:param name="product-code">SE</xsl:param>
  <xsl:param name="token"/>	
  <xsl:param name="main-form-name">fakeform1</xsl:param>
  <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/MutualFundRegScreen</xsl:param>
   
  <!-- Global Imports. -->


   <xsl:include href="../../Audit/audittrail.xsl"/> 
  <xsl:include href="../../core/xsl/common/trade_common.xsl" />
  <xsl:include href="../../cash/xsl/common/se_common.xsl" />
  <xsl:include href="../../core/xsl/common/e2ee_common.xsl" />
  <xsl:include href="../../core/xsl/system/sy_reauthenticationdialog.xsl" />
 
  
  <xsl:output method="html" version="4.01" indent="no" encoding="UTF-8" omit-xml-declaration="yes" />
   

  <xsl:template match="/">
    <xsl:apply-templates select="se_tnx_record"/>
  </xsl:template>
  
   <xsl:template match="se_tnx_record">
   <!-- Preloader -->
   <xsl:call-template name="loading-message"/>
   
    <xsl:choose>
	<xsl:when test="$displaymode='edit'or ($displaymode='view')">
   <div>
    <!-- Form #0 : Main Form -->

    <xsl:call-template name="form-wrapper">
     <xsl:with-param name="name" select="$main-form-name"/>
     <xsl:with-param name="validating">Y</xsl:with-param>
     <xsl:with-param name="content">
	    <xsl:call-template name="menu">	     	
	     	<xsl:with-param name="show-template">N</xsl:with-param> 
	     	<xsl:with-param name="show-return">Y</xsl:with-param>	     	
	     </xsl:call-template> 
	     
	     <!-- Reauthentication -->
		 <xsl:call-template name="server-message">
		 		<xsl:with-param name="name">server_message</xsl:with-param>
		 		<xsl:with-param name="content"><xsl:value-of select="message"/></xsl:with-param>
		 		<xsl:with-param name="appendClass">serverMessage</xsl:with-param>
		 </xsl:call-template>	
		 <xsl:call-template name="reauthentication" />  	     	     
	     
	     <xsl:call-template name="general-details" /> 
	     
	     
	     <xsl:call-template name="balance_certificate-details"/>	     
	     
	     <!-- comments for return -->
		<xsl:if test="$displaymode!='CANCEL'">
			<xsl:call-template name="comments-for-return">
			<xsl:with-param name="value"><xsl:value-of select="return_comments"/></xsl:with-param>
			<xsl:with-param name="mode"><xsl:value-of select="$mode"/></xsl:with-param>
			</xsl:call-template>
		</xsl:if>
	     
	
	<xsl:call-template name="hidden-fields"/>
		  
    </xsl:with-param>
    </xsl:call-template>
 
        <!-- Display common menu, this time outside the form -->
   <xsl:call-template name="menu">
	     	<xsl:with-param name="second-menu">Y</xsl:with-param>
	     	<xsl:with-param name="show-return">Y</xsl:with-param>
	     	<xsl:with-param name="show-template">N</xsl:with-param>
	</xsl:call-template>  
   </div> 
   
     <!-- The form that is submitted -->
    <xsl:call-template name="realform"/>
	<!-- Audit Trail -->
	<xsl:call-template name="audittrail"/>
   <!-- Javascript and Dojo imports  -->
<xsl:call-template name="js-imports"/> 
    </xsl:when>
    <xsl:otherwise>
    <div style=" color: red; margin-left: 130px; font-weight: bold;">
    No Preview available.
    </div>
    </xsl:otherwise>
    </xsl:choose>
  </xsl:template>
  
  
    <xsl:template name="js-imports">
    <!-- <xsl:call-template name="bact-common-js-imports">
    <xsl:with-param name="override-home-url">'/screen/FundTransferScreen?option=BALANCE_REQUEST_HOME_ACTION'</xsl:with-param>
    <xsl:with-param name="binding">misys.client.binding.cash.create_se_bact</xsl:with-param>    
    <xsl:with-param name="override-help-access-key"><xsl:value-of select="sub_product_code"/>_01</xsl:with-param>   
    <xsl:with-param name="xml-tag-name">se_tnx_record</xsl:with-param>
   </xsl:call-template>  -->  
   
    <xsl:call-template name="common-js-imports">
    <xsl:with-param name="binding">misys.client.binding.cash.create_se_mfreg</xsl:with-param>
     <!-- <xsl:with-param name="override-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/MutualFundRegScreen?option=REGISTER_MF</xsl:with-param> -->
     <xsl:with-param name="override-help-access-key"><xsl:value-of select="product_code"/>_01</xsl:with-param>   
  	</xsl:call-template>
  </xsl:template>


  <xsl:template name="general-details">
	     <xsl:call-template name="fieldset-wrapper">
		     <xsl:with-param name="legend">XSL_HEADER_BALANCECERTIFICATE_DETAILS</xsl:with-param>
		     <xsl:with-param name="content">
		     <xsl:call-template name="bc_general-details"/>
		     </xsl:with-param>
	     </xsl:call-template>
  </xsl:template>

  <!-- Additional hidden fields for this form are  -->
  <!-- added here. -->
  <xsl:template name="hidden-fields">
   <div class="widgetContainer">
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
     <xsl:with-param name="name">token</xsl:with-param>
   </xsl:call-template>
    <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">tnx_id</xsl:with-param>
       <xsl:with-param name="value" select="tnx_id"/>
      </xsl:call-template>
        <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">brch_code</xsl:with-param>
       <xsl:with-param name="value" select="brch_code"/>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
				<xsl:with-param name="name">sub_product_code</xsl:with-param>
			</xsl:call-template>
			<xsl:call-template name="hidden-field">
				<xsl:with-param name="name">product_code</xsl:with-param>
				<xsl:with-param name="value">SE</xsl:with-param>
			</xsl:call-template>
			<xsl:call-template name="hidden-field">
				<xsl:with-param name="name">company_id</xsl:with-param>
				<xsl:with-param name="value" select="company_id"/>
			</xsl:call-template>
			<xsl:call-template name="hidden-field">
				<xsl:with-param name="name">company_name</xsl:with-param>
				<xsl:with-param name="value" select="company_name"/>
			</xsl:call-template>
   </div>
  </xsl:template>
  
  <xsl:template name="bc_general-details">
      <!--Bank Name.  -->
	  <xsl:call-template name="input-field">
	     	<xsl:with-param name="label">BANK_LABEL</xsl:with-param>	
			<xsl:with-param name="fieldsize">small</xsl:with-param>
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
	    <xsl:if test="$displaymode='edit'">
	   <xsl:call-template name="input-field">
	    <xsl:with-param name="label">XSL_GENERALDETAILS_REF_ID</xsl:with-param>
	    <xsl:with-param name="value" select="ref_id" />
	    <xsl:with-param name="override-displaymode">view</xsl:with-param>
	   </xsl:call-template>
	   </xsl:if>
	  
	   <!--  Application date. -->
	   <xsl:call-template name="input-field">
	    <xsl:with-param name="label">XSL_GENERALDETAILS_APPLICATION_DATE</xsl:with-param>
	    <xsl:with-param name="value" select="appl_date" />
	    <xsl:with-param name="override-displaymode">view</xsl:with-param>
	   </xsl:call-template>
   </xsl:template>
   
    
    <xsl:template name="balance_certificate-details">
  		<xsl:call-template name="fieldset-wrapper">
    		<xsl:with-param name="legend">XSL_BALANCE_CERTIFICATE_DETAILS</xsl:with-param>
    		<xsl:with-param name="content">
    			<div>		    			           
							<!--div id="display_entity_row" class="field">
								<span class="label"><xsl:value-of select="localization:getGTPString($language, 'ENTITY_LABEL')"/></span>
								<div class="content"><xsl:value-of select="entity"/></div> 
							</div>
							<xsl:call-template name="hidden-field">
						       <xsl:with-param name="name">entity</xsl:with-param>
						    </xsl:call-template-->
 
				<xsl:if test="entities[number(.) &gt; 0]">
					<xsl:call-template name="address">
				      <xsl:with-param name="show-entity">Y</xsl:with-param>
				      <xsl:with-param name="show-name">N</xsl:with-param>
				      <xsl:with-param name="show-address">N</xsl:with-param>
				      <xsl:with-param name="prefix">applicant</xsl:with-param>
				    </xsl:call-template> 
				</xsl:if>						
						
			<xsl:call-template name="select-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_NUMBER</xsl:with-param>
					<xsl:with-param name="name">mf_customer_number</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
			</xsl:call-template>	  					 
	 		
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_NAME</xsl:with-param>
					<xsl:with-param name="name">mf_customer_name</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
				    <xsl:with-param name="disabled">Y</xsl:with-param> 
			</xsl:call-template>
			
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_ADDRESS</xsl:with-param>
					<xsl:with-param name="name">mf_customer_address</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
				    <xsl:with-param name="disabled">Y</xsl:with-param> 
			</xsl:call-template>
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_NAME_ARABIC</xsl:with-param>
					<xsl:with-param name="name">mf_customer_name_arabic</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">large</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
			</xsl:call-template>
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_ADDRESS_ARABIC</xsl:with-param>
					<xsl:with-param name="name">mf_customer_address_arabic</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">large</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
			</xsl:call-template>	
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_EMAIL</xsl:with-param>
					<xsl:with-param name="name">mf_customer_email</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
			</xsl:call-template>   
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_MAILING_ADDRESS</xsl:with-param>
					<xsl:with-param name="name">mf_customer_mailing_address</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">large</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
			</xsl:call-template>
			
			
			<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view')">
			<xsl:choose>
			<xsl:when test="$displaymode ='edit'">
			<xsl:call-template name="select-field">
                    <xsl:with-param name="label">XSL_MF_CITY</xsl:with-param>
                    <xsl:with-param name="name">mf_city</xsl:with-param>
                    <xsl:with-param name="fieldsize">small</xsl:with-param>
                    <xsl:with-param name="required">Y</xsl:with-param>
                    <xsl:with-param name="options">
                    <xsl:call-template name="code-data-options">
	             			<xsl:with-param name="paramId">C101</xsl:with-param>
	             			<xsl:with-param name="productCode">SE</xsl:with-param>
	             			<xsl:with-param name="subProductCode">MFREG</xsl:with-param>
	            		</xsl:call-template>
					
					</xsl:with-param>
					</xsl:call-template>
					</xsl:when>
					<xsl:otherwise>
                  <xsl:variable name="product_type_code"><xsl:value-of select="mf_city"></xsl:value-of></xsl:variable>
                  <xsl:variable name="parameterId">C101</xsl:variable>
                  <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_MF_CITY</xsl:with-param>
                        <xsl:with-param name="name">mf_city</xsl:with-param>
                        <xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language,'*','*', $parameterId, $product_type_code)"/></xsl:with-param>
                  </xsl:call-template>
            </xsl:otherwise>
		 </xsl:choose>           
			</xsl:if>
			
			
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_ZIPCODE</xsl:with-param>
					<xsl:with-param name="name">mf_customer_zip_code</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
			</xsl:call-template>
			
			<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view')">
			<xsl:choose>
			<xsl:when test="$displaymode ='edit'">
			<xsl:call-template name="select-field">
                    <xsl:with-param name="label">XSL_MF_SECTOR</xsl:with-param>
                    <xsl:with-param name="name">mf_sector</xsl:with-param>
                    <xsl:with-param name="fieldsize">small</xsl:with-param>
                    <xsl:with-param name="required">Y</xsl:with-param>
                    <xsl:with-param name="options">
	                	<xsl:call-template name="code-data-options">
	             			<xsl:with-param name="paramId">C100</xsl:with-param>
	             			<xsl:with-param name="productCode">SE</xsl:with-param>
	             			<xsl:with-param name="subProductCode">MFREG</xsl:with-param>
	            		</xsl:call-template>
                	</xsl:with-param>
			</xsl:call-template>
			</xsl:when>
			<xsl:otherwise>
			<xsl:variable name="product_type_code"><xsl:value-of select="mf_sector"></xsl:value-of></xsl:variable>
                  <xsl:variable name="parameterId">C100</xsl:variable>
                  <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_MF_SECTOR</xsl:with-param>
                        <xsl:with-param name="name">mf_sector</xsl:with-param>
                        <xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language,'*','*', $parameterId, $product_type_code)"/></xsl:with-param>
                  </xsl:call-template>
            </xsl:otherwise>
 					 </xsl:choose> 
		</xsl:if> 
								
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_CR_NUMBER</xsl:with-param>
					<xsl:with-param name="name">mf_customer_cr_number</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">medium</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
			</xsl:call-template>
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_CR_PLACE_ISSUANCE</xsl:with-param>
					<xsl:with-param name="name">mf_customer_cr_place_issuance</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">large</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
			</xsl:call-template>
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_CR_DATE</xsl:with-param>
					<xsl:with-param name="name">mf_customer_cr_issuance_date</xsl:with-param>
					<xsl:with-param name="size">10</xsl:with-param>
					<xsl:with-param name="maxsize">10</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
					<xsl:with-param name="type">date</xsl:with-param>
				    <xsl:with-param name="required">Y</xsl:with-param> 
			</xsl:call-template>
			<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view')"> 
			 <xsl:choose>
				<xsl:when test="$displaymode ='edit'">
			<xsl:call-template name="select-field">
                    <xsl:with-param name="label">XSL_MF_CITIZENSHIP_COUNTRY</xsl:with-param>
                    <xsl:with-param name="name">mf_citizenship_country</xsl:with-param>
                    <xsl:with-param name="fieldsize">medium</xsl:with-param>
                    <xsl:with-param name="required">Y</xsl:with-param>
                    <xsl:with-param name="options">
		                <xsl:call-template name="code-data-options">
		             		<xsl:with-param name="paramId">C006</xsl:with-param>
		             		<xsl:with-param name="productCode">*</xsl:with-param>
	            		</xsl:call-template>                	
                	</xsl:with-param>
			</xsl:call-template>
			</xsl:when>
	            <xsl:otherwise>
	                  <xsl:variable name="product_type_code"><xsl:value-of select="mf_citizenship_country"></xsl:value-of></xsl:variable>
	                  <xsl:variable name="parameterId">C006</xsl:variable>
	                  <xsl:call-template name="input-field">
	                        <xsl:with-param name="label">XSL_MF_CITIZENSHIP_COUNTRY</xsl:with-param>
	                        <xsl:with-param name="name">mf_citizenship_country</xsl:with-param>
	                        <xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language,'*','*', $parameterId, $product_type_code)"/></xsl:with-param>
	                  </xsl:call-template>
	            </xsl:otherwise>
  					 </xsl:choose>     
				</xsl:if> 
				<xsl:if test="$displaymode = 'edit' or ($displaymode = 'view')"> 
			 <xsl:choose>
				<xsl:when test="$displaymode ='edit'">
			<xsl:call-template name="select-field">
                    <xsl:with-param name="label">XSL_MF_STATEMENT_FREQUENCY</xsl:with-param>
                    <xsl:with-param name="name">mf_statement_frequency</xsl:with-param>
                    <xsl:with-param name="fieldsize">small</xsl:with-param>
                    <xsl:with-param name="required">Y</xsl:with-param>
                    <xsl:with-param name="options">
	                    <xsl:call-template name="code-data-options">
		             		<xsl:with-param name="paramId">C099</xsl:with-param>
		             		<xsl:with-param name="productCode">SE</xsl:with-param>
		             		<xsl:with-param name="subProductCode">MFREG</xsl:with-param>
	             		</xsl:call-template>                   
					</xsl:with-param>
			</xsl:call-template>
			</xsl:when>
	            <xsl:otherwise>
	                  <xsl:variable name="product_type_code"><xsl:value-of select="mf_statement_frequency"></xsl:value-of></xsl:variable>
	                  <xsl:variable name="parameterId">C099</xsl:variable>
	                  <xsl:call-template name="input-field">
	                        <xsl:with-param name="label">XSL_MF_STATEMENT_FREQUENCY</xsl:with-param>
	                        <xsl:with-param name="name">mf_statement_frequency</xsl:with-param>
	                        <xsl:with-param name="value"><xsl:value-of select="localization:getCodeData($language,'*','*', $parameterId, $product_type_code)"/></xsl:with-param>
	                  </xsl:call-template>
	            </xsl:otherwise>
  					 </xsl:choose>     
				</xsl:if> 
			<xsl:call-template name="input-field">
					<xsl:with-param name="label">XSL_MF_CUSTOMER_BRANCH</xsl:with-param>
					<xsl:with-param name="name">mf_customer_branch</xsl:with-param>
					<xsl:with-param name="size">30</xsl:with-param>
					<xsl:with-param name="maxsize">30</xsl:with-param>
					<xsl:with-param name="fieldsize">small</xsl:with-param>
			</xsl:call-template>																								
				
			   </div>
			   </xsl:with-param>
   		</xsl:call-template>
  </xsl:template>
    
  
  <xsl:template name = "bact_language_options">
    <xsl:choose>
    <xsl:when test="$displaymode='edit'">   
     	<option value="en"><xsl:value-of select="localization:getDecode($language,'N061','en')"/></option>
     	<option value="fr"><xsl:value-of select="localization:getDecode($language,'N061','fr')"/></option>
     	<option value="ar"><xsl:value-of select="localization:getDecode($language,'N061','ar')"/></option>
    </xsl:when>
    <xsl:otherwise>
         <xsl:value-of select="localization:getDecode($language,'N061',bact_language)"/>
    </xsl:otherwise>
   </xsl:choose>
  </xsl:template>
  
  <xsl:template name = "bact_sendto_options">
    <xsl:choose>
    <xsl:when test="$displaymode='edit'">    
     	<option>
  		   	<option value="CA"><xsl:value-of select="localization:getDecode($language,'XSL_BALANCE_CERTIFICATE_SENDTO','CA')"/></option>
  		   	<option value="AA"><xsl:value-of select="localization:getDecode($language,'XSL_BALANCE_CERTIFICATE_SENDTO','AA')"/></option>
     	</option>
    </xsl:when>
    <xsl:otherwise>
        <xsl:value-of select="localization:getDecode($language,'XSL_BALANCE_CERTIFICATE_SENDTO',bact_send)"></xsl:value-of>
    </xsl:otherwise>
   </xsl:choose>
  </xsl:template>
   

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
       <xsl:with-param name="name">mf_customer_number_fk</xsl:with-param>
       <xsl:with-param name="value" select="mf_customer_number"/>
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
       <xsl:with-param name="name">option</xsl:with-param>
       <xsl:with-param name="value">MFREG</xsl:with-param>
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
      <!-- <xsl:call-template name="hidden-field">
	    <xsl:with-param name="name">productcode</xsl:with-param>
	    <xsl:with-param name="value" select="$product-code"/>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
    	<xsl:with-param name="name">subproductcode</xsl:with-param>
    	<xsl:with-param name="value"><xsl:value-of select="sub_product_code"/></xsl:with-param>
   	  </xsl:call-template> -->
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