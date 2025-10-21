package com.misys.portal.cib.report.processor.se;

//this is webservice implementation class
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.AmountCField;
import com.misys.portal.report.field.BigDecimalCField;
import com.misys.portal.report.field.DateCField;
import com.misys.portal.report.field.SimpleField;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.report.processor.InputSource;

public class ChequeInquiryInputSource implements InputSource
{
	private ListDef listDef;

	private RunData data;

	private boolean isFirst = true;

	private int currentRecordIndex;
	public static String strAcct;

	private static final Logger LOG = LoggerFactory.getLogger(ChequeInquiryInputSource.class);
			
	private List<ChequeInquiryViewListBean> alertCollectionList = new ArrayList<ChequeInquiryViewListBean>();

	static String className = "ChequeInquiryWebService - ";

	com.cibeg.www.positionkeeping.ESB_PositionKeepingStub cardStub = null;

	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

	private static final String PRODUCT_CODE = "SE";
	private static final String SUB_PRODUCT_CODE = "COCQI";

	ChequeInquiryWebService CHQ_WB_SVR = new ChequeInquiryWebService();
	
	public void close() throws IOException
	{

	}

	public boolean isOrdered()
	{

		return true;
	}

	public boolean isPaginated()
	{

		return true;
	}

	private int i = 0;
	
