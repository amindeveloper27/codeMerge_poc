<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE xsl:stylesheet [
	<!ENTITY nbsp "&#160;">
]>

<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
	xmlns:xmlRender="xalan://com.misys.portal.product.util.XMLProductRender"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
    xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
	xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
	xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
	xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
	exclude-result-prefixes="xmlRender localization securitycheck utils security defaultresource">

	<!--
		Global Parameters. These are used in the imported XSL, and to set
		global params in the JS
	-->
	<xsl:param name="rundata" />
	<xsl:param name="language">en</xsl:param>
	<xsl:param name="mode">DRAFT</xsl:param>
	<xsl:param name="displaymode">edit</xsl:param> <!-- set to edit for form, view to view data. -->
	<xsl:param name="collaborationmode">none</xsl:param>
	<!--
		set to none, counterparty or bank, depending on whether we are in a
		collab summary screen
	-->	
	<xsl:param name="product-code">PO</xsl:param>
	<xsl:param name="main-form-name">fakeform1</xsl:param>
	<xsl:param name="realform-action"><xsl:value-of select="$contextPath" /><xsl:value-of select="$servletPath" />/screen/PurchaseOrderScreen</xsl:param>

	<!-- if value = 'TEMPLATE', open all dynamic input forms -->
	<xsl:param name="option" />

	<!-- All marks used to shown/hidden form's sections-->
	<xsl:param name="section_po_line_items" />
	<xsl:param name="section_po_amount_details" />
	<xsl:param name="section_po_payment_terms" />
	<xsl:param name="section_po_settlement_terms" />
	<xsl:param name="section_po_documents_required" />
	<xsl:param name="section_po_shipment_details" />
	<xsl:param name="section_po_inco_terms" />
	<xsl:param name="section_po_routing_summary" />
	<xsl:param name="section_po_user_info" />
	<xsl:param name="section_po_contact" />

	<xsl:param name="section_line_item_po_reference">N</xsl:param>
	<xsl:param name="section_line_item_adjustments_details" />
	<xsl:param name="section_line_item_taxes_details" />
	<xsl:param name="section_line_item_freight_charges_details" />
	<xsl:param name="section_line_item_shipment_details" />
	<xsl:param name="section_line_item_inco_terms_details" />
	<xsl:param name="section_line_item_total_net_amount_details" />
	<xsl:param name="section_line_item_routing_summary"/>
	<xsl:param name="section_shipment_sub_schedule"/>
	

	<!-- <xsl:param name="section_li_product" />
	<xsl:param name="section_li_amount_details" />
	<xsl:param name="section_li_shipment_details" />
	<xsl:param name="section_li_inco_terms" />
	<xsl:param name="section_li_routing_summary" />-->

	<xsl:include href="../../../openaccount/xsl/po_common.xsl" />
	<xsl:include href="../../../core/xsl/products/product_addons.xsl" />
	<xsl:include href="../../../core/xsl/common/com_cross_references.xsl" />
	<xsl:include href="../../../core/xsl/system/sy_reauthenticationdialog.xsl" />
	<xsl:include href="../../../Audit/audittrail.xsl"/>

	<!-- Global Imports. -->
	<xsl:include href="../../../core/xsl/common/trade_common.xsl" />

	<xsl:output method="html" version="4.01" indent="no"
		encoding="UTF-8" omit-xml-declaration="yes" />
	<xsl:template match="/">
		<xsl:apply-templates select="po_tnx_record" />
	</xsl:template>

	<!--TEMPLATE Main-->

	<xsl:template match="po_tnx_record">
		<!-- Preloader  -->
		<xsl:call-template name="loading-message" />

		<!-- ***************************** -->
		<!-- Widgets' template declaration -->
		<!-- ***************************** -->
		<!-- Line Items declaration -->
		<xsl:call-template name="line-items-declaration" />
		<!-- Product Identifiers declaration -->
		<xsl:call-template name="product-identifiers-declaration" />
		<!-- Product Categories declaration -->
		<xsl:call-template name="product-categories-declaration" />
		<!-- Product Characteristics declaration -->
		<xsl:call-template name="product-characteristics-declaration" />
		<!-- Adjustments declaration -->
		<xsl:call-template name="adjustments-declaration" />
		<!-- Payments declaration -->
		<xsl:call-template name="payment-terms-declaration" />
		<!-- Taxes declaration -->
		<xsl:call-template name="taxes-declaration" />
		<!-- Freight Charges declaration -->
		<xsl:call-template name="freight-charges-declaration" />
		<!-- Incoterms declaration -->
		<xsl:call-template name="incoterms-declaration" />
		<!-- User defined informations declaration buyer -->
		<xsl:call-template name="user-defined-informations-declaration" >
			<xsl:with-param name="user_info_type">01</xsl:with-param>
		</xsl:call-template>
		<!-- User defined informations declaration seller -->
		<xsl:call-template name="user-defined-informations-declaration" >
			<xsl:with-param name="user_info_type">02</xsl:with-param>
		</xsl:call-template>
		
		<xsl:call-template name="contact-details-declaration" />
		
		<xsl:call-template name="individual-routing-summary-declaration" />
		
		<xsl:call-template name="transport-by-air-dept-details-declaration" />
		
		<xsl:call-template name="transport-by-air-dest-details-declaration" />
		
		<xsl:call-template name="transport-by-sea-discharge-port-details-declaration"/>
		
		<xsl:call-template name="transport-by-sea-loading-port-details-declaration"/>
		
		<xsl:call-template name="transport-by-rail-receipt-place-details-declaration"/>
		
		<xsl:call-template name="transport-by-rail-delivery-place-details-declaration"/>
		
		<xsl:call-template name="transport-by-road-receipt-place-details-declaration"/>
		
		<xsl:call-template name="transport-by-road-delivery-place-details-declaration"/>
		
		<xsl:call-template name="sub-shipment-schedule-declaration"/>	
		
		
					
		<!-- ******************* -->
		<!-- Purchase Order form -->
		<!-- ******************* -->
		<div>
			<xsl:attribute name="id"><xsl:value-of select="$displaymode" /></xsl:attribute>

			<!-- Form #0 : Main Form -->
			<xsl:call-template name="form-wrapper">
				<xsl:with-param name="name" select="$main-form-name" />
				<xsl:with-param name="validating">Y</xsl:with-param>
				<xsl:with-param name="content">
					<!--  Display common menu.  -->
					<xsl:call-template name="menu">
					<xsl:with-param name="show-return">Y</xsl:with-param>
					</xsl:call-template>
					
					<xsl:call-template name="server-message">
						<xsl:with-param name="name">server_message</xsl:with-param>
						<xsl:with-param name="content">
							<xsl:for-each select="message">
								<xsl:value-of select="." disable-output-escaping="yes"/>
							</xsl:for-each>
						</xsl:with-param>
						<xsl:with-param name="appendClass">serverMessage</xsl:with-param>
					</xsl:call-template>
					
					
					<!-- <xsl:if test="error_msg != ''"> 
						<xsl:call-template name ="warnings" />
					</xsl:if> -->
					
					<!-- Disclaimer Notice -->
					<xsl:call-template name="disclaimer" />

					<xsl:apply-templates select="cross_references"
						mode="hidden_form" />
					<xsl:call-template name="hidden-fields" />
					<xsl:call-template name="general-details" />

					<!-- Bank details -->
					<xsl:call-template name="bank-details" />
					
					<!-- Goods details -->
					<xsl:call-template name="oa-goods-details" />
 
					<!-- Amount details -->
					<xsl:if test="$section_po_amount_details!='N'">
						<xsl:call-template name="amount-details" />
					</xsl:if>
					
					<!-- Payment details -->
					<xsl:if test="$section_po_payment_terms!='N'">
						<xsl:call-template name="oa-payment-terms" />
					</xsl:if>
					
					<!--Settlement Terms Details-->
					<xsl:if test="$section_po_settlement_terms!='N'">
						<xsl:call-template name="oa-settlement-terms" />
					</xsl:if>
					
					<!--Documents required Details-->
					<xsl:if test="$section_po_documents_required!='N'">
						<xsl:call-template name="documents-required" />
					</xsl:if>
					
					<!--Inco Terms-->
					<xsl:if test="$section_po_inco_terms!='N'">
						<xsl:call-template name="inco-terms" />
					</xsl:if>
					
					<!--Routing summary Details-->
					<xsl:if test="$section_po_routing_summary!='N'">
						<xsl:call-template name="routing-summary" />
					</xsl:if>
					
					<!--User Details-->
					<xsl:if test="$section_po_user_info!='N'">
						<xsl:call-template name="user-details" />
					</xsl:if>
					
					<!--Contact Details-->
					<xsl:if test="$section_po_contact!='N' and tnx_type_code[.!='03']">
						<xsl:call-template name="contact-details" />
					</xsl:if>
					
					<!-- comments for return -->
				    <xsl:call-template name="comments-for-return">
					 	<xsl:with-param name="value"><xsl:value-of select="return_comments"/></xsl:with-param>
					 	<xsl:with-param name="mode"><xsl:value-of select="$mode"/></xsl:with-param>
				   	</xsl:call-template>
					
				</xsl:with-param>
			</xsl:call-template>
		</div>
		
		<!-- Form #1 : Attach Files -->
		<xsl:choose>
			<xsl:when test="$displaymode = 'edit' or ($displaymode != 'edit' and $mode = 'UNSIGNED')">
				<xsl:call-template name="attachments-file-dojo">
					<xsl:with-param name="attachment-group">purchaseorder</xsl:with-param>
				</xsl:call-template>
			</xsl:when>
			<xsl:otherwise>
				<xsl:if test="$option ='DETAILS'">
				<xsl:call-template name="attachments-file-dojo">
		          	<xsl:with-param name="existing-attachments" select="attachments/attachment[type = '01']"/>
		          	<xsl:with-param name="legend">XSL_HEADER_CUSTOMER_FILE_UPLOAD</xsl:with-param>
		          	<xsl:with-param name="attachment-group">summarycustomer</xsl:with-param>
	          	</xsl:call-template>
	          	<xsl:call-template name="attachments-file-dojo">
		          	<xsl:with-param name="existing-attachments" select="attachments/attachment[type = '02']"/>
		          	<xsl:with-param name="legend">XSL_HEADER_BANK_FILE_UPLOAD</xsl:with-param>
		          	<xsl:with-param name="attachment-group">summarybank</xsl:with-param>
	          	</xsl:call-template>
	          	</xsl:if>
			</xsl:otherwise>
		</xsl:choose>

		<!-- Table of Contents -->
		<xsl:call-template name="toc" />

		<!--  Collaboration Window  -->
		<xsl:call-template name="collaboration">
			<xsl:with-param name="editable">true</xsl:with-param>
			<xsl:with-param name="productCode">
				<xsl:value-of select="$product-code" />
			</xsl:with-param>
			<xsl:with-param name="contextPath">
				<xsl:value-of select="$contextPath" />
			</xsl:with-param>
			<xsl:with-param name="bank_name_widget_id">issuing_bank_name</xsl:with-param>
			<xsl:with-param name="bank_abbv_name_widget_id">issuing_bank_abbv_name</xsl:with-param>
		</xsl:call-template>

		<!-- Display common menu, this time outside the form -->
		<xsl:call-template name="menu">
			<xsl:with-param name="second-menu">Y</xsl:with-param>
			<xsl:with-param name="show-return">Y</xsl:with-param>
		</xsl:call-template>
		
		<!-- The form that's submitted -->
		<xsl:call-template name="realform" />
		<!-- Reauthentication -->
      <xsl:call-template name="reauthentication"/>
		
		<!-- CIB Customization Audit Trail -->
	<xsl:call-template name="audittrail"/>
	
		<!-- Javascript and Dojo imports  -->
		<xsl:call-template name="js-imports" />

	</xsl:template>

</xsl:stylesheet>
