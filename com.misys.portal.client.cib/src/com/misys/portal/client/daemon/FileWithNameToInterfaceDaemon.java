package com.misys.portal.client.daemon;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.Turbine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.core.daemon.Daemon;
import com.misys.portal.core.daemon.DaemonConfig;
import com.misys.portal.core.daemon.DaemonEntry;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.interfaces.core.Environment;
import com.misys.portal.interfaces.core.Interface;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.services.Interfaces;

/**
 * This is the daemon responsible for polling a directory for messages. Messages are then inserted into
 * database thru the incoming interfaces.
 */
public class FileWithNameToInterfaceDaemon implements Daemon
{
	private static final Logger LOG = LoggerFactory.getLogger(FileWithNameToInterfaceDaemon.class);
			
	public static final String LOG_PREFIX = "File to GTP interface daemon: ";

	public static final String POLLED_DIRECTORY = "polled.directory";

	public static final String COMPLETED_DIRECTORY = "completed.directory";

	public static final String ERROR_DIRECTORY = "error.directory";

	public static final String INTERFACE_PRODUCT = "interface.product";

	public static final String INTERFACE_STATICDATA = "interface.staticdata";

	public static final String INTERFACE_SWIFT = "interface.swift";

	private static final String INTERFACE_SWIFT_ACK = "interface.swift.acknowledgement";

	private static final String INTERFACE_ENVIRONMENT = "interface.environment.";

	public static final String DATE_FORMAT = "ddMMyyyyHHmmss";

	public static final String ENCODING = "default.charset";

	private static final String INTERFACE_BANKS = "interface.banks";

	protected DaemonConfig config;

	protected DaemonEntry entry;

	protected int result;

	protected int status;

	private HashMap interfaceProperties;

	/**
	 * @see com.misys.portal.core.daemon.Daemon#getDaemonConfig()
	 */
	public DaemonConfig getDaemonConfig()
	{
		return this.config;
	}

	/**
	 * @see com.misys.portal.core.daemon.Daemon#getDaemonEntry()
	 */
	public DaemonEntry getDaemonEntry()
	{
		return this.entry;
	}

	/**
	 * @see com.misys.portal.core.daemon.Daemon#getMessage()
	 */
	public String getMessage()
	{
		return "JMS to GTP Daemon - JMS Queue Receiver";
	}

	/**
	 * @see com.misys.portal.core.daemon.Daemon#getResult()
	 */
	public int getResult()
	{
		return this.result;
	}

	/**
	 * @see com.misys.portal.core.daemon.Daemon#getStatus()
	 */
	public int getStatus()
	{
		return this.status;
	}

	/**
	 * @see com.misys.portal.core.daemon.Daemon#init(com.misys.portal.core.daemon.DaemonConfig,
	 *      com.misys.portal.core.daemon.DaemonEntry)
	 */

	public void init(DaemonConfig aConfig, DaemonEntry anEntry)
	{
		this.config = aConfig;
		this.entry = anEntry;

		// Retrieve interface specific environment properties
		this.interfaceProperties = new HashMap();
		Set daemonPropertiesSet = this.config.getKeys();
		Iterator iterator = daemonPropertiesSet.iterator();
		while (iterator.hasNext())
		{
			String key = iterator.next().toString();
			if (key.startsWith(INTERFACE_ENVIRONMENT))
			{
				String environmentEntry = key.substring(22);
				String value = this.config.getParameter(key);
				if ((value != null) && !"".equals(value))
				{
					this.interfaceProperties.put(environmentEntry, value);
				}
			}
		}
	}

	/**
	 * @see java.lang.Runnable#run()
	 */
	public void run()
	{
		setResult(Daemon.RESULT_PROCESSING);
		log("Entering daemon" + this.getDaemonEntry().getName());

		try
		{
			pollMessages();
		}
		catch (Exception e)
		{
			LOG.error("Error : ", e.toString());
		}

		log("Leaving daemon");
		setResult(Daemon.RESULT_SUCCESS);
	}

	/**
	 * @see com.misys.portal.core.daemon.Daemon#setResult(int)
	 */
	public void setResult(int aResult)
	{
		this.result = aResult;
	}

	/**
	 * @see com.misys.portal.core.daemon.Daemon#setStatus(int)
	 */
	public void setStatus(int aStatus)
	{
		this.status = aStatus;
	}

