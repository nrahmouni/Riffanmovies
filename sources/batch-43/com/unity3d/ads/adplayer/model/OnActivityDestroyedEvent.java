package com.unity3d.ads.adplayer.model;

/* JADX INFO: compiled from: WebViewEvent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class OnActivityDestroyedEvent implements WebViewEvent {
    private final String category = "ADVIEWER";
    private final String name = "ON_ACTIVITY_DESTROY";
    private final Object[] parameters = new Object[0];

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
