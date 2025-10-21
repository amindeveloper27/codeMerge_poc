package com.misys.portal.report.viewer;

import java.util.HashMap;
import java.util.Map;

import org.apache.turbine.Turbine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A Viewer Factory.
 *
 * @see com.misys.portal.report.viewer.Viewer
 */
public class ViewerFactory {

	private static final Logger LOG = LoggerFactory.getLogger(ViewerFactory.class);

	public static Viewer newViewer(String type) {
		Viewer viewer = null;

		boolean clientViewer = Turbine.getConfiguration().containsKey(type);

		if (!clientViewer) {

			if (type.equalsIgnoreCase(ViewerXML.TYPE)) {
				viewer = new ViewerXML();
			} else if (type.equalsIgnoreCase(ViewerHTML.TYPE)) {
				viewer = new ViewerHTML();
			} else if (type.equalsIgnoreCase(ViewerSwiftMessage.TYPE)) {
				viewer = new ViewerSwiftMessage();
			} else if (type.equalsIgnoreCase(ViewerHTMLHistory.TYPE)) {
				viewer = new ViewerHTMLHistory();
			} else if (type.equalsIgnoreCase(ViewerCSV.TYPE)) {
				viewer = new ViewerCSV();
			} else if (type.equalsIgnoreCase(ViewerPDF.TYPE)) {
				viewer = new ViewerPDF();
			} else if (type.equalsIgnoreCase(ViewerXLS.TYPE)) {
				viewer = new ViewerXLS();
			} else if (type.equalsIgnoreCase(ViewerPrint.TYPE)) {
				viewer = new ViewerPrint();
			} else if (type.equalsIgnoreCase(ViewerSimpleTable.TYPE)) {
				viewer = new ViewerSimpleTable();
			} else if (type.equalsIgnoreCase(ViewerDojoGroups.TYPE)) {
				viewer = new ViewerDojoGroups();
			} else if (type.equalsIgnoreCase(ViewerProcessorResult.TYPE)) {
				viewer = new ViewerProcessorResult();
			} else if (type.equalsIgnoreCase(ViewerJSON.TYPE)) {
				viewer = new ViewerJSON();
			} else if (type.equalsIgnoreCase(ViewerDojo.TYPE)) {
				viewer = new ViewerDojo();
			} else if (type.equalsIgnoreCase(ViewerBatch.TYPE)) {
				viewer = new ViewerBatch();
			} else if (type.equalsIgnoreCase(ViewerChartPDF.TYPE)) {
				viewer = new ViewerChartPDF();
			} else if (type.equalsIgnoreCase(ViewerChartPNG.TYPE)) {
				viewer = new ViewerChartPNG();
			} else if (type.equalsIgnoreCase(ViewerChartSVG.TYPE)) {
				viewer = new ViewerChartSVG();
			} else if (type.equalsIgnoreCase(ViewerZip.TYPE)) {
				viewer = new ViewerZip();
			} else if (type.equalsIgnoreCase(ViewerDialogDojo.TYPE)) {
				viewer = new ViewerDialogDojo();
			} else if (type.equalsIgnoreCase(ViewerTreeDojo.TYPE)) {
				viewer = new ViewerTreeDojo();
			} else if (type.equalsIgnoreCase(ViewerTreeJSON.TYPE)) {
				viewer = new ViewerTreeJSON();
			} else if (type.equalsIgnoreCase(ViewerDialogJSON.TYPE)) {
				viewer = new ViewerDialogJSON();
			} else if (type.equalsIgnoreCase(ViewerBatchJSON.TYPE)) {
				viewer = new ViewerBatchJSON();
			} else if (type.equalsIgnoreCase(ViewerBatchDojo.TYPE)) {
				viewer = new ViewerBatchDojo();
			} else if (type.equalsIgnoreCase(ViewerJSONMobile.TYPE)) {
				viewer = new ViewerJSONMobile();
			} else if (type.equalsIgnoreCase(ViewerJSONStructure.TYPE)) {
				viewer = new ViewerJSONStructure();
			} else if (type.equalsIgnoreCase(ViewerJSONAPI.TYPE)) {
				viewer = new ViewerJSONAPI();
			} else {
				try {
					viewer = (Viewer) Class.forName(type).newInstance();
				}

				catch (InstantiationException e) {
					LOG.error("Error occured", e);
				} catch (IllegalAccessException e) {
					LOG.error("Error occured", e);
				} catch (ClassNotFoundException e) {
					LOG.error("Error occured", e);
				}
			}

		} else {
			String clientviewerclass = Turbine.getConfiguration().getString(type);
			try {
				viewer = (Viewer) Class.forName(clientviewerclass).newInstance();
			} catch (InstantiationException e) {
				LOG.error("Error occured", e);
			} catch (IllegalAccessException e) {
				LOG.error("Error occured", e);
			} catch (ClassNotFoundException e) {
				LOG.error("Error occured", e);
			}
		}
		return viewer;
	}
}
