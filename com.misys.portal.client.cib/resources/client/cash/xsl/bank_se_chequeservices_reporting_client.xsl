<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 Secure Email (SE) Form, Bank Side.

Copyright (c) 2000-2008 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
##########################################################
-->
<xsl:stylesheet 
    version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
    xmlns:xmlRender="xalan://com.misys.portal.product.util.XMLProductRender"
    exclude-result-prefixes="localization xmlRender">

  <!-- 
   Global Parameters.
   These are used in the imported XSL, and to set global params in the JS 
  -->
  <xsl:param name="rundata"/>
  <xsl:param name="language">en</xsl:param>
  <xsl:param name="mode">DRAFT</xsl:param>
  <xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
  <xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
  <xsl:param name="product-code">SE</xsl:param> 
  <xsl:param name="main-form-name">fakeform1</xsl:param>
  <xsl:param name="newPaymentFromScratch">false</xsl:param>
  <xsl:param name="realform-action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/TradeAdminScreen</xsl:param>
 
  <!-- Global Imports. -->
  <xsl:include href="../../core/xsl/common/bank_common.xsl" /> 

 
  <xsl:output method="html" version="4.01" indent="no" encoding="UTF-8" omit-xml-declaration="yes" />
  <xsl:template match="/">
    <xsl:apply-templates select="se_tnx_record"/>
  </xsl:template>
      
    <xsl:template name="cheque-details-bank">
  		<xsl:call-template name="fieldset-wrapper">
    		<xsl:with-param name="legend">XSL_HEADER_CHEQUE_DETAILS</xsl:with-param>
    		<xsl:with-param name="content">
    			<div>    			
				  	<xsl:call-template name="input-field">
				     	<xsl:with-param name="label">ENTITY_LABEL</xsl:with-param>	
				     	<xsl:with-param name="id">cheque_entity_view</xsl:with-param>	
				     	<xsl:with-param name="disabled">Y</xsl:with-param>	
						<xsl:with-param name="fieldsize">small</xsl:with-param>
			   			<xsl:with-param name="value" select="entity" />
			   			<xsl:with-param name="override-displaymode">view</xsl:with-param>
					</xsl:call-template>	
				    			   
			    	<xsl:call-template name="input-field">
				     	<xsl:with-param name="label">XSL_SE_ACT_NO_LABEL</xsl:with-param>			
					    <xsl:with-param name="name">applicant</xsl:with-param>
					    <xsl:with-param name="entity-field">entity</xsl:with-param>
					    <xsl:with-param name="dr-cr">debit</xsl:with-param>
					    <xsl:with-param name="show-product-types">N</xsl:with-param>
					   <xsl:with-param name="product_types">SE:<xsl:value-of select="sub_product_code"/></xsl:with-param> 
					   <xsl:with-param name="required">Y</xsl:with-param>				
					   <xsl:with-param name="value"><xsl:value-of select="applicant_act_name"/></xsl:with-param>
					   <xsl:with-param name="override-displaymode">view</xsl:with-param>	   
			    	</xsl:call-template>	
			    	<xsl:choose>
			    	<xsl:when test="sub_product_code[.='COCQS']">
				    	<xsl:call-template name="input-field">
					      	<xsl:with-param name="label">XSL_CHEQUEDETAILS_CHEQUE_TYPE</xsl:with-param>
					      	<xsl:with-param name="name">cheque_type</xsl:with-param>
					      	<xsl:with-param name="required">Y</xsl:with-param>
					      	<xsl:with-param name="fieldsize">x-medium</xsl:with-param>
					      	<xsl:with-param name="value"><xsl:value-of select="localization:getDecode($language, 'N115', cheque_type)"/></xsl:with-param>
					      <!-- 	<xsl:with-param name="options"><xsl:call-template name="cheque_type_options"/></xsl:with-param> -->
					      	<xsl:with-param name="override-displaymode">view</xsl:with-param>	
						</xsl:call-template>
						<div class="field">
							<label><xsl:value-of select="localization:getGTPString($language, 'XSL_GENERALDETAILS_CHEQUE_NUMBER')"/></label>
							<div class="inlineBlock chequeServicesChequeNumber">
								<xsl:call-template name="input-field">
						      		<xsl:with-param name="label">XSL_GENERALDETAILS_CHEQUE_NUMBER_FROM</xsl:with-param>
						      		<xsl:with-param name="name">cheque_number_from</xsl:with-param>
						      		<xsl:with-param name="size">6</xsl:with-param>
						      		<xsl:with-param name="maxsize">6</xsl:with-param>
						      		<xsl:with-param name="fieldsize">x-small</xsl:with-param>
						      		<xsl:with-param name="type">number</xsl:with-param>
						      		<xsl:with-param name="required">Y</xsl:with-param>
						      		<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
									<xsl:with-param name="override-constraints">{min:0,pattern: '##'}</xsl:with-param>
									<xsl:with-param name="override-displaymode">view</xsl:with-param>	
								</xsl:call-template>
								<xsl:call-template name="input-field">
						      		<xsl:with-param name="label">XSL_GENERALDETAILS_CHEQUE_NUMBER_TO</xsl:with-param>
						      		<xsl:with-param name="name">cheque_number_to</xsl:with-param>
						      		<xsl:with-param name="size">6</xsl:with-param>
						      		<xsl:with-param name="maxsize">6</xsl:with-param>
						      		<xsl:with-param name="fieldsize">x-small</xsl:with-param>
						      		<xsl:with-param name="type">number</xsl:with-param>
						      		<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
						      		<xsl:with-param name="override-constraints">{min:0,pattern: '##'}</xsl:with-param>
						      		<xsl:with-param name="override-displaymode">view</xsl:with-param>	
								</xsl:call-template>
								<xsl:call-template name="hidden-field">
							     	<xsl:with-param name="name">cheque_number_range</xsl:with-param>
							    </xsl:call-template>
							</div>
						</div>
					</xsl:when>
					<xsl:otherwise>
						<xsl:call-template name="input-field">
			      		<xsl:with-param name="label">XSL_GENERALDETAILS_NUMBER_OF_CHEQUE_BOOKS</xsl:with-param>
			      		<xsl:with-param name="name">no_of_cheque_books</xsl:with-param>
			      		<xsl:with-param name="size">2</xsl:with-param>
			      		<xsl:with-param name="maxsize">2</xsl:with-param>
			      		<xsl:with-param name="fieldsize">x-small</xsl:with-param>
			      		<xsl:with-param name="type">number</xsl:with-param>
			      		<xsl:with-param name="required">Y</xsl:with-param>
			      		<xsl:with-param name="override-displaymode">view</xsl:with-param>	
						</xsl:call-template>
						<xsl:call-template name="input-field">
			      		<xsl:with-param name="label">XSL_GENERALDETAILS_DELIVERY_MODE</xsl:with-param>
			      		<xsl:with-param name="name">adv_send_mode</xsl:with-param>
			      		<xsl:with-param name="value">			      		
							<xsl:if test="adv_send_mode[.='normal_mail']">
								<xsl:value-of select="localization:getGTPString($language, 'XSL_GENERALDETAILS_DELIVERY_MODE_NORM')"/>
							</xsl:if>
							<xsl:if test="adv_send_mode[.='register_mail']">
								<xsl:value-of select="localization:getGTPString($language, 'XSL_GENERALDETAILS_DELIVERY_MODE_REG')"/>
							</xsl:if>																			 
			      		</xsl:with-param>
			      		<xsl:with-param name="override-displaymode">view</xsl:with-param>			      		
			      		</xsl:call-template>
					</xsl:otherwise>
					</xsl:choose>
					<!-- AB CUSTOMIZATION STARTS -->
					<xsl:call-template name="input-field">
			      		<xsl:with-param name="label">CHEQBOOK_FORMAT</xsl:with-param>
			      		<xsl:with-param name="name">cheqbook_format</xsl:with-param>
			      		<xsl:with-param name="value">			      		
							<xsl:if test="cheqbook_format[.='Standard']">
								<xsl:value-of select="localization:getGTPString($language, 'XSL_CHEQBOOK_STANDARD')"/>
							</xsl:if>
							<xsl:if test="cheqbook_format[.='Large']">
								<xsl:value-of select="localization:getGTPString($language, 'XSL_CHEQBOOK_LARGE')"/>
							</xsl:if>																			 
			      		</xsl:with-param>
			      		<xsl:with-param name="override-displaymode">view</xsl:with-param>			      		
			      		</xsl:call-template>
			   </div>
			   
   		<xsl:call-template name="menu">
			     <xsl:with-param name="show-template">N</xsl:with-param>
			     <xsl:with-param name="second-menu">Y</xsl:with-param>
        </xsl:call-template>
			   </xsl:with-param>
   		</xsl:call-template>
   		
   		
   		</xsl:template>   		 

</xsl:stylesheet>
