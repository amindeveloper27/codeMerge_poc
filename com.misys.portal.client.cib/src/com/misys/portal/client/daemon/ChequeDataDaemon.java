package com.misys.portal.client.daemon;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.daemon.Daemon;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.instanceid.Instance;
import com.misys.portal.services.instanceid.InstanceListener;
import com.misys.portal.systemfeatures.common.CSVReader;

public class ChequeDataDaemon extends FileWithNameToInterfaceDaemon implements InstanceListener
{

	private static final Logger LOG = LoggerFactory.getLogger(ChequeDataDaemon.class);
			
	private static final String INSERT_CHEQUE_DATA = "INSERT INTO GTP_CHEQUE_DATA (BRANCH_CODE, BRANCH_NAME, CUSTOMER_NUMBER, CUSTOMER_NAME, INPUT_DATE, CHEQUE_DATE, CHEQUE_AMOUNT, "
				+ "CHEQUE_AMOUNT_COVERED, CHEQUE_CURRENCY, CHEQUE_NUMBER, REFRENCE_NUMBER, DRAWEE_BANK, DRAWEE_B_NAME, DRAWEE_CODE_NO, DRAWEE_CODE_NAME, "
					+ "CHEQUE_STATUS, MATURITY_DATE, CHEQUE_TENOR, CHEQUE_TENOR_BY_MATURITY, TRANSACTION_NUMBER, ENTRY_BRANCH, BATCH_NUMBER, "
						+ "BATCH_DATE, PRODUCT_TYPE, COLLECTION_TYPE, CONTINGENT_ACC,ACCOUNT_CURRENCY, ACCUONT_NUMBER, PRESENTER_BANK, PRESENTER_NAME, CASH, "
							+ "REMARK1, ENTRY_SOURCE, DRAWEE_ACCOUNT, WITHDRAWN, EXCHANGE_RATE, EXMD, SETTLEMENT_TYPE, SETTLEMENT_DISC, REMARK2) VALUES "
								+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public void instanceChange(boolean bMaster)
	{
		LOG.info("instance changed in Cheque Data Daemon." + bMaster);

	}
	public static final String TIME_TO_START = "time.tostart";

	public static final String TIME_OFFSET_HOURS = "time.offset.hours";
	
	public static final String REPORT_DIRECTORY = "report.directory";
	

	public void run()
	{

		String timeToStart = this.getDaemonConfig().getParameter(TIME_TO_START);
		String timeOffset = this.getDaemonConfig().getParameter(TIME_OFFSET_HOURS);
		

		/**
		 * only to check the time interval when both entries are configured.
		 */
		if (!StringUtils.isEmpty(timeToStart) && !timeOffset.isEmpty())
		{
			if (!this.betweenInTime(timeToStart, timeOffset, Calendar.getInstance().getTime()))
			{
				 return;
			}

		}
		else if (!StringUtils.isEmpty(timeToStart) || !StringUtils.isEmpty(timeOffset))
		{
			LOG.error(this.getDaemonEntry().getName()
					+ ", the two time interval configuration entries should be presented together. ");
			return;
		}

		try
		{
			if (Instance.isMasterInstance())
			{
				setResult(Daemon.RESULT_PROCESSING);
				log("Entering daemon" + this.getDaemonEntry().getName());

				try
				{
					pollMessages();
				}
				catch (Exception e)
				{
					LOG.error("Error : ", e);
				}
				log("Leaving Cheque daemon");
				setResult(Daemon.RESULT_SUCCESS);

			}
			else
			{
				LOG.info(this.getDaemonEntry().getName()
						+ " slave instance. leaving the daemon.");
				return;
			}

		}
		catch (Exception e)
		{
			new GTPException(null, "Univeral Daemon Invoke Exception.", e);
			this.setResult(Daemon.RESULT_FAILED);

		}
		finally
		{
			this.setStatus(Daemon.STATUS_PROCESSED);
		}

	}

	/**
	 * check if the current time is for the daemon to execute the polling messages.
	 * 
	 * @param timeToStart
	 * @param offset
	 * @param now
	 * @return
	 */

	private void log(String message)
	{
		LOG.debug( LOG_PREFIX + message);
	}

