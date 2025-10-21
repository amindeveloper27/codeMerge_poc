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
	     
	
 <!-- Secure Email EDIT Fixed Income Treasury Bonds Secondary Market Start -->
<xsl:template name="treasury_bonds_secondary">

<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='edit'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              </xsl:if>
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bills_Secondary</xsl:with-param>
                     <xsl:with-param name="content">   
                     
                     <div id="PIDD_DISCLAIMER" class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE</xsl:with-param>
			</xsl:call-template>	      				
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_TREASURY_BILL_SECONDARY_BONDS</xsl:with-param>
			</xsl:call-template>
			
		 	</div>
		 	
		 					<!-- Issue Date  Start-->                              
				           <xsl:call-template name="business-date-field">
				           <xsl:with-param name="label">ISS_DATE</xsl:with-param>
				           <xsl:with-param name="name">date_issue_tbonds_sec</xsl:with-param>
				           <xsl:with-param name="size">10</xsl:with-param>
				           <xsl:with-param name="maxsize">10</xsl:with-param>
				           <xsl:with-param name="required">Y</xsl:with-param>
				           <xsl:with-param name="value"><xsl:value-of select="date_issue_tbonds_sec"/></xsl:with-param>                                                          
				           <xsl:with-param name="fieldsize">small</xsl:with-param>
				           </xsl:call-template>
                           <!-- Issue Date End -->  
               
                           
                           <!-- Settlement Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
                           <xsl:with-param name="name">date_settle</xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Settlement Date End -->
                           
                              <!-- Maturity Date Start-->                            
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
                           <xsl:with-param name="name">maturity_date_bond_type</xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="value"><xsl:value-of select="date_maturity"/></xsl:with-param>                                                       
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Maturity Date End -->
                            
                           <!-- Deal Date  Start-->                              
				           <xsl:call-template name="business-date-field">
				           <xsl:with-param name="label">DEAL_DATE_TBONDS</xsl:with-param>
				           <xsl:with-param name="name">date_deal_tbonds_sec</xsl:with-param>
				           <xsl:with-param name="size">10</xsl:with-param>
				           <xsl:with-param name="maxsize">10</xsl:with-param>
				           <xsl:with-param name="required">Y</xsl:with-param>
				           <xsl:with-param name="value"><xsl:value-of select="date_deal_tbonds_sec"/></xsl:with-param>                                                          
				           <xsl:with-param name="fieldsize">small</xsl:with-param>
				           </xsl:call-template>
                           <!-- Deal Date End --> 
                           
                           <!-- Bonds Secondary DropDown Sell / Buye Type Start -->
                     <xsl:call-template name="select-field">
       <xsl:with-param name="label">xsl_Select_sb</xsl:with-param>
       <xsl:with-param name="name">select_sb</xsl:with-param>
       
       <xsl:with-param name="options">
              <xsl:choose>
                     <xsl:when test="$displaymode='edit'">
                           <option value="Sell">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_SELL_SECONDARY')"/>
                           </option>
                           <option value="Buy">
                                  <xsl:value-of select="localization:getGTPString($language, 'XSL_BUY_SECONDARY')"/>
                           </option>
                           
                     </xsl:when>
                     <xsl:otherwise>
                           <!-- 
                                  In view mode the localized value of the selected option should be displayed
                           -->
                           <xsl:choose>
                                  <xsl:when test="Select_sb = 'menu1'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_1')"/></xsl:when>
                                  <xsl:when test="Select_sb = 'menu2'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_2')"/></xsl:when>
                                  <xsl:when test="Select_sb = 'menu3'"><xsl:value-of select="localization:getGTPString($language, 'XSL_MENU_3')"/></xsl:when>
                           </xsl:choose>
                     </xsl:otherwise>
              </xsl:choose>
       </xsl:with-param>

       <xsl:with-param name="required">Y</xsl:with-param>
</xsl:call-template>
<!-- Bonds Secondary DropDown Sell / Buye Type End -->  
                   
