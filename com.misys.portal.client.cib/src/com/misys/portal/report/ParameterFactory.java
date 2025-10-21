package com.misys.portal.report;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.DOMException;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.misys.portal.common.resources.BusinessCodesResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.report.tools.DOMTools;
import com.misys.portal.report.value.ParameterValue;
import com.misys.portal.services.resources.PortalResources;

/**
 * A factory of Parameter instances.
 *
 * @version 1.0
 * @author
 */
public class ParameterFactory
{

	private static final Logger LOG = LoggerFactory.getLogger(ParameterFactory.class);

	/**
	 * Contains mapping between major types: amount, date and Constrained
	 */
	private static Map types;
		
	private static final String PARAMETER_PROPERTY_PATH = "/core/parameter.properties" ;
	

	static
	{
		init();
	}

	public static Parameter getParameterFromNode(Node node, ListDef listDef)
	{
		String type = node.getAttributes().getNamedItem("type") != null
				? node.getAttributes().getNamedItem("type").getNodeValue()
				: "";
		String isClubbed = node.getAttributes().getNamedItem("isClubbed") != null
				? node.getAttributes().getNamedItem("isClubbed").getNodeValue()
				: "";
		String isCodeField = node.getAttributes().getNamedItem("isCodeField") != null
				? node.getAttributes().getNamedItem("isCodeField").getNodeValue()
				: "";
		// A parameter node that contains the batch attribute with the value "y" is a parameter that
		// appears in the list. i. e., it allows to associate inputs field with the records
		String isBatchParameter = node.getAttributes().getNamedItem("list") != null
				? node.getAttributes().getNamedItem("list").getNodeValue()
				: "";
		Parameter parameter = null;
		// Explicit types
		if (StringUtils.equals(isCodeField, TechnicalResourceProvider.YES) || isConstrainedParameter(type))
		{
			parameter = new ConstrainedParameter();
		}
		else if (type.equalsIgnoreCase(ParameterType.SEARCH_POPUP))
		{
			String subType = node.getAttributes().getNamedItem("subtype") != null
					? node.getAttributes().getNamedItem("subtype").getNodeValue()
					: "";
			parameter = new SearchPopupParameter(subType);
		}
		else if (type.equalsIgnoreCase(ParameterType.AMOUNT))
		{
			parameter = new AmountParameter();
		}
		else if (type.equalsIgnoreCase(ParameterType.DATE))
		{
			parameter = new DateParameter();
		}
		else if (type.equalsIgnoreCase(ParameterType.RANGE))
		{
			parameter = new RangeParameter();
		}
		else if (type.equalsIgnoreCase(ParameterType.EXPORT))
		{
			parameter = new ParameterExport();
		}
		else if (type.equalsIgnoreCase(ParameterType.COUNTER_CURRENCY))
		{
			parameter = new ParameterCounterCurrency();
		}
		else if ("y".equals(isBatchParameter))
		{
			parameter = new Parameter();
			parameter.setBatchParameter(true);
		}
		else if (type.equalsIgnoreCase(ParameterType.AMOUNT_RANGE))
		{
			parameter = new AmountRangeParameter();
		}
		else if (type.equalsIgnoreCase(ParameterType.AVAILABLE_TIME_FRAMES))
		{
			parameter = new TimeFrameRangeParameter();
		}
		else if (TechnicalResourceProvider.YES.equals(isClubbed))
		{
			parameter = new ClubbedParameter();
		}
		else if (ParameterType.RETENTION_PERIOD.equalsIgnoreCase(type))
		{
			parameter = new DateParameter();
		}
		else
		{
			// Try to instantiate dynamically the parameter based on its type
			boolean isInstantiated = false;
			try
			{
				if(StringUtils.isNotBlank(type)){
					parameter = (Parameter) Class.forName(type).newInstance();
					isInstantiated = true;
				}
			}
			catch (InstantiationException e)
			{
				LOG.error("Error when instantiating Parameter : " + e.getMessage());
			}
			catch (IllegalAccessException e)
			{
				LOG.error("Error when instantiating Parameter : " + e.getMessage());
			}
			catch (ClassNotFoundException e)
			{
				LOG.warn("Error when instantiating Parameter : " + e.getMessage());
			}
			
			// Implicit types{
			if (!isInstantiated)
			{
				parameter = searchParameterType(node, listDef, parameter);
			}			
		}
		if (parameter != null)
		{
			parameter.fromNode(node);			
		}
		return parameter;
	}
	@SuppressWarnings("unchecked")
	private static void init()
	{
		types = new Hashtable();
		// Amounts
		types.put(TechnicalResourceProvider.AMT, AmountParameter.class);
		types.put("tnx_amt", AmountParameter.class);
		types.put("liab_amt", AmountParameter.class);
		types.put("bg_amt", AmountParameter.class);
		types.put("bg_liab_amt", AmountParameter.class);
		types.put("contract_amt", AmountParameter.class);
		types.put("dm_amt", AmountParameter.class);
		types.put("ec_amt", AmountParameter.class);
		types.put("ec_liab_amt", AmountParameter.class);
		types.put("fin_amt", AmountParameter.class);
		types.put("fin_liab_amt", AmountParameter.class);
		types.put("ft_amt", AmountParameter.class);
		types.put("ic_amt", AmountParameter.class);
		types.put("ic_liab_amt", AmountParameter.class);
		types.put("lc_amt", AmountParameter.class);
		types.put("lc_liab_amt", AmountParameter.class);
		types.put("lmt_amt", AmountParameter.class);
		types.put("min_lmt_amt", AmountParameter.class);
		types.put("sg_amt", AmountParameter.class);
		types.put("sg_liab_amt", AmountParameter.class);
		// Dates
		types.put("amd_date", DateParameter.class);
		types.put("appl_date", DateParameter.class);
		types.put("contract_date", DateParameter.class);
		types.put("evt_date", DateParameter.class);
		types.put("exp_date", DateParameter.class);
		types.put("int_maturity_date", DateParameter.class);
		types.put("int_start_date", DateParameter.class);
		types.put("iss_date", DateParameter.class);
		types.put("validation_dttm", DateParameter.class);
		types.put("last_ship_date", DateParameter.class);
		types.put("maturity_date", DateParameter.class);
		types.put("prep_date", DateParameter.class);
		types.put("tenor_maturity_date", DateParameter.class);
		types.put("tenor_start_date", DateParameter.class);
		types.put("tnx_val_date", DateParameter.class);
		types.put("bo_ctl_dttm", DateParameter.class);
		types.put("bo_inp_dttm", DateParameter.class);
		types.put("bo_release_dttm", DateParameter.class);
		types.put("ctl_dttm", DateParameter.class);
		types.put("inp_dttm", DateParameter.class);
		types.put("release_dttm", DateParameter.class);
		types.put("inception_date", DateParameter.class);
		types.put("settlement_date", DateParameter.class);
		types.put("date_time", DateParameter.class);
		// types.put("value_date", DateParameter.class);
		types.put(ParameterType.CHARGE_STATUS, ConstrainedParameter.class);
		types.put(ParameterType.CHARGE_CODE, ConstrainedParameter.class);
		types.put("entity", DynamicParameter.class);
		types.put("EntityAccount@entity@abbv_name", DynamicParameter.class);
		types.put("UserAccount@EntityAccount@entity@abbv_name", DynamicParameter.class);
		types.put("outstanding_repayment_amt", AmountParameter.class);
		types.put(ParameterType.CHARGE_CODE, ConstrainedParameter.class);
		
		Properties paramProp = new Properties();
		String parameterKey = null ;
		String parameterClass = null ;
		try(InputStream in = PortalResources.getResource(PARAMETER_PROPERTY_PATH).openStream())
		{
			
			paramProp.load(in);
			Enumeration paramEnum = paramProp.keys();
			while (paramEnum.hasMoreElements())
			{
				parameterKey = paramEnum.nextElement().toString();
				parameterClass = paramProp.get(parameterKey).toString();
				types.put(parameterKey, Class.forName(parameterClass).newInstance().getClass());
				
			} 
		}
		catch (FileNotFoundException e1)
		{
			LOG.error("File Not found in  parameter.properties", e1);
		}
		catch (IOException e1) 
		{
			LOG.error("Error in opening file", e1);
		}
		catch (InstantiationException e)
		{
			LOG.error("Exception in instantiating new class" , e);
		}
		catch (IllegalAccessException e)
		{
			LOG.error("Illegal Access Exception" , e);
		} 
		catch (ClassNotFoundException e)
		{
			LOG.error("Class Not found Exception " , e);
		}
	}

