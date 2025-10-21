declare function getOutstandingDetails($ost_id){
<liqInfo>
{for $o in /Outstanding[LIQ.XQS.EQUAL(@alias, $ost_id)]
    return
<outstanding>
	<id>{$o/ost/id}</id>
	<alias>{$o/ost/alias}</alias>
	<outstanding_type>{$o/ost/outstandingType}</outstanding_type>
	<deal_id>{$o/ost/dealId}</deal_id>
	<deal_name>{$o/ost/dealName}</deal_name>
	<facility_id>{$o/ost/facilityId}</facility_id>
	<facility_name>{$o/ost/facilityName}</facility_name>
	<borrowerId>{LIQ.BO.GetBOByRID("Customer", $o/ost/borrowerId)/externalId}</borrowerId>
	<borrower_name>{$o/ost/borrowerName}</borrower_name>
	<risk_type>{$o/ost/riskType}</risk_type>
	<pricing_option>{$o/ost/pricingOption}</pricing_option>
	<rollover_frequency>{$o/ost/repricingFrequency}</rollover_frequency>
	{for $bank in $o/ost/referenceBanks return
		<reference_bank>
			<name>{$bank/getName}</name>
		</reference_bank>
	}
	<status>{LIQ.XQ.IFTRUE($o/ost/isActive,"ACTIVE","INACTIVE")}</status>	
	<cur_code>{$o/ost/currency}</cur_code>
	<fx_rate>{$o/ost/getFxRateOnDate}</fx_rate>
	<current_amount>{$o/ost/facilityCurrencyCurrentAmount}</current_amount>
	<original_amount>{$o/ost/originalAmount}</original_amount>
	<outstanding_amount>{$o/ost/currentAmount}</outstanding_amount>
	<effective_date>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$o/ost/effectiveDate)}</effective_date>
	<maturity_date>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$o/ost/maturityDate)}</maturity_date>
	<rollover_date>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$o/ost/repricingDate)}</rollover_date>
	<expiry_date>{LIQ.XQ.FORMAT_DATE("%d/%m/%Y",$o/ost/getExpiryDate)}</expiry_date>
	{for $sblc in $o/ost[LIQ.BO.ISTRUE($o/ost/isSBLCIssuance)] return			
	<beneficiary_name>{$o/ost/beneficiaryName}</beneficiary_name>
		{for $bank in $o/ost/getConfirmingBanks return
		<confirming_bank>
			<name>{$bank/getName}</name>
		</confirming_bank>
		}
		{for $bank in $o/ost/getAdvisingBanks return
		<advising_bank>
			<name>{$bank/getName}</name>
		</advising_bank>
		}
	}
	{for $discount in $o/ost[LIQ.BO.ISTRUE($o/ost/isDiscountLoan)] return
	<discount_amount>{$o/ost/getDiscountAmount}</discount_amount>
			<net_proceeds>{$o/ost/netProceeds}</net_proceeds>
	}	
	
	{for $comment in $o/ost/getComments return
	<remark>
				<comment>{$comment}</comment>
			</remark>
	}
</outstanding>
}
</liqInfo>
};
 