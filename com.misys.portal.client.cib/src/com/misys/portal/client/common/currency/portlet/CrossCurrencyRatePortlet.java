package com.misys.portal.client.common.currency.portlet;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Span;
import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.currency.Currency;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.currency.RateNotFoundException;
import com.misys.portal.common.currency.UnknownCurrencyException;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.portlets.GTPRootPortlet;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.dojo.data.ItemFileReadStore;
import com.misys.portal.common.widgets.dojox.grid.DataGrid;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.core.portal.PortletException;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;

public class CrossCurrencyRatePortlet extends GTPRootPortlet
{
	private static final Logger LOG = LoggerFactory.getLogger(CrossCurrencyRatePortlet.class);
			
	private final String TABLE_CROSS_CURRENCY_RATES = "GTP_CCY_RATES";

	private static final String DISPLAY_CURRENCY_NAME = "display_currency_name";

	private boolean displayCurrencyName;
	
	private static final String PERMISSION = "permission";

	private String permission;

	private final int RATE_SCALE_DECIMALS = 4;

	private static final String CCY_FROM = "cross.ccy.from.select";
	private static final String CCY_TO = "cross.ccy.to.select";

	private static final String GET_RATES_URL = EngineContext.getContextPath()
			+ EngineContext.getServletPath()
				+ "/screen/AjaxScreen/action/CrossCurrencyRatesSearchAction";

	/**
	 * Compute Rate. Return null if rate should not be displayed.
	 * 
	 * @param sameCurcode
	 * @param curCode
	 * @param refCurCode
	 * @param language
	 * @return
	 * @throws GTPException
	 * @throws UnknownCurrencyException
	 * @throws RateNotFoundException
	 */
	/**
	 * {@inheritDoc}
	 */
	public ConcreteElement getContent(RunData data)
	{

		// if permission defined, check user rights
		if ((this.permission != null)
				&& (this.permission.length() != 0)
					&& !GTPSecurityCheck.hasPermission(
							((GTPRunData) data).getUserAcl(),
								this.permission,
								((GTPUser) data.getUser()).getEntities()))
		{
			return null;
		}

		// Initialize data
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();

		// The main element which will be returned to the caller
		ElementContainer content = new ElementContainer();

		// 1. Prepare the data store
		DataStore store = new ItemFileReadStore("ratesGrid2", GET_RATES_URL);

		// Add a comparator for currencies
		Map comparators = new HashMap();
		comparators.put("FROMCURCODE", "misys.grid.sortFloatColumn");
		comparators.put("TOCURCODE", "misys.grid.sortFloatColumn");
		comparators.put("RATE", "misys.grid.sortAmountColumn");
		
		addGridComparator(data, "ratesGrid2", comparators);

		int gridHeaderCount = 5;

		DataGridHeader[] headers = new DataGridHeader[gridHeaderCount];

		// set title
		ElementContainer ec = new ElementContainer();
		if ((getPortletConfig() != null))
		{
			ec.addElement(new Span().addElement(Localization.getGTPString(
					((GTPUser) data.getUser()).getLanguage(),
						getPortletConfig().getInitParameter("title_key"))));
		}
		setTitleToPortletContext(data, ec);

		// 2. Prepare the grid headers
		DataGridHeader FromCurCodeHeader = new DataGridHeader("FROMCURCODE", "25%", 
			Localization.getGTPString(language,"XML_FROM_CCY"), "misys.grid.formatHTML");
		FromCurCodeHeader.addAttribute("classes", "align-center");
		headers[0] = FromCurCodeHeader; 
		DataGridHeader countryFlagHeaderFrom = new DataGridHeader("COUNTRYFROM", "10%", NBSP,
				"misys.grid.formatFlagImage");
		// Centre the data
		countryFlagHeaderFrom.addAttribute("classes", "align-center");
		headers[1] = countryFlagHeaderFrom;

		DataGridHeader ToCurCodeHeader = new DataGridHeader("TOCURCODE", "25%",
				Localization.getGTPString(language, "XML_TO_CCY"));
		ToCurCodeHeader.addAttribute("classes", "align-center");
		headers[2] = ToCurCodeHeader;

		DataGridHeader countryFlagHeaderTo = new DataGridHeader("COUNTRYTO", "10%", NBSP,
				"misys.grid.formatFlagImage");
		// Centre the data
		countryFlagHeaderTo.addAttribute("classes", "align-center");
		headers[3] = countryFlagHeaderTo;

		DataGridHeader CurRate = new DataGridHeader("EXRATE", "30%",
				Localization.getGTPString(language, "XML_RATE"));
		CurRate.addAttribute("classes", "align-right");
		headers[4] = CurRate;

			// 3. Prepare custom parameters
		Map customAttributes = new HashMap();
		customAttributes.put("caption", Localization.getString(language, "TABLE_SUMMARY_RATES_LIST"));
		customAttributes.put(
				"loadingMessage",
					Localization.getString(language, "TABLE_LOADING_RATES_LIST"));
		customAttributes.put(
				"noDataMessage",
					Localization.getString(language, "TABLE_NODATA_RATES_LIST"));
		customAttributes.put("canSort", "misys.grid.noSortOnAllColumns");

		// 4. Create the grid for the given store
		DataGrid rates = new DataGrid("ratesGrid2", store, headers, customAttributes);
		content.addElement(rates);

		return content;
	}

