package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zax implements zabz {
    public final /* synthetic */ zaaa zaa;

    public /* synthetic */ zax(zaaa zaaaVar, zaw zawVar) {
        this.zaa = zaaaVar;
    }

    public final void zaa(@NonNull ConnectionResult connectionResult) {
        zaaa.zaj(this.zaa).lock();
        try {
            zaaa.zak(this.zaa, connectionResult);
            zaaa.zap(this.zaa);
        } finally {
            zaaa.zaj(this.zaa).unlock();
        }
    }

    public final void zab(@Nullable Bundle bundle) {
        zaaa.zaj(this.zaa).lock();
        try {
            zaaa.zao(this.zaa, bundle);
            zaaa.zak(this.zaa, ConnectionResult.RESULT_SUCCESS);
            zaaa.zap(this.zaa);
        } finally {
            zaaa.zaj(this.zaa).unlock();
        }
    }

    public final void zac(int i, boolean z) {
        Lock lockZaj;
        zaaa.zaj(this.zaa).lock();
        try {
            zaaa zaaaVar = this.zaa;
            if (zaaa.zav(zaaaVar) || zaaa.zaa(zaaaVar) == null || !zaaa.zaa(zaaaVar).isSuccess()) {
                zaaa.zam(this.zaa, false);
                zaaa.zan(this.zaa, i, z);
                lockZaj = zaaa.zaj(this.zaa);
            } else {
                zaaa.zam(this.zaa, true);
                zaaa.zai(this.zaa).onConnectionSuspended(i);
                lockZaj = zaaa.zaj(this.zaa);
            }
            lockZaj.unlock();
        } catch (Throwable th) {
            zaaa.zaj(this.zaa).unlock();
            throw th;
        }
    }
}
