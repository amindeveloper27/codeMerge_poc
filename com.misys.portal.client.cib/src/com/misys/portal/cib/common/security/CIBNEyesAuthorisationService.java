package com.misys.portal.cib.common.security;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.CurrencyField;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.currency.RateNotFoundException;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPAuthorisation;
import com.misys.portal.common.security.GTPAuthorisationService;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.NextAuthoriser;
import com.misys.portal.product.common.ValidationStep;
import com.misys.portal.product.services.StopoverService;
import com.misys.portal.product.util.Product;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPRole;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.security.util.GTPRoleSet;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.systemfeatures.authorisation.AuthorisationFile;
import com.misys.portal.systemfeatures.authorisation.Level;
import com.misys.portal.systemfeatures.common.StaticAccount;
import com.misys.portal.systemfeatures.entity.EntityFile;

/**
 * N-eyes authorisation service
 * <p>
 * <b>2 modes are supported</b>
 * <p>
 * <b>SEQUENTIAL MODE</b><br>
 * The service compares the expected sequence of authorisers defined by a line with the sequence of users
 * that have already submitted the transaction plus the current user<br>
 * The implementation goes backward and only test the same number of authorisers as defined in the matrix
 * line
 * <p>
 * Exemples:<br>
 * <table>
 * <tr>
 * <td><b>MatrixLine</b></td>
 * <td><b>PreviousAuthorisers</b></td>
 * <td><b>CurrentUser</b></td>
 * <td><b>Result</b></td>
 * <td><b>Comment</b></td>
 * </tr>
 * <tr>
 * <td>A -> B -> C</td>
 * <td>D, B, A, B</td>
 * <td>C</td>
 * <td>Authorised</td>
 * <td>D and B are ignored because the matrix line length is only 3</td>
 * </tr>
 * <tr>
 * <td>A -> B -> C</td>
 * <td>A, B, D</td>
 * <td>C</td>
 * <td>Not Authorised</td>
 * <td>D breaks the sequence, A and B have to validate again in the same order</td>
 * </tr>
 * </table>
 * <p>
 * <b>NON SEQUENTIAL MODE</b><br>
 * The service checks the current user and previous authorisers all appear in the matrix line whatever
 * the order.
 * <p>
 * Exemples:<br>
 * <table>
 * <tr>
 * <td><b>MatrixLine</b></td>
 * <td><b>PreviousAuthorisers</b></td>
 * <td><b>CurrentUser</b></td>
 * <td><b>Result</b></td>
 * <td><b>Comment</b></td>
 * </tr>
 * <tr>
 * <td>A, C, A</td>
 * <td>D, A, B, A, B</td>
 * <td>C</td>
 * <td>Authorised</td>
 * <td>2 users A and 1 user C exist for this transaction</td>
 * </tr>
 * <tr>
 * <td>A, C, A</td>
 * <td>A, B, D</td>
 * <td>C</td>
 * <td>Not Authorised</td>
 * <td>1 user A is still missing</td>
 * </tr>
 * </table>
 * <p>
 * <b>IMPORTANT</b><br>
 * Whatever the sequence mode, the service does not allow the same user to authorise the transaction more
 * than once.
 * <p>
 * Exemple:<br>
 * <table>
 * <tr>
 * <td><b>MatrixLine</b></td>
 * <td><b>PreviousAuthorisers</b></td>
 * <td><b>CurrentUser</b></td>
 * <td><b>Result</b></td>
 * <td><b>Comment</b></td>
 * </tr>
 * <tr>
 * <td>A, C, A</td>
 * <td>Joe (A), Mark (C)</td>
 * <td>Joe (A)</td>
 * <td>Not Authorised</td>
 * <td>Joe cannot authorise the transaction twice</td>
 * </tr>
 * </table>
 * <p>
 * <b>AMOUNT VALIDATION</b><br>
 * When a matching line is found, either the transaction amount or the principal amount of the
 * transaction is compared against the limit defined by the matrix line.<br>
 * Counter amount is computed if the transaction currency and limit currency are different
 */
