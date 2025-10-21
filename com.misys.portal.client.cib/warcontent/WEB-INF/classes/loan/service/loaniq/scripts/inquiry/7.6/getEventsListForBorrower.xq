declare function getEventsListForBorrower($strFromDate,$strToDate,$borrowerId) {
<liqInfo>
	<events>
			{for $cID in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator,"Y")][LIQ.XQS.EQUAL(@externalId,$borrowerId)]
			   return
			   {LIQ.XQ.UTIL.SET("customer", $cID/cus)}
			   {LIQ.XQ.UTIL.SET("customerID", $cID/cus/id)}
    		   {LIQ.XQ.UTIL.SET("borrowerID", $cID/cus/externalId)}

			   }

{LIQ.XQ.UTIL.SET("dateCondition", LIQ.XQ.UTIL.ADD(LIQ.XQ.UTIL.ADD(LIQ.XQ.UTIL.ADD(LIQ.XQ.UTIL.ADD("BTH_DTE_BILL_DUE BETWEEN '", $strFromDate), "' AND '"), $strToDate), "'"))}
           {LIQ.XQ.UTIL.SET("checkPredicate", LIQ.XQ.UTIL.ADD($dateCondition, " ORDER BY BTH_TSP_REC_CREATE DESC"))}
 {for $f in /PersistentBill[LIQ.XQS.EQUAL(@borrowerId, $customerID)][LIQ.SQL.PREDICATE($checkPredicate)] return   
       {for $s in $borrowerId return
		<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<eventId>{$f/bth/id}</eventId>
			<eventDate>{LIQ.XQ.FORMAT_TIMESTAMP("%d/%m/%Y",$f/bth/createTimeStamp)}</eventDate>
			<dueDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$f/bth/dateDue)}</dueDate>
			<eventAmount>{$f/bth/totalDueAmount}</eventAmount>
			<eventStatus>{$f/bth/statusCode}</eventStatus>
			<eventCcy>{$f/bth/currencyCode}</eventCcy>
			<eventName>{$f/bth/billTypeCode}</eventName>
			<type>Bill</type>
		</event>
       }
}
{LIQ.XQ.UTIL.SET("dateCondition", LIQ.XQ.UTIL.ADD(LIQ.XQ.UTIL.ADD(LIQ.XQ.UTIL.ADD(LIQ.XQ.UTIL.ADD("GED_DTE_DUE BETWEEN '", $strFromDate), "' AND '"), $strToDate), "'"))}
{LIQ.XQ.UTIL.SET("checkPredicate", LIQ.XQ.UTIL.ADD($dateCondition, " ORDER BY GED_TSP_REC_CREATE DESC"))}
{for $docId in /GenericDocument[LIQ.XQS.EQUAL(@categoryCode, "BORRC")][LIQ.SQL.PREDICATE($checkPredicate)] return 
	{LIQ.XQ.UTIL.SET("status", $docId/ged/objectStateCode)}
	{LIQ.XQ.UTIL.SET("statusRes", LIQ.XQS.OR(LIQ.XQS.EQUAL($status, "WAIVD"), LIQ.XQS.EQUAL($status, "ARCHV")))}
	{LIQ.XQ.UTIL.SET("temp", LIQ.XQ.IFTRUE($statusRes, 0, 1))}
		<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<eventId>{$docId/ged/id}</eventId>
			<eventDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$docId/ged/dueDate)}</eventDate>
			<eventName>{$docId/ged/document_type}</eventName>
			<type>Document</type>
		</event>
            }
			
 {for $cID in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator,"Y")][LIQ.XQS.EQUAL(@externalId,$borrowerId)] return
	{LIQ.XQ.UTIL.SET("feePayerName",$cID/cus/shortname)}
}
{for $ofpe in /AccruedFee[LIQ.XQS.EQUAL(@category, 'ONG')][LIQ.SQL.PREDICATE("FEE_CDE_OBJ_STATE IN ('RELSD')")] return
{LIQ.XQ.UTIL.SET("feePayerNameFromFee",$ofpe/fee/feePayerName)}
{LIQ.XQ.UTIL.SET("actualDuedate",$ofpe/fee/accrualBehavior/actualDueDate)}
{for $ct in $ofpe[LIQ.XQS.EQUAL($feePayerName,$feePayerNameFromFee)][LIQ.XQS.GREATERTHANOREQUAL($actualDuedate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($actualDuedate, LIQ.BO.STRING_TO_DATE($strToDate))] return
<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<eventId>{$ofpe/fee/feeId}</eventId>
			<eventName>{$ofpe/fee/name}</eventName>
			<eventDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$actualDuedate)}</eventDate>
			<type>OngoingFee</type>
		</event>
    }
    }

