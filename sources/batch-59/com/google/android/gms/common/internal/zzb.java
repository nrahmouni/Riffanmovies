package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzb extends com.google.android.gms.internal.common.zzi {
    public final /* synthetic */ BaseGmsClient zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(BaseGmsClient baseGmsClient, Looper looper) {
        super(looper);
        this.zza = baseGmsClient;
    }

    private static final void zza(Message message) {
        zzc zzcVar = (zzc) message.obj;
        zzcVar.zzc();
        zzcVar.zzg();
    }

    private static final boolean zzb(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.zza.zzd.get() != message.arg1) {
            if (zzb(message)) {
                zza(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.zza.enableLocalFallback()) || message.what == 5)) && !this.zza.isConnecting()) {
            zza(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            BaseGmsClient.zzg(this.zza, new ConnectionResult(message.arg2));
            if (BaseGmsClient.zzo(this.zza)) {
                BaseGmsClient baseGmsClient = this.zza;
                if (!BaseGmsClient.zzm(baseGmsClient)) {
                    BaseGmsClient.zzi(baseGmsClient, 3, null);
                    return;
                }
            }
            BaseGmsClient baseGmsClient2 = this.zza;
            ConnectionResult connectionResultZza = BaseGmsClient.zza(baseGmsClient2) != null ? BaseGmsClient.zza(baseGmsClient2) : new ConnectionResult(8);
            this.zza.zzc.onReportServiceBinding(connectionResultZza);
            this.zza.onConnectionFailed(connectionResultZza);
            return;
        }
        if (i2 == 5) {
            BaseGmsClient baseGmsClient3 = this.zza;
            ConnectionResult connectionResultZza2 = BaseGmsClient.zza(baseGmsClient3) != null ? BaseGmsClient.zza(baseGmsClient3) : new ConnectionResult(8);
            this.zza.zzc.onReportServiceBinding(connectionResultZza2);
            this.zza.onConnectionFailed(connectionResultZza2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.zza.zzc.onReportServiceBinding(connectionResult);
            this.zza.onConnectionFailed(connectionResult);
            return;
        }
        if (i2 == 6) {
            BaseGmsClient.zzi(this.zza, 5, null);
            BaseGmsClient baseGmsClient4 = this.zza;
            if (BaseGmsClient.zzb(baseGmsClient4) != null) {
                BaseGmsClient.zzb(baseGmsClient4).onConnectionSuspended(message.arg2);
            }
            this.zza.onConnectionSuspended(message.arg2);
            BaseGmsClient.zzn(this.zza, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.zza.isConnected()) {
            zza(message);
            return;
        }
        if (zzb(message)) {
            ((zzc) message.obj).zze();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