public class CIBNEyesAuthorisationService extends TurbineBaseService implements GTPAuthorisationService
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBNEyesAuthorisationService.class);

	public static final String DATE_TIME_FORMAT = "yyyy-MM-dd";

	private static final String PRE_APPROVED_STATUS = "pre_approved_status";

	private static final List<String> PABExcludedProducts = Arrays.asList(new String[]
	{ BusinessCodes.N047_INTERNAL_TRANSFER, BusinessCodes.N047_BILLP, BusinessCodes.N047_BILLS,
			BusinessCodes.N047_COCQI, BusinessCodes.N047_COCQS, BusinessCodes.N047_CQBKR,
			BusinessCodes.N047_TRADE_INTERNAL_TRANSFER, BusinessCodes.N047_TRADE_OUTGOING_TRANSFER,
			ClientConstants.N047_MUTUAL_FUND, ClientConstants.N047_CREDIT_CARD});

	private static final List<String> PAB_FSCM_ExcludedProducts = Arrays.asList(new String[]
	{ BusinessCodes.N047_IN_BULK_FINANCING, BusinessCodes.N047_IP_BULK_FINANCING,
			BusinessCodes.N047_IP_BULK_REPAYMENT, BusinessCodes.N047_IN_BULK_REPAYMENT});
	/**
	 * AuthorizationResultObject class to handle Authorization Status and Sub Transaction Status Code
	 */
	public class AuthorizationResultObject
	{

		private String authorisationStatus;

		private String newSubTnxStatCode;

		public AuthorizationResultObject(String authorisationStatus, String newSubTnxStatCode)
		{
			super();
			this.authorisationStatus = authorisationStatus;
			this.newSubTnxStatCode = newSubTnxStatCode;
		}

		public String getAuthorisationStatus()
		{
			return this.authorisationStatus;
		}

		public String getNewSubTnxStatCode()
		{
			return this.newSubTnxStatCode;
		}

		public void setAuthorisationStatus(String authorisationStatus)
		{
			this.authorisationStatus = authorisationStatus;
		}

		public void setNewSubTnxStatCode(String newSubTnxStatCode)
		{
			this.newSubTnxStatCode = newSubTnxStatCode;
		}
	}

	/**
	 * This class represents Matrix in the database
	 */
	protected class Matrix
	{

		public List<AuthorisationFile> lines = new ArrayList<>();

		public Matrix()
		{
			super();
		}

		public AuthorisationFile getLine(int aMatrixId)
		{
			for (AuthorisationFile line : this.lines)
			{
				if (line.getAuthorisation().getMatrix_id().getValue() == aMatrixId)
				{
					return line;
				}
			}
			return null;
		}
	}

	/**
	 * This class represents a User that has previously submitted a transaction
	 */
	protected class ValidationStepUser implements Comparable<ValidationStepUser>
	{

		public int userId;

		public int validationNo;

		public int roleId;

		/**
		 * Constructor
		 */
		public ValidationStepUser()
		{
			super();
		}

		public int compareTo(ValidationStepUser aUser)
		{
			return this.validationNo - aUser.validationNo;
		}

		/**
		 * @see java.lang.Object#equals(java.lang.Object)
		 */
		@Override
		public boolean equals(Object object)
		{
			if (object != null && this.getClass() != object.getClass())
			{
				return false;
			}
			return (this.compareTo((ValidationStepUser) object) == 0);
		}

		/**
		 * @see java.lang.Object#hashCode()
		 */
		@Override
		public int hashCode()
		{
			return this.validationNo;
		}

		@Override
		public String toString()
		{
			return ("( " + this.validationNo + ',') + this.userId + "," + this.roleId + " )";
		}
	}

	public List<NextAuthoriser> getNextAuthorisers(TransactionProductFile file) throws GTPException
	{
		String refId = file.getRef_id().getValue();
		String tnxId = file.getTnx_id().getValue();
		LOG.debug(
				"[MATRIX] - About to check next authorisers for the transaction: "
						+ refId
							+ '/'
							+ tnxId);
		List<NextAuthoriser> listOfNextAuthorisers = new ArrayList();
		Set<String> transactionNextPermissions = new HashSet<>();
		String subTnxStatCode = file.getSub_tnx_stat_code().getValue();
		Set<String> listOfPreviousUsers = new TreeSet<>();
		int companyId = file.getCompany_id().getValue();
		GTPCompany company = GTPSecurity.getCompany(companyId);
		// Check if verifier is required
		if (BusinessCodes.N015_PENDING_VERIFY.equals(subTnxStatCode))
		{
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - the transaction: "
								+ refId
									+ '/'
									+ tnxId
									+ "needs verifier with permission "
									+ getPermission(file, "verify"));
			}
			transactionNextPermissions.add(getPermissionID(getPermission(file, "verify")));
		}
		else if (BusinessCodes.N015_PENDING_SEND.equals(subTnxStatCode))
		{
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - the transaction: "
								+ refId
									+ '/'
									+ tnxId
									+ "Needs sender with permission "
									+ getPermission(file, "send"));
			}
			transactionNextPermissions.add(getPermissionID(getPermission(file, "send")));
		}
		else if (BusinessCodes.N015_PENDING_AUTHORISE.equals(subTnxStatCode))
		{
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - Checking the next set of authorisers for the transaction: "
								+ refId
									+ '/'
									+ tnxId);
			}
			// Get the earlier authorisers
			Set<ValidationStepUser> authorisers = getAuthorisers(
					file,
						file.getMain_bank_abbv_name().getValue(),
						company.getType(),
						false);
			// Load the Authorization matrix
			Matrix matrix = loadMatrix(
					file.getCompany_id().getValue(),
						file.getProduct_code().getValue(),
						file.getSub_product_code() == null ? null
								: file.getSub_product_code().getValue(),
						file.getAccount() == null ? null : file.getAccount().getValue(),
						file.getTnx_type_code().getValue(),
						file.getEntity() == null ? null : file.getEntity().getValue(),
						company.getType(),
						file.getSub_tnx_type_code().getValue(),
						file.get_product_type_code() == null ? null
								: file.get_product_type_code().getValue(),
						file.retrieveTenorTypeCode(
								DefaultResourceProvider.LANGUAGE,
									file.calculateTenorDays()));
			Set<String> matrixLinePreviousAuthoriser = new TreeSet<>();
			// Iterate through the different matrix lines
			for (Iterator<AuthorisationFile> ite = matrix.lines.iterator(); ite.hasNext();)
			{
				AuthorisationFile line = ite.next();
				matrixLinePreviousAuthoriser = new TreeSet<>();
				// Continue if the matrix line is not applicable
				if (!compareAmount(file, line))
				{
					continue;
				}
				// Get the levels required to validate the transaction with the matrix line
				ArrayList<String> matrixLineRoles = new ArrayList<>(line.getLevels().size());
				for (Level level : line.getLevels())
				{
					matrixLineRoles.add(level.role_id.getStringValue());
				}
				// Get the levels of the users who have already authorised the transaction and remove
				// from list
				for (ValidationStepUser levelUser : authorisers)
				{
					String authoriserRoleId = String.valueOf(levelUser.roleId);
					if (BusinessCodes.N034_YES.equals(line.getAuthorisation().sequential.getValue()))
					{
						// Sequence does matter
						if (!matrixLineRoles.isEmpty()
								&& authoriserRoleId.equals(matrixLineRoles.get(0))
									&& (matrixLinePreviousAuthoriser
											.add(String.valueOf(levelUser.userId))))
						{
							matrixLineRoles.remove(authoriserRoleId);
						}
					}
					else
					{
						if (matrixLineRoles.contains(authoriserRoleId)
								&& matrixLinePreviousAuthoriser.add(String.valueOf(levelUser.userId)))
						{
							matrixLineRoles.remove(authoriserRoleId);
						}
					}
				}
				if (BusinessCodes.N034_YES.equals(line.getAuthorisation().sequential.getValue())
						&& !matrixLineRoles.isEmpty())
				{
					// Retain the 1st level only as it is the next one needed in a sequential matrix
					matrixLineRoles.subList(1, matrixLineRoles.size()).clear();
				}
				if (LOG.isDebugEnabled())
				{
					LOG.debug(
							"[MATRIX] - the transaction: "
									+ refId
										+ '/'
										+ tnxId
										+ "Needs approval from the users with roleids: "
										+ matrixLineRoles.toString()
										+ " for matrix id:"
										+ line.getAuthorisation().getMatrix_id());
				}
				transactionNextPermissions.addAll(matrixLineRoles);
				listOfPreviousUsers.addAll(matrixLinePreviousAuthoriser);
				continue;
			}
		}
		else
		{
			// shouldn't be the case
			LOG.warn(
					"[MATRIX] - the transaction: "
							+ refId
								+ '/'
								+ tnxId
								+ " is not in a valid state in retrieve unsigned ");
		}
		if (LOG.isDebugEnabled())
		{
			LOG.debug(
					"[MATRIX] - the transaction: "
							+ refId
								+ '/'
								+ tnxId
								+ "Needs approval from the users with roleids/permissions: "
								+ transactionNextPermissions.toString());
		}
		// If authorise own transaction is disabled, the input user should be marked as a previous_user
		GTPCompany fileCompany = GTPSecurity.getCompany(file.getCompany_id().getValue());
		if (!isAuthoriseOwnTransactionEnabled(fileCompany, file))
		{
			listOfPreviousUsers.add(file.getInp_user_id().getStringValue());
		}
		StringBuilder previousUsers = new StringBuilder();
		if (listOfPreviousUsers.size() > 0)
		{
			for (String previousUser : listOfPreviousUsers)
			{
				previousUsers.append("[").append(previousUser).append("]");
			}
		}
		// Now
		Timestamp currentTime = new Timestamp(System.currentTimeMillis());
		// Create a list of next authorisers transactionNextPermissions list cannot be empty as the
		// unsigned transactions will always be waiting for some authoriser's permission
		for (String permission : transactionNextPermissions)
		{
			NextAuthoriser newNextAuthoriser = new NextAuthoriser();
			newNextAuthoriser.getRef_id().setValue(refId);
			newNextAuthoriser.getTnx_id().setValue(tnxId);
			newNextAuthoriser.getProduct_code().setValue(file.getProduct_code().getValue());
			newNextAuthoriser.getCompany_id().setValue(file.getCompany_id().getValue());
			newNextAuthoriser.getBrch_code().setValue(file.getBrch_code().getValue());
			newNextAuthoriser.getProduct_code().setValue(file.getProduct_code().getValue());
			newNextAuthoriser.getRole_alias().setValue(permission);
			newNextAuthoriser.getMain_bank().setValue(file.getMain_bank_abbv_name().getValue());
			newNextAuthoriser.getCtl_dttm().setValue(currentTime);
			if (previousUsers.length() > 0)
			{
				newNextAuthoriser.getPrevious_users().setValue(previousUsers.toString());
			}
			listOfNextAuthorisers.add(newNextAuthoriser);
		}
		return listOfNextAuthorisers;
	}

	/**
	 * Check the current user has the required permission, for the given group. <br>
	 *
	 * @return true if the user has the authorisation, false if not
	 */
	public GTPAuthorisation hasSignPermission(String mode, GTPAccessControlList userACL, GTPUser user,
			TransactionProductFile file) throws GTPException
	{
		LOG.info(
				"[MATRIX] - About to check authorisation matrix for the user: "
						+ user.getId()
							+ " and the  transaction: "
							+ file.getRef_id()
							+ '/'
							+ file.getTnx_id());
		if (LOG.isDebugEnabled())
		{
			LOG.debug(
					"[MATRIX] - About to check authorisation matrix for the user: "
							+ user.getId()
								+ " and the  transaction: "
								+ file.getRef_id()
								+ '/'
								+ file.getTnx_id());
		}
		// Recurring flag to set status as Recurring or Sent if authorised
		BulkField recurField = file.getProduct().getObjectData().getField("recurring_payment_enabled");
		boolean isRecurring = (recurField != null)
				&& BusinessCodes.N034_YES.equals(recurField.getStringValue());
		// Customer or Bank
		String companyType = user.getCompanyType();
		// Retrieve the current group of the transaction
		String group = getGroup(file, companyType);
		// Retrieve the authorisation level for the current user and current group
		int userAuthLevel = -1;
		GTPRoleSet g;
		try
		{
			g = userACL.getRoles(GTPSecurity.getGroup(group));
		}
		catch (DataBackendException | UnknownEntityException e)
		{
			LOG.error("error in retrieving Role", e);
			throw new GTPException(e);
		}
		if (g != null)
		{
			for (Iterator<GTPRole> iteRole = g.elements(); iteRole.hasNext() && (userAuthLevel < 0);)
			{
				GTPRole role = iteRole.next();
				if (BusinessCodes.N052_LEVEL.equals(role.getType()))
				{
					userAuthLevel = role.getId();
				}
			}
		}
		// User does not have an authorisation level, he cannot authorise the transaction
		if (userAuthLevel < 0)
		{
			LOG.info(
					"[MATRIX] - the user: "
							+ user.getId()
								+ " is not authorised to submit the transaction because he doesn't have an authorisation level in the context of the group: "
								+ group);
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - the user: "
								+ user.getId()
									+ " is not authorised to submit the transaction because he doesn't have an authorisation level in the context of the group: "
									+ group);
			}
		}
		else
		{
			LOG.info(
					"[MATRIX] - the user: "
							+ user.getId()
								+ " has the authorisation level: "
								+ userAuthLevel
								+ " in the context of the group: "
								+ group);
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - the user: "
								+ user.getId()
									+ " has the authorisation level: "
									+ userAuthLevel
									+ " in the context of the group: "
									+ group);
			}
		}
		// Load the Authorization matrix
		LOG.info("[MATRIX] - Loading the Authorization matrix...");
		Matrix matrix = loadMatrix(
				user.getCompanyId(),
					file.getProduct_code().getValue(),
					file.getSub_product_code() == null ? null : file.getSub_product_code().getValue(),
					file.getAccount() == null ? null : file.getAccount().getValue(),
					file.getTnx_type_code().getValue(),
					file.getEntity() == null ? null : file.getEntity().getValue(),
					companyType,
					file.getSub_tnx_type_code().getValue(),
					file.get_product_type_code() == null ? null
							: file.get_product_type_code().getValue(),
					file.retrieveTenorTypeCode(user.getLanguage(), file.calculateTenorDays()));
		ValidationStepUser[] authoriserArray;
		// If the current user submits from DRAFT, ignore all previous authorisers
		if (BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
		{
			LOG.info("[MATRIX] - ignore previous users");
			if (LOG.isDebugEnabled())
			{
				LOG.debug("[MATRIX] - ignore previous users");
			}
			authoriserArray = new ValidationStepUser[0];
		}
		else
		{
			Set<ValidationStepUser> authorisers = null;
			// For every previous authorizers, retrieve the authorization level for the current group
			if (DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW)
			{
				authorisers = getAuthorisers(file, group, companyType, true);
			}
			else
			{
				authorisers = getAuthorisers(file, group, companyType, false);
			}
			LOG.info("[MATRIX] - previous users for the transaction are : " + authorisers);
			if (LOG.isDebugEnabled())
			{
				LOG.debug("[MATRIX] - previous users for the transaction are : " + authorisers);
			}
			// Transform into array
			authoriserArray = authorisers.toArray(new ValidationStepUser[authorisers.size()]);
		}
		GTPAuthorisation authorisation;
		if (GTPSecurity.isBank(user))
		{
			LOG.info("[MATRIX] - checking for Bank user authorization...");
			authorisation = hasBankSignPermission(user, file, userAuthLevel, matrix, authoriserArray);
		}
		else
		{
			boolean isUserSender = false;
			boolean isUserVerifier = false;
			String sendPermission = getPermission(file, "send");
			String verifyPermission = getPermission(file, "verify");
			if (StringUtils.isEmpty(file.getEntity().getValue()) || StringUtils.isBlank(file.getEntity().getValue()))
			{
				isUserSender = GTPSecurityCheck.hasPermission(userACL, sendPermission, group);
				isUserVerifier = GTPSecurityCheck.hasPermission(userACL, verifyPermission, group);
			}
			else
			{
				// consider the entity context permission
				String entityGroup = file.getCompany_name().getStringValue()
						+ '/'
							+ file.getEntity().getStringValue();
				Entity entity = user.getEntity(file.getEntity().getStringValue());
				GTPAccessControlList entityAcl = EntityFile.getACL(
						entity.getEntity_id().getStringValue(),
							entity.getCompany_abbv_name().getStringValue(),
							entity.getCompany_id().getStringValue(),
							entity.getAbbv_name().getStringValue());
				// if user is not a sender at the userentityrole level checking that use is a sender at
				// usercompany role level and entity role has this permission
				LOG.info(
						"[MATRIX] - if user is not a sender at the userentityrole level checking that use is a sender at"
								+ " usercompany role level and entity role has this permission");
				isUserSender = entityAcl.hasPermission(sendPermission, entityGroup)
						&& GTPSecurityCheck.hasPermission(userACL, sendPermission, entityGroup);
				isUserVerifier = entityAcl.hasPermission(verifyPermission, entityGroup)
						&& GTPSecurityCheck.hasPermission(userACL, verifyPermission, entityGroup);
			}
			LOG.info("[MATRIX] - checking for Customer user authorization...");
			Matrix tempMatrix = new Matrix();
			if(file instanceof FundTransferFile) {
				if(file.getSub_product_code().getValue().equals("BILLS") && file.getProduct_code().getValue().equals("FT")) {
				for (AuthorisationFile line : matrix.lines) {
					String authProductCode = line.getAuthorisation().getProduct_code().getValue();
					String authSubProductCode = line.getAuthorisation().getSub_product_code().getValue();
					String tnxProductCode = file.getSub_product_code().getValue();
					String tnxSubProductCode = file.getProduct_code().getValue();
					if(authProductCode.equals("FT") && authProductCode.equals(tnxProductCode)
							&& authSubProductCode.equals("BILLS") && authSubProductCode.equals(tnxSubProductCode)) {
						tempMatrix.lines.add(line);	
					}	
				}
				matrix = tempMatrix;
				}
				
			}
			authorisation = hasCustomerSignPermission(
					user,
						userACL,
						file,
						isRecurring,
						userAuthLevel,
						matrix,
						authoriserArray,
						isUserSender,
						isUserVerifier);
			if (authorisation.isAuthorised()
					&& ((file.getProduct_code().getValue().equals(BusinessCodes.N001_FT)
							&& comparePAB(file, user))
							|| (file.getProduct_code().getValue().equals(BusinessCodes.N001_BK)
									&& comparePABBulk(file, user))))
			{
				file.getSub_tnx_stat_code().setValue(BusinessCodes.N015_PENDING_SEND);
				authorisation.setAuthorise(false);

			}
		}
		return authorisation;
	}

	/**
	 * Method is private to discourage creating a customer Service from another customer Service
	 *
	 * @return Verify or Send permission
	 */
	private String getPermission(TransactionProductFile file, String suffix)
	{
		String permission = null;
		if (file.getSub_product_code().getValue() != null)
		{
			if (null == permission)
			{
				permission = file.getProduct_code().getValue().toLowerCase()
						+ '_'
							+ file.getSub_product_code().getValue().toLowerCase()
							+ '_'
							+ suffix;
			}
		}
		else
		{
			permission = file.getProduct_code().getValue().toLowerCase() + '_' + suffix;
		}
		return permission;
	}

	/**
	 * The following method checks for the stopover functionality applicable for a particular Transaction
	 *
	 * @return N015_STOPOVER or N015_SENT
	 */
	private String getSubTransactionStatCode(GTPUser user, TransactionProductFile file)
			throws GTPException
	{
		StopoverService stopOverService = null;
			try
			{
				if (LOG.isDebugEnabled())
				{
					LOG.debug("[STOPOVER] - Trying to verify if the transaction needs a stopover.");
				}
				if (BusinessCodes.N001_LN.equals(file.getProduct_code().getValue())
						|| (BusinessCodes.N001_BK.equals(file.getProduct_code().getValue())
								&& BusinessCodes.N047_BK_LOAN_REPRICING
										.equals(file.getSub_product_code().getValue())))
				{
					stopOverService = (StopoverService) TurbineServices.getInstance()
							.getService(StopoverService.LOAN_SERVICE_NAME);
				}
				else
				{
					stopOverService = (StopoverService) TurbineServices.getInstance()
							.getService(StopoverService.SERVICE_NAME);
				}
				boolean needStop = stopOverService.isStopoverTransaction(file);
				if (LOG.isDebugEnabled())
				{
					LOG.debug("[STOPOVER] - The result of the verification is: " + needStop);
				}
				return needStop ? BusinessCodes.N015_STOPOVER : BusinessCodes.N015_SENT;
			}
			catch (Exception e)
			{
				LOG.error("Unable to verify if the transaction needs a stopover", e);
				throw new GTPException(e);
			}

	}

	/**
	 * Returns if the inputter of a transaction is not allowed to authorise it.
	 *
	 * @param user
	 * @param file
	 * @return <code>true</code> if authorize_own_transaction option is disabled and input user is same
	 *         as logged in user, <code>false</code> otherwise
	 * @throws GTPException
	 */
	protected boolean cannotAuthorizeOwnTransaction(GTPUser user, TransactionProductFile file)
			throws GTPException
	{
		// cannotAuthorizeOwnTransaction is applicable only for customer side . not in the bank side.
		if (((user.getCompanyType()).equals(BusinessCodes.N010_BANK))
				|| (user.getCompanyType()).equals(BusinessCodes.N010_BANK_GROUP))
		{
			return false;
		}
		// default is false
		boolean authorizeOwnTransactionProperty = false;
		GTPCompany userCompany = GTPSecurity.getCompany(user.getCompany(), user.getCompanyType());
		authorizeOwnTransactionProperty = isAuthoriseOwnTransactionEnabled(userCompany, file);
		// If current user is the input user of the file, return true if authorize_own_transaction is
		// disabled and input user is same as logged in user.
		return ((file.getInp_user_id().getValue() == null)
				|| ((file.getInp_user_id().getValue() != null)
						&& file.getInp_user_id().getValue().equals(user.getId())))
				&& !authorizeOwnTransactionProperty;
	}

	/**
	 * Check the limits of the user
	 *
	 * @param user
	 * @param userACL
	 * @param file
	 * @param status
	 * @return true, if the user can release it
	 */
	protected boolean checkLimits(GTPUser user, GTPAccessControlList userACL,
			TransactionProductFile file, AuthorizationResultObject status)
	{
		boolean isValid = true;
		if (!checkUserDailyLimit(user, userACL, file))
		{
			// Transaction is waiting for an authoriser who can release it
			status.setNewSubTnxStatCode(BusinessCodes.N015_PENDING_AUTHORISE);
			status.setAuthorisationStatus(BusinessCodes.N078_DAILY_LIMIT_EXCEEDED);
			isValid = false;
		}
		return isValid;
	}

	/**
	 * @return true if the list of authorisers matches the required matrix levels to authorise the
	 *         transaction
	 */
	protected boolean checkNonSequentialFrom(ArrayList<Integer> line, ValidationStepUser[] authorisers,
			GTPUser user, int userAuthLevel)
	{
		int authorisersSize = authorisers.length;
		// Check if number of authorisers + current user matches the expected number of levels
		if ((authorisersSize + 1) < line.size())
		{
			LOG.info(
					"[MATRIX] - ignore line, expected authorisers: "
							+ line.size()
								+ ", transaction + current user: "
								+ authorisersSize
								+ 1);
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - ignore line, expected authorisers: "
								+ line.size()
									+ ", transaction + current user: "
									+ authorisersSize
									+ 1);
			}
			return false;
		}
		List<Integer> matchedUsers = new ArrayList<>();
		// check if the current user is one among the expected authorisers
		if (!line.contains(userAuthLevel))
		{
			LOG.info(
					"[MATRIX] - ignore line, user authoriser level: "
							+ userAuthLevel
								+ " is not expected at any stage");
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - ignore line, user authoriser level: "
								+ userAuthLevel
									+ " is not expected at any stage");
			}
			return false;
		}
		else
		{
			// exclude current users level from the expected levels & add userId to list of successful
			// authorisers
			line.remove(new Integer(userAuthLevel));
			matchedUsers.add(user.getId());
		}
		// no more authorisers are required, transaction is authorised
		if (line.size() == 0)
		{
			LOG.info("[MATRIX] - no more authorisers are required, transaction is authorised");
			return true;
		}
		// for every validationStepUser check if the user's level is one among the expected authorisation
		// levels
		for (ValidationStepUser levelUser : authorisers)
		{
			// Check the user has not already authorised at another stage
			if (line.contains(levelUser.roleId) && (!matchedUsers.contains(levelUser.userId)))
			{
				// exclude the user's level from the list of expected levels
				line.remove(line.indexOf(levelUser.roleId));
				// add the user id to the list of users who have already authorised the transaction
				matchedUsers.add(levelUser.userId);
			}
			// Stop looping if no more authorisers are required
			if (line.size() == 0)
			{
				return true;
			}
		}
		// at least one level is pending, transaction is not authorised
		LOG.info("[MATRIX] - ignore line, at least one authoriser is missing");
		if (LOG.isDebugEnabled())
		{
			LOG.debug("[MATRIX] - ignore line, at least one authoriser is missing");
		}
		return false;
	}

	/**
	 * @return true if the sequence of authorisers matches the required matrix levels to authorise the
	 *         transaction
	 * @throws UnknownEntityException
	 * @throws DataBackendException
	 */
	protected boolean checkSequentialFrom(ArrayList<Integer> line, ValidationStepUser[] authorisers,
			GTPUser user, int userAuthLevel)
	{
		int authorisersSize = authorisers.length;
		int matrixLevel = line.remove(line.size() - 1);
		// Check if number of authorisers + current user is greater than or equals to the expected number
		// of levels
		if ((authorisersSize + 1) < line.size())
		{
			LOG.info(
					"[MATRIX] - ignore line, expected authorisers: "
							+ line.size()
								+ ", transaction + current user: "
								+ authorisersSize
								+ 1);
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - ignore line, expected authorisers: "
								+ line.size()
									+ ", transaction + current user: "
									+ authorisersSize
									+ 1);
			}
			return false;
		}
		// Check the current user is the last authoriser
		if (matrixLevel != userAuthLevel)
		{
			LOG.info(
					"[MATRIX] - ignore line, expected authoriser level: "
							+ matrixLevel
								+ ", current user: "
								+ userAuthLevel);
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[MATRIX] - ignore line, expected authoriser level: "
								+ matrixLevel
									+ ", current user: "
									+ userAuthLevel);
			}
			return false;
		}
		Set<Integer> matchedUsers = new TreeSet<>();
		matchedUsers.add(user.getId());
		// Check the previous authorisers sequence matches the expected matrix line sequence and no user
		// authorises the transaction twice
		int previousLineLevel = -1;
		for (int i = authorisersSize - 1; (i >= 0) && !line.isEmpty(); i--)
		{
			int authoriserLevel = authorisers[i].roleId;
			// Allow several users with same level to authorise provided they don't break the sequence
			int lineLevel = line.get(line.size() - 1);
			if (!((authoriserLevel == previousLineLevel) && (lineLevel != previousLineLevel)))
			{
				// Test if the authoriser has the expected level
				LOG.info("[MATRIX] - validating if the authoriser has the expected level");
				if (lineLevel == authoriserLevel)
				{
					// Check the authoriser has not already authorised at another stage
					LOG.info(
							"[MATRIX] - validating if the authoriser has not already authorised at another stage");
					if (!matchedUsers.contains(authorisers[i].userId))
					{
						matchedUsers.add(authorisers[i].userId);
						previousLineLevel = line.remove(line.size() - 1);
					}
				}
				else
				{
					LOG.info(
							"[MATRIX] - ignore line, expected authoriser level: "
									+ lineLevel
										+ ", current user: "
										+ authoriserLevel);
					if (LOG.isDebugEnabled())
					{
						LOG.debug(
								"[MATRIX] - ignore line, expected authoriser level: "
										+ lineLevel
											+ ", current user: "
											+ authoriserLevel);
					}
					// return false;(commenting out since we need to loop for other users as well, eg, in
					// case of A>B>C)
				}
			}
		}
		// return true when all expected authorisers have been found
		LOG.info("[MATRIX] - all expected authorisers have been found");
		return line.isEmpty();
	}

	/**
	 * Checks if a user has crossed his daily limit amount.
	 *
	 * @param user current user
	 * @param file transaction that is being validated
	 * @return <code>true</code> if limit has not been crossed, <code>false</code> otherwise
	 */
	protected boolean checkUserDailyLimit(GTPUser user, GTPAccessControlList userAcl,
			TransactionProductFile file)
	{
		// Authoriser's daily limit amount
		AmountField dailyLimit = null;
		String limitCurrencyCode = null;
		String mainBank = "";
		String userBankTimeZone = String
				.valueOf(user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
		// Retrieve the daily limit amount for this user/bank
		try
		{
			int userAuthLevel = -1;
			GTPRoleSet roles = userAcl
					.getRoles(GTPSecurity.getGroup(getGroup(file, user.getCompanyType())));
			if(roles == null)
			{
				return false;
			}
			mainBank = file.getMain_bank_abbv_name().getStringValue();
			userBankTimeZone = getUserBankTimeZone(mainBank, userBankTimeZone);
			for (Iterator<GTPRole> iteRoles = roles.elements(); iteRoles.hasNext()
					&& (userAuthLevel < 0);)
			{
				GTPRole role = iteRoles.next();
				if (BusinessCodes.N052_LEVEL.equals(role.getType()))
				{
					limitCurrencyCode = role.getLimitCurCode();
					dailyLimit = new AmountField(role.getLimitCurCode());
					dailyLimit.setValue(role.getLimitAmt());
					if (LOG.isDebugEnabled())
					{
						LOG.debug(
								"Found daily authorisation limit amount for the user "
										+ user.getId()
											+ ", role "
											+ role.getName()
											+ " is "
											+ dailyLimit);
					}
				}
			}
		}
		catch (GTPException | DataBackendException | UnknownEntityException e)
		{
			LOG.warn(
					"[CHECK DAILY LIMIT] - : unable to fetch the daily authorisation limit amount for the user "
							+ user,
						e);
		}
		if ((dailyLimit != null)
				&& (dailyLimit.getValue() != null)
					&& (file.getProduct().getAmt() != null)
					&& (file.getProduct().getAmt().getValue() != null))
		{
			return dailyLimitCheck(
					user,
						file,
						dailyLimit,
						limitCurrencyCode,
						mainBank,
						userBankTimeZone);
		}
		else
		{
			// In case there is no daily limit amount defined for a user, daily limit is unlimited.
			return true;
		}
	}

	private boolean dailyLimitCheck(GTPUser user, TransactionProductFile file, AmountField dailyLimit,
			String limitCurrencyCode, String mainBank, String userBankTimeZone)
	{
		// Fetch all transactions submitted by this user today
		boolean dailyLimitCheckResult = false;
		AmountField totalTnxAmt = getUtilizationAmount(
				user,
					file,
					dailyLimit,
					limitCurrencyCode,
					mainBank,
					userBankTimeZone);
		// compare the daily limit with the total transaction amount that the user has released
		// today
		if ((totalTnxAmt.getValue() != null)
				&& (dailyLimit.getValue().compareTo(totalTnxAmt.getValue()) < 0))
		{
			dailyLimitCheckResult = false;
		}
		else
		{
			dailyLimitCheckResult = true;
		}

		return dailyLimitCheckResult;
	}

	/**
	 * Return Total amount.
	 * 
	 * @param user
	 * @param file
	 * @param dailyLimit
	 * @param limitCurrencyCode
	 * @param mainBank
	 * @param userBankTimeZone
	 * @return
	 */
	public AmountField getUtilizationAmount(GTPUser user, TransactionProductFile file,
			AmountField dailyLimit, String limitCurrencyCode, String mainBank, String userBankTimeZone)
	{

		AmountField currentTransactionamt = null;
		CurrencyField currentTransactionCurCode = null;

		AmountField totalTnxAmt = new AmountField(limitCurrencyCode);
		totalTnxAmt.setValue(BigDecimal.ZERO);

		try
		{
			List<String> productCodes = null;
			productCodes = getDailySubmittedTxnProdCodeList(user, userBankTimeZone);
			// Query each of the product tnx tables and fetch the validation steps of
			// transactions submitted on current date
			totalTnxAmt.addAmount(
					checkDailySubmittedtnxAmt(
							user,
								limitCurrencyCode,
								productCodes,
								mainBank,
								userBankTimeZone,
								file));

			// Add the current transaction amount after conversion into limit currency.
			if (file != null)
			{
				currentTransactionamt = file.getProduct().getAmt();
				currentTransactionCurCode = file.getProduct().getCur_code();
				AmountField currTnxAmt = new AmountField(limitCurrencyCode);
				currTnxAmt.setValue(
						CurrencyData.convertAmount(
								currentTransactionamt.getValue(),
									currentTransactionCurCode.toString(),
									limitCurrencyCode,
									mainBank));
				totalTnxAmt.addAmount(currTnxAmt);
			}

			// Subtract cancellation amt if any
			totalTnxAmt.addAmount(
					checkUserDailyLimitOnCancellationAmt(
							user,
								limitCurrencyCode,
								productCodes,
								mainBank,
								userBankTimeZone,
								file));

			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[CHECK DAILY LIMIT] - : Comparing Total Transaction amount for transaction "
								+ totalTnxAmt
									+ " with user "
									+ user
									+ " daily authorisation limit "
									+ dailyLimit);
			}

		}
		catch (Exception e)
		{
			LOG.error(
					"Error while fetching and comparing tnx amt to daily Authorisation limit amount",
						e);
		}
		return totalTnxAmt;
	}
	
	/**
	 * Return Total amount.
	 * 
	 * @param user
	 * @param file
	 * @param dailyLimit
	 * @param limitCurrencyCode
	 * @param mainBank
	 * @param userBankTimeZone
	 * @return
	 */
	public AmountField getUtilizationAmount(GTPUser user, TransactionProductFile file,
			AmountField dailyLimit, String limitCurrencyCode, String mainBank, String userBankTimeZone,
			String entity)
	{

		AmountField currentTransactionamt = null;
		CurrencyField currentTransactionCurCode = null;

		AmountField totalTnxAmt = new AmountField(limitCurrencyCode);
		totalTnxAmt.setValue(BigDecimal.ZERO);

		try
		{
			List<String> productCodes = null;
			productCodes = getDailySubmittedTxnProdCodeList(user, userBankTimeZone);
			// Query each of the product tnx tables and fetch the validation steps of
			// transactions submitted on current date
			totalTnxAmt.addAmount(
					checkDailySubmittedtnxAmt(
							user,
								limitCurrencyCode,
								productCodes,
								mainBank,
								entity,
								userBankTimeZone,
								file));

			// Add the current transaction amount after conversion into limit currency.
			if (file != null)
			{
				currentTransactionamt = file.getProduct().getAmt();
				currentTransactionCurCode = file.getProduct().getCur_code();
				AmountField currTnxAmt = new AmountField(limitCurrencyCode);
				currTnxAmt.setValue(
						CurrencyData.convertAmount(
								currentTransactionamt.getValue(),
									currentTransactionCurCode.toString(),
									limitCurrencyCode,
									mainBank));
				totalTnxAmt.addAmount(currTnxAmt);
			}

			// Subtract cancellation amt if any
			totalTnxAmt.addAmount(
					checkUserDailyLimitOnCancellationAmt(
							user,
								limitCurrencyCode,
								productCodes,
								mainBank,
								userBankTimeZone,
								file));

			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"[CHECK DAILY LIMIT] - : Comparing Total Transaction amount for transaction "
								+ totalTnxAmt
									+ " with user "
									+ user
									+ " daily authorisation limit "
									+ dailyLimit);
			}

		}
		catch (Exception e)
		{
			LOG.error(
					"Error while fetching and comparing tnx amt to daily Authorisation limit amount",
						e);
		}
		return totalTnxAmt;
	}

	/**
	 * Return the bank time zone.
	 *
	 * @param mainBank
	 * @param userBankTimeZone
	 * @return
	 * @throws GTPException
	 */
	public static String getUserBankTimeZone(String mainBank, String userBankTimeZone)
			throws GTPException
	{
		String bankTimeZone = userBankTimeZone;
		if (StringUtils.isNotBlank(mainBank))
		{
			GTPCompany bank = GTPSecurity.getCompany(mainBank);
			bankTimeZone = (!StringUtils.isEmpty(bank.getTimeZone())) ? bank.getTimeZone()
					: userBankTimeZone;
		}
		return bankTimeZone;
	}

	/**
	 * Returns total Daily Submitted tnx Amt
	 * 
	 * @param user
	 * @param limitCurrencyCode
	 * @param productCodes
	 * @param mainBank
	 * @param entityName
	 * @param userBankTimeZone
	 * @param file
	 * @return
	 */
	protected AmountField checkDailySubmittedtnxAmt(GTPUser user, String limitCurrencyCode,
			List<String> productCodes, String mainBank, String userBankTimeZone,
			TransactionProductFile file)
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		AmountField totalTnxAmt = new AmountField(limitCurrencyCode);
		totalTnxAmt.setValue(BigDecimal.ZERO);
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT);
		HashMap<String, ArrayList> tnxValidationSteps = new HashMap<>();

		for (String productCode : productCodes)
		{
			try
			{
				con = PoolBrokerService.getConnection();
				StringBuilder queryTnxAmtFromTnxTable = new StringBuilder();
				TransactionProductFile newTransactionProductFile = ProductFactory
						.newTransactionProductFile(productCode);
				Product product = newTransactionProductFile.getProduct();
				queryTnxAmtFromTnxTable.append("select tnx.ref_id, tnx.tnx_id, ")
						.append(product.getAmtName())
						.append(", ")
						.append(product.getCurCodeName())
						.append(
								", validationStep.user_id ,validationStep.status, validationStep.validation_no from ")
						.append(product.getDatabaseTableName())
						.append(" tnx left outer join ")
						.append(TechnicalResourceProvider.TABLE_PRODUCT_JURISDICTION_TNX)
						.append(
								" validationStep on tnx.ref_id = validationStep.ref_id and tnx.tnx_id = validationStep.tnx_id ")
						.append("inner join ")
						.append(TechnicalResourceProvider.TABLE_PRODUCT_BANK_TNX)
						.append(
								" mainBank on tnx.ref_id = mainBank.ref_id and tnx.tnx_id = mainBank.tnx_id ")
						.append("and mainBank.role_code = '")
						.append(
								null == file ? newTransactionProductFile.getMain_bank_role_code()
										: file.getMain_bank_role_code())
						.append("' and mainBank.abbv_name = ? where validation_dttm >= ? ")
						.append(" and validationStep.user_id = ? and ");
			
				queryTnxAmtFromTnxTable.append(product.getAmtName())
						.append(" is not null and ")
						.append(product.getCurCodeName())
						.append(" is not null order by tnx.ref_id, validationStep.validation_no desc");
				pstmt = con.prepareStatement(queryTnxAmtFromTnxTable.toString());
				pstmt.setString(1, mainBank);
				sdf.setTimeZone(TimeZone.getTimeZone(userBankTimeZone));
				Timestamp today = new Timestamp(sdf.parse(sdf.format(new Date())).getTime());
				pstmt.setTimestamp(2, today);
				pstmt.setInt(3, user.getId());
				
				rset = pstmt.executeQuery();
				String previousTnx = "";
				String currentTnx = "";
				// store all validation steps for each transaction in order
				while (rset.next())
				{
					JSONObject vstep = new JSONObject();
					vstep.put("AMOUNT", rset.getBigDecimal(3));
					vstep.put("CURRENCY", rset.getString(4));
					vstep.put("USER", rset.getInt(5));
					vstep.put("STATUS", rset.getString(6));
					currentTnx = rset.getString(2);
					if (!previousTnx.equals(currentTnx))
					{
						ArrayList<JSONObject> vsteps = new ArrayList<>();
						vsteps.add(vstep);
						tnxValidationSteps.put(currentTnx, vsteps);
					}
					else
					{
						tnxValidationSteps.get(currentTnx).add(vstep);
					}
					previousTnx = currentTnx;
				}
			}
			catch (Exception e)
			{
				LOG.error(
						"Error while fetching cancellation amt if any updating totalTnxAmt to daily Authorisation limit amount",
							e);
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
		}
		// need to iterate in descending order on the validation steps for each
		// transaction
		totalTnxAmt.addAmount(validateTransactionsList(tnxValidationSteps, limitCurrencyCode, mainBank));

		return totalTnxAmt;
	}
	
	/**
	 * Returns total Daily Submitted tnx Amt
	 * 
	 * @param user
	 * @param limitCurrencyCode
	 * @param productCodes
	 * @param mainBank
	 * @param entityName
	 * @param userBankTimeZone
	 * @param file
	 * @return
	 */
	protected AmountField checkDailySubmittedtnxAmt(GTPUser user, String limitCurrencyCode,
			List<String> productCodes, String mainBank, String entityName, String userBankTimeZone,
			TransactionProductFile file)
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		AmountField totalTnxAmt = new AmountField(limitCurrencyCode);
		totalTnxAmt.setValue(BigDecimal.ZERO);
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT);
		HashMap<String, ArrayList> tnxValidationSteps = new HashMap<>();

		for (String productCode : productCodes)
		{
			try
			{
				con = PoolBrokerService.getConnection();
				StringBuilder queryTnxAmtFromTnxTable = new StringBuilder();
				TransactionProductFile newTransactionProductFile = ProductFactory
						.newTransactionProductFile(productCode);
				Product product = newTransactionProductFile.getProduct();
				queryTnxAmtFromTnxTable.append("select tnx.ref_id, tnx.tnx_id, ")
						.append(product.getAmtName())
						.append(", ")
						.append(product.getCurCodeName())
						.append(
								", validationStep.user_id ,validationStep.status, validationStep.validation_no from ")
						.append(product.getDatabaseTableName())
						.append(" tnx left outer join ")
						.append(TechnicalResourceProvider.TABLE_PRODUCT_JURISDICTION_TNX)
						.append(
								" validationStep on tnx.ref_id = validationStep.ref_id and tnx.tnx_id = validationStep.tnx_id ")
						.append("inner join ")
						.append(TechnicalResourceProvider.TABLE_PRODUCT_BANK_TNX)
						.append(
								" mainBank on tnx.ref_id = mainBank.ref_id and tnx.tnx_id = mainBank.tnx_id ")
						.append("and mainBank.role_code = '")
						.append(
								null == file ? newTransactionProductFile.getMain_bank_role_code()
										: file.getMain_bank_role_code())
						.append("' and mainBank.abbv_name = ? where validation_dttm >= ? ")
						.append(" and validationStep.user_id = ? ");
				if (entityName != null)
				{
					queryTnxAmtFromTnxTable.append(" and tnx.entity = ? and ");
				}
				else
				{
					queryTnxAmtFromTnxTable.append(" and tnx.entity is null and ");
				}
			
				queryTnxAmtFromTnxTable.append(product.getAmtName())
						.append(" is not null and ")
						.append(product.getCurCodeName())
						.append(" is not null order by tnx.ref_id, validationStep.validation_no desc");
				pstmt = con.prepareStatement(queryTnxAmtFromTnxTable.toString());
				pstmt.setString(1, mainBank);
				sdf.setTimeZone(TimeZone.getTimeZone(userBankTimeZone));
				Timestamp today = new Timestamp(sdf.parse(sdf.format(new Date())).getTime());
				pstmt.setTimestamp(2, today);
				pstmt.setInt(3, user.getId());
				if (entityName != null)
				{
					pstmt.setString(4, entityName);
				}
				rset = pstmt.executeQuery();
				String previousTnx = "";
				String currentTnx = "";
				// store all validation steps for each transaction in order
				while (rset.next())
				{
					JSONObject vstep = new JSONObject();
					vstep.put("AMOUNT", rset.getBigDecimal(3));
					vstep.put("CURRENCY", rset.getString(4));
					vstep.put("USER", rset.getInt(5));
					vstep.put("STATUS", rset.getString(6));
					currentTnx = rset.getString(2);
					if (!previousTnx.equals(currentTnx))
					{
						ArrayList<JSONObject> vsteps = new ArrayList<>();
						vsteps.add(vstep);
						tnxValidationSteps.put(currentTnx, vsteps);
					}
					else
					{
						tnxValidationSteps.get(currentTnx).add(vstep);
					}
					previousTnx = currentTnx;
				}
			}
			catch (Exception e)
			{
				LOG.error(
						"Error while fetching cancellation amt if any updating totalTnxAmt to daily Authorisation limit amount",
							e);
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
		}
		// need to iterate in descending order on the validation steps for each
		// transaction
		totalTnxAmt.addAmount(validateTransactionsList(tnxValidationSteps, limitCurrencyCode, mainBank));

		return totalTnxAmt;
	}

	/**
	 * Returns total tnx amt using validation steps
	 * 
	 * @param tnxValidationSteps
	 * @param limitCurrencyCode
	 * @param mainBank
	 * @return
	 */
	protected AmountField validateTransactionsList(HashMap<String, ArrayList> tnxValidationSteps,
			String limitCurrencyCode, String mainBank)
	{
		AmountField totalTnxAmt = new AmountField(limitCurrencyCode);
		totalTnxAmt.setValue(BigDecimal.ZERO);
		try
		{
			for (String tnxId : tnxValidationSteps.keySet())
			{
				ArrayList<JSONObject> arrayVSteps = tnxValidationSteps.get(tnxId);
				for (JSONObject json : arrayVSteps)
				{
					String currentStatus = (String) json.get("STATUS");
					// ignore transactions which have been rejected or reset before we encounter the
					// current user
					if ((!BusinessCodes.N078_RESET.equals(currentStatus)
							&& !BusinessCodes.N078_REJECTED.equals(currentStatus)))
					{
						// consider validation step where current user has submitted
						if (BusinessCodes.N078_NOT_RELEASED.equals(currentStatus))
						{
							BigDecimal amount = (BigDecimal) json.get("AMOUNT");
							String currency = json.getString("CURRENCY");
							if ((amount != null) && (currency != null))
							{
								AmountField tnxAmt = new AmountField(limitCurrencyCode);
								tnxAmt.setValue(
										CurrencyData.convertAmount(
												amount,
													currency,
													limitCurrencyCode,
													mainBank));
								if (LOG.isDebugEnabled())
								{
									LOG.debug(
											"[CHECK DAILY LIMIT] - : Transaction amount for transaction "
													+ tnxId
														+ " is "
														+ tnxAmt);
								}
								totalTnxAmt.addAmount(tnxAmt);
							}
						}
					}
					else
					{
						break;
					}
				}
			}
		}
		catch (GTPException | RateNotFoundException e)
		{
			LOG.error("Error while converting amount to limit currency", e);
		}
		return totalTnxAmt;
	}

	/**
	 * Returns total tnx cancellation amt for the day
	 * 
	 * @param user
	 * @param limitCurrencyCode
	 * @param productCodes
	 * @param mainBank
	 * @param userBankTimeZone
	 * @param file
	 * @return
	 * @throws Exception
	 */
	protected AmountField checkUserDailyLimitOnCancellationAmt(GTPUser user,
			String limitCurrencyCode, List<String> productCodes, String mainBank,
			String userBankTimeZone, TransactionProductFile file) throws Exception
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		AmountField totalTnxAmt = new AmountField(limitCurrencyCode);
		totalTnxAmt.setValue(BigDecimal.ZERO);
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT);

		for (String productCode : productCodes)
		{
			try
			{
				con = PoolBrokerService.getConnection();
				TransactionProductFile newTransactionProductFile = ProductFactory
						.newTransactionProductFile(productCode);
				Product product = newTransactionProductFile.getProduct();
				StringBuilder queryCancellationTnxAmtFromTnxTable = new StringBuilder(
						"select tnx.ref_id, tnx.tnx_id, ").append(product.getAmtName())
								.append(",")
								.append(product.getCurCodeName())
								.append(" from ")
								.append(product.getDatabaseTableName())
								.append(" tnx left outer join ")
								.append(TechnicalResourceProvider.TABLE_PRODUCT_JURISDICTION_TNX)
								.append(
										" validationStep on tnx.ref_id = validationStep.ref_id and tnx.tnx_id = validationStep.tnx_id ")
								.append("inner join ")
								.append(TechnicalResourceProvider.TABLE_PRODUCT_BANK_TNX)
								.append(
										" mainBank on tnx.ref_id = mainBank.ref_id and tnx.tnx_id = mainBank.tnx_id ")
								.append("and mainBank.role_code = '")
								.append(
										null == file ? newTransactionProductFile.getMain_bank_role_code()
												: file.getMain_bank_role_code())
								.append("' and mainBank.abbv_name = ? ")
								.append(
										" where validationStep.user_id = ? and validationStep.validation_dttm >= ?")
								.append(" and validationStep.status = ? and validationStep.action = ?")
								.append(
										" and tnx.tnx_stat_code = ? and tnx.tnx_type_code = ? and tnx.sub_tnx_type_code = ? and tnx.prod_stat_code <> ?");
				pstmt = con.prepareStatement(queryCancellationTnxAmtFromTnxTable.toString());
				// 1: main bank abbv
				pstmt.setString(1, mainBank);
				// name
				pstmt.setInt(2, user.getId());
				sdf.setTimeZone(TimeZone.getTimeZone(userBankTimeZone));
				Timestamp today = new Timestamp(sdf.parse(sdf.format(new Date())).getTime());
				pstmt.setTimestamp(3, today);
				pstmt.setString(4, BusinessCodes.N078_NOT_RELEASED);
				pstmt.setString(5, BusinessCodes.N049_SUBMIT);
				// tnx stat code
				pstmt.setString(6, BusinessCodes.N004_ACKNOWLEDGED);
				// tnx type code
				pstmt.setString(7, BusinessCodes.N002_INQUIRE);
				// sub tnx type code
				pstmt.setString(8, BusinessCodes.N003_CANCEL);
				// product stat code
				pstmt.setString(9, BusinessCodes.N005_REJECTED);
				rset = pstmt.executeQuery();
				// convert amount to base currency and subtract from total tnx amount
				while (rset.next())
				{
					AmountField tnxAmt = new AmountField(limitCurrencyCode);
					tnxAmt.setValue(
							CurrencyData.convertAmount(
									rset.getBigDecimal(3),
										rset.getString(4),
										limitCurrencyCode,
										mainBank));
					if (LOG.isDebugEnabled())
					{
						LOG.debug(
								"[CHECK DAILY LIMIT] - : Cancellation Transaction amount for transaction "
										+ rset.getString(1)
											+ " : "
											+ rset.getString(2)
											+ " is "
											+ tnxAmt);
					}
					totalTnxAmt.substractAmount(tnxAmt);
				}
			}
			catch (Exception e)
			{
				LOG.error(
						"Error while fetching cancellation amt if any updating totalTnxAmt to daily Authorisation limit amount",
							e);
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}

		}
		return totalTnxAmt;

	}

	/**
	 * Returns list of product codes submitted for the day
	 * 
	 * @param user
	 * @param userBankTimeZone
	 * @return
	 */
	protected List getDailySubmittedTxnProdCodeList(GTPUser user, String userBankTimeZone)
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		List<String> productCodes = new ArrayList<>();
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT);
		List<Object> bindVariable = new ArrayList<>();
		try
		{
			sdf.setTimeZone(TimeZone.getTimeZone(userBankTimeZone));
			Timestamp today = new Timestamp(sdf.parse(sdf.format(new Date())).getTime());
			// Get a connection
			con = PoolBrokerService.getConnection();
			// get list of product codes of transactions submitted today by the user
			StringBuilder queryForProductCodes = new StringBuilder();
			queryForProductCodes.append("select distinct product_code from ")
					.append(TechnicalResourceProvider.TABLE_PRODUCT_JURISDICTION_TNX)
					.append(" where user_id = ? and validation_dttm >= ? and status = ? and action = ?");
			pstmt = con.prepareStatement(queryForProductCodes.toString());
			bindVariable.add(user.getId());
			bindVariable.add(today);
			bindVariable.add(BusinessCodes.N078_NOT_RELEASED);
			bindVariable.add(BusinessCodes.N049_SUBMIT);
			Utils.bindValueToPreparedStatement(pstmt, bindVariable);
			rset = pstmt.executeQuery();
			while (rset.next())
			{
				productCodes.add(rset.getString(1));
			}
		}
		catch (Exception e)
		{
			LOG.error(
					"Error while fetching list of product codes of transactions submitted today by the user",
						e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		return productCodes;
	}

	/**
	 * Compares the amount of a file againsta an authorisation line.
	 *
	 * @param file
	 * @param line
	 * @return <code>true</code> if transaction/principal amount is less than authorised amount for the
	 *         line, <code>false</code> otherwise.
	 */
	protected boolean compareAmount(TransactionProductFile file, AuthorisationFile line)
			throws GTPException
	{
		String amtType = line.getAuthorisation().getAmt_type().getValue();
		// Matrix line does not define an amount, authorise the transaction
		if (BusinessCodes.N070_NULL.equals(amtType))
		{
			return true;
		}
		// Discrepant
		if (BusinessCodes.N005_DISCREPANT.equals(file.getProd_stat_code().getValue())||((BusinessCodes.N003_DISCREPANT_ACK.equals(file.getSub_tnx_type_code().getValue())||
				BusinessCodes.N003_DISCREPANT_NACK.equals(file.getSub_tnx_type_code().getValue()))&& 
				BusinessCodes.N002_INQUIRE.equals(file.getTnx_type_code().getValue())))
		{
			amtType = BusinessCodes.N070_TNX;
		}
		BigDecimal amtToCompare = null;
		String ccyToCompare = null;
		AmountField principalAmt = file.getPrincipalAmt();
		if (BusinessCodes.N070_FILE.equals(amtType)
				&& (principalAmt != null)
					&& (file.getPrincipalCur_code() != null))
		{
			amtToCompare = principalAmt.getValue();
			ccyToCompare = file.getPrincipalCur_code().getValue();
		}
		else if (BusinessCodes.N070_TNX.equals(amtType)
				&& (file.getTnx_amt() != null)
					&& (file.getTnx_cur_code() != null))
		{
			amtToCompare = file.getTnx_amt().getValue();
			ccyToCompare = file.getTnx_cur_code().getValue();
		}
		// Only check amount if any
		if ((amtToCompare != null) && (ccyToCompare != null))
		{
			try
			{
				BigDecimal limitAmt = line.getAuthorisation().getLmt_amt().getValue();
				// convert the tnx amount to equivalent amount in limit currency
				BigDecimal tnxAmt = CurrencyData.convertAmount(
						amtToCompare,
							ccyToCompare,
							line.getAuthorisation().getIso_code().getValue(),
							file.getMain_bank_abbv_name().toString());
				if (limitAmt.compareTo(tnxAmt) < 0)
				{
					if (LOG.isDebugEnabled())
					{
						LOG.debug(
								"[MATRIX] - amount of the transaction: "
										+ tnxAmt
											+ " > limit: "
											+ limitAmt);
					}
					return false;
				}
			}
			catch (Exception e)
			{
				// Unknown currency, ignore the matrix line
				LOG.error("Unable to compare amount, ignore matrix line", e);
			}
		}
		// The file does not contain amount to compare (e.g. Secure Email, Message to Bank), authorise it
		return true;
	}

	/**
	 * Compares the amount of a file againsta an authorisation line updating authorisation status.
	 *
	 * @param file
	 * @param line
	 * @return <code>true</code> if transaction/principal amount is less than authorised amount for the
	 *         line, <code>false</code> otherwise.
	 */
	protected boolean compareAmount(TransactionProductFile file, AuthorisationFile line,
			GTPAuthorisation gtpAuthorisation) throws GTPException
	{
		String amtType = line.getAuthorisation().getAmt_type().getValue();
		// Matrix line does not define an amount, authorise the transaction
		if (BusinessCodes.N070_NULL.equals(amtType))
		{
			return true;
		}

		BigDecimal amtToCompare = null;
		String ccyToCompare = null;
		AmountField principalAmt = file.getPrincipalAmt();
		if (BusinessCodes.N070_FILE.equals(amtType)
				&& (principalAmt != null)
					&& (file.getPrincipalCur_code() != null))
		{
			amtToCompare = principalAmt.getValue();
			ccyToCompare = file.getPrincipalCur_code().getValue();
		}
		else if (BusinessCodes.N070_TNX.equals(amtType)
				&& (file.getTnx_amt() != null)
					&& (file.getTnx_cur_code() != null))
		{
			amtToCompare = file.getTnx_amt().getValue();
			ccyToCompare = file.getTnx_cur_code().getValue();
		}

		// Only check amount if any
		if ((amtToCompare != null) && (ccyToCompare != null))
		{
			try
			{
				BigDecimal limitAmt = line.getAuthorisation().getLmt_amt().getValue();
				// convert the tnx amount to equivalent amount in limit currency
				BigDecimal tnxAmt = CurrencyData.convertAmount(
						amtToCompare,
							ccyToCompare,
							line.getAuthorisation().getIso_code().getValue(),
							file.getMain_bank_abbv_name().toString());
				if (tnxAmt.doubleValue() == 0)
				{
					gtpAuthorisation.addStatus(BusinessCodes.N078_AUTHORIZATION_LIMIT_CCY);
					return false;
				}
				if (limitAmt.compareTo(tnxAmt) < 0)
				{
					if (LOG.isDebugEnabled())
					{
						LOG.debug(
								"[MATRIX] - amount of the transaction: "
										+ tnxAmt
											+ " > limit: "
											+ limitAmt);
					}
					gtpAuthorisation.addStatus(BusinessCodes.N078_AUTHORIZATION_LIMIT_AMT);
					return false;
				}
			}
			catch (Exception e)
			{
				// Unknown currency, ignore the matrix line
				LOG.error("Unable to compare amount, ignore matrix line", e);
			}
		}

		// The file does not contain amount to compare (e.g. Secure Email, Message to Bank), authorise it
		return true;
	}

	/**
	 * @return an ordered list of users (user id, authorisation level) that have previously submitted the
	 *         transaction filter users based on company type
	 */
	protected Set<ValidationStepUser> getAuthorisers(TransactionProductFile file, String groupName,
			String companyType, Boolean validAuth) throws GTPException
	{
		List<ValidationStep> validationSteps = file.getValidationSteps();
		if (LOG.isDebugEnabled())
		{
			LOG.debug("[MATRIX] - retrieve previous users for the transaction");
		}
		Map<Integer, GTPUser> usersList = new HashMap();
		Set<ValidationStepUser> result = new TreeSet<>();
		Map<Integer, GTPRoleSet> userRolesList = new HashMap();
		GTPRoleSet userRoles = null; 
		GTPUser user = null;
		int userId = -1; 
		for (ValidationStep vs : validationSteps)
		{
			// Ignore all previous authorisers after a user submit from draft or save again the
			// transaction
			
			userId  = vs.getUser_id().getValue().intValue();
			if(usersList.containsKey(userId)) {
				user = usersList.get(userId);
			} else {
				user = Utils.retrieveUserData(vs.getUser_id().getValue().intValue());
				usersList.put(userId, user);
			}
			
			String status = (validAuth) ? BusinessCodes.N078_PART_AUTHORISED
					: BusinessCodes.N078_NOT_RELEASED;
			// Disqualify those authoriser who could not submit his/her own transaction
			if (cannotAuthorizeOwnTransaction(user, file))
			{
				if (BusinessCodes.N078_RESET.equals(vs.getStatus().getValue()))
				{

					if (LOG.isDebugEnabled())
					{
						LOG.debug(
								"[MATRIX] - forget all previous users ("
										+ result.size()
											+ ") because user: "
											+ vs.getUser_id()
											+ " reset authorisation process");
					}
					result.clear();
				}
				continue;
			}
			if (BusinessCodes.N078_RESET.equals(vs.getStatus().getValue()) &&
				     (companyType.equals(user.getCompanyType())))
			{
				if (LOG.isDebugEnabled())
				{
					LOG.debug(
							"[MATRIX] - forget all previous users ("
									+ result.size()
										+ ") because user: "
										+ vs.getUser_id()
										+ " reset authorisation process");
				}
				result.clear();
			}

			// previous user is an authoriser
			else if (status.equals(vs.getStatus().getValue()))
			{
				try
				{
					if (companyType.equals(user.getCompanyType()))
					{
						if(userRolesList.containsKey(userId)) {
							userRoles = userRolesList.get(userId);
						} else {
							userRoles = GTPSecurity.getACL(user).getRoles(GTPSecurity.getGroup(groupName));
							userRolesList.put(userId, userRoles);
						}
						
						ValidationStepUser vsuser = null;
						if (userRoles != null)
						{
							for (Iterator<GTPRole> iteRole = userRoles.elements(); iteRole.hasNext();)
							{
								GTPRole role = iteRole.next();
								if (BusinessCodes.N052_LEVEL.equals(role.getType()))
								{
									vsuser = new ValidationStepUser();
									vsuser.userId = vs.getUser_id().getValue();
									vsuser.roleId = role.getId();
									vsuser.validationNo = vs.getValidation_no().getValue();
								}
							}
						}
						if (vsuser != null)
						{
							result.add(vsuser);
						}
						else
						{
							if (LOG.isDebugEnabled())
							{
								LOG.debug(
										"[MATRIX] - ignore user: "
												+ vs.getUser_id()
													+ " because he does not have an authorisation level anymore");
							}
						}
					}
				}
				catch (Exception e)
				{
					LOG.error("Error occured", e);
				}
			}
			else
			{
				if (LOG.isDebugEnabled())
				{
					LOG.debug(
							"[MATRIX] - ignore user: "
									+ vs.getUser_id()
										+ " because his status is undefined");
				}
			}
		}
		return result;
	}

	/**
	 * @return Group of the transaction since user may have different authorisation level per group (per
	 *         bank)
	 */
	protected String getGroup(TransactionProductFile file, String companyType) throws GTPException
	{
		// case of customer's user
		if (BusinessCodes.N010_CUSTOMER.equals(companyType)
				|| BusinessCodes.N010_CUSTOMER_GROUP.equals(companyType)
					|| BusinessCodes.N010_COUNTERPARTY.equals(companyType))
		{
			// Eventually retrieve the main bank from previous record (used??) ArrayList mainBankList =
			Bank mainBank = file.getMain_bank();
			// Products without bank lists.
			if ((mainBank == null) || !mainBank.isValid())
			{
				return PermissionsResourceProvider.GTP_DEFAULT_GROUP;
			}
			if (mainBank.getAbbv_name().isNull())
			{
				throw new GTPException("Main bank is undefined for: " + file.getRef_id());
			}
			else
			{
				return mainBank.getAbbv_name().getValue();
			}
		}
		else // case of bank's user
		{
			// GroupName = Default Group
			return PermissionsResourceProvider.GTP_DEFAULT_GROUP;
		}
	}

	/**
	 * @return Group since user may have different authorisation level per group (per bank)
	 */
	public static String getGroup(String bankAbbvName, String companyType)
	{
		// case of customer's user
		if (BusinessCodes.N010_CUSTOMER.equals(companyType)
				|| BusinessCodes.N010_CUSTOMER_GROUP.equals(companyType)
					|| BusinessCodes.N010_COUNTERPARTY.equals(companyType))
		{
			if ((null == bankAbbvName))
			{
				return PermissionsResourceProvider.GTP_DEFAULT_GROUP;
			}

			else
			{
				return bankAbbvName;
			}
		}
		else // case of bank's user
		{
			// GroupName = Default Group
			return PermissionsResourceProvider.GTP_DEFAULT_GROUP;
		}
	}

	/**
	 * Bank user submission
	 */
	protected GTPAuthorisation hasBankSignPermission(GTPUser user, TransactionProductFile file,
			int userAuthLevel, Matrix matrix, ValidationStepUser[] authoriserArray) throws GTPException
	{
		GTPAuthorisation gtpAuthorisation = new GTPAuthorisation();
		int counter = 0;
		for (AuthorisationFile line : matrix.lines)
		{
			LOG.info("[MATRIX] - about to validate the transaction with the matrix line: " + line);
			if (LOG.isDebugEnabled())
			{
				LOG.debug("[MATRIX] - about to validate the transaction with the matrix line: " + line);
			}
			// Check authorisations level, default N-eyes
			boolean isAuthorised;
			boolean validController = false;

			// add a new validation step for valid authorizers
			if (DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW && compareAmount(file, line))
			{
				ArrayList<Integer> matrixLineRoles = new ArrayList<>(line.getLevels().size());
				for (Level level : line.getLevels())
				{
					matrixLineRoles.add(level.role_id.getValue());
				}
				if (BusinessCodes.N034_YES.equals(line.getAuthorisation().sequential.getValue()))
				{
					validController = checkValidSequentialController(
							matrixLineRoles,
								authoriserArray,
								user,
								userAuthLevel);
				}
				else
				{
					validController = checkValidNonSequentialController(
							matrixLineRoles,
								authoriserArray,
								user,
								userAuthLevel);
				}
				if (validController)
				{
					counter++;
				}
			}

			ArrayList<Integer> matrixLine = new ArrayList<>(line.getLevels().size());
			for (Level level : line.getLevels())
			{
				matrixLine.add(level.role_id.getValue());
			}
			if (BusinessCodes.N034_YES.equals(line.getAuthorisation().sequential.getValue()))
			{
				isAuthorised = checkSequentialFrom(matrixLine, authoriserArray, user, userAuthLevel);
			}
			else
			{
				isAuthorised = checkNonSequentialFrom(matrixLine, authoriserArray, user, userAuthLevel);
			}
			// If authorised and transaction amount <= limit, no need to check other lines in the matrix,
			// user is authorised Status should be N078_NOT_RELEASED i.e, 'N' to specify Bank User as a
			// Controller. Authorization flag would be be set to 'R' i.e,'released' already in
			// TrasactionProductFile when the Bank user Submits the transaction.
			if (isAuthorised && compareAmount(file, line))
			{
				gtpAuthorisation.setAuthorise(isAuthorised);
				gtpAuthorisation.addStatus(BusinessCodes.N078_NOT_RELEASED);
				return gtpAuthorisation;
			}
		}
		if (counter > 0)
		{
			gtpAuthorisation.addStatus(BusinessCodes.N019_SIGN_PART_AUTHORIZATION);
		}
		// No matching line in the matrix, user is not authorised
		gtpAuthorisation.setAuthorise(false);
		gtpAuthorisation.addStatus(BusinessCodes.N078_NOT_RELEASED);
		// No matching line in the matrix, user is not authorised
		return gtpAuthorisation;
	}

	/**
	 * Customer user submission
	 */
	protected GTPAuthorisation hasCustomerSignPermission(GTPUser user, GTPAccessControlList userACL,
			TransactionProductFile file, boolean isRecurring, int userAuthLevel, Matrix matrix,
			ValidationStepUser[] authoriserArray, boolean isUserSender, boolean isUserVerifier)
			throws GTPException
	{
		String authorisationStatus = null;
		// Status should be N078_NOT_RELEASED i.e, 'N' to specify User as a Controller only when the user
		// have some Authorize level.
		if (userAuthLevel >= 0)
		{
			authorisationStatus = BusinessCodes.N078_NOT_RELEASED;
		}
		boolean isAuthorised = false;
		boolean validController = false;
		int counter = 0;
		GTPAuthorisation gtpAuthorisation = new GTPAuthorisation();
		String subTnxStatCode = file.getSub_tnx_stat_code().getValue();
		String newSubTnxStatCode = BusinessCodes.N015_UNDEFINED;
		AuthorizationResultObject status = new AuthorizationResultObject(BusinessCodes.N078_NOT_RELEASED,
				BusinessCodes.N015_UNDEFINED);
		// todo take care of the logic where the newSubTnxStatCode to be set with previous subTnxStatCode
		// if the BusinessCodes.N015_PENDING_SEND.equals(subTnxStatCode) and the user is not a sender.
		// iterate over the matrices only when subTnxStatCode is not N015_PENDING_SEND stop iterating
		// when subTnxStatCode reaches N015_PENDING_SEND and user is not a sender
		for (Iterator<AuthorisationFile> ite = matrix.lines.iterator(); ite.hasNext()
				&& !((BusinessCodes.N015_PENDING_SEND.equals(subTnxStatCode)
						|| BusinessCodes.N015_PENDING_SEND.equals(newSubTnxStatCode))
						&& (!isUserSender));)
		{
			gtpAuthorisation.clearStatuses();
			AuthorisationFile line = ite.next();
			LOG.info("[MATRIX] - about to validate the transaction with the matrix line: " + line);
			if (LOG.isDebugEnabled())
			{
				LOG.debug("[MATRIX] - about to validate the transaction with the matrix line: " + line);
			}
			newSubTnxStatCode = null;
			// Indicates if the transaction needs a verifier and/or sender
			String isVerifierRequired = (line.getAuthorisation().getObjectData().getField(
					"verify") == null)
							? BusinessCodes.N034_NO
							: line.getAuthorisation()
									.getObjectData()
									.getField("verify")
									.getStringValue();
			String isSenderRequired = (line.getAuthorisation().getObjectData().getField("send") == null)
					? BusinessCodes.N034_NO
					: line.getAuthorisation().getObjectData().getField("send").getStringValue();
			// Check if Verifier is required or not User is a Verifier -> Transaction becomes Verified
			// User is a not a Verifier -> Transaction is not authorised
			LOG.info("[MATRIX] - validating if Verifier is required or not");
			if (BusinessCodes.N034_YES.equals(isVerifierRequired)
					&& !BusinessCodes.N015_PENDING_AUTHORISE.equals(subTnxStatCode)
						&& !BusinessCodes.N015_PENDING_SEND.equals(subTnxStatCode))
			{
				LOG.info("[MATRIX] - Verifier is required");
				if (isUserVerifier)
				{
					newSubTnxStatCode = BusinessCodes.N015_PENDING_AUTHORISE;
					gtpAuthorisation.addStatus(BusinessCodes.N078_VERIFIED);
				}
				else
				{
					newSubTnxStatCode = BusinessCodes.N015_PENDING_VERIFY;
					continue;
				}
			}
			if (!BusinessCodes.N015_PENDING_SEND.equals(subTnxStatCode))
			{
				// Check authorisations level, default N-eyes
				if (userAuthLevel >= 0)
				{
					if (cannotAuthorizeOwnTransaction(user, file))
					{
						newSubTnxStatCode = BusinessCodes.N015_PENDING_AUTHORISE;
						authorisationStatus = BusinessCodes.N078_AUTHORISER_IS_INPUTTER;
						break;
					}
					// check if Authoriser has exceeded his daily limit
					if (!checkLimits(user, userACL, file, status))
					{
						// Transaction is waiting for a sender who can release it
						newSubTnxStatCode = status.newSubTnxStatCode;
						authorisationStatus = status.authorisationStatus;
						gtpAuthorisation.addStatus(authorisationStatus);
						break;
					}
					// add a new validation step for valid authorizers
					if (DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW
							&& compareAmount(file, line))
					{
						ArrayList<Integer> matrixLineRoles = new ArrayList<>(line.getLevels().size());
						for (Level level : line.getLevels())
						{
							int levelId = level.role_id.getValue();
							matrixLineRoles.add(levelId);
						}
						if (BusinessCodes.N034_YES.equals(line.getAuthorisation().sequential.getValue()))
						{
							validController = checkValidSequentialController(
									matrixLineRoles,
										authoriserArray,
										user,
										userAuthLevel);
						}
						else
						{
							validController = checkValidNonSequentialController(
									matrixLineRoles,
										authoriserArray,
										user,
										userAuthLevel);
						}

						if (validController)
						{
							counter++;
						}
					}

					ArrayList<Integer> matrixLine = new ArrayList<>(line.getLevels().size());
					for (Level level : line.getLevels())
					{
						matrixLine.add(level.role_id.getValue());
					}
					ArrayList<Integer> localMatrixLine = new ArrayList(matrixLine);
					if (BusinessCodes.N034_YES.equals(line.getAuthorisation().sequential.getValue()))
					{
						isAuthorised = checkSequentialFrom(
								matrixLine,
									authoriserArray,
									user,
									userAuthLevel);
					}
					else
					{
						isAuthorised = checkNonSequentialFrom(
								matrixLine,
									authoriserArray,
									user,
									userAuthLevel);
					}
					// For Loan module this code will be used to identity if current user is part of
					// authorization matrix
					if (file.getProduct().getObjectData().contains("validateAuthorizer")
							&& localMatrixLine.contains(userAuthLevel))
					{
						isAuthorised = true;
					}
					// compare amount for last authoriser.
					// This is required especially if a sender is required to release the transaction
					if (((DefaultResourceProvider.SPECIFIC_TRANSACTION_ERROR_MESSAGE
							&& isAuthorised
								&& !compareAmount(file, line, gtpAuthorisation))
							|| (isAuthorised && !compareAmount(file, line))))
					{
						isAuthorised = false;
					}
				}
				if (!isAuthorised)
				{
					newSubTnxStatCode = BusinessCodes.N015_PENDING_AUTHORISE;
					if (StringUtils.isNotBlank(authorisationStatus))
					{
						gtpAuthorisation.addStatus(authorisationStatus);
					}
					if (DefaultResourceProvider.AUTHMATRIX_MIN_AMT_ENABLE && compareAmount(file, line))
					{
						break;
					}
					continue;
				}
				else
				{
					gtpAuthorisation.addStatus(BusinessCodes.N078_NOT_RELEASED);
				}
			}
			// Check if Sender is required or not User is a Sender -> Transaction is submitted User is a
			// not a Sender -> Transaction not submitted
			LOG.info("[MATRIX] - validating if Sender is required or not");
			String tempSubTnxStatCode = isRecurring ? BusinessCodes.N015_RECURRING
					: getSubTransactionStatCode(user, file);
			LOG.info("[MATRIX] - validating if Sender is required or not");
			if (BusinessCodes.N034_YES.equals(isSenderRequired))
			{
				LOG.info("[MATRIX] - Sender is required");
				// Check if the user is a Sender
				if (isUserSender)
				{
					if (compareAmount(file, line))
					{
						file.getSub_tnx_stat_code().setValue(tempSubTnxStatCode);
						newSubTnxStatCode = tempSubTnxStatCode;
						if (cannotAuthorizeOwnTransaction(user, file))
						{
							newSubTnxStatCode = BusinessCodes.N015_PENDING_SEND;
							authorisationStatus = BusinessCodes.N078_AUTHORISER_IS_INPUTTER;
							gtpAuthorisation.addStatus(authorisationStatus);
							break;
						}
						newSubTnxStatCode = file.getSub_tnx_stat_code().getValue();
						authorisationStatus = BusinessCodes.N078_SENT;
						gtpAuthorisation.addStatus(authorisationStatus);
						isAuthorised = true;
						break;
					}
					// if sender fails to release due to amount comparison, continue iterating over other
					// matrix lines
					newSubTnxStatCode = BusinessCodes.N015_PENDING_SEND;
					continue;

				}
				else
				{
					newSubTnxStatCode = BusinessCodes.N015_PENDING_SEND;
					break;
				}
			}
			else
			{
				if (compareAmount(file, line))
				{
					file.getSub_tnx_stat_code().setValue(tempSubTnxStatCode);
					newSubTnxStatCode = tempSubTnxStatCode;
					if (cannotAuthorizeOwnTransaction(user, file))
					{
						newSubTnxStatCode = BusinessCodes.N015_PENDING_AUTHORISE;
						authorisationStatus = BusinessCodes.N078_AUTHORISER_IS_INPUTTER;
						gtpAuthorisation.addStatus(authorisationStatus);
						break;
					}
					else if (!checkLimits(user, userACL, file, status))
					{
						// Transaction is waiting for an authoriser who can release it
						newSubTnxStatCode = status.newSubTnxStatCode;
						authorisationStatus = status.authorisationStatus;
						gtpAuthorisation.addStatus(authorisationStatus);
						break;
					}
					newSubTnxStatCode = file.getSub_tnx_stat_code().getValue();
					isAuthorised = true;
					break;
				}
			}
		}
		file.getProduct().getObjectData().removeField("validateAuthorizer");
		// if the new sub transaction status code is still undefined, then do not change it
		if (!BusinessCodes.N015_UNDEFINED.equals(newSubTnxStatCode))
		{
			file.getSub_tnx_stat_code().setValue(newSubTnxStatCode);
		}
		else
		{
			file.getSub_tnx_stat_code().setValue(BusinessCodes.N015_UNDEFINED);
		}
		// if the transaction is in pending send state, do not let the user release to bank
		if (BusinessCodes.N015_PENDING_SEND.equals(newSubTnxStatCode))
		{
			isAuthorised = false;
		}
		/*
		 * Below counter tells whether the current user is a valid authorizer if the counter value is
		 * greater than zero,user is part of any authorization matrix and is authorized to act on
		 * transaction - Hence a valid controller
		 */
		if (counter > 0)
		{
			gtpAuthorisation.addStatus(BusinessCodes.N078_PART_AUTHORISED);
		}
		gtpAuthorisation.setAuthorise(isAuthorised);
		return gtpAuthorisation;
	}

	protected boolean isAuthoriseOwnTransactionEnabled(GTPCompany userCompany,
			TransactionProductFile file) throws GTPException
	{
		// default is false
		boolean authorizeOwnTransactionProperty = false;
		// Fetch transaction's entity, if any, otherwise the customer, and check if
		// authorize_own_transaction property is enabled
		if (!StringUtils.isBlank(file.getEntity().getValue()))
		{
			Entity entity = new Entity();
			entity.retrieveFromDB(
					file.getCompany_id().getValue().toString(),
						file.getEntity().getValue(),
						Entity.LOAD_PRODUCTS.NO,
						Entity.LOAD_ENTITY_REFERENCES.NO);
			BulkField authorizeOwnTransactionField = entity.getObjectData()
					.getField("authorize_own_transaction");
			if (authorizeOwnTransactionField != null)
			{
				authorizeOwnTransactionProperty = BusinessCodes.N034_YES
						.equals(authorizeOwnTransactionField.getValue());
			}
		}
		else
		{
			String authorizeOwnTransactionField = userCompany.getAuthorizeOwnTransaction();
			if (authorizeOwnTransactionField != null)
			{
				authorizeOwnTransactionProperty = BusinessCodes.N034_YES
						.equals(authorizeOwnTransactionField);
			}
		}
		return authorizeOwnTransactionProperty;
	}

	/**
	 * Load Authorisation matrix from the database
	 */
	protected Matrix loadMatrix(int companyId, String product, String subProduct, String account,
			String tnxTypeCode, String entity, String companyType, String subTnxTypeCode,
			String productType, List<String> tenorTypeList) throws GTPException
	{
		// DB objects
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		// Get the list of authorizations defined in the jurisdiction matrix for the current company and
		// product code
		try
		{
			if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode)
					&& (BusinessCodes.N003_DISCREPANT_ACK.equals(subTnxTypeCode)
							|| BusinessCodes.N003_DISCREPANT_NACK.equals(subTnxTypeCode)))
			{
				tnxTypeCode = BusinessCodes.N071_DISCREPANT;
			}
			PoolBrokerService.getDBAdapter();
			ArrayList values = new ArrayList();
			// Create Query String
			StringBuilder query = new StringBuilder();
			// select
			query.append(" Select matrix.matrix_id from ");
			query.append(TechnicalResourceProvider.TABLE_MATRIX);
			query.append(" matrix, ");
			query.append(TechnicalResourceProvider.TABLE_MATRIX_ROLE);
			query.append(" matrix_role, ");
			query.append(TechnicalResourceProvider.TABLE_GTP_ROLE);
			query.append(" role where matrix.matrix_id = matrix_role.matrix_id ");
			query.append(" and matrix_role.role_id = role.role_id  and (");
			query.append(" matrix.product_code = ? ");
			values.add(product);
			query.append(" or matrix.product_code = ? )");
			values.add(TechnicalResourceProvider.WILDCARD);
			// sub product and the account are not made mandatory so they might be null at the db. Sub
			// Product Code
			if ((subProduct != null) && (subProduct.length() != 0))
			{
				query.append(" and ( matrix.sub_product_code = ?");
				values.add(subProduct);
				query.append(" or matrix.sub_product_code = ? )");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			else
			{
				query.append(" and ( matrix.sub_product_code is null");
				query.append(" or matrix.sub_product_code = ? )");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			// Account number We consider that when account_no is null (on the rule), it behaves as *
			boolean isCustomer = BusinessCodes.N010_CUSTOMER.equals(companyType)
					|| BusinessCodes.N010_CUSTOMER_GROUP.equals(companyType)
						|| BusinessCodes.N010_COUNTERPARTY.equals(companyType);
			if ((account != null) && (account.length() != 0) && isCustomer)
			{
				query.append(" and ( matrix.account_no = ?");
				values.add(account);
				query.append(" or matrix.account_no = ? or matrix.account_no is null)");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			else
			{
				// there should be no rules with account number in the bank side.
				query.append(" and ( matrix.account_no is null");
				query.append(" or matrix.account_no = ? )");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			// Tnx Type Code
			query.append(" and ( matrix.tnx_type_code = ?");
			values.add(tnxTypeCode);
			query.append(" or matrix.tnx_type_code = ? )");
			values.add(TechnicalResourceProvider.WILDCARD);
			// Sub Tnx Type Code
			query.append(" and ( matrix.sub_tnx_type_code = ?");
			values.add(subTnxTypeCode);
			query.append(" or matrix.sub_tnx_type_code = ? )");
			values.add(TechnicalResourceProvider.WILDCARD);
			// product Type Code
			if (!StringUtils.isEmpty(productType))
			{
				query.append(" and ( matrix.PRODUCT_TYPE_CODE = ?");
				values.add(productType);
				query.append(" or matrix.PRODUCT_TYPE_CODE = ? )");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			else
			{
				query.append(" and ( matrix.PRODUCT_TYPE_CODE is null");
				query.append(" or matrix.PRODUCT_TYPE_CODE = ? )");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			// Tenor Type
			// Tenor type filter added only for products where tenor calculation in defined
			if (DefaultResourceProvider.TENOR_TYPE_APPLICABLE_PRODUCTS_LIST.contains(product))
			{
				if ((tenorTypeList != null) && !tenorTypeList.isEmpty())
				{
					query.append(" and ( matrix.TENOR_TYPE_CODE IN (");
					for (String code : tenorTypeList)
					{
						query.append(" ?,");
						values.add(code);
					}
					query.append("?))");
					values.add(TechnicalResourceProvider.WILDCARD);
				}
				else
				{
					query.append(" and ( matrix.TENOR_TYPE_CODE is null");
					query.append(" or matrix.TENOR_TYPE_CODE = ? )");
					values.add(TechnicalResourceProvider.WILDCARD);
				}
			}
			// Company ID
			query.append(" and matrix.company_id = ? ");
			values.add(companyId);
			// Entity
			if ((entity != null) && (entity.length() != 0) && isCustomer)
			{
				query.append(" and (matrix.entity = ?");
				values.add(entity);
				query.append(" or matrix.entity = ? )");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			else
			{
				// Also, no rules with entity on the bank side.
				query.append(" and (matrix.entity is null");
				query.append(" or matrix.entity = ?)");
				values.add(TechnicalResourceProvider.WILDCARD);
			}
			// Order By wild_card_ind
			query.append(" order by matrix.lmt_amt, matrix.matrix_id, matrix_role.order_number, matrix.wild_card_ind");
			// Get a connection
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(pstmt, values);
			rset = pstmt.executeQuery();
			Matrix matrix = new Matrix();
			while (rset.next())
			{
				IntegerField matrixId = new IntegerField(rset.getInt(1));
				AuthorisationFile matrixLine = matrix.getLine(matrixId.getValue());
				if (matrixLine == null)
				{
					matrixLine = new AuthorisationFile();
					matrixLine.retrieveFileFromMatrixId(matrixId.toString());
					matrix.lines.add(matrixLine);
				}
			}
			return matrix;
		}
		catch (Exception e)
		{
			LOG.error("load Matrix : Failed to load matrix list", e);
			throw new GTPException(null, "load Matrix : Failed to load matrix list", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
	}

	public boolean checkLimits(GTPUser user, GTPAccessControlList userACL, String tnxCurCode,
			BigDecimal tnxAmt)
	{
		return true;
	}

	/**
	 * Below method checks whether user is a valid controller when the authorization matrix is
	 * non-sequential Valid Controller - When user is part of authorization matrix and also the no of
	 * same roles required for the authorization are considered.
	 * 
	 * @param line
	 * @param authorisers
	 * @param user
	 * @param userAuthLevel
	 * @return
	 */
	protected boolean checkValidNonSequentialController(ArrayList<Integer> line,
			ValidationStepUser[] authorisers, GTPUser user, int userAuthLevel)
	{

		if (line.contains(userAuthLevel))
		{
			int sameRoleInMatrix = 0;
			int matchingRolePreviousAuthorisers = 0;

			// below counter finds out no of same roles required for authorization
			for (int i = 0; i < line.size(); i++)
			{
				if (line.get(i) == userAuthLevel)
				{
					sameRoleInMatrix++;
				}
			}

			// below counter finds out no of previous authorizers of the same role
			for (ValidationStepUser authoriser : authorisers)
			{
				if (userAuthLevel == authoriser.roleId)
				{
					if (authoriser.userId != user.getId())
					{
						matchingRolePreviousAuthorisers++;
					}
					else
					{
						// user has already authorized the transaction, hence this action is invalid.
						return false;
					}
				}

			}

			/*
			 * user is valid controller only when he/she has has not previously authorized and and is
			 * still under required no of approvals
			 */
			if (sameRoleInMatrix - matchingRolePreviousAuthorisers > 0)
			{
				return true;
			}
		}
		return false;
	}

	/**
	 * Below method checks whether user is a valid controller when the auth matrix is sequential Valid
	 * Controller - When user is part of authorization matrix and acts as per the sequence of approval
	 * 
	 * @param sequenceofMatrixLine
	 * @param authorisers
	 * @param user
	 * @param userAuthLevel
	 * @return
	 */

	protected Boolean checkValidSequentialController(ArrayList<Integer> sequenceofMatrixLine,
			ValidationStepUser[] authorisers, GTPUser user, int currentUserRoleID)
	{

		List<ValidationStepUser> authArray = Arrays.asList(authorisers);
		for (int authMatrixIndex = 0; authMatrixIndex < sequenceofMatrixLine.size(); authMatrixIndex++)
		{
			if (sequenceofMatrixLine.get(authMatrixIndex) == currentUserRoleID)
			{
				boolean sameRoleHadValidEntryInPast = false;
				int authArrayIndex = 0;
				while (authArrayIndex < authArray.size())
				{

					// check if the role in auth array matches to current user role and also check
					// if the sequence from Matrix matches with Authorizer Array.
					if (authArray.get(authArrayIndex).roleId == currentUserRoleID
							&& isEntryValid(
									sliceMatrix(sequenceofMatrixLine, authMatrixIndex),
										sliceAuthArray(authArray, authArrayIndex)))
					{

						// check for user id
						if (authArray.get(authArrayIndex).userId == user.getId())
						{
							return false;
						}
						sameRoleHadValidEntryInPast = true;
						break;
					}
					authArrayIndex++;
				}
				// checking that the current entry is valid at last
				if (!sameRoleHadValidEntryInPast)
				{
					return isEntryValid(
							sliceMatrix(sequenceofMatrixLine, authMatrixIndex),
								sliceAuthArray(authArray, authArrayIndex));
				}
			}
		}
		return false;
	}

	/**
	 * Below method compares the sequence of the matrix and the previous authorizers. If matches, returns
	 * true if not, returns false.
	 * 
	 * @param newMatrixtoCompare
	 * @param newAuthArray
	 * @return
	 */
	protected boolean isEntryValid(List<Integer> newMatrixtoCompare,
			List<ValidationStepUser> newAuthArray)
	{

		boolean sequenceMatched = true;
		int lastSequenceMatchIndex = 0;
		for (int i = 0; i < newMatrixtoCompare.size(); i++)
		{
			boolean currentElementFound = false;
			for (int j = lastSequenceMatchIndex; j < newAuthArray.size(); j++)
			{
				if (newMatrixtoCompare.get(i) == newAuthArray.get(j).roleId)
				{
					// keeping track of last matched index in order to start loop from last index found.
					lastSequenceMatchIndex = j;
					currentElementFound = true;
					LOG.info("Element Matched, check for next element in matrix");
					break;
				}
			}
			if (!currentElementFound)
			{

				sequenceMatched = false;
				LOG.info("Element is not found in Auth Array, hence search stop");
				break;
			}
		}
		return sequenceMatched;
	}

	/**
	 * Below method slices the input matrix from 0 to provided value in the indexToSlice param.
	 * 
	 * @param sequenceofMatrixLine
	 * @param indexToSlice
	 * @return
	 */
	protected List<Integer> sliceMatrix(ArrayList<Integer> sequenceofMatrixLine, int indexToSlice)
	{
		ArrayList<Integer> matrixToBeAmended = new ArrayList<>(sequenceofMatrixLine);
		List<Integer> newMatrix = matrixToBeAmended.subList(0, indexToSlice);
		LOG.info(" New Sliced Matrix " + newMatrix);
		return newMatrix;

	}

	/**
	 * Below method slices the input authorizers array from 0 to provided value in the indexToSlice
	 * param.
	 * 
	 * @param authorisers
	 * @param index
	 * @return
	 */
	protected List<ValidationStepUser> sliceAuthArray(List<ValidationStepUser> authorisers, int index)
	{

		ArrayList<ValidationStepUser> arrayToBeAmended = new ArrayList<>(authorisers);
		List<ValidationStepUser> newAuthList = arrayToBeAmended.subList(0, index);
		LOG.info(" New Sliced Authorisers Array " + newAuthList);
		return newAuthList;
	}

	protected boolean comparePAB(TransactionProductFile file, GTPUser customerUser)
	{

		boolean invalid = false;
		boolean debitPAB = false;
		boolean creditPAB = false;
		String benePabStatus = null;
		String entity = file.getEntity().getValue();
		Entity userEntity = null;

		// skip PAB/Non-PAB check for Internal Payments
		if (PABExcludedProducts.contains(file.getSub_product_code().getValue())
				|| !file.getProduct_code().getValue().equals(BusinessCodes.N001_FT))
		{
			return false;
		}
		try
		{

			if (null != entity)
			{
				userEntity = customerUser.getEntity(entity);
			}
			if (file.getAccount() != null)
			{
				String accountId =null;
				if(file.getSub_product_code().getValue().equals(BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL) || file.getSub_product_code().getValue().equals(BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL)) {
					accountId = Account.retrieveAccountIdFromNo(
							file.getAccount().getValue(),
								file.getCompany_id().getValue(),
								BusinessCodes.N081_TREASURY_ACCOUNT);
				}
				else {
					accountId = Account.retrieveAccountIdFromNo(
							file.getAccount().getValue(),
								file.getCompany_id().getValue(),
								BusinessCodes.N081_CUSTOMER);
					
				}
				
				if (accountId != null)
				{
					// Debit is PAB or Non-PAb
					debitPAB = Utils.isPAB(customerUser.getIdAsString(), accountId, userEntity);
				}
				// Credit is Pab based on Transaction status
				benePabStatus = (StringField) file.getProduct().getObjectData().getField(
						PRE_APPROVED_STATUS) == null ? null
								: ((StringField) file.getProduct().getObjectData().getField(
										PRE_APPROVED_STATUS)).getValue();
				if (benePabStatus != null && benePabStatus.equals(BusinessCodes.N034_YES))
				{
					creditPAB = true;
				}

				if (debitPAB && !creditPAB)
				{
					invalid = true;
				}
			}
			else
			{
				invalid = true;
			}
		}
		catch (Exception e)
		{
			invalid = true;
			LOG.error("error in retrieving data from DB", e);

		}

		return invalid;
	}

	protected boolean comparePABBulk(TransactionProductFile file, GTPUser customerUser)
	{

		boolean invalid = false;
		boolean creditPAB = true;
		boolean debitPAB = false;
		String entity = file.getEntity().getValue();
		
		StaticAccount creditAccount = new StaticAccount();
		// skip PAB/Non-PAB check for Internal Payments
			if ((BusinessCodes.N047_INTERNAL_TRANSFER).equals(
					((BulkFile) file).getBulk().getChild_sub_product_code().getValue())
					|| !(BusinessCodes.N001_FT).equals(
							((BulkFile) file).getBulk().getChild_product_code().getValue())
					|| PAB_FSCM_ExcludedProducts.contains(
							((BulkFile) file).getBulk().getSub_product_code().getValue()))
			{
				return false;
			}	

		try
		{
			Entity userEntity = (entity != null) ? customerUser.getEntity(entity) : null;
			String accountId = Account.retrieveAccountIdFromNo(
					file.getAccount().getValue(),
						file.getCompany_id().getValue(),
						BusinessCodes.N081_CUSTOMER);

			// Debit account is PAB
			debitPAB = (accountId != null)
					? Utils.isPAB(customerUser.getIdAsString(), accountId, userEntity)
					: debitPAB;

			// loop over the child FT's
			if (((BulkFile) file).getProduct_file_set().isEmpty())
			{
				((BulkFile) file).setChildTnxLoaded(false);
				((BulkFile) file).getProduct_file_set(true);
			}
			for (TransactionProductFile currentProductFile : ((BulkFile) file).getProduct_file_set())
			{
				BulkReferencesSet refSet = new BulkReferencesSet();
				StaticAccount beneficiary;
				FundTransferFile ftFile = (FundTransferFile) currentProductFile;

				// Db fetch of Credit Account
				refSet.add(new BulkReference("company_id", file.getCompany_id().getStringValue()));
				refSet.add(
						new BulkReference("account_no",
								ftFile.getListOfCounterparties()
										.get(0)
										.getCounterparty_act_no()
										.getValue()));
				refSet.add(
						new BulkReference("product_type",
								ftFile.getFundTransfer().getSub_product_code().getValue()));

				List<BulkObject> accountList = creditAccount.permissiveRetrieveFromBulk(refSet);
				if (!accountList.isEmpty())
				{
					beneficiary = (StaticAccount) accountList.get(0);
					if ((beneficiary.getPre_approved() == null)
							|| (StringUtils.isEmpty(beneficiary.getPre_approved().getStringValue()))
								|| (beneficiary.getPre_approved().getStringValue().equals("N")))
					{
						creditPAB = false;
					}
				}
				else
				{
					// Ad-Hoc Beneficiary
					creditPAB = false;
				}
				if (debitPAB && !creditPAB)
				{
					invalid = true;
					break;
				}
			}

		}
		catch (Exception e)
		{
			invalid = true;
			LOG.error("error in retrieving data from DB", e);

		}

		return invalid;
	}
	
	public String getPermissionID(String permissionName) throws GTPException
	{
		String roleID = StringUtils.EMPTY;
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute the query
			preparedStmt = con.prepareStatement(
					"select permission_id from "
							+ TechnicalResourceProvider.TABLE_GTP_PERMISSION
								+ " where permission = ?");
			preparedStmt.setString(1, permissionName);
			rset = preparedStmt.executeQuery();
			while (rset.next())
			{
				roleID = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			try
			{
				if (rset != null)
				{
					rset.close();
				}
				if (preparedStmt != null)
				{
					preparedStmt.close();
				}
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				LOG.error(
						" Error convert role name to role id" ,
						exc);
			}
			throw new GTPException(null,
					"Error convert role name to role id ",
					e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		
		return roleID;
	}

}