{LIQ.XQ.UTIL.SET("dealPredicate", LIQ.XQ.IFTRUE(LIQ.XQS.EQUAL($statusInput, "Active"), " DEA_CDE_DEAL_STAT IN ('CLOSE','AGENT')", "1=1"))}
{for $c in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator, "Y")][LIQ.XQS.EQUAL(@externalId, $borrowerId)] return
{LIQ.XQ.UTIL.SET("customerId", $c/cus/id)}
{for $db in /DealBorrower[LIQ.XQS.EQUAL(@customerId, $customerId)]/Deal[LIQ.SQL.PREDICATE($dealPredicate)] return
  {LIQ.XQ.UTIL.SET("customerId", $db/dbr/id)}
  {for $f in /FacilityBorrower[LIQ.XQS.EQUAL(@borrowerId, $customerId)]/Facility return
	{LIQ.XQ.UTIL.SET("maturityDate", $f/fac/maturityDate)}
{LIQ.XQ.UTIL.SET("expirationDate", $f/fac/expirationDate)}
{for $d in $f[LIQ.XQS.GREATERTHANOREQUAL($maturityDate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($maturityDate, LIQ.BO.STRING_TO_DATE($strToDate))][LIQ.XQS.GREATERTHANOREQUAL($expirationDate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($expirationDate, LIQ.BO.STRING_TO_DATE($strToDate))] return
		<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<eventId>{$f/fac/id}</eventId>
			<eventName>{$f/fac/name}</eventName>
			<eventDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$maturityDate)}</eventDate>
			<type>MaturedFacility</type>
		</event>
          }
        }
}
}
{LIQ.XQ.UTIL.SET("dealPredicate", LIQ.XQ.IFTRUE(LIQ.XQS.EQUAL($statusInput, "Active"), " DEA_CDE_DEAL_STAT IN ('CLOSE','AGENT')", "1=1"))}
{for $c in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator, "Y")][LIQ.XQS.EQUAL(@externalId, $borrowerId)] return
{LIQ.XQ.UTIL.SET("customerId", $c/cus/id)}
{for $db in /DealBorrower[LIQ.XQS.EQUAL(@customerId, $customerId)]/Deal[LIQ.SQL.PREDICATE($dealPredicate)] return
  {LIQ.XQ.UTIL.SET("customerId", $db/dbr/id)}
  {for $f in /FacilityBorrower[LIQ.XQS.EQUAL(@borrowerId, $customerId)]/Facility return
{for $d in $f[LIQ.XQS.GREATERTHANOREQUAL($f/fac/expirationDate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($f/fac/expirationDate, LIQ.BO.STRING_TO_DATE($strToDate))] return
		<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<eventId>{$f/fac/id}</eventId>
			<eventName>{$f/fac/name}</eventName>
			<eventDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$f/fac/expirationDate)}</eventDate>
			<type>ExpiredFacility</type>
		</event>
          }
        }
}
}

