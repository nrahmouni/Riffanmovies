package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RequiresApi(32)
final class zzym {

    @Nullable
    private final Spatializer zza;
    private final boolean zzb;

    @Nullable
    private final Handler zzc;

    @Nullable
    private final Spatializer.OnSpatializerStateChangedListener zzd;

    public final boolean zze() {
        return this.zzb;
    }

    public final void zza() {
        Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener;
        Handler handler;
        Spatializer spatializer = this.zza;
        if (spatializer == null || (onSpatializerStateChangedListener = this.zzd) == null || (handler = this.zzc) == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
        handler.removeCallbacksAndMessages(null);
    }

    public final boolean zzb(zze zzeVar, zzz zzzVar) {
        String str = zzzVar.zzo;
        int i = 24;
        if (Objects.equals(str, "audio/eac3-joc")) {
            i = zzzVar.zzG;
            if (i == 16) {
                i = 12;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            i = zzzVar.zzG;
            if (i == -1) {
                i = 6;
            }
        } else if (Objects.equals(str, "audio/ac4")) {
            int i2 = zzzVar.zzG;
            if (i2 != 18 && i2 != 21) {
                i = i2;
            }
        } else {
            i = zzzVar.zzG;
        }
        int iZzi = zzex.zzi(i);
        if (iZzi == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iZzi);
        int i3 = zzzVar.zzH;
        if (i3 != -1) {
            channelMask.setSampleRate(i3);
        }
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        return spatializer.canBeSpatialized(zzeVar.zza().zza, channelMask.build());
    }

    public final boolean zzc() {
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        return spatializer.isAvailable();
    }

    public final boolean zzd() {
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        return spatializer.isEnabled();
    }

    public zzym(@Nullable Context context, zzyu zzyuVar) {
        AudioManager audioManagerZzc;
        if (context == null) {
            audioManagerZzc = null;
        } else {
            audioManagerZzc = zzcj.zzc(context);
        }
        if (audioManagerZzc != null && !zzex.zzN(context)) {
            Spatializer spatializer = audioManagerZzc.getSpatializer();
            this.zza = spatializer;
            this.zzb = spatializer.getImmersiveAudioLevel() != 0;
            zzyl zzylVar = new zzyl(this, zzyuVar);
            this.zzd = zzylVar;
            Looper looperMyLooper = Looper.myLooper();
            zzdd.zzb(looperMyLooper);
            final Handler handler = new Handler(looperMyLooper);
            this.zzc = handler;
            Objects.requireNonNull(handler);
            spatializer.addOnSpatializerStateChangedListener(new Executor() { // from class: com.google.android.gms.internal.ads.zzyk
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, zzylVar);
            return;
        }
        this.zza = null;
        this.zzb = false;
        this.zzc = null;
        this.zzd = null;
    }
}
