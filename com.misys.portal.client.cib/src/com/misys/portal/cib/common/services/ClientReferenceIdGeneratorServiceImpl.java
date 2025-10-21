package com.misys.portal.cib.common.services;

import java.util.LinkedList;
import java.util.Queue;

import org.apache.turbine.services.TurbineBaseService;

import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.services.ReferenceIdGeneratorService;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;

public class ClientReferenceIdGeneratorServiceImpl extends TurbineBaseService implements ReferenceIdGeneratorService
{

	private static final String RG_MF_SUB_PRODUCT = "MF";


	public String getProductCodeForTransaction(String refId)
	{
		if ((refId == null) || (refId.length() < 2)) {
			return null;
		}
		String productcode = refId.trim().substring(0, 2).toUpperCase();
		if (RG_MF_SUB_PRODUCT.equals(productcode)) {
			productcode = "FT";
		}

		return productcode;
	}

	public String generate(String productCode, int length) throws GTPException {
		
		StringBuilder referenceId = new StringBuilder(productCode);

		String ddmmyyyy = Utils.getNiceDateDDMMYYYY(DefaultResourceProvider.TIMEZONE);
		referenceId.append(ddmmyyyy.substring(6, 8));
		referenceId.append(ddmmyyyy.substring(2, 4));

		String refSeq = "00000000000000";
		String sequence = null;

		try
		{
			sequence = Integer.toString(Utils.getNextId(TechnicalResourceProvider.SEQUENCE_REFERENCE));
		}
		catch (Exception e)
		{
			throw new GTPException(null, "ReferenceIdGenerator", e);
		}

		refSeq = refSeq.substring(0, length - sequence.length()) + sequence;

		referenceId.append(refSeq);

		return (referenceId.toString());
	}

	public Queue<String> generateBatch(String productCode, int noOfSequences, int length) throws GTPException{
		
		if (noOfSequences == 0)
		{
			return null;
		}
		StringBuilder referenceId = new StringBuilder(productCode);

		String ddmmyyyy = Utils.getNiceDateDDMMYYYY(DefaultResourceProvider.TIMEZONE);
		referenceId.append(ddmmyyyy.substring(6, 8));
		referenceId.append(ddmmyyyy.substring(2, 4));

		String refSeq;
		String sequence = null;
		Queue<String> referenceIdBatch = new LinkedList<String>();
		Queue<Integer> Ids = Utils
				.getNextBatchId(TechnicalResourceProvider.SEQUENCE_REFERENCE, noOfSequences,TechnicalResourceProvider.SEQUENCE_TYPE_REFERENCE);
		StringBuilder addThis = new StringBuilder();
		while (!Ids.isEmpty())
		{
			refSeq = "00000000000000";
			addThis.setLength(0);
			sequence = Integer.toString(Ids.poll());

			refSeq = refSeq.substring(0, length - sequence.length()) + sequence;

			addThis.append(referenceId).append(refSeq);

			referenceIdBatch.add(addThis.toString());

		}
		return referenceIdBatch;
	}
}
