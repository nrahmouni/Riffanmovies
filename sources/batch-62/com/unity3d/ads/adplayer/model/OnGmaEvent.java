package com.unity3d.ads.adplayer.model;

import com.unity3d.scar.adapter.common.GMAEvent;
import wh.p;

/* JADX INFO: compiled from: WebViewEvent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class OnGmaEvent implements WebViewEvent {
    private final String category;
    private final String name;
    private final Object[] parameters;

    public OnGmaEvent(GMAEvent gMAEvent) {
        p.g(gMAEvent, "gmaEvent");
        this.category = "GMA";
        this.name = gMAEvent.name();
        this.parameters = new Object[0];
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