	public Record read() throws IOException
	{
		if(this.listDef.isHuge() || i> this.listDef.numberOfRows)
		{
			return null;
		}
		
		LOG.info(className + "read method");
		if (isFirst)
		{
			try
			{
				populateData();
			}
			catch (Exception e)
			{
				LOG.error(
							"Error Message on function Populate" + e.getMessage());
			}
			// setEntityName(this.data.getParameters().get("entity"));
			isFirst = false;
			LOG.info(className + "is First");
		}
		Record record = null;
		LOG.info(className + "size of the alertCollectionList " + alertCollectionList.size());
		
		if ((this.alertCollectionList != null)
				&& (this.currentRecordIndex < this.alertCollectionList.size()))
		{
			// the current record is out of the active page.
			if (this.isPaginated() && (this.listDef.pageSize != 0))
			{
				
				 if (currentRecordIndex < listDef.pageOffset)
				 { 
					 currentRecordIndex = listDef.pageOffset; 
				 } 
				 else if (this.currentRecordIndex >= (this.listDef.pageOffset + this.listDef.pageSize))
				 {
					++this.currentRecordIndex;

					return null;
				 }
			}

			LOG.info(className + "currentRecordIndex" + currentRecordIndex);

			BigDecimal cheque_number = new BigDecimal( alertCollectionList.get(currentRecordIndex).getChequeNumber().trim());
			 
			BigDecimalCField cheque_number_field = new BigDecimalCField( cheque_number);
			cheque_number_field.setName("cheque_number");

			String cheque_date = alertCollectionList.get(currentRecordIndex).getChequeDate();
			String[] chq_date_arr = cheque_date.split("/");
			DateCField cheque_date_field = new DateCField(Integer.parseInt(chq_date_arr[2]), Integer.parseInt(chq_date_arr[1]), Integer.parseInt(chq_date_arr[0]));
			cheque_date_field.setName("cheque_date");

			String value_date = alertCollectionList.get(currentRecordIndex).getValueDate();
			DateCField value_date_field = null;
			if(value_date != null && !"".equals(value_date))
			{
				String[] val_date_arr = value_date.split("/");
				value_date_field = new DateCField(Integer.parseInt(val_date_arr[2]), Integer.parseInt(val_date_arr[1]), Integer.parseInt(val_date_arr[0]));
				value_date_field.setName("value_date");
			}
			StringCField blank_field = new StringCField("");
			blank_field.setName("value_date");
			
			
			String maturity_date = alertCollectionList.get(currentRecordIndex).getMaturityDate();
			StringCField maturity_date_field = new StringCField(maturity_date);
			maturity_date_field.setName("maturity_date");

			String status = alertCollectionList.get(currentRecordIndex).getStatus();
			StringCField status_field = new StringCField(status);
			status_field.setName("status");

			String Cheqye_Type = this.data.getParameters().get("cheque_type");
			String chq_status_code = "";
			if (Cheqye_Type.equals("Post Dated"))
			{
				chq_status_code = "PD";
			}
			else if (Cheqye_Type.equals("Under Collection"))
			{
				chq_status_code = "UC";
			}
			else if (Cheqye_Type.equals("Collected"))
			{
				chq_status_code = "C";
			}
			else if (Cheqye_Type.equals("Returned"))
			{
				chq_status_code = "RC";
			}
			else
			{
				chq_status_code = "";
			}

			StringCField chq_status_code_field = new StringCField(chq_status_code);
			chq_status_code_field.setName("chq_status_code");
			
			String account_number = alertCollectionList.get(currentRecordIndex).getAccountNo();
			StringCField account_number_field = new StringCField(account_number);
			account_number_field.setName("account_number");

			String currency1 = alertCollectionList.get(currentRecordIndex).getCurrency();
			String amount = alertCollectionList.get(currentRecordIndex).getAmount();
			AmountCField amount_field = new AmountCField(ConvertTools.stringAmountToBigDecimal(amount,this.data),currency1);
			amount_field.setName("amount");

			String return_flag = alertCollectionList.get(currentRecordIndex).getReturnFlag();
			StringCField return_flag_field = new StringCField(return_flag);
			return_flag_field.setName("return_flag");

			String immediate = alertCollectionList.get(currentRecordIndex).getImmediate();
			StringCField immediate_field = new StringCField(immediate);
			immediate_field.setName("immediate");

			String currency = alertCollectionList.get(currentRecordIndex).getCurrency();
			StringCField currency_field = new StringCField(currency);
			currency_field.setName("currency");

			String printout = alertCollectionList.get(currentRecordIndex).getPrintOut();
			StringCField printout_field = new StringCField(printout);
			printout_field.setName("printout");

			String return_reason = alertCollectionList.get(currentRecordIndex).getReason();
			StringCField return_reason_field = new StringCField(return_reason);
			return_reason_field.setName("return_reason");
			
			String branch_code = alertCollectionList.get(currentRecordIndex).getBranchCode();
			StringCField branch_code_field = new StringCField(branch_code);
			branch_code_field.setName("branch_code");
			
			String branch_name = alertCollectionList.get(currentRecordIndex).getBranchName();
			StringCField branch_name_field = new StringCField(branch_name);
			branch_name_field.setName("branch_name");
			
			String customer_name = alertCollectionList.get(currentRecordIndex).getCustName();
			StringCField customer_name_field = new StringCField(customer_name);
			customer_name_field.setName("customer_name");
			
			String cheque_amount = alertCollectionList.get(currentRecordIndex).getChqAmt();
			StringCField cheque_amount_field = new StringCField(cheque_amount);
			cheque_amount_field.setName("cheque_amount");
			
			String drawee_bank = alertCollectionList.get(currentRecordIndex).getDraweeBank();
			StringCField drawee_bank_field = new StringCField(drawee_bank);
			drawee_bank_field.setName("drawee_bank");
			
			String drawee_b_name = alertCollectionList.get(currentRecordIndex).getDraweeBankName();
			StringCField drawee_b_name_field = new StringCField(drawee_b_name);
			drawee_b_name_field.setName("drawee_b_name");
			
			String drawee_code_no = alertCollectionList.get(currentRecordIndex).getDraweeCode();
			StringCField drawee_code_no_field = new StringCField(drawee_code_no);
			drawee_code_no_field.setName("drawee_code_no");
			
			String drawee_code_name = alertCollectionList.get(currentRecordIndex).getDraweeCodeName();
			StringCField drawee_code_name_field = new StringCField(drawee_code_name);
			drawee_code_name_field.setName("drawee_code_name");
			
			String cheque_tenor = alertCollectionList.get(currentRecordIndex).getChqTenor();
			StringCField cheque_tenor_field = new StringCField(cheque_tenor);
			cheque_tenor_field.setName("cheque_tenor");
			
			String cheque_tenor_by_maturity = alertCollectionList.get(currentRecordIndex).getChqTenorMat();
			StringCField cheque_tenor_by_maturity_field = new StringCField(cheque_tenor_by_maturity);
			cheque_tenor_by_maturity_field.setName("cheque_tenor_by_maturity");
			
			String transaction_number = alertCollectionList.get(currentRecordIndex).getTnxNumber();
			StringCField transaction_number_field = new StringCField(transaction_number);
			transaction_number_field.setName("transaction_number");
			
			String entry_branch = alertCollectionList.get(currentRecordIndex).getEntryBranch();
			StringCField entry_branch_field = new StringCField(entry_branch);
			entry_branch_field.setName("entry_branch");
			
			String batch_number = alertCollectionList.get(currentRecordIndex).getBatchNumber();
			StringCField batch_number_field = new StringCField(batch_number);
			batch_number_field.setName("batch_number");
			
			String batch_date = alertCollectionList.get(currentRecordIndex).getBatchDate();
			StringCField batch_date_field = new StringCField(batch_date);
			batch_date_field.setName("batch_date");
			
			String product_type = alertCollectionList.get(currentRecordIndex).getProductType();
			StringCField product_type_field = new StringCField(product_type);
			product_type_field.setName(product_type);
			
			String collection_type = alertCollectionList.get(currentRecordIndex).getCollType();
			StringCField collection_type_field = new StringCField(collection_type);
			collection_type_field.setName("collection_type");
			
			String contingent_acc = alertCollectionList.get(currentRecordIndex).getContAcct();
			StringCField contingent_acc_field = new StringCField(contingent_acc);
			contingent_acc_field.setName("contingent_acc");
				
			String account_currency = alertCollectionList.get(currentRecordIndex).getAcctCcy();
			StringCField account_currency_field = new StringCField(account_currency);
			account_currency_field.setName("account_currency");
				
			String presenter_bank = alertCollectionList.get(currentRecordIndex).getPresentBank();
			StringCField presenter_bank_field = new StringCField(presenter_bank);
			presenter_bank_field.setName("presenter_bank");
			
			String presenter_name = alertCollectionList.get(currentRecordIndex).getPresentName();
			StringCField presenter_name_field = new StringCField(presenter_name);
			presenter_name_field.setName("presenter_name");
			
			String cash = alertCollectionList.get(currentRecordIndex).getCash();
			StringCField cash_field = new StringCField(cash);
			cash_field.setName("cash");			
			
			String remark1 = alertCollectionList.get(currentRecordIndex).getRemark1();
			StringCField remark1_field = new StringCField(remark1);
			remark1_field.setName("remark1");
			
			String entry_source = alertCollectionList.get(currentRecordIndex).getEntrySrc();
			StringCField entry_source_field = new StringCField(entry_source);
			entry_source_field.setName("entry_source");
			
			String drawee_account = alertCollectionList.get(currentRecordIndex).getDraweeAcct();
			StringCField drawee_account_field = new StringCField(drawee_account);
			drawee_account_field.setName("drawee_account");
			
			String withdrawn = alertCollectionList.get(currentRecordIndex).getWithdrawn();
			StringCField withdrawn_field = new StringCField(withdrawn);
			withdrawn_field.setName("withdrawn");
			
			String exchange_rate = alertCollectionList.get(currentRecordIndex).getExchgRate();
			StringCField exchange_rate_field = new StringCField(exchange_rate);
			exchange_rate_field.setName("exchange_rate");
			
			String exmd = alertCollectionList.get(currentRecordIndex).getExmd();
			StringCField exmd_field = new StringCField(exmd);
			exmd_field.setName("exmd");
			
			String settlement_type = alertCollectionList.get(currentRecordIndex).getSettleType();
			StringCField settlement_type_field = new StringCField(settlement_type);
			settlement_type_field.setName("settlement_type");
			
			String settlement_disc = alertCollectionList.get(currentRecordIndex).getSettleDesc();
			StringCField settlement_disc_field = new StringCField(settlement_disc);
			settlement_disc_field.setName("settlement_disc");
			
			String remark2 = alertCollectionList.get(currentRecordIndex).getRemark2();
			StringCField remark2_field = new StringCField(remark2);
			remark2_field.setName("remark2");
			
			String input_date = alertCollectionList.get(currentRecordIndex).getInputDate();
			StringCField input_date_field = new StringCField(input_date);
			input_date_field.setName("input_date");

			String customer_number = alertCollectionList.get(currentRecordIndex).getCustomerNumber();
			StringCField customer_number_field = new StringCField(customer_number);
			customer_number_field.setName("customer_number");

			String ft_cheque_number = PRODUCT_CODE + "_" + alertCollectionList.get(currentRecordIndex).getChequeNumber();
			StringCField ft_cheque_number_field = new StringCField(ft_cheque_number);
			ft_cheque_number_field.setName("ft_cheque_number");

			String reference_number = alertCollectionList.get(currentRecordIndex).getReferenceNumber();
			StringCField reference_number_field = new StringCField(reference_number);
			reference_number_field.setName("reference_number");

			String cocqi_account_no = alertCollectionList.get(currentRecordIndex).getAccountNo()+"_" + SUB_PRODUCT_CODE + "_" + chq_status_code;
			StringCField cocqi_account_no_field = new StringCField(cocqi_account_no);
			cocqi_account_no_field.setName("cocqi_account_no");

			String subproductcode = SUB_PRODUCT_CODE;
			StringCField sub_product_code_field = new StringCField(subproductcode);
			sub_product_code_field.setName("sub_product_code");
			
			String marker = "secure_email";
			StringCField marker_field = new StringCField(marker);
			marker_field.setName("marker");

			String ft = PRODUCT_CODE;
			StringCField ft_field = new StringCField(ft);
			ft_field.setName("product_code");

			ArrayList<Column> columnList = (ArrayList<Column>) this.listDef.getColumns();

			record = new Record();

			record.add(columnList.get(0), cheque_number_field);
			record.add(columnList.get(1), cheque_date_field);
			record.add(columnList.get(2), input_date_field);
			if(value_date_field != null)
			{
				record.add(columnList.get(3), value_date_field);
			}else
			{
				record.add(columnList.get(3), blank_field);
			}
			record.add(columnList.get(4), status_field);
			record.add(columnList.get(5), account_number_field);
			record.add(columnList.get(6), currency_field);			
			record.add(columnList.get(7), amount_field);
			record.add(columnList.get(8), customer_number_field);
			record.add(columnList.get(9), reference_number_field);
			record.add(columnList.get(10), maturity_date_field);
			record.add(columnList.get(11), immediate_field);			
			record.add(columnList.get(12), return_flag_field);			
			record.add(columnList.get(13), return_reason_field);
			record.add(columnList.get(14), branch_code_field);
			/*
			record.add(columnList.get(14), printout_field);
			record.add(columnList.get(15), ft_cheque_number_field);
			record.add(columnList.get(16), ft_field);
			record.add(columnList.get(17), cocqi_account_no_field);
			record.add(columnList.get(18), sub_product_code_field);
			record.add(columnList.get(20), chq_status_code_field);
			*/
			//record.add(columnList.get(14), printout_field);
//			record.add(columnList.get(15), ft_cheque_number_field);
//			record.add(columnList.get(16), ft_field);
//			record.add(columnList.get(17), cocqi_account_no_field);
//			record.add(columnList.get(18), sub_product_code_field);
//			record.add(columnList.get(19), chq_status_code_field);
			
			record.add(columnList.get(15), branch_name_field);
			record.add(columnList.get(16), customer_name_field);
			record.add(columnList.get(17), cheque_amount_field);
			record.add(columnList.get(18), drawee_bank_field);
			record.add(columnList.get(19), drawee_b_name_field);
			record.add(columnList.get(20), drawee_code_no_field);
			record.add(columnList.get(21), drawee_code_name_field);
			record.add(columnList.get(22), cheque_tenor_field);
			record.add(columnList.get(23), cheque_tenor_by_maturity_field);
			record.add(columnList.get(24), transaction_number_field);
			record.add(columnList.get(25), entry_branch_field);
			record.add(columnList.get(26), batch_number_field);
			record.add(columnList.get(27), batch_date_field);
			record.add(columnList.get(28), product_type_field);
			record.add(columnList.get(29), collection_type_field);
			record.add(columnList.get(30), contingent_acc_field);
			record.add(columnList.get(31), account_currency_field);
			record.add(columnList.get(32), presenter_bank_field);
			record.add(columnList.get(33), presenter_name_field);
			record.add(columnList.get(34), cash_field);
			record.add(columnList.get(35), remark1_field);
			record.add(columnList.get(36), entry_source_field);
			record.add(columnList.get(37), drawee_account_field);
			record.add(columnList.get(38), withdrawn_field);
			record.add(columnList.get(39), exchange_rate_field);
			record.add(columnList.get(40), exmd_field);
			record.add(columnList.get(41), settlement_type_field);
			record.add(columnList.get(42), settlement_disc_field);
			record.add(columnList.get(43), remark2_field);
//			record.add(columnList.get(44), printout_field);
//			record.add(columnList.get(44), printout_field);
			record.add(columnList.get(44), ft_cheque_number_field);
			record.add(columnList.get(45), ft_field);
			record.add(columnList.get(46), cocqi_account_no_field);
			record.add(columnList.get(47), sub_product_code_field);
			record.add(columnList.get(48), chq_status_code_field);
			
			record.add(Column.MARKER_COLUMN, marker_field);
			

			++this.currentRecordIndex;
		}
		LOG.info("Transaction inside read method");

		i++;
		return record;
	}

