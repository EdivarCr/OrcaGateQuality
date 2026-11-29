package org.example.studymaterial;

import java.util.Objects;

public abstract class Reference {
    private String title;
    private String description;
    private String link;
    private String accessRights;
    private String license;
    private boolean isDownloadable;
    private int rating;
    private String language;
    private int viewCount;
    private int downloadCount;
    private int shareCount;

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getLink() {
        return link;
    }

    public String getAccessRights() {
        return accessRights;
    }

    public void setAccessRights(String accessRights) {
        this.accessRights = accessRights;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = license;
    }

    public boolean getIsDownloadable() {
        return isDownloadable;
    }

    public void setDownloadable(boolean downloadable) {
        isDownloadable = downloadable;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getViewCount() {
        return viewCount;
    }

    public void setViewCount(int viewCount) {
        this.viewCount = viewCount;
    }

    public int getDownloadCount() {
        return downloadCount;
    }

    public void setDownloadCount(int downloadCount) {
        this.downloadCount = downloadCount;
    }

    public int getShareCount() {
        return shareCount;
    }

    public void setShareCount(int shareCount) {
        this.shareCount = shareCount;
    }

    public void recordView() {
        this.viewCount++;
    }

    public boolean recordDownload() {
        if (this.isDownloadable) {
            this.downloadCount++;
            return true;
        }
        return false;
    }

    public void recordShare() {
        this.shareCount++;
    }

    public int getTotalInteractions() {
        return this.viewCount + this.downloadCount + this.shareCount;
    }

    public boolean hasValidMetadata() {
        return this.title != null && !this.title.trim().isEmpty()
                && this.link != null && !this.link.trim().isEmpty();
    }

    public boolean isHighlyRated(int threshold) {
        return this.rating >= threshold;
    }

    public boolean isAccessibleUnder(String requiredLicense) {
        return this.license != null && this.license.equalsIgnoreCase(requiredLicense);
    }

    public void resetStatistics() {
        this.viewCount = 0;
        this.downloadCount = 0;
        this.shareCount = 0;
    }

    public void updateBasicInfo(String title, String description, String link, String language) {
        this.title = title;
        this.description = description;
        this.link = link;
        this.language = language;
    }

    public void updateAccessPolicy(String accessRights, String license, boolean downloadable) {
        this.accessRights = accessRights;
        this.license = license;
        this.isDownloadable = downloadable;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Reference)) {
            return false;
        }
        Reference reference = (Reference) o;
        return isDownloadable == reference.isDownloadable
                && rating == reference.rating
                && viewCount == reference.viewCount
                && downloadCount == reference.downloadCount
                && shareCount == reference.shareCount
                && Objects.equals(title, reference.title)
                && Objects.equals(description, reference.description)
                && Objects.equals(link, reference.link)
                && Objects.equals(accessRights, reference.accessRights)
                && Objects.equals(license, reference.license)
                && Objects.equals(language, reference.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                title,
                description,
                link,
                accessRights,
                license,
                isDownloadable,
                rating,
                language,
                viewCount,
                downloadCount,
                shareCount
        );
    }

    @Override
    public String toString() {
        return "Reference{"
                + "title='" + title + '\''
                + ", description='" + description + '\''
                + ", link='" + link + '\''
                + ", accessRights='" + accessRights + '\''
                + ", license='" + license + '\''
                + ", isDownloadable=" + isDownloadable
                + ", rating=" + rating
                + ", language='" + language + '\''
                + ", viewCount=" + viewCount
                + ", downloadCount=" + downloadCount
                + ", shareCount=" + shareCount
                + '}';
    }
}