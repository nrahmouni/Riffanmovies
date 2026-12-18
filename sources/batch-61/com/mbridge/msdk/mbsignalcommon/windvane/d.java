package com.mbridge.msdk.mbsignalcommon.windvane;

/* JADX INFO: compiled from: MimeTypeEnum.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum d {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    PNG("png", "image/png"),
    WEBP("webp", "image/webp"),
    GIF("gif", "image/gif"),
    HTM("htm", "text/html"),
    HTML("html", "text/html");

    private String a;
    private String b;

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    d(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
