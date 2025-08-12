package ch.devprojects.dashboard.dto;

public class InfoResponse {
	
	private String appName;
	private String version;
	private String deployedAt;
	private String server;

	public InfoResponse() {
	}

	public InfoResponse(String appName, String version, String deployedAt, String server) {
		this.appName = appName;
		this.version = version;
		this.deployedAt = deployedAt;
		this.server = server;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getDeployedAt() {
		return deployedAt;
	}

	public void setDeployedAt(String deployedAt) {
		this.deployedAt = deployedAt;
	}

	public String getServer() {
		return server;
	}

	public void setServer(String server) {
		this.server = server;
	}
}