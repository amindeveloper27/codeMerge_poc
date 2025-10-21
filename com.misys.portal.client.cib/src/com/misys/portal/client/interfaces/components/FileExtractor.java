/*
 * (c) Copyright 2002 NEOMAlogic.
 * All Rights Reserved.
 */
package com.misys.portal.client.interfaces.components;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.interfaces.services.Interfaces;
import com.misys.portal.interfaces.util.InterfaceUtil;

/**
 * A class to write to a file.
 */
public class FileExtractor extends AbstractObjectProducer implements ObjectConsumer
{
	protected static final Logger LOG = LoggerFactory.getLogger(FileExtractor.class);
			
	private static String type;

	private static String subtype;

	// Component's parameters
	private static final String NAME = "filename.name";

	private static final String TYPE = "type";

	private static final String SUBTYPE = "subtype";

	// Environment Variables to setup file's types
	private static final String FILETYPE_ENVIRONMENT_PROPERTY = "filetype";

	private static final String FILETYPE_PRODUCT_XML = "product_xml";

	private static final String FILETYPE_PRODUCT_ATTACHMENT = "product_attachment";

	private static final String FILETYPE_REPORT = "report";

	private static final String FILETYPE_PDF = "pdf";

	private static final String FILETYPE_SWIFT = "swift";

	private static final String FILETYPE_PDU = "PDU";

	private static final String FILETYPE_ZIP = "Zip";

	// default type
	private static final String RECORD_SUB_TYPE_PRODUCT_XML = "01";

	private static final String RECORD_SUB_TYPE_PRODUCT_ATTACHMENT = "02";

	private static final String RECORD_SUB_TYPE_REPORT = "03";

	private static final String RECORD_SUB_TYPE_PDF = "04";

	private static final String RECORD_SUB_TYPE_SWIFT = "05";

	private String instance;

	private static final String IS_DYNAMIC_FILENAME = "filename.isDynamic";

	private static final String IS_DYNAMIC_DIRECTORY = "directory.isDynamic";

	private static final String DIRECTORY = "directory.name";

	private static final String DIRECTORY_OVERRIDE = "directory.override";

	private boolean isFirst = true;

	private boolean dirOverride = false;
	
	private String encoding;

	protected OutputStream out;

	/**
	 * @return the directory name
	 */
	protected String getDirectoryname()
	{
		boolean isDynamic = ((getConfiguration().getProperty(IS_DYNAMIC_DIRECTORY) != null) && "true".equals(getConfiguration().getProperty(
				IS_DYNAMIC_DIRECTORY)));

		String name = getConfiguration().getProperty(DIRECTORY);

		if (isDynamic)
		{
			Object object = getEnvironment().getEntry(name);
			if (object != null)
			{
				return object.toString();
			}
			LOG.error("Environment entry: " + name + " undefined.");
		}
		return name;
	}

	/**
	 * @return the file name
	 */
	protected String getFilename()
	{
		boolean isDynamic = "true".equals(getConfiguration().getProperty(IS_DYNAMIC_FILENAME));
		String name = getConfiguration().getProperty(NAME);

		if (isDynamic)
		{
			Object object = getEnvironment().getEntry(name);
			if (object != null)
			{
				return object.toString();
			}
			LOG.error("Environment entry: " + name + " undefined.");
		}
		return name;
	}

