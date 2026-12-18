package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zav implements Runnable {
    public final /* synthetic */ zaaa zaa;

    public zav(zaaa zaaaVar) {
        this.zaa = zaaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zaaa.zaj(this.zaa).lock();
        try {
            zaaa.zap(this.zaa);
        } finally {
            zaaa.zaj(this.zaa).unlock();
        }
    }
}