{for $c in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator, "Y")][LIQ.XQS.EQUAL(@externalId, $borrowerId)] return
{LIQ.XQ.UTIL.SET("customerId", $c/cus/id)}
{for $ot in /Outstanding[LIQ.XQS.EQUAL(@borrowerId, $customerId)] return
{for $o in $ot[LIQ.XQS.GREATERTHANOREQUAL($ot/ost/effectiveDate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($ot/ost/effectiveDate, LIQ.BO.STRING_TO_DATE($strToDate))] return
<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<lid>{$ot/ost/id}</lid>
			<alias>{$ot/ost/alias}</alias>
			<eventDate>{$ot/ost/effectiveDate}</eventDate>
			<type>LoanEffectiveDate</type>
		</event>
}
}
}
 
{for $c in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator, "Y")][LIQ.XQS.EQUAL(@externalId, $borrowerId)] return
{LIQ.XQ.UTIL.SET("customerId", $c/cus/id)}	
{for $ot in /Outstanding[LIQ.XQS.EQUAL(@borrowerId, $borrowerId)] return
{for $o in $ot[LIQ.XQS.GREATERTHANOREQUAL($ot/ost/maturityDate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($ot/ost/maturityDate, LIQ.BO.STRING_TO_DATE($strToDate))][LIQ.BO.ISTRUE($ot/ost/isActive)] return
<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<lid>{$ot/ost/id}</lid>
			<alias>{$ot/ost/alias}</alias>
			<eventDate>{$ot/ost/maturityDate}</eventDate>
			<status>{$ot/ost/isActive}</status>
			<type>LoanMaturityDate</type>
		</event>
}
}
}

		
{for $c in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator, "Y")][LIQ.XQS.EQUAL(@externalId, $borrowerId)] return
{LIQ.XQ.UTIL.SET("customerId", $c/cus/id)}
{for $ot in /Outstanding[LIQ.XQS.EQUAL(@borrowerId, $customerId)] return
               {for $cycle in $ot/ost/accrualBehavior/cycleList return
{for $cyc in $cycle[LIQ.XQS.GREATERTHANOREQUAL($cycle/adjustedDueDate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($cycle/adjustedDueDate, LIQ.BO.STRING_TO_DATE($strToDate))] return
		<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
			<alias>{$ot/ost/alias}</alias>
			<eventDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$cycle/adjustedDueDate)}</eventDate>
			<due>{$cycle/projectedCycleDue}</due>
			<eventId>{$cycle/id}</eventId>
			<type>LoanInterestCycle</type>
		</event>
		}	
}
}
}
		
{for $c in /Customer[LIQ.XQS.EQUAL(@borrowerIndicator, "Y")][LIQ.XQS.EQUAL(@externalId, $borrowerId)] return
{LIQ.XQ.UTIL.SET("customerId", $c/cus/id)}
{for $ot in /Outstanding[LIQ.XQS.EQUAL(@borrowerId, $customerId)] return
{LIQ.XQ.UTIL.SET("itemCount",0)}   
	{for $schItem in $ot/ost/paymentSchedule/scheduleItems return
{for $item in $schItem[LIQ.XQS.GREATERTHANOREQUAL($schItem/effectiveDate, LIQ.BO.STRING_TO_DATE($strFromDate))][LIQ.XQS.LESSTHANOREQUAL($schItem/effectiveDate, LIQ.BO.STRING_TO_DATE($strToDate))]
	return
		<event>
			<borrowerId>{$borrowerID}</borrowerId>
			<borrowerName>{$customer/name}</borrowerName>
		{LIQ.XQ.UTIL.SET("itemCount",LIQ.XQ.NUMBER.SUM($itemCount,1))}
		<cycleNo>{$itemCount}</cycleNo>
			<alias>{$ot/ost/alias}</alias>
			<paymentAmt>{$schItem/payment}</paymentAmt>
			<unpaidInterestAmt>{$schItem/unpaidInterestAmount}</unpaidInterestAmt>
			<unpaidPrincipleAmt>{$schItem/unpaidPrincipalAmount}</unpaidPrincipleAmt>
			<dueDate>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$schItem/effectiveDate)}</dueDate>
			<type>LoanScheduleDate</type>
		</event>
}
}
}
}
	</events>
</liqInfo>
};
