package com.misys.portal.cib.calendar.portlets;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.Element;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.MultiPartElement;
import org.apache.ecs.html.A;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.H3;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.LI;
import org.apache.ecs.html.P;
import org.apache.ecs.html.Span;
import org.apache.ecs.html.UL;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.calendar.common.EventManager;
import com.misys.portal.calendar.common.GTPCalendar;
import com.misys.portal.calendar.common.GTPEvent;
import com.misys.portal.calendar.portlets.TradeEventsPortlet;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.portlets.GTPRootPortlet;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.DojoUtils;
import com.misys.portal.common.widgets.dojo.data.ItemFileReadStore;
import com.misys.portal.common.widgets.dojox.grid.DataGrid;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.core.portal.PortletException;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.StringUtil;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.account.AccountSet;
import com.misys.portal.util.db.SearchCriteria;

public class CIBTradeEventsPortlet extends TradeEventsPortlet {

	private static final int LIST_SPLIT_SIZE = 1000;

	private static final Logger LOG = LoggerFactory.getLogger(TradeEventsPortlet.class);

	private static final String LOAN_SWINGLINE_CLAUSE = "and (A.sub_product_code != '"
			+ BusinessCodes.N047_LOAN_SWINGLINE + "' or A.sub_product_code is null)";

	private String permission;
	private static String MAX_PENDING = "max_pending";

	private static String MAX_NOTIFICATION = "max_notification";

	private static String MAX_EVENT = "max_event";

	private static String PENDING_DISPLAY_MODE = "pending_display_mode";

	private static String NOTIFICATION_DISPLAY_MODE = "notification_display_mode";

	private static int MAX_LIST_SIZE = 10;

	private static final String PERMISSION = "permission";

