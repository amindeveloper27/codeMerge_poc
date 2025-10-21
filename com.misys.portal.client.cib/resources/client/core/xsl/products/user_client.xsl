<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
                          xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                           xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
                           exclude-result-prefixes="utils">
                            
     <xsl:template name="product-additional-fields">
           <xsl:if test="date_of_birth">
                  <additional_field name="date_of_birth" type="string" scope="master" description="Date Of Birth">
                         <xsl:value-of select="date_of_birth"/>
                       </additional_field>
             </xsl:if>
           
           
            <xsl:if test="officer_name">
                  <additional_field name="officer_name" type="string" scope="master" description="Officer Name">
                         <xsl:value-of select="officer_name"/>
                       </additional_field>
             </xsl:if>
             
              <xsl:if test="email">
                  <additional_field name="email" type="string" scope="master" description="Email">
                         <xsl:value-of select="email"/>
                       </additional_field>
             </xsl:if>
             
              <xsl:if test="profile_date_creation">
                  <additional_field name="profile_date_creation" type="string" scope="master" description="Profile Date Creation">
                         <xsl:value-of select="profile_date_creation"/>
                       </additional_field>
             </xsl:if>
              
            <xsl:if test="vasco_token_reg_step_one">
				<additional_field name="vasco_token_reg_step_one" type="string" scope="master">
					<xsl:value-of select="vasco_token_reg_step_one" />
				</additional_field>
            </xsl:if>

            <xsl:if test="vasco_token_reg_step_two">
				<additional_field name="vasco_token_reg_step_two" type="string" scope="master">
					<xsl:value-of select="vasco_token_reg_step_two" />
				</additional_field>
            </xsl:if>
            <xsl:if test="isam_otp_flag">
				<additional_field name="isam_otp_flag" type="string" scope="master">
					<xsl:value-of select="isam_otp_flag" />
				</additional_field>
            </xsl:if>

   </xsl:template>                             
</xsl:stylesheet>