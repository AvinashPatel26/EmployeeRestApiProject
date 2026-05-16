package com.sathya.employee.model;

import java.net.InetAddress;
import java.net.UnknownHostException;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServerInfo {
	private String appName;
	private String version;
	private String description;
	private String owner;
	private int  port;
	private String ipAddress;
	@PostConstruct
	public void init() {
		try {
			InetAddress inetAddress = InetAddress.getLocalHost();
			this.ipAddress = inetAddress.getHostAddress();
		}
		catch(UnknownHostException e) {
			this.ipAddress = "unknown";
		}
	}
}
