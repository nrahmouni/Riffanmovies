package com.fyber.inneractive.sdk.player.exoplayer2.extractor;

import com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.B;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.u;
import com.fyber.inneractive.sdk.player.exoplayer2.util.v;
import java.lang.reflect.Constructor;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c implements k {
    public static final Constructor a;

    static {
        Constructor constructor = null;
        try {
            constructor = Class.forName("com.fyber.inneractive.sdk.player.exoplayer2.ext.flac.FlacExtractor").asSubclass(i.class).getConstructor(null);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
        a = constructor;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.k
    public final synchronized i[] a() {
        i[] iVarArr;
        Constructor constructor = a;
        iVarArr = new i[constructor == null ? 11 : 12];
        iVarArr[0] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mkv.e();
        iVarArr[1] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.m(null);
        iVarArr[2] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.p();
        iVarArr[3] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.c(-9223372036854775807L);
        iVarArr[4] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.c(0L);
        iVarArr[5] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.a(0L);
        iVarArr[6] = new B(1, new v(0L), new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.e(0, Collections.emptyList()));
        iVarArr[7] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.flv.b();
        iVarArr[8] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.e();
        iVarArr[9] = new u();
        iVarArr[10] = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.wav.a();
        if (constructor != null) {
            try {
                iVarArr[11] = (i) constructor.newInstance(null);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return iVarArr;
    }
}
