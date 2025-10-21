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
	     
	
 <!-- Secure Email EDIT Fixed Income Treasury Bills Start -->
 	<xsl:template name="simple-disclaimer">
		<xsl:param name="label"/>
		<div><xsl:value-of select="localization:getGTPString($language, $label)" disable-output-escaping="yes" /></div>
	</xsl:template>
<xsl:template name="treasury_bills">
<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='edit'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              </xsl:if>
            
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_KM</xsl:with-param>
                     <xsl:with-param name="content"> 
            <div class="customNotes">
			<!-- Added new XSL to map the bill disclaimer -->
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_BILL</xsl:with-param>
			</xsl:call-template>	      				
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_BILL_1</xsl:with-param>
			</xsl:call-template>
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_2</xsl:with-param>
			</xsl:call-template>
		 	</div> 
                  <!-- Issue Date  Start-->                              
             <xsl:call-template name="business-date-field">
             <xsl:with-param name="label">ISS_DATE</xsl:with-param>
             <xsl:with-param name="name">date_issue</xsl:with-param>
             <xsl:with-param name="size">10</xsl:with-param>
             <xsl:with-param name="maxsize">10</xsl:with-param>
             <xsl:with-param name="required">Y</xsl:with-param>
             <xsl:with-param name="value"><xsl:value-of select="date_issue"/></xsl:with-param>                                                          
             
             <xsl:with-param name="fieldsize">small</xsl:with-param>
             </xsl:call-template>
                           <!-- Issue Date End -->    
                           
                                   <!-- Maturity Date Start-->                            
             <!--   <xsl:call-template name="business-date-field">
               <xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
               <xsl:with-param name="name">date_maturity</xsl:with-param>
               <xsl:with-param name="size">10</xsl:with-param>
               <xsl:with-param name="maxsize">10</xsl:with-param>
               <xsl:with-param name="required">Y</xsl:with-param>
               <xsl:with-param name="value"><xsl:value-of select="date_maturity"/></xsl:with-param>                                                       
               <xsl:with-param name="fieldsize">small</xsl:with-param>
             </xsl:call-template> -->
             <xsl:call-template name="select-field">
                    <xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
                    <xsl:with-param name="name">date_maturity</xsl:with-param>
                      <xsl:with-param name="fieldsize">small</xsl:with-param>
                    <xsl:with-param name="options">
                	<xsl:choose>
	                    <xsl:when test="$displaymode='edit'">
	                     <option value="3 Months">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_3_MONTHS')"/>
	                        </option>
	                        <option value="6 Months">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_6_MONTHS')"/>
	                        </option>
	                     <option value="9 Months">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_9_MONTHS')"/>
	                        </option>
	                     <option value="12 Months">
	                            <xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_12_MONTHS')"/>
	                        </option>                                                                                                              
	                    </xsl:when>
					<xsl:otherwise>
						<xsl:choose>
						       <xsl:when test="date_maturity = '3 Months'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_3_MONTHS')"/></xsl:when>
						       <xsl:when test="date_maturity = '6 Months'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_6_MONTHS')"/></xsl:when>
						       <xsl:when test="date_maturity = '9 Months'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_9_MONTHS')"/></xsl:when>
						       <xsl:when test="date_maturity = '12 Months'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MAT_12_MONTHS')"/></xsl:when>
						</xsl:choose>
					</xsl:otherwise>
					</xsl:choose>
						</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param>
                    </xsl:call-template>
             
             <!-- Maturity Date End --> 
             
        
                           
                            <!-- Face Value Start -->
                                  
       			<xsl:call-template name="amt-details-custom-ccy-amt-fk">
                 <xsl:with-param name="prefix">face_value_treasury_bills</xsl:with-param>
                 <xsl:with-param name="name">face_value_amt</xsl:with-param>
                 <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
              	</xsl:call-template>
                                         
      
                     <!-- Face Value End-->
                           
             <!-- Rate Start -->
                    <xsl:call-template name="input-field-customize">
                    <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
                    <xsl:with-param name="name">rate_bill_auc</xsl:with-param>
                    <xsl:with-param name="type">sixdec</xsl:with-param>
                    <xsl:with-param name="required">Y</xsl:with-param>
                   <xsl:with-param name="maxsize">34</xsl:with-param>
                   </xsl:call-template>
                                         
                                         <!-- Rate End -->
      
                           <!-- Debit Account Start -->
                                                                                  
                           <xsl:call-template name="user-account-field">
								<xsl:with-param name="label">XSL_DEBIT_ACCOUNT</xsl:with-param>
								<xsl:with-param name="name">deb_accnt_tbills</xsl:with-param>
								<xsl:with-param name="entity-field">entity</xsl:with-param>
								<xsl:with-param name="show-product-types">N</xsl:with-param>
								<xsl:with-param name="product_types">SE:TBSI</xsl:with-param>
								<xsl:with-param name="product-types-required">Y</xsl:with-param>
								<xsl:with-param name="required">Y</xsl:with-param>						    
							</xsl:call-template>
                           <!-- Debit Account End -->
			 <div class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_4</xsl:with-param>
			</xsl:call-template>
			</div> 
                                         <!-- Email Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
                                                <xsl:with-param name="name">email_fx_bill_auc</xsl:with-param>
                                               <xsl:with-param name="maxsize">140</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Email End -->
                                         
                                         <!-- Tel Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
                                                <xsl:with-param name="name">tel_fx_bill_auc</xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Tel End -->

                                         <!-- Remarks Start-->
                                         <xsl:call-template name="textarea-field">
                                                <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
                                                 <xsl:with-param name="name">remarks_tr_fx_inc</xsl:with-param>
                                                 <xsl:with-param name="cols">35</xsl:with-param>
                                                 <xsl:with-param name="maxlength">140</xsl:with-param>
                                                 <xsl:with-param name="rows">4</xsl:with-param>                                                                                                      
                                         </xsl:call-template>   
                                                <!-- Remarks End -->
              

                           
                     </xsl:with-param>
                     </xsl:call-template>
                     </div> 
