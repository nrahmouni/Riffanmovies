package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzarm extends zzhfj {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    static {
        zzhfq.zzb(zzarm.class);
    }

    public final String toString() {
        String string = ((zzhfj) this).zzc.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 7);
        sb.append("model(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    public zzarm(zzhfk zzhfkVar, zzarl zzarlVar) throws IOException {
        zze(zzhfkVar, zzhfkVar.zzc(), zzarlVar);
    }
}
