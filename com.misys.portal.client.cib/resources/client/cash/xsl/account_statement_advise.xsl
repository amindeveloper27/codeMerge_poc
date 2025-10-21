<xsl:stylesheet
    version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:xmlRender="xalan://com.misys.portal.product.util.XMLProductRender"
    xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
    xmlns:securitycheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
	xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
	xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
	xmlns:ftProcessing="xalan://com.misys.portal.cash.common.services.FTProcessing"
	xmlns:collabutils="xalan://com.misys.portal.common.tools.CollaborationUtils"
	xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
	exclude-result-prefixes="xmlRender localization ftProcessing securitycheck utils security collabutils defaultresource">
    <!-- Global Parameters. -->
    <!-- These are used in the XSL, and to set global params in the JS -->
    <xsl:param name="language">en</xsl:param>
    <xsl:param name="url"/>
    <xsl:param name="context-path"/>
    <xsl:param name="action"/>
    <xsl:param name="mode"/>
    <xsl:param name="displaymode">view</xsl:param>
    <xsl:param name="collaborationmode">none</xsl:param>
    <xsl:param name="logoutAction"/>
    <xsl:param name="main-form-name">advise</xsl:param>
     
 
    <xsl:include href="../../../core/xsl/common/system_common.xsl" />
     
        <xsl:template match="/">
            <!-- Form #0 : Main Form -->
		  	
            <xsl:call-template name="form-wrapper">
                <xsl:with-param name="name" select="$main-form-name"/>
                <xsl:with-param name="action" select="$url"/>
                <xsl:with-param name="method">post</xsl:with-param>
                <xsl:with-param name="content">
                  <xsl:call-template name="simple-disclaimer">
								<xsl:with-param name="label"><xsl:value-of select="advise" /></xsl:with-param>
					</xsl:call-template>
                </xsl:with-param>
            </xsl:call-template>
    </xsl:template>
     <xsl:template name="simple-disclaimer">
		<xsl:param name="label"/>
		<div><pre><xsl:value-of select="$label"/></pre></div>
	</xsl:template>  
     
    
   
</xsl:stylesheet>