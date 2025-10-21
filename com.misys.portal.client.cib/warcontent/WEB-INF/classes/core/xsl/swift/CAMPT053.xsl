<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:ns="urn:iso:std:iso:20022:tech:xsd:camt.053.001.02"
    xmlns:utils="xalan://com.misys.portal.common.tools.CashUtils"
    xmlns:str="http://exslt.org/strings"
    exclude-result-prefixes="ns">

  <xsl:output method="xml" indent="yes"/>

  <xsl:template match="/">
    <accountStatements>
      <xsl:apply-templates select="//ns:Stmt"/>
    </accountStatements>
  </xsl:template>

  <xsl:template match="ns:Stmt">
    <account>
      <account_no>
		  <xsl:choose>
		    <xsl:when test="ns:Acct/ns:Id/ns:IBAN">
		      <xsl:value-of select="ns:Acct/ns:Id/ns:IBAN"/>
		    </xsl:when>
		    <xsl:when test="ns:Acct/ns:Id/ns:OTHR/ns:Id">
		      <xsl:value-of select="ns:Acct/ns:Id/ns:OTHR/ns:Id"/>
		    </xsl:when>
		  </xsl:choose>
	  </account_no>

      <cur_code><xsl:value-of select="ns:Acct/ns:Ccy"/></cur_code>
      <iso_code><xsl:value-of select="ns:Acct/ns:Svcr/ns:FinInstnId/ns:BIC"/></iso_code>

      <statements>
        <statement>
          <idx><xsl:value-of select="ns:Id"/></idx>
          <seq_idx><xsl:value-of select="ns:ElctrncSeqNb"/></seq_idx>
          <type>02</type>
          <reference><xsl:value-of select="ns:Id"/></reference>
          <description/>
          <value_date><xsl:value-of select="ns:CreDtTm"/></value_date>

          <balances>
            <xsl:for-each select="ns:Bal">
              <balance>
                <type>
                  <xsl:choose>
                    <xsl:when test="ns:Tp/ns:CdOrPrtry/ns:Cd='CLBD'">02</xsl:when>
                    <xsl:otherwise>01</xsl:otherwise>
                  </xsl:choose>
                </type>
                <value_date><xsl:value-of select="ns:Dt/ns:Dt"/></value_date>
                <cur_code><xsl:value-of select="ns:Amt/@Ccy"/></cur_code>
                <amt><xsl:value-of select="ns:Amt"/></amt>
              </balance>
            </xsl:for-each>
          </balances>

			<xsl:variable name="runningBalances" select="utils:calculateRunningBalances(
			  //ns:Bal[ns:Tp/ns:CdOrPrtry/ns:Cd='OPBD']/ns:Amt,
			  ns:Ntry
			)"/>
			<xsl:variable name="runningBalanceList" select="str:tokenize($runningBalances, ',')" />

          <lines>
            <xsl:for-each select="ns:Ntry">
            <xsl:variable name="pos" select="position()" />
              <line>
                <value_date><xsl:value-of select="ns:ValDt/ns:Dt"/></value_date>
                <post_date><xsl:value-of select="ns:BookgDt/ns:Dt"/></post_date>
                <withdrawal>
                  <xsl:if test="ns:CdtDbtInd='DBIT'">
                    <xsl:value-of select="ns:Amt"/>
                  </xsl:if>
                </withdrawal>
                <deposit>
                  <xsl:if test="ns:CdtDbtInd='CRDT'">
                    <xsl:value-of select="ns:Amt"/>
                  </xsl:if>
                </deposit>
                <cust_ref_id><xsl:value-of select="ns:NtryDtls/ns:TxDtls/ns:Refs/ns:EndToEndId"/></cust_ref_id>
                <bo_ref_id><xsl:value-of select="ns:NtryDtls/ns:TxDtls/ns:Refs/ns:InstrId"/></bo_ref_id>
                <description><xsl:value-of select="ns:NtryDtls/ns:TxDtls/ns:RmtInf/ns:Ustrd"/></description>
                <supplementary_details/>
                <entry_type>02</entry_type>
                <cur_code><xsl:value-of select="ns:Amt/@Ccy"/></cur_code>
				  <runbal_booked>
					  <xsl:value-of select="$runningBalanceList[$pos]"/>
				  </runbal_booked>
              </line>
            </xsl:for-each>
          </lines>
        </statement>
      </statements>
    </account>
  </xsl:template>
</xsl:stylesheet>
