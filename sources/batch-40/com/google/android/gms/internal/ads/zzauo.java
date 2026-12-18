package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzauo implements Runnable {
    private zzauo() {
        throw null;
    }

    public /* synthetic */ zzauo(zzaup zzaupVar) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzauq.zzd = MessageDigest.getInstance("MD5");
            countDownLatch = zzauq.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzauq.zzb;
        } catch (Throwable th) {
            zzauq.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }
}
