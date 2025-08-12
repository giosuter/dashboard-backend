package ch.devprojects.dashboard.dto;

public class TimeResponse {
	
	private String isoDateTime;
	private String zoneId;

	public TimeResponse() {
	}

	public TimeResponse(String isoDateTime, String zoneId) {
		this.isoDateTime = isoDateTime;
		this.zoneId = zoneId;
	}

	public String getIsoDateTime() {
		return isoDateTime;
	}

	public void setIsoDateTime(String isoDateTime) {
		this.isoDateTime = isoDateTime;
	}

	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}
}