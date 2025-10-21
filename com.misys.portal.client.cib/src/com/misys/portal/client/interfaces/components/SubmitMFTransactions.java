package com.misys.portal.client.interfaces.components;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamSource;

import org.apache.turbine.Turbine;
import org.apache.turbine.services.TurbineServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cib.common.actions.CReturnVal;
import com.misys.portal.cib.common.actions.MFCommonFunctions;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.TextField;
import com.misys.portal.common.bulk.field.TimeField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.xmltools.FOTools;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.util.ProductFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.services.resources.PortalResources;

/**
 * A GTP interface framework compatible Producer�component.<br>
 * It modifies the envionment with the different product values read before the component.<br>
 * The component is specific to the back office module.
 * 
 * @see com.misys.portal.interfaces.xml.incoming.GTPOutPutProcessor
 */
public class SubmitMFTransactions extends AbstractObjectProducer implements ObjectConsumer
{
	protected static final Logger LOG = LoggerFactory.getLogger(SubmitMFTransactions.class);

	public static final String SUCCESS_RESPONSE = "SUCCESS";

	public static final String FAILED_RESPONSE = "FAILED";

	public static final String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");

	public void handle(Object object) throws InterfaceException
	{

		String strTranMode = null;
		TransactionProductFile product;
		if (object instanceof TransactionProductFile)
		{
			product = (TransactionProductFile) object;
		}
		else
		{
			// fire(object);
			return;
		}
		strTranMode = product.getProduct().getObjectData().getField("mf_mode").getStringValue();
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
			LOG.info("Transaction Mode"
					+ strTranMode.toString());
		}
		if (strTranMode.equalsIgnoreCase("BUY"))
		{
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				LOG.info("Buy Transaction Function called");
			}
			try
			{
				BuyMFTransactions(product);
			}
			catch (Exception e)
			{
				LOG.error(e.getMessage());
			}
		}
		else
		{
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				LOG.info("Sell Transaction Function called");
			}

			SellMFTransactions(product);
		}
		fire(product);
	}

	public void UpdateFields(TransactionProductFile tpFile, String strStatus, String message)
	{
		UpdateFields(tpFile, strStatus);
		if(!message.isEmpty())
		{
			// Populating the Narrative Bo_Comment
			tpFile.getBo_comment().getBrch_code()
					.setValue(tpFile.getBrch_code().getValue());
			tpFile.getBo_comment().getTnx_id()
					.setValue(tpFile.getTnx_id().getValue());
			tpFile.getBo_comment().getRef_id()
					.setValue(tpFile.getRef_id().getValue());
			tpFile.getBo_comment().getCompany_id()
					.setValue(tpFile.getCompany_id().getValue());
			tpFile.getBo_comment().getType_code()
					.setValue(BusinessCodes.N009_NARRATIVE_BO_COMMENT);
			tpFile.getBo_comment()
			.getText()
			.setValue(
					message);
		}

	}

	public void UpdateFields(TransactionProductFile tpFile, String strStatus)
	{
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
			LOG.info("Update Field Function Called");
			LOG.info("strStatus Value="
					+ tpFile.toString());
		}
		FundTransferFile theFile = (FundTransferFile) tpFile;
		if (strStatus.equalsIgnoreCase(SUCCESS_RESPONSE))
		{
			Timestamp currentDate = new Timestamp(System.currentTimeMillis());
			tpFile.getBo_inp_dttm().setValue(currentDate);
			tpFile.getBo_release_dttm().setValue(currentDate);
			theFile.getFundTransfer().getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
			theFile.getFundTransfer().getProd_stat_code().setValue(BusinessCodes.N005_NEW);
			TimeField tf = new TimeField(new Timestamp(System.currentTimeMillis()));
			theFile.getFundTransfer().setBo_inp_dttm(tf);
			theFile.getFundTransfer().setBo_release_dttm(tf);
			theFile.getFundTransfer().getRelease_dttm().setValue(currentDate);
			theFile.getFundTransfer()
					.getRelease_user_id()
					.setValue(theFile.getFundTransfer().getInp_user_id().getValue());
			theFile.getFundTransfer().getTnx_val_date().setValue(currentDate);
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				LOG.info("If Condition for Field Update");

			}
		}
		else
		{
			Timestamp currentDate = new Timestamp(System.currentTimeMillis());
			tpFile.getBo_inp_dttm().setValue(currentDate);
			tpFile.getBo_release_dttm().setValue(currentDate);
			theFile.getFundTransfer().getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
			theFile.getFundTransfer().getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				LOG.info("Else Condition for Field Update");

			}
		}
	}

	public void BuyMFTransactions(TransactionProductFile tpFile) throws Exception
	{
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
			LOG.info("BuyMFTransactions function Called");
		}

		CReturnVal strResponse = new CReturnVal();
		MFCommonFunctions mfc = new MFCommonFunctions();
		try
		{
			strResponse = mfc.BuyMFTransaction(tpFile);
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				com.misys.portal.common.tracer.Log.info(SubmitMFTransactions.class, "strResponse Value = "
						+ strResponse.toString());
			}
			if (!strResponse.getRetStatus())
			{
				if (LogInfoFlag.equalsIgnoreCase("1"))
				{
					LOG.info("Response Condition IF");
				}
				UpdateFields(tpFile, FAILED_RESPONSE, strResponse.getErrorMessage());
			}
			else
			{
				if (LogInfoFlag.equalsIgnoreCase("1"))
				{
					LOG.info("Response Condition Else");
				}
	
				// Start Save MF Back Office Transaction No and Order No
				ObjectData objDataFt = tpFile.getProduct().getObjectData();
				StringField mf_order_number = new StringField(50);
				mf_order_number.setValue(strResponse.getReturnVal());
				StringField mf_trn_ref = new StringField(50);
				mf_trn_ref.setValue(strResponse.getReturnOthVal());
				objDataFt.addField("mf_order_number", mf_order_number);
				objDataFt.addField("mf_bo_ref", mf_trn_ref);
				// End Save MF Back Office Transaction No and Order No
	
				UpdateFields(tpFile, SUCCESS_RESPONSE,"Approved");
			}
		}
		catch (Exception e)
		{
			LOG.info("Response Condition IF");
			
			UpdateFields(tpFile, FAILED_RESPONSE, strResponse.getErrorMessage());
		}
	}

	public void SellMFTransactions(TransactionProductFile tpFile)
	{
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
			LOG.info("SellMFTransactions Function Called");
		}
		MFCommonFunctions mfc = new MFCommonFunctions();
		CReturnVal crv = new CReturnVal();
		try
		{
			crv = mfc.SellMFTransaction(tpFile);
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage());
		}
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
			LOG.info("Response Value " + crv.toString());
		}

		if (!crv.getRetStatus())
		{
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				LOG.info("Response Condition IF");
			}
			UpdateFields(tpFile, FAILED_RESPONSE, crv.getErrorMessage());
		}
		else
		{
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				LOG.info("Response Condition Else");
			}

			// Start Save MF Back Office Transaction No and Order No
			ObjectData objDataFt = tpFile.getProduct().getObjectData();
			StringField mf_order_number = new StringField(50);
			mf_order_number.setValue(crv.getReturnVal());
			StringField mf_trn_ref = new StringField(50);
			mf_trn_ref.setValue(crv.getReturnOthVal());
			objDataFt.addField("mf_order_number", mf_order_number);
			objDataFt.addField("mf_bo_ref", mf_trn_ref);
			// End Save MF Back Office Transaction No and Order No
			UpdateFields(tpFile, SUCCESS_RESPONSE,"Approved");
		}
	}

	public void init()
	{

	}

}
