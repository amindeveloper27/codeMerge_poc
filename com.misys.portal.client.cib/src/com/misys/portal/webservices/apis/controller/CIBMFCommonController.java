package com.misys.portal.webservices.apis.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.turbine.Turbine;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.misys.portal.cib.common.actions.CReturnVal;
import com.misys.portal.cib.common.actions.MFCommonFunctions;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

import io.swagger.annotations.Api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

@Api(value = "")
@Controller
public class CIBMFCommonController {
	private static final Logger LOG = LoggerFactory.getLogger(CIBMFCommonController.class);

	@Autowired
	OpenApiRunData openApiRunData;

	@PostMapping(value = "/getUnitPrice", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Map<String, Object>> getUnitPrice(@RequestBody Map<String, String> map)
			throws GTPException, IOException {
		GTPRunData data = openApiRunData.getGtpRundata();

		String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
		GTPUser user = (GTPUser) data.getUser();
		if (LogInfoFlag.equalsIgnoreCase("1")) {
			LOG.info("GetUnitPrice - Class Initiated");
		}
		MFCommonFunctions mfc = new MFCommonFunctions();
		String strID = map.get("Fund_mf");
		String bs = "BUY";
		CReturnVal crv;
		try {
			crv = mfc.getFundWorkingDay(strID, bs, user.getLanguage());
		} catch (Exception e1) {
			LOG.info("IO Exception GetUnitPrice");
			e1.printStackTrace();
			throw new IOException("IO Exception");
		}
		String errorMsg = null;
		String MFType_UP = null;
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		String strAvailableFund = null;
		try {
			if (crv.errormessage != null) {
				errorMsg = crv.getErrorMessage().toString();
				strAvailableFund = "";
			} else {
				if (crv.returnval.equalsIgnoreCase("false")) {
					if (LogInfoFlag.equalsIgnoreCase("1")) {
						LOG.info("Selected Fund" + strID + " is not available on the mentioned date ");
					}
					strAvailableFund = crv.returnval;
				} else {
					if (LogInfoFlag.equalsIgnoreCase("1")) {
						LOG.info("Selected Fund" + strID + " is available on the mentioned date ");
					}
					try {
						crv = mfc.getFundNAV(strID, user.getLanguage());
					} catch (Exception e) {
						LOG.info("GetFundNAV" + e.getMessage());
						throw new IOException("Exception GetFundNAV");
					}
					if (crv.errormessage != null) {
						errorMsg = crv.errormessage;
						if (LogInfoFlag.equalsIgnoreCase("1")) {
							LOG.info(errorMsg);
						}
					} else {
						MFType_UP = crv.returnval;
					}
				}
			}
			if (LogInfoFlag.equalsIgnoreCase("1")) {
				LOG.info("-------------Return Values GetUnitPrice -------");
				LOG.info("Fund_Available=" + strAvailableFund);
				LOG.info("MFType_UP=" + MFType_UP);
				LOG.info("error_MSG=" + errorMsg);
				LOG.info("-------------Return Values GetUnitPrice -------");
			}
			resultJSON.put("Fund_Available", strAvailableFund);
			resultJSON.put("MFType_UP", MFType_UP);
			resultJSON.put("error_MSG", errorMsg);
//			resultJSON.put("items", itemsJSONArray);

//			data.getResponse().setHeader("Cache-Control", "max-age=0,no-cache,no-store,post-check=0,pre-check=0");
//			data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
//			data.getTemplateInfo().setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
//					"application/json; charset=utf-8");
//			data.getTemplateInfo().setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
//					resultJSON.toString().getBytes("UTF-8"));
			LOG.debug("Function doperform of class GetUnitPrice is  finished");

			Map<String, Object> responseMap = resultJSON.toMap();
			return new ResponseEntity<>(responseMap, HttpStatus.OK);
		} catch (IOException e) {
			LOG.error(e.getMessage());
			errorMsg = e.getMessage();
			throw new GTPException(e);
		} catch (JSONException e) {
			LOG.error(e.getMessage());
			errorMsg = e.getMessage();
			throw new GTPException(e);
		}
	}

	@PostMapping(value = "/getFundDetails", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Map<String, Object>> getFundDetails(@RequestBody Map<String, String> map)
			throws GTPException, IOException {
		GTPRunData data = openApiRunData.getGtpRundata();

		String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
		if (LogInfoFlag.equalsIgnoreCase("1")) {
			LOG.info("GetFundDetails - Class Initiated");
		}
		GTPUser user = (GTPUser) data.getUser();
		// String CustRef= data
		String strID = map.get("Cust_ref_id");
		String strFundCode = map.get("Fund_mf_sell");
		String bs = "SELL";
		MFCommonFunctions mfc = new MFCommonFunctions();
		CReturnVal crv = null;
		String errorMsg = null;
		String MFType_UP = null;
		String MFType_UH = null;
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		try {
			crv = mfc.getFundWorkingDay(strFundCode, bs, user.getLanguage());
			if (crv.errormessage != null) {
				errorMsg = crv.errormessage;
			} else {
				if (crv.returnval.equalsIgnoreCase("false")) {
					if (LogInfoFlag.equalsIgnoreCase("1")) {
						LOG.info("Selected Fund" + strID + " is not available on the mentioned date ");
					}
					resultJSON.put("MFType_UP", "");
					resultJSON.put("MFType_UH", "");
					resultJSON.put("error_MSG", "Selected Fund Is not available");
					resultJSON.put("valid", false);
//					resultJSON.put("items", itemsJSONArray);
//					data.getResponse().setHeader(
//							"Cache-Control",
//								"max-age=0,no-cache,no-store,post-check=0,pre-check=0");
//					data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
//					data.getTemplateInfo().setTemp(
//							TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
//								"application/json; charset=utf-8");
//					data.getTemplateInfo().setTemp(
//							TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
//								resultJSON.toString().getBytes("UTF-8"));
					LOG.info("Function doperform of class GetUnitDetails is  finished");

					Map<String, Object> responseMap = resultJSON.toMap();
					return new ResponseEntity<>(responseMap, HttpStatus.OK);
				} else {
					if (LogInfoFlag.equalsIgnoreCase("1")) {
						LOG.info("Selected Fund" + strID + " is available on the mentioned date ");
					}

					List<String> fundsDetails = new ArrayList<String>();
					CReturnVal fundInfo = new CReturnVal();
					fundsDetails = mfc.getMFUnitByCustomerNoAndFundCodes(strID, strFundCode);
					if (fundsDetails != null && !fundsDetails.get(0).equals("Error")) {
						fundInfo.setReturnVal(fundsDetails.get(10));
						fundInfo.setErrorMessage(null);
					} else {
						fundInfo.setReturnVal(fundsDetails.get(0));
						fundInfo.setErrorMessage(fundsDetails.get(1));
					}

					crv = fundInfo;

					if (crv.errormessage != null) {
						errorMsg = crv.errormessage;
					} else {
						MFType_UP = mfc.getUnitPriceOnSell(strFundCode, bs);
						MFType_UH = crv.getReturnVal();
					}
					if (LogInfoFlag.equalsIgnoreCase("1")) {
						LOG.info("-------------Return Values GetFundDetails -------");
						LOG.info("MFType_UH=" + MFType_UH);
						LOG.info("MFType_UP=" + MFType_UP);
						LOG.info("error_MSG=" + errorMsg);
						LOG.info("-------------Return Values GetFundDetails -------");
					}
					resultJSON.put("MFType_UP", MFType_UP);
					resultJSON.put("MFType_UH", MFType_UH);
					resultJSON.put("error_MSG", errorMsg);

					if (crv.getReturnVal().equals("Error"))
						resultJSON.put("valid", false);

//					resultJSON.put("items", itemsJSONArray);
//					data.getResponse().setHeader(
//							"Cache-Control",
//								"max-age=0,no-cache,no-store,post-check=0,pre-check=0");
//					data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
//					data.getTemplateInfo().setTemp(
//							TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
//								"application/json; charset=utf-8");
//					data.getTemplateInfo().setTemp(
//							TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
//								resultJSON.toString().getBytes("UTF-8"));
					LOG.info("Function doperform of class GetUnitDetails is  finished");

					Map<String, Object> responseMap = resultJSON.toMap();
					return new ResponseEntity<>(responseMap, HttpStatus.OK);
				}
			}
		} catch (Exception e1) {
			LOG.error("Error in GetFundDetails e1" + e1.getMessage());
			throw new IOException("GetFundDetails Exception");
//			throw new GTPException("GetFundDetails Exception");
		}

		Map<String, Object> fallbackResponse = new HashMap<>();
		fallbackResponse.put("error_MSG", "Unexpected error occurred");
		fallbackResponse.put("valid", false);
		return new ResponseEntity<>(fallbackResponse, HttpStatus.INTERNAL_SERVER_ERROR);

	}
}