	/**
	 * Retrieve pending transactions from the DB
	 */
	public ArrayList queryPendingTransactions(RunData data, int maxEntries) {

		GTPUser user = (GTPUser) data.getUser();
		int companyId = user.getCompanyId();

		StringBuilder query = new StringBuilder();

		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		int entryNb = 0;
		ArrayList pStmtList = new ArrayList();
		ArrayList pStmtCommonList = new ArrayList();
		ArrayList pendingTransactionsList = null;
		try {
			pendingTransactionsList = new ArrayList();
			// get a connection to the db
			connection = PoolBrokerService.getConnection();

			// Create query string
			String select = "Select A.ref_id, A.product_code, A.tnx_type_code, A.tnx_id, A.inp_dttm, A.tnx_stat_code, A.tnx_cur_code, A.tnx_amt, A.prod_stat_code, A.sub_product_code, A.sub_tnx_type_code, A.sub_tnx_stat_code, B.ref_id ";

			StringBuilder tmpClause = new StringBuilder();
			tmpClause.append(" where A.company_id = ? ");
			pStmtCommonList.add(companyId);
			tmpClause.append(" and (A.tnx_stat_code = ? ")
					.append(" or (A.tnx_stat_code = ? and A.sub_tnx_stat_code != ? )")
					.append(" and A.product_code <> ? ").append(")").append(" and A.bulk_ref_id is null ");

			pStmtCommonList.add(BusinessCodes.N004_INCOMPLETE);
			pStmtCommonList.add(BusinessCodes.N004_UNCONTROLLED);
			pStmtCommonList.add(BusinessCodes.N015_POST_DATED);
			// pStmtCommonList.add(BusinessCodes.N004_ACKNOWLEDGED);
			// pStmtCommonList.add(BusinessCodes.N005_INPROGRESS);
			pStmtCommonList.add(BusinessCodes.N001_EL);

			tmpClause.append(" and A.tnx_type_code <> ?");
			pStmtCommonList.add(BusinessCodes.N002_IN_BULK);

			String whereClause = tmpClause.toString();

			boolean isFirst = true;

			Enumeration enu = ProductFactory.getAvailableProducts();
			String productCode = null;
			List<String> accountContext = new ArrayList<String>();
			if (user.hasEntities()) {
				accountContext.add("A.entity");
				accountContext.add("':'");
			}
			accountContext.add("A.product_code");
			accountContext.add("':'");
			accountContext.add("A.sub_product_code");
			accountContext.add("':'");
			accountContext.add("A.applicant_act_no");

			List<String> productList = DefaultResourceProvider.TRADE_EVENTS_PRODUCTS_EXCLUDE;

			Map<String, List<String>> productCodeAccountNumberMap = getProductSubProductAccountNoMapping(user,
					productList);
			while (enu.hasMoreElements()) {
				ArrayList eachProdSpcfcList = new ArrayList();
				productCode = (String) enu.nextElement();

				if ((GTPSecurityCheck.hasPermission(((GTPRunData) data).getUserAcl(),
						GTPSecurityCheck.getProductPermission(productCode,
								(GTPSecurity.isCustomer(data) || GTPSecurity.isCounterparty(data))),
						((GTPUser) data.getUser()).getEntities()))
						|| (productCode.equals("BK") && GTPSecurityCheck.hasPermission(((GTPRunData) data).getUserAcl(),
								PermissionsResourceProvider.LN_ACCESS, ((GTPUser) data.getUser()).getEntities())))

				{
					if (!isFirst) {
						query.append(" UNION ");
					}

					// select
					query.append(select);
					// from
					query.append(" from ").append(ProductFactory.getTransactionTableName(productCode)).append(" A");
					query.append(" LEFT OUTER JOIN GTP_PRODUCT_CROSS_REF_TNX B");
					query.append(" ON ");
					query.append(" (");
					query.append(" A.REF_ID = B.CHILD_REF_ID AND A.tnx_id = B.TNX_ID");
					query.append(" )");
					// where
					query.append(whereClause);

					query.append(" and A.product_code = ? ");
					eachProdSpcfcList.add(productCode);
					if ((productCodeAccountNumberMap.size() == 0) && productList.contains(productCode)) {
						GTPAccessControlList userAcl = ((GTPRunData) data).getUserAcl();
						List defaultGroupsubProducts = getSubproductCodes(productCode, userAcl,
								PermissionsResourceProvider.GTP_DEFAULT_GROUP);
						int listSize = defaultGroupsubProducts.size();
						if (ProductFactory.getSubProductCode(productCode).size() > 0) {
							int count = 1;
							query.append("and (");

							for (String value : (ArrayList<String>) defaultGroupsubProducts) {
								if (LOG.isDebugEnabled()) {
									LOG.debug(value + ",");
								}

								query.append("(sub_product_code= ? ");

								query.append("and applicant_act_no is null )");

								if (count < listSize) {
									query.append("or");
								}
								count++;
							}
							eachProdSpcfcList.addAll(defaultGroupsubProducts);
							query.append(")");
						}

					}
					if (productCodeAccountNumberMap.containsKey(productCode)) {
						List<List<String>> choppedLists = StringUtil
								.chopped(productCodeAccountNumberMap.get(productCode), LIST_SPLIT_SIZE);
						query.append(" and (");
						int orSize = choppedLists.size();
						for (List<String> list : choppedLists) {
							query.append(" ( ");
							query.append(PoolBrokerService.getDBAdapter().concatValues(accountContext));
							query.append(" IN (");
							int count = 1;
							int listSize = list.size();
							String lastValue = "";
							int iPaddingEnteesSize = (DefaultResourceProvider.MAX_ENTREES_IN_INCLUASE > -1)
									? (DefaultResourceProvider.MAX_ENTREES_IN_INCLUASE - listSize)
									: 0;
							for (String value : list) {
								if (LOG.isDebugEnabled()) {
									LOG.debug(value + ",");
								}
								query.append(" ? ");
								if (count < listSize) {
									query.append(" , ");
								} else {
									if (iPaddingEnteesSize > 0) {
										query.append(" , ");
										lastValue = value;
									}
								}
								count++;
							}
							if (iPaddingEnteesSize > 0) {
								for (int i = 0; i < iPaddingEnteesSize; i++) {
									if (LOG.isDebugEnabled()) {
										LOG.debug(lastValue + ",");
									}
									query.append(" ? ");
									list.add(lastValue);
									if (i < iPaddingEnteesSize - 1) {
										query.append(" , ");
									}
								}
							}
							query.append(" ))");
							query.append(" OR A.applicant_act_no is null");
							eachProdSpcfcList.addAll(list);
							if (--orSize != 0) {
								query.append(" OR ");
							}
						}
						if (choppedLists.size() > 0) {
							query.append(" )");
						} else {
							query.append(" 1 = 0 )");
						}
					}
					StringBuilder entityClause = buildEntityWhereClause(data, productCode, eachProdSpcfcList);
					query.append(entityClause.toString());

					if (BusinessCodes.N001_LN.equalsIgnoreCase(productCode)
							&& !GTPSecurityCheck.hasPermission(data, PermissionsResourceProvider.LN_SWG_SAVE)) {
						query.append(LOAN_SWINGLINE_CLAUSE);
					}

					isFirst = false;
					pStmtList.addAll(pStmtCommonList);
					pStmtList.addAll(eachProdSpcfcList);
				}
			}

			// order
			query.append(" order by 5 desc");

			// if user hasn't any right,don't execute query
			if (!isFirst) {
				pstmt = connection.prepareStatement(query.toString());
				Utils.bindValueToPreparedStatement(pstmt, pStmtList);
				rset = pstmt.executeQuery();
				ArrayList eachPendingTransaction;

				// iterate only maxEntries times
				while (rset.next() && (entryNb < maxEntries)) {
					eachPendingTransaction = new ArrayList();
					eachPendingTransaction.add("");
					eachPendingTransaction.add(rset.getString(1));
					eachPendingTransaction.add(rset.getString(2));
					eachPendingTransaction.add(rset.getString(3));
					eachPendingTransaction.add(rset.getString(4));
					eachPendingTransaction.add(rset.getTimestamp(5));
					eachPendingTransaction.add(rset.getString(6));
					eachPendingTransaction.add(rset.getString(7));
					eachPendingTransaction.add(rset.getBigDecimal(8));
					eachPendingTransaction.add(rset.getString(9));
					eachPendingTransaction.add(rset.getString(10));
					eachPendingTransaction.add(rset.getString(11));
					eachPendingTransaction.add(rset.getString(12));

					pendingTransactionsList.add(eachPendingTransaction);
					entryNb++;
				}
			}
		} catch (Exception e) {
			query = (query.length() == 0) ? query.append("??") : query;
			String error = "Pending Transactions  List, Query : " + query.toString();
			GTPException.log(error, e);
		} finally {
			Utils.closeResources(rset);
			Utils.closeResources(pstmt);
			Utils.closeResources(connection);
		}
		return pendingTransactionsList;

	}

