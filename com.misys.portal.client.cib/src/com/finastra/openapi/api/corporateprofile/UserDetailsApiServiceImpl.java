package com.finastra.openapi.api.corporateprofile;

import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang.StringUtils;

import org.apache.turbine.services.pull.RunDataApplicationTool;
import org.json.JSONObject;
import org.json.XML;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finastra.openapi.common.OpenAPIUtil;
import com.finastra.openapi.model.AdditionalField;
import com.finastra.openapi.model.AdditionalFields;
import com.finastra.openapi.model.corporateprofile.Address;
import com.finastra.openapi.model.corporateprofile.Amount;
import com.finastra.openapi.model.corporateprofile.Authorization;
import com.finastra.openapi.model.corporateprofile.ContactInformation;
import com.finastra.openapi.model.corporateprofile.LegalInformation;
import com.finastra.openapi.model.corporateprofile.Preference;
import com.finastra.openapi.model.corporateprofile.UserDetails;
import com.finastra.openapi.model.corporateprofile.UserDetails.StatusEnum;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.finastra.openapi.model.reauthenticationtype.AdditionalFieldsDetails;
import com.misys.portal.common.tools.GTPApplicationData;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.security.GTPGroup;
import com.misys.portal.security.GTPRole;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.security.util.GTPGroupSet;
import com.misys.portal.security.util.GTPRoleSet;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

@Service
public class UserDetailsApiServiceImpl implements UserDetailsApiService
{
	@Autowired
	OpenApiRunData openApiRunData;
	
	private static final String INTERNAL_REQUEST = "INTERNAL";
	private static final String REQUEST_FROM = "REQUEST-FROM";
	private static final String TRUE = "Y";
	
