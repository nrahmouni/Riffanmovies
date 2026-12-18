package com.inmobi.media;

import android.media.MediaMetadataRetriever;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o8 {
    public final long a;
    public final long b;
    public final String c;
    public final P7 d;

    public o8(long j, long j2, String str, P7 p7) {
        wh.p.g(str, "referencedAssetId");
        wh.p.g(p7, "nativeDataModel");
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = p7;
        wh.p.f(p8.class.getSimpleName(), "getSimpleName(...)");
    }

    public final long a() {
        long j = this.a;
        D7 d7M = this.d.m(this.c);
        try {
            if (d7M instanceof C8) {
                kd kdVarD = ((C8) d7M).d();
                String strB = kdVarD != null ? ((jd) kdVarD).b() : null;
                if (strB != null) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(strB);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    j += (long) ((this.b / 100.0d) * ((strExtractMetadata != null ? Long.parseLong(strExtractMetadata) : 0L) / ((long) 1000)));
                    mediaMetadataRetriever.release();
                }
            }
        } catch (Exception unused) {
        }
        return Math.max(j, 0L);
    }
}
