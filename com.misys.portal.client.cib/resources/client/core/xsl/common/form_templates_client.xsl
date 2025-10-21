<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
XSLT templates for HTML elements and general form layout, that are common to all pages that 
contain forms. This is divided into two sections - the first lists all HTML element templates, 
the second lists all other templates used in forms.

This is already imported by trade_common.xsl, bank_common.xsl and system_common.xsl.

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
    xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
    xmlns:xmlutils="xalan://com.misys.portal.common.tools.XMLUtils"
    xmlns:securityCheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
    exclude-result-prefixes="localization securityCheck">
    
    
          
 <!-- Customization Start -->
 <xsl:template name="input-field-customize">
   <!-- Required Parameters -->
    <xsl:param name="name"/>
  
   <!-- Optional -->
   <xsl:param name="label"/>
   <xsl:param name="id" select="$name"/>
   <xsl:param name="value" select="//*[name()=$name]" />
   <xsl:param name="content-after" /> 			<!--  content to be displayed after the value -->
   <xsl:param name="type">text</xsl:param>        <!-- Type of content that the field will hold -->
   <xsl:param name="currency-value"></xsl:param>        <!-- name of the currency to use if the field is an amount -->
   <xsl:param name="appendClass"></xsl:param>        <!-- Add a custom class to this input -->
   <xsl:param name="size">35</xsl:param>          <!-- Size is not used by Dojo, but kept for backwards compatibility -->
   <xsl:param name="maxsize">35</xsl:param>
   <xsl:param name="fieldsize">medium</xsl:param> <!-- x-small, small, medium, large -->
   <xsl:param name="disabled">N</xsl:param>
   <xsl:param name="required">N</xsl:param>       <!-- Whether this is a mandatory field. -->
   <xsl:param name="hide-required-status">N</xsl:param>  
   <xsl:param name="readonly">N</xsl:param> 
   <xsl:param name="uppercase">N</xsl:param>      <!-- Whether the field should contain all uppercase characters. -->
   <xsl:param name="swift-validate">Y</xsl:param>
   <xsl:param name="button-type"/> <!-- Whether to add a popup search icon. -->
   <xsl:param name="override-displaymode" select="$displaymode"/> <!-- displaymode can be overriden to show field values in an edit form -->
   <xsl:param name="override-product-code" select="$lowercase-product-code"/> <!-- product-code can be overridden -->
   <xsl:param name="override-sub-product-code"/> 
   <xsl:param name="prefix"/>
   <xsl:param name="keep-entity-product-button"/>
   <xsl:param name="override-constraints" />
   <xsl:param name="call-back-customer-field-post-name"/>
   <xsl:param name="override_company_abbv_name"/>
   <xsl:param name="regular-expression"/> <!-- Applies for ValidationTextBox and its Child Widgets -->
   <xsl:param name="override-label"></xsl:param>
   <xsl:param name="swift">N</xsl:param>
   <xsl:param name="codevalue-product-code"/>
   <xsl:param name="codevalue-sub-product-code"/>
   <xsl:param name="override-number-constraint"/>
   	<!--    used by set entity maintain -->
   <xsl:param name="override-applicant-reference"/>
   <xsl:param name="hide-label">N</xsl:param>
   <xsl:param name="override-value">N</xsl:param> <!-- Whether the field value is overriden for display -->
   <xsl:param name="custom-value"/> <!-- overriden custom value for display -->
   <xsl:param name="title" />
   <xsl:param name="companyId" /> <!-- Company Id Value -->
   <xsl:param name="highlight">N</xsl:param>

   <!-- HTML -->
   <xsl:call-template name="row-wrapper">
    <xsl:with-param name="id" select="$id"/>
    <xsl:with-param name="label" select="$label"/>
    <xsl:with-param name="appendClass" select="$appendClass"/>
    <xsl:with-param name="override-label" select="$override-label"/>
    <xsl:with-param name="required">
    	<xsl:choose>
    		<xsl:when test="$hide-required-status='Y'">N</xsl:when>
    		<xsl:otherwise><xsl:value-of select="$required"/></xsl:otherwise>
    	</xsl:choose>
    </xsl:with-param>
    <xsl:with-param name="override-displaymode" select="$override-displaymode"/>
    <xsl:with-param name="hide-label" select="$hide-label"/>
    <xsl:with-param name="content">
     <xsl:choose>
      <xsl:when test="$override-displaymode='edit'">
       <div trim="true">
        <!-- Required Attributes -->
        <!-- Select Dojo Type -->
        <xsl:attribute name="dojoType">
         <xsl:choose>
          <xsl:when test="$type='date'">dijit.form.DateTextBox</xsl:when>
          <xsl:when test="$type='time'">dijit.form.TimeTextBox</xsl:when>          
          <xsl:when test="$type='amount'">misys.form.CurrencyTextBox</xsl:when>
          <xsl:when test="$type='number' or $type='parity' or $type='integer' or $type='exchrate' or $type='sixdec'">dijit.form.NumberTextBox</xsl:when>
          <xsl:when test="$type='percentnumber'">misys.form.PercentNumberTextBox</xsl:when>
          <xsl:when test="$type='spreadnumber'">misys.form.SpreadTextBox</xsl:when>
          <xsl:when test="$type='file'">dijit.form.TextBox</xsl:when>
          <xsl:otherwise>dijit.form.ValidationTextBox</xsl:otherwise>
         </xsl:choose>
        </xsl:attribute>
        <xsl:if test="$name != ''">
        	<xsl:attribute name="name"><xsl:value-of select="$name"/></xsl:attribute>
        </xsl:if>
        <xsl:attribute name="id"><xsl:value-of select="$id"/></xsl:attribute>
        <!-- Dojo equivalent of maxsize is maxLength -->
        <xsl:attribute name="maxLength"><xsl:value-of select="$maxsize"/></xsl:attribute>
        <xsl:if test="$type='number' or $type='integer'">
         <xsl:attribute name="constraints">{min:0}</xsl:attribute>
        </xsl:if>
        <xsl:if test="$type='parity' or $type='integer'">
         <xsl:attribute name="constraints">{places:0}</xsl:attribute>
        </xsl:if>
        <xsl:if test="$type='sixdec'">
         <xsl:attribute name="constraints">{places:'0,6', pattern:'#0.#####',min:0}</xsl:attribute>
        </xsl:if>
        <xsl:if test="$type='exchrate'">
         <xsl:attribute name="constraints">{places:'0,8', pattern:'#0.#####'}</xsl:attribute>
        </xsl:if>
        <xsl:if test="$type='percentnumber'">
         <xsl:attribute name="constraints">{places:'0,8', pattern:'#0.#####'}</xsl:attribute>
        </xsl:if>        
        <xsl:if test="$type='spreadnumber'">
         <xsl:attribute name="constraints">{places:'0,6', pattern:'#0.#####'}</xsl:attribute>
        </xsl:if>
        <xsl:if test="$type='date'">
         <xsl:attribute name="constraints">{datePattern:'<xsl:value-of select="localization:getGTPString($language, 'DATE_FORMAT')"/>'}</xsl:attribute>
        </xsl:if>
        <xsl:if test="$title != ''">
        	<xsl:attribute name="title"><xsl:value-of select="$title"/></xsl:attribute>
        </xsl:if>
                
        <!-- Set style classes -->
        <xsl:attribute name="class">
         <xsl:value-of select="$fieldsize"/>
         <xsl:if test="$type!='password' and $swift-validate='Y'"> swift</xsl:if>
         <xsl:if test="$type='file'"> file</xsl:if>
         <!-- onfocusError popup is not being displayed for password field because of the below class added. -->
         <!-- <xsl:if test="$type='password'"> nofocusonerror</xsl:if> -->
         <xsl:if test="$appendClass != ''"><xsl:text> </xsl:text><xsl:value-of select="$appendClass"/></xsl:if>
        </xsl:attribute>
        
        <!-- Optional Attributes -->
        <xsl:if test="$type!='password' and (string-length(normalize-space($value)) > 0)">
         <xsl:attribute name="value"><xsl:value-of select="$value"/></xsl:attribute>
         <!-- Dates need to have the displayedValue set -->
         <xsl:if test="$type='date' or $type='amount'">
          <xsl:attribute name="displayedValue"><xsl:value-of select="$value"/></xsl:attribute>
         </xsl:if>
         <xsl:if test="$type='number' or $type='integer'">
         <xsl:choose>
          <xsl:when test="$override-number-constraint!=''">
           <xsl:attribute name="constraints"><xsl:value-of select="$override-number-constraint"></xsl:value-of></xsl:attribute>
          </xsl:when>
          <xsl:otherwise>
           <xsl:attribute name="constraints">{min:0}</xsl:attribute> 
          </xsl:otherwise>
         </xsl:choose>
         </xsl:if>
         <xsl:if test="$type='amount'">
         	<xsl:choose>
         	<xsl:when test="$currency-value!=''"><xsl:attribute name="constraints">{min:0, currency:'<xsl:value-of select="$currency-value"></xsl:value-of>'}</xsl:attribute></xsl:when>
         	<xsl:otherwise><xsl:attribute name="constraints">{min:0}</xsl:attribute></xsl:otherwise>
         	</xsl:choose>
        </xsl:if>
         
        </xsl:if>
        <xsl:if test="$disabled='Y'">
         <xsl:attribute name="disabled">true</xsl:attribute>
        </xsl:if>
        <xsl:if test="$required='Y'">
         <xsl:attribute name="required">true</xsl:attribute>
        </xsl:if>
        <xsl:if test="$readonly='Y'">
         <xsl:attribute name="readOnly">true</xsl:attribute>
        </xsl:if>
        <xsl:if test="$uppercase='Y'">
         <xsl:attribute name="uppercase">true</xsl:attribute>
        </xsl:if>
        
        <!-- Sometimes we have to set the type attribute -->
        <xsl:choose>
         <xsl:when test="$type='password'"><xsl:attribute name="type">password</xsl:attribute></xsl:when>
         <xsl:when test="$type='file'"><xsl:attribute name="type">file</xsl:attribute></xsl:when>
        </xsl:choose>
        
        <!-- override contraints -->
        <xsl:if test="$override-constraints != ''">
         <xsl:attribute name="constraints"><xsl:value-of select="$override-constraints" /></xsl:attribute>
        </xsl:if>
        
        <!-- override contraints -->
        <xsl:if test="$regular-expression != ''">
         <xsl:attribute name="regExp"><xsl:value-of select="$regular-expression" /></xsl:attribute>
        </xsl:if>
       </div> 
       <xsl:copy-of select="$content-after"/>
      </xsl:when>
      <xsl:otherwise>
       <xsl:if test="$value!=''">
    	<div>
	      <xsl:choose>
        	<xsl:when test="$highlight='Y'">
        		<xsl:attribute name="class">contentAmendView highlight</xsl:attribute>
        	</xsl:when>
        	<xsl:otherwise>
        		<xsl:attribute name="class">content</xsl:attribute>
        	</xsl:otherwise>
	      </xsl:choose>
         <xsl:choose>
  		  <xsl:when test="$type='number' or $type='integer' ">
           <xsl:value-of select="format-number($value, '0')"/><xsl:copy-of select="$content-after"/>
          </xsl:when>
  		  <xsl:when test="$type='percentnumber'">
           <xsl:value-of select="format-number($value * 100, '#.########')"/><xsl:copy-of select="$content-after"/>
          </xsl:when>
          <xsl:when test="$type='spreadnumber'">
           <xsl:value-of select="format-number($value * 10000, '#.######')"/><xsl:copy-of select="$content-after"/>
          </xsl:when>
          <xsl:when test="$type='reference' and count(avail_main_banks/bank/entity/customer_reference[reference=$value]) >= 1">
           <xsl:value-of select="//*/avail_main_banks/bank/entity/customer_reference[reference=$value]/description"/><xsl:copy-of select="$content-after"/>
          </xsl:when>
          <xsl:when test="$type='reference' and count(avail_main_banks/bank/entity/customer_reference[reference=$value]) = 0">
           <xsl:value-of select="//*/avail_main_banks/bank/customer_reference[reference=$value]/description"/><xsl:copy-of select="$content-after"/>
          </xsl:when>
          <xsl:when test="$override-value = 'Y' and $custom-value != ''">
          	<xsl:value-of select="$custom-value"/>
          </xsl:when>
          <xsl:otherwise>
           <xsl:value-of select="$value"/><xsl:copy-of select="$content-after"/>
          </xsl:otherwise>
         </xsl:choose>
        </div>
       </xsl:if>
      </xsl:otherwise>
     </xsl:choose>

     <!--
      Append a button, if we have to
      -->
     <xsl:if test="$override-displaymode='edit' and $button-type!=''">
      <xsl:call-template name="get-button">
       <xsl:with-param name="button-type" select="$button-type"/>
       <xsl:with-param name="label">XSL_ALT_BENEFICIARY</xsl:with-param>
       <xsl:with-param name="id" select="$id"/>
       <xsl:with-param name="override-product-code" select="$override-product-code"/>
       <xsl:with-param name="override-sub-product-code" select="$override-sub-product-code"/>
       <xsl:with-param name="prefix" select="$prefix"/>
       <xsl:with-param name="keep-entity-product-button" select="$keep-entity-product-button"/>
       <xsl:with-param name="call-back-customer-field-post-name" select="$call-back-customer-field-post-name"/>
       <xsl:with-param name="override_company_abbv_name" select="$override_company_abbv_name" />
       <xsl:with-param name="override-displaymode" select="$override-displaymode"/>
       <xsl:with-param name="swift" select="$swift"></xsl:with-param>
	   <xsl:with-param name="codevalue-product-code" select="$codevalue-product-code"/>
       <xsl:with-param name="codevalue-sub-product-code" select="$codevalue-sub-product-code"/>
       <xsl:with-param name="override-applicant-reference" select="$override-applicant-reference"/>
       <xsl:with-param name="alert-type" select="$value"/>
       <xsl:with-param name="companyId" select="$companyId"/>
      </xsl:call-template>
     </xsl:if>

	 <!-- Append the Date format if it is a date, set a empty localization value to disable it -->
     <xsl:if test="$type='date' and (($override-displaymode='view' and $value!='') or $override-displaymode='edit')">
       <span class="dateFormatLabel"><xsl:value-of select="localization:getGTPString($language, 'DATE_FORMAT_LABEL')"/></span>
     </xsl:if>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
   <!-- Customization End -->
   
  <xsl:template name="user-account-field-Custom">
   <xsl:param name="name"/>

   <xsl:param name="id" select="$name"/>
   <xsl:param name="label"/>
   <xsl:param name="appendClass"/>
   <xsl:param name="disabled">N</xsl:param>
   <xsl:param name="required">N</xsl:param>
   <xsl:param name="readonly">Y</xsl:param>
   <xsl:param name="size">34</xsl:param>
   <xsl:param name="maxsize">34</xsl:param>
   <xsl:param name="fieldsize">medium</xsl:param>
   <xsl:param name="content-after"/>
   <xsl:param name="override-name" select="concat($name,'_act_name')"/>
   <xsl:param name="override-id" select="concat($name,'_act_name')"/>
   <xsl:param name="override-name-trade" select="concat($name,'_act_no')"/>
   <xsl:param name="override-id-trade" select="concat($name,'_act_no')"/>
   <xsl:param name="override-displaymode" select="$displaymode"/>
   <xsl:param name="value" select="//*[name()=$override-name]"/>
   <xsl:param name="value-trade" select="//*[name()=$override-name-trade]"/>
   <xsl:param name="hide-required-status">N</xsl:param>
   <xsl:param name="show-product-types">Y</xsl:param>
   <xsl:param name="product-types-required">N</xsl:param>
   <xsl:param name="internal-external-accts">none</xsl:param>
   <xsl:param name="show-clear-button"><xsl:choose>
    		<xsl:when test="$required='Y'">N</xsl:when>
    		<xsl:otherwise>Y</xsl:otherwise>
    	</xsl:choose>
    </xsl:param>
   <xsl:param name="trade_internal_account">N</xsl:param>
   <xsl:param name="excluded-value-field"/> <!-- the account to exclude in the list (e.g. for IAFT, debit and credit accounts must be different)-->
   <xsl:param name="entity-field"/> <!-- the name of the Entity field in the page if any -->
   <xsl:param name="dr-cr"/> <!-- either a debit or a credit account -->

   <xsl:param name="product_types"/><!-- the list of enabled products (comma seperated) for the searchable accounts -->
   <xsl:param name="product_types-as-js">N</xsl:param><!-- simply renders what we pass in the product_types list without quotes, so we can use a function or variable instead of a fixed list -->
   <xsl:param name="parameter"/>
   <xsl:param name="ccy-code-fields"/><!-- the list of currency fields (comma seperated) for the searchable accounts -->
   <xsl:param name="account_types"/><!-- the list of account types (comma separated) for the searchable accounts -->
   <xsl:param name="excluded-acct-type"/><!-- Accounts to exclude in the list (e.g DDA Account in Account Summary) -->
   <xsl:param name="isMultiBankParam">N</xsl:param><!-- To check whether the user is a MultiBank user -->
   
   <xsl:call-template name="row-wrapper">
   	<xsl:with-param name="id" select="$override-id"/>
    <xsl:with-param name="label" select="$label"/>
   	<xsl:with-param name="appendClass" select="$appendClass"/>
    <xsl:with-param name="required">
    	<xsl:choose>
    		<xsl:when test="$hide-required-status='Y'">N</xsl:when>
    		<xsl:otherwise><xsl:value-of select="$required"/></xsl:otherwise>
    	</xsl:choose>
    </xsl:with-param>
    <xsl:with-param name="override-displaymode" select="$override-displaymode"/>
    <xsl:with-param name="content">
     <xsl:choose>
      <xsl:when test="$override-displaymode='edit'">
       <div trim="true" dojoType="dijit.form.ValidationTextBox">
        <xsl:attribute name="name">
        	<xsl:choose>
        		<xsl:when test="$trade_internal_account = 'Y'">
        			<xsl:value-of select="$override-name-trade"/>
        		</xsl:when>
        		<xsl:otherwise>
        			 <xsl:value-of select="$override-name"/>
        		</xsl:otherwise>
        	</xsl:choose>
        </xsl:attribute>
        <xsl:attribute name="id">
             <xsl:choose>
        		<xsl:when test="$trade_internal_account = 'Y'">
        			<xsl:value-of select="$override-id-trade"/>
        		</xsl:when>
        		<xsl:otherwise>
        			 <xsl:value-of select="$override-id"/>
        		</xsl:otherwise>
        	</xsl:choose>
        </xsl:attribute>
        <!-- Dojo equivalent of maxsize is maxLength -->
        <xsl:attribute name="maxLength"><xsl:value-of select="$maxsize"/></xsl:attribute>
        
        <!-- Set style classes -->
        <xsl:attribute name="class">
         <xsl:value-of select="$fieldsize"/>
         <xsl:if test="$appendClass != ''"><xsl:text> </xsl:text><xsl:value-of select="$appendClass"/></xsl:if>
        </xsl:attribute>
          <xsl:attribute name="value">
           <xsl:choose>
	      	<xsl:when test="$trade_internal_account = 'Y'">         
         		<xsl:value-of select="$value-trade"/>
         	</xsl:when>
           <xsl:otherwise>
         	<xsl:value-of select="$value"/>
           </xsl:otherwise>		
           </xsl:choose>
        </xsl:attribute>
        <xsl:if test="$disabled='Y'">
         <xsl:attribute name="disabled">true</xsl:attribute>
        </xsl:if>
        <xsl:if test="$required='Y'">
         <xsl:attribute name="required">true</xsl:attribute>
        </xsl:if>
        <xsl:if test="$readonly='Y'">
         <xsl:attribute name="readOnly">true</xsl:attribute>
        </xsl:if>
       </div>
	   <xsl:call-template name="button-wrapper">
	      <xsl:with-param name="label">XSL_ALT_ACCOUNT</xsl:with-param>
	      <xsl:with-param name="show-image">Y</xsl:with-param>
	      <xsl:with-param name="name">
	      	<xsl:choose>
	      		<xsl:when test="$trade_internal_account = 'Y'">
	      			<xsl:value-of select="$name"/>_act_no</xsl:when>
	      		<xsl:otherwise>
	      			<xsl:value-of select="$name"/>_act_name</xsl:otherwise>
	      	</xsl:choose>
	      </xsl:with-param>
	      <xsl:with-param name="show-border">N</xsl:with-param>
	      <xsl:with-param name="onclick">
			  <xsl:variable name="listProductTypes">
			  	  <xsl:choose>
			  	  <xsl:when test="$product_types-as-js='Y'"><xsl:value-of select="$product_types"/></xsl:when>
			  	  <xsl:otherwise>'<xsl:value-of select="$product_types"/>'</xsl:otherwise>
			  	  </xsl:choose>
			  </xsl:variable>
	      <xsl:choose>
	      <xsl:when test="$product_types = 'FT:MF' or $product_types = 'TD:CSTD'">
			    misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '','<xsl:value-of select="$name"/>_reference', '','','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>',dijit.byId('cust_ref_id').get('value'), '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:when test="$product_types = 'FX:SPOT' or $product_types = 'FT:TRINT' or $product_types = 'FT:TRTPT'">
	      		misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no', '', '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>','ownerType:<xsl:value-of select="$internal-external-accts"/>', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','<xsl:value-of select="$account_types"/>','<xsl:value-of select="$excluded-acct-type"/>');return false;
	      </xsl:when>
	      <xsl:when test="$parameter !=''">
			    misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '','<xsl:value-of select="$name"/>_reference', '','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>',dijit.byId('<xsl:value-of select="$parameter"/>').get('value'), '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:when test="$internal-external-accts !='none'">
			 	misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>','ownerType:<xsl:value-of select="$internal-external-accts"/>', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:when test="$isMultiBankParam = 'Y'">
			 	misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '', 'customer_associated_bank','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>','ownerType:<xsl:value-of select="$internal-external-accts"/>', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:otherwise>
			    misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no', '<xsl:value-of select="$name"/>_act_id', '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>', '', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:otherwise>
	      </xsl:choose>
	      </xsl:with-param>

	      <xsl:with-param name="id"><xsl:if test="$id!=''"><xsl:value-of select="$id"/>_img</xsl:if></xsl:with-param>
	      <xsl:with-param name="non-dijit-button">N</xsl:with-param>
	   </xsl:call-template>   
	   	  <xsl:if test="$show-clear-button ='Y'">
			<xsl:call-template name="button-wrapper">
		      <xsl:with-param name="id">clear_img1</xsl:with-param>
		      <xsl:with-param name="label">XSL_ALT_CLEAR</xsl:with-param>
		      <xsl:with-param name="show-image">Y</xsl:with-param>
		      <xsl:with-param name="show-border">N</xsl:with-param>
		      <xsl:with-param name="img-src"><xsl:value-of select="$contextPath"/>/content/images/cleanUp.png</xsl:with-param>
		      <xsl:with-param name="img-height">16</xsl:with-param>
		      <xsl:with-param name="img-width">13</xsl:with-param>
		      <xsl:with-param name="onclick">dijit.byId('<xsl:value-of select="$override-id"/>').set("value", '');dijit.byId('<xsl:value-of select="$name"/>_act_cur_code').set("value", '');dijit.byId('<xsl:value-of select="$name"/>_act_no').set("value", '');dijit.byId('<xsl:value-of select="$name"/>_act_pab').set("value", '');dijit.byId('<xsl:value-of select="$name"/>_act_description').set("value", '');</xsl:with-param>
		   </xsl:call-template>
          </xsl:if> 
		
      	<xsl:copy-of select="$content-after"/>
      </xsl:when>
      <xsl:otherwise>
       <xsl:choose>
            <xsl:when test="$trade_internal_account = 'Y'">
       			<xsl:if test="$value-trade!=''">
       			 <div class="content">
           			<xsl:value-of select="$value-trade"/><xsl:copy-of select="$content-after"/>
        		</div>
	    		<xsl:call-template name="hidden-field">
		     		<xsl:with-param name="name"><xsl:value-of select="$name"/>_act_no</xsl:with-param>
		    	 	<xsl:with-param name="prefix"><xsl:value-of select="$name"/></xsl:with-param>
	    		</xsl:call-template>
       			</xsl:if>
       		</xsl:when>
       		<xsl:otherwise>
       <xsl:if test="$value!=''">
        <div class="content">
           <xsl:value-of select="$value"/><xsl:copy-of select="$content-after"/>
        </div>
	    <xsl:call-template name="hidden-field">
		     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_name</xsl:with-param>
		     <xsl:with-param name="prefix"><xsl:value-of select="$name"/></xsl:with-param>
	    </xsl:call-template>
       </xsl:if>
       </xsl:otherwise>
      </xsl:choose>
     </xsl:otherwise>
    </xsl:choose>

     <xsl:if test="$show-product-types='Y'">
	      <xsl:call-template name="select-field">
	      	   <xsl:with-param name="label">XSL_PRODUCT_TYPE</xsl:with-param>
		       <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_product_types</xsl:with-param>
		       <xsl:with-param name="fieldsize">medium</xsl:with-param>
		       <xsl:with-param name="required"><xsl:value-of select="$product-types-required"/></xsl:with-param>
		       <xsl:with-param name="options"/>
	      </xsl:call-template>
     </xsl:if>
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_cur_code</xsl:with-param>
     </xsl:call-template>
     
     
     <!-- new two hidden field
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name">credit_act_description</xsl:with-param>
     </xsl:call-template>   
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name">placement_act_description</xsl:with-param>
     </xsl:call-template>
     
      -->
     <!-- END -->
     
     
     
     
     <xsl:if test="$trade_internal_account != 'Y'">    
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_no</xsl:with-param>
     </xsl:call-template>
     </xsl:if>
     <xsl:if test="$trade_internal_account = 'Y'">      
     	<xsl:call-template name="hidden-field">
	    	 <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_name</xsl:with-param>
    	 </xsl:call-template>
     </xsl:if>
      <!-- Edit Here - comment the below section so it didn't confilct the with description field taht we added in the main screen file to display description details -->
    <!--  <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_description</xsl:with-param>
     </xsl:call-template> -->
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_pab</xsl:with-param>
     </xsl:call-template>
  	</xsl:with-param>
	</xsl:call-template>
   </xsl:template>

  <!--
   Creates a user account field ie. a field for the account with a search popup and hidden fields to store account values and parameters.
   -->
  <xsl:template name="user-account-field-CIB">
   <xsl:param name="name"/>

   <xsl:param name="id" select="$name"/>
   <xsl:param name="label"/>
   <xsl:param name="appendClass"/>
   <xsl:param name="disabled">N</xsl:param>
   <xsl:param name="required">N</xsl:param>
   <xsl:param name="readonly">Y</xsl:param>
   <xsl:param name="size">34</xsl:param>
   <xsl:param name="maxsize">34</xsl:param>
   <xsl:param name="fieldsize">medium</xsl:param>
   <xsl:param name="content-after"/>
   <xsl:param name="override-name" select="concat($name,'_act_name')"/>
   <xsl:param name="override-id" select="concat($name,'_act_name')"/>
   <xsl:param name="override-name-trade" select="concat($name,'_act_no')"/>
   <xsl:param name="override-id-trade" select="concat($name,'_act_no')"/>
   <xsl:param name="override-displaymode" select="$displaymode"/>
   <xsl:param name="value" select="//*[name()=$override-name]"/>
   <xsl:param name="value-trade" select="//*[name()=$override-name-trade]"/>
   <xsl:param name="hide-required-status">N</xsl:param>
   <xsl:param name="show-product-types">Y</xsl:param>
   <xsl:param name="product-types-required">N</xsl:param>
   <xsl:param name="internal-external-accts">none</xsl:param>
   <xsl:param name="show-clear-button"><xsl:choose>
    		<xsl:when test="$required='Y'">N</xsl:when>
    		<xsl:otherwise>Y</xsl:otherwise>
    	</xsl:choose>
    </xsl:param>
   <xsl:param name="trade_internal_account">N</xsl:param>
   <xsl:param name="excluded-value-field"/> <!-- the account to exclude in the list (e.g. for IAFT, debit and credit accounts must be different)-->
   <xsl:param name="entity-field"/> <!-- the name of the Entity field in the page if any -->
   <xsl:param name="dr-cr"/> <!-- either a debit or a credit account -->

   <xsl:param name="product_types"/><!-- the list of enabled products (comma seperated) for the searchable accounts -->
   <xsl:param name="product_types-as-js">N</xsl:param><!-- simply renders what we pass in the product_types list without quotes, so we can use a function or variable instead of a fixed list -->
   <xsl:param name="parameter"/>
   <xsl:param name="ccy-code-fields"/><!-- the list of currency fields (comma seperated) for the searchable accounts -->
   <xsl:param name="account_types"/><!-- the list of account types (comma separated) for the searchable accounts -->
   <xsl:param name="excluded-acct-type"/><!-- Accounts to exclude in the list (e.g DDA Account in Account Summary) -->
   <xsl:param name="isMultiBankParam">N</xsl:param><!-- To check whether the user is a MultiBank user -->
   
   <xsl:call-template name="row-wrapper">
   	<xsl:with-param name="id" select="$override-id"/>
    <xsl:with-param name="label" select="$label"/>
   	<xsl:with-param name="appendClass" select="$appendClass"/>
    <xsl:with-param name="required">
    	<xsl:choose>
    		<xsl:when test="$hide-required-status='Y'">N</xsl:when>
    		<xsl:otherwise><xsl:value-of select="$required"/></xsl:otherwise>
    	</xsl:choose>
    </xsl:with-param>
    <xsl:with-param name="override-displaymode" select="$override-displaymode"/>
    <xsl:with-param name="content">
     <xsl:choose>
      <xsl:when test="$override-displaymode='edit'">
       <div trim="true" dojoType="dijit.form.ValidationTextBox">
        <xsl:attribute name="name">
        	<xsl:choose>
        		<xsl:when test="$trade_internal_account = 'Y'">
        			<xsl:value-of select="$override-name-trade"/>
        		</xsl:when>
        		<xsl:otherwise>
        			 <xsl:value-of select="$override-name"/>
        		</xsl:otherwise>
        	</xsl:choose>
        </xsl:attribute>
        <xsl:attribute name="id">
             <xsl:choose>
        		<xsl:when test="$trade_internal_account = 'Y'">
        			<xsl:value-of select="$override-id-trade"/>
        		</xsl:when>
        		<xsl:otherwise>
        			 <xsl:value-of select="$override-id"/>
        		</xsl:otherwise>
        	</xsl:choose>
        </xsl:attribute>
        <!-- Dojo equivalent of maxsize is maxLength -->
        <xsl:attribute name="maxLength"><xsl:value-of select="$maxsize"/></xsl:attribute>
        
        <!-- Set style classes -->
        <xsl:attribute name="class">
         <xsl:value-of select="$fieldsize"/>
         <xsl:if test="$appendClass != ''"><xsl:text> </xsl:text><xsl:value-of select="$appendClass"/></xsl:if>
        </xsl:attribute>
          <xsl:attribute name="value">
           <xsl:choose>
	      	<xsl:when test="$trade_internal_account = 'Y'">         
         		<xsl:value-of select="$value-trade"/>
         	</xsl:when>
           <xsl:otherwise>
         	<xsl:value-of select="$value"/>
           </xsl:otherwise>		
           </xsl:choose>
        </xsl:attribute>
        <xsl:if test="$disabled='Y'">
         <xsl:attribute name="disabled">true</xsl:attribute>
        </xsl:if>
        <xsl:if test="$required='Y'">
         <xsl:attribute name="required">true</xsl:attribute>
        </xsl:if>
        <xsl:if test="$readonly='Y'">
         <xsl:attribute name="readOnly">true</xsl:attribute>
        </xsl:if>
       </div>
	   <xsl:call-template name="button-wrapper">
	      <xsl:with-param name="label">XSL_ALT_ACCOUNT</xsl:with-param>
	      <xsl:with-param name="show-image">Y</xsl:with-param>
	      <xsl:with-param name="name">
	      	<xsl:choose>
	      		<xsl:when test="$trade_internal_account = 'Y'">
	      			<xsl:value-of select="$name"/>_act_no</xsl:when>
	      		<xsl:otherwise>
	      			<xsl:value-of select="$name"/>_act_name</xsl:otherwise>
	      	</xsl:choose>
	      </xsl:with-param>
	      <xsl:with-param name="show-border">N</xsl:with-param>
	      <xsl:with-param name="onclick">
			  <xsl:variable name="listProductTypes">
			  	  <xsl:choose>
			  	  <xsl:when test="$product_types-as-js='Y'"><xsl:value-of select="$product_types"/></xsl:when>
			  	  <xsl:otherwise>'<xsl:value-of select="$product_types"/>'</xsl:otherwise>
			  	  </xsl:choose>
			  </xsl:variable>
	      <xsl:choose>
	       <xsl:when test="$product_types = 'FT:MF' or $product_types = 'TD:CSTD'">
			    misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '','<xsl:value-of select="$name"/>_reference', '','','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>',dijit.byId('cust_ref_id').get('value'), '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:when test="$product_types = 'FX:SPOT' or $product_types = 'FT:TRINT' or $product_types = 'FT:TRTPT'">
	      		misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no', '', '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '','<xsl:value-of select="$name"/>_act_nickname','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>','ownerType:<xsl:value-of select="$internal-external-accts"/>', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','<xsl:value-of select="$account_types"/>','<xsl:value-of select="$excluded-acct-type"/>');return false;
	      </xsl:when>
	      <xsl:when test="$parameter !=''">
			    misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '','<xsl:value-of select="$name"/>_reference', '','<xsl:value-of select="$name"/>_act_nickname','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>',dijit.byId('<xsl:value-of select="$parameter"/>').get('value'), '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:when test="$internal-external-accts !='none'">
			 	misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '','<xsl:value-of select="$name"/>_act_nickname','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>','ownerType:<xsl:value-of select="$internal-external-accts"/>', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:when test="$isMultiBankParam = 'Y'">
			 	misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no','<xsl:value-of select="$name"/>_act_id',  '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '', 'customer_associated_bank','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>','ownerType:<xsl:value-of select="$internal-external-accts"/>', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:when>
	      <xsl:otherwise>
			    misys.showSearchUserAccountsDialog('useraccount', "['<xsl:value-of select="$name"/>_act_name', '<xsl:value-of select="$name"/>_act_no', '<xsl:value-of select="$name"/>_act_id', '<xsl:value-of select="$name"/>_act_cur_code', '<xsl:value-of select="$name"/>_act_description','<xsl:value-of select="$name"/>_act_pab','<xsl:value-of select="$name"/>_act_product_types', '', '', '<xsl:value-of select="$name"/>_reference', '','<xsl:value-of select="$name"/>_act_nickname','AccountBalance']", '<xsl:value-of select="$excluded-value-field"/>', '<xsl:value-of select="$entity-field"/>', '<xsl:value-of select="$dr-cr"/>', <xsl:value-of select="$listProductTypes"/>, 'width:750px;height:400px;', '<xsl:value-of select="localization:getGTPString($language, 'TABLE_SUMMARY_ACCOUNTS_LIST')"/>', '', '', '', '', '','<xsl:value-of select="$ccy-code-fields"/>','');return false;
	      </xsl:otherwise>
	      </xsl:choose>
	      </xsl:with-param>

	      <xsl:with-param name="id"><xsl:if test="$id!=''"><xsl:value-of select="$id"/>_img</xsl:if></xsl:with-param>
	      <xsl:with-param name="non-dijit-button">N</xsl:with-param>
	   </xsl:call-template>   
	   	  <xsl:if test="$show-clear-button ='Y'">
			<xsl:call-template name="button-wrapper">
		      <xsl:with-param name="id">clear_img1</xsl:with-param>
		      <xsl:with-param name="label">XSL_ALT_CLEAR</xsl:with-param>
		      <xsl:with-param name="show-image">Y</xsl:with-param>
		      <xsl:with-param name="show-border">N</xsl:with-param>
		      <xsl:with-param name="img-src"><xsl:value-of select="$contextPath"/>/content/images/cleanUp.png</xsl:with-param>
		      <xsl:with-param name="img-height">16</xsl:with-param>
		      <xsl:with-param name="img-width">13</xsl:with-param>
		      <xsl:with-param name="onclick">
					if(dijit.byId('<xsl:value-of select="$override-id"/>') &amp;&amp; dijit.byId('<xsl:value-of select="$override-id"/>').get("value") != ''){
						dijit.byId('<xsl:value-of select="$override-id"/>').set("value", '');
					}
					if(dijit.byId('<xsl:value-of select="$name"/>_act_cur_code') &amp;&amp; dijit.byId('<xsl:value-of select="$name"/>_act_cur_code').get("value") != ''){
						dijit.byId('<xsl:value-of select="$name"/>_act_cur_code').set("value", '');
					}
					if(dijit.byId('<xsl:value-of select="$name"/>_act_no') &amp;&amp; dijit.byId('<xsl:value-of select="$name"/>_act_no').get("value") != ''){
						dijit.byId('<xsl:value-of select="$name"/>_act_no').set("value", '');
					}
					if(dijit.byId('<xsl:value-of select="$name"/>_act_pab') &amp;&amp; dijit.byId('<xsl:value-of select="$name"/>_act_pab').get("value") != ''){
						dijit.byId('<xsl:value-of select="$name"/>_act_pab').set("value", '');
					}
					if(dijit.byId('<xsl:value-of select="$name"/>_act_description') &amp;&amp; dijit.byId('<xsl:value-of select="$name"/>_act_description').get("value") != ''){
						dijit.byId('<xsl:value-of select="$name"/>_act_description').set("value", '');
					}
			</xsl:with-param>
		   </xsl:call-template>
          </xsl:if> 
		
      	<xsl:copy-of select="$content-after"/>
      </xsl:when>
      <xsl:otherwise>
       <xsl:choose>
            <xsl:when test="$trade_internal_account = 'Y'">
       			<xsl:if test="$value-trade!=''">
       			 <div class="content">
           			<xsl:value-of select="$value-trade"/><xsl:copy-of select="$content-after"/>
        		</div>
	    		<xsl:call-template name="hidden-field">
		     		<xsl:with-param name="name"><xsl:value-of select="$name"/>_act_no</xsl:with-param>
		    	 	<xsl:with-param name="prefix"><xsl:value-of select="$name"/></xsl:with-param>
	    		</xsl:call-template>
       			</xsl:if>
       		</xsl:when>
       		<xsl:otherwise>
       <xsl:if test="$value!=''">
        <div class="content">
           <xsl:value-of select="$value"/><xsl:copy-of select="$content-after"/>
        </div>
	    <xsl:call-template name="hidden-field">
		     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_name</xsl:with-param>
		     <xsl:with-param name="prefix"><xsl:value-of select="$name"/></xsl:with-param>
	    </xsl:call-template>
       </xsl:if>
       </xsl:otherwise>
      </xsl:choose>
     </xsl:otherwise>
    </xsl:choose>

     <xsl:if test="$show-product-types='Y'">
	      <xsl:call-template name="select-field">
	      	   <xsl:with-param name="label">XSL_PRODUCT_TYPE</xsl:with-param>
		       <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_product_types</xsl:with-param>
		       <xsl:with-param name="fieldsize">medium</xsl:with-param>
		       <xsl:with-param name="required"><xsl:value-of select="$product-types-required"/></xsl:with-param>
		       <xsl:with-param name="options"/>
	      </xsl:call-template>
     </xsl:if>
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_cur_code</xsl:with-param>
     </xsl:call-template>
     <xsl:if test="$trade_internal_account != 'Y'">    
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_no</xsl:with-param>
     </xsl:call-template>
     </xsl:if>
     <xsl:if test="$trade_internal_account = 'Y'">      
     	<xsl:call-template name="hidden-field">
	    	 <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_name</xsl:with-param>
    	 </xsl:call-template>
     </xsl:if>
    <!--  <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_description</xsl:with-param>
     </xsl:call-template> -->
     <xsl:call-template name="hidden-field">
	     <xsl:with-param name="name"><xsl:value-of select="$name"/>_act_pab</xsl:with-param>
     </xsl:call-template>
  	</xsl:with-param>
	</xsl:call-template>
   </xsl:template>
   
   
     <xsl:template name="textarea-field">
   <!-- Required Parameters -->
   <xsl:param name="name"/>
   
   <!-- Optional -->
   <xsl:param name="label"/>
   <xsl:param name="id" select="$name"/>
   <xsl:param name="messageValue" select="//*[name()=$name]" />
   <xsl:param name="rows">15</xsl:param>
   <xsl:param name="cols">65</xsl:param>
   <xsl:param name="maxlines">300</xsl:param>
   <xsl:param name="maxlength"/>
   <xsl:param name="disabled">N</xsl:param>
   <xsl:param name="required">N</xsl:param>
   <xsl:param name="readonly">N</xsl:param>
   <xsl:param name="class"/>
   <xsl:param name="view-style"/>
   <xsl:param name="swift-validate">Y</xsl:param>
   <xsl:param name="override-displaymode" select="$displaymode"/>
   <xsl:param name="button-type">phrase</xsl:param> <!-- Whether to add a popup search icon. -->
   <xsl:param name="button-type-ext-view"></xsl:param> 
   <xsl:param name="phrase-params">{}</xsl:param>	
   <xsl:param name="word-wrap"/>
   <xsl:param name="override-value"/>
   
   <!-- HTML -->
   <xsl:choose>
    <xsl:when test="$override-displaymode='edit'">
     <div style="display:none">&nbsp;</div>
     <xsl:if test="$label">
      <div class="label">
      	<!-- Add * in Lable if required param is 'Y' Customized By Qamar-->
         <xsl:if test="$required = 'Y'">
          <span class="required-field-symbol"><xsl:value-of select="localization:getGTPString($language, 'REQUIRED_PREFIX')"/></span>
         </xsl:if>
      	<!-- Add * in Lable if required param is 'Y' Customized By Qamar-->
       <xsl:choose>
	 			<xsl:when test="$rundata!='' ">
	 				<xsl:value-of select="localization:getGTPString($rundata,$language, $label)"/>
	 			</xsl:when>
		   		<xsl:otherwise>
		   			<xsl:value-of select="localization:getGTPString($language, $label)"/>
		   		</xsl:otherwise>
		  	</xsl:choose>
      </div>
     </xsl:if>

     <textarea dojoType="misys.form.SimpleTextarea">
      <xsl:attribute name="class">
      	<xsl:if test="$class != ''"><xsl:value-of select="$class"/></xsl:if>
      	<xsl:if test="$swift-validate='Y'"> swift</xsl:if>
      </xsl:attribute>
      
      <!-- Required Attributes -->
      <xsl:if test="$name != ''">
      	<xsl:attribute name="name"><xsl:value-of select="$name"/></xsl:attribute>
      </xsl:if>
      <xsl:attribute name="id"><xsl:value-of select="$id"/></xsl:attribute>
      <xsl:attribute name="rows"><xsl:value-of select="$rows"/></xsl:attribute>
      <xsl:attribute name="cols"><xsl:value-of select="$cols"/></xsl:attribute>
      <xsl:attribute name="maxSize"><xsl:value-of select="$maxlines"/></xsl:attribute>
      <xsl:attribute name="maxlength"><xsl:value-of select="$maxlength"/></xsl:attribute> 
      <xsl:if test="$disabled='Y'">
       <xsl:attribute name="disabled">true</xsl:attribute>
      </xsl:if>
      <xsl:if test="$required='Y'">
       <xsl:attribute name="required">true</xsl:attribute>
      </xsl:if>
      <xsl:if test="$readonly='Y'">
       <xsl:attribute name="readonly">true</xsl:attribute>
      </xsl:if>       
      <!-- Field value -->
      <xsl:value-of select="$messageValue"/>
     </textarea>
     <xsl:if test="$button-type!=''">
      <div class="textarea-button"> 
       <xsl:call-template name="get-button">
        <xsl:with-param name="button-type" select="$button-type"/>
        <xsl:with-param name="id" select="$id"/>
        <xsl:with-param name="phrase-params" select="$phrase-params" />
       </xsl:call-template>
      </div>
     </xsl:if> 
     <xsl:if test="$button-type-ext-view!=''">
      <div class="textarea-button"> 
       <xsl:call-template name="get-button">
        <xsl:with-param name="button-type" select="$button-type-ext-view"/>
        <xsl:with-param name="id" select="$id"/>
        <xsl:with-param name="messageValue" select="$messageValue"/>
        <xsl:with-param name="widget-name" select="$name"/>
       </xsl:call-template>
      </div>
     </xsl:if>     
    </xsl:when>
    <xsl:otherwise>
    	<xsl:variable name="message-value">     
	      <xsl:choose>
		      <xsl:when test="$override-value !=''">
		      	<xsl:value-of select="$override-value"/>
		      </xsl:when>
		      <xsl:otherwise>
		      	<xsl:value-of select="$messageValue"/>
		      </xsl:otherwise>
	      </xsl:choose>
		</xsl:variable>
		     
     <xsl:if test="$message-value!=''">
      <xsl:if test="$label">
       <div class="label">
       <xsl:choose>
 			<xsl:when test="$rundata!='' ">
 				<xsl:value-of select="localization:getGTPString($rundata,$language, $label)"/>
 			</xsl:when>
	   		<xsl:otherwise>
	   			<xsl:value-of select="localization:getGTPString($language, $label)"/>
	   		</xsl:otherwise>
	  	</xsl:choose>
       </div>
      </xsl:if>
      <xsl:if test="$word-wrap!='Y'">
      <div class="content textareacontent">
      	<xsl:attribute name="style">
      		<xsl:if test="$view-style != ''"><xsl:value-of select="$view-style"/></xsl:if>
      	</xsl:attribute>
		<xsl:call-template name="string_replace">
        	<xsl:with-param name="input_text" select="$message-value"/>
        </xsl:call-template>
      </div>
     </xsl:if>
     <xsl:if test="$word-wrap='Y'">
 	   <div class="content textareacontent textareawordwrap">
 	   <xsl:attribute name="style">
      		<xsl:if test="$view-style != ''"><xsl:value-of select="$view-style"/></xsl:if>
      	</xsl:attribute>
              <xsl:call-template name="string_replace">
              <xsl:with-param name="input_text" select="$message-value"/>
		      </xsl:call-template>
       </div>
	</xsl:if>
	</xsl:if>
    </xsl:otherwise>
   </xsl:choose>
  </xsl:template>
  
  <xsl:template name="select-field">
   <!-- Required Parameters -->
   <xsl:param name="name"/>
   
   <!-- Optional -->
   <xsl:param name="label"/>
   <xsl:param name="id" select="$name"/>
   <xsl:param name="value" select="//*[name()=$name]" />
   <xsl:param name="disabled">N</xsl:param>
   <xsl:param name="required">N</xsl:param>
   <xsl:param name="type">filter</xsl:param> <!-- Select, Filter or Multiple -->
   <xsl:param name="size"></xsl:param>     <!-- Used for multi-select -->
   <xsl:param name="fieldsize">medium</xsl:param>
   <xsl:param name="appendClass"></xsl:param>        <!-- Add a custom class to this input -->
   <xsl:param name="options"/> <!-- Raw html, listing the <option> tags for this element -->
   <xsl:param name="store"/> <!-- if set, the store is used to feed the selectbox ; options are ignored. -->
   <xsl:param name="override-displaymode" select="$displaymode"/>
   <xsl:param name="override-label"></xsl:param>
   <xsl:param name="readonly">N</xsl:param> 
   <xsl:param name="content-after" /> 			<!--  content to be displayed after the value -->
   <xsl:param name="sort-multi-select">Y</xsl:param>
   <xsl:param name="sort-filter-select">Y</xsl:param>
   <xsl:param name="show-clear-button">N</xsl:param>
   <xsl:param name="highlight">N</xsl:param>
   <!-- HTML -->
