package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzcj {

    @Nullable
    private static AudioManager zza;

    public static int zza(AudioManager audioManager, zzch zzchVar) {
        return Build.VERSION.SDK_INT >= 26 ? androidx.media.c.a(audioManager, zzchVar.zza()) : audioManager.abandonAudioFocus(zzchVar.zzb());
    }

    public static int zzb(AudioManager audioManager, zzch zzchVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return androidx.media.b.a(audioManager, zzchVar.zza());
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListenerZzb = zzchVar.zzb();
        zzchVar.zzc();
        return audioManager.requestAudioFocus(onAudioFocusChangeListenerZzb, 3, 1);
    }

    public static synchronized AudioManager zzc(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            zza = null;
        }
        AudioManager audioManager = zza;
        if (audioManager != null) {
            return audioManager;
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
            final zzdm zzdmVar = new zzdm(zzdj.zza);
            zzde.zza().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzci
                @Override // java.lang.Runnable
                public final void run() {
                    zzcj.zzd(applicationContext, zzdmVar);
                }
            });
            zzdmVar.zzb();
            AudioManager audioManager2 = zza;
            audioManager2.getClass();
            return audioManager2;
        }
        AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
        zza = audioManager3;
        audioManager3.getClass();
        return audioManager3;
    }

    public static /* synthetic */ void zzd(Context context, zzdm zzdmVar) {
        zza = (AudioManager) context.getSystemService("audio");
        zzdmVar.zzf();
    }
}
