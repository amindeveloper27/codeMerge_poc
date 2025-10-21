package com.misys.portal.common.ajax.actions;

import java.util.List;
import org.apache.commons.lang.StringUtils;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.misys.portal.client.common.tools.ClientUtils;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPSecurityException;
import com.misys.portal.product.common.ValidationStep;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
 * This class returns list of inputer,authorizers and releaser
 * 
 */
public class CIBGetValidationUsersList extends AjaxAction
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBGetValidationUsersList.class);

	private static final String LOCALISATION_PREFIX = "VALIDATION_STEP_";

	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.common.ajax.actions.AjaxAction#doPerform(org.apache.turbine.util.RunData)
	 */
	public void doPerform(RunData data) throws Exception
	{
		LOG.info("Invoking: GetValidationUsersList ajax action.");
		GTPUser currentUser = ((GTPUser) data.getUser());
		String language = currentUser.getLanguage();
		String refId = data.getParameters().getString("refId");
		String tnxId = data.getParameters().getString("tnxId");
		String productCode = data.getParameters().getString("productCode");
		JSONObject json = new JSONObject();
		JSONArray jsonArr = new JSONArray();
		if (!GTPSecurityCheck.checkProductContext(data, refId, productCode, tnxId, true))
		{
			throw new GTPSecurityException("Action not authorized");
		}
		// object file
		TransactionProductFile tnxFile = ProductFactory.newTransactionProductFile(productCode);
		// retrieve values from file
		tnxFile.retrieveFileFromTnx(refId, tnxId);
		List<ValidationStep> validationSteps = tnxFile.getValidationSteps();
		JSONObject jsonObj = null;
		for (ValidationStep validationStep : validationSteps)
		{
			GTPUser validatorUser = Utils.retrieveUserData(validationStep.getUser_id().getValue());
			String status = validationStep.getStatus().getValue();
			validationStep.getAction().getValue();
			// Check if user belongs to current Company
			if (validatorUser.getCompanyId() == currentUser.getCompanyId())
			{
				jsonObj = auditTrailUser(
						currentUser,
							language,
							validationStep,
							validatorUser,
							LOCALISATION_PREFIX + status);
				if (jsonObj != null)
				{
					jsonArr.put(jsonObj);
				}
			}
		}

		ObjectData FileObjData = tnxFile.getProduct().getObjectData();
		
		BulkField neyelevel1userid = FileObjData.getField("n_eye_level1_user_id");
		BulkField neyelevel1useractions =FileObjData.getField("n_eye_level1_user_actions");
		BulkField neyelevelauthdate = FileObjData.getField("n_eye_level_auth_date");
		
		if(neyelevel1userid != null)
		{
			String[] nEyeUser = null;
			String[] nEyeUserAction = null;
			String[] nEyeAuthDate = null;
			
			nEyeUser = neyelevel1userid.getStringValue().split(";");
			nEyeUserAction = neyelevel1useractions.getStringValue().split(";");
			nEyeAuthDate = neyelevelauthdate.getStringValue().split(";");
			ClientUtils clientutils = new ClientUtils();
			
			for(int i = 0; i < nEyeUser.length;i++)
			{
				
				GTPUser validatorUser = Utils.retrieveUserData(Integer.parseInt(nEyeUser[i]));
				String status = clientutils.GetUserActionForV3(nEyeUserAction[i], currentUser.getLanguage());
				String validationStepDate = clientutils.GetDateFromLongDate(nEyeAuthDate[i], currentUser.getLanguage());

				// Check if user belongs to current Company
				if(!StringUtils.isEmpty(validatorUser.getName()))
				{
					if (validatorUser.getCompanyId() == currentUser.getCompanyId())
					{
						jsonObj = auditTrailUserForV3(
								currentUser,
									language,
									validationStepDate,
									validatorUser,
									status,
									"");
						if (jsonObj != null)
						{
							jsonArr.put(jsonObj);
						}
					}
				}
				else
				{
					jsonObj = auditTrailUserForV3(
							currentUser,
								language,
								validationStepDate,
								null,
								status,
								nEyeUser[i]);
					if (jsonObj != null)
					{
						jsonArr.put(jsonObj);
					}
				}
			}
		}
		
		json.put("items", jsonArr);
		// Prevent cache
		data.getResponse()
				.setHeader("Cache-Control", "max-age=0,no-cache,no-store,post-check=0,pre-check=0");
		data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
		data.getTemplateInfo()
				.setTemp(
						TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
							"application/json; charset=utf-8");
		data.getTemplateInfo()
				.setTemp(
						TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
							json.toString().getBytes("UTF-8"));
	}

	/**
	 * add a user to the list of users who performed an action on a transaction
	 */
	private JSONObject auditTrailUser(GTPUser currentUser, String language,
			ValidationStep validationStep, GTPUser validatorUser, String role) throws JSONException
	{
		String label = Localization.getGTPString(language, role);
		if (!StringUtils.isEmpty(label))
		{
			JSONObject jsonObj = new JSONObject();
			jsonObj.put(
					"FULL_NAME",
						Utils.getFirstNameLastName(
								validatorUser.getFirstName(),
									validatorUser.getLastName(),
									false));
			jsonObj.put(
					"DATE",
						Utils.transformNiceDate(
								validationStep.getValidation_dttm().getValue(),
									currentUser,
									"MEDIUM",
									"FULL"));
			jsonObj.put("DESCRIPTION", label);
			return jsonObj;
		}
		return null;
	}

	private JSONObject auditTrailUserForV3(GTPUser currentUser, String language,
			String validationStepDate, GTPUser validatorUser, String role, String UserIdV3) throws JSONException
	{
		//String label = Localization.getGTPString(language, role);
		if (!StringUtils.isEmpty(role))
		{
			JSONObject jsonObj = new JSONObject();
			
			if(validatorUser != null)
			{
				jsonObj.put("FULL_NAME", validatorUser.getLastName() + " " + validatorUser.getFirstName());
			}
			else
			{
				jsonObj.put("FULL_NAME", UserIdV3);				
			}
			
			jsonObj.put("DATE",validationStepDate);
			jsonObj.put("DESCRIPTION", role);
			return jsonObj;
		}
		return null;
	}
}