	/**
	 * Compute currency label cell
	 * 
	 * @param curCode
	 * @return
	 * @throws UnknownCurrencyException
	 * @throws RateNotFoundException
	 */
	public String getCurrencyCell(String curCode, String bank_abbv_name)
			throws UnknownCurrencyException, RateNotFoundException
	{
		// display currency full name or iso code.
		String curLabel = "";

		Currency currency = CurrencyData.getCurrency(curCode, bank_abbv_name);
		if (this.displayCurrencyName)
		{
			curLabel += SecurityUtils.encodeHTML(currency.getName().getValue());
		}
		else
		{
			curLabel += SecurityUtils.encodeHTML(curCode);
		}

		// Add parity if necessary. Note: we assume than reference currencies
		// have a parity = 1
		if (((CurrencyData.getRate(curCode, bank_abbv_name) != null)
				&& (CurrencyData.getRate(curCode, bank_abbv_name).getPaty_val() != null) && (CurrencyData.getRate(
				curCode,
					bank_abbv_name)
				.getPaty_val()
				.getValue() != null))
				&& (CurrencyData.getRate(curCode, bank_abbv_name).getPaty_val().getValue().intValue() != 1))
		{
			curLabel += NBSP
					+ "("
						+ CurrencyData.getRate(curCode, bank_abbv_name).getPaty_val().getValue()
						+ ")";
		}

		return curLabel;
	}

	public String getCurrencyCell(String fromCurCode, String toCurCode, String bank_abbv_name)
			throws UnknownCurrencyException, RateNotFoundException, GTPException
	{
		// display currency full name or iso code.
		String curLabel = "";

		Currency currency = CurrencyData.getCurrency(fromCurCode, bank_abbv_name);
		if (this.displayCurrencyName)
		{
			curLabel += SecurityUtils.encodeHTML(currency.getName().getValue());
		}
		else
		{
			curLabel += SecurityUtils.encodeHTML(fromCurCode);
		}

		// Add parity if necessary. Note: we assume than reference currencies
		// have a parity = 1
		if (((CurrencyData.getRate(fromCurCode, toCurCode, bank_abbv_name) != null)
				&& (CurrencyData.getRate(fromCurCode, toCurCode, bank_abbv_name).getPaty_val() != null) && (CurrencyData.getRate(
				fromCurCode,
					toCurCode,
					bank_abbv_name)
				.getPaty_val()
				.getValue() != null))
				&& (CurrencyData.getRate(fromCurCode, toCurCode, bank_abbv_name)
						.getPaty_val()
						.getValue()
						.intValue() != 1))
		{
			curLabel += NBSP
					+ "("
						+ CurrencyData.getRate(fromCurCode, toCurCode, null).getPaty_val().getValue()
						+ ")";
		}

		return curLabel;
	}

	/**
	 * Get css class
	 * 
	 * @return
	 */
	public String getDataFont()
	{
		return "";
	}

