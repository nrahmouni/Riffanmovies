package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zabm implements Runnable {
    public final /* synthetic */ zabq zaa;

    public zabm(zabq zabqVar) {
        this.zaa = zabqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zaa.zaG();
    }
}
