package tech.thiago.core.domain;

public class UtmTags {
    private String utmSource;
    private String utmMedium;
    private String utmCampain;
    private String utmContent;

    public UtmTags(String utmSource, String utmMedium, String utmCampain, String utmContent) {
        this.utmSource = utmSource;
        this.utmMedium = utmMedium;
        this.utmCampain = utmCampain;
        this.utmContent = utmContent;
    }

    public String getUtmSource() {
        return utmSource;
    }

    public String getUtmMedium() {
        return utmMedium;
    }

    public String getUtmCampain() {
        return utmCampain;
    }

    public String getUtmContent() {
        return utmContent;
    }
}