<!-- Face Value Startmus -->

                       
                      
                      <xsl:call-template name="amt-details-custom">
                            <xsl:with-param name="prefix">face_value_secondary_bond</xsl:with-param>
                            <xsl:with-param name="name">face_value_secondary_bonds</xsl:with-param>
                            <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
                             <xsl:with-param name="show-button">N</xsl:with-param>
                             <xsl:with-param name="editable">N</xsl:with-param>
                             <xsl:with-param name="currency-readonly">Y</xsl:with-param>
                         </xsl:call-template>
                   <!-- Face Value End-->
                   
                   <!-- Rate Start -->
                                <!-- <xsl:call-template name="input-field-customize">
                                <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
                                <xsl:with-param name="name">deb_accnt</xsl:with-param>
                                <xsl:with-param name="required">Y</xsl:with-param>
                                <xsl:with-param name="type">sixdec</xsl:with-param>
                               <xsl:with-param name="maxsize">34</xsl:with-param>
                               </xsl:call-template> -->
                         
                         <!-- Rate End -->
                         
                                            <!-- Debit Account Start -->
                             
                             
                    <xsl:call-template name="user-account-field">
						<xsl:with-param name="label">xsl_debit_credit-acc_mkt_req</xsl:with-param>
						<xsl:with-param name="name">deb_accnt_secondary_bonds</xsl:with-param>
						<xsl:with-param name="entity-field">entity</xsl:with-param>
						<xsl:with-param name="show-product-types">N</xsl:with-param>
						<xsl:with-param name="product_types">FT:INT</xsl:with-param>
						<xsl:with-param name="product-types-required">Y</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param>						    
					</xsl:call-template>
                             <!-- Debit Account End -->

<!-- Credit Account Startmusa -->
                             
                     <!-- <xsl:call-template name="user-account-field">
						<xsl:with-param name="label">xsl_credit-acc_mkt_req</xsl:with-param>
						<xsl:with-param name="name">cred_accnt</xsl:with-param>
						<xsl:with-param name="entity-field">entity</xsl:with-param>
						<xsl:with-param name="show-product-types">N</xsl:with-param>
						<xsl:with-param name="product_types">FT:INT</xsl:with-param>
						<xsl:with-param name="product-types-required">Y</xsl:with-param>
						<xsl:with-param name="required">Y</xsl:with-param>						    
					</xsl:call-template>   -->      
<!-- Credit Account End -->

             
                           
                           
                           
       <!-- Unified Code Start -->
	<xsl:call-template name="input-field">
		<xsl:with-param name="label">XSL_Unified_Code_KM</xsl:with-param>
		<xsl:with-param name="name">unif_code_bonds_secondary</xsl:with-param>
		<xsl:with-param name="maxsize">35</xsl:with-param>				
		<xsl:with-param name="required">Y</xsl:with-param>
	</xsl:call-template>
	<!-- Unified Code End -->
            
                           
               <!-- Book Keeper Name Start -->
                                    <xsl:call-template name="input-field">
                                    <xsl:with-param name="label">XSL_Book_Keeper_Name_KM</xsl:with-param>
                                    <xsl:with-param name="name">book_keep_name_bonds_secondary</xsl:with-param>
                                   <xsl:with-param name="maxsize">34</xsl:with-param>
                                   <xsl:with-param name="required">Y</xsl:with-param>
                                   </xsl:call-template>
                                   
                                   <xsl:call-template name="input-field">
                                    <xsl:with-param name="name">book_keep_name_line2_secondary_bond</xsl:with-param>
                                   <xsl:with-param name="maxsize">34</xsl:with-param>
                                    </xsl:call-template>
                             <!-- Book Keeper Name End -->
               
               <!-- Book Keeper Unified Code Start -->
                       <xsl:call-template name="input-field-customize">
                       <xsl:with-param name="label">XSL_Book_Keeper_Unified_KM</xsl:with-param>
                       <xsl:with-param name="name">book_keep_code_bonds_secondary</xsl:with-param>
                      <xsl:with-param name="maxsize">34</xsl:with-param>
                      <xsl:with-param name="required">Y</xsl:with-param>
                        <xsl:with-param name="type">sixdec</xsl:with-param>
                      </xsl:call-template>
                                   
                 <!-- Book Keeper Unified Code End -->                  
                           
                           <div class="customNotes">
			<xsl:call-template name="simple-disclaimer">
				<xsl:with-param name="label">XSL_FIXED_INCOME_EGP_NOTE_4</xsl:with-param>
			</xsl:call-template>
			</div>
			
			
                           
       <!-- Email Start -->
                       <xsl:call-template name="input-field">
                       <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
                       <xsl:with-param name="name">email_fx_bond_auc_bonds_secondary</xsl:with-param>
                      <xsl:with-param name="maxsize">34</xsl:with-param>
                      </xsl:call-template>
                
                <!-- Email End -->
                
                <!-- Tel Start -->
                       <xsl:call-template name="input-field">
                       <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
                       <xsl:with-param name="name">tel_fx_bond_auc_sec</xsl:with-param>
                       <xsl:with-param name="required">Y</xsl:with-param>
                      <xsl:with-param name="maxsize">34</xsl:with-param>
                      </xsl:call-template>
                
                <!-- Tel End -->

                <!-- Remarks Start-->
                <xsl:call-template name="textarea-field">
                       <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
                     <xsl:with-param name="name">remarks_bond_auc</xsl:with-param>
                      <xsl:with-param name="cols">35</xsl:with-param>
                      <xsl:with-param name="maxlength">140</xsl:with-param>
                      <xsl:with-param name="rows">4</xsl:with-param>    
                     
                     
                              
                       </xsl:call-template>   
                       <!-- Remarks End -->              
  
                           
                     </xsl:with-param>
                     </xsl:call-template>
                     </div>
                     
       
