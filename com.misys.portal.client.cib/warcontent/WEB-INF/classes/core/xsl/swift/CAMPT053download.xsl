<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:ns="urn:iso:std:iso:20022:tech:xsd:camt.053.001.02"
    exclude-result-prefixes="ns">

  <xsl:output method="xml" indent="yes"/>

  <xsl:template match="/">
    <Document xmlns="urn:iso:std:iso:20022:tech:xsd:camt.053.001.02">
      <BkToCstmrStmt>
        <GrpHdr>
          <MsgId>
            <xsl:value-of select="//acct_details_table_data/MsgId"/>
          </MsgId>
          <CreDtTm>
            <xsl:value-of select="//acct_details_table_data/CreDtTm"/>
          </CreDtTm>
        </GrpHdr>
        <Stmt>
          <Id>
            <xsl:value-of select="//acct_details_table_data/StmtId"/>
          </Id>
          <ElctrncSeqNb>1</ElctrncSeqNb>
          <CreDtTm>
            <xsl:value-of select="//acct_details_table_data/array[1]/stmt_create_dt_tm"/>
          </CreDtTm>
          <Acct>
			  <Id>
			    <xsl:choose>
			      <xsl:when test="//acct_details_table_data/array[1]/FORMAT = '02'">
			        <IBAN>
			          <xsl:value-of select="//acct_details_table_data/array[1]/ACCOUNT_NO"/>
			        </IBAN>
			      </xsl:when>
			      <xsl:otherwise>
			        <OTHR>
			          <Id>
			            <xsl:value-of select="//acct_details_table_data/array[1]/ACCOUNT_NO"/>
			          </Id>
			        </OTHR>
			      </xsl:otherwise>
			    </xsl:choose>
			  </Id>
			  <Ccy>
	              <xsl:value-of select="//acct_details_table_data/array[1]/ACCOUNT_CURRENCY"/>
	           </Ccy>
				<Svcr>
					<FinInstnId>
						<BIC>
							<xsl:value-of select="//acct_details_table_data/array[1]/ISO_CODE"/>
						</BIC>
					</FinInstnId>
				</Svcr>
			</Acct>

          <Bal>
            <Tp>
              <CdOrPrtry>
                <Cd>OPBD</Cd>
              </CdOrPrtry>
            </Tp>
            <Amt Ccy="{//acct_details_table_data/array[1]/ACCOUNT_CURRENCY}">
              <xsl:value-of select="//acct_details_table_data/openingBalance"/>
            </Amt>
            <!-- <CdtDbtInd>CRDT</CdtDbtInd>
            <Dt>
              <xsl:value-of select="//acct_details_table_data/array[1]/stmt_dt"/>
            </Dt> -->
          </Bal>
          <xsl:for-each select="//acct_statement_table_data/array[position() != last()]">
			  <Ntry>
			    <Amt>
			      <xsl:attribute name="Ccy">
			        <xsl:value-of select="linecur_code"/>
			      </xsl:attribute>
			      <xsl:choose>
			        <xsl:when test="normalize-space(linedeposit) != ''">
			          <xsl:value-of select="linedeposit"/>
			        </xsl:when>
			        <xsl:when test="normalize-space(linewithdrawal) != ''">
			          <xsl:value-of select="linewithdrawal"/>
			        </xsl:when>
			      </xsl:choose>
			    </Amt>
			
			    <CdtDbtInd>
			      <xsl:choose>
			        <xsl:when test="normalize-space(linedeposit) != ''">CRDT</xsl:when>
			        <xsl:when test="normalize-space(linewithdrawal) != ''">DBIT</xsl:when>
			      </xsl:choose>
			    </CdtDbtInd>
			    
			    <BookgDt>
			      <Dt>
			        <xsl:value-of select="linepost_date"/>
			      </Dt>
			    </BookgDt>
			
			    <ValDt>
			      <Dt>
			        <xsl:value-of select="linevalue_date"/>
			      </Dt>
			    </ValDt>
			
				<NtryDtls>
					<TxDtls>
						<Refs>
							<InstrId>
								<xsl:value-of select="linebo_ref_id"/>
							</InstrId>
							<EndToEndId>
								<xsl:value-of select="linecust_ref_id"/>
							</EndToEndId>
						</Refs>
						<RmtInf>
					      <Ustrd>
					        <xsl:value-of select="linedescription"/>
					      </Ustrd>
					    </RmtInf>
					</TxDtls>
				</NtryDtls>
				
			  </Ntry>
			</xsl:for-each>
			<Bal>
	            <Tp>
	              <CdOrPrtry>
	                <Cd>CLBD</Cd>
	              </CdOrPrtry>
	            </Tp>
	            <Amt Ccy="{//acct_details_table_data/array[1]/ACCOUNT_CURRENCY}">
	              <xsl:value-of select="//acct_details_table_data/closingBalance"/>
	            </Amt>
	            <!-- <CdtDbtInd>CRDT</CdtDbtInd>
	            <Dt>
	              <xsl:value-of select="//acct_details_table_data/array[1]/stmt_dt"/>
	            </Dt> -->
          </Bal>
        </Stmt>
      </BkToCstmrStmt>
    </Document>
  </xsl:template>
</xsl:stylesheet>
