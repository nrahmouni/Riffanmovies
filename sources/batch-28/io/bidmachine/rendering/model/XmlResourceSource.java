package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class XmlResourceSource implements ResourceSource {
    private final String a;

    public XmlResourceSource(String str) {
        p.g(str, "xml");
        this.a = str;
    }

    public final String getXml() {
        return this.a;
    }
}