	private void pollMessages() throws FileNotFoundException, SQLException
	{
		StringBuffer reportLog = new StringBuffer();
//		Log.info(FileWithNameToInterfaceDaemon.class, "Start poll messages");
		File currentFile;
		int success =0,error=0;
		File incomingDirectory = new File(this.config.getParameter(POLLED_DIRECTORY));
		log(this.config.getParameter(POLLED_DIRECTORY));
		File[] incomingFiles = incomingDirectory.listFiles();

		if (incomingFiles == null)
		{
			LOG.info("NO File");
			return;
		}

		for (int counter = 0; counter < incomingFiles.length; counter++)
		{
			Connection con = null;
			Statement stmtAlter = null;	
			PreparedStatement stmt = null;
			try
			{
				LOG.info("Table Truncate Start");
				String delQuery = "TRUNCATE TABLE GTP_CHEQUE_DATA";
				String alterQuery = "ALTER TABLE GTP_CHEQUE_DATA NOLOGGING";
				con = PoolBrokerService.getConnection();
				
				stmtAlter = con.createStatement();
				stmtAlter.executeUpdate(delQuery);
				LOG.info("Truncate executed successfully");
				
				stmtAlter = con.createStatement();
				stmtAlter.executeUpdate(alterQuery);
				LOG.info("NOLOGGING executed successfully");
				
				PoolBrokerService.commitTransaction();
				LOG.info("Table Truncate End");
			}
			catch (Exception e)
			{
				LOG.error(e.toString());
				LOG.error("Table Truncate Error");
		
			}

			
			// Retrieve the incoming file content
			currentFile = incomingFiles[counter];
			String currentCSVFile = incomingFiles[counter].toString();
			if (!currentFile.isDirectory())
			{
				String currentFilename = currentFile.getName();
				LOG.info("Cheque Data Insert Started");
				if (!currentFile.canRead())
				{
					String message = "Unable to read file " + currentFilename;
					LOG.error(LOG_PREFIX + message);
				}
				else
				{		
					int i = 1;
					try
					{
						CSVReader csv = new CSVReader(new FileReader(currentCSVFile));
						String[] row = null;
						
						while((row = csv.readNext()) != null) {
							StringBuffer query = new StringBuffer();
							query.append(INSERT_CHEQUE_DATA);
							stmt = con.prepareStatement(query.toString());
							for (int datacounter = 0; datacounter < row.length; datacounter++)
							{
								
								String dataExist = row[datacounter];	
								if(dataExist.equals("")){
									dataExist=null;
								}
								int dataIndex = datacounter+1;
								stmt.setString(dataIndex, dataExist);
							}

							

							try
							{
								stmt.executeUpdate();
								stmt.close();
								success++;
							}
							catch (SQLException e1)
							{
								reportLog.append(e1.toString()+" Record No:"+i+" "+row+"\n");
								LOG.error(e1.toString()+" Record No: "+i+row);
								error++;
							}
							try
							{
								PoolBrokerService.commitTransaction();
							}
							catch (Exception e1)
							{
								LOG.error(e1.toString()+" Record No: "+i+row);
							}
							i++;
						}						
						csv.close();
					}
					catch (IOException e)
					{
						LOG.error(e.toString());
					}
										
					// Invoke interfaces
					try
					{	final String reportDirectoryPath = this.config.getParameter(REPORT_DIRECTORY);				
						final String completedDirectoryPath = this.config.getParameter(COMPLETED_DIRECTORY);
						if (new File(reportDirectoryPath).exists()){
							final DateFormat formatOfDate = new SimpleDateFormat(DATE_FORMAT);

							
							// Get the extension
							final String extension = "." + formatOfDate.format(new Date());
							final int lastIndex = (currentFilename.lastIndexOf('.') != -1) ? currentFilename.indexOf('.')
									: currentFilename.length() - 1;

							// Update filename with timestamp
							currentFilename = currentFilename.substring(0, lastIndex)
									+ extension
										+ currentFilename.substring(lastIndex, currentFilename.length());

							final File reportFile = new File(reportDirectoryPath
									+ File.separator
										+ currentFilename+"_error.txt");
							final File chequeLog = new File(reportDirectoryPath+ File.separator
									+ currentFilename+"_report.txt");
							try{
							    PrintWriter writer = new PrintWriter(reportFile, "UTF-8");
							    writer.println(reportLog);
							    writer.close();
							} catch (IOException e) {
							   // do something
								LOG.info(e.toString());
							}
							
							try{
							    PrintWriter writer = new PrintWriter(chequeLog, "UTF-8");
							    StringBuffer data = new StringBuffer();
							    int totalRecords = i-1;
							    data.append("Total No Of Records = "+totalRecords+" \n");
							    data.append(System.getProperty("line.separator"));
							    data.append("Success Records = "+success+ "\n");
							    data.append(System.getProperty("line.separator"));							    
							    data.append("Error Records ="+error);
							    writer.println(data);
							    writer.close();
							} catch (IOException e) {
								LOG.info(e.toString());
							}
							
							
						}
						if (new File(completedDirectoryPath).exists())
						{
							// Date format to use
							final DateFormat formatOfDate = new SimpleDateFormat(DATE_FORMAT);

							// Get the extension
							final String extension = "." + formatOfDate.format(new Date());
							final int lastIndex = (currentFilename.lastIndexOf('.') != -1) ? currentFilename.indexOf('.')
									: currentFilename.length() - 1;

							// Update filename with timestamp
							currentFilename = currentFilename.substring(0, lastIndex)
									+ extension
										+ currentFilename.substring(lastIndex, currentFilename.length());

							final File completedFile = new File(completedDirectoryPath
									+ File.separator
										+ currentFilename);

							// Move file to completed directory
							if (!currentFile.renameTo(completedFile))
							{
								final String errorMsg = "There was a problem writing to the completed directory "
										+ completedDirectoryPath;
								LOG.warn(errorMsg);
							}
						}
					}
					catch (Exception t)
					{
						final String errorDirectoryPath = this.config.getParameter(ERROR_DIRECTORY);
						if (new File(errorDirectoryPath).exists())
						{
							// Date format to use
							final DateFormat formatOfDate = new SimpleDateFormat(DATE_FORMAT);

							// Get the extension
							final String extension = "." + formatOfDate.format(new Date());
							final int lastIndex = (currentFilename.lastIndexOf('.') != -1) ? currentFilename.indexOf('.')
									: currentFilename.length() - 1;

							// Update filename with timestamp
							currentFilename = currentFilename.substring(0, lastIndex)
									+ extension
										+ currentFilename.substring(lastIndex, currentFilename.length());

							final File errorFile = new File(errorDirectoryPath
									+ File.separator
										+ currentFilename);

							// Move file to completed directory
							if (!currentFile.renameTo(errorFile))
							{
								final String errorMsg = "There was a problem writing to the error directory "
										+ errorDirectoryPath;
								LOG.warn(errorMsg);
							}
						}
						LOG.error("An error occured during the incoming interface.",
									t);

					}
				}
				LOG.info("Cheque Data Daemon End");
			}
			if (stmt != null)
			{
				try
				{
					stmt.close();					
				}
				catch (final Exception e)
				{
					LOG.error(e.toString());
				}
				stmt = null; // prevent closing twice
			}
			
			if(con != null)
			{
				PoolBrokerService.releaseConnection(con);
				con = null;
			}
		}
	}