</xsl:template>
<!-- Secure Email EDIT Fixed Income Treasury Bills End -->
  
  
  
  <!-- Secure Email VIEW Fixed Income Treasury Bills Start -->
<xsl:template name="treasury_view_bills">
<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='view' and sub_product_code='TBIA'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_KM</xsl:with-param>
                     <xsl:with-param name="content"> 
                     
                    
                       <!-- Issue Date  Start-->                              
                         <xsl:call-template name="business-date-field">
                         <xsl:with-param name="label">ISS_DATE</xsl:with-param>
                         <xsl:with-param name="name">date_issue</xsl:with-param>
                         <xsl:with-param name="size">10</xsl:with-param>
                         <xsl:with-param name="maxsize">10</xsl:with-param>
                         <xsl:with-param name="required">Y</xsl:with-param>
                         <xsl:with-param name="value"><xsl:value-of select="date_issue"/></xsl:with-param>                                                          
                         
                         <xsl:with-param name="fieldsize">small</xsl:with-param>
                        </xsl:call-template>
                           <!-- Issue Date End -->    
                     
                     
                     <!-- Maturity Date Start-->                            
                      <xsl:call-template name="input-field">
                      <xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
                      <xsl:with-param name="name">date_maturity</xsl:with-param>
                      <xsl:with-param name="size">10</xsl:with-param>
                      <xsl:with-param name="maxsize">10</xsl:with-param>
                      <xsl:with-param name="required">Y</xsl:with-param>
                      <xsl:with-param name="value"><xsl:value-of select="date_maturity"/></xsl:with-param>                                                       
                      <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Maturity Date End --> 
                           
                         
                           
                                  <!-- Face Value Start -->
                                  <xsl:call-template name="amt-details-custom-ccy-amt-fk">
                                            <xsl:with-param name="prefix">face_value_treasury_bills</xsl:with-param>
                                            <xsl:with-param name="name">face_value_amt</xsl:with-param>
                                            <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
                                            <xsl:with-param name="currency-readonly">Y</xsl:with-param>
                                            <xsl:with-param name="value"><xsl:value-of select="face_value_amt"/></xsl:with-param>
                                   </xsl:call-template>
                                         
      
                                                                                         <!-- Face Value End-->
                           
                                         <!-- Rate Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
                                                <xsl:with-param name="name">rate_bill_auc</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="rate_bill_auc"/></xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Rate End -->
      
                           <!-- Debit Account Start -->
                                                                                  
                           <xsl:call-template name="user-account-field">
                                  <xsl:with-param name="label">XSL_DEBIT_ACCOUNT</xsl:with-param>
                                  <xsl:with-param name="name">deb_accnt_tbills</xsl:with-param>
                               <xsl:with-param name="product_types">SE:TBSI</xsl:with-param>
                               <xsl:with-param name="maxsize">34</xsl:with-param>
                               <xsl:with-param name="required">Y</xsl:with-param>
                               <xsl:with-param name="readonly">Y</xsl:with-param>
                               <xsl:with-param name="show-product-types">N</xsl:with-param>
                               <xsl:with-param name="account_types">03</xsl:with-param>
                               <xsl:with-param name="entity-field">entity</xsl:with-param>
                               <xsl:with-param name="value"><xsl:value-of select="deb_accnt_tbills_act_name"/></xsl:with-param>
                               <xsl:with-param name="ccy-code-fields">cust_payment_cur_code_fx_temp1</xsl:with-param>

                             </xsl:call-template>
                           <!-- Debit Account End -->

                                         <!-- Email Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
                                                <xsl:with-param name="name">email_fx_bill_auc</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="email_fx_bill_auc"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Email End -->
                                         
                                         <!-- Tel Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
                                                <xsl:with-param name="name">tel_fx_bill_auc</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="tel_fx_bill_auc"/></xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Tel End -->

                                         <!-- Remarks Start-->
                                      
                                          <xsl:call-template name="input-field">
                                               <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
                                               <xsl:with-param name="name">remarks_tr_fx_inc</xsl:with-param>                                                      
                                               <xsl:with-param name="value"><xsl:value-of select="remarks_tr_fx_inc"/></xsl:with-param>                                                                                                
                                         </xsl:call-template>   
                                               
                                                <!-- Remarks End -->
              

                           
                     </xsl:with-param>
                     </xsl:call-template>
                     </xsl:if>
                     </div> 
</xsl:template>
<!-- Secure Email VIEW Fixed Income Treasury Bills End -->
  
</xsl:stylesheet>
  

