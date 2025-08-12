package ch.devprojects.dashboard.dto;

import java.util.Map;

public class StatsResponse {
	
	private Map<String, Integer> counters;

	public StatsResponse() {
	}

	public StatsResponse(Map<String, Integer> counters) {
		this.counters = counters;
	}

	public Map<String, Integer> getCounters() {
		return counters;
	}

	public void setCounters(Map<String, Integer> counters) {
		this.counters = counters;
	}
}