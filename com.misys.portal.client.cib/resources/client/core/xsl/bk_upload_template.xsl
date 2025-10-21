<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 User Screen, System Form.

Copyright (c) 2000-2008 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.0
date:      29/04/08
author:    Laure Blin
##########################################################
-->
<!DOCTYPE xsl:stylesheet [
  <!ENTITY nbsp "&#160;">
]>
<xsl:stylesheet 
		version="1.0" 
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
		xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
		xmlns:technicalresource="xalan://com.misys.portal.cib.common.resources.CIBTechnicalResourceProvider"
		xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
		xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
		xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
		xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
		exclude-result-prefixes="localization technicalresource securitycheck security utils defaultresource">
 
  <!-- 
   Global Parameters.
   These are used in the imported XSL, and to set global params in the JS 
  -->
  <xsl:param name="rundata"/>
  <xsl:param name="language">en</xsl:param>
  <xsl:param name="languages"/>
  <xsl:param name="nextscreen"/>
  <xsl:param name="option"/>
  <xsl:param name="action"/>
  <xsl:param name="displaymode">edit</xsl:param>
  <xsl:param name="collaborationmode">none</xsl:param> <!-- set to none, counterparty or bank, depending on whether we are in a collab summary screen  -->
  <xsl:param name="main-form-name">fakeform1</xsl:param>
  <xsl:param name="operation">UPLOAD_TEMPLATE_SAVE</xsl:param>
  <xsl:param name="token"/>
  <xsl:param name="currentOpe"/>
  
  <xsl:param name="screen"/>
  <xsl:param name="productcode">FT</xsl:param>

  <!-- Global Imports. -->
  <xsl:include href="../../../core/xsl/common/system_common.xsl" />
  <xsl:include href="../../../core/xsl/common/e2ee_common.xsl" />
    
  <xsl:output method="html" version="4.01" indent="no" encoding="UTF-8" omit-xml-declaration="yes" />
  <xsl:template match="/">
   <xsl:apply-templates select="upload_template"/>
  </xsl:template>
  
  <xsl:template match="upload_template">
   <!-- Loading message  -->
   <xsl:call-template name="loading-message"/>
   
   <script type="text/javascript">
      		<xsl:call-template name="Columns_Definitions"/>
   </script>
   <div>
    <xsl:attribute name="id"><xsl:value-of select="$displaymode"/></xsl:attribute>
    
    <!-- Form #0 : Main Form -->
    <xsl:call-template name="form-wrapper">
     <xsl:with-param name="name" select="$main-form-name"/>
     <xsl:with-param name="validating">Y</xsl:with-param>
     <xsl:with-param name="content">
      <xsl:call-template name="hidden-fields"/>
      <xsl:call-template name="upload-template-general-details" />
      <xsl:call-template name="upload-template-mapping-columns" />
      <xsl:call-template name="update-column-information" />
     </xsl:with-param>
    </xsl:call-template>
 
 	<!--  Display common menu.  -->
	<xsl:choose>
    	<xsl:when test="$productcode!='PO'">
    		<xsl:call-template name="system-menu"/>
    	</xsl:when>
    	<xsl:otherwise>
    		<xsl:call-template name="menu" >
				<xsl:with-param name="show-template">N</xsl:with-param>
				<xsl:with-param name="show-submit">N</xsl:with-param>
				<xsl:with-param name="show-save">N</xsl:with-param>
			</xsl:call-template>
      	</xsl:otherwise>
	</xsl:choose> 	
    
    <xsl:call-template name="realform"/>
    <!--  Display common menu. -->
    
     <!-- Javascript imports  -->
  	<xsl:call-template name="js-imports"/>
   </div>

   <!-- Javascript imports  -->
