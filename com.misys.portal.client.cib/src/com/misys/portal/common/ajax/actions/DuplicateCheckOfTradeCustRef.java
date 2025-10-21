package com.misys.portal.common.ajax.actions;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.turbine.util.RunData;
import org.json.JSONObject;

//import com.cibeg.www.esb.financial.objects.v2_0.account.AccountInfoDetailsType;
//import com.cibeg.www.esb.financial.objects.v2_0.account.AccountSelKeysType;
//import com.cibeg.www.esb.financial.services.v2_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentRequestDocument;
//import com.cibeg.www.esb.wsvc.v2_0.currentaccountfulfilment.CurrentAccountFulfilmentServiceStub;
//import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.services.db.PoolBrokerService;

public class DuplicateCheckOfTradeCustRef extends AjaxAction
{
	/**
	 * Checks whether the Beneficiary account is a valid account, maybe using an external service. <br>
	 * If valid then might collect elements from the good reply which are required in cash transaction.
	 */
	public void doPerform(RunData data) throws Exception
	{

		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		// Get product category based on account numbers 4 & 5th digit
		try
		{
			String cust_ref_number = data.getParameters().getString("cust_ref_number");
			String ref_number = data.getParameters().getString("ref_id");
			String product_type = data.getParameters().getString("product_type");
			String product_table = "";
			
			if("LC".equals(product_type))
			{
				product_table = TechnicalResourceProvider.TABLE_PRODUCT_LC_TNX;
			}
			else if("IC".equals(product_type))
			{
				product_table = TechnicalResourceProvider.TABLE_PRODUCT_IC_TNX;
			}
			else if("EC".equals(product_type))
			{
				product_table = TechnicalResourceProvider.TABLE_PRODUCT_EC_TNX;
			}
			else if("BG".equals(product_type))
			{
				product_table = TechnicalResourceProvider.TABLE_PRODUCT_BG_TNX;
			}
			else if("SG".equals(product_type))
			{
				product_table = TechnicalResourceProvider.TABLE_PRODUCT_SG_TNX;
			}
			boolean custRefDuplicated = false;
			
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;

			StringBuffer query = new StringBuffer();

			try
			{
				// get a connection to the db
				con = PoolBrokerService.getConnection();

				// Create query string

				// select
				query.append("select cust_ref_id  ")
						.append("from ")
						.append(product_table)
						.append(" where cust_ref_id = ? ")
						.append(" and ref_id != ? ");

				// execute the query
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, cust_ref_number);
				stmt.setString(2, ref_number);
				rset = stmt.executeQuery();

				while (rset.next())
				{
					custRefDuplicated = true;
					break;
				}

			}
			catch (Exception e)
			{
				if (query.length() == 0)
				{
					query = new StringBuffer("No Statement");
				}

				throw new GTPException(null, "InitializeListOfCounterparties -" + query.toString(), e);
			}
			finally
			{
				Utils.closeResources(con, stmt, rset);
			}
			
			// This is just a sample class. Is not performing any actual validation at this point

			if (custRefDuplicated)
			{
				itemsJSONArray.put("StatusCode", "ERROR");
			}
			else
			{
				itemsJSONArray.put("StatusCode", "OK");
			}

			resultJSON.put("items", itemsJSONArray);

			String items = resultJSON.toString();

			setResponse(data, items.getBytes("UTF-8"), RESPONSE_MIME_TYPE_JSON, true);

		}
		catch (Exception e)
		{
			new GTPException(e);
		}
	}
}