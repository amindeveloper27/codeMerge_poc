declare function getOutstandingList($facility_id,$deal_Id,$ostTypes,$outstandingAmtFrom,$outstandingAmtTo,$strFromDate,$strToDate,$rolloverFromDate,$rolloverToDate,$maturityFromDate,$maturityToDate,$borrower_id){
  <liqInfo>
    {for $cID in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator, "Y")][LIQ.XQS.EQUAL(@externalId, $borrower_id)]
     return
       {LIQ.XQ.UTIL.SET("customerID", $cID/cus/id)}
    }
    {LIQ.XQ.UTIL.SET("customerID", LIQ.XQ.IFTRUE(LIQ.XQS.ISNULL($customerID), '', $customerID))}
<outstandings>
{for $ostType in LIQ.XQ.UTIL.TOKENIZE($ostTypes,",") return
    
      {for $ost in /Outstanding[LIQ.XQS.EQUAL(@facilityId, $facility_id)][LIQ.XQS.EQUAL(@objectStateCategoryCode, 'ACTUA')]
       return
         {LIQ.XQ.UTIL.SET("rolloverDate", LIQ.XQ.IFTRUE(LIQ.XQS.ISNULL($ost/ost/repricingDate), LIQ.BO.STRING_TO_DATE('1'), $ost/ost/repricingDate))}
         {LIQ.XQ.UTIL.SET("maturityDate", LIQ.XQ.IFTRUE(LIQ.XQS.ISNULL($ost/ost/maturityDate), LIQ.BO.STRING_TO_DATE('1'), $ost/ost/maturityDate))}
         {LIQ.XQ.UTIL.SET("condition1", LIQ.XQ.IFTRUE(LIQ.XQS.EQUAL($deal_Id, ''), LIQ.XQS.EQUAL('1=1','1=1'), LIQ.XQS.EQUAL($ost/ost/dealId, $deal_Id)))}
         {LIQ.XQ.UTIL.SET("condition2", LIQ.XQ.IFTRUE(LIQ.XQS.EQUAL($ostType, ''), LIQ.XQS.EQUAL('1=1','1=1'), LIQ.XQS.EQUAL($ost/ost/outstandingType, $ostType)))}
         {LIQ.XQ.UTIL.SET("condition3", LIQ.XQ.IFTRUE(
           LIQ.XQS.AND(LIQ.XQS.EQUAL($outstandingAmtTo, '0'), LIQ.XQS.EQUAL($outstandingAmtFrom, '0')),
           LIQ.XQS.EQUAL('1=1','1=1'),
           LIQ.XQS.AND(
             LIQ.XQS.LESSTHANOREQUAL($ost/ost/currentAmount, LIQ.BO.STRING_TO_NUMBER($outstandingAmtTo, "bigdecimal")),
             LIQ.XQS.GREATERTHANOREQUAL($ost/ost/currentAmount, LIQ.BO.STRING_TO_NUMBER($outstandingAmtFrom, "bigdecimal"))
           )
         ))}
         {LIQ.XQ.UTIL.SET("condition4", LIQ.XQ.IFTRUE(
           LIQ.XQS.AND(LIQ.XQS.EQUAL($strFromDate, ''), LIQ.XQS.EQUAL($strToDate, '')),
           LIQ.XQS.EQUAL('1=1','1=1'),
           LIQ.XQS.AND(
             LIQ.XQS.LESSTHANOREQUAL($ost/ost/effectiveDate, LIQ.BO.STRING_TO_DATE($strToDate)),
             LIQ.XQS.GREATERTHANOREQUAL($ost/ost/effectiveDate, LIQ.BO.STRING_TO_DATE($strFromDate))
           )
         ))}
         {LIQ.XQ.UTIL.SET("condition5", LIQ.XQ.IFTRUE(
           LIQ.XQS.AND(LIQ.XQS.EQUAL($rolloverFromDate, ''), LIQ.XQS.EQUAL($rolloverToDate, '')),
           LIQ.XQS.EQUAL('1=1','1=1'),
           LIQ.XQS.AND(
             LIQ.XQS.LESSTHANOREQUAL($rolloverDate, LIQ.BO.STRING_TO_DATE($rolloverToDate)),
             LIQ.XQS.GREATERTHANOREQUAL($rolloverDate, LIQ.BO.STRING_TO_DATE($rolloverFromDate))
           )
         ))}
         {LIQ.XQ.UTIL.SET("condition6", LIQ.XQ.IFTRUE(
           LIQ.XQS.AND(LIQ.XQS.EQUAL($maturityFromDate, ''), LIQ.XQS.EQUAL($maturityToDate, '')),
           LIQ.XQS.EQUAL('1=1','1=1'),
           LIQ.XQS.AND(
             LIQ.XQS.LESSTHANOREQUAL($maturityDate, LIQ.BO.STRING_TO_DATE($maturityToDate)),
             LIQ.XQS.GREATERTHANOREQUAL($maturityDate, LIQ.BO.STRING_TO_DATE($maturityFromDate))
           )
         ))}
         {LIQ.XQ.UTIL.SET("condition7", LIQ.XQ.IFTRUE(LIQ.XQS.EQUAL($customerID, ''), LIQ.XQS.EQUAL('1=1','1=1'), LIQ.XQS.EQUAL($ost/ost/borrowerId, $customerID)))}
       {for $o in $ost[LIQ.XQS.AND(LIQ.XQS.AND(LIQ.XQS.AND(LIQ.XQS.AND(LIQ.XQS.AND(LIQ.XQS.AND($condition1,$condition2),$condition3),$condition4),$condition5),$condition6),$condition7)]
          return
            <outstanding>
			<id>{$o/ost/id}</id>
			<alias>{$o/ost/alias}</alias>
			<dealId>{$o/ost/dealId}</dealId>
			<borrowerId>{LIQ.BO.GetBOByRID("Customer", $o/ost/borrowerId)/externalId}</borrowerId>
			<borrower>{$o/ost/borrowerName}</borrower>
			<amount>{$o/ost/currentAmount}</amount>
			<originalAmount>{$o/ost/originalAmount}</originalAmount>
			<curr_code>{$o/ost/currency}</curr_code>
			<outstandingType>{$o/ost/outstandingType}</outstandingType>
			<status>{LIQ.XQ.IFTRUE($o/ost/isActive, "ACTIVE", "INACTIVE")}</status>
			<pricingOption>{$o/ost/pricingOption}</pricingOption>
			<effectiveDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y", $o/ost/effectiveDate)}</effectiveDate>
			<maturityDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y", $o/ost/maturityDate)}</maturityDate>
			<rolloverDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y", $o/ost/repricingDate)}</rolloverDate>
		</outstanding>
         }
      }
    
}
</outstandings>
  </liqInfo>
};