	/**
	 * @param user The user Object.
	 * @param products The list of products.
	 * @return The mapping of product code and allowed account numbers.
	 * @throws GTPException
	 */
	protected Map<String, List<String>> getProductSubProductAccountNoMapping(GTPUser user,
			List<String> products) throws GTPException
	{
		UserAccountSet accounts = user.getAccounts();
		List<String> accountProductSubProductCodes = new ArrayList<String>();
		Map<String, List<String>> productCodeAccountNumberMap = new HashMap<String, List<String>>();
		Map<Integer, Entity> entityMap = new HashMap<Integer, Entity>();
		if (user.hasEntities())
		{

			List<Entity> entityList = user.getEntities();
			for (Entity entity : entityList)
			{
				entityMap.put(entity.getEntity_id().getValue(), entity);
			}
		}
		for (Integer entityId : accounts.getUserAccounts().keySet())
		{
			String entityAbbvName = null;
			if (user.hasEntities())
			{
				entityAbbvName = entityMap.containsKey(entityId) ? entityMap.get(entityId).getAbbv_name().getValue() : null;
			}

			StringBuilder entityProductSubProductAccountNo;
			if (!(entityId == 0) && !StringUtils.isEmpty(entityAbbvName))
			{
				if (accounts.getUserAccounts().get(entityId) != null)
				{
					for (Integer accountId : accounts.getUserAccounts().get(entityId).keySet())
					{
						accountProductSubProductCodes = accounts
								.getAccountProperties(accountId, entityId, UserAccountSet.PRODUCT);
						for (String accountProductSubProductCode : accountProductSubProductCodes)
						{
							String prodCode = accountProductSubProductCode.substring(0, 2);// First two
																							// characters
																							// are
																							// product
																							// code.
							entityProductSubProductAccountNo = new StringBuilder();
							if (products.contains(prodCode))
							{
								List productSubProductAccountNoList = productCodeAccountNumberMap
										.get(prodCode);
								if (productSubProductAccountNoList == null)
								{
									productSubProductAccountNoList = new ArrayList<String>();

									if (user.hasEntities())
									{
										entityProductSubProductAccountNo.append(entityAbbvName + ":");
									}

									entityProductSubProductAccountNo.append(accountProductSubProductCode)
											.append(":")
											.append(
													accounts.getAccounts()
															.get(accountId)
															.getAccount_no()
															.getValue());
									productSubProductAccountNoList
											.add(entityProductSubProductAccountNo.toString());
									productCodeAccountNumberMap
											.put(prodCode, productSubProductAccountNoList);
								}
								else
								{
									if (user.hasEntities())
									{
										entityProductSubProductAccountNo.append(entityAbbvName + ":");
									}

									entityProductSubProductAccountNo.append(accountProductSubProductCode)
											.append(":")
											.append(
													accounts.getAccounts()
															.get(accountId)
															.getAccount_no()
															.getValue());
									productSubProductAccountNoList
											.add(entityProductSubProductAccountNo.toString());
								}
							}
						}
					}
				}
			}
			else
			{

				for (Integer accountId : accounts.getUserAccounts().get(entityId).keySet())
				{
					accountProductSubProductCodes = accounts
								.getAccountProperties(accountId, entityId, UserAccountSet.PRODUCT);
					for (String accountProductSubProductCode : accountProductSubProductCodes)
					{
						String prodCode = accountProductSubProductCode.substring(0, 2);// First two
																						// characters
																						// are product
																						// code.
						entityProductSubProductAccountNo = new StringBuilder();
						if (products.contains(prodCode))
						{
							List productSubProductAccountNoList = productCodeAccountNumberMap
									.get(prodCode);
							if (productSubProductAccountNoList == null)
							{
								productSubProductAccountNoList = new ArrayList<String>();

								if (user.hasEntities())
								{
									entityProductSubProductAccountNo.append(entityAbbvName + ":");
								}
								entityProductSubProductAccountNo.append(accountProductSubProductCode)
										.append(":")
										.append(
												accounts.getAccounts()
														.get(accountId)
														.getAccount_no()
														.getValue());
								productSubProductAccountNoList
										.add(entityProductSubProductAccountNo.toString());
								productCodeAccountNumberMap
										.put(prodCode, productSubProductAccountNoList);
							}
							else
							{
								if (user.hasEntities())
								{
									entityProductSubProductAccountNo.append(entityAbbvName + ":");
								}

								entityProductSubProductAccountNo.append(accountProductSubProductCode)
										.append(":")
										.append(
												accounts.getAccounts()
														.get(accountId)
														.getAccount_no()
														.getValue());
								productSubProductAccountNoList
										.add(entityProductSubProductAccountNo.toString());
							}
						}
					}
				}
			}
		}

		List<SearchCriteria> searchCriteriaList = new ArrayList<SearchCriteria>();
		// default criteria for company
		SearchCriteria searchCompanyCriteria = new SearchCriteria();
		searchCompanyCriteria.setColumnName("c.company_id");
		searchCompanyCriteria.setValue(String.valueOf(user.getCompanyId()));
		searchCompanyCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_NUMBER);
		searchCompanyCriteria.setOperator(SearchCriteria.OPERATOR_EQUAL);
		searchCriteriaList.add(searchCompanyCriteria);
		// filter records based on user
		if(GTPSecurity.isCustomer(user))
		{
			SearchCriteria searchUserCriteria = new SearchCriteria();
			searchUserCriteria.setColumnName("ua.user_id");
			searchUserCriteria.setValue(String.valueOf(user.getId()));
			searchUserCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_NUMBER);
			searchUserCriteria.setOperator(SearchCriteria.OPERATOR_EQUAL);
			searchCriteriaList.add(searchUserCriteria);
		}

		AccountSet accountSet = new AccountSet();
		try
		{
			List<Account> staticAccounts = GTPSecurity.isCustomer(user) == true ? 
					accountSet.retrieveCompanyStaticAccountsPlusUserPlusEntity(searchCriteriaList, null) : 
					accountSet.retrieveCompanyStaticAccountsPluEntity(searchCriteriaList, null);
			if(user.hasEntities()== false && ((GTPSecurityCheck.hasProductPermission(
					
					user.getACL(),
					user.getCompanyType(),
					BusinessCodes.N001_FT,
					BusinessCodes.N047_TRADE_INTERNAL_TRANSFER,
					user.getEntities())) || (GTPSecurityCheck.hasProductPermission(
						user.getACL(),
							user.getCompanyType(),
							BusinessCodes.N001_FT,
							BusinessCodes.N047_TRADE_OUTGOING_TRANSFER,
							user.getEntities()))))
			{
				List<Account> companyStaticAccount=accountSet.retrieveCompanyStaticAccounts(String.valueOf(user.getCompanyId()));
				staticAccounts.addAll(companyStaticAccount);
			}
			StringBuilder entityProductSubProductAccountNo;
			for (Account account : staticAccounts)
			{
				List productSubProductAccountNoList = productCodeAccountNumberMap
						.get(BusinessCodes.N001_FT);

				if (productSubProductAccountNoList == null)
				{
					productSubProductAccountNoList = new ArrayList<String>();
				}
				if (GTPSecurityCheck.hasProductPermission(
						user.getACL(),
							user.getCompanyType(),
							BusinessCodes.N001_FT,
							BusinessCodes.N047_TRADE_INTERNAL_TRANSFER,
							user.getEntities()))
				{
					if (user.hasEntities())
					{

						for (Iterator<Entity> itr = user.getEntities().iterator(); itr.hasNext();)
						{

							entityProductSubProductAccountNo = new StringBuilder();
							Entity entity = itr.next();
							entityProductSubProductAccountNo
									.append(entity.getAbbv_name().getValue() + ":");
							entityProductSubProductAccountNo.append(BusinessCodes.N001_FT)
									.append(":")
									.append(BusinessCodes.N047_TRADE_INTERNAL_TRANSFER)
									.append(":")
									.append(account.getAccount_no().getValue());

							productSubProductAccountNoList
									.add(entityProductSubProductAccountNo.toString());
						}
					}
					else
					{
						productSubProductAccountNoList.add(
								BusinessCodes.N001_FT
										+ ":"
											+ BusinessCodes.N047_TRADE_INTERNAL_TRANSFER
											+ ":"
											+ account.getAccount_no().getValue());
					}
				}
				if (GTPSecurityCheck.hasProductPermission(
						user.getACL(),
							user.getCompanyType(),
							BusinessCodes.N001_FT,
							BusinessCodes.N047_TRADE_OUTGOING_TRANSFER,
							user.getEntities()))
				{

					if (user.hasEntities())
					{

						for (Iterator<Entity> itr = user.getEntities().iterator(); itr.hasNext();)
						{

							entityProductSubProductAccountNo = new StringBuilder();
							Entity entity = itr.next();
							entityProductSubProductAccountNo
									.append(entity.getAbbv_name().getValue() + ":");
							entityProductSubProductAccountNo.append(BusinessCodes.N001_FT)
									.append(":")
									.append(BusinessCodes.N047_TRADE_OUTGOING_TRANSFER)
									.append(":")
									.append(account.getAccount_no().getValue());
							productSubProductAccountNoList
									.add(entityProductSubProductAccountNo.toString());
						}
					}
					else
					{
						productSubProductAccountNoList.add(
								BusinessCodes.N001_FT
										+ ":"
											+ BusinessCodes.N047_TRADE_OUTGOING_TRANSFER
											+ ":"
											+ account.getAccount_no().getValue());
					}
				}
				productCodeAccountNumberMap.put(BusinessCodes.N001_FT, productSubProductAccountNoList);
			}

		}
		catch (GTPException e)
		{
			GTPException.log("Error while creating mapping of product code and allowed account numbers.",
					e);
		}

		return productCodeAccountNumberMap;
	}

