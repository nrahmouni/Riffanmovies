package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfuv extends zzfur implements Serializable {
    private final Pattern zza;

    public final String toString() {
        return this.zza.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfur
    public final zzfuq zza(CharSequence charSequence) {
        return new zzfuu(this.zza.matcher(charSequence));
    }

    public zzfuv(Pattern pattern) {
        pattern.getClass();
        this.zza = pattern;
    }
}
