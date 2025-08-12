package ch.devprojects.dashboard.dto;

public class NewsItem {
	
	private String title;
	private String source;
	private String url;
	private String publishedAt;

	public NewsItem() {
	}

	public NewsItem(String title, String source, String url, String publishedAt) {
		this.title = title;
		this.source = source;
		this.url = url;
		this.publishedAt = publishedAt;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getPublishedAt() {
		return publishedAt;
	}

	public void setPublishedAt(String publishedAt) {
		this.publishedAt = publishedAt;
	}
}