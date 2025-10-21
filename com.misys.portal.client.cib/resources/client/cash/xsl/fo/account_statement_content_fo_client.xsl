<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE xsl:stylesheet [
<!ENTITY nbsp "&#160;">
]>

<xsl:stylesheet xmlns:convertTools="xalan://com.misys.portal.common.tools.ConvertTools" xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider" xmlns:fo="http://www.w3.org/1999/XSL/Format" xmlns:localization="xalan://com.misys.portal.common.localization.Localization" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:template name="account-statement">
		<fo:block id="acctStatement"/>
		<xsl:if test="(count(acct_statement_table_data_pdf/array) &gt; 0)">	
			<fo:block xmlns:colorresource="xalan://com.misys.portal.common.resources.ColorResourceProvider" white-space-collapse="false">
				<fo:table>
					<xsl:for-each select="acct_statement_table_format_pdf/array">
						<fo:table-column>
							<xsl:attribute name="column-width">
                <xsl:value-of select="./column_width"/>
              </xsl:attribute>
						</fo:table-column>
					</xsl:for-each>
					<fo:table-header>
						<fo:table-row keep-with-next="always">
							<fo:table-cell number-columns-spanned="6">
								<xsl:call-template name="title_private">
									<xsl:with-param name="content">
										<xsl:value-of select="account_statement_title"/>
									</xsl:with-param>
								</xsl:call-template>
							</fo:table-cell>
						</fo:table-row>
					  <fo:table-row background-color="#7692B7" color="white" font-weight="bold" margin="1pt" text-align="center">
					  	<xsl:if test="1 &gt; count(acct_statement_table_format_pdf/array)">
						  	<fo:table-cell>
						      	<fo:block> </fo:block>
						    </fo:table-cell>
						</xsl:if>
					  	<xsl:for-each select="acct_statement_table_format_pdf/array">
					  		<fo:table-cell>
						      	<fo:block>
						      		<xsl:value-of select="./column_label"/>
						      	</fo:block>
						    </fo:table-cell>
					  	</xsl:for-each>
					  </fo:table-row>
					</fo:table-header>
					<fo:table-body>
						<xsl:if test="1 &gt; count(acct_statement_table_data_pdf/array)">
							<fo:table-row>
						  		<fo:table-cell>
							      	<fo:block> </fo:block>
							    </fo:table-cell>
						  	</fo:table-row>
						</xsl:if>
						<xsl:for-each select="acct_statement_table_data_pdf/array">
							<xsl:variable name="position" select="position()"/>
							<xsl:variable name="parentData" select="."/>		
							<xsl:choose>
								<xsl:when test="$parentData/*[name() = 'Aggregate-0']">
									<fo:table-row>
										<xsl:attribute name="background-color">#D0D0D0</xsl:attribute>
										<fo:table-cell number-columns-spanned="6">
											<fo:block margin="1pt">
												<xsl:value-of select="./Aggregate-0"/>
											</fo:block>
										</fo:table-cell>
										<fo:table-cell>
											<fo:block margin="1pt" text-align="right">
												<xsl:value-of select="./Aggregate-1"/>
											</fo:block>
										</fo:table-cell>
										<fo:table-cell>
											<fo:block margin="1pt" text-align="right">
												<xsl:value-of select="./Aggregate-2"/>
											</fo:block>
										</fo:table-cell>
									</fo:table-row>
								</xsl:when>
								<xsl:otherwise>														
									<fo:table-row>
										<xsl:attribute name="background-color">
							      			<xsl:choose>
							      				<xsl:when test="$position mod 2 = 1">#CBE3FF</xsl:when>
							      				<xsl:otherwise>#F0F7FF</xsl:otherwise>
							      			</xsl:choose>
							      		</xsl:attribute>
										<xsl:for-each select="../../acct_statement_table_format_pdf/array">
											<xsl:variable name="column-name">
                        <xsl:value-of select="translate(./column_name, ' &#9;&#13;&#10;', '')"/>
                      </xsl:variable>
											<xsl:variable name="alignment">
                        <xsl:value-of select="./column_alignment"/>
                      </xsl:variable>
											<xsl:variable name="column-width">
                        <xsl:value-of select="./column_width"/>
                      </xsl:variable>
											<fo:table-cell>
												<fo:block margin="1pt">
										      		<xsl:attribute name="text-align">
										      			<xsl:value-of select="$alignment"/>	
										      		</xsl:attribute>									      		
										      		<xsl:variable name="column-value">
                            <xsl:value-of select="$parentData/*[name() = $column-name]"/>
                          </xsl:variable>
										      		<xsl:call-template name="cr_replace">
										      			 <xsl:with-param name="input_text" select="convertTools:wrapStringforPDF($column-width,$column-value)"/>
										      		</xsl:call-template>
										      	</fo:block>
								      		</fo:table-cell>
									    </xsl:for-each>
									</fo:table-row>
								</xsl:otherwise>
							</xsl:choose>	
						</xsl:for-each>
					</fo:table-body>
				</fo:table>
			</fo:block>	
		</xsl:if>
		<xsl:element name="fo:block">
			<xsl:attribute name="font-size">1pt</xsl:attribute>
			<xsl:attribute name="id">
                   <xsl:value-of select="concat('LastPage_',../@section)"/>
               </xsl:attribute>
		</xsl:element>
	</xsl:template>		
</xsl:stylesheet>