package com.misys.portal.cib.common.actions;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.turbine.util.RunData;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.currency.Rate;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * This class returns the exchange rate based on the srcCurrency and destCurrency
 */
public class CIBFXRatesAction extends AjaxAction
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBFXRatesAction.class);

	public static final String BOARD_OPTION_DATA = "BoardRates";

	public static final String CONTRACTS_OPTION_DATA = "ContractRates";

	// rounding scale used to divide amounts
	public static int RATE_SCALE = DefaultResourceProvider.ROUNDING_SCALE;

	// Rounding mode used for Rounding off digits after the decimal point
	// Default is BigDecimal.ROUND_DOWN
	public int ROUNDING_MODE = DefaultResourceProvider.ROUNDING_MODE;

	public final int RATE_SCALE_SEVEN = 7;

	public final int RATE_SCALE_TWO = 2;

	// Indicates as the buy direction of the given currency pair
	public final int BUY_RATE_TYPE = 1;

	// Indicates as the sell direction of the given currency pair
	public final int SELL_RATE_TYPE = 2;

	// Indicates as the corss currency direction of the given currency pair
	public final int CROSS_RATE_TYPE = 3;
	
	private final static String QUERY = "SELECT RATE FROM GTP_CCY_RATES WHERE FROM_CCY = ? AND TO_CCY = ?";

	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.common.ajax.actions.AjaxAction#doPerform(org.apache.turbine.util.RunData)
	 */
	public void doPerform(RunData data) throws Exception
	{
		String fromCurrency = data.getParameters().getString("fromCur");

		JSONObject json = null;
		if(!fromCurrency.equals("EGP"))
		{
			json = getFXDetailsForCIB(data);
		}
		else
		{
			json = getFXDetails(data);
		}
	

		// AJAX responses should never be cached by the browser
		data.getResponse().setHeader(
				"Cache-Control",
					"max-age=0,no-cache,no-store,post-check=0,pre-check=0");
		data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");

		data.getTemplateInfo().setTemp(
				TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
					"application/json; charset=utf-8");
		data.getTemplateInfo().setTemp(
				TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
					json.toString().getBytes("UTF-8"));
	}

	public JSONObject getFXDetails(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String fromCurrency = data.getParameters().getString("fromCur");
		String toCurrency = data.getParameters().getString("toCur");
		String amount = data.getParameters().getString("amount");
		String bankAbbvName = data.getParameters().getString("bankAbbvName");
		String tolerancePercent = data.getParameters().getString("tolerancePercent");
		boolean isDirectConversion = data.getParameters().getBoolean("isDirectConversion");
		int rateType = -1;
		BigDecimal toleranceRate = null;
		BigDecimal toleranceEquiAmount = null;

		JSONObject fxRateJson = new JSONObject();

		String exchangeRate = "";
		try
		{
			// Getting Rate object based on from/to currencies
			 Rate rate = null;
			if (isDirectConversion)
			{
				rate = CurrencyData.getRate(fromCurrency, toCurrency, bankAbbvName);
			}
			else 
			{
				rate = CurrencyData.getRate(toCurrency, fromCurrency, bankAbbvName);
			}

			if (rate != null)
			{
				// Because tolerance scale is 7 and screen limits to 7 as well
				if (rate.getMid_tt_rate().getValue() != null)
				{
					rate.getMid_tt_rate().setValue(
							rate.getMid_tt_rate()
									.getValue()
									.setScale(this.RATE_SCALE_SEVEN, this.ROUNDING_MODE));
					exchangeRate = rate.getMid_tt_rate().getValue().toString();
				}
				else
				{
					exchangeRate = "";
				}
				rateType = rate.getRateType();
			}
			// if rate is found generating the token and adding to json object or else setting empty
			// string
			if ((rate != null)
					&& (rateType != -1)
						&& (exchangeRate.length() > 0)
						&& (Double.parseDouble(exchangeRate) != 0.0))
			{
				BigDecimal tempExchangeRate = new BigDecimal(exchangeRate);
				tempExchangeRate = tempExchangeRate.multiply(
						new BigDecimal(rate.getPaty_val().getStringValue())).setScale(
						this.RATE_SCALE_SEVEN,
							this.ROUNDING_MODE);
				fxRateJson.put("boardExchangeRate", tempExchangeRate.toString());

				try
				{
					String fxToken = SecurityUtils.generateSecurityToken(tempExchangeRate.toString()
							+ user.getCompany_abbv_name(), data);
					fxRateJson.put("fxToken", fxToken);
				}
				catch (GTPException e)
				{
					fxRateJson.put("fxToken", "");
				}

				fxRateJson.put("patyUnits", rate.getPaty_val().getStringValue());

				fxRateJson.put("buyOrSell", rateType);

				BigDecimal amt = new BigDecimal(amount);
				BigDecimal convertedAmt = new BigDecimal(amt.toString());
				BigDecimal exchangeRateValue = new BigDecimal(exchangeRate);

				if (rateType == this.BUY_RATE_TYPE || rateType == this.CROSS_RATE_TYPE)
				{
					convertedAmt = amt.multiply(exchangeRateValue).setScale(7, this.ROUNDING_MODE);
				}
				else if (rateType == this.SELL_RATE_TYPE)
				{
					convertedAmt = amt.divide(exchangeRateValue, this.RATE_SCALE_TWO, this.ROUNDING_MODE)
							.setScale(this.RATE_SCALE_TWO, this.ROUNDING_MODE);
				}

				fxRateJson.put("equivalentRateAmt", convertedAmt.toString());

				if ((tolerancePercent != null) && (tolerancePercent.length() > 0))
				{
					BigDecimal subCalc = new BigDecimal(exchangeRate).multiply(new BigDecimal(
							Double.parseDouble(tolerancePercent) / 100));

					if ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE))
					{
						toleranceRate = new BigDecimal(exchangeRate).subtract(subCalc).setScale(
								this.RATE_SCALE_SEVEN,
									this.ROUNDING_MODE);
					}
					else if ((rateType == this.SELL_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE))
					{
						toleranceRate = new BigDecimal(exchangeRate).add(subCalc).setScale(
								this.RATE_SCALE_SEVEN,
									this.ROUNDING_MODE);
					}

					if (toleranceRate != null)
					{
						if ((isDirectConversion && ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE)))
								|| (!isDirectConversion && (rateType == this.SELL_RATE_TYPE)))
						{
							toleranceEquiAmount = new BigDecimal(amount).multiply(toleranceRate)
									.setScale(this.RATE_SCALE_TWO, this.ROUNDING_MODE);
						}
						else if ((!isDirectConversion && ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE)))
								|| (isDirectConversion && (rateType == this.SELL_RATE_TYPE)))
						{
							toleranceEquiAmount = new BigDecimal(amount).divide(
									toleranceRate,
										this.RATE_SCALE_TWO,
										this.ROUNDING_MODE);
						}
					}

					if (toleranceEquiAmount != null)
					{
						fxRateJson.put("toleranceEquiAmount", toleranceEquiAmount);
					}
					else
					{
						fxRateJson.put("toleranceEquiAmount", "");
					}

					if (toleranceRate != null)
					{
						BigDecimal tempToleranceRate = toleranceRate.multiply(
								new BigDecimal(rate.getPaty_val().getStringValue())).setScale(
								this.RATE_SCALE_SEVEN,
									this.ROUNDING_MODE);
						fxRateJson.put("toleranceRate", tempToleranceRate.toString());
					}
					else
					{
						fxRateJson.put("toleranceRate", "");
					}
				}
			}
			else
			{
				fxRateJson.put("boardExchangeRate", "");
			}
		}
		catch (Exception e)
		{
			LOG.error(e.toString());
		}

		return fxRateJson;
	}

	public JSONObject getFXDetailsForCIB(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String fromCurrency = data.getParameters().getString("fromCur");
		String toCurrency = data.getParameters().getString("toCur");
		String amount = data.getParameters().getString("amount");
		String bankAbbvName = data.getParameters().getString("bankAbbvName");
		String tolerancePercent = data.getParameters().getString("tolerancePercent");
		boolean isDirectConversion = data.getParameters().getBoolean("isDirectConversion");
		int rateType = -1;
		BigDecimal toleranceRate = null;
		BigDecimal toleranceEquiAmount = null;

		Connection con = null;
		PreparedStatement pstmt;

		JSONObject fxRateJson = new JSONObject();

		String exchangeRate = "";
		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(QUERY);

			pstmt.setString(1, fromCurrency);
			pstmt.setString(2, toCurrency);
			ResultSet rset = pstmt.executeQuery();
			if (rset.next())
			{
				exchangeRate = rset.getString(1);
			}
			PoolBrokerService.releaseConnection((Connection) con);
			rateType = this.CROSS_RATE_TYPE;
				
			
			// if rate is found generating the token and adding to json object or else setting empty
			// string
			if ((exchangeRate != null)
					&& (rateType != -1)
						&& (exchangeRate.length() > 0)
						&& (Double.parseDouble(exchangeRate) != 0.0))
			{
				BigDecimal tempExchangeRate = new BigDecimal(exchangeRate);
				tempExchangeRate = tempExchangeRate.multiply(
						new BigDecimal(1)).setScale(
						this.RATE_SCALE_SEVEN,
							this.ROUNDING_MODE);
				fxRateJson.put("boardExchangeRate", tempExchangeRate.toString());

				try
				{
					String fxToken = SecurityUtils.generateSecurityToken(tempExchangeRate.toString()
							+ user.getCompany_abbv_name(), data);
					fxRateJson.put("fxToken", fxToken);
				}
				catch (GTPException e)
				{
					fxRateJson.put("fxToken", "");
				}

				fxRateJson.put("patyUnits", "1");

				fxRateJson.put("buyOrSell", rateType);

				BigDecimal amt = new BigDecimal(amount);
				BigDecimal convertedAmt = new BigDecimal(amt.toString());
				BigDecimal exchangeRateValue = new BigDecimal(exchangeRate);

				if ((isDirectConversion && ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE)))
						|| (!isDirectConversion && (rateType == this.SELL_RATE_TYPE)))
				{
					convertedAmt = amt.multiply(exchangeRateValue).setScale(2, this.ROUNDING_MODE);
				}
				else if ((!isDirectConversion && ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE)))
						|| (isDirectConversion && (rateType == this.SELL_RATE_TYPE)))
				{
					convertedAmt = amt.divide(exchangeRateValue, this.RATE_SCALE_TWO, this.ROUNDING_MODE)
							.setScale(this.RATE_SCALE_TWO, this.ROUNDING_MODE);
				}

				fxRateJson.put("equivalentRateAmt", convertedAmt.toString());

				if ((tolerancePercent != null) && (tolerancePercent.length() > 0))
				{
					BigDecimal subCalc = new BigDecimal(exchangeRate).multiply(new BigDecimal(
							Double.parseDouble(tolerancePercent) / 100));

					if ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE))
					{
						toleranceRate = new BigDecimal(exchangeRate).subtract(subCalc).setScale(
								this.RATE_SCALE_SEVEN,
									this.ROUNDING_MODE);
					}
					else if ((rateType == this.SELL_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE))
					{
						toleranceRate = new BigDecimal(exchangeRate).add(subCalc).setScale(
								this.RATE_SCALE_SEVEN,
									this.ROUNDING_MODE);
					}

					if (toleranceRate != null)
					{
						if ((isDirectConversion && ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE)))
								|| (!isDirectConversion && (rateType == this.SELL_RATE_TYPE)))
						{
							toleranceEquiAmount = new BigDecimal(amount).multiply(toleranceRate)
									.setScale(this.RATE_SCALE_TWO, this.ROUNDING_MODE);
						}
						else if ((!isDirectConversion && ((rateType == this.BUY_RATE_TYPE) || (rateType == this.CROSS_RATE_TYPE)))
								|| (isDirectConversion && (rateType == this.SELL_RATE_TYPE)))
						{
							toleranceEquiAmount = new BigDecimal(amount).divide(
									toleranceRate,
										this.RATE_SCALE_TWO,
										this.ROUNDING_MODE);
						}
					}

					if (toleranceEquiAmount != null)
					{
						fxRateJson.put("toleranceEquiAmount", toleranceEquiAmount);
					}
					else
					{
						fxRateJson.put("toleranceEquiAmount", "");
					}

					if (toleranceRate != null)
					{
						BigDecimal tempToleranceRate = toleranceRate.multiply(
								new BigDecimal(1)).setScale(
								this.RATE_SCALE_SEVEN,
									this.ROUNDING_MODE);
						fxRateJson.put("toleranceRate", tempToleranceRate.toString());
					}
					else
					{
						fxRateJson.put("toleranceRate", "");
					}
				}
			}
			else
			{
				fxRateJson.put("boardExchangeRate", "");
			}
		}
		catch (Exception e)
		{
			LOG.error(e.toString());
		}

		return fxRateJson;
	}

}
