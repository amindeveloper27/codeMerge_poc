<?xml version="1.0"?>
<xsl:stylesheet version="1.0" 
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
				exclude-result-prefixes="utils">
	<xsl:template name="product-additional-fields">
		<xsl:if test="bic_code">
			<additional_field name="bic_code" type="string" scope="master" description="BIC CODE">
				<xsl:value-of select="bic_code"/>
			</additional_field>
		</xsl:if>
		<xsl:if test="iban_ac_no">
			<additional_field name="iban_ac_no" type="string" scope="master" description="IBAN Number">
				<xsl:value-of select="iban_ac_no"/>
			</additional_field>
		</xsl:if>
		<xsl:if test="tax_card_no">
			<additional_field name="tax_card_no" type="string" scope="master" description="TAX Card Number">
				<xsl:value-of select="tax_card_no"/>
			</additional_field>
		</xsl:if>
		
	</xsl:template>

</xsl:stylesheet>
				