	/**
	 * Call incoming interfaces to import the product into database
	 * 
	 * @param xml xml product
	 */
	private void importProduct(String xml , String filename) throws InterfaceException
	{
		// Detect Static Data and Products, do not look after '>' to allow attributes
		String interfaceName;
		if (xml.indexOf("{108:") != -1)
		{
			interfaceName = this.config.getParameter(INTERFACE_SWIFT_ACK);
			// Ack format: {1:F21MISYGB20AMTP1290041378}{4:{177:0910290857}{451:0}{108:091028000019292}}
			// String transactionId = swift.substring(swift.indexOf("{108:"), swift.indexOf("}}") - 1);
		}
		if ((xml.indexOf("{2:") != -1) || (xml.indexOf("{1:") != -1))
		{
			interfaceName = this.config.getParameter(INTERFACE_SWIFT);
		}
		else
		{
			interfaceName = this.config.getParameter(INTERFACE_PRODUCT);
		}

		Interface intface = Interfaces.getInterface(interfaceName);
		Environment environment = intface.getEnvironment();
		environment.setEntry("language", JetspeedResources.getString("locale.default.language"));
		environment.setEntry("filename", filename);
		String banks = this.config.getParameter(INTERFACE_BANKS);
		if (banks != null)
		{
			environment.setEntry("banks", Arrays.asList(StringUtils.split(banks, ',')));
		}
		for (Iterator iterator = this.interfaceProperties.keySet().iterator(); iterator.hasNext();)
		{
			String key = iterator.next().toString();
			environment.setEntry(key, this.interfaceProperties.get(key));
		}

		// Launch interface
		intface.run(xml);
		log("message successfully imported.");
	}

	/**
	 * Log a message
	 * 
	 * @param message message to log
	 */
	private void log(String message)
	{
		LOG.debug(LOG_PREFIX + message);
	}

	/**
	 * Poll a directory
	 * 
	 * @param factoryName JMS connection factory JNDI name
	 * @param queueName JMS queue JNDI name
	 */
	private void pollMessages() throws FileNotFoundException
	{
		LOG.debug("Start poll messages");
		File currentFile;
		File incomingDirectory = new File(this.config.getParameter(POLLED_DIRECTORY));
		log(this.config.getParameter(POLLED_DIRECTORY));
		File[] incomingFiles = incomingDirectory.listFiles();

		if (incomingFiles == null)
		{
			return;
		}

		// if (incomingFiles.length > 0)
		/**
		 * MPG-1793, to make the pos file encoding configurable. 
		 */
		String encoding = Turbine.getConfiguration().getString("pos.upload.file.encoding",JetspeedResources.getString(ENCODING));
		for (int counter = 0; counter < incomingFiles.length; counter++)
		{
			//
			// Retrieve the incoming file content
			//
			currentFile = incomingFiles[counter];
			if (!currentFile.isDirectory())
			{
				String currentFilename = currentFile.getName();
				LOG.debug(currentFilename);
				LOG.debug(encoding);
				if (!currentFile.canRead())
				{
					String message = "Unable to read file " + currentFilename;
					LOG.error(LOG_PREFIX + message);
				}
				else
				{
					StringBuffer buf = new StringBuffer();
					Reader reader;
					try
					{
						reader = new BufferedReader(new InputStreamReader(new FileInputStream(
								currentFile), encoding));
						int ch;
						while ((ch = reader.read()) > -1)
						{
							buf.append((char) ch);
						}
						reader.close();
					}
					catch (final FileNotFoundException exc)
					{
						LOG.error(LOG_PREFIX
								+ "UFile "
									+ currentFilename
									+ " not found");
					}
					catch (final UnsupportedEncodingException e)
					{
						LOG.warn("The character encoding "
								+ encoding
									+ " is not supported.", e);
					}
					catch (final IOException exc)
					{
						LOG.error(LOG_PREFIX
								+ "Unable to read file "
									+ currentFilename);
					}

					String xml = new String(buf);

					// Log product keys
					trace(xml);

					// Invoke interfaces
					try
					{
						importProduct(xml, currentFilename);
						final String completedDirectoryPath = this.config.getParameter(COMPLETED_DIRECTORY);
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
			}
		}
	}

	/**
	 * Attempt to extract and log product keys
	 * 
	 * @param message xml message
	 */
	public void trace(String message)
	{
		String ref_id, tnx_id, bo_ref_id;
		int i = message.indexOf("<ref_id>") + 8;
		if (i > 7)
		{
			ref_id = message.substring(i, message.indexOf('<', i)).trim();
		}
		else
		{
			ref_id = "#undefined#";
		}
		i = message.indexOf("<tnx_id>") + 8;
		if (i > 7)
		{
			tnx_id = message.substring(i, message.indexOf('<', i)).trim();
		}
		else
		{
			tnx_id = "#undefined#";
		}
		i = message.indexOf("<bo_ref_id>") + 11;
		if (i > 10)
		{
			bo_ref_id = message.substring(i, message.indexOf('<', i)).trim();
		}
		else
		{
			bo_ref_id = "#undefined#";
		}
		log("About to import the xml message (length: "
				+ message.length()
					+ ") bearing the ref_id: "
					+ ref_id
					+ ", tnx_id: "
					+ tnx_id
					+ " and bo_ref_id: "
					+ bo_ref_id);
	}
}