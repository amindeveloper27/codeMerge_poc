<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
                            
     <xsl:template name="product-additional-fields">
     
            <xsl:if test="date_of_birth">
                  <additional_field name="date_of_birth" type="string" scope="master">
                         <xsl:value-of select="date_of_birth"/>
                  </additional_field>
             </xsl:if>
			<!-- Filed for VASCO Token Registrations -->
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

            <xsl:if test="vasco_token_reg_step_three">
				<additional_field name="vasco_token_reg_step_three" type="string" scope="master">
					<xsl:value-of select="vasco_token_reg_step_three" />
				</additional_field>
            </xsl:if>

            <xsl:if test="vasco_primary_key">
				<additional_field name="vasco_primary_key" type="string" scope="master">
					<xsl:value-of select="vasco_primary_key" />
				</additional_field>
            </xsl:if>

            <xsl:if test="vasco_serial_number">
				<additional_field name="vasco_serial_number" type="string" scope="master">
					<xsl:value-of select="vasco_serial_number" />
				</additional_field>
            </xsl:if>

            <xsl:if test="vasco_mobile_number">
				<additional_field name="vasco_mobile_number" type="string" scope="master">
					<xsl:value-of select="vasco_mobile_number" />
				</additional_field>
            </xsl:if>

            <xsl:if test="vasco_token">
				<additional_field name="vasco_token" type="string" scope="master">
					<xsl:value-of select="vasco_token" />
				</additional_field>
            </xsl:if>

            <xsl:if test="vasco_account_name">
				<additional_field name="vasco_account_name" type="string" scope="master">
					<xsl:value-of select="vasco_account_name" />
				</additional_field>
            </xsl:if>

            <xsl:if test="vasco_finger_print">
				<additional_field name="vasco_finger_print" type="string" scope="master">
					<xsl:value-of select="vasco_finger_print" />
				</additional_field>
            </xsl:if>
			<!-- End Filed for VASCO Token Registrations -->
			<!-- For Login Duration VM -->
            <xsl:if test="logout_time">
				<additional_field name="logout_time" type="string" scope="master">
					<xsl:value-of select="logout_time" />
				</additional_field>
            </xsl:if>
            <xsl:if test="login_duration">
				<additional_field name="login_duration" type="string" scope="master">
					<xsl:value-of select="login_duration" />
				</additional_field>
            </xsl:if>
            <xsl:if test="last_login_duration">
				<additional_field name="last_login_duration" type="string" scope="master">
					<xsl:value-of select="last_login_duration" />
				</additional_field>
            </xsl:if>
            <xsl:if test="last_failed_login">
				<additional_field name="last_failed_login" type="string" scope="master">
					<xsl:value-of select="last_failed_login" />
				</additional_field>
            </xsl:if>
            <xsl:if test="failed_attempts">
				<additional_field name="failed_attempts" type="string" scope="master">
					<xsl:value-of select="failed_attempts" />
				</additional_field>
            </xsl:if>
            <xsl:if test="isam_login">
				<additional_field name="isam_login" type="string" scope="master">
					<xsl:value-of select="isam_login" />
				</additional_field>
            </xsl:if>
			<!-- For Login Duration VM -->

            <xsl:if test="isam_otp_flag">
				<additional_field name="isam_otp_flag" type="string" scope="master">
					<xsl:value-of select="isam_otp_flag" />
				</additional_field>
            </xsl:if>
            <xsl:if test="isam_otp_flag_date">
				<additional_field name="isam_otp_flag_date" type="date" scope="master">
					<xsl:value-of select="isam_otp_flag_date" />
				</additional_field>
            </xsl:if>
            <xsl:if test="last_successful_login">
				<additional_field name="last_successful_login" type="string" scope="master">
					<xsl:value-of select="last_successful_login" />
				</additional_field>
            </xsl:if>
   </xsl:template>                             
</xsl:stylesheet>