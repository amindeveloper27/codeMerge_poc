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
	<!-- Secure Email Fixed Income Treasury Bonds Start -->

<xsl:template name="treasury_bonds">
<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='edit'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              </xsl:if>
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bonds</xsl:with-param>
                     <xsl:with-param name="content">   
                     
			<div id="PIDD_DISCLAIMER" class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_NOTE</xsl:with-param>
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE</xsl:with-param>
			</xsl:call-template>	      				
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_1</xsl:with-param>
			</xsl:call-template>
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_2</xsl:with-param>
			</xsl:call-template>
		 	</div>
                     
                     
                     <!-- Drowp Down Type Start -->
                     <xsl:call-template name="select-field">
       <xsl:with-param name="label">XSL_TREASURY_BONDS_TYPE_KM</xsl:with-param>
       <xsl:with-param name="name">bonds_type_km</xsl:with-param>
       

       <xsl:with-param name="options">
              <xsl:choose>
                     <xsl:when test="$displaymode='edit'">
                           <option value="1.5 Years">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_1')"/>
                           </option>
                           <option value="3 Years">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_2')"/>
                           </option>
                           <option value="5 Years">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_3')"/>
                           </option>
                           <option value="7 Years">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_4')"/>
                           </option>
                           <option value="10 Years">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_5')"/>
                           </option>
                     </xsl:when>
                     <xsl:otherwise>
                           <!-- 
                                  In view mode the localized value of the selected option should be displayed
                           -->
                           <xsl:choose>
                                  <xsl:when test="bonds_type_km = 'derivative'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_1')"/></xsl:when>
                                  <xsl:when test="bonds_type_km = 'fundstransfer'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_2')"/></xsl:when>
                                  <xsl:when test="bonds_type_km = 'lc'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_3')"/></xsl:when>
                           </xsl:choose>
                     </xsl:otherwise>
              </xsl:choose>
       </xsl:with-param>

       <xsl:with-param name="required">Y</xsl:with-param>
</xsl:call-template>
<!-- Treasury Bonds DropDown Type End -->
                           
                           
                           
                           <!-- Issue Date  Start-->                              
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">AUCTION_DATE</xsl:with-param>
                           <xsl:with-param name="name">issue_date_km_fx_temp2</xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Issue Date End -->    
                           
                           <!-- Face Value Start -->

                             <xsl:call-template name="currency-field">
                             <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
                             <xsl:with-param name="prefix">face_value_km_fi</xsl:with-param>
                             <xsl:with-param name="required">Y</xsl:with-param>
                            <xsl:with-param name="maxsize">34</xsl:with-param>
                            <xsl:with-param name="show-button">N</xsl:with-param>
                            <xsl:with-param name="currency-readonly">Y</xsl:with-param>
                            </xsl:call-template>
                            <!-- Face Value End-->
                                                                     
                            <!-- Rate Start -->
                            <xsl:call-template name="input-field-customize">
                            <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
                            <xsl:with-param name="name">arate_km_fx_temp2</xsl:with-param>
                            <xsl:with-param name="type">sixdec</xsl:with-param>
                            <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="maxsize">34</xsl:with-param>
                           </xsl:call-template>
                     
                     <!-- Rate End -->
      
                           <!-- Debit Account Start -->
                                                                                  
                           <xsl:call-template name="user-account-field">
								<xsl:with-param name="label">XSL_DEBIT_ACCOUNT</xsl:with-param>
								<xsl:with-param name="name">deb_accnt_treasury_bills</xsl:with-param>
								<xsl:with-param name="entity-field">entity</xsl:with-param>
								<xsl:with-param name="show-product-types">N</xsl:with-param>
								<xsl:with-param name="product_types">FT:INT</xsl:with-param>
								<xsl:with-param name="product-types-required">Y</xsl:with-param>
								<xsl:with-param name="required">Y</xsl:with-param>						    
							</xsl:call-template>
                           <!-- Debit Account End --> 
                           
                           <!-- Unified Code Start -->
                                                <xsl:call-template name="input-field-customize">
                                                <xsl:with-param name="label">XSL_Unified_Code_KM</xsl:with-param>
                                                <xsl:with-param name="name">unif_code_treasury_bills</xsl:with-param>
                                               <xsl:with-param name="maxsize">35</xsl:with-param>
                                               <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                                         <!-- Unified Code End -->
                           
                           
                           <!-- Book Keeper Name Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_Book_Keeper_Name_KM</xsl:with-param>
                                                <xsl:with-param name="name">book_keep_name_treasury_bills</xsl:with-param>
                                               <xsl:with-param name="maxsize">35</xsl:with-param>
                                               <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                                               
                                               <xsl:call-template name="input-field">
                                                <xsl:with-param name="name">book_keep_name_line2_treasury_bills</xsl:with-param>
                                               <xsl:with-param name="maxsize">35</xsl:with-param>
                                                </xsl:call-template>
                                         <!-- Book Keeper Name End -->
                           
                           <!-- Book Keeper Unified Code Start -->
                              <xsl:call-template name="input-field-customize">
                              <xsl:with-param name="label">XSL_Book_Keeper_Unified_KM</xsl:with-param>
                              <xsl:with-param name="name">book_keep_code_treasury_bills</xsl:with-param>
                             <xsl:with-param name="maxsize">10</xsl:with-param>
                             <xsl:with-param name="type">sixdec</xsl:with-param>
                             <xsl:with-param name="required">Y</xsl:with-param>
                             </xsl:call-template>
                                               
                                         <!-- Book Keeper Unified Code End -->
            	      				<div class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_4</xsl:with-param>
			</xsl:call-template>
			</div>
                                         
                                  <!-- Treasury Bond Email Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
                                                <xsl:with-param name="name">email_fx_bond_auc</xsl:with-param>
                                               <xsl:with-param name="maxsize">140</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Treasury Bond Email End -->
                  <!-- Tel Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
                                                <xsl:with-param name="name">tel_fx_bond_auction</xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Tel End -->                       
                                         <!-- Treasury Bond Remarks Start-->
                                         <xsl:call-template name="textarea-field">
                                                <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
                                                 <xsl:with-param name="name">remarks_bond_auc_treasury_bills</xsl:with-param>
                                                 <xsl:with-param name="cols">35</xsl:with-param>
                                                 <xsl:with-param name="maxlength">140</xsl:with-param>
                                                 <xsl:with-param name="rows">4</xsl:with-param>
                                         </xsl:call-template>   
                                                <!-- Remarks End -->
                                                
       
    		
    		
    		
                           
