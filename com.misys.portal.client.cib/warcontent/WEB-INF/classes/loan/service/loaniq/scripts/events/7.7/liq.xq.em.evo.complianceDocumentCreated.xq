declare function liq.xq.em.evo.complianceDocumentCreated($evo){
<compliance_document>
	<bo_facility_id>{$evo/eventOwner/facilityId}</bo_facility_id>
	<bo_facility_name>{$evo/eventOwner/getFacilityName}</bo_facility_name>
	<bo_deal_id>{$evo/eventOwner/getDealId}</bo_deal_id>
	<bo_deal_name>{$evo/eventOwner/dealObj/name}</bo_deal_name>
	<document_id>{$evo/eventOwner/id}</document_id>
	<document_date>{$evo/eventOwner/documentDate}</document_date>
	<document_type>{LIQ.BO.GetCodeDescription($evo/eventOwner/documentTypeCode,"Document Type")}</document_type>
	<due_date>{$evo/eventOwner/dueDate}</due_date>
	<borrower_id>{LIQ.BO.GetBOByRID("Customer", $evo/eventOwner/customerId)/externalId}</borrower_id>
	<borrower_name>{$evo/eventOwner/customerObj/getName}</borrower_name>
	<status></status>
</compliance_document>

};
