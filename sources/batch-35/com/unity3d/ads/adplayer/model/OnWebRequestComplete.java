package com.unity3d.ads.adplayer.model;

import java.util.List;
import wh.p;

/* JADX INFO: compiled from: WebViewEvent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class OnWebRequestComplete implements WebViewEvent {
    private final String category;
    private final String name;
    private final Object[] parameters;

    public OnWebRequestComplete(List<? extends Object> list) {
        p.g(list, "value");
        this.category = "REQUEST";
        this.name = "COMPLETE";
        this.parameters = list.toArray(new Object[0]);
    }

    public String getCategory() {
        return this.category;
    }

    public String getName() {
        return this.name;
    }

    public Object[] getParameters() {
        return this.parameters;
    }
}