</xsl:with-param>
                     </xsl:call-template>
                     </div>
</xsl:template>
<!-- Secure Email Fixed Income Treasury Bonds End -->





<!-- Secure Email VIEW Fixed Income Treasury Bonds Start -->
<xsl:template name="treasury_bonds_view">
<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='view' and sub_product_code = 'TBOA'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bonds</xsl:with-param>
                     <xsl:with-param name="content">   
                     
                     
                    
                     
                     
                     
                  <!-- Drowp Down Type Start -->
                     <xsl:call-template name="input-field">
			      	 <xsl:with-param name="label">XSL_TREASURY_BONDS_TYPE_KM</xsl:with-param>
			       <xsl:with-param name="name">bonds_type_km</xsl:with-param>
			       <xsl:with-param name="value"><xsl:value-of select="bonds_type_km"/></xsl:with-param>
					</xsl:call-template>

                           
                           
                           
                           <!-- Issue Date  Start-->                              
                                                              <xsl:call-template name="business-date-field">
                                                              <xsl:with-param name="label">AUCTION_DATE</xsl:with-param>
                                                              <xsl:with-param name="name">issue_date_km_fx_temp2</xsl:with-param>
                                                              <xsl:with-param name="value"><xsl:value-of select="issue_date_km_fx_temp2"/></xsl:with-param>
                                                              <xsl:with-param name="size">10</xsl:with-param>
                                                              <xsl:with-param name="maxsize">10</xsl:with-param>
                                                              <xsl:with-param name="required">Y</xsl:with-param>
                                                              <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Issue Date End -->    
                           
                           <!-- Face Value Start -->

                                                <xsl:call-template name="currency-field">
                                                <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
                                                <xsl:with-param name="prefix">face_value_km_fi</xsl:with-param>
                                                <xsl:with-param name="name">face_value_km_fi</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="face_value_km_fi"/></xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                                                                         <!-- Face Value End-->
                                                                                         
                                                <!-- Rate Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
                                                <xsl:with-param name="name">arate_km_fx_temp2</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="arate_km_fx_temp2"/></xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Rate End -->
      
                           <!-- Debit Account Start -->
                                                               <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_DEBIT_ACCOUNT</xsl:with-param>
                                                <xsl:with-param name="name">deb_accnt_treasury_bills</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="deb_accnt_treasury_bills_act_name"/></xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>                    
                          
                           <!-- Debit Account End --> 
                           
                           <!-- Unified Code Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_Unified_Code_KM</xsl:with-param>
                                                <xsl:with-param name="name">unif_code_treasury_bills</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="unif_code_treasury_bills"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                                         <!-- Unified Code End -->
                           
                           
                           <!-- Book Keeper Name Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_Book_Keeper_Name_KM</xsl:with-param>
                                                <xsl:with-param name="name">book_keep_name_treasury_bills</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="book_keep_name_treasury_bills"/>
                                                <xsl:value-of select="book_keep_name_line2_treasury_bills"/>
                                                </xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                                               
                                               
                                         <!-- Book Keeper Name End -->
                           
                           <!-- Book Keeper Unified Code Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_Book_Keeper_Unified_KM</xsl:with-param>
                                                <xsl:with-param name="name">book_keep_code_treasury_bills</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="book_keep_code_treasury_bills"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                                               
                                         <!-- Book Keeper Unified Code End -->
                                         
                                  <!-- Treasury Bond Email Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
                                                <xsl:with-param name="name">email_fx_bond_auc</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="email_fx_bond_auc"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Treasury Bond Email End -->
                                         
                                          <!-- Tel Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
                                                <xsl:with-param name="name">tel_fx_bond_auc</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="tel_fx_bond_auction"/></xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Tel End -->    
                                         
                                         
                                         <!-- Treasury Bond Remarks Start-->
                                         <xsl:call-template name="textarea-field">
                                                <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
                                                 <xsl:with-param name="name">remarks_bond_auc_treasury_bills</xsl:with-param>
                                                 <xsl:with-param name="value"><xsl:value-of select="remarks_bond_auc_treasury_bills"/></xsl:with-param>
                                               <xsl:with-param name="cols">35</xsl:with-param>
                                                 <xsl:with-param name="maxlength">140</xsl:with-param>
                                                 <xsl:with-param name="rows">4</xsl:with-param>
                                                       
                                                                         </xsl:call-template>   
                                                <!-- Remarks End -->
                           
</xsl:with-param>

                     </xsl:call-template>
                     </xsl:if>
                     </div>
</xsl:template>
<!-- Secure Email Fixed Income Treasury Bonds End -->
</xsl:stylesheet>
  