</xsl:template>
<!-- Secure Email EDIT Fixed Income Treasury Bonds Secondary Market End -->


<!-- Secure Email VIEW Fixed Income Treasury Bonds Secondary Market Start -->
<xsl:template name="treasury_bonds_secondary_view">

<div id="request-details" class="widgetContainer">
              <xsl:if test="$displaymode='view' and sub_product_code = 'TBSO'">
                     <xsl:attribute name="style">display:block</xsl:attribute>
              
              <xsl:call-template name="fieldset-wrapper">
                     <xsl:with-param name="legend">XSL_HEADER_DETAILS_Treasury_Bonds_Secondary</xsl:with-param>
                     <xsl:with-param name="content">   
                     <xsl:call-template name="business-date-field">
				           <xsl:with-param name="label">ISS_DATE</xsl:with-param>
				           <xsl:with-param name="name">date_issue_tbonds_sec</xsl:with-param>
				           <xsl:with-param name="size">10</xsl:with-param>
				           <xsl:with-param name="maxsize">10</xsl:with-param>
				           <xsl:with-param name="required">Y</xsl:with-param>
				           <xsl:with-param name="value"><xsl:value-of select="date_issue_tbonds_sec"/></xsl:with-param>                                                          
				           <xsl:with-param name="fieldsize">small</xsl:with-param>
				           </xsl:call-template>
				           
                     <!-- Maturity Date Start-->                            
                       <xsl:call-template name="business-date-field">
                       <xsl:with-param name="label">MATURITY_DATE</xsl:with-param>
                       <xsl:with-param name="name">maturity_date_bond_type</xsl:with-param>
                       <xsl:with-param name="size">10</xsl:with-param>
                       <xsl:with-param name="maxsize">10</xsl:with-param>
                       <xsl:with-param name="required">Y</xsl:with-param>
                       <xsl:with-param name="value"><xsl:value-of select="maturity_date_bond_type"/></xsl:with-param>                                                       
                       <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Maturity Date End --> 
                           
                           <!-- Settlement Date  Start-->                                
                           <xsl:call-template name="business-date-field">
                           <xsl:with-param name="label">xsl_Settle_date</xsl:with-param>
                           <xsl:with-param name="name">date_settle</xsl:with-param>
                           <xsl:with-param name="value"><xsl:value-of select="date_settle"/></xsl:with-param>
                           <xsl:with-param name="size">10</xsl:with-param>
                           <xsl:with-param name="maxsize">10</xsl:with-param>
                           <xsl:with-param name="required">Y</xsl:with-param>
                           <xsl:with-param name="fieldsize">small</xsl:with-param>
                           </xsl:call-template>
                           <!-- Settlement Date End -->
                           
                           <!-- Deal Date  Start-->                              
				           <xsl:call-template name="business-date-field">
				           <xsl:with-param name="label">DEAL_DATE_TBONDS</xsl:with-param>
				           <xsl:with-param name="name">date_deal_tbonds_sec</xsl:with-param>
				           <xsl:with-param name="size">10</xsl:with-param>
				           <xsl:with-param name="maxsize">10</xsl:with-param>
				           <xsl:with-param name="required">Y</xsl:with-param>
				           <xsl:with-param name="value"><xsl:value-of select="date_deal_tbonds_sec"/></xsl:with-param>                                                          
				           <xsl:with-param name="fieldsize">small</xsl:with-param>
				           </xsl:call-template>
                           <!-- Deal Date End --> 
       							                    
       								<!-- Face Value Startmus -->

                                       
                                      
                                      <xsl:call-template name="amt-details-custom">
                                            <xsl:with-param name="prefix">face_value_secondary_bond</xsl:with-param>
                                            <xsl:with-param name="name">face_value_secondary_bonds</xsl:with-param>
                                            <xsl:with-param name="value"><xsl:value-of select="face_value_secondary_bonds"/></xsl:with-param>
                                            <xsl:with-param name="label">XSL_FACE_VALUE_KM</xsl:with-param>
                                         </xsl:call-template>
                                                                                         <!-- Face Value End-->
                                                                                         
                                                                                         <!-- Rate Start -->
                                                <!-- <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_DETAILS_PO_ADJUSTMENT_RATE</xsl:with-param>
                                                <xsl:with-param name="name">deb_accnt</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="deb_accnt"/></xsl:with-param>
                                                <xsl:with-param name="required">Y</xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template> -->
                                         
                                         <!-- Rate End -->
                                         
                                            <!-- Debit Account Start -->                                            
                             
                       					<xsl:call-template name="input-field">
                                         <xsl:with-param name="label">xsl_debit_credit-acc_mkt_req</xsl:with-param>
                                         <xsl:with-param name="name">deb_accnt_secondary_bonds</xsl:with-param>
                                         <xsl:with-param name="value"><xsl:value-of select="deb_accnt_secondary_bonds_act_name"/></xsl:with-param>
                                         <xsl:with-param name="required">Y</xsl:with-param>
                                        <xsl:with-param name="maxsize">34</xsl:with-param>
                                        </xsl:call-template>
                              
                             <!-- Debit Account End -->

							<!-- Credit Account Startmusa -->
                             			<!-- <xsl:call-template name="input-field">
                                         <xsl:with-param name="label">xsl_credit_acc_mkt_req</xsl:with-param>
                                         <xsl:with-param name="name">cred_accnt</xsl:with-param>
                                         <xsl:with-param name="value"><xsl:value-of select="cred_accnt_act_name"/></xsl:with-param>
                                        <xsl:with-param name="maxsize">34</xsl:with-param>
                                        </xsl:call-template> -->
                                        

						<!-- Bonds Secondary DropDown Sell / Buye Type Start -->
						
										<xsl:call-template name="input-field">
                                         <xsl:with-param name="label">xsl_Select_sb</xsl:with-param>
                                         <xsl:with-param name="name">select_sb</xsl:with-param>
                                         <xsl:with-param name="value"><xsl:value-of select="select_sb"/></xsl:with-param>
                                         <xsl:with-param name="required">Y</xsl:with-param>
                                        <xsl:with-param name="maxsize">34</xsl:with-param>
                                        </xsl:call-template>
                                      
                           
     					 <!-- Unified Code Start -->
                                         <xsl:call-template name="input-field">
                                         <xsl:with-param name="label">XSL_Unified_Code_KM</xsl:with-param>
                                         <xsl:with-param name="name">unif_code_bonds_secondary</xsl:with-param>
                                         <xsl:with-param name="value"><xsl:value-of select="unif_code_bonds_secondary"/></xsl:with-param>
                                        <xsl:with-param name="maxsize">34</xsl:with-param>
                                        <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                           
                           
                           <!-- Book Keeper Name Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_Book_Keeper_Name_KM</xsl:with-param>
                                                <xsl:with-param name="name">book_keep_name_bonds_secondary</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="book_keep_name_bonds_secondary"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                                               
                                               <xsl:call-template name="input-field">
                                                <xsl:with-param name="name">book_keep_name_line2_secondary_bond</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="book_keep_name_line2_secondary_bond"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                                </xsl:call-template>
                                        
                           
                           	<!-- Book Keeper Unified Code Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_Book_Keeper_Unified_KM</xsl:with-param>
                                                <xsl:with-param name="name">book_keep_code_bonds_secondary</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="book_keep_code_bonds_secondary"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               <xsl:with-param name="required">Y</xsl:with-param>
                                               </xsl:call-template>
                                               
                                         <!-- Book Keeper Unified Code End -->                  
                           
                           
       <!-- Email Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_COLLABORATION_TASK_EMAIL</xsl:with-param>
                                                <xsl:with-param name="name">email_fx_bond_auc_bonds_secondary</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="email_fx_bond_auc_bonds_secondary"/></xsl:with-param>
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                         <!-- Email End -->
                                         
                                         <!-- Tel Start -->
                                                <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_FO_COMMON_PHONE</xsl:with-param>
                                                <xsl:with-param name="name">tel_fx_bond_auc_sec</xsl:with-param>
                                                <xsl:with-param name="value"><xsl:value-of select="tel_fx_bond_auc_sec"/></xsl:with-param>                                                
                                               <xsl:with-param name="maxsize">34</xsl:with-param>
                                               </xsl:call-template>
                                         
                                       

                                         <!-- Remarks Start-->
                                         <xsl:call-template name="input-field">
                                                <xsl:with-param name="label">XSL_REMARKS_KM</xsl:with-param>    
                                                 <xsl:with-param name="name">remarks_bond_auc</xsl:with-param>
                                                 <xsl:with-param name="value"><xsl:value-of select="remarks_bond_auc"/></xsl:with-param>                                                 
                                         </xsl:call-template>   
                                        
                           
                     </xsl:with-param>
                     </xsl:call-template>
                     </xsl:if>
                     </div>
                     
       
</xsl:template>
<!-- Secure Email VIEW Fixed Income Treasury Bonds Secondary Market End -->

</xsl:stylesheet>
  