	/**
	 * When a parameter's type is not explicit in a listdef, we must guess its type.<br>
	 * To guess the type, we search where and how the parameter is used.
	 *
	 * @param node
	 * @param listDef
	 * @param parameter
	 * @return a properly typed parameter
	 * @throws DOMException
	 */
	private static Parameter searchParameterType(Node node, ListDef listDef, Parameter parameter)
			throws DOMException
	{
		// We must guess the parameter type.
		final String parameterName = node.getAttributes().getNamedItem("name") != null
				? node.getAttributes().getNamedItem("name").getNodeValue()
				: "";
		String fullColumnName = null;
		search:
		{
			LOG.debug("\tSearching use of parameter: " + parameterName);
			// Search candidates' criterias, in the XML
			for (Iterator ite = listDef.getCandidateNodes(); ite.hasNext();)
			{
				Node candidateNode = (Node) ite.next();
				NodeList children = candidateNode.getChildNodes();
				for (int i = 0; i < children.getLength(); ++i)
				{
					String name = children.item(i).getNodeName();
					if (name.equals("filter"))
					{
						Node filterNode = children.item(i);
						NodeList filterChildren = filterNode.getChildNodes();
						for (int j = 0; j < filterChildren.getLength(); ++j)
						{
							if (filterChildren.item(j).getNodeName().equals(Criteria.XML_TAG))
							{
								Node criteriaNode = filterChildren.item(j);
								NodeList criteriaChildren = criteriaNode.getChildNodes();
								for (int k = 0; k < criteriaChildren.getLength(); ++k)
								{
									// Extract Value node
									Node child = criteriaChildren.item(k);
									if (child.getNodeName().equalsIgnoreCase("value"))
									{
										try
										{
											if (child.getAttributes()
													.getNamedItem("type")
													.getNodeValue()
													.equalsIgnoreCase("parameter")
													&& DOMTools.getNodeValue(child)
															.trim()
															.equalsIgnoreCase(parameterName))
											{
												// Extract Column node
												for (int l = 0; l < criteriaChildren.getLength(); ++l)
												{
													Node child2 = criteriaChildren.item(l);
													if (child2.getNodeName().equalsIgnoreCase("column"))
													{
														fullColumnName = child2.getAttributes()
																.getNamedItem("name")
																.getNodeValue();
														LOG.debug(
																"\t\tFound use with column: "
																		+ fullColumnName);
														// hurry out ASAP
														break search;
													}
												}
											}
										}
										catch (DOMException e)
										{
											LOG.error("Error occured", e);
										}
									}
								}
							}
						}
					}
				}
			}
			// Search ListDef's criterias
			for (Iterator ite = listDef.getFilters().iterator(); ite.hasNext();)
			{
				Filter filter = (Filter) ite.next();
				// My own private visitor
				final class InnerVisitor implements FilterVisitor
				{

					private final Logger LOG = LoggerFactory.getLogger(InnerVisitor.class);

					private String columnName;

					public String getColomnName()
					{
						return this.columnName;
					}

					public void visit(Criteria aCriteria)
					{
						if (aCriteria.getValue().getXMLTag().equals(ParameterValue.PARAMETER)
								&& aCriteria.getValue().toString().equalsIgnoreCase(parameterName))
						{
							this.columnName = aCriteria.getField().getName();
							LOG.debug("\t\tFound use with column: " + this.columnName);
						}
					}

					public void visit(Filter aFilter)
					{
						for (Iterator<FilterElement> iteElts = aFilter.elements(); iteElts.hasNext();)
						{
							FilterElement element = iteElts.next();
							element.accept(this);
						}
					}
				}
				InnerVisitor visitor = new InnerVisitor();
				filter.accept(visitor);
				if (visitor.getColomnName() != null)
				{
					fullColumnName = visitor.getColomnName();
				}
			}
		}
		Parameter resultParameter = parameter;
		if (fullColumnName == null)
		{
			resultParameter = new Parameter();
			resultParameter.setHidden(true);
			LOG.debug("Cannot found use of parameter: " + parameterName + ", it is discarded.");
		}
		else
		{
			String columnName = null;
			// todo: distinction between fullName and name Takes into account references
			if (fullColumnName.lastIndexOf('@') != -1)
			{
				columnName = fullColumnName.substring(fullColumnName.lastIndexOf('@') + 1);
			}
			if ((columnName != null) && types.containsKey(columnName))
			{
				try
				{
					resultParameter = (Parameter) ((Class) types.get(columnName)).newInstance();
					resultParameter.setColumnName(columnName);
				}
				catch (Exception e)
				{
					LOG.error("Error occured", e);
				}
			}
			else if (types.containsKey(fullColumnName))
			{
				try
				{
					resultParameter = (Parameter) ((Class) types.get(fullColumnName)).newInstance();
					resultParameter.setColumnName(fullColumnName);
				}
				catch (Exception e)
				{
					LOG.error("Error occured", e);
				}
			}
			else if (BusinessCodesResourceProvider.containsKey(fullColumnName))
			{
				// Constrained Type
				resultParameter = new ConstrainedParameter();
				resultParameter.setType(fullColumnName);
				resultParameter.setColumnName(fullColumnName);
			}
			else
			{
				// Free Format Type
				resultParameter = new Parameter();
			}
		}
		return resultParameter;
	}
	
