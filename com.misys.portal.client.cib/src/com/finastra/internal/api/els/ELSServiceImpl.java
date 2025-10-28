package com.finastra.internal.api.els;

import com.finastra.els.services.ELSIntegrationService;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tracer.GTPException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ELSServiceImpl implements ELSService {
  private static final Logger LOG = LoggerFactory.getLogger(ELSServiceImpl.class);
  
  @Autowired
  ELSIntegrationService elsIntService;
  
  private static Map<String, Object> siteLicenseDetails = new HashMap<>();
  
  private ScheduledExecutorService scheduledExecutor;
  
  private static final String RETRY_ELIGIBLE = "RETRY_ELIGIBLE";
  
  private static final String ATTEMPT_COUNT = "ATTEMPT_COUNT";
  
  private static final String RETRY_RESPONSE = "R";
  
  static {
    siteLicenseDetails.put("ATTEMPT_COUNT", Integer.valueOf(0));
  }
  
  public JSONObject getSiteLicenseValidity() {
    JSONObject responseJSON = new JSONObject();
    responseJSON.put("SITE_LICENSE_VALID", siteLicenseDetails.get("SITE_LICENSE_VALID"));
    return responseJSON;
  }
  
  public boolean isSiteLicenseValid() {
    return ((Boolean)siteLicenseDetails.get("SITE_LICENSE_VALID")).booleanValue();
  }
  
  public JSONObject getSiteLicenseValidityOnStartUp() {
    LOG.debug("ENTERING:: checkSiteLicenseValidityOnStartUp() method of ELSServiceImpl Class");
    boolean isValid = false;
    try {
      String licenseResponse = this.elsIntService.checkSiteLicenseValidity("FinastraCorporateChannels");
      if (StringUtils.equals(licenseResponse, "Y"))
        isValid = true; 
    } catch (GTPException e) {
      LOG.error("Exception occured while checking site license validity.", (Throwable)e);
    } 
    siteLicenseDetails.put("SITE_LICENSE_VALID", true);
    LOG.debug("EXITING:: checkSiteLicenseValidityOnStartUp() method of ELSServiceImpl Class");
    return getSiteLicenseValidity();
  }
  
  public boolean getMXSiteLicenseValidityOnStartUp() {
    LOG.debug("ENTERING:: getMXSiteLicenseValidityOnStartUp() method of ELSServiceImpl Class");
    if (DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS) {
      boolean isValid = false;
      try {
        String licenseResponse = this.elsIntService.checkSiteLicenseValidity("FinastraCorporateChannelsMXSITE");
        if (StringUtils.equals(licenseResponse, "Y"))
          isValid = true; 
      } catch (GTPException e) {
        LOG.error("Exception occured while checking site license validity.", (Throwable)e);
      } 
      siteLicenseDetails.put("MX_SITE_LICENSE_VALID", Boolean.valueOf(isValid));
      LOG.debug("EXITING:: getMXSiteLicenseValidityOnStartUp() method of ELSServiceImpl Class");
      return isValid;
    } 
    LOG.debug("EXITING:: getMXSiteLicenseValidityOnStartUp() method of ELSServiceImpl Class");
    return true;
  }
  
  public void checkFCCSiteLicenseValidity() {
    LOG.debug("Entering checkSiteLicenseValidity() method of ELSServiceImpl Class");
    boolean isValid = false;
    try {
      String licenseResponse = this.elsIntService.checkSiteLicenseValidity("FinastraCorporateChannels");
      if (StringUtils.equals(licenseResponse, "Y")) {
        isValid = true;
      } else if (StringUtils.equals(licenseResponse, "R")) {
        performRetry();
      } 
    } catch (GTPException e) {
      LOG.error("Exception occured while checking site license validity.", (Throwable)e);
    } finally {
      siteLicenseDetails.put("SITE_LICENSE_VALID", Boolean.valueOf(isValid));
    } 
  }
  
  private void performRetry() {
    siteLicenseDetails.put("RETRY_ELIGIBLE", Boolean.valueOf(true));
    if (this.scheduledExecutor == null || this.scheduledExecutor.isShutdown()) {
      this.scheduledExecutor = Executors.newSingleThreadScheduledExecutor();
      this.scheduledExecutor.scheduleAtFixedRate(() -> setRetryifEligible(), 
          
          0L, getELSValidityCheckRetryInterval(), TimeUnit.SECONDS);
    } 
  }
  
  public int getELSValidityCheckRetryInterval() {
    return DefaultResourceProvider.ELS_LICENSE_VALIDITY_CHECK_RETRY_INTERVAL;
  }
  
  private void setRetryifEligible() {
    siteLicenseDetails.put("ATTEMPT_COUNT", Integer.valueOf(((Integer)siteLicenseDetails.get("ATTEMPT_COUNT")).intValue() + 1));
    if (isShutDownApplicable()) {
      LOG.info("Stopping Retry for site license validation");
      siteLicenseDetails.put("ATTEMPT_COUNT", Integer.valueOf(0));
      shutdownScheduledExecuter();
    } else {
      retrySiteLicenseValidity();
    } 
  }
  
  private boolean isShutDownApplicable() {
    return !(((Integer)siteLicenseDetails.get("ATTEMPT_COUNT")).intValue() <= getELSLicenseValidityCheckAttempts() && (
      (Boolean)siteLicenseDetails.get("RETRY_ELIGIBLE")).booleanValue());
  }
  
  public int getELSLicenseValidityCheckAttempts() {
    return DefaultResourceProvider.ELS_LICENSE_VALIDITY_CHECK_ATTEMPTS;
  }
  
  private void shutdownScheduledExecuter() {
    if (this.scheduledExecutor != null)
      this.scheduledExecutor.shutdown(); 
  }
  
  private void retrySiteLicenseValidity() {
    boolean isValid = false;
    boolean isRetryEligible = true;
    try {
      LOG.info("Retry initiated for site license validation. Retry attempt count is: {} ", siteLicenseDetails.get("ATTEMPT_COUNT"));
      String licenseResponse = this.elsIntService.checkSiteLicenseValidity("FinastraCorporateChannels");
      if (StringUtils.equals(licenseResponse, "Y")) {
        isValid = true;
        isRetryEligible = false;
      } else if (StringUtils.equals(licenseResponse, "N")) {
        isRetryEligible = false;
      } 
    } catch (GTPException e) {
      LOG.error("Exception occured while checking site license validity.", (Throwable)e);
    } finally {
      siteLicenseDetails.put("SITE_LICENSE_VALID", Boolean.valueOf(isValid));
      siteLicenseDetails.put("RETRY_ELIGIBLE", Boolean.valueOf(isRetryEligible));
    } 
  }
}
