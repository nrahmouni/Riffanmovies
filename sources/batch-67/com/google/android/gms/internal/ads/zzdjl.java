package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdjl implements zzbgb {
    public final /* synthetic */ zzdkk zza;
    public final /* synthetic */ ViewGroup zzb;

    public zzdjl(zzdkk zzdkkVar, ViewGroup viewGroup) {
        this.zza = zzdkkVar;
        this.zzb = viewGroup;
    }

    public final JSONObject zza() {
        return this.zza.zzo();
    }

    public final JSONObject zzb() {
        return this.zza.zzp();
    }

    public final void zzc() {
        zzfyf zzfyfVar = zzdji.zza;
        zzdkk zzdkkVar = this.zza;
        Map mapZzm = zzdkkVar.zzm();
        if (mapZzm == null) {
            return;
        }
        int size = zzfyfVar.size();
        int i = 0;
        while (i < size) {
            Object obj = mapZzm.get((String) zzfyfVar.get(i));
            i++;
            if (obj != null) {
                zzdkkVar.onClick(this.zzb);
                return;
            }
        }
    }

    public final void zzd(MotionEvent motionEvent) {
        this.zza.onTouch(null, motionEvent);
    }
}