<!--    <xsl:call-template name="localization-dblclick">
					<xsl:with-param name="xslName" select="$label" />
					<xsl:with-param name="localName" select="localization:getGTPString($rundata,$language, $label)" />
	</xsl:call-template> -->
   <xsl:call-template name="row-wrapper">
    <xsl:with-param name="id" select="$id"/>
    <xsl:with-param name="label" select="$label"/>
     <xsl:with-param name="appendClass" select="$appendClass"/>
     <xsl:with-param name="override-label" select="$override-label"/>
    <xsl:with-param name="required" select="$required='Y' and $override-displaymode='edit'"/>
    <xsl:with-param name="content">
     <xsl:choose>
      <xsl:when test="$override-displaymode='edit' and $store=''">
       <select autocomplete="true">
        <xsl:attribute name="dojoType">
         <xsl:choose>
          <xsl:when test="$type='multiple' and $sort-multi-select='Y'">misys.form.MultiSelect</xsl:when>
          <xsl:when test="$type='multiple' and $sort-multi-select='N'">dijit.form.MultiSelect</xsl:when>
          <xsl:when test="$type='filter' and $sort-filter-select='Y'">misys.form.SortedFilteringSelect</xsl:when>
          <xsl:when test="$type='filter' and $sort-filter-select='N'">dijit.form.FilteringSelect</xsl:when>
          <xsl:otherwise>dijit.form.Select</xsl:otherwise>
         </xsl:choose>
        </xsl:attribute>
        <!-- Required Attributes -->
        <xsl:if test="$name != ''">
        	<xsl:attribute name="name"><xsl:value-of select="$name"/></xsl:attribute>
        </xsl:if>
        <xsl:attribute name="id"><xsl:value-of select="$id"/></xsl:attribute>
        <xsl:attribute name="class"><xsl:value-of select="$fieldsize"/><xsl:if test="$type='multiple'"> multi-select nofocusonerror</xsl:if></xsl:attribute>
        <!-- Optional Attributes -->
        <xsl:if test="$disabled='Y'">
         <xsl:attribute name="disabled">true</xsl:attribute>
        </xsl:if>
		<xsl:if test="$readonly='Y'">
         <xsl:attribute name="readOnly">true</xsl:attribute>
        </xsl:if>
		
		<xsl:choose>
         <xsl:when test="$required='Y'">
          <xsl:attribute name="required">true</xsl:attribute>
          <xsl:attribute name="value"><xsl:value-of select="$value"/></xsl:attribute>
         </xsl:when>
         <xsl:when test="$required='N'">
          <xsl:attribute name="required">false</xsl:attribute>
          <xsl:attribute name="value"><xsl:value-of select="$value"/></xsl:attribute>
         </xsl:when>
         <xsl:otherwise>
          <xsl:if test="$value != ''">
           <xsl:attribute name="value"><xsl:value-of select="$value"/></xsl:attribute>
          </xsl:if>
         </xsl:otherwise>
        </xsl:choose>
        <xsl:if test="$type='multiple'">
         <xsl:attribute name="multiple">true</xsl:attribute>
         <xsl:attribute name="size"><xsl:value-of select="$size"/></xsl:attribute>
        </xsl:if>
        <!-- Copy <option> elements. These are passed in as raw HTML -->
        <xsl:copy-of select="$options"/>
       </select>
      </xsl:when>
      <xsl:when test="$override-displaymode='edit' and $store!=''">
       <input autocomplete="true" dojoType="dijit.form.FilteringSelect">
        <!-- Required Attributes -->
        <xsl:attribute name="name"><xsl:value-of select="$name"/></xsl:attribute>
        <xsl:attribute name="id"><xsl:value-of select="$id"/></xsl:attribute>
        <xsl:attribute name="class"><xsl:value-of select="$fieldsize"/><xsl:if test="$type='multiple'"> multi-select</xsl:if></xsl:attribute>
        <xsl:attribute name="store"><xsl:value-of select="$store"/></xsl:attribute>
        <!-- Optional Attributes -->
        <xsl:if test="$disabled='Y'">
         <xsl:attribute name="disabled">true</xsl:attribute>
        </xsl:if>
        <!--
         Note that the value must be set to null if empty, otherwise the first option
         in the list will be chosen and a required select with no value will not be correctly
         validated.
        -->
        <xsl:choose>
         <xsl:when test="$required='Y'">
          <xsl:attribute name="required">true</xsl:attribute>
          <xsl:attribute name="value"><xsl:value-of select="$value"/></xsl:attribute>
         </xsl:when>
         <xsl:otherwise>
          <xsl:attribute name="required">false</xsl:attribute>
          <xsl:attribute name="value"><xsl:value-of select="$value"/></xsl:attribute>
         </xsl:otherwise>
        </xsl:choose>
       </input>
      </xsl:when>
      <xsl:otherwise>
       <div>
        <xsl:attribute name="class">
         <xsl:choose>
          <xsl:when test="$type='multiple' and $highlight='Y'">contentAmendView highlight multiple</xsl:when>
          <xsl:when test="$type='multiple'">content multiple</xsl:when>
          <xsl:when test="$highlight='Y'">contentAmendView highlight</xsl:when>
          <xsl:otherwise>content</xsl:otherwise>
         </xsl:choose>
        </xsl:attribute>
        <xsl:choose>
        	<xsl:when test="$store!=''">
        		<xsl:copy-of select="$store"/>
        	</xsl:when>
        	<xsl:otherwise>
        		<xsl:copy-of select="$options"/>
        	</xsl:otherwise> 
        </xsl:choose>
       </div>
      </xsl:otherwise>
     </xsl:choose>
   	 <xsl:if test="$show-clear-button ='Y'">
	 	<xsl:call-template name="button-wrapper">
		   <xsl:with-param name="label">XSL_ALT_CLEAR</xsl:with-param>
		   <xsl:with-param name="show-image">Y</xsl:with-param>
		   <xsl:with-param name="show-border">N</xsl:with-param>
		   <xsl:with-param name="img-src"><xsl:value-of select="utils:getImagePath($cleanUpImage)"/></xsl:with-param>
		   <xsl:with-param name="img-height">16</xsl:with-param>
		   <xsl:with-param name="img-width">13</xsl:with-param>
		   <xsl:with-param name="onclick">dijit.byId('<xsl:value-of select="$id"/>').set("value", '')</xsl:with-param>
		   <xsl:with-param name="id"><xsl:if test="$id!=''"><xsl:value-of select="$id"/>_clear_img</xsl:if></xsl:with-param>
	 	</xsl:call-template>
   	 </xsl:if>
     <xsl:copy-of select="$content-after"/>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  
  
</xsl:stylesheet>