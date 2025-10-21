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
   xmlns:jetspeed="xalan://com.misys.portal.core.util.JetspeedResources"
  exclude-result-prefixes="localization jetspeed">
	     
	
 <!-- Secure Email EDIT Fixed Income Treasury Bills Secondary Market Start -->
 
  
 
<xsl:template name="treasury_bills_secondary">  

<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='edit'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              </xsl:if>
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bills_Secondary</xsl:with-param>
                     <xsl:with-param name="content">   
                     
                     <div id="PIDD_DISCLAIMER" class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_BILL</xsl:with-param>
			</xsl:call-template>	      				
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_TREASURY_BILL_SECONDARY</xsl:with-param>
			</xsl:call-template>
		 	</div>
		 	
		 	
                  
                     
                     

						<!-- Settlement Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                                <xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
                                <xsl:with-param name="name">settle_date</xsl:with-param>
                                <xsl:with-param name="size">10</xsl:with-param>
                                <xsl:with-param name="maxsize">10</xsl:with-param>
                                <xsl:with-param name="required">Y</xsl:with-param>
                                <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Settlement Date End -->      
                           
                              <!-- Maturity Date -->
                     
                     
                      <xsl:call-template name="business-date-field">
                                <xsl:with-param name="label">XSL_Bills_maturity_mkt_req</xsl:with-param>
                                <xsl:with-param name="name">bills_maturity_mkt_req</xsl:with-param>
                                <xsl:with-param name="size">10</xsl:with-param>
                                <xsl:with-param name="maxsize">10</xsl:with-param>
                                <xsl:with-param name="required">Y</xsl:with-param>
                                <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           
                           
                           <!-- Bills Secondary DropDown Sell / Buye Type Start -->
                     <xsl:call-template name="select-field">
       <xsl:with-param name="label">xsl_Select_sb</xsl:with-param>
       <xsl:with-param name="name">select_sb_bills_secondary</xsl:with-param>
       
       <xsl:with-param name="options">
              <xsl:choose>
                     <xsl:when test="$displaymode='edit'">
                           <option value="SELL">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_SELL_SECONDARY')"/>
                           </option>
                           <option value="BUY">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_BUY_SECONDARY')"/>
                           </option>
                           
                     </xsl:when>
                    
              </xsl:choose>
       </xsl:with-param>

       <xsl:with-param name="required">Y</xsl:with-param>
</xsl:call-template>
<!-- Bills Secondary DropDown Sell / Buye Type End -->


                           <!-- Face Value Start -->

						 <xsl:call-template name="amt-details-custom">
                            <xsl:with-param name="prefix">face_value_mkt_req_secondary_bills</xsl:with-param>
                            <xsl:with-param name="name">face_value_mkt_req_secondary_bills</xsl:with-param>
                            <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
                             <xsl:with-param name="show-button">N</xsl:with-param>
                             <xsl:with-param name="editable">N</xsl:with-param>
                             <xsl:with-param name="currency-readonly">Y</xsl:with-param>
                         </xsl:call-template>                     
                                               
                        <!-- Face Value End-->
                                                                                         
 						 <!-- Rate Start -->
	                      <xsl:call-template name="input-field-customize">
	                      <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
	                      <xsl:with-param name="name">rate_mkt_req</xsl:with-param>
	                      <xsl:with-param name="required">Y</xsl:with-param>
	                      <xsl:with-param name="type">sixdec</xsl:with-param>
	                     <xsl:with-param name="maxsize">34</xsl:with-param>
	                     </xsl:call-template>
	               
                                         <!-- Rate End -->
                                         
                                            <!-- Debit Account Start -->
                                            

                 <xsl:call-template name="user-account-field">
					<xsl:with-param name="label">xsl_debit_credit-acc_mkt_req</xsl:with-param>
					<xsl:with-param name="name">debit_acc_mkt_req</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">SE:TBSI</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template>
                          
                             <!-- Debit Account End -->

<!-- Credit Account Start -->
				<!-- <xsl:call-template name="user-account-field">
					<xsl:with-param name="label">xsl_credit-acc_mkt_req</xsl:with-param>
					<xsl:with-param name="name">credit_acc_mkt_req</xsl:with-param>
					<xsl:with-param name="entity-field">entity</xsl:with-param>
					<xsl:with-param name="show-product-types">N</xsl:with-param>
					<xsl:with-param name="product_types">FT:INT</xsl:with-param>
					<xsl:with-param name="product-types-required">Y</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>						    
				</xsl:call-template> -->
