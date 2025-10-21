<?xml version="1.0"?>
<xsl:stylesheet version='1.0' xmlns:xsl='http://www.w3.org/1999/XSL/Transform'>

	<xsl:template name="product-additional-fields">
		<xsl:if test="fund_mf">
			<additional_field name="fund_mf" type="string" scope="master">
				<xsl:value-of select="fund_mf" />
			</additional_field>
		</xsl:if>
		<xsl:if test="order_number">
			<additional_field name="order_number" type="string" scope="master">
				<xsl:value-of select="order_number" />
			</additional_field>
		</xsl:if>
		<xsl:if test="unit_price">
			<additional_field name="unit_price" type="string" scope="master">
				<xsl:value-of select="unit_price" />
			</additional_field>
		</xsl:if>
		<xsl:if test="customer_number">
			<additional_field name="customer_number" type="string" scope="master">
				<xsl:value-of select="customer_number" />
			</additional_field>
		</xsl:if>
		<xsl:if test="applicant">
			<additional_field name="applicant" type="string" scope="master">
				<xsl:value-of select="applicant" />
			</additional_field>
		</xsl:if>	
		<xsl:if test="total_number">
			<additional_field name="total_number" type="string" scope="master">
				<xsl:value-of select="total_number" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_mode">
			<additional_field name="mf_mode" type="string" scope="master">
				<xsl:value-of select="mf_mode" />
			</additional_field>
		</xsl:if>
		<xsl:if test="units_held">
			<additional_field name="units_held" type="string" scope="master">
				<xsl:value-of select="units_held" />
			</additional_field>
		</xsl:if>
		
		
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
		<xsl:if test="mf_order_number">
			<additional_field name="mf_order_number" type="string" scope="master">
				<xsl:value-of select="mf_order_number" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_trn_ref">
			<additional_field name="mf_trn_ref" type="string" scope="master">
				<xsl:value-of select="mf_trn_ref" />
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
		
		<!-- the credit card transfer needs the beneficairy account id...  -->
		<xsl:if test="beneficiary_account_id">
			<additional_field name="beneficiary_account_id" type="string" scope="master">
				<xsl:value-of select="beneficiary_account_id" />
			</additional_field>
		</xsl:if>
		
		<xsl:if test="narrative_additional_instructions">
			<additional_field name="narrative_additional_instructions" type="string" scope="master">
				<xsl:value-of select="narrative_additional_instructions" />
			</additional_field>
		</xsl:if>
		
	</xsl:template>
</xsl:stylesheet>
