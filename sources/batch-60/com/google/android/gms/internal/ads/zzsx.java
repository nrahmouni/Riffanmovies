package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzsx implements zztd {

    @Nullable
    private final Context zza;

    @Deprecated
    public zzsx() {
        this.zza = null;
    }

    public zzsx(Context context, @Nullable zzfvw zzfvwVar, @Nullable zzfvw zzfvwVar2) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zztd
    public final zztf zzd(zztc zztcVar) throws Throwable {
        Context context;
        Throwable e;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.zza) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int iZzb = zzay.zzb(zztcVar.zzc.zzo);
            zzea.zze("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(zzex.zzD(iZzb)));
            return new zzsn(iZzb).zzc(zztcVar);
        }
        MediaCodec mediaCodec = null;
        try {
            zzti zztiVar = zztcVar.zza;
            String str = zztiVar.zza;
            Trace.beginSection("createCodec:".concat(str));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            try {
                Trace.beginSection("configureCodec");
                Surface surface = zztcVar.zzd;
                int i2 = 0;
                if (surface == null && zztiVar.zzh && i >= 35) {
                    i2 = 8;
                }
                mediaCodecCreateByCodecName.configure(zztcVar.zzb, surface, (MediaCrypto) null, i2);
                Trace.endSection();
                Trace.beginSection("startCodec");
                mediaCodecCreateByCodecName.start();
                Trace.endSection();
                return new zzue(mediaCodecCreateByCodecName, zztcVar.zzf, null);
            } catch (IOException | RuntimeException e2) {
                e = e2;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (RuntimeException e4) {
            e = e4;
        }
    }
}
