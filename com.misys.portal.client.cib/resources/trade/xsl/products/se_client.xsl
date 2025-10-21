<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

	<xsl:template name="product-additional-fields">
		<!-- MUTUAL FUND REGISTERATION SCREEN (START) -->
		<xsl:if test="mf_customer_number">
			<additional_field name="mf_customer_number"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_number" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_name">
			<additional_field name="mf_customer_name"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_name" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_address">
			<additional_field name="mf_customer_address"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_address" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_name_arabic">
			<additional_field name="mf_customer_name_arabic"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_name_arabic" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_address_arabic">
			<additional_field name="mf_customer_address_arabic"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_address_arabic" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_email">
			<additional_field name="mf_customer_email"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_email" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_mailing_address">
			<additional_field name="mf_customer_mailing_address"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_mailing_address" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_city">
			<additional_field name="mf_city" type="string"
				scope="master">
				<xsl:value-of select="mf_city" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_zip_code">
			<additional_field name="mf_customer_zip_code"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_zip_code" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_sector">
			<additional_field name="mf_sector" type="string"
				scope="master">
				<xsl:value-of select="mf_sector" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_cr_number">
			<additional_field name="mf_customer_cr_number"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_cr_number" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_cr_place_issuance">
			<additional_field
				name="mf_customer_cr_place_issuance" type="string" scope="master">
				<xsl:value-of select="mf_customer_cr_place_issuance" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_cr_issuance_date">
			<additional_field
				name="mf_customer_cr_issuance_date" type="string" scope="master">
				<xsl:value-of select="mf_customer_cr_issuance_date" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_citizenship_country">
			<additional_field name="mf_citizenship_country"
				type="string" scope="master">
				<xsl:value-of select="mf_citizenship_country" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_statement_frequency">
			<additional_field name="mf_statement_frequency"
				type="string" scope="master">
				<xsl:value-of select="mf_statement_frequency" />
			</additional_field>
		</xsl:if>
		<xsl:if test="mf_customer_branch">
			<additional_field name="mf_customer_branch"
				type="string" scope="master">
				<xsl:value-of select="mf_customer_branch" />
			</additional_field>
		</xsl:if>
		<!-- MUTUAL FUND REGISTERATION SCREEN (END) -->
	</xsl:template>
</xsl:stylesheet>

				