<!--    <xsl:call-template name="js-imports"/> -->
  </xsl:template>
  
 <!-- Additional JS imports for this form are -->
 <!-- added here. -->
 <xsl:template name="js-imports">
  <xsl:call-template name="system-common-js-imports">
   <xsl:with-param name="xml-tag-name">upload_template</xsl:with-param>
   <xsl:with-param name="binding">misys.client.binding.openaccount.bk_upload_template</xsl:with-param>
   <xsl:with-param name="override-home-url">'/screen/<xsl:value-of select="$screen"/>'</xsl:with-param>
  </xsl:call-template>
 </xsl:template>
 
 <!--
  Main Details of the Company 
  -->
 <xsl:template name="upload-template-general-details">
 	<xsl:call-template name="fieldset-wrapper">
   		<xsl:with-param name="legend">XSL_HEADER_GENERAL_DETAILS</xsl:with-param>
   		<xsl:with-param name="content">
	   	<!-- Template Name -->
	    <xsl:call-template name="input-field">
		    <xsl:with-param name="label">XSL_BASELINE_TEMPLATE_NAME</xsl:with-param>
		    <xsl:with-param name="name">name</xsl:with-param>
		    <xsl:with-param name="required"><xsl:if test="$productcode != 'PO'">Y</xsl:if></xsl:with-param>
		    <xsl:with-param name="disabled"><xsl:if test="$productcode = 'PO'">Y</xsl:if></xsl:with-param>
	    </xsl:call-template>
	    	<!-- Template Description -->
	    <xsl:call-template name="input-field">
		    <xsl:with-param name="label">XSL_BASELINE_TEMPLATE_DESC</xsl:with-param>
		    <xsl:with-param name="name">description</xsl:with-param>
		    <xsl:with-param name="required"><xsl:if test="$productcode != 'PO'">Y</xsl:if></xsl:with-param>
		    <xsl:with-param name="disabled"><xsl:if test="$productcode = 'PO'">Y</xsl:if></xsl:with-param>
	    </xsl:call-template>
	    
	    <xsl:call-template name="select-field">
	      	<xsl:with-param name="label">XSL_GROUP_PRODUCT</xsl:with-param>
	      	<xsl:with-param name="name">product_group</xsl:with-param>
	      	<xsl:with-param name="fieldsize">medium</xsl:with-param>
	      	<xsl:with-param name="value" select="product_code"/>
	      	<xsl:with-param name="options">			
				<option>
		     		<xsl:attribute name="value">FP</xsl:attribute>     		
		     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_PAYMENT')"/> 
		     	</option>
		     	<!-- Payroll is fixed format
		     	<option>
		     		<xsl:attribute name="value">FR</xsl:attribute>     		
		     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_PAYROLL')"/> 
		     	</option> 
		     	<option>
		     		<xsl:attribute name="value">FU</xsl:attribute>     		
		     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_COLLECTION')"/> 
		     	</option>-->
		     	<option>
		     		<xsl:attribute name="value">FR</xsl:attribute>     		
		     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_CASHIR_ORDER')"/> 
		     	</option> 
		     	<option>
		     		<xsl:attribute name="value">FU</xsl:attribute>     		
		     	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_DEMAND_DRAFT')"/> 
		     	</option>
			</xsl:with-param>
			<xsl:with-param name="readonly">Y</xsl:with-param>
		</xsl:call-template>
		
	    <xsl:call-template name="input-field">
		    <xsl:with-param name="label">XSL_BASELINE_TEMPLATE_DESC</xsl:with-param>
		    <xsl:with-param name="name">sub_product_code</xsl:with-param>
		    <xsl:with-param name="value">*</xsl:with-param>
		    <xsl:with-param name="disabled"><xsl:if test="$productcode = 'PO'">Y</xsl:if></xsl:with-param>
	    </xsl:call-template>			
		<xsl:choose>
			<xsl:when test="$productcode != 'PO'">
		    <div class="field inline-group">
				<label>
					<xsl:attribute name="for">column_mapping</xsl:attribute>
					<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_COLUMN_MAPPING')"/>
				</label>
			    <xsl:choose>
			    	<xsl:when test="definition/delimiter/@type[.='fixed']"> 
			    	  <xsl:call-template name="radio-field">
			  			<xsl:with-param name="label">XSL_BASELINE_TEMPLATE_FIXED_SIZE</xsl:with-param>
			   			<xsl:with-param name="name">mapping</xsl:with-param>
			   			<xsl:with-param name="value">fixed</xsl:with-param>
			   			<xsl:with-param name="id">mapping_fixed</xsl:with-param>
			   			<xsl:with-param name="checked">Y</xsl:with-param>
				   	  </xsl:call-template>
			    	</xsl:when>
			    	<xsl:otherwise>
			    	 <xsl:call-template name="radio-field">
			  			<xsl:with-param name="label">XSL_BASELINE_TEMPLATE_FIXED_SIZE</xsl:with-param>
			   			<xsl:with-param name="name">mapping</xsl:with-param>
			   			<xsl:with-param name="value">fixed</xsl:with-param>
			   			<xsl:with-param name="id">mapping_fixed</xsl:with-param>
				   	</xsl:call-template>
			    	</xsl:otherwise>
			    </xsl:choose>
			    <xsl:choose>
			    	<xsl:when test="definition/delimiter/@type[.='dynamic']"> 
			    	  <xsl:call-template name="radio-field">
				  			<xsl:with-param name="label">XSL_BASELINE_TEMPLATE_DELIMITED</xsl:with-param>
				   			<xsl:with-param name="name">mapping</xsl:with-param>
				   			<xsl:with-param name="value">delimited</xsl:with-param>
				   			<xsl:with-param name="id">mapping_delimited</xsl:with-param>
				   			<xsl:with-param name="checked">Y</xsl:with-param>
				   		</xsl:call-template>
			    	</xsl:when>
			    	<xsl:otherwise>
			    	 <xsl:call-template name="radio-field">
			  			<xsl:with-param name="label">XSL_BASELINE_TEMPLATE_DELIMITED</xsl:with-param>
			   			<xsl:with-param name="name">mapping</xsl:with-param>
			   			<xsl:with-param name="value">delimited</xsl:with-param>
			   			<xsl:with-param name="id">mapping_delimited</xsl:with-param>
			   		</xsl:call-template>
			    	</xsl:otherwise>
			    </xsl:choose>

			
		   		<div id="delimiter_select_div" style="margin-left:4px;" class="inlineBlock">
			   		<xsl:call-template name="select-field">
				     	<xsl:with-param name="name">delimiter</xsl:with-param>
						<xsl:with-param name="value">
							<!-- Hack to deal with the Dijit FilteringSelect not handling properly comma character value --> 
							<xsl:call-template name="convert-delimiter-value">
								<xsl:with-param name="value" select="definition/delimiter"/>
							</xsl:call-template>
						</xsl:with-param> 
				     	<xsl:with-param name="fieldsize">x-small</xsl:with-param>
				     	<xsl:with-param name="appendClass">inlineBlock inlineBlockNoLabel</xsl:with-param>
				     	<xsl:with-param name="options">
				     	<xsl:call-template name="delimiter-options"/>
				    	</xsl:with-param>
					</xsl:call-template>
				</div>
				<div id="delimiter_text_div" class="inlineBlock">
			   		<xsl:call-template name="input-field">
				     	<xsl:with-param name="name">delimiter_text</xsl:with-param>
				     	<xsl:with-param name="value"><xsl:value-of select="delimiter_text"/></xsl:with-param>
				     	<xsl:with-param name="fieldsize">x-small</xsl:with-param>
				     	<xsl:with-param name="appendClass">inlineBlock inlineBlockNoLabel</xsl:with-param>
					</xsl:call-template>
				</div>
	   		</div>
			</xsl:when>
			<xsl:otherwise>
				<xsl:call-template name="input-field">
			    	<xsl:with-param name="name">delimiter_text</xsl:with-param>
			    	<xsl:with-param name="label">XSL_BASELINE_TEMPLATE_COLUMN_MAPPING_DELIMITER_LABEL</xsl:with-param>
			    	<xsl:with-param name="size">3</xsl:with-param>
		       		<xsl:with-param name="fieldsize">xxx-small</xsl:with-param>
		       		<xsl:with-param name="maxsize">5</xsl:with-param>
		       		<xsl:with-param name="value"><xsl:value-of select="defaultresource:getResource('PO_UPLOAD_TEMPLATE_DELIMITER')"/></xsl:with-param>
		       		<xsl:with-param name="disabled">Y</xsl:with-param>
		   		</xsl:call-template>				
			</xsl:otherwise>
		</xsl:choose>
	    
		<xsl:call-template name="hidden-field">
			<xsl:with-param name="name">hidden_delimiter</xsl:with-param>
			<xsl:with-param name="value">
				<!-- Hack to deal with the Dijit FilteringSelect not handling properly comma character value --> 
				<xsl:call-template name="convert-delimiter-value">
					<xsl:with-param name="value" select="definition/delimiter"/>
				</xsl:call-template>
			</xsl:with-param> 
		</xsl:call-template>
				
   		<xsl:call-template name="multichoice-field">
	    	<xsl:with-param name="label">XSL_BASELINE_TEMPLATE_RELEASED_FLAG</xsl:with-param>
	    	<xsl:with-param name="name">executable</xsl:with-param>
	    	<xsl:with-param name="type">checkbox</xsl:with-param>
		    <xsl:with-param name="disabled"><xsl:if test="$productcode = 'PO'">Y</xsl:if></xsl:with-param>
	    	<xsl:with-param name="checked">
	    		<xsl:choose>
	    			<xsl:when test="executable[.='Y']">true</xsl:when>
	    			<xsl:otherwise>false</xsl:otherwise>
	    		</xsl:choose>
	    	</xsl:with-param>
	    </xsl:call-template>
		 	
		<div id='disclaimer' style='display:none'>
			 <xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_OLD_MESSAGE')"/>
		</div>	
		
   </xsl:with-param>
  </xsl:call-template>
 </xsl:template>
 
 <!-- =========================================================================== -->
 <!-- ======================== Template Attached Banks ========================= -->
 <!-- =========================================================================== -->
 <xsl:template name="upload-template-mapping-columns">
  <xsl:call-template name="fieldset-wrapper">
   <xsl:with-param name="legend">XSL_BASELINE_TEMPLATE_MAPPED_COLUMNS</xsl:with-param>
   <xsl:with-param name="content">
   	<div style="text-align:center;">
   		<div class="inlineBlock" style="padding-top:260px;vertical-align:top;">
   			 <div>
				<img id="move_column_up_img">
					<xsl:attribute name="src"><xsl:value-of select="$contextPath"/>/content/images/action-up.png</xsl:attribute>
				</img>
			 </div>
		  	 <div>
				<img id="move_column_down_img">
					<xsl:attribute name="src"><xsl:value-of select="$contextPath"/>/content/images/action-down.png</xsl:attribute>
				</img>
		     </div>
   		</div>
   		<div style="text-align:center;">
		   	 <xsl:attribute name="class">
		   	 		 inlineBlock	<xsl:if test="$displaymode = 'edit'"> collapse-label</xsl:if>
		   	 </xsl:attribute>

		     <!-- Change for Product Selection-->
		   	 <xsl:if test="$displaymode='edit'">
		      <xsl:call-template name="select-field">
		       <xsl:with-param name="name"></xsl:with-param>
		       <xsl:with-param name="id">avail_mapped_columns_list_nosend</xsl:with-param>
		       <xsl:with-param name="type">multiple</xsl:with-param>
		       <xsl:with-param name="size">10</xsl:with-param>
		       <xsl:with-param name="sort-multi-select">N</xsl:with-param>
		       <xsl:with-param name="disabled">
		       	<xsl:if test="$productcode='PO'">Y</xsl:if>   	
		       </xsl:with-param>
		       <xsl:with-param name="options">
		        <xsl:choose>
			     <xsl:when test="$displaymode='edit'">
			     	<xsl:choose>
			    		<xsl:when test="product_code='FP'">
			     			<xsl:call-template name="avail_columns_payment" />
				    	</xsl:when>
			    		<xsl:when test="product_code='FR'">
							<xsl:call-template name="avail_columns_cashier_order" />
				    	</xsl:when>
			    		<xsl:when test="product_code='FU'">
							<xsl:call-template name="avail_columns_demand_draft" />
				    	</xsl:when>
				    </xsl:choose>
			     </xsl:when>
			     <xsl:otherwise>
			      <ul>
			       <xsl:apply-templates select="avail_desc_record" mode="input_bankcompany"/>
			      </ul>
			     </xsl:otherwise>
			    </xsl:choose>
		       </xsl:with-param>
		      </xsl:call-template>
		      <div id="add-remove-banks" class="multiselect-buttons">
		      <xsl:choose>
		      	<xsl:when test="$productcode='PO'">
		      		<!-- Disable action buttons for PO product in template upload screen -->
			       <button dojoType="dijit.form.Button" type="button" id="add_column" disabled="true"><xsl:value-of select="localization:getGTPString($language, 'XSL_ACTION_ADD')" />&nbsp;&#8595;</button>
			       <button dojoType="dijit.form.Button" type="button" id="remove_column" disabled="true"><xsl:value-of select="localization:getGTPString($language, 'XSL_ACTION_REMOVE')" />&nbsp;&#8593;</button>
		      	</xsl:when>
		      	<xsl:otherwise>
			       <button dojoType="dijit.form.Button" type="button" id="add_column"><xsl:value-of select="localization:getGTPString($language, 'XSL_ACTION_ADD')" />&nbsp;&#8595;</button>
			       <button dojoType="dijit.form.Button" type="button" id="remove_column"><xsl:value-of select="localization:getGTPString($language, 'XSL_ACTION_REMOVE')" />&nbsp;&#8593;</button>
		      	</xsl:otherwise>
		      </xsl:choose>
		      </div>
		     </xsl:if>
		     <div class="field inline-group">
			      <xsl:call-template name="select-field">
			       <xsl:with-param name="name">user_list</xsl:with-param>
			       <xsl:with-param name="type">multiple</xsl:with-param>
			       <xsl:with-param name="size">10</xsl:with-param>
			       <xsl:with-param name="sort-multi-select">N</xsl:with-param>
			       <xsl:with-param name="disabled">
			       		<xsl:if test="$productcode='PO'">Y</xsl:if>
			       </xsl:with-param>
			       <xsl:with-param name="options">
			        <xsl:choose>
				     <xsl:when test="$displaymode='edit'">
				      <!-- Render columns in the list -->
					  <xsl:apply-templates select="definition/column" mode="list"/>
				     </xsl:when>
				     <xsl:otherwise>
				      <ul class="multi-select">
				       <xsl:apply-templates select="definition/column" mode="list"/>
				      </ul>
				     </xsl:otherwise>
				    </xsl:choose>
			       </xsl:with-param>
			      </xsl:call-template>
		      </div>
		      <xsl:call-template name="column-information" />
		  </div>
		  
      </div>
 	</xsl:with-param>
 	</xsl:call-template>
 </xsl:template>
 
 
 <!-- Additional hidden fields for this form are  -->
 <!-- added here. -->
 <xsl:template name="hidden-fields">
  <div class="widgetContainer">
  <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">product_code</xsl:with-param>
    <xsl:with-param name="value"><xsl:value-of select="$productcode"/></xsl:with-param>
  </xsl:call-template>
  <xsl:call-template name="hidden-field">
    <xsl:with-param name="name">upload_template_id</xsl:with-param>
  </xsl:call-template>
    <xsl:call-template name="hidden-field">
    <xsl:with-param name="id">current_ope</xsl:with-param>
    	<xsl:with-param name="name">current_ope</xsl:with-param>
     	<xsl:with-param name="value"><xsl:value-of select="$currentOpe"/></xsl:with-param>
  	</xsl:call-template>
  </div>
 </xsl:template>
 
 <!-- 
  Realform
  -->
 <xsl:template name="realform">
  <!-- Do not display this section when the counterparty mode is 'counterparty' -->
  <xsl:if test="$collaborationmode != 'counterparty'">
  <xsl:call-template name="form-wrapper">
   <xsl:with-param name="name">realform</xsl:with-param>
   <xsl:with-param name="method">POST</xsl:with-param>
   <xsl:with-param name="action"><xsl:value-of select="$contextPath"/><xsl:value-of select="$servletPath"/>/screen/<xsl:value-of select="$screen"/></xsl:with-param>
    <xsl:with-param name="content">
     <div class="widgetContainer">
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">operation</xsl:with-param>
       <xsl:with-param name="id">realform_operation</xsl:with-param>
       <xsl:with-param name="value">UPLOAD_TEMPLATE_SAVE</xsl:with-param>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">TransactionData</xsl:with-param>
      </xsl:call-template>
	  <xsl:if test="upload_template_id[.!='']">
	  <xsl:call-template name="hidden-field">
      <xsl:with-param name="name">featureid</xsl:with-param>
      <xsl:with-param name="value"><xsl:value-of select="upload_template_id"/></xsl:with-param>
      </xsl:call-template>
	  </xsl:if>
	  <xsl:call-template name="hidden-field">
       <xsl:with-param name="name">productcode</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="$productcode"/></xsl:with-param>
      </xsl:call-template>
      <xsl:call-template name="hidden-field">
       	<xsl:with-param name="name">token</xsl:with-param>
       	<xsl:with-param name="value"><xsl:value-of select="$token"/></xsl:with-param>
      </xsl:call-template>
      <xsl:call-template name="e2ee_transaction"/>
     </div>
    </xsl:with-param>
   </xsl:call-template>
   </xsl:if>
  </xsl:template>
  
  
   <!--  Delimeter options -->
   <xsl:template name="delimiter-options">
  		 
	 <option value="">
		<!-- <xsl:if test="definition/delimiter = ''">
			<xsl:attribute name="selected"/>
		</xsl:if>-->
	 </option>	 
		 
	 <option value="comma">
		<!-- <xsl:if test="definition/delimiter [.= ',']">
			<xsl:attribute name="selected"/>
		</xsl:if>-->
		<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_DELIMITER_COMMA')"/>
	 </option>
	 
	  <option value=";">
		<!-- <xsl:if test="definition/delimiter [.= ';;']">
			<xsl:attribute name="selected"/>
		</xsl:if>-->
		<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_DELIMITER_SEMICOLON')"/>
	 </option>
	 		 
	<!-- There is a functionality gap for tab hence this is commented.-->
	<!--  <option value="tab">
		<xsl:if test="definition/delimiter [.= 'tab']">
			<xsl:attribute name="selected"/>
		</xsl:if>
		<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_DELIMITER_TAB')"/>
	 </option> -->
	 
	 <option value="OTHER">
		<!-- <xsl:if test="definition/delimiter [.!= ''] and definition/delimiter [.!= ','] and definition/delimiter [.!= ';'] and definition/delimiter [.!= ';;'] and definition/delimiter [.!= 'tab']">
			<xsl:attribute name="selected"/>
		</xsl:if>-->
		<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_DELIMITER_OTHER')"/>
	 </option>
	 
   </xsl:template>
   
   <!-- Create one column entry -->
 	<xsl:template name="avail_column">
	 	<xsl:param name="column_name" />
	 	<xsl:param name="column_type" />
	 	<xsl:param name="column_name_label" select="$column_name"/>
	 	<xsl:variable name="codeval">XSL_REPORT_COL_<xsl:value-of select="$column_name_label"/></xsl:variable>
 		<xsl:if test="count(definition/column/name[.=$column_name])=0">
			<option>
				<xsl:attribute name="value"><xsl:value-of select="$column_name"/></xsl:attribute>
				<xsl:value-of select="localization:getGTPString($language, $codeval)"/>
			</option>
		</xsl:if>
 	</xsl:template>
 	
	<xsl:template name="avail_columns_all">
		<xsl:call-template name="avail_columns_payment" />
		<xsl:call-template name="avail_columns_cashier_order" />
		<xsl:call-template name="avail_columns_demand_draft" />
	</xsl:template>
 	<!-- List of available columns For Payment Template-->
	<xsl:template name="avail_columns_payment">
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('UPLOAD_TYPE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.sub_product_code</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_NO')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.applicant_act_no</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_CUR_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.bk_cur_code</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('TXN_VALUE_DATE')"/></xsl:with-param>
			<xsl:with-param name="column_type">Date</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.value_date</xsl:with-param>
		</xsl:call-template>		

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BULK_CUSTOMER_REFERENCE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.cust_ref_id</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('NARRATIVE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">narrative_additional_instructions.text</xsl:with-param>
		</xsl:call-template>
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_ACCOUNT_NUMBER')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_act_no</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('TRANSACTION_AMOUNT')"/></xsl:with-param>
			<xsl:with-param name="column_type">Number</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.tnx_amt</xsl:with-param>
		</xsl:call-template>
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('FT_CUSTOMER_REFERENCE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.cust_ref_id</xsl:with-param>
		</xsl:call-template>
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_REFERENCE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_reference</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_BANK_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_code</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('TRANSFER_PURPOSE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.transfer_purpose</xsl:with-param>
		</xsl:call-template>
		
<!-- 
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_COUNTERPARTY_ACTISO_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_actiso_code</xsl:with-param>
		</xsl:call-template>
 -->	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CHARGE_OPTION')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.charge_option</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_REFERENCE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.payment_details_to_beneficiary</xsl:with-param>
		</xsl:call-template>

<!-- 	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_REMITTANCE_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.remittance_code</xsl:with-param>
		</xsl:call-template>
 -->	
 		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('FT_PAYMENT_DETAIL')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.payment_details_ft</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('FT_NOTIFY_BENEF')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.notify_beneficiary_email</xsl:with-param>
		</xsl:call-template>

<!-- Field For MT103 -->

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_NAME')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_name</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_1')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_address_line_1</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_2')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_address_line_2</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_DOM')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_dom</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_COUNTRY')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_country</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CLEARING_SYSTEM')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.clearing_system</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_SY_IBAN_NO_MT202')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.sy_iban_no_mt202</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_SWIFT_BIC_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_swift_bic_code</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_NAME')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_name</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_ADDRESS_LINE_1')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_address_line_1</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_ADDRESS_LINE_2')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_address_line_2</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_DOM')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_dom</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_COUNTRY')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_country</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_BRANCH_ADDRESS_FLAG')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.branch_address_flag</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_1')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_branch_address_line_1</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_2')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_branch_address_line_2</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_DOM')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.cpty_bank_branch_dom</xsl:with-param>
		</xsl:call-template>"
