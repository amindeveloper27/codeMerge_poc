package com.misys.portal.client.product.util;

import java.util.Iterator;

import com.misys.portal.product.common.Document;
import com.misys.portal.product.ic.common.ImportCollectionFile;
import com.misys.portal.product.ls.common.ProductLicenseLink;
import com.misys.portal.product.util.TransactionProductFile;

/**
 * Export a File as XML as defined by its W3C Schema
 */
public class ClientSchemaBasedXMLVisitor extends com.misys.portal.product.util.SchemaBasedXMLVisitor implements
com.misys.portal.product.util.FileVisitor
{
	/**
	 * Constructor
	 */
	public ClientSchemaBasedXMLVisitor()
	{
		super();
	}

	// @Override
	public String toString()
	{
		return this.buffer.toString();
	}

	public void visit(ImportCollectionFile file)
	{
		this.buffer.setLength(0);

		this.buffer.append("<?xml version=\"1.0\"")
				.append(" encoding=\"")
				.append(ENCODING)
				.append("\"?>");
		this.buffer.append(
				"<ic_tnx_record xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:noNamespaceSchemaLocation=\"")
				.append(this.schemaLocation)
				.append("/ic.xsd\">");

		// main product
		this.buffer.append(file.getImportCollection().toExportedXML());

		// banks
		this.buffer.append("<remitting_bank>")
				.append(file.getRemitting_bank().toExportedXML())
				.append("</remitting_bank>");

		this.buffer.append("<collecting_bank>")
				.append(file.getCollecting_bank().toExportedXML())
				.append("</collecting_bank>");

		this.buffer.append("<presenting_bank>")
				.append(file.getPresenting_bank().toExportedXML())
				.append("</presenting_bank>");

		// Linked Licenses
		this.buffer.append("<linked_licenses>");
		for (Iterator ite = file.getListOfLicenses().iterator(); ite.hasNext();)
		{
			this.buffer.append("<license>");
			ProductLicenseLink lsLink = (ProductLicenseLink) ite.next();
			this.buffer.append(lsLink.getLs_ref_id().toExportedXML());
			this.buffer.append(lsLink.getBo_ref_id().toExportedXML());
			this.buffer.append(lsLink.getLs_number().toExportedXML());
			this.buffer.append(lsLink.getLs_allocated_amt().toExportedXML());
			/*this.buffer.append(lsLink.getLs_allocated_add_amt().toExportedXML());*/
			this.buffer.append("</license>");
		}
		this.buffer.append("</linked_licenses>");

		//Description of Goods
		buffer.append("<narrative_description_goods>")
		.append(file.getNarrative_description_goods().toExportedXML())
		.append("</narrative_description_goods>");

		// narrative
		this.buffer.append("<narrative_additional_instructions>")
				.append(file.getNarrative_additional_instructions().toExportedXML())
				.append("</narrative_additional_instructions>");
		this.buffer.append("<bo_comment>")
				.append(file.getBo_comment().toExportedXML())
				.append("</bo_comment>");
		this.buffer.append("<free_format_text>")
				.append(file.getFree_format_text().toExportedXML())
				.append("</free_format_text>");

		// documents record
		this.buffer.append("<documents>");
		for (Iterator iter = file.getListOfDocuments().iterator(); iter.hasNext();)
		{
			Document tempDocument = (Document) iter.next();
			this.buffer.append(tempDocument.toExportedXML());
		}
		this.buffer.append("</documents>");

		// super
		super.visit((TransactionProductFile) file);

		// set end record
		this.buffer.append("</ic_tnx_record>");

	}
}
