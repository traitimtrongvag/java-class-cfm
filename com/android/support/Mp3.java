package com.android.support;
public class Mp3 {
    private String name;
    private String url;

    public Mp3(String str, String str2) {
        this.name = new StringBuffer().append(new StringBuffer().append("<b>").append(Tools.fromBase64String(str)).toString()).append("</b>").toString();
        this.url = Tools.fromBase64String(str2);
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }
}