<!-- 
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_CLEARING_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_bank_clearing_code</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_CLEARING_CODE_DESC')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_bank_clearing_code_desc</xsl:with-param>
		</xsl:call-template>"
 -->
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_SWIFT_BIC_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_swift_bic_code</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_NAME')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_name</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_ADDRESS_LINE_1')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_address_line_1</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_ADDRESS_LINE_2')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_address_line_2</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_DOM')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_dom</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_COUNTRY')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_country</xsl:with-param>
		</xsl:call-template>"
<!-- 
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_CLEARING_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_clearing_code</xsl:with-param>
		</xsl:call-template>"

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_CLEARING_CODE_DESC')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.intermediary_bank_clearing_code_desc</xsl:with-param>
		</xsl:call-template>"
 -->
<!-- END Field For MT103 -->
	</xsl:template>" 	

 	<!-- List of available columns For Cashier Order-->
	<xsl:template name="avail_columns_cashier_order">
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('UPLOAD_TYPE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.sub_product_code</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_NO')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.applicant_act_no</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_CUR_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.bk_cur_code</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('TXN_VALUE_DATE')"/></xsl:with-param>
			<xsl:with-param name="column_type">Date</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.value_date</xsl:with-param>
		</xsl:call-template>		

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('NARRATIVE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">narrative_additional_instructions.text</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('TRANSACTION_AMOUNT')"/></xsl:with-param>
			<xsl:with-param name="column_type">Number</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.tnx_amt</xsl:with-param>
		</xsl:call-template>
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('FT_CUSTOMER_REFERENCE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.cust_ref_id</xsl:with-param>
		</xsl:call-template>
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_NAME')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_name</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_2')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_name_2</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_3')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_name_3</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_1')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_address_line_1</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_2')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_address_line_2</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_ADDRESS_LINE_4')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_address_line_4</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_DOM')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_dom</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_POSTAL_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_postal_code</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_COUNTRY')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_country</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('ADV_SEND_MODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.adv_send_mode</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BANK_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collecting_bank_code</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BRANCH_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collecting_branch_code</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_ID')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collectors_id</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_NAME')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collectors_name</xsl:with-param>
		</xsl:call-template>
		
 	</xsl:template>

 	<!-- List of available columns For Demand Draft-->
	<xsl:template name="avail_columns_demand_draft">
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('UPLOAD_TYPE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.sub_product_code</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_NO')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.applicant_act_no</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_CUR_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.bk_cur_code</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('TXN_VALUE_DATE')"/></xsl:with-param>
			<xsl:with-param name="column_type">Date</xsl:with-param>
			<xsl:with-param name="column_name_label">bulk.value_date</xsl:with-param>
		</xsl:call-template>		

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('NARRATIVE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">narrative_additional_instructions.text</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('TRANSACTION_AMOUNT')"/></xsl:with-param>
			<xsl:with-param name="column_type">Number</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.tnx_amt</xsl:with-param>
		</xsl:call-template>
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('FT_CUSTOMER_REFERENCE')"/></xsl:with-param>
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.cust_ref_id</xsl:with-param>
		</xsl:call-template>
	
		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_NAME')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_name</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_2')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_name_2</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_3')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_name_3</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_1')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_address_line_1</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_2')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_address_line_2</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_ADDRESS_LINE_4')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_address_line_4</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_DOM')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_dom</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_POSTAL_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.beneficiary_postal_code</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_COUNTRY')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">listOfCounterparties.counterparty_country</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('DRAWN_ON_COUNTRY')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.drawn_on_country</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('ADV_SEND_MODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.adv_send_mode</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BANK_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collecting_bank_code</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BRANCH_CODE')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collecting_branch_code</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_ID')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collectors_id</xsl:with-param>
		</xsl:call-template>

		<xsl:call-template name="avail_column">
			<xsl:with-param name="column_type">String</xsl:with-param>
			<xsl:with-param name="column_name"><xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_NAME')"/></xsl:with-param>
			<xsl:with-param name="column_name_label">fundTransfer.objectData.fieldsCollector.collectors_name</xsl:with-param>
		</xsl:call-template>
		
 	</xsl:template>

 	<!-- Definition of columns -->
	<xsl:template name="Columns_Definitions">
		dojo.ready(function(){
  		misys._config = (misys._config) || {};
		misys._config.arrColumn = misys._config.arrColumn || [];				
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('UPLOAD_TYPE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_NO')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_CUR_CODE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('TXN_VALUE_DATE')"/>"] = new Array("Date", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BULK_CUSTOMER_REFERENCE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('NARRATIVE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_ACCOUNT_NUMBER')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('TRANSACTION_AMOUNT')"/>"] = new Array("Number", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('FT_CUSTOMER_REFERENCE')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_REFERENCE')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_BANK_CODE')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('TRANSFER_PURPOSE')"/>"] = new Array("String", false);
	<!-- 	misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_COUNTERPARTY_ACTISO_CODE')"/>"] = new Array("String", false);  -->
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CHARGE_OPTION')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_REFERENCE')"/>"] = new Array("String", false);
	<!-- 	misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_REMITTANCE_CODE')"/>"] = new Array("String", false);  -->
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('FT_PAYMENT_DETAIL')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('FT_NOTIFY_BENEF')"/>"] = new Array("String", false);

		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('ADV_SEND_MODE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_ADDRESS_LINE_4')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_2')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_3')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_POSTAL_CODE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BANK_CODE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BRANCH_CODE')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_ID')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_NAME')"/>"] = new Array("String", true);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('DRAWN_ON_COUNTRY')"/>"] = new Array("String", true);
				
		<xsl:choose>
			<xsl:when test="product_code='FP'">
		 		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_1')"/>"] = new Array("String", false);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_2')"/>"] = new Array("String", false);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_COUNTRY')"/>"] = new Array("String", false);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_DOM')"/>"] = new Array("String", false);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_NAME')"/>"] = new Array("String", false);
			</xsl:when>
			<xsl:otherwise>
		 		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_1')"/>"] = new Array("String", true);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_2')"/>"] = new Array("String", true);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_COUNTRY')"/>"] = new Array("String", true);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_DOM')"/>"] = new Array("String", true);
				misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_NAME')"/>"] = new Array("String", true);
			</xsl:otherwise>
		</xsl:choose>
		
		<!-- MT103 -->		
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CLEARING_SYSTEM')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_SY_IBAN_NO_MT202')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_SWIFT_BIC_CODE')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_NAME')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_ADDRESS_LINE_1')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_ADDRESS_LINE_2')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_DOM')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_COUNTRY')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BRANCH_ADDRESS_FLAG')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_1')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_2')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_DOM')"/>"] = new Array("String", false);
		<!-- 
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_CLEARING_CODE')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_CLEARING_CODE_DESC')"/>"] = new Array("String", false);
		 -->
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_NAME')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_ADDRESS_LINE_1')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_ADDRESS_LINE_2')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_DOM')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_COUNTRY')"/>"] = new Array("String", false);
		<!-- 
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_CLEARING_CODE')"/>"] = new Array("String", false);
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_CLEARING_CODE_DESC')"/>"] = new Array("String", false);
		 -->
		misys._config.arrColumn["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_SWIFT_BIC_CODE')"/>"] = new Array("String", false);
    });
	</xsl:template>
	
	
	<!-- Creates an editing form for a selected column -->
	
	
	<xsl:template name="column-information">
			<div style="text-align:left;">
				<div>
				<div class="field inline-group" style="width:240px;">
					<div id="column_date_format_div" class="inlineBlock">
						<xsl:call-template name="select-field">
							<xsl:with-param name="label">XSL_BASELINE_UPLOAD_FORMAT</xsl:with-param>
					     	<xsl:with-param name="name">date_format_select</xsl:with-param>
					     	<xsl:with-param name="value"><xsl:value-of select="columnName_format"/></xsl:with-param>
					     	<xsl:with-param name="options">
								<!-- 
						     	<option value="">
									<xsl:if test="format = ''">
										<xsl:attribute name="selected"/>
									</xsl:if>
								</option>
								<option value="MM/dd/yy">
									<xsl:if test="format = 'MM/dd/yy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_UPLOAD_FORMAT_DATE_ENGLISH')"/>
								</option>
								<option value="dd/MM/yy">
									<xsl:if test="format = 'dd/MM/yy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_UPLOAD_FORMAT_DATE_FRENCH')"/>
								</option>
								<option value="ddMMyyyy">
									<xsl:if test="format = 'ddMMyyyy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									ddMMyyyy
								</option>
								<option value="MMddyyyy">
									<xsl:if test="format = 'MMddyyyy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									MMddyyyy
								</option>
								 -->
								<option value="dd/MM/yyyy">
									<xsl:if test="format = 'dd/MM/yyyy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									dd/MM/yyyy
								</option>
								<option value="MM/dd/yyyy">
									<xsl:if test="format = 'MM/dd/yyyy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									MM/dd/yyyy
								</option>
								<!--
								<option value="yyyyMMdd">
									<xsl:if test="format = 'yyyyMMdd'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									yyyyMMdd
								</option>
								<option value="yyyyddMM">
									<xsl:if test="format = 'yyyyddMM'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									yyyyddMM
								</option>
								<option value="ddMMyy">
									<xsl:if test="format = 'ddMMyy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									ddMMyy
								</option>
								<option value="MMddyy">
									<xsl:if test="format = 'MMddyy'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									MMddyy
								</option>
								<option value="yyMMdd">
									<xsl:if test="format = 'yyMMdd'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									yyMMdd
								</option>
								<option value="yyddMM">
									<xsl:if test="format = 'yyddMM'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									yyddMM
								</option>
								 -->
								<option value="OTHER"><xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_DELIMITER_OTHER')"/></option>
					    	</xsl:with-param>
					    	<xsl:with-param name="fieldsize">small</xsl:with-param>
						</xsl:call-template>
						<div id="date_format_select_other_div" class="hide">
							<xsl:call-template name="input-field">
						    	<xsl:with-param name="name">date_format_other</xsl:with-param>
						    	<xsl:with-param name="id">date_format_other</xsl:with-param>
						    	<xsl:with-param name="size">3</xsl:with-param>
					       		<xsl:with-param name="maxsize">35</xsl:with-param>
					       		<xsl:with-param name="fieldsize">small</xsl:with-param>
					   		</xsl:call-template>
						</div>
					</div>
					</div>
					<div class="field inline-group" style="width:240px;">
					<div id="column_amount_format_div" class="inlineBlock">
						<xsl:call-template name="select-field">
							<xsl:with-param name="label">XSL_BASELINE_UPLOAD_FORMAT</xsl:with-param>
					     	<xsl:with-param name="name">amount_format_select</xsl:with-param>
					     	<xsl:with-param name="value"><xsl:value-of select="columnName_format"/></xsl:with-param>
					     	<xsl:with-param name="options">
						     	<option value="">
								<xsl:if test="format = ''">
									<xsl:attribute name="selected"/>
								</xsl:if>
								</option>
								<option value="english">
									<xsl:if test="format = 'english'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_UPLOAD_FORMAT_DECIMAL_ENGLISH')"/>
								</option>
								<option value="french">
									<xsl:if test="format = 'french'">
										<xsl:attribute name="selected"/>
									</xsl:if>
									<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_UPLOAD_FORMAT_DECIMAL_FRENCH')"/>
								</option>
								<!-- <option value="OTHER">
									<xsl:if test="format [.!= ''] and format [.!= 'english'] and format [.!= 'french']">
										<xsl:attribute name="selected"/>
									</xsl:if>
									<xsl:value-of select="localization:getGTPString($language, 'XSL_BASELINE_TEMPLATE_DELIMITER_OTHER')"/>
								</option> -->
					    	</xsl:with-param>
					    	<xsl:with-param name="fieldsize">small</xsl:with-param>
						</xsl:call-template>
						<div id="amount_format_select_other_div" class="hide">
							<xsl:call-template name="input-field">
						    	<xsl:with-param name="name">amount_format_other</xsl:with-param>
						    	<xsl:with-param name="id">amount_format_other</xsl:with-param>
						    	<xsl:with-param name="size">3</xsl:with-param>
					       		<xsl:with-param name="maxsize">35</xsl:with-param>
					       		<xsl:with-param name="fieldsize">small</xsl:with-param>
					   		</xsl:call-template>
						</div>
					</div>
					</div>
				</div> 
				<div class="inlineBlock" style="width:240px;">
					<div id="column_start_length_div" class="hide">
						<xsl:call-template name="input-field">
					    	<xsl:with-param name="label">XSL_BASELINE_UPLOAD_FORMAT_START</xsl:with-param>
					    	<xsl:with-param name="name">start</xsl:with-param>
					    	<xsl:with-param name="id">start</xsl:with-param>
					    	<xsl:with-param name="size">3</xsl:with-param>
				       		<xsl:with-param name="maxsize">35</xsl:with-param>
				       		<xsl:with-param name="fieldsize">xx-small</xsl:with-param>
				   		</xsl:call-template>
				   		<xsl:call-template name="input-field">
					    	<xsl:with-param name="label">XSL_BASELINE_UPLOAD_FORMAT_LENGTH</xsl:with-param>
					    	<xsl:with-param name="name">format_length</xsl:with-param>
					    	<xsl:with-param name="id">format_length</xsl:with-param>
					    	<xsl:with-param name="size">3</xsl:with-param>
				       		<xsl:with-param name="maxsize">35</xsl:with-param>
				       		<xsl:with-param name="fieldsize">xx-small</xsl:with-param>
				       		<xsl:with-param name="appendClass">inlineBlock</xsl:with-param>
				   		</xsl:call-template>
					</div>
				</div> 
				<div id="unit_code_div" class="hide">
				(<a class="InterestRatesAlink">
					<xsl:attribute name="onclick">misys.helpQuantityCodesDialog();</xsl:attribute>	
					 <xsl:value-of select="localization:getGTPString($language, 'XSL_HELP_IP_UNIT_CODES')"/>
				 </a>)
				 </div>
				 <div id="quantity_code_help_container" class="hide">
				 	<div id="quantity_code_help_table_container">
				 	<table border="1">
				 		<tr>
							<th><xsl:value-of select="localization:getGTPString($language, 'NAME')" /></th>
							<th><xsl:value-of select="localization:getGTPString($language, 'VALUE')" /></th>
				 		</tr>
				 		<tr>
				 			<td>EA</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'EA')" /></td>
				 		</tr>
				 		<tr>
				 			<td>BG</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'BG')" /></td>
				 		</tr>
				 		<tr>
				 			<td>BL</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'BL')" /></td>
				 		</tr>
				 		<tr>
				 			<td>BO</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'BO')" /></td>
				 		</tr>
				 		<tr>
				 			<td>BX</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'BX')" /></td>
				 		</tr>
				 		<tr>
				 			<td>CH</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'CH')" /></td>
				 		</tr>
				 		<tr>
				 			<td>CT</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'CT')" /></td>
				 		</tr>
				 		<tr>
				 			<td>CR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'CR')" /></td>
				 		</tr>
				 		<tr>
				 			<td>CLT</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'CLT')" /></td>
				 		</tr>
				 		<tr>
				 			<td>GRM</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'GRM')" /></td>
				 		</tr>
				 		<tr>
				 			<td>KGM</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'KGM')" /></td>
				 		</tr>
				 		<tr>
				 			<td>LTN</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'LTN')" /></td>
				 		</tr>
				 		<tr>
				 			<td>LBR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'LBR')" /></td>
				 		</tr>
				 		<tr>
				 			<td>ONZ</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'ONZ')" /></td>
				 		</tr>
				 		<tr>
				 			<td>STN</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'STN')" /></td>
				 		</tr>
				 		<tr>
				 			<td>INQ</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'INQ')" /></td>
				 		</tr>
				 		<tr>
				 			<td>LTR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'LTR')" /></td>
				 		</tr>
				 		<tr>
				 			<td>MTQ</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'MTQ')" /></td>
				 		</tr>
				 		<tr>
				 			<td>OZA</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'OZA')" /></td>
				 		</tr>
				 		<tr>
				 			<td>OZI</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'OZI')" /></td>
				 		</tr>
				 		<tr>
				 			<td>PT</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'PT')" /></td>
				 		</tr>
				 		<tr>
				 			<td>PTI</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'PTI')" /></td>
				 		</tr>
				 		<tr>
				 			<td>QT</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'QT')" /></td>
				 		</tr>
				 		<tr>
				 			<td>QTI</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'QTI')" /></td>
				 		</tr>
				 		<tr>
				 			<td>FTK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'FTK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>INK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'INK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>KMK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'KMK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>MIK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'MIK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>MMK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'MMK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>MTK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'MTK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>YDK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'YDK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>CMK</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'CMK')" /></td>
				 		</tr>
				 		<tr>
				 			<td>1A</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', '1A')" /></td>
				 		</tr>
				 		<tr>
				 			<td>CMT</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'CMT')" /></td>
				 		</tr>
				 		<tr>
				 			<td>FOT</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'FOT')" /></td>
				 		</tr>
				 		<tr>
				 			<td>INH</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'INH')" /></td>
				 		</tr>
				 		<tr>
				 			<td>KTM</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'KTM')" /></td>
				 		</tr>
				 		<tr>
				 			<td>LY</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'LY')" /></td>
				 		</tr>
				 		<tr>
				 			<td>MTR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'MTR')" /></td>
				 		</tr>
				 		<tr>
				 			<td>OTHR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N202', 'OTHR')" /></td>
				 		</tr>
				 	</table>
				 	</div>
				 </div>
				 	<div id="payment_term_code_div" class="hide">
				(<a class="InterestRatesAlink">
					<xsl:attribute name="onclick">misys.helpPaymentTermCodesDialog();</xsl:attribute>	
					 <xsl:value-of select="localization:getGTPString($language, 'XSL_HELP_PAYMNT_TERM_CODES')"/>
				 </a>)
				 </div>
				 <div id="payment_term_code_help_container" class="hide">
				 	<div id="payment_term_code_help_table_container">
				 	<table border="1">
				 		<tr>
							<th><xsl:value-of select="localization:getGTPString($language, 'NAME')" /></th>
							<th><xsl:value-of select="localization:getGTPString($language, 'VALUE')" /></th>
				 		</tr>
				 		<tr>
				 			<td>CASH</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'CASH')" /></td>
				 		</tr>
				 		<tr>
				 			<td>EMTD</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'EMTD')" /></td>
				 		</tr>
				 		<tr>
				 			<td>EMTR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'EMTR')" /></td>
				 		</tr>
				 		<tr>
				 			<td>EPRD</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'EPRD')" /></td>
				 		</tr>
				 		<tr>
				 			<td>EPRR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'EPRR')" /></td>
				 		</tr>
				 		<tr>
				 			<td>IREC</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'IREC')" /></td>
				 		</tr>
				 		<tr>
				 			<td>PRMD</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'PRMD')" /></td>
				 		</tr>
				 		<tr>
				 			<td>PRMR</td>
				 			<td><xsl:value-of select="localization:getDecode($language, 'N208', 'PRMR')" /></td>
				 		</tr>
				 		</table>
				 	</div>
				 </div>
				 <div id="fscm_programme_code_div" class="hide">
				(<a class="InterestRatesAlink">
					<xsl:attribute name="onclick">misys.helpFSCMProgCodesDialog();</xsl:attribute>	
					 <xsl:value-of select="localization:getGTPString($language, 'XSL_HELP_FSCM_PROGRAMME_CODES')"/>
				 </a>)
				 </div>
				 <div id="fscm_programme_code_help_container" class="hide">
				 	<div id="fscm_programme_code_help_table_container">
				 	<table border="1">
				 		<tr>
							<th><xsl:value-of select="localization:getGTPString($language, 'NAME')" /></th>
							<th><xsl:value-of select="localization:getGTPString($language, 'VALUE')" /></th>
				 		</tr>
				 		<xsl:if test="$productcode='IP' and (securitycheck:hasPermission($rundata,'fscm_in_approved_financing_access')='true')">
					 		<tr>
					 			<td>04</td>
					 			<td><xsl:value-of select="localization:getDecode($language, 'N084', '04')" /></td>
					 		</tr>
				 		</xsl:if>
				 		<xsl:if test="$productcode='IP' and (securitycheck:hasPermission($rundata,'fscm_approved_financing_buyer_upload_access')='true')">
					 		<tr>
					 			<td>06</td>
					 			<td><xsl:value-of select="localization:getDecode($language, 'N084', '06')" /></td>
					 		</tr>
				 		</xsl:if>
				 		</table>
				 	</div>
				 </div>
			</div>
	</xsl:template>
	
	<!--********************************-->
	<!-- Populate Existing Column Stuff -->
	<!--********************************-->
	
	<!-- Creates a new Option element for the list of column -->
	<xsl:template match="column" mode="list">
		<xsl:variable name="codeval">
			<xsl:choose>
				<xsl:when test="name='iss_date' and ($productcode='IP' or $productcode='IN')">XSL_REPORT_COL_invoice_date</xsl:when>
				<xsl:when test="name='issuer_ref_id' and ($productcode='IP' or $productcode='IN')">XSL_REPORT_COL_invoice_ref_id</xsl:when>
				<xsl:otherwise>XSL_REPORT_COL_<xsl:value-of select="name"/></xsl:otherwise>
			</xsl:choose>
		</xsl:variable>
		<option>
			<xsl:attribute name="value"><xsl:value-of select="name"/></xsl:attribute>
			<xsl:value-of select="localization:getGTPString($language, $codeval)"/>
		</option>
	</xsl:template>
	
	<xsl:template name="update-column-information">
		<script>
			dojo.ready(function(){
			misys._config = (misys._config) || {};
			misys._config.mappedColumns = misys._config.mappedColumns || [];
			misys._config.matchedColumn = "Y";
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('UPLOAD_TYPE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_NO')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BK_APPLICANT_ACT_CUR_CODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('TXN_VALUE_DATE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BULK_CUSTOMER_REFERENCE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('NARRATIVE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_ACCOUNT_NUMBER')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('TRANSACTION_AMOUNT')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('FT_CUSTOMER_REFERENCE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_REFERENCE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_BANK_CODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('TRANSFER_PURPOSE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
		<!-- 	misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_COUNTERPARTY_ACTISO_CODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};  -->
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CHARGE_OPTION')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_REFERENCE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
		<!-- 	misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_REMITTANCE_CODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};  -->
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('FT_PAYMENT_DETAIL')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('FT_NOTIFY_BENEF')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};

						
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('ADV_SEND_MODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_ADDRESS_LINE_4')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_2')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_NAME_3')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('BENEFICIARY_POSTAL_CODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BANK_CODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTING_BRANCH_CODE')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_ID')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COLLECTORS_NAME')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_1')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_ADDRESS_LINE_2')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_COUNTRY')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_DOM')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('COUNTERPARTY_NAME')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('DRAWN_ON_COUNTRY')"/>"] = {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};

			<!-- MT103 -->
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CLEARING_SYSTEM')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_SY_IBAN_NO_MT202')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_SWIFT_BIC_CODE')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_NAME')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_ADDRESS_LINE_1')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_ADDRESS_LINE_2')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_DOM')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_CPTY_BANK_COUNTRY')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BRANCH_ADDRESS_FLAG')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_1')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_2')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_BRANCH_DOM')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			<!-- 
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_CLEARING_CODE')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_BENEFICIARY_BANK_CLEARING_CODE_DESC')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			 -->
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_NAME')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_ADDRESS_LINE_1')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_ADDRESS_LINE_2')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_DOM')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_COUNTRY')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			<!-- 
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_CLEARING_CODE')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_CLEARING_CODE_DESC')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};
			 -->
			misys._config.mappedColumns["<xsl:value-of select="technicalresource:getTechnicalResource('MT103_INTERMEDIARY_BANK_SWIFT_BIC_CODE')"/>"] =  {"dataType":"","value":"","minLength":"","maxLength":"","key":"","start":"","formatLength":"","dateFormat":"","dateFormatText":"","amountFormat":"","amountFormatText":""};

			// PO Upload Mapped Fields - ends here
			
			<!-- Before populating the column parameters, checking if the template is old or new. If template is old dispaly appropriate message --> 
			<xsl:for-each select="definition/column">
			if(misys._config.mappedColumns['<xsl:value-of select="name"/>'] === undefined)
			{
				misys._config.matchedColumn = "N";
				return;
			}
			</xsl:for-each>
			
			<!-- Populating column parameters -->
			<xsl:for-each select="definition/column">
			<xsl:if test="start[.!='']">
				misys._config.mappedColumns['<xsl:value-of select="name"/>'].start 	= <xsl:value-of select="start"/>;
			</xsl:if>
			<xsl:if test="length[.!='']">
				misys._config.mappedColumns['<xsl:value-of select="name"/>'].formatLength = <xsl:value-of select="length"/>;
			</xsl:if>
			<xsl:if test="type[.!='']">
				misys._config.mappedColumns['<xsl:value-of select="name"/>'].dataType = '<xsl:value-of select="type"/>';
			</xsl:if>
			<xsl:if test="key[.!='']">
				misys._config.mappedColumns['<xsl:value-of select="name"/>'].key = '<xsl:value-of select="key"/>';
			</xsl:if>
			<xsl:if test="format[.!='']">
				<xsl:choose>
					<xsl:when test="type[.='Number']">
						misys._config.mappedColumns['<xsl:value-of select="name"/>'].amountFormat = '<xsl:value-of select="format"/>';
						misys._config.mappedColumns['<xsl:value-of select="name"/>'].amountFormatText = '<xsl:value-of select="format"/>';
					</xsl:when>
					<xsl:when test="type[.='Date']">
						misys._config.mappedColumns['<xsl:value-of select="name"/>'].dateFormatText = '<xsl:value-of select="format"/>';
						misys._config.mappedColumns['<xsl:value-of select="name"/>'].dateFormat = '<xsl:value-of select="format"/>';
					</xsl:when>
				</xsl:choose>
			</xsl:if>
		</xsl:for-each>
		 });	
		</script>
	</xsl:template>
	
	<xsl:template name="convert-delimiter-value">
		<xsl:param name="value"/>
		<xsl:choose>
			<xsl:when test="$value = ','">comma</xsl:when>
			<xsl:otherwise><xsl:value-of select="$value"/></xsl:otherwise>
		</xsl:choose>
	</xsl:template>
	
</xsl:stylesheet>