	@Override
	public UserDetails getUserDetails(UserDetails userDetails, GTPUser user, HttpServletRequest request) throws Exception {
			
		GTPRunData data = openApiRunData.getGtpRundata();
		userDetails.setId(user.getName());
		userDetails.setFirstName(user.getFirstName());
		userDetails.setLastName(user.getLastName());
		userDetails.setUserDisplayName(Utils.getFirstNameLastName(user.getFirstName(), user.getLastName(), true));
		userDetails.setStatus(mappedActiveStatus(user.getActvFlag())); 
		LegalInformation legalInformation = new LegalInformation();
		legalInformation.setIdentifier(OpenAPIUtil.getEncodedData(user.getLegalType()));
		legalInformation.setCountry(OpenAPIUtil.getEncodedData(user.getLegalCountry()));
		legalInformation.setNumber(OpenAPIUtil.getEncodedData(user.getLegalNo()));
		userDetails.setLegalinformation(legalInformation);
		userDetails.setCompanyId(String.valueOf(user.getCompanyId()));
		userDetails.setCompanyType(user.getCompanyType());
		Address address = new Address();
		address.setLine1(OpenAPIUtil.getEncodedData(user.getAddress_line_1()));
		address.setLine2(OpenAPIUtil.getEncodedData(user.getAddress_line_2()));
		address.setLine3(OpenAPIUtil.getEncodedData(user.getDom()));
		address.setLine4(OpenAPIUtil.getEncodedData(user.getCountry_sub_div()));
		userDetails.setAddress(address);
		ContactInformation contactInformation = new ContactInformation();
		contactInformation.setEmail(OpenAPIUtil.getEncodedData(user.getEmail()));
		contactInformation.setFax(OpenAPIUtil.getEncodedData(user.getFax()));
		contactInformation.setPhone(OpenAPIUtil.getEncodedData(user.getPhone()));
		userDetails.setContactInformation(contactInformation);
		Preference userPreference = new Preference();
		userPreference.setBaseCurrency(OpenAPIUtil.getEncodedData(user.getCur_code()));
		userPreference.setCorrespondenceLanguage(languageMapping(user.getCorrespondenceLanguage()));
		userPreference.setPreferredLanguage(languageMapping(user.getLanguage()));
		userPreference.setTimezone(OpenAPIUtil.getEncodedData(user.getTimeZone()));
		userDetails.setUserPreferences(userPreference);
		userDetails.setAuthenticationMode(OpenAPIUtil.getEncodedData(user.getReauthMode()));
		userDetails.setReceivePendingNotification(TRUE.equalsIgnoreCase(OpenAPIUtil.getEncodedData(user.getPendingTransNotify())) ? true : false);
		Authorization authorization = new Authorization();
		GTPAccessControlList existingACL = user.getACL();
		GTPGroupSet allGroups = GTPSecurity.getAllGroups();
		Iterator groupItr = allGroups.iterator();
		Entry<String, GTPGroup> groupEntry = (Entry<String, GTPGroup>) groupItr.next();
		GTPGroup currentGroup = groupEntry.getValue();
		GTPRoleSet currentRoleSet = existingACL.getRoles(currentGroup);
		// check potential existing granted roles for this group
		currentRoleSet = existingACL.getRoles(currentGroup);
		// if the user has role(s) for the current group
		if (currentRoleSet != null) {
			for (Iterator roleItr = currentRoleSet.elements(); roleItr.hasNext();) {
				GTPRole currentRole = (GTPRole) roleItr.next();
				authorization.setUserLevel(OpenAPIUtil.getEncodedData(currentRole.getName()));
				Amount amount = new Amount();
				if (currentRole.getLimitAmt() != null) {
					amount.setAmount(OpenAPIUtil.getEncodedData(currentRole.getLimitAmt().toString()));
				}
				if (currentRole.getLimitCurCode() != null) {
					amount.setCurrency(OpenAPIUtil.getEncodedData(currentRole.getLimitCurCode()));
				}
				authorization.setUserLimit(amount);
				authorization.setUserLevel(currentRole.getName());
			}
			userDetails.setAuthorization(authorization);
		}
		if(INTERNAL_REQUEST.equals(request.getHeader(REQUEST_FROM)))
		{ 
		com.finastra.openapi.model.reauthenticationtype.AdditionalFields additionalFields = new com.finastra.openapi.model.reauthenticationtype.AdditionalFields();
        String lastLoginDuration = (String) user.getPerm("login_duration") ;
        String failed_attempts = (user.getPerm("failed_attempts") == null) ? "0" : (String)user.getPerm("failed_attempts");
        String unsucessfullLastLoginTime = (String)user.getPerm("last_failed_login");        
        additionalFields.add(new AdditionalFieldsDetails().name("unsucessfullLastLoginTime").value(unsucessfullLastLoginTime));
        additionalFields.add(new AdditionalFieldsDetails().name("LoginAtempts").value( String.valueOf(failed_attempts)));
        additionalFields.add(new AdditionalFieldsDetails().name("lastLoginDuration").value(lastLoginDuration));
			RunDataApplicationTool tool= new  GTPApplicationData();
			tool.refresh(data);
		userDetails.setUserLastLoginDateTime(((GTPApplicationData) tool).getLastLogin());
		userDetails.setParentBankShortName(user.getOwnerBankAbbvname());
		userDetails.setUserId(user.getIdAsString());
		userDetails.setAdditionalFields(additionalFields);
		}
		
		return userDetails;
	}
	
	private StatusEnum mappedActiveStatus(String code)
	{
		switch (code)
		{
			case "A":
				return UserDetails.StatusEnum.ACTIVE;
			case "I":
				return UserDetails.StatusEnum.INACTIVE;
			case "L":
				return UserDetails.StatusEnum.LOCKED;
		}
		return null;
	}
	
	private String languageMapping(String lang) {
		switch(lang) {
		case "en":
			return "EN-UK";
		case "us":
			return "EN-US";
		case "fr":
			return "FR";
		case "ar":
			return "AR";
		default:
			return StringUtils.EMPTY;
		}
	}
	
}
