<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet 
		version="1.0" 
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
		xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
        xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools"
        xmlns:clientutils="xalan://com.misys.portal.client.common.tools.ClientUtils"
        xmlns:securityCheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
		xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
		xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
		xmlns:user="xalan://com.misys.portal.security.GTPUser"
		xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
		exclude-result-prefixes="localization convertTools securityCheck utils security defaultresource">

	<!-- Starts transaction history details -->
	<xsl:template name="tnxHistory">

		<xsl:param name="nEyeAuthUsers" />
		<xsl:param name="nEyeAuthActions" />
		<xsl:param name="nEyeAuthDates" />	

			<!--xsl:if test="$neye_tnx_history_flag != ''"-->
				<xsl:choose>
					<xsl:when test="contains($nEyeAuthUsers, ';')">
						<xsl:call-template name="tokenize">
							<xsl:with-param name="string1" select="$nEyeAuthUsers" />
							<xsl:with-param name="string2" select="$nEyeAuthActions" />
							<xsl:with-param name="string3" select="$nEyeAuthDates" />
							<xsl:with-param name="delim" select="';'" />
						</xsl:call-template>
					</xsl:when>
					<xsl:otherwise>
						<xsl:variable name="userids" select="$nEyeAuthUsers"/>
					    <xsl:variable name="user" select="clientutils:getUser($userids)"/>
						<xsl:variable name="loginId" select="user:getName($user)"/>
						<td>
							<xsl:choose>
								<xsl:when test="$loginId!=''">
									<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
								</xsl:when>
								<xsl:otherwise>
									<xsl:value-of select="$nEyeAuthUsers"/>
								</xsl:otherwise>
							</xsl:choose>
						</td>
						<td>
							<xsl:value-of select="clientutils:GetDateFromLongDate($nEyeAuthDates,$language)"/>
						</td>
						<td>
							<xsl:value-of select="clientutils:GetUserActionForV3($nEyeAuthActions,$language)"/>
						</td>
					</xsl:otherwise>
				</xsl:choose>
			<!--/xsl:if-->
	</xsl:template>
<!-- Ends transaction history details -->	
    
	<xsl:template name="tokenize">
		<xsl:param name="string1" />
		<xsl:param name="string2" />
		<xsl:param name="string3" />
		<xsl:param name="delim" />
		
		<xsl:choose>
			<xsl:when test="contains($string1, $delim)">
				<xsl:variable name="userids" select="substring-before($string1, $delim)"/>
				<xsl:variable name="user" select="clientutils:getUser($userids)"/>
				<xsl:variable name="loginId" select="user:getName($user)"/>
				<tr>
					<td>
						<xsl:choose>
							<xsl:when test="$loginId!=''">
								<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:value-of select="$userids"/>
							</xsl:otherwise>
						</xsl:choose>
					</td>					
					<td><xsl:value-of select="clientutils:GetDateFromLongDate(substring-before($string3, $delim),$language)"/></td>
					<td><xsl:value-of select="clientutils:GetUserActionForV3(substring-before($string2, $delim),$language)"/></td>
				</tr>
				<xsl:call-template name="tokenize">
					<xsl:with-param name="string1" select="substring-after($string1, $delim)" />
					<xsl:with-param name="string2" select="substring-after($string2, $delim)" />
					<xsl:with-param name="string3" select="substring-after($string3, $delim)" />
					<xsl:with-param name="delim" select="$delim" />
				</xsl:call-template>
			</xsl:when>
			<xsl:otherwise>
				<xsl:variable name="userids" select="$string1"/>
			    <xsl:variable name="user" select="clientutils:getUser($userids)"/>
			    <xsl:variable name="loginId" select="user:getName($user)"/>
				<tr>
					<td>
						<xsl:choose>
							<xsl:when test="$loginId!=''">
								<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:value-of select="$userids"/>
							</xsl:otherwise>
						</xsl:choose>
					</td>					
					<td><xsl:value-of select="clientutils:GetDateFromLongDate($string3,$language)"/></td>
					<td><xsl:value-of select="clientutils:GetUserActionForV3($string2,$language)"/></td>
				</tr>		
			</xsl:otherwise>
		</xsl:choose>
	</xsl:template>    

</xsl:stylesheet>