<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE xsl:stylesheet [
	<!ENTITY nbsp "&#160;">
]>
<xsl:stylesheet
		version="1.0" 
		xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
		xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
        xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools"
		xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
		xmlns:clientutils="xalan://com.misys.portal.client.common.tools.ClientUtils"
		xmlns:user="xalan://com.misys.portal.security.GTPUser"
		xmlns:fo="http://www.w3.org/1999/XSL/Format" 
		xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
		exclude-result-prefixes="localization convertTools security defaultresource">

	<xsl:import href="../core/xsl/fo/fo_common.xsl"/>
	<xsl:import href="../core/xsl/fo/fo_summary.xsl"/>
	<xsl:include href="audittrail_foV3.xsl"/>
	
	<xsl:variable name="pdfNestedTableWidthAudit">
		<xsl:value-of select="number(substring-before($pdfTableWidth,'%'))" />%
	</xsl:variable>
	<xsl:variable name="backgroundAudit">BLACK</xsl:variable>
		
	<xsl:template name="autitrail_table_template">

		<xsl:call-template name="table_template">
			<xsl:with-param name="text">
				<xsl:call-template name="title">
					<xsl:with-param name="text">
						<xsl:value-of select="localization:getGTPString($language, 'XSL_AUDIT_TRAIL')"/>
					</xsl:with-param>
				</xsl:call-template>
			</xsl:with-param>
		</xsl:call-template>
		<fo:block keep-together="always">
			<fo:block id="audittraildetails"/>
			<fo:table width="{$pdfTableWidth}" font-family="{$pdfFontData}">
				<!--fo:table-column column-width="{$pdfTableWidth}"/-->
				<fo:table-column column-width="100%"/>
				<fo:table-body>
					<fo:table-row>
						<fo:table-cell>
							<fo:block space-after.optimum="10.0pt" space-before.conditionality="retain" white-space-collapse="true" space-before.optimum="20.0pt">
						      	<fo:table width="{$pdfTableWidth}" font-family="{$pdfFontData}" table-layout="fixed">
			  				       	<!--fo:table-column column-width="20.0pt"/>
			  				       	<fo:table-column column-width="proportional-column-width(1)"/-->
						        	<fo:table-column column-width="45%"/>
						        	<fo:table-column column-width="25%"/>
						        	<fo:table-column column-width="30%"/>
						        	<fo:table-header font-family="{$pdfFont}" color="{$fontColorTitles}" font-weight="bold">
										<fo:table-row text-align="center">
						        		<fo:table-cell><fo:block color="#ffffff" background-color="{$backgroundSubtitles3}" border-right-color="{$backgroundAudit}" border-right-style="solid" border-right-width=".25pt"><xsl:value-of select="localization:getGTPString($language, 'XSL_AUDIT_TRAIL_USER')"/></fo:block></fo:table-cell>
						        		<fo:table-cell><fo:block color="#ffffff" background-color="{$backgroundSubtitles3}" border-right-color="{$backgroundAudit}" border-right-style="solid" border-right-width=".25pt"><xsl:value-of select="localization:getGTPString($language, 'XSL_AUDIT_TRAIL_DT')"/></fo:block></fo:table-cell>
						        		<fo:table-cell><fo:block color="#ffffff" background-color="{$backgroundSubtitles3}" border-left-color="{$backgroundAudit}" border-left-style="solid" border-left-width=".25pt"><xsl:value-of select="localization:getGTPString($language, 'XSL_AUDIT_TRAIL_DESC')"/></fo:block></fo:table-cell>
						        		</fo:table-row>
						        	</fo:table-header>
						        	<fo:table-body>

										<xsl:choose>
											<xsl:when test="n_eye_level1_user_id != ''">
												<xsl:call-template name="tnxHistory_fo">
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
												<xsl:call-template name="autitrail_table_template_New"/>
											</xsl:otherwise>
											 -->
										</xsl:choose>

										<xsl:call-template name="autitrail_table_template_New"/>
									</fo:table-body>								        	
								</fo:table>
							</fo:block>
						</fo:table-cell>
					</fo:table-row>
				</fo:table-body>
			</fo:table>
		</fo:block>										
		
	</xsl:template>	

	<xsl:template name="autitrail_table_template_New">
		<xsl:choose>
			<xsl:when test="validation_steps/validation_step">
        		<!-- For Transaction user Company -->
	        	<xsl:for-each select="validation_steps/validation_step">
				    <xsl:variable name="user" select="clientutils:getUser(user_id)"/>
			      	<xsl:variable name="userCompany_id" select="user:getCompanyId($user)"/>
			      	<xsl:if test="$userCompany_id = company_id">
		        		<fo:table-row>
							<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
								<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
									<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
								</fo:block>
							</fo:table-cell>
							<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
								<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
									    <xsl:value-of  select="validation_dttm"/>
								</fo:block>
							</fo:table-cell>
							<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
								<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
									<xsl:variable name="ActionStatus">VALIDATION_STEP_<xsl:value-of select="status"/></xsl:variable>
									    <xsl:value-of select="localization:getGTPString($language, $ActionStatus)"/>
								</fo:block>
							</fo:table-cell>
						</fo:table-row>
					</xsl:if>
		         </xsl:for-each>
				<!-- For Transaction other then user Company -->
	        	<xsl:if test="security:isBank($rundata)">
		        	<xsl:for-each select="validation_steps/validation_step">
					    <xsl:variable name="user" select="clientutils:getUser(user_id)"/>
				      	<xsl:variable name="userCompany_id" select="user:getCompanyId($user)"/>
				      	<xsl:if test="$userCompany_id != company_id">
			        		<fo:table-row>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
										<xsl:value-of select="user:getLastName($user)"/>, <xsl:value-of select="user:getFirstName($user)"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
										    <xsl:value-of select="validation_dttm"/>
									</fo:block>
								</fo:table-cell>
								<fo:table-cell border-color="{$backgroundSubtitles3}" border-style="solid" border-width=".25pt">
									<fo:block text-align="left" padding-top="1.0pt" padding-bottom=".5pt">
										<xsl:variable name="ActionStatus">VALIDATION_STEP_<xsl:value-of select="status"/></xsl:variable>
									    <xsl:value-of select="localization:getGTPString($language, $ActionStatus)"/>
									</fo:block>
								</fo:table-cell>
							</fo:table-row>
						</xsl:if>
			         </xsl:for-each>
				</xsl:if>
		  </xsl:when>
		  <!-- 
		  <xsl:otherwise>
			  <xsl:call-template name="table_template">
				<xsl:with-param name="text">
					<xsl:call-template name="table_cell">
						<xsl:with-param name="left_text">
							<xsl:value-of select="localization:getGTPString($language, 'XSL_NO_AUDIT_TRAIL')"/>
						</xsl:with-param>
						<xsl:with-param name="right_text">
						</xsl:with-param>
					</xsl:call-template>
				</xsl:with-param>
			</xsl:call-template>
		  </xsl:otherwise>
		  -->
	  </xsl:choose>
	</xsl:template>

</xsl:stylesheet>