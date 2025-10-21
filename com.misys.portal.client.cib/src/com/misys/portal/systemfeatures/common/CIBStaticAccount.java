package com.misys.portal.systemfeatures.common;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * Static Account
 *
 */
public class CIBStaticAccount extends StaticAccount {

	/**
	 * Static Account constructor from an account number and entity.
	 */
	
	private static final Logger LOG = LoggerFactory.getLogger(CIBStaticAccount.class);
	
	public void retrieveByAccountNumberAndEntity(String accountNo,
			int companyId, String entity) throws Exception {
		if (accountNo != null && !accountNo.isEmpty()) {
			retrieve(retrieveAccountIdByEntity(accountNo, companyId, entity));
		}
	}
	
	private String retrieveAccountIdByEntity(String accountNo, int companyId,
			String entity) throws Exception {
		//LOG.info("Start - retrieveAccountIdByEntity method.");
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		String sqlQuery = "select account_id from GTP_MASTER_ACCOUNT where account_no = ? and company_id = ? ";
		try {
			int count = 0, bindVarCounter = 0;
			con = PoolBrokerService.getConnection();
			StringBuilder queryBuffer = new StringBuilder(sqlQuery);
			if (StringUtils.isNotBlank(entity)) {
				queryBuffer.append(" and entity in (?,'*')");
			}
			stmt = con.prepareStatement(queryBuffer.toString());
			
			stmt.setString(++bindVarCounter, accountNo);
			stmt.setInt(++bindVarCounter, companyId);
			LOG.info("CIBStaticAccount - retrieveAccountIdByEntity -- accountNo -"+accountNo);
			LOG.info("CIBStaticAccount - retrieveAccountIdByEntity -- companyId -"+companyId);
			if (StringUtils.isNotBlank(entity)) {
				stmt.setString(++bindVarCounter, entity);
				LOG.info("CIBStaticAccount - retrieveAccountIdByEntity -- Entity -"+entity);
			}
			LOG.info("CIBStaticAccount - retrieveAccountIdByEntity -- Query -"+queryBuffer.toString());
			rs = stmt.executeQuery();
			while (rs.next()) {
				accountId = rs.getString(1);
				count++;
			}
			rs.close();

			if (count > 1) {
				throw new GTPException(null, "Account " + accountNo
						+ " is not unique.");
			} else if (count == 0) {
				throw new GTPException(null, "Account " + accountNo
						+ " not found.");
			} else {
				//LOG.info("End - retrieveAccountIdByEntity method.");
				return accountId;
			}

		} catch (Exception exception) {
			//LOG.error("Error during retrieve AccountId By Entity", exception);
			throw exception;
		} finally {
			Utils.closeResources(con, stmt, rs);
		}
	}


}