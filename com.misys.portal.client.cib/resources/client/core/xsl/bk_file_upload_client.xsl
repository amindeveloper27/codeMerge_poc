<?xml version="1.0" encoding="UTF-8"?>
<!--
##########################################################
Templates for

 Secure Email (SE) Form, Customer Side.
 
Copyright (c) 2000-2010 Misys (http://www.misys.com),
All Rights Reserved. 

version:   1.1
date:      13/01/12
author:    Pavan Kumar
email:     pavankumar.c@misys.com
##########################################################
-->


<xsl:stylesheet 
  version="1.0" 
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
  exclude-result-prefixes="localization">
  
  	<xsl:template name="bulk-product-collections">
		<script>
			dojo.ready(function(){
			dojo.require("dojox.collections.ArrayList");
			misys._config = misys._config || {};
			dojo.mixin(misys._config, {
					childSubProductsCollection : new Array(),
					childSubProductsCollectionPayroll : new Array(),
					flexiSubProductsCollection:new Array(),
					childSubProductsCollectionFP : new Array(),
					childSubProductsCollectionFR : new Array(),
					childSubProductsCollectionFU : new Array()
	       		});
	       	<!-- 	<xsl:if test="format='STANDARD'"> -->
	       		<!-- Build the list of File types available each of the BK types -->  
	       	<xsl:for-each select="avail_products/product">
       		    <xsl:variable name="customerBank" select="./configured_customer_bank"/>			       		
	       		<xsl:for-each select="bktype">
					<xsl:variable name="bkType" select="."/>
					<xsl:choose>
						<xsl:when test="$bkType/code[.='PAYRL']">
						    misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>'] = misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>'] || [];
							misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>'] = misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>'] || [];
							<xsl:for-each select="$bkType/payroll_type">
								<xsl:variable name="payrollType" select="."/>
								misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>']['<xsl:value-of select="$payrollType/code"/>'] = misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>']['<xsl:value-of select="$payrollType/code"/>'] || [];
								<xsl:for-each select="$payrollType/entity">
									 misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>']['<xsl:value-of select="$payrollType/code"/>']['<xsl:value-of select="."/>'] = new Array(<xsl:value-of select='count($bkType/payroll_type)'/>);
								</xsl:for-each>
								misys._config.childSubProductsCollectionPayroll['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>']['<xsl:value-of select="$payrollType/code"/>']['<xsl:value-of select="$payrollType/entity"/>'] = [
								<xsl:for-each select="$payrollType/bk_sub_product_code">
								    { 
		   								value:"<xsl:value-of select="./file_type"/>",name:"<xsl:value-of select="./file_type"/>",
   					                    accountFlag:"<xsl:value-of select="./account_flag"/>",valueDateFlag:"<xsl:value-of select="./value_date_flag"/>",
   					                    formatName:"<xsl:value-of select="./format_name"/>",mapCode:"<xsl:value-of select="./map_code"/>",
   					                    formatType:"<xsl:value-of select="./format_type"/>",ammendable:"<xsl:value-of  select="./amendable"/>",
   					                    fileEncrypted:"<xsl:value-of select="./file_encrypted"/>",overrideDuplicateReference:"<xsl:value-of select="./override_duplicate_reference"/>",
   					                    payRollType:"<xsl:value-of select="./payroll_type"/>",productGroup:"<xsl:value-of select="./product_group"/>",productType:"<xsl:value-of select="./product_type"/>",
   					                    fileTypePermissoin:"<xsl:value-of select="./file_type_permission"/>"
		   							}
		   							<xsl:if test="not(position()=last())">,</xsl:if>
								</xsl:for-each>
								];
							</xsl:for-each>
						</xsl:when>
						<xsl:otherwise>
								misys._config.childSubProductsCollection['<xsl:value-of select="$customerBank"/>'] = misys._config.childSubProductsCollection['<xsl:value-of select="$customerBank"/>'] || []						
								misys._config.childSubProductsCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>'] = misys._config.childSubProductsCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>'] || []
								<xsl:for-each select="$bkType/entity">
									 misys._config.childSubProductsCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>']['<xsl:value-of select="."/>'] = new Array(<xsl:value-of select='count($bkType/bk_sub_product_code)'/>);
								</xsl:for-each>
								misys._config.childSubProductsCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="$bkType/code"/>']['<xsl:value-of select="$bkType/entity"/>'] = [
								<xsl:for-each select="$bkType/bk_sub_product_code">
								    { 
								        value:"<xsl:value-of select="./file_type"/>",name:"<xsl:value-of select="./file_type"/>",
   					                    accountFlag:"<xsl:value-of select="./account_flag"/>",valueDateFlag:"<xsl:value-of select="./value_date_flag"/>",
   					                    formatName:"<xsl:value-of select="./format_name"/>",mapCode:"<xsl:value-of select="./map_code"/>",
   					                    formatType:"<xsl:value-of select="./format_type"/>",ammendable:"<xsl:value-of  select="./amendable"/>",
   					                    fileEncrypted:"<xsl:value-of select="./file_encrypted"/>",overrideDuplicateReference:"<xsl:value-of select="./override_duplicate_reference"/>",
   					                    payRollType:"<xsl:value-of select="./payroll_type"/>",productGroup:"<xsl:value-of select="./product_group"/>",productType:"<xsl:value-of select="./product_type"/>",
   					                    fileTypePermissoin:"<xsl:value-of select="./file_type_permission"/>"
		   							}
		   							<xsl:if test="not(position()=last())">,</xsl:if>
								</xsl:for-each>
								];
						</xsl:otherwise>
					</xsl:choose>
				</xsl:for-each>
			</xsl:for-each>	
					<!-- Java Script For Configration of Upload Template Type Payment -->
					<xsl:variable name="templatetype" select="upload_templates/upload_template[./product_code='FP']"/>
					misys._config.childSubProductsCollectionFP['<xsl:value-of select="$templatetype/product_code"/>'] = misys._config.childSubProductsCollectionFP['<xsl:value-of select="$templatetype/product_code"/>'];
					misys._config.childSubProductsCollectionFP['<xsl:value-of select="$templatetype/product_code"/>'] = new Array(<xsl:value-of select='count($templatetype/product_code)'/>);
					misys._config.childSubProductsCollectionFP['<xsl:value-of select="$templatetype/product_code"/>'] = [
					<xsl:for-each select="upload_templates/upload_template[./product_code='FP']">
					    { 
					        value:"<xsl:value-of select="./upload_template_id"/>",name:"<xsl:value-of select="./name"/>",
 					        accountFlag:"Y",valueDateFlag:"N",
 					        formatName:"Portal_CSV",mapCode:"PCSV",
 					        formatType:"CSV",ammendable:"Y",
 					        fileEncrypted:"N",overrideDuplicateReference:"Y",
 					        payRollType:"**",productGroup:"PAYMT",productType:"UPINT",
 					        fileTypePermissoin:"no_permission"

  						}
  						<xsl:if test="not(position()=last())">,</xsl:if>
					</xsl:for-each>
					];

					<!-- Java Script For Configration of Upload Template Type Cashier Order -->
					<xsl:variable name="templatetype" select="upload_templates/upload_template[./product_code='FR']"/>
					misys._config.childSubProductsCollectionFR['<xsl:value-of select="$templatetype/product_code"/>'] = misys._config.childSubProductsCollectionFR['<xsl:value-of select="$templatetype/product_code"/>'];
					misys._config.childSubProductsCollectionFR['<xsl:value-of select="$templatetype/product_code"/>'] = new Array(<xsl:value-of select='count($templatetype/product_code)'/>);
					misys._config.childSubProductsCollectionFR['<xsl:value-of select="$templatetype/product_code"/>'] = [
					<xsl:for-each select="upload_templates/upload_template[./product_code='FR']">
					    { 
					        value:"<xsl:value-of select="./upload_template_id"/>",name:"<xsl:value-of select="./name"/>",
 					        accountFlag:"Y",valueDateFlag:"N",
 					        formatName:"Portal_CSV",mapCode:"PCSV",
 					        formatType:"CSV",ammendable:"Y",
 					        fileEncrypted:"N",overrideDuplicateReference:"Y",
 					        payRollType:"**",productGroup:"COLCO",productType:"UPICO",
 					        fileTypePermissoin:"no_permission"
  						}
  						<xsl:if test="not(position()=last())">,</xsl:if>
					</xsl:for-each>
					];
					<!-- Java Script For Configration of Upload Template Type Demand Draft -->
					<xsl:variable name="templatetype" select="upload_templates/upload_template[./product_code='FU']"/>
					misys._config.childSubProductsCollectionFU['<xsl:value-of select="$templatetype/product_code"/>'] = misys._config.childSubProductsCollectionFU['<xsl:value-of select="$templatetype/product_code"/>'];
					misys._config.childSubProductsCollectionFU['<xsl:value-of select="$templatetype/product_code"/>'] = new Array(<xsl:value-of select='count($templatetype/product_code)'/>);
					misys._config.childSubProductsCollectionFU['<xsl:value-of select="$templatetype/product_code"/>'] = [
					<xsl:for-each select="upload_templates/upload_template[./product_code='FU']">
					    { 
					        value:"<xsl:value-of select="./upload_template_id"/>",name:"<xsl:value-of select="./name"/>",
 					        accountFlag:"Y",valueDateFlag:"N",
 					        formatName:"Portal_CSV",mapCode:"PCSV",
 					        formatType:"CSV",ammendable:"Y",
 					        fileEncrypted:"N",overrideDuplicateReference:"Y",
 					        payRollType:"**",productGroup:"COLDD",productType:"UPIDD",
 					        fileTypePermissoin:"no_permission"
  						}
  						<xsl:if test="not(position()=last())">,</xsl:if>
					</xsl:for-each>
					];

				
				
				<!-- Build list of bulk types for each of the entity -->
				function isBkTypePresent(bkcollection, bktype)
				{
					for (var i=0; i &lt; bkcollection.length; i++) {
						
						var obj = bkcollection[i];
						if(obj.value === bktype)
							{
							return true;
							}
					}
					return false;
				};
				misys._config.bkTypeCollection = [];
			<xsl:for-each select="avail_products/product">
       			<xsl:variable name="customerBank" select="./configured_customer_bank"/>		
				<xsl:for-each select="bktype/payroll_type">
				<!-- Entities in case of payroll are at payroll types,as payroll types are different for pay roll
					type to check payroll type permission iterate on payroll type and build unique list of bk type
					payroll  for each entity -->
					 <xsl:variable name="replaceEntity">
					 	<xsl:call-template name="string-replace-all">
							<xsl:with-param name="text" select="entity" />
							<xsl:with-param name="replace" select="' '" />
							<xsl:with-param name="by" select="'_'" />
						</xsl:call-template>
					 </xsl:variable>
							var object = {
											value:"<xsl:value-of select="./../code"/>",name:"<xsl:value-of select="./../description"/>"
										 };
							var bkType = '<xsl:value-of select="./../code"/>'.toString();
							misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>'] = misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>'] || [];							
							misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'] = misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'] || [];
 							misys._config.bkTypeCollectionTracker_entity = misys._config.bkTypeCollectionTracker_entity || new dojox.collections.ArrayList();
						 	if(!isBkTypePresent(misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'],bkType))
						  	{	
								misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'].push(
		   								object
		   							);
		   					}
							misys._config.bkTypeCollectionTracker_entity.add(bkType);
					
				</xsl:for-each>
			</xsl:for-each>
			<xsl:for-each select="avail_products/product">
	       		<xsl:variable name="customerBank" select="./configured_customer_bank"/>
				<xsl:for-each select="bktype[.!='PAYRL']">
					
						misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>'] = misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>'] || [];					
						misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'] =misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'] || [];
						misys._config.bkTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'].push(
						    { 
   								value:"<xsl:value-of select="code"/>",name:"<xsl:value-of select="description"/>"
   							}
						);
					
				</xsl:for-each>
			</xsl:for-each>
				<!--  Build list of pay available roll types for each of the entities -->
				misys._config.payrollTypeCollection = [];
				<xsl:for-each select="avail_products/product">
		       		<xsl:variable name="customerBank" select="./configured_customer_bank"/>			
					<xsl:for-each select="bktype/payroll_type">
						misys._config.payrollTypeCollection['<xsl:value-of select="$customerBank"/>'] = misys._config.payrollTypeCollection['<xsl:value-of select="$customerBank"/>'] || [];				
						misys._config.payrollTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'] = misys._config.payrollTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'] || [];
						misys._config.payrollTypeCollection['<xsl:value-of select="$customerBank"/>']['<xsl:value-of select="entity"/>'].push(
						    { 
   								value:"<xsl:value-of select="code"/>",name:"<xsl:value-of select="description"/>"
   							}
						);
					</xsl:for-each>
				</xsl:for-each>
			});
		</script>  		
  	</xsl:template>
  
  <xsl:template name="file-upload-general-details">
   <!-- Hidden fields. -->
   <div>
    <xsl:call-template name="hidden-field">
     <xsl:with-param name="name">ref_id</xsl:with-param>
    </xsl:call-template>
    <xsl:call-template name="hidden-field">
     <xsl:with-param name="name">se_type</xsl:with-param>
    </xsl:call-template>   
    <!-- Don't display this in unsigned mode. -->
    <xsl:if test="$displaymode='edit'">
     <xsl:call-template name="hidden-field">
      <xsl:with-param name="name">appl_date</xsl:with-param>
     </xsl:call-template>
    </xsl:if>
      <xsl:call-template name="hidden-field">
      <xsl:with-param name="name">format</xsl:with-param>
       <xsl:with-param name="value"><xsl:value-of select="format"/></xsl:with-param>
     </xsl:call-template>
   </div>
	<xsl:if test="entities[number(.) &gt; 0]">
		<xsl:call-template name="address">
		      <xsl:with-param name="show-entity">Y</xsl:with-param>
		      <xsl:with-param name="show-name">N</xsl:with-param>
		      <xsl:with-param name="show-address">N</xsl:with-param>
		      <xsl:with-param name="prefix">applicant</xsl:with-param>
		      <xsl:with-param name="override-product-code">SE</xsl:with-param>
	     </xsl:call-template>
	 </xsl:if> 
      <xsl:call-template name="hidden-field">
  			<xsl:with-param name="name">applicant_name</xsl:with-param>
  	  </xsl:call-template>   
  	  <xsl:call-template name="hidden-field">
		       <xsl:with-param name="name">applicant_abbv_name</xsl:with-param>
	  </xsl:call-template>
  	  <xsl:call-template name="hidden-field">
		    <xsl:with-param name="name">applicant_address_line_1</xsl:with-param>
	  </xsl:call-template>
	  <xsl:call-template name="hidden-field">
		       <xsl:with-param name="name">applicant_address_line_2</xsl:with-param>
	  </xsl:call-template>
	  <xsl:call-template name="hidden-field">
		       <xsl:with-param name="name">applicant_dom</xsl:with-param>
	  </xsl:call-template>   
    
    <!-- Bank to which Bulk-order needs to be linked to. -->
	<xsl:if test="$isMultiBank='Y'">
		<xsl:choose>
			<xsl:when test="$displaymode = 'edit'">
				<xsl:call-template name="select-field">
					<xsl:with-param name="label">CUSTOMER_BANK_LABEL</xsl:with-param>
					<xsl:with-param name="name">customer_bank</xsl:with-param>
					<xsl:with-param name="required">Y</xsl:with-param>
				</xsl:call-template>
			</xsl:when>
			<xsl:otherwise>
				 <xsl:call-template name="input-field">
					<xsl:with-param name="label">CUSTOMER_BANK_LABEL</xsl:with-param>
					<xsl:with-param name="name">customer_bank</xsl:with-param>
					<xsl:with-param name="override-displaymode">view</xsl:with-param>
					<xsl:with-param name="disabled">Y</xsl:with-param>
	   			</xsl:call-template>
			</xsl:otherwise>
		</xsl:choose>
		<xsl:call-template name="hidden-field">
			<xsl:with-param name="name">customer_bank_hidden</xsl:with-param>
			<xsl:with-param name="value"><xsl:value-of select="customer_bank"/></xsl:with-param>
		</xsl:call-template>
	</xsl:if>
	<xsl:call-template name="input-field">
     <xsl:with-param name="label">XSL_UPLOAD_FILE_DESCRIPTION</xsl:with-param>
     <xsl:with-param name="name">upload_description</xsl:with-param>
     <xsl:with-param name="maxsize">50</xsl:with-param>
   	</xsl:call-template>
   	<xsl:call-template name="input-field">
     <xsl:with-param name="label">XSL_UPLOAD_FILE_REFERENCE</xsl:with-param>
     <xsl:with-param name="name">reference</xsl:with-param>
     <xsl:with-param name="maxsize">20</xsl:with-param>
    </xsl:call-template>  
    <xsl:if test="format='STANDARD'">
	<xsl:call-template name="select-field">
	  <xsl:with-param name="label">XSL_BK_PRODUCT_GROUP_LABEL</xsl:with-param>
	  <xsl:with-param name="required">Y</xsl:with-param>
	  <xsl:with-param name="name">bk_type</xsl:with-param>
	  <xsl:with-param name="value"><xsl:value-of select="bk_type"/></xsl:with-param>
	</xsl:call-template>

	<xsl:if test="$displaymode='edit' or ($displaymode='view' and bk_type='PAYRL')">
		<div id="payrolltype">
		<xsl:call-template name="select-field">
			<xsl:with-param name="label">XSL_BK_PAYROLL_TYPE_LABEL</xsl:with-param>
			<xsl:with-param name="name">payroll</xsl:with-param>
			<xsl:with-param name="required">N</xsl:with-param>
		</xsl:call-template>								
		</div>
	 </xsl:if>
  </xsl:if>	 
   <xsl:call-template name="select-field">
     <xsl:with-param name="label">XSL_UPLOAD_FILE_TYPE</xsl:with-param>
     <xsl:with-param name="name">upload_file_type</xsl:with-param>
     <xsl:with-param name="required">Y</xsl:with-param>
	</xsl:call-template>
	 	
	<!--xsl:call-template name="select-field">
	  <xsl:with-param name="label">XSL_BK_PRODUCT_GROUP_LABEL</xsl:with-param>
	  <xsl:with-param name="required">Y</xsl:with-param>
	  <xsl:with-param name="name">bk_template_product_group</xsl:with-param>
	  <xsl:with-param name="value"><xsl:value-of select="product_group"/></xsl:with-param>
 	  <xsl:with-param name="options">			
		<option>
	   		<xsl:attribute name="value">FP</xsl:attribute>     		
	 	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_PAYMENT')"/> 
	 	</option>
	 	<option>
	 		<xsl:attribute name="value">FR</xsl:attribute>     		
	 	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_PAYROLL')"/> 
	 	</option>
	 	<option>
	 		<xsl:attribute name="value">FU</xsl:attribute>     		
	 	    <xsl:value-of select="localization:getGTPString($language, 'XSL_BULK_COLLECTION')"/> 
	    </option>
	</xsl:with-param>
	</xsl:call-template-->

	<!--div id="uploadtemplateid">
		<xsl:call-template name="select-field">
			<xsl:with-param name="label">XSL_UPLOAD_FILE_TYPE</xsl:with-param>
	    	<xsl:with-param name="name">upload_template_id</xsl:with-param>
	    	<xsl:with-param name="value"><xsl:value-of select="upload_template_id"/></xsl:with-param-->
	    	<!--xsl:with-param name="options">
	    		<xsl:apply-templates select="upload_templates/upload_template[./product_code='FP']"/>
	    	</xsl:with-param-->
	    	<!-- xsl:with-param name="required">Y</xsl:with-param-->
		<!--/xsl:call-template>
	</div-->
						    
    <!-- <div id="account-flag">
   <xsl:call-template name="user-account-field">
	<xsl:with-param name="label">XSL_TRANSFER_FROM</xsl:with-param>			
    <xsl:with-param name="name">applicant</xsl:with-param>
    <xsl:with-param name="entity-field">entity</xsl:with-param>
    <xsl:with-param name="required">Y</xsl:with-param>
    <xsl:with-param name="dr-cr">debit</xsl:with-param>
    <xsl:with-param name="show-product-types">N</xsl:with-param>
    <xsl:with-param name="product_types-as-js">Y</xsl:with-param>
    <xsl:with-param name="product_types">'BK:'+dijit.byId('product_type').get('value')</xsl:with-param>
    xsl:with-param name="product_types">FT:MT101,FT:FI202,FT:FI103,FT:MT103,FT:IBG,FT:IAFT,FT:MEPS,FT:PICO,FT:PIDD,FT:IBGEX,FT:GPC</xsl:with-param
    <xsl:with-param name="product-types-required">N</xsl:with-param>
  </xsl:call-template> 
    </div> -->
   <!--  <xsl:call-template name="input-field">
     <xsl:with-param name="label">XSL_UPLOAD_VALUE_DATE</xsl:with-param>
     <xsl:with-param name="name">value_date</xsl:with-param>
   	 <xsl:with-param name="size">10</xsl:with-param>
     <xsl:with-param name="maxsize">10</xsl:with-param>
     <xsl:with-param name="fieldsize">small</xsl:with-param>
     <xsl:with-param name="type">date</xsl:with-param>
     <xsl:with-param name="swift-validate">N</xsl:with-param>
    </xsl:call-template> -->
    <xsl:call-template name="hidden-field">
	 <xsl:with-param name="name">product_group</xsl:with-param>
	</xsl:call-template>
    <xsl:call-template name="hidden-field">
      <xsl:with-param name="name">format_name</xsl:with-param>
  	</xsl:call-template>
  	<xsl:call-template name="hidden-field">
     <xsl:with-param name="name">map_code</xsl:with-param>
  	</xsl:call-template>
  	<xsl:call-template name="hidden-field">
     <xsl:with-param name="name">format_type</xsl:with-param>
  	</xsl:call-template>
  	<xsl:call-template name="hidden-field">
     <xsl:with-param name="name">amendable</xsl:with-param>
  	</xsl:call-template>
  	<xsl:call-template name="hidden-field">
     <xsl:with-param name="name">file_encrypted</xsl:with-param>
  	</xsl:call-template>
  	<xsl:call-template name="hidden-field">
     <xsl:with-param name="name">override_duplicate_reference</xsl:with-param>
  	</xsl:call-template>
  	<xsl:call-template name="hidden-field">
     <xsl:with-param name="name">payroll_type</xsl:with-param>
  	</xsl:call-template>
	<xsl:call-template name="hidden-field">
	 <xsl:with-param name="name">product_type</xsl:with-param>
	</xsl:call-template>
	<xsl:call-template name="hidden-field">
	 <xsl:with-param name="name">file_type_permission</xsl:with-param>
	</xsl:call-template>
    <xsl:call-template name="hidden-field">
	 <xsl:with-param name="name">file_type_name</xsl:with-param>
	</xsl:call-template>
   

  </xsl:template>



	<xsl:template match="upload_template">
		<option>
			<xsl:attribute name="value"><xsl:value-of select="upload_template_id"/></xsl:attribute>
			<xsl:value-of select="name"/>
		</option>
	</xsl:template>
  
</xsl:stylesheet>