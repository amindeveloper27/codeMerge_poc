package com.misys.portal.interfaces.components.account;
 
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
 
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
import com.misys.portal.account.services.CreditCardAccountService;
import com.misys.portal.interfaces.core.InitializationException;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.report.generic.GenericInput;
import com.misys.portal.services.rundata.GTPRunData;
 
public class CreditCardAccountProcessor extends AbstractObjectProducer implements ObjectConsumer
{
     
    private static final String ACCOUNT_SERVICE = "com.misys.portal.account.services.CreditCardAccountService";
 
    private static final Logger LOG = LoggerFactory.getLogger(CreditCardAccountProcessor.class);
     
    private static final String TARGETCOMPONENT = "targetComponent";
 
    Map<String, String> envConstants = new HashMap<>();
     
    private static final String FILTER_PARAM = "filterParam";
 
    private static final String USER_DATA = "userData";
 
    private static final String RUN_DATA = "runData";
 
    private static final String MODULE = "module";
     
    private static final String GET_EXTERNAL_STATIC_DATA = "getExternalStaticData";
 
    @Override
    public void handle(Object object) throws InterfaceException {
        JSONObject jsonObj = new JSONObject();
        try {
            Object requestService = null;
            String methodName = "";
            if (object instanceof HashMap) {
                Map map = (HashMap) object;
                methodName = map.get(TARGETCOMPONENT).toString();
            } else if(object instanceof GenericInput) {
                methodName = ((GenericInput) object).getTargetComponent();
                RunData data = ((GenericInput) object).getRunData();
                jsonObj.put(USER_DATA, ((GTPRunData) data).getGtpUser());
                jsonObj.put(RUN_DATA, data);
                if (data.getParameters().get(FILTER_PARAM) != null) {
                    jsonObj.put(FILTER_PARAM, data.getParameters().get(FILTER_PARAM));
                }
                if (data.getParameters().get(MODULE) != null) {
                    jsonObj.put(MODULE, data.getParameters().get(MODULE));
                }
            }
             
            if (GET_EXTERNAL_STATIC_DATA.equals(methodName)) {
                JSONObject jobj = new JSONObject();
                RunData data = ((GenericInput) object).getRunData();
                jobj.put(RUN_DATA, data);
                fire(jobj);
            } else {
                Method methodInvoker = Class.forName(ACCOUNT_SERVICE)
                        .getDeclaredMethod(methodName, Map.class, Object.class, JSONObject.class);
 
                CreditCardAccountService refIdService = (CreditCardAccountService) TurbineServices.getInstance()
                        .getService(CreditCardAccountService.SERVICE_NAME);
                requestService = methodInvoker
                        .invoke(refIdService, envConstants, object, jsonObj);
                 
                 
                fire(requestService);
            }
 
        } catch (InterfaceException e) {
            LOG.error("handle method in PaymentsProcessor Exception: ", e);
            throw new InterfaceException(e.getMessage(), e);
        } catch (Exception e) {
            LOG.info("Exception: ", e);
        }
    }
 
    @Override
    public void init() throws InitializationException {
    }
}