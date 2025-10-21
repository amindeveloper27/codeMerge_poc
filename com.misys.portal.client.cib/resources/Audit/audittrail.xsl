<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet 
		version="1.0" 
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
		xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
        xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools"
        xmlns:securityCheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
		xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
		xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
		xmlns:clientutils="xalan://com.misys.portal.client.common.tools.ClientUtils"
		xmlns:user="xalan://com.misys.portal.security.GTPUser"
		xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
		exclude-result-prefixes="localization convertTools securityCheck utils security defaultresource">

	 <xsl:include href="audittrailV3.xsl"/>

	<xsl:template name="audittrail">
	 	<xsl:if test="$displaymode != 'edit' ">
			<div id="Audittrail">
				<table border="1" style="width: 100%;padding: 0;margin: 0;border: 1px solid #eee;">
					<tr style="background: #7692B7;color: white;font-weight: bold;">
				        <th>User Name</th>
				        <th>Date and Time</th>
				        <th>Description</th>
			      	</tr>
			
					<xsl:choose>
						<xsl:when test="n_eye_level1_user_id != ''">
							<xsl:call-template name="tnxHistory">
								<xsl:with-param name = "nEyeAuthUsers">
									<xsl:value-of select="n_eye_level1_user_id" />
								</xsl:with-param>
								<xsl:with-param name = "nEyeAuthActions">
									<xsl:value-of select="n_eye_level1_user_actions" />
								</xsl:with-param>
								<xsl:with-param name = "nEyeAuthDates">
									<xsl:value-of select="n_eye_level_auth_date" />
								</xsl:with-param>
							</xsl:call-template>
						</xsl:when>
						<!-- 
						<xsl:otherwise>
							<xsl:call-template name="audittrailNew"/>
						</xsl:otherwise>
						 -->
					</xsl:choose>
					<xsl:call-template name="audittrailNew"/>
				</table>			
			</div>
		</xsl:if>
	</xsl:template>	
	<xsl:template name="audittrailNew">
	  <xsl:call-template name="fieldset-wrapper">
	   <xsl:with-param name="legend">XSL_AUDIT_TRAIL</xsl:with-param>
	   <xsl:with-param name="content">
		<xsl:if test="$displaymode='view'">
		      
			<!-- For Transaction user Company -->
	      <xsl:for-each select="validation_steps/validation_step">
		    <xsl:variable name="user" select="clientutils:getUser(user_id)"/>
	      	<xsl:variable name="userCompany_id" select="user:getCompanyId($user)"/>
	      	<xsl:if test="$userCompany_id = company_id">
		      <tr>
		        <td><xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/></td>
		        <td><xsl:value-of select="validation_dttm"/></td>
		        <xsl:variable name="ActionStatus">VALIDATION_STEP_<xsl:value-of select="status"/></xsl:variable>
		        <td><xsl:value-of select="localization:getGTPString($language, $ActionStatus)"/></td>
		      </tr>
		    </xsl:if>
	      </xsl:for-each>
	      <!-- For Transaction other then user Company -->
	      <xsl:if test="security:isBank($rundata)">
		      <xsl:for-each select="validation_steps/validation_step">
			    <xsl:variable name="user" select="clientutils:getUser(user_id)"/>
		      	<xsl:variable name="userCompany_id" select="user:getCompanyId($user)"/>
		      	<xsl:if test="$userCompany_id != company_id">
			      <tr>
			        <td><xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/></td>
			        <td><xsl:value-of select="validation_dttm"/></td>
			        <xsl:variable name="ActionStatus">VALIDATION_STEP_<xsl:value-of select="status"/></xsl:variable>
			        <td><xsl:value-of select="localization:getGTPString($language, $ActionStatus)"/></td>
			      </tr>
			    </xsl:if>
		      </xsl:for-each>
		</xsl:if>
		</xsl:if>
	   </xsl:with-param>
	  </xsl:call-template>
	</xsl:template>

</xsl:stylesheet>