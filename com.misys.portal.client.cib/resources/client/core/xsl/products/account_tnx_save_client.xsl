<?xml version="1.0" encoding="UTF-8" ?>
<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  	xmlns:utils="xalan://com.misys.portal.common.tools.Utils">

<xsl:template name="product-additional-fields">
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
		<xsl:if test="intermediary_bank_swift_bic_code">
			<additional_field name="intermediary_bank_swift_bic_code" type="string" scope="master">
				<xsl:value-of select="intermediary_bank_swift_bic_code" />
			</additional_field>
		</xsl:if>
		<xsl:if test="clearing_system_id">
			<additional_field name="clearing_system_id" type="string" scope="master">
				<xsl:value-of select="clearing_system_id" />
			</additional_field>
		</xsl:if>
		<xsl:if test="intermediary_bank_name">
			<additional_field name="intermediary_bank_name" type="string" scope="master">
				<xsl:value-of select="intermediary_bank_name" />
			</additional_field>
		</xsl:if>
		<xsl:if test="intermediary_bank_address_line_1">
			<additional_field name="intermediary_bank_address_line_1" type="string" scope="master">
				<xsl:value-of select="intermediary_bank_address_line_1" />
			</additional_field>
		</xsl:if>
		<xsl:if test="intermediary_bank_address_line_2">
			<additional_field name="intermediary_bank_address_line_2" type="string" scope="master">
				<xsl:value-of select="intermediary_bank_address_line_2" />
			</additional_field>
		</xsl:if>
		<xsl:if test="intermediary_bank_dom">
			<additional_field name="intermediary_bank_dom" type="string" scope="master">
				<xsl:value-of select="intermediary_bank_dom" />
			</additional_field>
		</xsl:if>
		<xsl:if test="intermediary_bank_dom">
			<additional_field name="intermediary_bank_dom" type="string" scope="master">
				<xsl:value-of select="intermediary_bank_dom" />
			</additional_field>
		</xsl:if>
		<xsl:if test="intermediary_bank_country">
			<additional_field name="intermediary_bank_country" type="string" scope="master">
				<xsl:value-of select="intermediary_bank_country" />
			</additional_field>
		</xsl:if>
		<xsl:if test="account_with_beneficiary_bank">
			<additional_field name="account_with_beneficiary_bank" type="string" scope="master">
				<xsl:value-of select="account_with_beneficiary_bank" />
			</additional_field>
		</xsl:if>
		
</xsl:template>

</xsl:stylesheet>
