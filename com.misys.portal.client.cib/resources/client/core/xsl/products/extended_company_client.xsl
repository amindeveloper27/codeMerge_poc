<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
                          xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                           xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
                           exclude-result-prefixes="utils">
                            
     <xsl:template name="product-additional-fields">
     
            <xsl:if test="officer_name">
                  <additional_field name="officer_name" type="string" scope="master" description="Officer Name">
                         <xsl:value-of select="officer_name"/>
                       </additional_field>
             </xsl:if>
             
              <xsl:if test="email_add">
                  <additional_field name="email_add" type="string" scope="master" description="Email">
                         <xsl:value-of select="email_add"/>
                       </additional_field>
             </xsl:if>
             
              <xsl:if test="date_creation">
                  <additional_field name="date_creation" type="string" scope="master" description="Profile Date Creation">
                         <xsl:value-of select="date_creation"/>
                       </additional_field>
             </xsl:if>
              
   </xsl:template>                             
</xsl:stylesheet>