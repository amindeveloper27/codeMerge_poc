<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates that are common to all SWIFT 2018 format Letter of Credit forms (i.e. LC, SI, EL, SR) are defined in this xsl

Copyright (c) 2017-2018 Finastra ,
All Rights Reserved. 

version:   1.0
date:      11/09/2017
author:    Avilash Ghosh
email:     avilash.ghosh@misys.com
##########################################################
-->
<!DOCTYPE xsl:stylesheet [
  <!ENTITY nbsp "&#160;">
]>
<xsl:stylesheet 
  version="1.0" 
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  xmlns:xd="http://www.pnp-software.com/XSLTdoc"
  xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
  xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
  xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
  xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools"
  xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
  exclude-result-prefixes="localization utils security defaultresource">

  <xsl:template name="lc-amt-details-swift2018">
   <xsl:param name="override-product-code" select="$lowercase-product-code"/>
   <xsl:param name="show-form-lc">Y</xsl:param>
   <xsl:param name="show-variation-drawing">Y</xsl:param>
   <xsl:param name="show-bank-confirmation">N</xsl:param>
   <xsl:param name="show-outstanding-amt">N</xsl:param>
   <xsl:param name="show-liability-amt">N</xsl:param>
   <xsl:param name="show-available-amt">N</xsl:param>
   <xsl:param name="show-standby">Y</xsl:param>
   <xsl:param name="show-revolving">N</xsl:param>
   <xsl:param name="show-amt">Y</xsl:param>
   <xsl:param name="show-form-lc-irv">N</xsl:param>
   <xsl:param name="transferable">N</xsl:param>
   <xsl:param name="disable-standby-flag">N</xsl:param>
   

   <xsl:call-template name="fieldset-wrapper">
    <xsl:with-param name="legend">XSL_HEADER_AMOUNT_CONFIRMATION_DETAILS</xsl:with-param>
    <xsl:with-param name="content">
         <xsl:if test="$show-form-lc-irv='Y'">
         	<xsl:call-template name="multioption-group">
     			<xsl:with-param name="group-label">XSL_AMOUNTDETAILS_FORM_LABEL</xsl:with-param>
        		<xsl:with-param name="content"> 
          		<xsl:call-template name="checkbox-field">
          		 	<xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_IRREVOCABLE</xsl:with-param>
           		 	<xsl:with-param name="name">irv_flag</xsl:with-param>
           			 <xsl:with-param name="readonly">Y</xsl:with-param>
            	</xsl:call-template>
		   		</xsl:with-param>
		   </xsl:call-template>
     	</xsl:if>
     <!-- Form of LC Checkboxes. -->
     <div id="lc-amt-details">

     <xsl:if test="$show-form-lc='Y'">
       <xsl:call-template name="multioption-group">
        <xsl:with-param name="group-label">XSL_AMOUNTDETAILS_FORM_LABEL</xsl:with-param>
        <xsl:with-param name="content">
          <xsl:choose>
          	<xsl:when test="$displaymode='view'">
	          	<xsl:choose>
	          		<xsl:when test="irv_flag = 'N'">
	          			<xsl:call-template name="input-field">
	          				<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_FORM_REVOCABLE')"/>
	          			</xsl:call-template>
	           		</xsl:when>
	           		<xsl:otherwise>
	          			<xsl:call-template name="input-field">
	          				<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_FORM_IRREVOCABLE')"/>
	          			</xsl:call-template>
	          			&nbsp;
	           		</xsl:otherwise>
	         	</xsl:choose>
          	</xsl:when>
          	<xsl:otherwise>
          		<xsl:call-template name="checkbox-field">
		           <xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_IRREVOCABLE</xsl:with-param>
		           <xsl:with-param name="name">irv_flag</xsl:with-param>
		           <xsl:with-param name="readonly">Y</xsl:with-param>
          		</xsl:call-template>
          	</xsl:otherwise>
          </xsl:choose>
          <xsl:choose>
           <xsl:when test="$transferable='Y'">
				<xsl:call-template name="hidden-field">
    				<xsl:with-param name="name">ntrf_flag</xsl:with-param>  
    				<xsl:with-param name="value">
     					<xsl:choose>
      						<xsl:when test="ntrf_flag[.='']">Y</xsl:when>
      						<xsl:otherwise>
      							<xsl:value-of select="ntrf_flag"></xsl:value-of>
      						</xsl:otherwise>
     					</xsl:choose>
    				</xsl:with-param> 				
   		  		</xsl:call-template>
   		  		
           		<xsl:call-template name="checkbox-field">
            		<xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_TRANSFERABLE</xsl:with-param>
            		<xsl:with-param name="name">trf_flag</xsl:with-param>
					<xsl:with-param name="value">
     					<xsl:choose>
      						<xsl:when test="ntrf_flag='N'">Y</xsl:when>
      						<xsl:otherwise>N</xsl:otherwise>
     					</xsl:choose>
    				</xsl:with-param>
           		</xsl:call-template>          		
           </xsl:when>
           <xsl:otherwise>
           	<xsl:choose>
           		<xsl:when test="$displaymode='view'">
					<xsl:choose>
           				<xsl:when test="ntrf_flag[. = 'N']">
          					<xsl:call-template name="input-field">
	          					<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_FORM_TRANSFERABLE')"/>
          					</xsl:call-template>
          					&nbsp;
           				</xsl:when>
           				<xsl:otherwise>
           					<xsl:call-template name="input-field">
	          					<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_FORM_NON_TRANSFERABLE')"/>
          					</xsl:call-template>
          					&nbsp;
           				</xsl:otherwise>
           			</xsl:choose>
				</xsl:when>
				<xsl:otherwise>
					<xsl:call-template name="checkbox-field">
           				<xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_NON_TRANSFERABLE</xsl:with-param>
           				<xsl:with-param name="name">ntrf_flag</xsl:with-param>
           				<xsl:with-param name="value">
	     					<xsl:choose>
	      						<xsl:when test="ntrf_flag[.='']">Y</xsl:when>
	      						<xsl:otherwise>
	      							<xsl:value-of select="ntrf_flag"></xsl:value-of>
	      						</xsl:otherwise>
	     					</xsl:choose>
    					</xsl:with-param> 
          			</xsl:call-template>
				</xsl:otherwise>
			</xsl:choose>
           </xsl:otherwise>
          </xsl:choose>
	  <xsl:if test="$swift2019Enabled and ($product-code = 'SI' or $product-code = 'SR' or ($product-code = 'LC' and sub_tnx_stat_code[.=''] and security:isBank($rundata))) and $displaymode='edit'">        
	   <xsl:call-template name="row-wrapper">
			<xsl:with-param name="id">transfer_condition</xsl:with-param>
			<xsl:with-param name="label">TRANSFER_CONDITION</xsl:with-param>
			<xsl:with-param name="type">textarea</xsl:with-param>
			<xsl:with-param name="content">
			 <xsl:call-template name="textarea-field">
			  <xsl:with-param name="name">narrative_transfer_conditions</xsl:with-param>
			  <xsl:with-param name="messageValue"><xsl:value-of select="narrative_transfer_conditions/text"/></xsl:with-param>
			  <xsl:with-param name="phrase-params">{'category':'48'}</xsl:with-param>
			  <xsl:with-param name="rows">12</xsl:with-param>
			  <xsl:with-param name="cols">65</xsl:with-param>
			  <xsl:with-param name="maxlines">12</xsl:with-param>
			  <xsl:with-param name="swift-validate">Y</xsl:with-param>
			  	<xsl:with-param name="disabled">
					<xsl:choose>
						<xsl:when test="ntrf_flag[.='N'] or ntrf_flag[.='']">N</xsl:when>
						<xsl:otherwise>Y</xsl:otherwise>
					</xsl:choose>
				</xsl:with-param>
			</xsl:call-template>
			</xsl:with-param>
		</xsl:call-template>
	  </xsl:if>          
         <xsl:if test="stnd_by_lc_flag='Y' and $displaymode='view' and $product-code != 'SI'">
         	<xsl:call-template name="input-field">
     		<xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_FORM_STAND_BY')"/>
        </xsl:call-template> 
        &nbsp;
         </xsl:if>
	
		<div id = "standByLcFlagDetails">
			<!-- Display the standby checkbox if this is an LC -->
          <xsl:if test="$show-standby='Y' and $displaymode='edit' and $product-code != 'SI'">
           <xsl:call-template name="checkbox-field">
            <xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_STAND_BY</xsl:with-param>
            <xsl:with-param name="name">stnd_by_lc_flag</xsl:with-param>
            <xsl:with-param name="disabled"><xsl:value-of select="$disable-standby-flag"/></xsl:with-param>
             <xsl:with-param name="value">
 					<xsl:choose>
  						<xsl:when test="stnd_by_lc_flag[.='Y']">Y</xsl:when>
  						<xsl:when test="stnd_by_lc_flag[.=''] or stnd_by_lc_flag[.='N']">N</xsl:when>
 					</xsl:choose>
    		</xsl:with-param>
           </xsl:call-template>
          </xsl:if>
		</div>
          
          
          <xsl:if test="revolving_flag='Y' and $displaymode='view'">
          <xsl:call-template name="input-field">
            <xsl:with-param name="value" select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_FORM_REVOLVING')"/>
          </xsl:call-template>
          </xsl:if>
          
          <xsl:if test="$show-revolving='Y' and $displaymode='edit'">
           <xsl:call-template name="checkbox-field">
            <xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_REVOLVING</xsl:with-param>
            <xsl:with-param name="name">revolving_flag</xsl:with-param>
            <xsl:with-param name="value"><xsl:value-of select="revolving_flag"/></xsl:with-param>
           </xsl:call-template>
          </xsl:if>
	<!--CIB Customization-->
	  <xsl:choose>
		<xsl:when test="$displaymode='view'">
			<xsl:call-template name="checkbox-field">
				<xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_OPERATIVE</xsl:with-param>
				<xsl:with-param name="name">operative_flag</xsl:with-param>
				<xsl:with-param name="checked">N</xsl:with-param>
			</xsl:call-template>
		</xsl:when>
		<xsl:otherwise>
			<xsl:call-template name="checkbox-field">
				<xsl:with-param name="label">XSL_AMOUNTDETAILS_FORM_OPERATIVE</xsl:with-param>
				<xsl:with-param name="name">operative_flag</xsl:with-param>
			</xsl:call-template>
		</xsl:otherwise>
	  </xsl:choose>
        </xsl:with-param>
       </xsl:call-template>
       
       <xsl:if test="$swift2019Enabled and ($product-code = 'SI' or $product-code = 'SR' or $product-code = 'LC') and $displaymode='view'"> 
			<xsl:if test="$displaymode='view' and ntrf_flag[.!=''] and ntrf_flag[.='N'] and narrative_transfer_conditions/text[.!='']">
				<xsl:call-template name="big-textarea-wrapper-narrative">
					<xsl:with-param name="label">TRANSFER_CONDITION</xsl:with-param>
					<xsl:with-param name="content">			
						<xsl:value-of select="narrative_transfer_conditions/text" />
					</xsl:with-param>
				</xsl:call-template>	
			</xsl:if>
		</xsl:if>
       <!-- Confirmation Instructions Radio Buttons -->
       <xsl:call-template name="multioption-group">
        <xsl:with-param name="group-label">XSL_AMOUNTDETAILS_CFM_INST_LABEL</xsl:with-param>
        <xsl:with-param name="content">
          <xsl:apply-templates select="cfm_inst_code"/>
        </xsl:with-param>
       </xsl:call-template>
      <!-- Requested Confirmation Party details -->
      <xsl:choose>
    	<xsl:when test="($product-code = 'EL' or $product-code = 'SR') and $displaymode ='edit'">
    	<div id="requested-conf-party" style="display:none;">
        <xsl:call-template name="select-field">
           <xsl:with-param name="label">XSL_CONFDETAILS_REQUESTED_CONFIRMATION_PARTY</xsl:with-param>
           <xsl:with-param name="name">req_conf_party_flag</xsl:with-param>
           <xsl:with-param name="required">Y</xsl:with-param>
           <xsl:with-param name="options">         
	            <option value="Advising Bank">
	             <xsl:value-of select="localization:getGTPString($language, 'XSL_SELECT_REQUESTED_CONFIRMATION_PARTY_ADVISING')"/>
	            </option>
	            <option value="Advise Thru Bank">
	             <xsl:value-of select="localization:getGTPString($language, 'XSL_SELECT_REQUESTED_CONFIRMATION_PARTY_ADVISE_THRU')"/>
	            </option>
	            <option value="Other">
	             <xsl:value-of select="localization:getGTPString($language, 'XSL_SELECT_REQUESTED_CONFIRMATION_PARTY_OTHER')"/>
	            </option>
           </xsl:with-param>
          </xsl:call-template>
         </div>
         <xsl:call-template name="requestedConfirmationPartyBankDetails"></xsl:call-template>   
         </xsl:when>
         <xsl:when test="($product-code = 'EL' or $product-code = 'SR') and $displaymode ='view'">
         <xsl:call-template name="select-field">
          <xsl:with-param name="label">XSL_CONFDETAILS_REQUESTED_CONFIRMATION_PARTY</xsl:with-param>
       
           <xsl:with-param name="options">
         	<xsl:choose>
        		<xsl:when test="req_conf_party_flag[. = 'Advising Bank']"><xsl:value-of select="localization:getGTPString($language, 'XSL_SELECT_REQUESTED_CONFIRMATION_PARTY_ADVISING')"/></xsl:when>
        		<xsl:when test="req_conf_party_flag[. = 'Advise Thru Bank']"><xsl:value-of select="localization:getGTPString($language, 'XSL_SELECT_REQUESTED_CONFIRMATION_PARTY_ADVISE_THRU')"/></xsl:when>
         		<xsl:when test="req_conf_party_flag[. = 'Other']"><xsl:value-of select="localization:getGTPString($language, 'XSL_SELECT_REQUESTED_CONFIRMATION_PARTY_OTHER')"/></xsl:when>			
         	</xsl:choose>
         	</xsl:with-param>       
         </xsl:call-template>
         <xsl:if test="req_conf_party_flag[. != 'Advising Bank']"> 
         <xsl:apply-templates select="requested_confirmation_party">
     			 <xsl:with-param name="theNodeName">requested_confirmation_party</xsl:with-param>    		 
       	 </xsl:apply-templates> 
        <xsl:call-template name="input-field">
			<xsl:with-param name="label">XSL_PARTIESDETAILS_BIC_CODE</xsl:with-param>
			<xsl:with-param name="name">requested_confirmation_party_iso_code</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="requested_confirmation_party/iso_code"/> </xsl:with-param>
	   </xsl:call-template>
	   </xsl:if>
       </xsl:when>
      </xsl:choose>
      </xsl:if>

      <!-- Bank's Confirmation -->
      <xsl:if test="$show-bank-confirmation='Y'">
       <xsl:call-template name="multioption-group">
        <xsl:with-param name="group-label">XSL_AMOUNTDETAILS_CFM_FLAG_LABEL</xsl:with-param>
        <xsl:with-param name="content">
         <xsl:call-template name="radio-field">
          <xsl:with-param name="label">XSL_YES</xsl:with-param>
          <xsl:with-param name="name">cfm_flag</xsl:with-param>
          <xsl:with-param name="id">cfm_flag_1</xsl:with-param>
          <xsl:with-param name="value">Y</xsl:with-param>
         </xsl:call-template>
         <xsl:call-template name="radio-field">
          <xsl:with-param name="label">XSL_NO</xsl:with-param>
          <xsl:with-param name="name">cfm_flag</xsl:with-param>
          <xsl:with-param name="id">cfm_flag_2</xsl:with-param>
          <xsl:with-param name="value">N</xsl:with-param>
         </xsl:call-template>
        </xsl:with-param>
       </xsl:call-template>
      </xsl:if>
      
      <!-- LC Currency and Amount -->
     <xsl:choose>
      <xsl:when test="tnx_type_code[.='03'] and tnx_stat_code[.!='04'] and $displaymode='view'">
      <xsl:choose>
      <xsl:when test="product_code[.='LC']">
       <xsl:call-template name="row-wrapper">
           <xsl:with-param name="label">
           		<xsl:choose>
		     		<xsl:when test="tnx_type_code[.='03']">XSL_AMOUNTDETAILS_NEW_LC_AMT_LABEL</xsl:when>
		     		<xsl:otherwise>XSL_AMOUNTDETAILS_LC_AMT_LABEL</xsl:otherwise>
		      	</xsl:choose>
		   </xsl:with-param>
           <xsl:with-param name="content"><div class="content">
             <xsl:value-of select="lc_cur_code"/><xsl:text> </xsl:text><xsl:value-of select="lc_amt"/>
           </div></xsl:with-param>
          </xsl:call-template>
      </xsl:when>
      <xsl:when test="product_code[.='SI']">
       <xsl:call-template name="row-wrapper">
           <xsl:with-param name="label">
           		<xsl:choose>
		     		<xsl:when test="tnx_type_code[.='03']">XSL_AMOUNTDETAILS_NEW_LC_AMT_LABEL</xsl:when>
		     		<xsl:otherwise>XSL_AMOUNTDETAILS_LC_AMT_LABEL</xsl:otherwise>
		      	</xsl:choose>
		   </xsl:with-param>
           <xsl:with-param name="content"><div class="content">
             <xsl:value-of select="lc_cur_code"/><xsl:text> </xsl:text><xsl:value-of select="lc_amt"/>
           </div></xsl:with-param>
          </xsl:call-template>
      </xsl:when>
      </xsl:choose>
      </xsl:when>
       <xsl:otherwise>
            
         <xsl:if test="$show-amt='Y' ">
       		<xsl:call-template name="currency-field">
       		<xsl:with-param name="label">
           		<xsl:choose>
		     		<xsl:when test="($product-code = 'LC' or $product-code = 'SI') and tnx_type_code[.='03']">XSL_AMOUNTDETAILS_NEW_LC_AMT_LABEL</xsl:when>
		     		<xsl:otherwise>XSL_AMOUNTDETAILS_LC_AMT_LABEL</xsl:otherwise>
		      	</xsl:choose>
		    </xsl:with-param>
       		<xsl:with-param name="product-code"><xsl:value-of select="$override-product-code"/></xsl:with-param>
       		<xsl:with-param name="required">Y</xsl:with-param>
		</xsl:call-template>
      	</xsl:if>
	<!-- CIB Customization Product code field -->
	<xsl:if test="product_code[.='EL']">
     <xsl:call-template name="select-field">
		<xsl:with-param name="label">XSL_OPERATIVE_FLAG</xsl:with-param>
		<xsl:with-param name="name">operative_select_flag</xsl:with-param>
		<!-- The product type values-->
		<xsl:with-param name="options">
			<xsl:choose>
				<xsl:when test="$displaymode='edit'">
					<option value="YES">
						<xsl:value-of select="localization:getGTPString($language, 'XSL_OPERATIVE_YES')"/>
					</option>
					<option value="NO">
						<xsl:value-of select="localization:getGTPString($language, 'XSL_OPERATIVE_NO')"/>
					</option>
				</xsl:when>
				<xsl:otherwise>
				<!-- 
				In view mode the localized value of the selected option should be displayed
				-->
					<xsl:choose>
						<xsl:when test="operative_select_flag = 'YES'"><xsl:value-of select="localization:getGTPString($language, 'XSL_OPERATIVE_YES')"/></xsl:when>
						<xsl:when test="operative_select_flag = 'NO'"><xsl:value-of select="localization:getGTPString($language, 'XSL_OPERATIVE_NO')"/></xsl:when>
					</xsl:choose>
				</xsl:otherwise>
			</xsl:choose>
    	</xsl:with-param>
       	 </xsl:call-template>
      	</xsl:if>
      </xsl:otherwise>      
     </xsl:choose> 
     
     <!-- Can show available amt field in the form. -->
      <!-- Also shown in consolidated view -->
      <xsl:if test="$show-available-amt='Y' or $displaymode='view'">
      
       <xsl:variable name="field-name"><xsl:value-of select="$override-product-code"/>_available_amt</xsl:variable>
       <xsl:variable name="field-cur-name"><xsl:value-of select="$override-product-code"/>_cur_code</xsl:variable>

       <xsl:call-template name="input-field">
        <xsl:with-param name="label">XSL_AMOUNTDETAILS_AVAILABLE_AMT_LABEL</xsl:with-param>
        <xsl:with-param name="type">amount</xsl:with-param>
        <xsl:with-param name="currency-value"><xsl:value-of select="//*[name()=$field-cur-name]"/></xsl:with-param>
        <xsl:with-param name="name"><xsl:value-of select="$field-name"/></xsl:with-param>
        <xsl:with-param name="size">20</xsl:with-param>
        <xsl:with-param name="appendClass">available</xsl:with-param>
        <xsl:with-param name="maxsize">15</xsl:with-param>
        <xsl:with-param name="fieldsize">small</xsl:with-param>
        <xsl:with-param name="swift-validate">N</xsl:with-param>
        <xsl:with-param name="required">Y</xsl:with-param>
        <xsl:with-param name="value">
         <xsl:variable name="field-value"><xsl:value-of select="//*[name()=$field-name]"/></xsl:variable>
         <xsl:variable name="curcode-field-name"><xsl:value-of select="$override-product-code"/>_cur_code</xsl:variable>
         <xsl:variable name="curcode-field-value"><xsl:value-of select="//*[name()=$curcode-field-name]"/></xsl:variable>
	      <xsl:if test="$field-value !=''">
	       <xsl:choose>
	        <xsl:when test="$displaymode='view'">
	         <xsl:value-of select="$curcode-field-value"></xsl:value-of>&nbsp;<xsl:value-of select="$field-value"></xsl:value-of>
	        </xsl:when>
	        <xsl:otherwise><xsl:value-of select="$field-value"/></xsl:otherwise>
	       </xsl:choose>
	      </xsl:if>
	    </xsl:with-param>
       </xsl:call-template>
      </xsl:if>
      
      
      <!-- Can show Liability amt field in the form. -->
      <!-- Also shown in consolidated view -->      
       <xsl:if test="$show-liability-amt='Y' or $displaymode='view' and security:isBank($rundata)">
       <xsl:variable name="field-name"><xsl:value-of select="$override-product-code"/>_liab_amt</xsl:variable>
       <xsl:variable name="field-cur-name"><xsl:value-of select="$override-product-code"/>_cur_code</xsl:variable>
       
       <xsl:call-template name="input-field">
        <xsl:with-param name="label">XSL_AMOUNTDETAILS_LIABILITY_AMT_LABEL</xsl:with-param>
        <xsl:with-param name="type">amount</xsl:with-param>
        <xsl:with-param name="currency-value"><xsl:value-of select="//*[name()=$field-cur-name]"/></xsl:with-param>
        <xsl:with-param name="name"><xsl:value-of select="$field-name"/></xsl:with-param>
        <xsl:with-param name="size">20</xsl:with-param>
        <xsl:with-param name="appendClass">outstanding</xsl:with-param>
        <xsl:with-param name="maxsize">15</xsl:with-param>
        <xsl:with-param name="fieldsize">small</xsl:with-param>
        <xsl:with-param name="swift-validate">N</xsl:with-param>
        <xsl:with-param name="required">Y</xsl:with-param>
        <xsl:with-param name="value">
         <xsl:variable name="field-value"><xsl:value-of select="//*[name()=$field-name]"/></xsl:variable>
         <xsl:variable name="curcode-field-name"><xsl:value-of select="$override-product-code"/>_cur_code</xsl:variable>
         <xsl:variable name="curcode-field-value"><xsl:value-of select="//*[name()=$curcode-field-name]"/></xsl:variable>
	      <xsl:if test="$field-value !=''">
	       <xsl:choose>
	        <xsl:when test="$displaymode='view'">
	         <xsl:value-of select="$curcode-field-value"></xsl:value-of>&nbsp;<xsl:value-of select="$field-value"></xsl:value-of>
	        </xsl:when>
	        <xsl:otherwise><xsl:value-of select="$field-value"/></xsl:otherwise>
	       </xsl:choose>
	      </xsl:if>
	    </xsl:with-param>
       </xsl:call-template>
      </xsl:if>
      
      <!-- Can show outstanding amt field in the form. -->
      <!-- Also shown in consolidated view -->
      <xsl:if test="$show-outstanding-amt='Y' or $displaymode='view'">
      
      
	<!--CIB Customization-->
       <xsl:variable name="field-name"><xsl:value-of select="$override-product-code"/>_liab_amt</xsl:variable>
       <xsl:variable name="field-cur-name"><xsl:value-of select="$override-product-code"/>_cur_code</xsl:variable>
       

       <xsl:call-template name="input-field">
        <xsl:with-param name="label">XSL_AMOUNTDETAILS_OS_AMT_LABEL</xsl:with-param>
        <xsl:with-param name="type">amount</xsl:with-param>
        <xsl:with-param name="currency-value"><xsl:value-of select="//*[name()=$field-cur-name]"/></xsl:with-param>
        <xsl:with-param name="name"><xsl:value-of select="$field-name"/></xsl:with-param>
        <xsl:with-param name="size">20</xsl:with-param>
        <xsl:with-param name="appendClass">outstanding</xsl:with-param>
        <xsl:with-param name="maxsize">15</xsl:with-param>
        <xsl:with-param name="fieldsize">small</xsl:with-param>
        <xsl:with-param name="swift-validate">N</xsl:with-param>
        <xsl:with-param name="required">Y</xsl:with-param>
        <xsl:with-param name="value">
         <xsl:variable name="field-value"><xsl:value-of select="//*[name()=$field-name]"/></xsl:variable>
         <xsl:variable name="curcode-field-name"><xsl:value-of select="$override-product-code"/>_cur_code</xsl:variable>
         <xsl:variable name="curcode-field-value"><xsl:value-of select="//*[name()=$curcode-field-name]"/></xsl:variable>
	      <xsl:if test="$field-value !=''">
	       <xsl:choose>
	        <xsl:when test="$displaymode='view'">
	         <xsl:value-of select="$curcode-field-value"></xsl:value-of>&nbsp;<xsl:value-of select="$field-value"></xsl:value-of>
	        </xsl:when>
	        <xsl:otherwise><xsl:value-of select="$field-value"/></xsl:otherwise>
	       </xsl:choose>
	      </xsl:if>
	    </xsl:with-param>
       </xsl:call-template>
      </xsl:if>
       <xsl:if test="security:isCustomer($rundata) and ($product-code='LC' or $product-code='SI') and defaultresource:getResource('PURCHASE_ORDER_ASSISTANT') = 'true'">
      <xsl:choose>
     <xsl:when test="$displaymode='edit'">
	      <xsl:call-template name="checkbox-field">
	       		<xsl:with-param name="label">XSL_PURCHASE_ORDER_ASSISTANT</xsl:with-param>
	       		<xsl:with-param name="name">po_activated</xsl:with-param>
		         <xsl:with-param name="value">
							<xsl:value-of select="po_activated"/>
				 </xsl:with-param>
	     </xsl:call-template>
	     </xsl:when>
	      <xsl:otherwise>
	       <xsl:if test="po_activated[. = 'Y'] and $displaymode='view'">
	        <xsl:call-template name="row-wrapper">
                     <xsl:with-param name="override-label">&nbsp;</xsl:with-param>
                      <xsl:with-param name="content">
                           <div class="content"><xsl:value-of select="localization:getGTPString($language, 'XSL_PURCHASE_ORDER_ASSISTANT')"/>
                            </div>
                   </xsl:with-param>
         </xsl:call-template>
	       </xsl:if>
	      </xsl:otherwise>
	     </xsl:choose>
     </xsl:if>
       <xsl:if test="security:isBank($rundata) and ($product-code='LC' or $product-code='SI')">
	       <xsl:if test="po_activated[. = 'Y'] and $displaymode='view'">
	        <xsl:call-template name="row-wrapper">
                     <xsl:with-param name="override-label">&nbsp;</xsl:with-param>
                      <xsl:with-param name="content">
                           <div class="content"><xsl:value-of select="localization:getGTPString($language, 'XSL_PURCHASE_ORDER_ASSISTANT')"/>
                            </div>
                   </xsl:with-param>
         </xsl:call-template>
	       </xsl:if>
     </xsl:if>
      <!-- Variation in drawing. -->
      <xsl:if test="$show-variation-drawing='Y' and (lc_type[.!='04'] or tnx_type_code[.!='01'])">
       <xsl:call-template name="label-wrapper">
        <xsl:with-param name="label">
        	 <xsl:choose>
	     		<xsl:when test="($product-code = 'LC' or $product-code = 'SI') and tnx_type_code[.='03']">XSL_AMOUNTDETAILS_NEW_TOL_LABEL</xsl:when>
	     		<xsl:otherwise>XSL_AMOUNTDETAILS_TOL_LABEL</xsl:otherwise>
	      	</xsl:choose>        
        </xsl:with-param>        
        <xsl:with-param name="content">
        <xsl:call-template name="hidden-field">
           	<xsl:with-param name="name">DrawingTolerence_spl</xsl:with-param>
           	<xsl:with-param name="value" select="defaultresource:getResource('TOLERANCE_WITH_NOTEXCEEDING')"/>
         </xsl:call-template>
         <!-- <div class="group-fields">  -->
         <xsl:if test="$displaymode='edit'">
		   <xsl:call-template name="input-field">
	           <xsl:with-param name="label">XSL_AMOUNTDETAILS_TOL_PSTV</xsl:with-param>
	           <xsl:with-param name="name">pstv_tol_pct</xsl:with-param>
	           <xsl:with-param name="type">integer</xsl:with-param>
	           <xsl:with-param name="fieldsize">x-small</xsl:with-param>
	           <xsl:with-param name="swift-validate">N</xsl:with-param>
	           <xsl:with-param name="override-constraints">{places:'0',min:0, max:99}</xsl:with-param>        
	           <xsl:with-param name="size">2</xsl:with-param>
	           <xsl:with-param name="maxsize">2</xsl:with-param>
	           <xsl:with-param name="content-after">%</xsl:with-param>
	           <xsl:with-param name="appendClass">block</xsl:with-param>
          </xsl:call-template>
          <xsl:call-template name="input-field">
	           <xsl:with-param name="label">XSL_AMOUNTDETAILS_TOL_NEG</xsl:with-param>
	           <xsl:with-param name="name">neg_tol_pct</xsl:with-param>
	           <xsl:with-param name="type">integer</xsl:with-param>
	           <xsl:with-param name="fieldsize">x-small</xsl:with-param>
	           <xsl:with-param name="swift-validate">N</xsl:with-param>
	           <xsl:with-param name="override-constraints">{places:'0',min:0, max:99}</xsl:with-param>
	           <xsl:with-param name="size">2</xsl:with-param>
	           <xsl:with-param name="maxsize">2</xsl:with-param>
	           <xsl:with-param name="content-after">%</xsl:with-param>
	           <xsl:with-param name="appendClass">block</xsl:with-param>
          </xsl:call-template>
        </xsl:if>           
        <xsl:if test="$displaymode='view' and pstv_tol_pct[.!='']">
          <xsl:call-template name="input-field">
           <xsl:with-param name="label">XSL_AMOUNTDETAILS_TOL_PSTV</xsl:with-param>
           <xsl:with-param name="name">pstv_tol_pct</xsl:with-param>
           <xsl:with-param name="type">number</xsl:with-param>
           <xsl:with-param name="fieldsize">x-small</xsl:with-param>
           <xsl:with-param name="swift-validate">N</xsl:with-param>
           <xsl:with-param name="override-constraints">{places:'0',min:0, max:99}</xsl:with-param>        
           <xsl:with-param name="size">2</xsl:with-param>
           <xsl:with-param name="maxsize">2</xsl:with-param>
           <xsl:with-param name="content-after">%</xsl:with-param>
           <xsl:with-param name="appendClass">block</xsl:with-param>
          </xsl:call-template>
       	</xsl:if>
        <xsl:if test="$displaymode='view' and neg_tol_pct[.!='']">
          <xsl:call-template name="input-field">
           <xsl:with-param name="label">XSL_AMOUNTDETAILS_TOL_NEG</xsl:with-param>
           <xsl:with-param name="name">neg_tol_pct</xsl:with-param>
           <xsl:with-param name="type">number</xsl:with-param>
           <xsl:with-param name="fieldsize">x-small</xsl:with-param>
           <xsl:with-param name="swift-validate">N</xsl:with-param>
           <xsl:with-param name="override-constraints">{places:'0',min:0, max:99}</xsl:with-param>
           <xsl:with-param name="size">2</xsl:with-param>
           <xsl:with-param name="maxsize">2</xsl:with-param>
           <xsl:with-param name="content-after">%</xsl:with-param>
           <xsl:with-param name="appendClass">block</xsl:with-param>
          </xsl:call-template>
        </xsl:if>
        <!--  <xsl:call-template name="select-field">
           <xsl:with-param name="label">
	            <xsl:choose>
		     		<xsl:when test="($product-code = 'LC' or $product-code = 'SI') and tnx_type_code[.='03']">XSL_AMOUNTDETAILS_NEW_TOL_MAX_CREDIT_LABEL</xsl:when>
		     		<xsl:otherwise>XSL_AMOUNTDETAILS_TOL_MAX_CREDIT_LABEL</xsl:otherwise>
		      	</xsl:choose> 
           </xsl:with-param>
           <xsl:with-param name="name">max_cr_desc_code</xsl:with-param>
           <xsl:with-param name="options">
            <xsl:choose>
             <xsl:when test="$displaymode='edit'">
                <option/>
	            <option value="3">
	             <xsl:value-of select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_TOL_MAX_CREDIT_NOTEXCEEDING')"/>
	            </option>
             </xsl:when>
            </xsl:choose>
           </xsl:with-param>
          </xsl:call-template> -->
        </xsl:with-param>
       </xsl:call-template>
       
       <!--  <xsl:if test="$displaymode='view' and max_cr_desc_code[.!='']">
          <xsl:call-template name="row-wrapper">
          <xsl:with-param name="label">XSL_AMOUNTDETAILS_TOL_LABEL</xsl:with-param>
          <xsl:with-param name="content"><div class="content">
			<xsl:value-of select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_TOL_MAX_CREDIT_LABEL')"/>
			<xsl:choose>
			<xsl:when test="max_cr_desc_code[. = '3']">
				<xsl:value-of select="localization:getGTPString($language, 'XSL_AMOUNTDETAILS_TOL_MAX_CREDIT_NOTEXCEEDING')"/>
			</xsl:when>
			</xsl:choose></div>
          </xsl:with-param>
          </xsl:call-template>
          </xsl:if> -->
       
      
       <!-- Charges borne by flags  -->
       <xsl:if test="open_chrg_brn_by_code !=''">
       	 <xsl:apply-templates select="open_chrg_brn_by_code">
	        <xsl:with-param name="node-name">open_chrg_brn_by_code</xsl:with-param>
	        <xsl:with-param name="label">XSL_CHRGDETAILS_ISS_LABEL</xsl:with-param>
	        
       	 </xsl:apply-templates>
       	  <xsl:call-template name="split_charges">
			<xsl:with-param name="name">open_chrg</xsl:with-param>
		   </xsl:call-template>
       </xsl:if>
       <xsl:if test="corr_chrg_brn_by_code !=''"> 
	       <xsl:apply-templates select="corr_chrg_brn_by_code">
	        <xsl:with-param name="node-name">corr_chrg_brn_by_code</xsl:with-param>
	        <xsl:with-param name="label">XSL_CHRGDETAILS_CORR_LABEL</xsl:with-param>
	        
	       </xsl:apply-templates>
	         <xsl:call-template name="split_charges">
			<xsl:with-param name="name">corr_chrg</xsl:with-param>
		   </xsl:call-template>
	       
       </xsl:if>
       <xsl:if test="((cfm_chrg_brn_by_code !='' or tnx_type_code[.='01']) or (($product-code = 'LC' or $product-code = 'SI' or $product-code = 'SR' or $product-code = 'EL') and tnx_type_code[.='03' or .='15'])) and $confirmationChargesEnabled and is_MT798[.='N']"> 
        <div id="cfm_chrg_brn_by_code_div" style="display:block;">
	       <xsl:apply-templates select="cfm_chrg_brn_by_code">
	        <xsl:with-param name="node-name">cfm_chrg_brn_by_code</xsl:with-param>
	        <xsl:with-param name="label">XSL_CHRGDETAILS_CFM_LABEL</xsl:with-param>
	       </xsl:apply-templates>
	     </div>
       </xsl:if>
        <xsl:choose>
			<xsl:when test="( $displaymode='edit' and ($product-code = 'LC' or $product-code = 'SI' or $product-code = 'SR')  and tnx_type_code[.='03' or .='15'])">
				<xsl:call-template name="amendmentCharges"></xsl:call-template> 
			</xsl:when>      
			<xsl:when test="$displaymode='view' and ($product-code = 'LC' or $product-code = 'SI' or $product-code = 'SR')">
				<xsl:call-template name="amendmentCharges"></xsl:call-template> 
			</xsl:when>  
       </xsl:choose>

      </xsl:if>
     </div>
     <xsl:if test="(product_code[.='LC'] or product_code[.='EL']) or (product_code[.='SR'] and lc_type[.!=02]) 
     or ((product_code[.='SI'] and lc_type[.=02]) and ($isSiStructuredFormatAccess != 'Y'))">
     	<xsl:call-template name = "lc-applicable-rules"/>
     </xsl:if>
    </xsl:with-param>
   </xsl:call-template>
  </xsl:template>
  

  <xsl:template name="lc-applicable-rules">
      <xsl:call-template name="select-field">
      <xsl:with-param name="label">XSL_GTEEDETAILS_RULES_LABEL</xsl:with-param>
      <xsl:with-param name="name">applicable_rules</xsl:with-param>
      <xsl:with-param name="options">
       <xsl:call-template name="lc-rules"/>
      </xsl:with-param>
     </xsl:call-template>
     <xsl:call-template name="input-field">
	   <xsl:with-param name="name">applicable_rules_text</xsl:with-param>
	   <xsl:with-param name="maxsize">35</xsl:with-param>
	   <xsl:with-param name="readonly">Y</xsl:with-param>
	   <xsl:with-param name="required">Y</xsl:with-param>
	 </xsl:call-template>
  </xsl:template>

</xsl:stylesheet>