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
    <xsl:param name="displaymode">edit</xsl:param>
    <xsl:param name="collaborationmode">none</xsl:param>
    <xsl:param name="logoutAction"/>
    <xsl:param name="main-form-name">registerUser</xsl:param>
     
 
    <xsl:include href="../../../core/xsl/common/system_common.xsl" />
     
        <xsl:template match="/">
            <!-- Form #0 : Main Form -->
		  	<xsl:call-template name="fieldset-wrapper">
		   	<xsl:with-param name="legend">XSL_HEADER_TOKEN_REG_ONE</xsl:with-param>
		   	<xsl:with-param name="override-displaymode">edit</xsl:with-param>
			<xsl:with-param name="content">
                <xsl:call-template name="offer"/>
                <xsl:choose>
                	<xsl:when test="login_page/vasco_authenication_mode = 'HARD_TOKEN'">
					    <xsl:call-template name="offerhardtoken"/>
                	</xsl:when>
                	<xsl:when test="login_page/vasco_authenication_mode = 'SOFT_TOKEN'">
					    <xsl:call-template name="offersofttoken"/>
                	</xsl:when>
                </xsl:choose>
					    <!--xsl:call-template name="offerhardtoken"/-->
			</xsl:with-param>
			</xsl:call-template>
            <xsl:call-template name="form-wrapper">
                <xsl:with-param name="name" select="$main-form-name"/>
                <xsl:with-param name="action" select="$url"/>
                <xsl:with-param name="method">post</xsl:with-param>
                <xsl:with-param name="content">
                    <div class="loginFormLarge">
                        <div class="loginFormLargeHeader">
                            <span class="logo"></span>
                        </div>
                        <xsl:call-template name="offerbutton"/>
                        <xsl:call-template name="hidden-fields"/>
                        <xsl:call-template name="linking-fields"/>
                    </div>
                </xsl:with-param>
            </xsl:call-template>
        <!-- Javascript imports  -->
        <xsl:call-template name="js-imports"/>
    </xsl:template>
     
     
    <xsl:template name="js-imports">
        <script type="text/javascript">
          dojo.ready(function(){
          dojo.require("misys.client.binding.vasco.vasco_register_step_one");
        });
        </script>
    </xsl:template>
    <xsl:template name="hidden-fields">
        <div class="widgetContainer">
            <xsl:call-template name="hidden-field">
                <xsl:with-param name="name">userSelectedLanguage</xsl:with-param>
                <xsl:with-param name="value">
                    <xsl:choose>
                        <xsl:when test="login_page/user_selected_language != ''"><xsl:value-of select="login_page/user_selected_language"/></xsl:when>   
                        <xsl:otherwise>en</xsl:otherwise>
                    </xsl:choose>
                </xsl:with-param>
            </xsl:call-template>
            <xsl:call-template name="hidden-field">
                <xsl:with-param name="name">vasco_token_reg_step_one</xsl:with-param>
                <xsl:with-param name="value">false</xsl:with-param>
            </xsl:call-template>
            <xsl:call-template name="hidden-field">
                <xsl:with-param name="name">vasco_token_web</xsl:with-param>
                <xsl:with-param name="value">
                	<xsl:value-of select="login_page/vasco_authenication_mode"/>
                </xsl:with-param>
            </xsl:call-template>
            <xsl:call-template name="hidden-field">
                <xsl:with-param name="name">vasco_primary_key_web</xsl:with-param>
                <xsl:with-param name="value">
                	<xsl:value-of select="vasco_primary_key"/>
				</xsl:with-param>
            </xsl:call-template>
            <xsl:call-template name="hidden-field">
                <xsl:with-param name="name">vasco_serial_number_web</xsl:with-param>
                <xsl:with-param name="value">
                	<xsl:value-of select="vasco_serial_number"/>
				</xsl:with-param>
            </xsl:call-template>
            <xsl:call-template name="hidden-field">
                <xsl:with-param name="name">vasco_mobile_number_web</xsl:with-param>
                <xsl:with-param name="value">
                	<xsl:value-of select="vasco_mobile_number"/>
				</xsl:with-param>
            </xsl:call-template>
            <xsl:call-template name="hidden-field">
                <xsl:with-param name="name">vasco_OTP_web</xsl:with-param>
                <xsl:with-param name="value">
                	<xsl:value-of select="vasco_OTP"/>
				</xsl:with-param>
            </xsl:call-template>
        </div>
    </xsl:template>
 
	<xsl:template name="offerhardtoken">
	
	     <!-- VASCO PRIMARY KEY -->
	     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_VASCO_PRIMARY_KEY</xsl:with-param>
	      <xsl:with-param name="name">vasco_primary_key</xsl:with-param>
	      <xsl:with-param name="required">Y</xsl:with-param>
	      <xsl:with-param name="maxsize">255</xsl:with-param>
	     </xsl:call-template>
           
	     <!-- VASCO PRIMARY KEY -->
	     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_VASCO_SERIAL_NUMBER</xsl:with-param>
	      <xsl:with-param name="name">vasco_serial_number</xsl:with-param>
	      <xsl:with-param name="required">Y</xsl:with-param>
	      <xsl:with-param name="maxsize">10</xsl:with-param>
	     </xsl:call-template>

	     <!-- VASCO Mobile Number -->
	     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_VASCO_MOBILE_NUMBER</xsl:with-param>
	      <xsl:with-param name="name">vasco_mobile_number</xsl:with-param>
	      <xsl:with-param name="required">Y</xsl:with-param>
	     </xsl:call-template>

	     <!-- VASCO OTP -->
	     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_VASCO_OTP</xsl:with-param>
	      <xsl:with-param name="name">vasco_OTP</xsl:with-param>
	      <xsl:with-param name="required">Y</xsl:with-param>
	      <xsl:with-param name="maxsize">6</xsl:with-param>
	     </xsl:call-template>
	</xsl:template>
	<xsl:template name="offersofttoken">
	
	     <!-- VASCO PRIMARY KEY -->
	     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_VASCO_PRIMARY_KEY</xsl:with-param>
	      <xsl:with-param name="name">vasco_primary_key</xsl:with-param>
	      <xsl:with-param name="required">Y</xsl:with-param>
	      <xsl:with-param name="maxsize">255</xsl:with-param>
	     </xsl:call-template>
           
	     <!-- VASCO Mobile Number -->
	     <xsl:call-template name="input-field">
	      <xsl:with-param name="label">XSL_VASCO_MOBILE_NUMBER</xsl:with-param>
	      <xsl:with-param name="name">vasco_mobile_number</xsl:with-param>
	      <xsl:with-param name="required">Y</xsl:with-param>
	      <xsl:with-param name="maxsize">15</xsl:with-param>
	     </xsl:call-template>

	</xsl:template>

    <xsl:template name="offer">
        <div id="tncContent">
            <div id="page_1">
                Please provide below information to complate the token Assignment and Activation.
            </div>
        </div>
    </xsl:template>
    <xsl:template name="offerbutton">
        <div class="field">
            <!--button dojoType="dijit.form.Button" type="submit" name="cancel" id="cancel" >
                <xsl:attribute name="onClick">{dijit.byId('vasco_token_reg_step_one').set('value',false);}</xsl:attribute>
                <xsl:value-of select="localization:getGTPString($language, 'REMIND_ME_LATER')"/>
            </button-->
			<button dojoType="dijit.form.Button" type="button" name="cancel" id="cancel" >
				<xsl:attribute name="onClick">document.location.href='<xsl:value-of select="$logoutAction"/>';</xsl:attribute>
				<xsl:value-of select="localization:getGTPString($language, 'CANCEL')"/>
			</button>
            
            <button dojoType="dijit.form.Button" name="submit" id="submit" type="submit">
                <xsl:value-of select="localization:getGTPString($language, 'XSL_VASCO_SUBMIT')"/>
            </button>
        </div>
    </xsl:template>
	
</xsl:stylesheet>