<!-- Credit Account End -->



			<div class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_4</xsl:with-param>
			</xsl:call-template>
			</div>
			
			
			
       <!-- Email Start -->
             <xsl:call-template name="input-field">
             <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
             <xsl:with-param name="name">email_mkt_req_secondary_bills</xsl:with-param>
            <xsl:with-param name="maxsize">34</xsl:with-param>
            </xsl:call-template>
      
      <!-- Email End -->
      
      <!-- Tel Start -->
             <xsl:call-template name="input-field">
             <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
             <xsl:with-param name="name">tel_mkt_req_secondary_bills</xsl:with-param>
             <xsl:with-param name="required">Y</xsl:with-param>
            <xsl:with-param name="maxsize">34</xsl:with-param>
            </xsl:call-template>
      
      <!-- Tel End -->

      <!-- Remarks Start-->
      <xsl:call-template name="textarea-field">
             <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
              <xsl:with-param name="name">remarks_mkt_req</xsl:with-param>
             <xsl:with-param name="cols">35</xsl:with-param>
               <xsl:with-param name="maxlength">140</xsl:with-param>
               <xsl:with-param name="rows">4</xsl:with-param>
                    
                                      </xsl:call-template>   
             <!-- Remarks End -->
             <div class="customNotes">
             <xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">DISCLAIMER_TBILLS_SEC</xsl:with-param>
			</xsl:call-template></div>
			<!-- <div class="disclaimer1">
     <p><xsl:value-of select="jetspeed:getString('DISCLAIMER_TBILLS_SEC')"/></p>
    </div> -->
                     </xsl:with-param>
                     </xsl:call-template>
                     </div>
</xsl:template>
<!-- Secure Email EDIT Fixed Income Treasury Bills Secondary Market End -->
  
  
  
  
  
<!-- Secure Email VIEW Fixed Income Treasury Bills Secondary Market Start -->
<xsl:template name="treasury_bills_secondary_view">  

<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='view' and sub_product_code='TBSI'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bills_Secondary</xsl:with-param>
                     <xsl:with-param name="content">   
			
					<!-- Settlement Date  Start-->                                
				<xsl:call-template name="business-date-field">
				<xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
				<xsl:with-param name="name">settle_date</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="settle_date"/></xsl:with-param>
				<xsl:with-param name="size">10</xsl:with-param>
				<xsl:with-param name="maxsize">10</xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="fieldsize">small</xsl:with-param>
				</xsl:call-template>
				
				
				<!-- Maturity -->
				
					<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_Bills_maturity_mkt_req</xsl:with-param>
				<xsl:with-param name="name">bills_maturity_mkt_req</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="bills_maturity_mkt_req"/></xsl:with-param>
				</xsl:call-template>
				               
				
				
 				
				<!-- Face Value Start -->
				
				
				<xsl:call-template name="amt-details-custom">
				<xsl:with-param name="prefix">face_value_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="name">face_value_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="face_value_mkt_req_secondary_bills"/></xsl:with-param>
				<xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
				</xsl:call-template>
				
				                                                                 
				     <!-- Rate Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
				<xsl:with-param name="name">rate_mkt_req</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="rate_mkt_req"/></xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				</xsl:call-template>
				              
				              <!-- Rate End -->
				
				<!-- Debit Account Start -->                                             
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_debit_credit-acc_mkt_req</xsl:with-param>
				<xsl:with-param name="name">debit_acc_mkt_req_act_name</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="debit_acc_mkt_req_act_name"/></xsl:with-param>
				  
				</xsl:call-template>
				<!-- Debit Account End -->
				
				<!-- Credit Account Start -->
				<!-- <xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_credit-acc_mkt_req</xsl:with-param>
				<xsl:with-param name="name">credit_acc_mkt_req_act_name</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="credit_acc_mkt_req_act_name"/></xsl:with-param>
				                             </xsl:call-template>    -->         
				
				
				<!-- Bills Secondary DropDown Sell / Buye Type Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">xsl_Select_sb</xsl:with-param>
				<xsl:with-param name="name">select_sb_bills_secondary</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="select_sb_bills_secondary"/></xsl:with-param>
				</xsl:call-template>
				
				
				     <!-- Email Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
				<xsl:with-param name="name">email_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="email_mkt_req_secondary_bills"/></xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				</xsl:call-template>
				          
				          
				          <!-- Tel Start -->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
				<xsl:with-param name="name">tel_mkt_req_secondary_bills</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="tel_mkt_req_secondary_bills"/></xsl:with-param>
				<xsl:with-param name="required">Y</xsl:with-param>
				<xsl:with-param name="maxsize">34</xsl:with-param>
				</xsl:call-template>
				 
				
				 <!-- Remarks Start-->
				<xsl:call-template name="input-field">
				<xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
				<xsl:with-param name="name">remarks_mkt_req</xsl:with-param>
				<xsl:with-param name="value"><xsl:value-of select="remarks_mkt_req"/></xsl:with-param>				
				</xsl:call-template>   

                     </xsl:with-param>
                     </xsl:call-template>
                     </xsl:if>
                     </div>
</xsl:template>
<!-- Secure Email VIEW Fixed Income Treasury Bills Secondary Market End -->  
</xsl:stylesheet>
  