	protected static boolean isConstrainedParameter(String type) {
		if (type.equalsIgnoreCase(ParameterType.AVAILABLE_PRODUCTS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_PRODUCTS_BY_BUSINESS_AREA)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_REPORTS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_MASTER_PRODUCTS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_MASTER_REPORTS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_CUSTOMER_REFERENCE)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_LN_BORROWER_REFERENCE)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_DEAL_FOR_CUSTOMER)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_FACILITY_FOR_DEAL)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_PRICING_OPTION_FOR_FACILITY)
				|| type.equalsIgnoreCase(ParameterType.DEAL_CURRENCY)
				|| type.equalsIgnoreCase(ParameterType.AVALIABLE_SUB_PRODUCT_TYPE)
				|| type.equalsIgnoreCase(ParameterType.CLIENT_FILEUPLOAD_AVALIABLE_FILE_TYPE)
				|| type.equalsIgnoreCase(ParameterType.ELIGIBILITY_STATUS)
				|| type.equalsIgnoreCase(ParameterType.LICENSE_TYPES)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_REFERENCE)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_LOAN_STATUS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_LOAN_TRANSACTION_TYPE)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_LOAN_SWINGLINE_TRANSACTION_TYPE)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_LOAN_TRANSACTION_STATUS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_FEE_STATUS)
				|| type.equalsIgnoreCase(ParameterType.PAYMENT_STATUS)
				|| type.equalsIgnoreCase(ParameterType.BANK_INVOICE_STATUS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_FEE_PRODUCT)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_BOOLEAN_STRINGS)
				|| type.equalsIgnoreCase(ParameterType.AVAILABLE_PHARASE_PRODUCTS)
				|| ParameterType.AVAILABLE_CHARGE_CODE.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_CLEARING_CODE.equalsIgnoreCase(type)
				|| ParameterType.CATEGORY.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_SUB_TRANSACTION_TYPE.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_TRANSACTION_TYPE.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_PRODUCT_STATUS.equalsIgnoreCase(type)
				|| (ParameterType.AVALIABLE_TRANSACTION_STATUS.equalsIgnoreCase(type))
				|| (ParameterType.SE_ADVICES_TYPE.equalsIgnoreCase(type))
				|| (ParameterType.AVAILABLE_SUB_TRANSACTION_STATUS.equalsIgnoreCase(type))
				|| (ParameterType.AVAILABLE_TRADE_SUB_TRANSACTION_STATUS.equalsIgnoreCase(type))
				|| ParameterType.AVAILABLE_MULTI_SHIPMENT_CODE.equalsIgnoreCase(type)
				|| (ParameterType.AVAILABLE_FUND_TRANSFER_TYPE.equalsIgnoreCase(type))
				|| (ParameterType.AVAILABLE_TMA_STATUS.equalsIgnoreCase(type))
				|| ParameterType.TMA_MESSAGE_TYPE.equalsIgnoreCase(type)
				|| ParameterType.INTEND_NOTICE_DAYS.equalsIgnoreCase(type)
				|| ParameterType.AUTO_ROLLOVER.equalsIgnoreCase(type)
				|| ParameterType.FEE_RID.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_BULK_TYPE.equalsIgnoreCase(type)
				|| ParameterType.FILE_TYPE_BULKUPLOAD.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_BULK_PAYROLL_TYPES.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_TD_INSTRUCTIONS_TYPE.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_TD_TENOR_TERM_CODE.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_TD_TENOR_TERM_NUMBER.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_TRADE_TRANSACTION_TYPE.equalsIgnoreCase(type)
				|| ParameterType.ESCAPE.equalsIgnoreCase(type)
				|| ParameterType.ALERT_TYPE.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_EVENT_TYPE.equalsIgnoreCase(type)
				|| ParameterType.AVAILABLE_CUSTOMER_REFERENCE_ONLY.equalsIgnoreCase(type)) {
			return true;
		} else {
			return false;
		}
	}
}
