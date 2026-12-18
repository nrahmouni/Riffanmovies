package com.google.android.gms.ads.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbuw;
import com.google.android.gms.internal.ads.zzbxy;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzb {
    private final Context zza;
    private boolean zzb;

    @Nullable
    private final zzbxy zzc;
    private final zzbuw zzd = new zzbuw(false, Collections.emptyList());

    private final boolean zzd() {
        zzbxy zzbxyVar = this.zzc;
        return (zzbxyVar != null && zzbxyVar.zza().zzf) || this.zzd.zza;
    }

    public final void zza() {
        this.zzb = true;
    }

    public final boolean zzc() {
        return !zzd() || this.zzb;
    }

    public zzb(Context context, @Nullable zzbxy zzbxyVar, @Nullable zzbuw zzbuwVar) {
        this.zza = context;
        this.zzc = zzbxyVar;
    }

    public final void zzb(@Nullable String str) {
        List<String> list;
        if (zzd()) {
            if (str == null) {
                str = "";
            }
            zzbxy zzbxyVar = this.zzc;
            if (zzbxyVar != null) {
                zzbxyVar.zze(str, null, 3);
                return;
            }
            zzbuw zzbuwVar = this.zzd;
            if (zzbuwVar.zza && (list = zzbuwVar.zzb) != null) {
                for (String str2 : list) {
                    if (!TextUtils.isEmpty(str2)) {
                        String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                        Context context = this.zza;
                        zzv.zzr();
                        com.google.android.gms.ads.internal.util.zzs.zzM(context, "", strReplace);
                    }
                }
            }
        }
    }
}