/**
 * get list of sub product codes user has permission in context of a entity
 *
 * @param productCode
 * @param userAcl
 * @param entityGroup
 */

protected List getSubproductCodes(String productCode, GTPAccessControlList userAcl, String entityGroup)
	{
		List subProductList = new ArrayList();
		for (Iterator iterator = ProductFactory.getSubProductCode(productCode).iterator(); iterator.hasNext();) {
			String subProductCode = (String) iterator.next();
			if (GTPSecurityCheck.hasProductPermission(userAcl, BusinessCodes.N051_CUSTOMER, productCode, subProductCode,
					entityGroup)
					|| GTPSecurityCheck.hasProductPermission(userAcl, BusinessCodes.N051_CUSTOMER, productCode,
							subProductCode, PermissionsResourceProvider.GTP_DEFAULT_GROUP)) {
				// build sub product list which has permission in context of this entity
				subProductList.add(subProductCode);
			}

		}
		return subProductList;
	}

	/**
	 * build the where clause for the entity
	 *
	 * @param tmpClause
	 */
	protected StringBuilder buildEntityWhereClause(RunData data, String productCode, ArrayList eachProdSpcfcList) {
		GTPUser user = (GTPUser) data.getUser();
		StringBuilder tmpClause = new StringBuilder();

		GTPAccessControlList userAcl = ((GTPRunData) data).getUserAcl();
		List defaultGroupsubProducts = getSubproductCodes(productCode, userAcl,
				PermissionsResourceProvider.GTP_DEFAULT_GROUP);
		boolean isFirst = true;
		if (user.hasEntities()) {

			StringBuilder entityGroup = new StringBuilder();
			// if sub product list is not empty put a filter for sub product code in context
			// of each
			// entity
			if (ProductFactory.getSubProductCode(productCode).size() > 0) {

				tmpClause.append(" and (");
				// case:1 user has entity and has a permission for a sub product code
				// in context of each entity
				for (Iterator itr = user.getEntities().iterator(); itr.hasNext();) {
					Entity entity = (Entity) itr.next();
					entityGroup.append(entity.getCompany_abbv_name().getStringValue()).append('/')
							.append(entity.getAbbv_name().getValue());
					List subProductList = getSubproductCodes(productCode, userAcl, entityGroup.toString());

					if (!isFirst) {
						tmpClause.append(" or ");
					}
					int listSize = subProductList.size();
					if (listSize > 0) {
						tmpClause.append(" (A.sub_product_code in (");

						int count = 1;
						for (String value : (ArrayList<String>) subProductList) {
							if (LOG.isDebugEnabled()) {
								LOG.debug(value + ",");
							}

							tmpClause.append(" ? ");
							if (count < listSize) {
								tmpClause.append(" , ");
							}
							count++;
						}
						eachProdSpcfcList.addAll(subProductList);
						tmpClause.append(")");
						// add entity filter
						tmpClause.append(" and A.entity = ?");
						eachProdSpcfcList.add(entity.getAbbv_name().getValue());
						tmpClause.append(")");
					} else {

						List entityList = new ArrayList();
						for (Iterator ite = user.getEntities().iterator(); ite.hasNext();) {
							Entity entity1 = (Entity) ite.next();
							entityGroup.append(entity1.getCompany_abbv_name().getStringValue()).append('/')
									.append(entity1.getAbbv_name().getValue());
							// check product permission in context of an entity
							if (GTPSecurityCheck.hasProductPermission(userAcl, BusinessCodes.N051_CUSTOMER, productCode,
									null, entityGroup.toString())
									|| GTPSecurityCheck.hasProductPermission(userAcl, BusinessCodes.N051_CUSTOMER,
											productCode, null, PermissionsResourceProvider.GTP_DEFAULT_GROUP)) {
								entityList.add(entity1.getAbbv_name().getValue());
							}
							entityGroup.setLength(0);
						}
						tmpClause.append("  A.entity in ( ");
						int count = 1;
						int listSize1 = entityList.size();
						String lastValue = "";
						int iPaddingEnteesSize = (DefaultResourceProvider.MAX_ENTREES_IN_INCLUASE > -1)
								? (DefaultResourceProvider.MAX_ENTREES_IN_INCLUASE - listSize1)
								: 0;
						for (String value : (ArrayList<String>) entityList) {
							if (LOG.isDebugEnabled()) {
								LOG.debug(value + ",");
							}

							tmpClause.append(" ? ");
							if (count < listSize1) {
								tmpClause.append(" , ");
							} else {
								if (iPaddingEnteesSize > 0) {
									tmpClause.append(" , ");
									lastValue = value;
								}
							}
							count++;
						}
						if (iPaddingEnteesSize > 0) {
							for (int i = 0; i < iPaddingEnteesSize; i++) {
								if (LOG.isDebugEnabled()) {
									LOG.debug(lastValue + ",");
								}
								tmpClause.append(" ? ");
								entityList.add(lastValue);
								if (i < iPaddingEnteesSize - 1) {
									tmpClause.append(" , ");
								}
								count++;
							}
						}
						eachProdSpcfcList.addAll(entityList);

						tmpClause.append(")");

					}
					// add entity filter

					// restrict access to entity-less products.
					entityGroup.setLength(0);
					isFirst = false;
				}
				// main condition bracket close
				tmpClause.append(")");

			} else {
				List entityList = new ArrayList();
				for (Iterator ite = user.getEntities().iterator(); ite.hasNext();) {
					Entity entity = (Entity) ite.next();
					entityGroup.append(entity.getCompany_abbv_name().getStringValue()).append('/')
							.append(entity.getAbbv_name().getValue());
					// check product permission in context of an entity
					if (GTPSecurityCheck.hasProductPermission(userAcl, BusinessCodes.N051_CUSTOMER, productCode, null,
							entityGroup.toString())
							|| GTPSecurityCheck.hasProductPermission(userAcl, BusinessCodes.N051_CUSTOMER, productCode,
									null, PermissionsResourceProvider.GTP_DEFAULT_GROUP)) {
						entityList.add(entity.getAbbv_name().getValue());
					}
					entityGroup.setLength(0);
				}
				tmpClause.append(" and A.entity in ( ");
				int count = 1;
				int listSize = entityList.size();
				String lastValue = "";
				int iPaddingEnteesSize = (DefaultResourceProvider.MAX_ENTREES_IN_INCLUASE > -1)
						? (DefaultResourceProvider.MAX_ENTREES_IN_INCLUASE - listSize)
						: 0;
				for (String value : (ArrayList<String>) entityList) {
					if (LOG.isDebugEnabled()) {
						LOG.debug(value + ",");
					}
					tmpClause.append(" ? ");
					if (count < listSize) {
						tmpClause.append(" , ");
					} else {
						if (iPaddingEnteesSize > 0) {
							tmpClause.append(" , ");
							lastValue = value;
						}
					}
					count++;
				}
				if (iPaddingEnteesSize > 0) {
					for (int i = 0; i < iPaddingEnteesSize; i++) {
						if (LOG.isDebugEnabled()) {
							LOG.debug(lastValue + ",");
						}
						tmpClause.append(" ? ");
						entityList.add(lastValue);
						if (i < iPaddingEnteesSize - 1) {
							tmpClause.append(" , ");
						}
						count++;
					}
				}
				eachProdSpcfcList.addAll(entityList);
				tmpClause.append(")");
			}
		} else {
			tmpClause.append(" and ((A.entity is null ");
			if (ProductFactory.getSubProductCode(productCode).size() > 0) {
				tmpClause.append("and A.sub_product_code in ( ");
				int count = 1;
				if (BusinessCodes.N001_BK.equalsIgnoreCase(productCode)
						&& GTPSecurityCheck.hasPermission(data, PermissionsResourceProvider.LN_ACCESS)) {
					defaultGroupsubProducts.add(BusinessCodes.N047_BK_LOAN_REPRICING);
					defaultGroupsubProducts.add(BusinessCodes.N047_LOAN_DRAWDOWN);
				}
				int listSize = defaultGroupsubProducts.size();

				for (String value : (ArrayList<String>) defaultGroupsubProducts) {
					if (LOG.isDebugEnabled()) {
						LOG.debug(value + ",");
					}
					tmpClause.append(" ? ");
					if (count < listSize) {
						tmpClause.append(" , ");
					}
					count++;
				}
				eachProdSpcfcList.addAll(defaultGroupsubProducts);

				tmpClause.append(")");
			}
			tmpClause.append("))");
		}
		return tmpClause;
	}

	public ConcreteElement getContent(RunData data) {
		ElementContainer root = new ElementContainer();
		ElementContainer tmp = null;
		// Check permission
		if ((this.permission != null) && !GTPSecurityCheck.hasPermission(((GTPRunData) data).getUserAcl(),
				this.permission, ((GTPUser) data.getUser()).getEntities())) {
			return null;
		}

		// Todays Events defect MPG-9936 @author sinchan
		GTPUser user = (GTPUser) data.getUser();
//		if(DefaultResourceProvider.CASH_ACCOUNT_EVENT) { // this will avoid the get accounts, and only it's required. 
//		UserAccountSet userAccounts = user.getAccounts();
//		Map<Integer, Account> accounthash = userAccounts.getAccounts();
//		
//		boolean accountCheck =  accounthash.isEmpty() ;
//		String maxEvent = this.getPortletConfig().getInitParameter(MAX_EVENT);
//		if ((maxEvent == null) || (Integer.parseInt(maxEvent) != 0) && !accountCheck)
//		{
//			tmp = sumOfEvents(data);
//			if (tmp != null)
//			{
//				root.addElement(tmp);
//			}
//		}
//		}

		// Pending Transactions
		String maxPending = this.getPortletConfig().getInitParameter(MAX_PENDING);
		if ((maxPending == null) || (Integer.parseInt(maxPending) != 0)) {
			String pendingDisplayMode = this.getPortletConfig().getInitParameter(PENDING_DISPLAY_MODE);
			// Grid view
			if (("grid").equals(pendingDisplayMode)) {
				tmp = pendingTransactionsGrid(data);
			}
			// List view
			else {
				tmp = pendingTransactionsList(data);
			}

			if (tmp != null) {
				root.addElement(tmp);
			}

		}

		// Recent Notifications
		String maxNotification = this.getPortletConfig().getInitParameter(MAX_NOTIFICATION);
		if ((maxNotification == null) || (Integer.parseInt(maxNotification) != 0)) {

			String notificationDisplayMode = this.getPortletConfig().getInitParameter(NOTIFICATION_DISPLAY_MODE);
			// Grid view
			if (("grid").equals(notificationDisplayMode)) {

				tmp = recentNotificationsGrid(data);

			}
			// List view
			else {
				tmp = recentNotificationsList(data);
			}
			if (tmp != null) {
				root.addElement(tmp);
			}

		}

		return root;

	}

}
