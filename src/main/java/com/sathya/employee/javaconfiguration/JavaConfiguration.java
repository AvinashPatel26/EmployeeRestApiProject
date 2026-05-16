package com.sathya.employee.javaconfiguration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.sathya.employee.model.AppInfo;
import com.sathya.employee.model.ServerInfo;

@Configuration
@PropertySource("classpath:myprops.properties")
public class JavaConfiguration {

    @Value("${spring.application.name}")
    private String appName;

    @Value("${app.version}")
    private String version;

    @Value("${app.description}")
    private String description;

    @Value("${app.owner}")
    private String owner;

    @Value("${server.port}")
    private int port;

    @Bean
    public ServerInfo serverInfo() {
        ServerInfo serverInfo = new ServerInfo();
        serverInfo.setAppName(appName);
        serverInfo.setVersion(version);
        serverInfo.setDescription(description);
        serverInfo.setOwner(owner);
        serverInfo.setPort(port);
        return serverInfo;
    }
    
    @Bean
    public AppInfo  appInfo() {
    	AppInfo info = new AppInfo();
    		info.setAppName("Sathya Tech");
    		info.setVersion("v1.0");
    		info.setMessage("this is AppInfo");
    		return info;
    	}
    
    
    
}