	public JSONObject getGridData(RunData data)
	{
		JSONObject ratesJson = new JSONObject();
		int nbCurCode = 0;
		
		// Initialize data
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		// if no currency defined
		try
		{

			GTPCompany company = GTPSecurity.getCompany(user.getCompany(), user.getCompanyType());

			String bank_abbv_name = GTPSecurity.getCompany(company.getOwner_id()).getAbbv_name();

			ratesJson.put("identifier", "CRRATEID");
			ratesJson.put("label", "CRRATEID");
			ratesJson.put("country", "CRRATEID");

			JSONArray ratesArr = new JSONArray();
			Timestamp currentTime = new Timestamp(System.currentTimeMillis());

			Connection con = null;
			PreparedStatement pstmt;

			try
			{
				String countryFrom = "";
				String countryTo = "";
				String curcodeFrom = "";
				String curcodeTo = "";
				String[] CCY_FROM_SELECT = Turbine.getConfiguration().getStringArray(CCY_FROM);
				String[] CCY_TO_SELECT = Turbine.getConfiguration().getStringArray(CCY_TO);

				String m_CCY_FROM_SELECT = Turbine.getConfiguration().getList(CCY_FROM).toString().replace("[", "").replace("]", "");
				String m_CCY_TO_SELECT = Turbine.getConfiguration().getList(CCY_TO).toString().replace("[", "").replace("]", "");

				String Query = "SELECT * FROM " + this.TABLE_CROSS_CURRENCY_RATES;
				con = PoolBrokerService.getConnection();
				if (!m_CCY_FROM_SELECT.equals("all") || !m_CCY_TO_SELECT.equals("all"))
				{
					if (!m_CCY_FROM_SELECT.equals("all") && m_CCY_TO_SELECT.equals("all"))
					{
						Query = Query + " WHERE FROM_CCY IN(";
						
						for(int i=0;i<CCY_FROM_SELECT.length;i++)
						{
							Query = Query + "?" + (((CCY_FROM_SELECT.length - 1) == i) ? "" : ",");
						}
						Query = Query + ")";
					}
					else if (m_CCY_FROM_SELECT.equals("all") && !m_CCY_TO_SELECT.equals("all"))
					{
						Query = Query + " WHERE TO_CCY IN(";

						for(int i=0;i<CCY_TO_SELECT.length;i++)
						{
							Query = Query + "?" + (((CCY_TO_SELECT.length - 1) == i) ? "" : ",");
						}
						Query = Query + ")";
					}
					else
					{
						Query = Query + " WHERE FROM_CCY IN(";
						
						for(int i=0;i<CCY_FROM_SELECT.length;i++)
						{
							Query = Query + "?" + (((CCY_FROM_SELECT.length - 1) == i) ? "" : ",");
						}
						Query = Query + ") AND TO_CCY IN(";

						for(int i=0;i<CCY_TO_SELECT.length;i++)
						{
							Query = Query + "?" + (((CCY_TO_SELECT.length - 1) == i) ? "" : ",");
						}
						Query = Query + ")";

					}
				}

				pstmt = con.prepareStatement(Query);

				if (!m_CCY_FROM_SELECT.equals("all") || !m_CCY_TO_SELECT.equals("all"))
				{
					if (!m_CCY_FROM_SELECT.equals("all") && m_CCY_TO_SELECT.equals("all"))
					{
						for(int i=0;i<CCY_FROM_SELECT.length;i++)
						{
							pstmt.setString(i+1, CCY_FROM_SELECT[i]);
						}
					}
					else if (m_CCY_FROM_SELECT.equals("all") && !m_CCY_TO_SELECT.equals("all"))
					{
						for(int i=0;i<CCY_TO_SELECT.length;i++)
						{
							pstmt.setString(i+1, CCY_TO_SELECT[i]);
						}
					}
					else
					{
						int a = 1;
						for(int i=0;i<CCY_FROM_SELECT.length;i++)
						{
							pstmt.setString(a, CCY_FROM_SELECT[i]);
							a++;
						}
						for(int i=0;i<CCY_TO_SELECT.length;i++)
						{
							pstmt.setString(a, CCY_TO_SELECT[i]);
							a++;
						}
					}
				}
				
				ResultSet rset = pstmt.executeQuery();
				
	            while(rset.next())
	            {	
	    			nbCurCode++;
	    			JSONObject rateObj = new JSONObject();
	            	rateObj.put("CRRATEID", "Rate_" + nbCurCode);
	            	curcodeFrom = rset.getString(2);
	            	curcodeTo = rset.getString(3);
	            			
					countryFrom = CurrencyData.getCurrency(curcodeFrom, bank_abbv_name)
							.getPrinc_country_code()
							.getValue();
					countryTo = CurrencyData.getCurrency(curcodeTo, bank_abbv_name)
							.getPrinc_country_code()
							.getValue();

					rateObj.put("FROMCURCODE", getCurrencyCell(curcodeFrom, curcodeFrom, bank_abbv_name));
					rateObj.put("COUNTRYFROM", countryFrom == null ? "" : countryFrom);
					rateObj.put("TOCURCODE", getCurrencyCell(curcodeTo, curcodeTo, bank_abbv_name));
					rateObj.put("COUNTRYTO", countryTo == null ? "" : countryTo);
					String Cur_Rate = ConvertTools.bigDecimalToNumberString(ConvertTools.stringAmountToBigDecimal(rset.getString(4), data).setScale(this.RATE_SCALE_DECIMALS, BigDecimal.ROUND_DOWN),user.getLanguage());
					rateObj.put("EXRATE", Cur_Rate);
					ratesArr.put(rateObj);
	            }
	            PoolBrokerService.releaseConnection((Connection)con);
				
				
			}
			catch (UnknownCurrencyException uce)
			{
				LOG.debug("Rate Portlet, unknown, " + uce.toString());
			}
			catch (RateNotFoundException rnfe)
			{
				// Case of RateNotfound for the current currency
				JSONObject rateObj = new JSONObject();

				rateObj.put("FROMCURCODE", NBSP);
				rateObj.put("COUNTRYFROM", NBSP);
				rateObj.put("TOCURCODE", NBSP);
				rateObj.put("COUNTRYTO", NBSP);
				rateObj.put("RATE", NBSP);
				ratesArr.put(rateObj);
			}

			if (nbCurCode == 0)
			{
				return null;
			}

			ratesJson.put("items", ratesArr);
		}
		catch (Exception e)
		{
			new GTPException(data, "Cross Currency Rate Portlet", e);

			try
			{
				ratesJson.put("items", new JSONArray());
			}
			catch (JSONException e1)
			{
				LOG.error("JSONException occured " + e1);
			}
			return ratesJson;
		}

		return ratesJson;
	}

	/**
	 * {@inheritDoc}
	 */
	public void init() throws PortletException
	{
		this.permission = this.getPortletConfig().getInitParameter(PERMISSION);
		this.displayCurrencyName = new Boolean(this.getPortletConfig().getInitParameter(DISPLAY_CURRENCY_NAME)).booleanValue();
	}

}