	public void setListdef(ListDef listDef)
	{
		this.listDef = listDef;

	}

	public void setRundata(RunData data)
	{
		this.data = data;

	}

	private void populateData() throws Exception
	{
	
		LOG.info("Entered into populate method");
	
		// GTPUser user = (GTPUser) data.getUser();
		String cheque_type = null, accountNumber="", valueDate, chequeDate, cheque_number_from, customer_number, cheque_number_to, cheque_date_range_from, cheque_date_range_to, returnFlag, referenceNumber, maturity_date_from, maturity_date_to;
		cheque_type = this.data.getParameters().get("cheque_type").toString();	
		if (this.data.getParameters().get("account_no") != null)
		{
			accountNumber = this.data.getParameters().get("account_no").toString();
			strAcct =this.data.getParameters().get("account_no").toString();
		}
		else			
		{
			accountNumber=strAcct;
			//strAcct="";
		}
		
		valueDate = this.data.getParameters().get("value_date").toString();
		chequeDate = this.data.getParameters().get("cheque_date").toString();
		returnFlag = this.data.getParameters().get("return_cheque").toString();
		referenceNumber = this.data.getParameters().get("reference_number").toString();
		cheque_number_from = this.data.getParameters().get("cheque_number_from").toString();
		cheque_number_to = this.data.getParameters().get("cheque_number_to").toString();
		cheque_date_range_from = this.data.getParameters().get("cheque_range").toString();
		cheque_date_range_to = this.data.getParameters().get("cheque_range2").toString();
		customer_number = this.data.getParameters().get("customer_number").toString();
		maturity_date_from = this.data.getParameters().get("maturity_date").toString();
		maturity_date_to = this.data.getParameters().get("maturity_date2").toString();
	
		List<List<String>> ChequeArray = new ArrayList<List<String>>();
	
		if (!cheque_type.equals("Post Dated"))
		{
			String partyIdent = CHQ_WB_SVR.retrieveBo_Customer_No(accountNumber);
			ChequeArray = CHQ_WB_SVR.getChequeFromWebService(
					cheque_number_from,
						cheque_type,
						accountNumber,
						partyIdent,
						cheque_number_to,
						cheque_date_range_from,
						cheque_date_range_to,
						returnFlag,
						chequeDate,
						valueDate,
						referenceNumber,
						customer_number);
		}
		else
		{
			ChequeArray = CHQ_WB_SVR.getPostDatedCheque(
					accountNumber,
						cheque_date_range_from,
						cheque_date_range_to,
	
						chequeDate,
						cheque_number_from,
						cheque_number_to,
						customer_number,
						returnFlag,
						referenceNumber,
						maturity_date_from,
						maturity_date_to);
		}
	
		for (int k = 0; k < ChequeArray.size(); k ++)
		{
			ChequeInquiryViewListBean auditAlerts = new ChequeInquiryViewListBean();
	
			String chequeNumberFinal = (String) ChequeArray.get(k).get(0);
			String chequeDateFinal = (String) ChequeArray.get(k).get(1);
			String inputDateFinal = (String) ChequeArray.get(k).get(2);
			String valueDateFinal = (String) ChequeArray.get(k).get(3);
			String statusFinal = (String) ChequeArray.get(k).get(4);
			String accountNumberFinal = (String) ChequeArray.get(k).get(5);
			String currencyFinal = (String) ChequeArray.get(k).get(6);
			String amountFinal = (String) ChequeArray.get(k).get(7);
			String customerNumberFinal = (String) ChequeArray.get(k).get(8);
			String referenceNumberFinal = (String) ChequeArray.get(k).get(9);
			String maturityDateFinal = (String) ChequeArray.get(k).get(10);
			String immediateFlagFinal = (String) ChequeArray.get(k).get(11);
			String returnFlagFinal = (String) ChequeArray.get(k).get(12);
			String returnReasonFinal = (String) ChequeArray.get(k).get(13);
//			String printOutFinal = (String) ChequeArray.get(k).get(12);
			String branchCode = (String) ChequeArray.get(k).get(14);
			String branchName = (String) ChequeArray.get(k).get(15);		
			String custName = (String) ChequeArray.get(k).get(16);
			String chqAmt = (String) ChequeArray.get(k).get(17);
			String draweeBank = (String) ChequeArray.get(k).get(18);
			String draweeBankName = (String) ChequeArray.get(k).get(19);
			String draweeCodeNo = (String) ChequeArray.get(k).get(20);
			String draweeCodeName = (String) ChequeArray.get(k).get(21);
			String chqTenor = (String) ChequeArray.get(k).get(22);
			String chqTenorMat = (String) ChequeArray.get(k).get(23);
			String tnxNumber = (String) ChequeArray.get(k).get(24);
			String entryBranch = (String) ChequeArray.get(k).get(25);
			String batchNumber = (String) ChequeArray.get(k).get(26);
			String batchDate = (String) ChequeArray.get(k).get(27);
			String prodType = (String) ChequeArray.get(k).get(28);
			String collType = (String) ChequeArray.get(k).get(29);
			String conAcct = (String) ChequeArray.get(k).get(30);
			String acctCcy = (String) ChequeArray.get(k).get(31);
			String presentBank = (String) ChequeArray.get(k).get(32);
			String presentName = (String) ChequeArray.get(k).get(33);
			String chqCash = (String) ChequeArray.get(k).get(34);
			String chqRemark1 = (String) ChequeArray.get(k).get(35);
			String entrySrc = (String) ChequeArray.get(k).get(36);
			String draweeAcct = (String) ChequeArray.get(k).get(37);
			String withDrawn = (String) ChequeArray.get(k).get(38);
			String exchgRate = (String) ChequeArray.get(k).get(39);
			String chqEXMD = (String) ChequeArray.get(k).get(40);
			String settleType = (String) ChequeArray.get(k).get(41);
			String settleDesc = (String) ChequeArray.get(k).get(42);
			String chqRemark2 = (String) ChequeArray.get(k).get(43);
//			String printout = (String) ChequeArray.get(k).get(44);
//			String printOutFinal = (String) ChequeArray.get(k).get(44);

			auditAlerts.setChequeNumber(chequeNumberFinal);
			auditAlerts.setChequeDate(chequeDateFinal);
			auditAlerts.setValueDate(valueDateFinal);
			auditAlerts.setMaturityDate(maturityDateFinal);
			auditAlerts.setStatus(statusFinal);
			auditAlerts.setAccountNo(accountNumberFinal);
			auditAlerts.setAmount(amountFinal);
			auditAlerts.setReturnFlag(returnFlagFinal);
			auditAlerts.setImmediate(immediateFlagFinal);
			auditAlerts.setCurrency(currencyFinal);
//			auditAlerts.setPrintOut(printOutFinal);
			auditAlerts.setReason(returnReasonFinal);
			auditAlerts.setInputDate(inputDateFinal);
			auditAlerts.setCustomerNumber(customerNumberFinal);
			auditAlerts.setReferenceNumber(referenceNumberFinal);
			auditAlerts.setBranchCode(branchCode);
			auditAlerts.setBranchName(branchName);
			auditAlerts.setCustName(custName);
			auditAlerts.setChqAmt(chqAmt);
			auditAlerts.setDraweeBank(draweeBank);
			auditAlerts.setDraweeBankName(draweeBankName);
			auditAlerts.setDraweeCode(draweeCodeNo);
			auditAlerts.setDraweeCodeName(draweeCodeName);
			auditAlerts.setChqTenor(chqTenor);
			auditAlerts.setChqTenorMat(chqTenorMat);
			auditAlerts.setTnxNumber(tnxNumber);
			auditAlerts.setEntryBranch(entryBranch);
			auditAlerts.setBatchNumber(batchNumber);
			auditAlerts.setBatchDate(batchDate);
			auditAlerts.setProductType(prodType);
			auditAlerts.setCollType(collType);
			auditAlerts.setContAcct(conAcct);
			auditAlerts.setAcctCcy(acctCcy);
			auditAlerts.setPresentBank(presentBank);
			auditAlerts.setPresentName(presentName);
			auditAlerts.setCash(chqCash);
			auditAlerts.setRemark1(chqRemark1);
			auditAlerts.setEntrySrc(entrySrc);
			auditAlerts.setDraweeAcct(draweeAcct);
			auditAlerts.setWithdrawn(withDrawn);
			auditAlerts.setExchgRate(exchgRate);
			auditAlerts.setExmd(chqEXMD);
			auditAlerts.setSettleType(settleType);
			auditAlerts.setSettleDesc(settleDesc);
			auditAlerts.setRemark2(chqRemark2);
//			auditAlerts.setPrintOut(printout);
			
			alertCollectionList.add(auditAlerts);
		}
	
		this.listDef.numberOfRows = this.alertCollectionList.size();
	}


}