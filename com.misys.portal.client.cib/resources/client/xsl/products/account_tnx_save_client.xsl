<?xml version="1.0" encoding="UTF-8" ?>
<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:template name="product-additional-fields">

		<xsl:if test="bene_iban_number">
			<additional-field name="bene_iban_number" type="string" scope="master" description="Beneficiary IBAN number">
				<xsl:value-of select="bene_iban_number" />
			</additional-field>
		</xsl:if>

	</xsl:template>
	</xsl:stylesheet>
