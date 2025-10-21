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
import com.misys.portal.cib.common.actions.GetAdviseAndSwiftConfirmation;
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
public class CIBCommonController {
	private static final Logger LOG = LoggerFactory.getLogger(CIBMFCommonController.class);

	@Autowired
	OpenApiRunData openApiRunData;

	@PostMapping(value = "/getAdvices", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Map<String, Object>> getAdvices(@RequestBody Map<String, String> map)
			throws GTPException, IOException {
		GTPRunData data = openApiRunData.getGtpRundata();
		LOG.debug("Function getAdvices is  started");
		String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
		GTPUser user = (GTPUser) data.getUser();
		if (LogInfoFlag.equalsIgnoreCase("1")) {
			LOG.info("getAdvices - Class Initiated");
		}
		
		String refId = map.get("refId");
		String adviceType = map.get("adviceType");
		String adviceResponse = null;
		GetAdviseAndSwiftConfirmation advices = new GetAdviseAndSwiftConfirmation();
		try {
			adviceResponse = advices.GetAdviseAndSwiftConfirmationXml(refId, adviceType, user);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		JSONObject resultJSON = new JSONObject();
		new JSONObject();
		try {
			
			
			resultJSON.put("adviceData", adviceResponse);
			LOG.debug("Function getAdvices is  finished");

			Map<String, Object> responseMap = resultJSON.toMap();
			return new ResponseEntity<>(responseMap, HttpStatus.OK);
		} catch (JSONException e) {
			LOG.error(e.getMessage());
			e.getMessage();
			throw new GTPException(e);
		}
	}
}
