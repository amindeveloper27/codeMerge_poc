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
  xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
  exclude-result-prefixes="localization defaultresource">
	     
	
 <!-- Secure Email EDIT Fixed Income Treasury Euro Bonds Buying Start -->
<xsl:template name="treasury_euro_bonds_buying">       
<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='edit'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              </xsl:if>
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Euro_Bond_Buying</xsl:with-param>
                     <xsl:with-param name="content">   
                     <!-- Account Number -->
                                 
                     <xsl:call-template name="user-account-field">
						<xsl:with-param name="label">ACCT_NO</xsl:with-param>
						<xsl:with-param name="name">cust_acc_euro_buy</xsl:with-param>
						<xsl:with-param name="entity-field">entity</xsl:with-param>
						<xsl:with-param name="show-product-types">N</xsl:with-param>
						<xsl:with-param name="product_types">FT:INT</xsl:with-param>
						<xsl:with-param name="product-types-required">Y</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param>						    
					</xsl:call-template>
                                         <!-- End Account Number -->
                                         
                                         <!-- Security Name --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_SECURITY_NAME</xsl:with-param>
                        <xsl:with-param name="name">secure_name_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="maxsize">20</xsl:with-param>
                       
                       </xsl:call-template>
                     
                     					<!-- END -->
                     
                                   
                                   <!-- ISIN Number --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_ISIN_NO</xsl:with-param>
                        <xsl:with-param name="name">isin_no_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="maxsize">20</xsl:with-param>
                       
                       </xsl:call-template>
                     
                     					<!-- END -->
                     					
                     		<!-- Face Amount --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_FACE_AMT</xsl:with-param>
                        <xsl:with-param name="name">face_amt_euro_buy</xsl:with-param>
                        <xsl:with-param name="type">integer</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="maxsize">20</xsl:with-param>
                        
                       </xsl:call-template>
                     
                     					<!-- END -->	
                     					
                     					<!-- Trade Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">XSL_TRADE_DATE</xsl:with-param>
                           <xsl:with-param name="name">date_trade_euro_buy</xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                            
                           </xsl:call-template>
                           <!-- Trade Date End -->	
                           		
                     				<!-- Settlement Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
                           <xsl:with-param name="name">date_settle_euro_buy</xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                           
                           </xsl:call-template>
                           <!-- Settlement Date End -->	
                           
                     <!-- Maturity Date Start-->                            
                      <xsl:call-template name="business-date-field">
                      <xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
                      <xsl:with-param name="name">maturity_date_euro_buy</xsl:with-param>
                      <xsl:with-param name="size">10</xsl:with-param>
                      <xsl:with-param name="maxsize">10</xsl:with-param>
                      <xsl:with-param name="required">Y</xsl:with-param>
                      <xsl:with-param name="value"><xsl:value-of select="date_maturity"/></xsl:with-param>                                                       
                      <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                        
                     
                     <!-- Coupon Start -->
                      <xsl:call-template name="input-field">
                      <xsl:with-param name="label">XSL_Coupon_euro_buy</xsl:with-param>
                      <xsl:with-param name="name">coupon_euro_buy</xsl:with-param>
                      <xsl:with-param name="required">Y</xsl:with-param>
                     <xsl:with-param name="maxsize">34</xsl:with-param>
                     </xsl:call-template>
                                         
                     							<!-- DEAL PRICE Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_DEAL_PRICE</xsl:with-param>
                        <xsl:with-param name="name">deal_price_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                        <xsl:with-param name="type">integer</xsl:with-param>
                       <xsl:with-param name="maxsize">25</xsl:with-param>
                       
                       </xsl:call-template>              
                         
                         <!-- Settlement Amount --> 
                         
                     <xsl:call-template name="amt-details-custom">
                     <xsl:with-param name="prefix">settle_amt_euro_buy</xsl:with-param>
                        <xsl:with-param name="label">XSL_SETTLE_AMT</xsl:with-param>
                        <xsl:with-param name="name">settle_amt_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="maxsize">20</xsl:with-param>
                        
                       </xsl:call-template>
                     
                     					<!-- END -->	 
                     					
                     					  <!-- CounterParty Details Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_NAME</xsl:with-param>
                        <xsl:with-param name="name">counterparty_name_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                        <!-- <xsl:with-param name="type">integer</xsl:with-param> -->
                       <xsl:with-param name="maxsize">25</xsl:with-param>
                       
                       </xsl:call-template>              
                         
                        
                       <xsl:call-template name="textarea-field">
				     			<xsl:with-param name="label">XSL_COUNTERPARTY_DETAILS</xsl:with-param>	
						        <xsl:with-param name="name">cpty_settle_details_euro_buy</xsl:with-param>
						        <xsl:with-param name="cols">35</xsl:with-param>
						        <xsl:with-param name="rows">4</xsl:with-param>
						        <xsl:with-param name="maxlines">4</xsl:with-param>
						        <xsl:with-param name="maxlength">140</xsl:with-param>
						       	<xsl:with-param name="swift-validate">Y</xsl:with-param>
						       	<xsl:with-param name="required">Y</xsl:with-param>	
						       						       	
						    </xsl:call-template>    
                                   
                       	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_CONTACT_DETAIL</xsl:with-param>
                        <xsl:with-param name="name">cpty_contact_details_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">N</xsl:with-param>
                        <xsl:with-param name="maxsize">25</xsl:with-param>
                      
                       </xsl:call-template>              
                                             
                                         
                <!-- Rating Start -->
                       <xsl:call-template name="input-field">
                       <xsl:with-param name="label">XSL_Rating_euro_buy</xsl:with-param>
                       <xsl:with-param name="name">rating_euro_buy</xsl:with-param>
                       <xsl:with-param name="required">Y</xsl:with-param>
                      <xsl:with-param name="maxsize">34</xsl:with-param>
                      </xsl:call-template>
                                         
                                       
                                         
                                         
              <!-- Order Clean Price Radio Button -->
      		  <xsl:call-template name="multioption-group">
                <xsl:with-param name="group-label">XML_ORDER_CLEAN_PRICE</xsl:with-param>
                <xsl:with-param name="content">
                   		<xsl:call-template name="radio-field">
                          <xsl:with-param name="label">XSL_MARKET_PRICE</xsl:with-param>
                          <xsl:with-param name="name">mrkt_price_fi</xsl:with-param>
                          <xsl:with-param name="id">mrkt_price_fi</xsl:with-param>
                          <xsl:with-param name="value">Market Price</xsl:with-param>
                          <xsl:with-param name="checked">
                                 <xsl:if test="reqrd_commercial_dataset[. = 'Y' or . = '']">Y</xsl:if>
                          </xsl:with-param>
                   	</xsl:call-template>
                   
                   	<xsl:call-template name="radio-field">
                          <xsl:with-param name="label">XSL_OTHER_PRICE</xsl:with-param>
                          <xsl:with-param name="name">mrkt_price_fi</xsl:with-param>
                          <xsl:with-param name="id">other_prices_fi</xsl:with-param>
                          <xsl:with-param name="value">Other Price</xsl:with-param>
                          <xsl:with-param name="checked">
                                 <xsl:if test="reqrd_commercial_dataset[. = 'N']">Y</xsl:if>
                          </xsl:with-param>
                   	</xsl:call-template>
                            
                            
                     </xsl:with-param>
         			 </xsl:call-template>
                                   
                                   
                                <xsl:call-template name="input-field-customize">
                                <xsl:with-param name="label">XSL_PLEASE_SPECIFY</xsl:with-param>
                                <xsl:with-param name="name">other_price</xsl:with-param>
                                <xsl:with-param name="type">sixdec</xsl:with-param>
                                <xsl:with-param name="id">other_price</xsl:with-param>
                               <xsl:with-param name="maxsize">34</xsl:with-param>
                               </xsl:call-template>
                            
                    <!-- Order Clean Price Radio Button End -->
                                         
                                         
                 <!-- Phone Fields Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">xsl_Cust_phone_euro_buy</xsl:with-param>
                        <xsl:with-param name="name">cust_phone_euro_buy</xsl:with-param>
                       <xsl:with-param name="maxsize">34</xsl:with-param>
                       </xsl:call-template>
                 
                 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">xsl_Cust_mob_euro_buy</xsl:with-param>
                        <xsl:with-param name="name">cust_mob_euro_buy</xsl:with-param>
                       <xsl:with-param name="maxsize">34</xsl:with-param>
                       <xsl:with-param name="required">Y</xsl:with-param>
                       </xsl:call-template>
 
                                                            
                   <!-- Max Cost Start -->
                   <xsl:call-template name="amt-details-custom">
                   <xsl:with-param name="prefix">max_cost_euro_buy</xsl:with-param>
                   <xsl:with-param name="name">max_cost_euro_buy</xsl:with-param>
                   <xsl:with-param name="label">xsl_Max_cost_euro_buy</xsl:with-param>
                   </xsl:call-template>
                   
                          <!-- purchased remarks Start-->
                   <xsl:call-template name="textarea-field">
                    <xsl:with-param name="label">xsl_purchased_remarks</xsl:with-param>    
                     <xsl:with-param name="name">custody_name_euro_buy</xsl:with-param>
                     <xsl:with-param name="cols">35</xsl:with-param>
                      <xsl:with-param name="maxlength">140</xsl:with-param>
                      <xsl:with-param name="rows">4</xsl:with-param>
                      <xsl:with-param name="required">Y</xsl:with-param>
                      </xsl:call-template>   
                  <xsl:call-template name="hidden-field">
				     <xsl:with-param name="name">userNameRegexValue</xsl:with-param>
					 <xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('LOGINID_VALIDATION_REGEX')"/></xsl:with-param>
				</xsl:call-template>
				<xsl:call-template name="hidden-field">
		     		<xsl:with-param name="name">companyNameRegexValue</xsl:with-param>
			 		<xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('COMPANYNAME_VALIDATION_REGEX')"/></xsl:with-param>
				</xsl:call-template>             
             <div class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_NOTE_EURO_BOND_BUYING</xsl:with-param>
			</xsl:call-template>
			</div>
                     </xsl:with-param>
                     </xsl:call-template>
                     </div>
