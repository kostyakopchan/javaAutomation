package com.kostyakopchan.qa.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Support {
    private String url;
    private String text;

    @JsonProperty("sponsored_by")
    private String sponsoredBy;

    public Support() {
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getSponsoredBy() {
        return this.sponsoredBy;
    }

    public void setSponsoredBy(String sponsoredBy) {
        this.sponsoredBy = sponsoredBy;
    }
}
