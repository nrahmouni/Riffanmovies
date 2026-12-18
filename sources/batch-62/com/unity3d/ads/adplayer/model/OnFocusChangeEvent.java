package com.unity3d.ads.adplayer.model;

/* JADX INFO: compiled from: WebViewEvent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class OnFocusChangeEvent implements WebViewEvent {
    private final String category = "ADVIEWER";
    private final String name = "ON_FOCUS_CHANGE";
    private final Object[] parameters;

    public String getCategory() {
        return this.category;
    }

    public String getName() {
        return this.name;
    }

    public Object[] getParameters() {
        return this.parameters;
    }

    public OnFocusChangeEvent(boolean z) {
        this.parameters = new Object[]{Boolean.valueOf(z)};
    }
}
