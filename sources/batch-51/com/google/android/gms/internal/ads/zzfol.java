package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfol implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    private final zzfpe zza;
    private final zzfoy zzb;
    private final Object zzc = new Object();
    private boolean zzd = false;
    private boolean zze = false;

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
    }

    public final void onConnectionSuspended(int i) {
    }

    private final void zzb() {
        synchronized (this.zzc) {
            zzfpe zzfpeVar = this.zza;
            if (zzfpeVar.isConnected() || zzfpeVar.isConnecting()) {
                zzfpeVar.disconnect();
            }
            Binder.flushPendingCommands();
        }
    }

    public final void onConnected(@Nullable Bundle bundle) {
        synchronized (this.zzc) {
            if (this.zze) {
                return;
            }
            this.zze = true;
            try {
                this.zza.zzp().zzg(new zzfpc(this.zzb.zzaV()));
            } catch (Exception unused) {
            } finally {
                zzb();
            }
        }
    }

    public final void zza() {
        synchronized (this.zzc) {
            if (!this.zzd) {
                this.zzd = true;
                this.zza.checkAvailabilityAndConnect();
            }
        }
    }

    public zzfol(@NonNull Context context, @NonNull Looper looper, @NonNull zzfoy zzfoyVar) {
        this.zzb = zzfoyVar;
        this.zza = new zzfpe(context, looper, this, this, 12800000);
    }
}
