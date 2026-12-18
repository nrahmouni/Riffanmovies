package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzad {

    @Nullable
    private String zza;

    @Nullable
    private Uri zzb;
    private final zzae zzc = new zzae();
    private final List zzd;
    private final zzfyf zze;
    private final zzai zzf;
    private final zzam zzg;

    public final zzad zzb(@Nullable Uri uri) {
        this.zzb = uri;
        return this;
    }

    public final zzad zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzap zzc() {
        Uri uri = this.zzb;
        zzak zzakVar = uri != null ? new zzak(uri, null, null, null, this.zzd, null, this.zze, null, -9223372036854775807L, null) : null;
        String str = this.zza;
        if (str == null) {
            str = "";
        }
        return new zzap(str, new zzag(this.zzc, null), zzakVar, new zzaj(this.zzf, null), zzat.zza, this.zzg, null);
    }

    public zzad() {
        zzfyf.zzn();
        this.zzd = Collections.emptyList();
        this.zze = zzfyf.zzn();
        this.zzf = new zzai();
        this.zzg = zzam.zza;
    }
}
