<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
				xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
				xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
				exclude-result-prefixes="utils">
	<xsl:template name="product-additional-fields">	
		<xsl:if test="fx_rate_custom">
			<additional_field name="fx_rate_custom" type="string" scope="master">
				<xsl:value-of select="fx_rate_custom" />
			</additional_field>
		</xsl:if>
		
		<xsl:if test="fx_dealer_name">
			<additional_field name="fx_dealer_name" type="string" scope="master">
				<xsl:value-of select="fx_dealer_name" />
			</additional_field>
		</xsl:if>
		
		<xsl:if test="payment_details_ft">
			<additional_field name="payment_details_ft" type="string" scope="master">
				<xsl:value-of select="payment_details_ft" />
			</additional_field>
		</xsl:if>
		
		<xsl:if test="clearing_system">
			<additional_field name="clearing_system" type="string" scope="master">
				<xsl:value-of select="clearing_system" />
			</additional_field>
		</xsl:if>
		<xsl:if test="sy_iban_no_mt202">
			<additional_field name="sy_iban_no_mt202" type="string" scope="master">
				<xsl:value-of select="sy_iban_no_mt202" />
			</additional_field>
		</xsl:if>
		<xsl:if test="beneficiary_clearing_system_id">
			<additional_field name="beneficiary_clearing_system_id" type="string" scope="master">
				<xsl:value-of select="beneficiary_clearing_system_id" />
			</additional_field>
		</xsl:if>
		<xsl:if test="clearing_system_id">
			<additional_field name="clearing_system_id" type="string" scope="master">
				<xsl:value-of select="clearing_system_id" />
			</additional_field>
		</xsl:if>
		<xsl:if test="account_with_beneficiary_bank">
			<additional_field name="account_with_beneficiary_bank" type="string" scope="master">
				<xsl:value-of select="account_with_beneficiary_bank" />
			</additional_field>
		</xsl:if>
		
	</xsl:template>	
</xsl:stylesheet>