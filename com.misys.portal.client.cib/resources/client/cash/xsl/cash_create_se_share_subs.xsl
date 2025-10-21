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

<xsl:stylesheet 
  version="1.0" 
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
  exclude-result-prefixes="localization">
	     
	
<!-- Secure Email  - Edit Share Subs Start -->
  <xsl:template name="se-share-subs">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='edit'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		</xsl:if>
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_SHARE_SUB</xsl:with-param>
			<xsl:with-param name="content">
			
			<!--Ordering Account-->
 				
 				<xsl:call-template name="user-account-field">
					<xsl:with-param name="label">XSL_SSUBS_ORDERING_ACCOUNT</xsl:with-param>
					<xsl:with-param name="name">share_order_acc</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
				  
 				
 				
 				<!-- Full Name -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_FULL_NAME_SSUBS</xsl:with-param>
       <xsl:with-param name="name">ssubs_name</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">35</xsl:with-param>
      </xsl:call-template>
      
      
      	<!-- Address -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_ADDRESS</xsl:with-param>
       <xsl:with-param name="name">shares_address</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">35</xsl:with-param>
      </xsl:call-template>
      
      	<xsl:call-template name="input-field">
       <xsl:with-param name="name">shares_address_line_2</xsl:with-param>
      <xsl:with-param name="maxsize">35</xsl:with-param>
      </xsl:call-template>
      

	<!-- Telephone Number -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_TEL_NUMBER</xsl:with-param>
       <xsl:with-param name="name">shares_tel_num</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
     
      </xsl:call-template>


	<!-- Unified Code-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_UNIFIED_CODE_SHARES</xsl:with-param>
       <xsl:with-param name="name">shares_uni_code</xsl:with-param>
       <xsl:with-param name="type">integer</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">35</xsl:with-param>
      </xsl:call-template>


	<!-- Stock Name-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_STOCK_NAME</xsl:with-param>
       <xsl:with-param name="name">shares_stock_name</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">140</xsl:with-param>
      </xsl:call-template>
      
	<!-- Stock Symbol-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_STOCK_SYMBOL</xsl:with-param>
       <xsl:with-param name="name">shares_stock_symbol</xsl:with-param>
      <xsl:with-param name="maxsize">35</xsl:with-param>
      </xsl:call-template>

		<!-- Currency / CCY 
		<xsl:call-template name="amt-details-custom">
       <xsl:with-param name="prefix">face_value_secondary_bond</xsl:with-param>
       <xsl:with-param name="name">face_value_secondary_bonds</xsl:with-param>
       <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
    	</xsl:call-template>-->


			<xsl:call-template name="currency-field">
		     <xsl:with-param name="fieldsize">large</xsl:with-param>
		     <xsl:with-param name="product-code">se</xsl:with-param>
		     <xsl:with-param name="show-currency">Y</xsl:with-param>
		     <xsl:with-param name="show-button">Y</xsl:with-param>
		     <xsl:with-param name="value"><xsl:value-of select="shares_amt"/></xsl:with-param>
		     <xsl:with-param name="show-amt">N</xsl:with-param>
		     <xsl:with-param name="override-amt-name">shares_amt</xsl:with-param>
		      <xsl:with-param name="label">CURRENCY</xsl:with-param>
		     <xsl:with-param name="required">Y</xsl:with-param>
		     <xsl:with-param name="name">currency_shares</xsl:with-param>
		     <xsl:with-param name="maxsize">3</xsl:with-param>
	    		 </xsl:call-template>
	    		 
	    		 

		<!-- Total Subscription Amount -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_SUBSC_AMOUNT</xsl:with-param>
       <xsl:with-param name="name">shares_total_sub_amt</xsl:with-param>
       <xsl:with-param name="type">integer</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>


	<!-- Capital Increase -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_CAPITAL_INCREASE</xsl:with-param>
       <xsl:with-param name="type">integer</xsl:with-param>
       <xsl:with-param name="name">capital_incr</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>



	<!-- Subscribe Number of Shares-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_SUBSCRIBE_NUMBER</xsl:with-param>
       <xsl:with-param name="type">sixdec</xsl:with-param>
       <xsl:with-param name="name">no_share_sub</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      <xsl:with-param name="type">integer</xsl:with-param>
      </xsl:call-template>



