package com.misys.portal.client.common.tools;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.LogFactory;

import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.BeneficiaryUploadUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.systemfeatures.common.StaticAccount;

/**
 * This utility class used for performing required actions for Beneficiary File Upload
 */
public class CIBBeneficiaryUploadUtils extends BeneficiaryUploadUtils 
{

	private static final org.apache.commons.logging.Log LOG = LogFactory.getLog(CIBBeneficiaryUploadUtils.class);

	/**
	 * Validates the Country code provided for each file entry
	 */
	public static boolean ValidateIntermediateCountryCode(StaticAccount staticaccount)
	{

		LOG.info("Into ValidateIntermediateCountryCode.");
		boolean isvalidCountryCode = false;
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		ObjectData objdata = staticaccount.getObjectData();
		String country = objdata.getField("intermediary_bank_country") == null ? ""
				: objdata.getField("intermediary_bank_country").getStringValue();
		LOG.info(" ValidateIntermediateCountryCode: Validate country code: " + country);

		String SQL_COUNTRY_CODE = "select short_desc, long_desc , brch_code, product_code, code_val, company_id, in_use_flag, language  from "
				+ TechnicalResourceProvider.TABLE_CODE_DATA
					+ " where code_id = 'C006' and brch_code in ('00001','*') and company_id in ('*') and product_code in ('*')  and sub_product_code in ('*')  and language in ('*') and code_val =?";
		try
		{
			con = PoolBrokerService.getConnection();
			String query = SQL_COUNTRY_CODE;
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, country);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{

				isvalidCountryCode = true;
			}

		}
		catch (Exception e)
		{
			GTPException.log("Exception while Validating country code", e);
			isvalidCountryCode = false;
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset); 
		}
		return isvalidCountryCode;
	}


	/**
	 * Validate the Swift Code provided for each entry - Applicable for MT103 Only
	 */
	public static boolean ValidateIntermediateBankSwiftCode(StaticAccount staticaccount)
	{
		
		LOG.info("Into ValidateIntermediateCountryCode.");

		ObjectData objdata = staticaccount.getObjectData();
		String bicCode = objdata.getField("intermediary_bank_swift_bic_code") == null ? ""
				: objdata.getField("intermediary_bank_swift_bic_code").getStringValue();
		String country = objdata.getField("intermediary_bank_country") == null ? "" 
				: objdata.getField("intermediary_bank_country").getStringValue();

		boolean isvalidSwiftCode = false;
		// get keys based on the values
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String SQL_OTHER_BANK = "select bic, bank_name, city, country, address, postCode from "
				+ TechnicalResourceProvider.TABLE_BANK_DATA
					+ " where type = '01' and bic = ? ";

		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			String query = SQL_OTHER_BANK;
			if (!StringUtils.isEmpty(country))
			{
				query = query + " and country = ?";
			}
			// execute
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, bicCode);
			if (!StringUtils.isEmpty(country))
			{
				preparedStmt.setString(2, country);
			}
			rset = preparedStmt.executeQuery();

			// get the key values
			if (rset.next())
			{
				objdata.addField("intermediary_bank_name", new StringField(35));
				objdata.addField("intermediary_bank_dom", new StringField(35));
				objdata.addField("intermediary_bank_country", new StringField(35));
				objdata.addField("intermediary_bank_address_line_1", new StringField(35));
				((StringField) objdata.getField("intermediary_bank_name")).setValue(rset.getString(2));
				((StringField) objdata.getField("intermediary_bank_dom")).setValue(rset.getString(3));
				((StringField) objdata.getField("intermediary_bank_country")).setValue(rset.getString(4));
				((StringField) objdata.getField("intermediary_bank_address_line_1")).setValue(rset.getString(5));
				isvalidSwiftCode = true;
			}

		}
		catch (Exception e)
		{
			GTPException.log("Exception while  validating the swift code", e);
			isvalidSwiftCode = false;
		}
		finally
		{			
			Utils.closeResources(con, preparedStmt, rset); 
		}
		return isvalidSwiftCode;
	}
	
	/**
	 * Validated the bank and branch code for each file entry - Applicable for DOM Transfer
	 */
	public static boolean ValidateBankandBranchCode(StaticAccount account)

	{
		LOG.info("Into ValidateBankandBranchCode.");

		boolean isValidBranchcode = false;

		String branchCode= account.getBrch_code()==null?"":account.getBrch_code().getStringValue();
		String bankCode = account.getBank_code() == null ? "" : account.getBank_code().getStringValue();
		// START Branch Code and Name Validation

		PreparedStatement pstmt = null;
		Connection con = null;
		ResultSet rset = null;
		ObjectData objdata = account.getObjectData();
		
		try
		{

			con = PoolBrokerService.getConnection();

			String query = "select bank_code, branch, name, bank_name from "
					+ TechnicalResourceProvider.TABLE_BANK_DATA
						+ " bank_data where 1=1 and bank_code = ? and branch = ? and type = ? and internal = ?";

			pstmt = con.prepareStatement(query);
			pstmt.setString(1, bankCode);
			pstmt.setString(2, branchCode);
			pstmt.setString(3, BusinessCodes.N500_BANK_BRANCH_CODE);
			pstmt.setString(4, BusinessCodes.N034_NO);

			rset = pstmt.executeQuery();
			if (rset.next())
			{
				isValidBranchcode = true;
				String branchName = rset.getString(3);
				account.getBranch_name().setValue(branchName);
				String bankName = rset.getString(4);
				account.getBank_name().setValue(bankName);
				objdata.addField("clearing_system", new StringField(35));
				((StringField) objdata.getField("clearing_system")).setValue("SWIFT");

				if(StringUtils.isEmpty(branchName)||StringUtils.isEmpty(bankName))
				{
					isValidBranchcode = false;
				}
			}

		}
		catch (Exception e)
		{
		isValidBranchcode = false;
		GTPException.log("Exception while validating Bank and Branch Name", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset); 

		}

		return isValidBranchcode;
	}

	/**
	 * Validates the Country code provided for each file entry
	 */
	public static boolean ValidateCountryCode(StaticAccount staticaccount)
	{
		boolean isvalidCountryCode = false;
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String country = staticaccount.getCountry().getStringValue() == null ? ""
				: staticaccount.getCountry().getStringValue();
		String SQL_COUNTRY_CODE = "select short_desc, long_desc , brch_code, product_code, code_val, company_id, in_use_flag, language  from "
				+ TechnicalResourceProvider.TABLE_CODE_DATA
					+ " where code_id = 'C006' and brch_code in ('00001','*') and company_id in ('*') and product_code in ('*')  and sub_product_code in ('*')  and language in ('*') and code_val =?";
		try
		{
			con = PoolBrokerService.getConnection();
			String query = SQL_COUNTRY_CODE;
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, country);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				isvalidCountryCode = true;
			}
		}
		catch (Exception e)
		{
			GTPException.log("Exception while Validating country code", e);
			isvalidCountryCode = false;
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		// TODO Connection leak
		return isvalidCountryCode;
	}

}