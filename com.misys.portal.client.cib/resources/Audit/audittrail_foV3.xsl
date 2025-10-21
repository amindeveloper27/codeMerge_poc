<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE xsl:stylesheet [
	<!ENTITY nbsp "&#160;">
]>
<xsl:stylesheet
		version="1.0" 
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
		xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
        xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools"
        xmlns:clientutils="xalan://com.misys.portal.client.common.tools.ClientUtils"
		xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
		xmlns:user="xalan://com.misys.portal.security.GTPUser"
		xmlns:fo="http://www.w3.org/1999/XSL/Format" 
		xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
		exclude-result-prefixes="localization convertTools security defaultresource">

	<xsl:import href="../core/xsl/fo/fo_common.xsl"/>
	<xsl:import href="../core/xsl/fo/fo_summary.xsl"/>

	<xsl:variable name="pdfNestedTableWidthAudit">
		<xsl:value-of select="number(substring-before($pdfTableWidth,'%'))" />%
	</xsl:variable>
	<xsl:variable name="backgroundAudit">BLACK</xsl:variable>
		
	<xsl:template name="tnxHistory_fo">

		<xsl:param name="nEyeAuthUsers" />
		<xsl:param name="nEyeAuthActions" />
		<xsl:param name="nEyeAuthDates" />	
		<!-- Starts transaction history details -->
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
							<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
										<!--xsl:value-of select="$nEyeAuthUsers" /-->
										<xsl:choose>
											<xsl:when test="$loginId!=''">
												<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
											</xsl:when>
											<xsl:otherwise>
												<xsl:value-of select="$nEyeAuthUsers"/>
											</xsl:otherwise>
										</xsl:choose>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
										<xsl:value-of select="clientutils:GetDateFromLongDate($nEyeAuthDates,$language)" />
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
										<xsl:value-of select="clientutils:GetUserActionForV3($nEyeAuthActions,$language)" />
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
						</xsl:otherwise>
					</xsl:choose>
		<!-- Ends transaction history details -->
	</xsl:template>
    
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
				<fo:table-row>
					<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
						<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
							<xsl:choose>
								<xsl:when test="$loginId!=''">
									<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
								</xsl:when>
								<xsl:otherwise>
									<xsl:value-of select="$userids"/>
								</xsl:otherwise>
							</xsl:choose>
						</fo:block>	
					</fo:table-cell>					
					<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
						<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
							<xsl:value-of select="clientutils:GetDateFromLongDate(substring-before($string3, $delim),$language)"/>
						</fo:block>
					</fo:table-cell>
					<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
						<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
							<xsl:value-of select="clientutils:GetUserActionForV3(substring-before($string2, $delim),$language)"/>
						</fo:block>
					</fo:table-cell>
				</fo:table-row>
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
				<fo:table-row>
					<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
						<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
							<xsl:choose>
								<xsl:when test="$loginId!=''">
									<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
								</xsl:when>
								<xsl:otherwise>
									<xsl:value-of select="$userids"/>
								</xsl:otherwise>
							</xsl:choose>
						</fo:block>	
					</fo:table-cell>					
					<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
						<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
							<xsl:value-of select="clientutils:GetDateFromLongDate($string3,$language)"/>
						</fo:block>		
					</fo:table-cell>
					<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
						<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
							<xsl:value-of select="clientutils:GetUserActionForV3($string2,$language)"/>
						</fo:block>		
					</fo:table-cell>
				</fo:table-row>		
			</xsl:otherwise>
		</xsl:choose>
	</xsl:template>
	
</xsl:stylesheet>