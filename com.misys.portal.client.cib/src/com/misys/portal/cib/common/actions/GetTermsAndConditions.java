package com.misys.portal.cib.common.actions;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.admin.news.common.NewsAttachment;
import com.misys.portal.common.bulk.field.IdField;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.services.db.PoolBrokerService;

public class GetTermsAndConditions
{
	private static final Logger LOG = LoggerFactory.getLogger(GetTermsAndConditions.class);
	
	private static final String TERMS_AND_CONDITIONS_TITLE = JetspeedResources.getString("cib.terms.and.condition.title");

	protected static final String TC_QUERY = "Select Attach.ATTACHMENT_ID, Attach.FILE_NAME, Attach.FILE_ATTACHMENT, Attach.TITLE, " + 
									"item.ITEM_ID, topic.TITLE, item.START_DISPLAY_DATE, channel.CHANNEL_NAME " +
									"From " + TechnicalResourceProvider.TABLE_NEWS_ATTACHMENT + "  Attach join " +
									TechnicalResourceProvider.TABLE_NEWS_ITEM + "  item on Attach.ITEM_ID = item.ITEM_ID "+
									"join " + TechnicalResourceProvider.TABLE_NEWS_TOPIC + "  topic on item.TOPIC_ID = topic.TOPIC_ID join " + 
									TechnicalResourceProvider.TABLE_NEWS_CHANNEL + " channel " +
									"on channel.CHANNEL_ID = topic.CHANNEL_ID Where topic.TITLE = '" +TERMS_AND_CONDITIONS_TITLE +"' " +
									"and item.START_DISPLAY_DATE = (Select MAX(item1.START_DISPLAY_DATE) " +
									"FROM " + TechnicalResourceProvider.TABLE_NEWS_ITEM + "  item1 join " + 
									TechnicalResourceProvider.TABLE_NEWS_TOPIC + "  topic1 on item1.TOPIC_ID = topic1.TOPIC_ID " +
									"Where topic1.TITLE = '" + TERMS_AND_CONDITIONS_TITLE + "' and Attach.STATUS IS NULL)";
	
	private String TermsAndConditionContent = null;
	
	private IdField attachment_id = new IdField();
	
	private java.sql.Timestamp TermDate = null;
	
	public IdField getAttachment_id()
	{
		return this.attachment_id;
	}

	public String getTerms_And_Condition_Content()
	{
		return this.TermsAndConditionContent;
	}

	public java.sql.Timestamp getTerm_Date()
	{
		return this.TermDate;
	}

	public boolean GetTermsAndConditionContent()
	{
		Connection con = null;
		Statement stmt;
		boolean isfound = false;
		
		try
		{
			con = PoolBrokerService.getConnection();
			LOG.debug("GetTermsAndConditionContent - Query for Retrieval " + TC_QUERY );
			stmt = con.createStatement();
            ResultSet rset = stmt.executeQuery(TC_QUERY.toString());
            if (rset.next())
            {
            	LOG.debug("GetTermsAndConditionContent - Data has Record" );
            	attachment_id.setName("attachment_id");
            	attachment_id.setValue(rset.getInt(1));
            	TermDate = rset.getTimestamp(7);
            	isfound = true;
            }
            
            PoolBrokerService.releaseConnection((Connection)con);

		}
		catch (Exception e1) {
			LOG.debug(e1.getMessage());
		}

		if(attachment_id.getStringValue() != null)
		{
			try
			{
				NewsAttachment newatt = new NewsAttachment();
				newatt.retreiveAttachmentFromId(attachment_id);
				newatt.retrieveAttachmentData();
				byte byteArr[] = newatt.getFile_attachment().getValue();
				InputStream instream = new ByteArrayInputStream(byteArr);
				TermsAndConditionContent = ConvertTools.normalizeForExportedXML(getStringFromInputStream(instream));
			}
			catch (Exception e1) {
				LOG.debug(e1.getMessage());
			}
		}
		
		return isfound;
		
	}

	private String getStringFromInputStream(InputStream is)
	{
		BufferedReader br = null;
		StringBuilder sb = new StringBuilder();
		String line;
		try
		{
			br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
			while ((line = br.readLine()) != null)
			{
				sb.append(line + "\n");
			}
		}
		catch (IOException e)
		{
			LOG.error("IOException" + new GTPException(e.toString()));
		}
		finally
		{
			if (br != null)
			{
				try
				{
					br.close();
				}
				catch (IOException e)
				{
					LOG.error("IOException" + new GTPException(e.toString()));
				}
			}
		}
		return sb.toString();
	}
}
