<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
				xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
				xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
				exclude-result-prefixes="utils">
		<xsl:template name="product-additional-fields">	
			
			<!-- AB Customization Starts -->	
					<additional_field name="td_tenor_from" type="date" scope="master" description="Tenor From">
						<xsl:value-of select="td_tenor_from"/>
					</additional_field>
					
					<additional_field name="td_tenor_to" type="date" scope="master" description="Tenor To">
						<xsl:value-of select="td_tenor_to"/>
					</additional_field>										
					
					<xsl:if test="fx_rate_custom">				
						<additional_field name="fx_rate_custom" type="string" scope="master" description="FX Rate">
							<xsl:value-of select="fx_rate_custom"/>
						</additional_field>
					</xsl:if>
					
					<xsl:if test="fx_dealer_name">
					<additional_field name="fx_dealer_name" type="string" scope="master" description="Dealer Name">
						<xsl:value-of select="fx_dealer_name"/>
					</additional_field>
					</xsl:if>
					<!-- ends -->	
				
			</xsl:template>	
</xsl:stylesheet>
