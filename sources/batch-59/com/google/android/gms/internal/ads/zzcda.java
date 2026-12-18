package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcda implements zzbkd {
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        Throwable e;
        zzcbz zzcbzVar = (zzcbz) obj;
        zzcgg zzcggVarZzq = zzcbzVar.zzq();
        try {
            if (zzcggVarZzq == null) {
                zzcgg zzcggVar = new zzcgg(zzcbzVar, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                zzcbzVar.zzC(zzcggVar);
                zzcggVarZzq = zzcggVar;
            }
            float f = Float.parseFloat((String) map.get("duration"));
            boolean zEquals = "1".equals(map.get("muted"));
            float f2 = Float.parseFloat((String) map.get("currentTime"));
            int i = Integer.parseInt((String) map.get("playbackState"));
            int i2 = 0;
            if (i >= 0 && i <= 3) {
                i2 = i;
            }
            String str = (String) map.get("aspectRatio");
            float f3 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
            if (com.google.android.gms.ads.internal.util.client.zzo.zzm(3)) {
                com.google.android.gms.ads.internal.util.client.zzo.zze("Video Meta GMSG: currentTime : " + f2 + " , duration : " + f + " , isMuted : " + zEquals + " , playbackState : " + i2 + " , aspectRatio : " + str);
            }
            zzcggVarZzq.zzr(f2, f, i2, zEquals, f3);
        } catch (NullPointerException e2) {
            e = e2;
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to parse videoMeta message.", e);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoMetaGmsgHandler.onGmsg");
        } catch (NumberFormatException e3) {
            e = e3;
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to parse videoMeta message.", e);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoMetaGmsgHandler.onGmsg");
        }
    }
}