	protected boolean betweenInTime(String timeToStart, String offset, Date now)
	{

		/**
		 * any of the configuration is empty, no need to check the time interval.
		 */
		if (StringUtils.isEmpty(timeToStart) || StringUtils.isEmpty(offset))
		{
			return true;
		}

		if (StringUtils.length(timeToStart) != 4)
		{
			LOG.error(this.getDaemonEntry().getName()
								+ " time to start configure is not right, should be of HHMM format. HH in 24 hours format");
			return false;
		}

		if (!(StringUtils.isNumeric(timeToStart) && StringUtils.isNumeric(offset)))
		{
			LOG.error(this.getDaemonEntry().getName()
					+ " time to start configure is not right. ");
			return false;
		}

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(now);

		int nowHHMM = calendar.get(Calendar.HOUR_OF_DAY) * 60 + calendar.get(Calendar.MINUTE);

		Integer HH = Integer.valueOf(timeToStart.substring(0, 2));
		Integer MM = Integer.valueOf(timeToStart.substring(2, 4));
		int toStartHHMM = HH * 60 + MM;

		int hours = Integer.valueOf(offset);

		calendar = Calendar.getInstance();
		calendar.set(Calendar.HOUR_OF_DAY, HH);
		calendar.set(Calendar.MINUTE, MM);
		calendar.add(Calendar.HOUR_OF_DAY, hours);

		int toEndHHMM = calendar.get(Calendar.HOUR_OF_DAY) * 60 + calendar.get(Calendar.MINUTE);

		/**
		 * run in the same day, should not be equal, from like 2000 to 2300
		 */
		if (toStartHHMM < toEndHHMM)
		{
			return (toStartHHMM <= nowHHMM && nowHHMM <= toEndHHMM);
		}

		// from like 23:00 to 05:00
		return nowHHMM >= toStartHHMM || nowHHMM <= toEndHHMM;

	}

	public static void main(String[] args)
	{
		Calendar calendar = Calendar.getInstance();
		calendar.set(Calendar.HOUR_OF_DAY, 14);
		calendar.set(Calendar.HOUR_OF_DAY, 23);
		calendar.set(Calendar.MINUTE, 55);
		calendar.set(Calendar.HOUR_OF_DAY, 2);
		calendar.set(Calendar.MINUTE, 55);
		calendar.set(Calendar.HOUR_OF_DAY, 20);
		calendar.set(Calendar.MINUTE, 55);
		calendar.set(Calendar.HOUR_OF_DAY, 8);
		calendar.set(Calendar.MINUTE, 55);
	}
}
