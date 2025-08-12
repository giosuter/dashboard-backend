package ch.devprojects.dashboard.controller;

import ch.devprojects.dashboard.dto.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * All GET endpoints --> No proxy/WAF issues. Static “news” keeps it reliable.
 */
@RestController
public class DashboardController {

	private final String deployedAt;

	public DashboardController() {
		this.deployedAt = ZonedDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
	}

	// GET /api/info : basic app info to show on the landing
	@GetMapping("/api/info")
	public InfoResponse info() throws Exception {
		String host = InetAddress.getLocalHost().getHostName();
		return new InfoResponse("Public Data Dashboard", "1.0.0", deployedAt, host);
	}

	// GET /api/time : server time in ISO format
	@GetMapping("/api/time")
	public TimeResponse time() {
		ZonedDateTime now = ZonedDateTime.now();
		return new TimeResponse(now.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME), now.getZone().toString());
	}

	// GET /api/news : mock items (static, so it always works on Hostpoint)
	@GetMapping("/api/news")
	public List<NewsItem> news() {
		return List.of(
				new NewsItem("Project milestone reached", "DevProjects", "https://devprojects.ch",
						"2025-08-10T10:00:00Z"),
				new NewsItem("Java 21 features used in production", "TechNotes", "https://devprojects.ch/blog",
						"2025-08-09T15:30:00Z"),
				new NewsItem("Angular app deployed on Hostpoint", "Deployment", "https://devprojects.ch/dashboard",
						"2025-08-08T08:45:00Z"));
	}

	// GET /api/stats : simple counters to render as badges
	@GetMapping("/api/stats")
	public StatsResponse stats() {
		return new StatsResponse(Map.of("projects", 3, "issuesOpen", 7, "deployments", 12));
	}
}