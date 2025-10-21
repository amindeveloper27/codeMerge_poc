package com.misys.portal.common.ajax.actions;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONObject;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Retrieve all the file types based on entity selection
 *
 */
public class CIBGetFileTypesForEntities extends AjaxAction
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBGetFileTypesForEntities.class);

	public void doPerform(RunData data) throws Exception
	{
		JSONArray availableFileTypesJSONArray = new JSONArray();
		JSONObject jsonParentObject = new JSONObject();
		String entity = data.getParameters().getString("entity");
		List<Map> fileTypeList = getFileTypes(data, entity);
		Iterator itr = fileTypeList.iterator();
		jsonParentObject.put("identifier", "ID");
		jsonParentObject.put("label", "name");
		while (itr.hasNext())
		{
			Map fileTypeMap = (Map) itr.next();
			String fileType = (String) fileTypeMap.get("FILE_TYPE");
			String flag = (String) fileTypeMap.get("FLAG");
			String fileSystemName = (String) fileTypeMap.get("FILE_SYS_NAME");
			String fileTypeName = (String) fileTypeMap.get("FILE_TYPE_NAME");
			JSONObject jsonObj = new JSONObject();
			jsonObj.put("ID", fileType);
			jsonObj.put("name", fileType);
			jsonObj.put("flag", flag);
			jsonObj.put("fileSystemName", fileSystemName);
			jsonObj.put("fileTypeName", fileTypeName);
			availableFileTypesJSONArray.put(jsonObj);
		}
		jsonParentObject.put("items", availableFileTypesJSONArray);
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
							jsonParentObject.toString().getBytes("UTF-8"));
	}

	private List getFileTypes(RunData data, String entity) throws GTPException
	{
		Connection connection = null;
		PreparedStatement ps = null;
		ResultSet rset = null;
		List<Map> fileTypeList = new ArrayList<Map>();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		try
		{
			PoolBrokerService.getDBAdapter();
			connection = PoolBrokerService.getConnection();
			StringBuilder sqlQuery = new StringBuilder();
			Entity selectedEntity = user.getEntity(entity);
			String bindValue = entity;
			sqlQuery.append(
					"SELECT DISTINCT (DATA_1), DATA_2, DATA_4, DATA_3, KEY_2  FROM "
							+ TechnicalResourceProvider.TABLE_PARAM_DATA
								+ " WHERE KEY_1 in "
								+ "(select bank_abbv_name from "
								+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
								+ " where ");
			
			if(selectedEntity != null)
			{
				if (user.getEntities().size() > 0 && (StringUtils.isEmpty(entity)|| selectedEntity.getEntityReferences().size()>0))
				{	
				sqlQuery.append(
						"reference in "
								+ "(select reference from "
									+ TechnicalResourceProvider.TABLE_ENTITY_REFERENCE
									+ " gtp_entity_reference, "
									+ TechnicalResourceProvider.TABLE_ENTITY
									+ " gtp_entity where gtp_entity_reference.entity_id = gtp_entity.entity_id and gtp_entity.abbv_name = ?)) ");
				}
			}
			else
			{
				sqlQuery.append("customer_abbv_name = ?) ");
				bindValue = user.getCompany_abbv_name();
			}
			sqlQuery.append(" and parm_id = ? ");
			ps = connection.prepareStatement(sqlQuery.toString());
			ps.setString(1, bindValue);
			ps.setString(2, Parameters.GENERIC_FILE_UPLOAD);
			rset = ps.executeQuery();
			while (rset.next())
			{
				String fileType = rset.getString(1);
				String permission = rset.getString(2);
				String flag = rset.getString(3);
				String fileSystemName = rset.getString(4);
				String fileTypeName = rset.getString(5);
				String langfileType = Localization
						.getDecode(language, Parameters.GENERIC_FILE_UPLOAD, fileTypeName);
				if (!langfileType.equals(fileTypeName) && !langfileType.isEmpty())
				{
					fileType = langfileType;
				}
				boolean hasReportTypePermission = GTPSecurityCheck.hasPermission(
						((GTPRunData) data).getUserAcl(),
							permission,
							((GTPUser) data.getUser()).getEntities());
				if (hasReportTypePermission)
				{
					Map fileTypeMap = new HashMap();
					fileTypeMap.put("FILE_TYPE", fileType);
					fileTypeMap.put("FLAG", flag);
					fileTypeMap.put("FILE_SYS_NAME", fileSystemName);
					fileTypeMap.put("FILE_TYPE_NAME", fileTypeName);
					fileTypeList.add(fileTypeMap);
				}
			}
		}
		catch (SQLException sqle)
		{
			LOG.debug("", sqle);
			throw new GTPException(null, "ReferenceIdGenerator", sqle);
		}
		catch (Exception exception)
		{
			LOG.debug("", exception);
			throw new GTPException(null, "ReferenceIdGenerator", exception);
		}
		finally {
			Utils.closeResources(connection, ps, rset);
		}
		return fileTypeList;
	}
}
