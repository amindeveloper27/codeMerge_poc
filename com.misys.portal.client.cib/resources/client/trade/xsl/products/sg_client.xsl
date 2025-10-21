<?xml version="1.0"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
				xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
				exclude-result-prefixes="utils">
				
				
				
				<xsl:template name="product-additional-fields">
		
		<xsl:if test="product_type">
			<additional_field name="product_type" type="string" scope="master" description="product type">
				<xsl:value-of select="product_type"/>
			</additional_field>
		</xsl:if>
</xsl:template>
				
				
				
				</xsl:stylesheet>
