package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class zzfcx implements zzbkd {
    public final /* synthetic */ zzfjq zza;
    public final /* synthetic */ zzebs zzb;

    public /* synthetic */ zzfcx(zzfjq zzfjqVar, zzebs zzebsVar) {
        this.zza = zzfjqVar;
        this.zzb = zzebsVar;
    }

    public final void zza(Object obj, Map map) {
        zzcev zzcevVar = (zzcev) obj;
        String str = (String) map.get("u");
        if (str == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from httpTrack GMSG.");
            return;
        }
        zzfbt zzfbtVarZzD = zzcevVar.zzD();
        if (zzfbtVarZzD != null && !zzfbtVarZzD.zzai) {
            this.zza.zzd(str, zzfbtVarZzD.zzax, null, null);
            return;
        }
        zzfbw zzfbwVarZzR = ((zzcgh) zzcevVar).zzR();
        if (zzfbwVarZzR != null) {
            this.zzb.zzd(new zzebu(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis(), zzfbwVarZzR.zzb, str, 2));
        } else {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler");
        }
    }
}