</xsl:template>
<!-- Secure Email EDIT Fixed Income Treasury Euro Bonds Buying End -->


<!-- Secure Email VIEW Fixed Income Treasury Euro Bonds Buying Start -->
<xsl:template name="treasury_euro_bonds_buying_view">       
<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='view' and sub_product_code='EBBO'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Euro_Bond_Buying</xsl:with-param>
                     <xsl:with-param name="content">   
                     <xsl:call-template name="user-account-field">
						<xsl:with-param name="label">ACCT_NO</xsl:with-param>
						<xsl:with-param name="name">cust_acc_euro_buy</xsl:with-param>
						<xsl:with-param name="entity-field">entity</xsl:with-param>
						<xsl:with-param name="show-product-types">N</xsl:with-param>
						<xsl:with-param name="product_types">FT:INT</xsl:with-param>
						<xsl:with-param name="product-types-required">Y</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param>						    
					</xsl:call-template>
                                         <!-- End Account Number -->
                                         
                                         <!-- Security Name --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_SECURITY_NAME</xsl:with-param>
                        <xsl:with-param name="name">secure_name_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="maxsize">20</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="secure_name_euro_buy"/></xsl:with-param>
                       </xsl:call-template>
                     
                     					<!-- END -->
                     
                                   
                                   <!-- ISIN Number --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_ISIN_NO</xsl:with-param>
                        <xsl:with-param name="name">isin_no_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="maxsize">20</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="isin_no_euro_buy"/></xsl:with-param>
                       </xsl:call-template>
                     
                     					<!-- END -->
                     					
                     		<!-- Face Amount --> 
                     	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_FACE_AMT</xsl:with-param>
                        <xsl:with-param name="name">face_amt_euro_buy</xsl:with-param>
                        <xsl:with-param name="type">integer</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="maxsize">20</xsl:with-param>
                        <xsl:with-param name="value"><xsl:value-of select="face_amt_euro_buy"/></xsl:with-param>
                       </xsl:call-template>
                     
                     					<!-- END -->	
                     					
                     					<!-- Trade Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">XSL_TRADE_DATE</xsl:with-param>
                           <xsl:with-param name="name">date_trade_euro_buy</xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                            <xsl:with-param name="value"><xsl:value-of select="date_trade_euro_buy"/></xsl:with-param>
                           </xsl:call-template>
                           <!-- Trade Date End -->	
                           		
                     				<!-- Settlement Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
                           <xsl:with-param name="name">date_settle_euro_buy</xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                           <xsl:with-param name="value"><xsl:value-of select="date_settle_euro_buy"/></xsl:with-param>
                           </xsl:call-template>
                           <!-- Settlement Date End -->	
                           
                     <!-- Maturity Date Start-->                            
                      <xsl:call-template name="business-date-field">
                      <xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
                      <xsl:with-param name="name">maturity_date_euro_buy</xsl:with-param>
 						<xsl:with-param name="value"><xsl:value-of select="maturity_date_euro_buy"/></xsl:with-param>                                                       
                      <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                        
                     
                     <!-- Coupon Start -->
                      <xsl:call-template name="input-field">
                      <xsl:with-param name="label">XSL_Coupon_euro_buy</xsl:with-param>
                      <xsl:with-param name="name">coupon_euro_buy</xsl:with-param>
                      <xsl:with-param name="value"><xsl:value-of select="coupon_euro_buy"/></xsl:with-param>
                     </xsl:call-template>
                                         
                     <!-- DEAL PRICE Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_DEAL_PRICE</xsl:with-param>
                        <xsl:with-param name="name">deal_price_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                        <xsl:with-param name="type">integer</xsl:with-param>
                       <xsl:with-param name="maxsize">25</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="deal_price_euro_buy"/></xsl:with-param>
                       </xsl:call-template>              
                         
                         <!-- Settlement Amount --> 
                         
                     <xsl:call-template name="amt-details-custom">
                     <xsl:with-param name="prefix">settle_amt_euro_buy</xsl:with-param>
                        <xsl:with-param name="label">XSL_SETTLE_AMT</xsl:with-param>
                        <xsl:with-param name="name">settle_amt_euro_buy</xsl:with-param>
                      <xsl:with-param name="value"><xsl:value-of select="settle_amt_euro_buy"/></xsl:with-param>
                       </xsl:call-template>
                     
                     					<!-- END -->
                                         
                    <!-- CounterParty Details Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_NAME</xsl:with-param>
                        <xsl:with-param name="name">counterparty_name_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">Y</xsl:with-param>
                        <!-- <xsl:with-param name="type">integer</xsl:with-param> -->
                       <xsl:with-param name="maxsize">25</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="counterparty_name_euro_buy"/></xsl:with-param>
                       </xsl:call-template>              
                         
                        
                       <xsl:call-template name="textarea-field">
				     			<xsl:with-param name="label">XSL_COUNTERPARTY_DETAILS</xsl:with-param>	
						        <xsl:with-param name="name">cpty_settle_details_euro_buy</xsl:with-param>
						        <xsl:with-param name="cols">35</xsl:with-param>
						        <xsl:with-param name="rows">4</xsl:with-param>
						        <xsl:with-param name="maxlines">4</xsl:with-param>
						        <xsl:with-param name="maxlength">140</xsl:with-param>
						       	<xsl:with-param name="swift-validate">Y</xsl:with-param>
						       	<xsl:with-param name="required">Y</xsl:with-param>	
						       	<xsl:with-param name="value"><xsl:value-of select="cpty_settle_details_euro_buy"/></xsl:with-param>					       	
						    </xsl:call-template>    
                                   
                       	 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">XSL_CPTY_CONTACT_DETAIL</xsl:with-param>
                        <xsl:with-param name="name">cpty_contact_details_euro_buy</xsl:with-param>
                        <xsl:with-param name="required">N</xsl:with-param>
                        <xsl:with-param name="maxsize">25</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="cpty_contact_details_euro_buy"/></xsl:with-param>
                       </xsl:call-template>                
                                         
                <!-- Rating Start -->
                       <xsl:call-template name="input-field">
                       <xsl:with-param name="label">XSL_Rating_euro_buy</xsl:with-param>
                       <xsl:with-param name="name">rating_euro_buy</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="rating_euro_buy"/></xsl:with-param>
                      </xsl:call-template>
                                         
                                       
                                         
                                         
              <!-- Order Clean Price Radio Button -->
              		<xsl:call-template name="input-field">
                       <xsl:with-param name="label">XML_ORDER_CLEAN_PRICE</xsl:with-param>
                       <xsl:with-param name="name">mrkt_price_fi</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="mrkt_price_fi"/></xsl:with-param>
                      </xsl:call-template>
                                 

					 <xsl:call-template name="input-field">
                        <xsl:with-param name="name">other_price</xsl:with-param>
                          <xsl:with-param name="value"><xsl:value-of select="other_price"/></xsl:with-param>
                       </xsl:call-template>
                                         
                 <!-- Phone Fields Start -->
                        <xsl:call-template name="input-field">
                        <xsl:with-param name="label">xsl_Cust_phone_euro_buy</xsl:with-param>
                        <xsl:with-param name="name">cust_phone_euro_buy</xsl:with-param>
                          <xsl:with-param name="value"><xsl:value-of select="cust_phone_euro_buy"/></xsl:with-param>
                       </xsl:call-template>
                 
                 <xsl:call-template name="input-field">
                        <xsl:with-param name="label">xsl_Cust_mob_euro_buy</xsl:with-param>
                        <xsl:with-param name="name">cust_mob_euro_buy</xsl:with-param>
                          <xsl:with-param name="value"><xsl:value-of select="cust_mob_euro_buy"/></xsl:with-param>
                       <xsl:with-param name="maxsize">34</xsl:with-param>
                       <xsl:with-param name="required">Y</xsl:with-param>
                       </xsl:call-template>
 
                                         
                <!-- Account Number -->
                                       
                 	 <xsl:call-template name="user-account-field">
				  	<xsl:with-param name="label">xsl_Cust_acc_euro_buy</xsl:with-param>
				  	<xsl:with-param name="name">cust_acc_euro_buy</xsl:with-param>
				    <xsl:with-param name="value"><xsl:value-of select="cust_acc_euro_buy_act_name"/></xsl:with-param>
				  </xsl:call-template>
                                         
                                         
                   <!-- Max Cost Start -->
                   <xsl:call-template name="amt-details-custom">
                   <xsl:with-param name="prefix">max_cost_euro_buy</xsl:with-param>
                   <xsl:with-param name="name">max_cost_euro_buy</xsl:with-param>
                   <xsl:with-param name="label">xsl_Max_cost_euro_buy</xsl:with-param>
                     <xsl:with-param name="value"><xsl:value-of select="max_cost_euro_buy_cur_code"/></xsl:with-param>
                   </xsl:call-template>
                   
                          <!-- purchased remarks Start-->
                   <xsl:call-template name="textarea-field">
                    <xsl:with-param name="label">xsl_purchased_remarks</xsl:with-param>    
                     <xsl:with-param name="name">custody_name_euro_buy</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="custody_name_euro_buy"/></xsl:with-param>
                       <xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
                   </xsl:call-template>   
                          
                 
                     </xsl:with-param>
                     </xsl:call-template>
                     </xsl:if>
                     </div>
</xsl:template>
<!-- Secure Email VIEW Fixed Income Treasury Euro Bonds Buying End -->
</xsl:stylesheet>
  