<!-- Paid Amount-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_PAID_AMOUNT</xsl:with-param>
       <xsl:with-param name="type">integer</xsl:with-param>
       <xsl:with-param name="name">paid_amt</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>
      
      
      
		<!-- Method of Payment-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_PAYMENT_METHOD</xsl:with-param>
       <xsl:with-param name="name">shares_paymt_method</xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">35</xsl:with-param>
      </xsl:call-template>
      
      
      
      	<!--Customer Unicode-->
 				
 				<xsl:call-template name="select-field">
	<xsl:with-param name="label">XSL_SSUBS_CUSTOMER_UNICODE</xsl:with-param>
	<xsl:with-param name="name">share_cust_unicode</xsl:with-param>
	<!-- 
		The contact mode value may be either Mail or Phone
	 -->
	<xsl:with-param name="options">
		<xsl:choose>
			<xsl:when test="$displaymode='edit'">
				<option value="1001-001-225236">
					<xsl:value-of select="localization:getGTPString($language, 'XSL_ORDERING_AC_DROPDOWN_1')"/>
				</option>
				<option value="8573-001-225236">
					<xsl:value-of select="localization:getGTPString($language, 'XSL_ORDERING_AC_DROPDOWN_2')"/>
				</option>
				<option value="9499-001-225236">
					<xsl:value-of select="localization:getGTPString($language, 'XSL_ORDERING_AC_DROPDOWN_3')"/>
				</option>
			</xsl:when>
			<xsl:otherwise>
				<!-- 
					In view mode the localized value of the selected option should be displayed
				-->
				<xsl:choose>
					<xsl:when test="share_cust_unicode = '1'"><xsl:value-of select="localization:getGTPString($language, 'XSL_ORDERING_AC_DROPDOWN_1')"/></xsl:when>
					<xsl:when test="share_cust_unicode = '2'"><xsl:value-of select="localization:getGTPString($language, 'XSL_ORDERING_AC_DROPDOWN_2')"/></xsl:when>
					<xsl:when test="share_cust_unicode = '3'"><xsl:value-of select="localization:getGTPString($language, 'XSL_ORDERING_AC_DROPDOWN_3')"/></xsl:when>
				</xsl:choose>
			 </xsl:otherwise>
		</xsl:choose>
   	</xsl:with-param>
	<!-- The Contact Mode field selection should be mandatory. -->
	<xsl:with-param name="required">Y</xsl:with-param>
</xsl:call-template>
      
      
      <!-- Remarks -->
      <xsl:call-template name="textarea-field">
	<xsl:with-param name="label">XSL_SSUBS_REMARKS</xsl:with-param>	
    <xsl:with-param name="name">share_remarks</xsl:with-param>
    <xsl:with-param name="cols">35</xsl:with-param>
    <xsl:with-param name="rows">4</xsl:with-param>
    <xsl:with-param name="maxlines">4</xsl:with-param>
    <xsl:with-param name="maxlength">140</xsl:with-param>
	</xsl:call-template>    

