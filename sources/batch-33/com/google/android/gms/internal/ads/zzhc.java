package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzhc extends zzha {
    public final int zzc;

    public zzhc(int i, @Nullable String str, @Nullable IOException iOException, Map map, zzgo zzgoVar, byte[] bArr) {
        super("Response code: " + i, iOException, zzgoVar, 2004, 1);
        this.zzc = i;
    }
}
