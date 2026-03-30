package com.via.app.listners;

import java.io.File;
import java.util.Map;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.ServletRegistration;
import jakarta.servlet.annotation.WebListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import via.loadxmlparameters.LoadParameters;
import via.loadxmlparameters.Parameters;


@WebListener
public class StartupListner implements ServletContextListener {

	public static final String APP_VERSION = "2.0";
	private static Map<String, String> loginADParams;
	public static String paramsLocation = "";
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = StartupListner.class.getSimpleName();
	private static final String SERVLETS_MAPPING_LOCATION = "ServletsMapping";
    public StartupListner() {
    	//Not in use
    }

    public void contextDestroyed(ServletContextEvent contextEvent)  { 
    	//Not in use
    }

    public void contextInitialized(ServletContextEvent contextEvent)  { 
    	
    	System.out.println("BIM Rating App starting..");
    	
    	paramsLocation = contextEvent.getServletContext()
    										.getInitParameter("paramsLocation");
    	
		
		logger.trace("{}  [{}]Log Inicializado");
		logger.trace("{}  [{}]App version " + APP_VERSION);
		logger.trace("{}  [{}]Params at " + paramsLocation);
		
		contextEvent.getServletContext().setInitParameter("AppVersion", APP_VERSION);

    }
    public static Map<String, String> getLoginADParams() {
    	
    	Parameters params = LoadParameters.getParams(paramsLocation + File.separator + "loginADParams.xml");
    	loginADParams = LoadParameters.getParameterHashMap(params);
    	
    	return loginADParams;
    }


}