	/*
	 * @see StreamConsumer#handle(int)
	 */
	public void handle(Object object) throws InterfaceException
	{
		byte[] xmlbytes = objectToString(object);
		if ((this.out != null) || ((this.out == null) && openFile()))
		{
			try
			{
				if (xmlbytes != null)
				{
					this.out.write(xmlbytes);
					this.out.flush();
					this.out.close();
					this.out = null;
				}
				else
				{
					this.out.write(xmlbytes);
					this.out.flush();
					this.out.close();

					String mode = (String) getEnvironment().getEntry(MODE);
					if (MODE_TEST.equals(mode))
					{
						// if in test mode, put the byte array directly into the environment
						byte[] test_result = ((ByteArrayOutputStream) this.out).toByteArray();
						InterfaceUtil.putInTestResults(
								getEnvironment(),
									this.getClass().getSimpleName(),
									test_result);
					}

					// Reset FileWriter in order to be called several times.
					this.out = null;
				}
			}
			catch (IOException e)
			{
				throw new InterfaceException("Exception on Generate PDF File", e);
			}
		}
		else
		{
			if (this.isFirst)
			{
				this.isFirst = false;
				throw new InterfaceException("Unable to write to the file: " + getFilename());
			}
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.interfaces.core.Component#init()
	 */
	@Override
	public void init()
	{
		this.dirOverride = "true".equals(getConfiguration().getProperty(DIRECTORY_OVERRIDE));
		this.encoding = Interfaces.getEncoding();
		type = getConfiguration().getProperty(TYPE);
		subtype = getConfiguration().getProperty(SUBTYPE);

	}

	/**
	 * Open a file to write to.
	 * 
	 * @return <tt>true</tt> if file can be open, <tt>false</tt> otherwise.
	 */
	protected boolean openFile()
	{
		String mode = (String) getEnvironment().getEntry(MODE);
		if (MODE_TEST.equals(mode))
		{
			// in case it's in test mode, just create a output stream to receive the result
			this.out = new ByteArrayOutputStream();
			LOG.info("The FileWriter has been called in TEST mode. Writing contents to memory.");
			return true;
		}
		else
		{
			String filename = null;
			String directory = getDirectoryname();

			if ((directory != null) && (directory.trim().length() == 0))
			{
				directory = null;
			}
			try
			{
				filename = getFilename();

				if (filename != null)
				{
					File file;
					if (directory != null)
					{
						if (this.dirOverride)
						{
							file = new File(directory, new File(filename).getName());
						}
						else
						{
							file = new File(directory, filename);
						}
					}
					else
					{
						file = new File(filename);
					}
					File parent = file.getParentFile();
					if ((parent != null) && !parent.exists())
					{
						if (!parent.mkdirs())
						{
							LOG.error("Unable to create directories structure.");
							return false;
						}
					}

					this.out = new BufferedOutputStream(new FileOutputStream(file));
					LOG.info("The file: " + file + " has been successfully opened.");
					return true;
				}
				LOG.error("The name of the file to create is null, abort process.");
				return false;
			}
			catch (IOException e)
			{
				LOG.error("Unable to create the file: " + filename + '.', e);
				return false;
			}
		}

	}
	/**
	 * @return the String representation of an objectoget
	 * @param object the object to transform.
	 */
	protected byte[] objectToString(Object object)
	{
		byte[] objectBytes;
		if (object == null)
		{
			return new byte[0];
		}
		if (object instanceof byte[])
		{
			return (byte[]) object;
		}

		if (getSubType() != null && getSubType().equals(RECORD_SUB_TYPE_PRODUCT_ATTACHMENT))
		{
			if (object instanceof String)
			{
				try
				{
					objectBytes = object.toString().getBytes(this.encoding);
				}
				catch (final UnsupportedEncodingException e)
				{
					LOG.warn("The encoding " + this.encoding + " is not supported.", e);

					// Try reading without encoding.
					objectBytes = object.toString().getBytes();
				}

				return objectBytes;
			}
		}

		if (getSubType() != null && getSubType().equals(RECORD_SUB_TYPE_PRODUCT_ATTACHMENT))
		{
			ByteArrayOutputStream buffer = new ByteArrayOutputStream();
			if (object instanceof File)
			{

				File file = (File) object;
				try
				{
					FileInputStream fin = new FileInputStream(file);
					byte[] temp = new byte[1024];
					int read;

					try
					{
						while ((read = fin.read(temp)) >= 0)
						{
							buffer.write(temp, 0, read);
						}
						buffer.flush();
						buffer.close();
						fin.close();

					}
					catch (IOException e)
					{
						GTPException.log("Exception while closing the reading the ZIP file", e);
					}

					// byte[] data = buffer.toByteArray();
				}
				catch (FileNotFoundException e)
				{
					GTPException.log("File Not Found in the uploaded ZIP", e);
				}
				finally
				{
					file.delete();
				}

			}
			return buffer.toByteArray();
		}

		try
		{
			objectBytes = object.toString().getBytes(this.encoding);
		}
		catch (final UnsupportedEncodingException e)
		{
			LOG.warn("The encoding " + this.encoding + " is not supported.", e);

			// Try reading without encoding.
			objectBytes = object.toString().getBytes();
		}

		return objectBytes;
	}
	private String getSubType()
	{
		// first get it in environment
		if (getEnvironment().getEntry(FILETYPE_ENVIRONMENT_PROPERTY) != null)
		{
			if (FILETYPE_PRODUCT_XML.equals(getEnvironment().getEntry(FILETYPE_ENVIRONMENT_PROPERTY)))
			{
				return RECORD_SUB_TYPE_PRODUCT_XML;
			}
			else if (FILETYPE_PRODUCT_ATTACHMENT.equals(getEnvironment().getEntry(
					FILETYPE_ENVIRONMENT_PROPERTY)))
			{
				return RECORD_SUB_TYPE_PRODUCT_ATTACHMENT;
			}
			else if (FILETYPE_REPORT.equals(getEnvironment().getEntry(FILETYPE_ENVIRONMENT_PROPERTY)))
			{
				return RECORD_SUB_TYPE_REPORT;
			}
			else if (FILETYPE_PDF.equals(getEnvironment().getEntry(FILETYPE_ENVIRONMENT_PROPERTY)))
			{
				return RECORD_SUB_TYPE_PDF;
			}
			else if (FILETYPE_SWIFT.equals(getEnvironment().getEntry(FILETYPE_ENVIRONMENT_PROPERTY)))
			{
				return RECORD_SUB_TYPE_SWIFT;
			}
			else if (FILETYPE_PDU.equals(getEnvironment().getEntry(FILETYPE_ENVIRONMENT_PROPERTY)))
			{
				return RECORD_SUB_TYPE_PRODUCT_XML;
			}
			else if (FILETYPE_ZIP.equals(getEnvironment().getEntry(FILETYPE_ENVIRONMENT_PROPERTY)))
			{
				return RECORD_SUB_TYPE_PRODUCT_ATTACHMENT;
			}
			return RECORD_SUB_TYPE_PRODUCT_XML;
		}
		// second get in local configuration
		else if (subtype != null)
		{
			return subtype;
		}
		return null;
	}

}