<!-- Fields End -->

 			</xsl:with-param></xsl:call-template>	
	</div>
  </xsl:template>

  
  
  
  
  
  
  
  
  
  
  
  
  <!-- Secure Email  - View Share Subs Start -->
  <xsl:template name="se-share-subs-view">	
  <div id="request-details" class="widgetContainer">
		<xsl:if test="$displaymode='view' and sub_product_code='SSUB'">
			<xsl:attribute name="style">display:block</xsl:attribute>
		
		<xsl:call-template name="fieldset-wrapper">
			<xsl:with-param name="legend">XSL_HEADER_SHARE_SUB</xsl:with-param>
			<xsl:with-param name="content">
			
			<!--Ordering Account-->
 				<xsl:call-template name="input-field">
			      	 <xsl:with-param name="label">XSL_SSUBS_ORDERING_ACCOUNT</xsl:with-param>
			       <xsl:with-param name="name">share_order_acc</xsl:with-param>
			       <xsl:with-param name="value"><xsl:value-of select="share_order_acc"/></xsl:with-param>
					</xsl:call-template>
 				
 				
 				<!-- Full Name -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_FULL_NAME_SSUBS</xsl:with-param>
       <xsl:with-param name="name">ssubs_name</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="ssubs_name"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>
      
      
      	<!-- Address -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_ADDRESS</xsl:with-param>
       <xsl:with-param name="name">shares_address</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_address"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>
      
      	<xsl:call-template name="input-field">
       <xsl:with-param name="name">shares_address_line_2</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_address_line_2"/></xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>
      

	<!-- Telephone Number -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_TEL_NUMBER</xsl:with-param>
       <xsl:with-param name="name">shares_tel_num</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_tel_num"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>


	<!-- Unified Code-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_UNIFIED_CODE_SHARES</xsl:with-param>
       <xsl:with-param name="name">shares_uni_code</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_uni_code"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>


	<!-- Stock Name-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_STOCK_NAME</xsl:with-param>
       <xsl:with-param name="name">shares_stock_name</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_stock_name"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>
      
	<!-- Stock Symbol-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_STOCK_SYMBOL</xsl:with-param>
       <xsl:with-param name="name">shares_stock_symbol</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_stock_symbol"/></xsl:with-param>
   
      </xsl:call-template>

		<!-- Currency / CCY 
		<xsl:call-template name="amt-details-custom">
       <xsl:with-param name="prefix">face_value_secondary_bond</xsl:with-param>
       <xsl:with-param name="name">face_value_secondary_bonds</xsl:with-param>
       <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
    	</xsl:call-template>-->

			<xsl:call-template name="input-field">
       <xsl:with-param name="label">CURRENCY</xsl:with-param>
       <xsl:with-param name="name">currency_shares</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="se_cur_code"/></xsl:with-param>
      
      </xsl:call-template>


		<!-- Total Subscription Amount -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_SUBSC_AMOUNT</xsl:with-param>
       <xsl:with-param name="name">shares_total_sub_amt</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_total_sub_amt"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>


	<!-- Capital Increase -->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_CAPITAL_INCREASE</xsl:with-param>
       <xsl:with-param name="name">capital_incr</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="capital_incr"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>



	<!-- Subscribe Number of Shares-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_SUBSCRIBE_NUMBER</xsl:with-param>
       <xsl:with-param name="name">no_share_sub</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="no_share_sub"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>



<!-- Paid Amount-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_PAID_AMOUNT</xsl:with-param>
       <xsl:with-param name="name">paid_amt</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="paid_amt"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>
      
      
      
		<!-- Method of Payment-->
		<xsl:call-template name="input-field">
       <xsl:with-param name="label">XSL_SHARES_PAYMENT_METHOD</xsl:with-param>
       <xsl:with-param name="name">shares_paymt_method</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="shares_paymt_method"/></xsl:with-param>
       <xsl:with-param name="required">Y</xsl:with-param>
      <xsl:with-param name="maxsize">34</xsl:with-param>
      </xsl:call-template>
 
	
<!-- Customer Unicode -->

			<xsl:call-template name="input-field">
	      	 <xsl:with-param name="label">XSL_SSUBS_CUSTOMER_UNICODE</xsl:with-param>
	       <xsl:with-param name="name">share_cust_unicode</xsl:with-param>
	       <xsl:with-param name="value"><xsl:value-of select="share_cust_unicode"/></xsl:with-param>
			</xsl:call-template>


      <!-- Remarks -->
      <xsl:call-template name="input-field">
	<xsl:with-param name="label">XSL_SSUBS_REMARKS</xsl:with-param>	
    <xsl:with-param name="name">share_remarks</xsl:with-param>
    <xsl:with-param name="value"><xsl:value-of select="share_remarks"/></xsl:with-param>   	
	</xsl:call-template>    

<!-- Fields End -->

 			</xsl:with-param></xsl:call-template>
 			</xsl:if>	
	</div>
  </xsl:template>
  
  
  
  
  
  
  
  
  </xsl:stylesheet>