package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzqk extends Exception {
    public final int zza;
    public final boolean zzb;

    public zzqk(int i, int i2, int i3, int i4, int i5, zzz zzzVar, boolean z, @Nullable Exception exc) {
        String str;
        String strValueOf = String.valueOf(zzzVar);
        StringBuilder sb = new StringBuilder();
        sb.append("AudioTrack init failed ");
        sb.append(i);
        sb.append(" Config(");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append(") ");
        sb.append(strValueOf);
        if (true != z) {
            str = "";
        } else {
            str = " (recoverable)";
        }
        sb.append(str);
        super(sb.toString(), exc);
        this.zza = i;
        this.zzb = z;
    }
}
