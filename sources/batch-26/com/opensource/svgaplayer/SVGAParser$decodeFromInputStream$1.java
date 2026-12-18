package com.opensource.svgaplayer;

import com.opensource.svgaplayer.proto.MovieEntity;
import db.c;
import ih.s;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import th.b;
import vh.a;
import wh.p;
import ya.f;

/* JADX INFO: compiled from: SVGAParser.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SVGAParser$decodeFromInputStream$1 implements Runnable {
    public final /* synthetic */ SVGAParser a;
    public final /* synthetic */ InputStream b;
    public final /* synthetic */ String c;
    public final /* synthetic */ SVGAParser.c d;
    public final /* synthetic */ boolean e;

    public SVGAParser$decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.c cVar, boolean z) {
        this.a = sVGAParser;
        this.b = inputStream;
        this.c = str;
        this.d = cVar;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        try {
            try {
                byte[] bArrW = this.a.w(this.b);
                if (bArrW == null) {
                    this.a.v(new Exception("readAsBytes(inputStream) cause exception"), this.d);
                } else if (bArrW.length > 4 && bArrW[0] == 80 && bArrW[1] == 75 && bArrW[2] == 3 && bArrW[3] == 4) {
                    c cVar = c.a;
                    cVar.d("SVGAParser", "decode from zip file");
                    SVGACache sVGACache = SVGACache.c;
                    if (!sVGACache.b(this.c).exists() || f.b()) {
                        synchronized (Integer.valueOf(f.a())) {
                            if (!sVGACache.b(this.c).exists()) {
                                f.c(true);
                                cVar.d("SVGAParser", "no cached, prepare to unzip");
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrW);
                                try {
                                    this.a.x(byteArrayInputStream, this.c);
                                    f.c(false);
                                    cVar.d("SVGAParser", "unzip success");
                                    s sVar = s.a;
                                    b.a(byteArrayInputStream, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        b.a(byteArrayInputStream, th);
                                        throw th2;
                                    }
                                }
                            }
                            s sVar2 = s.a;
                        }
                    }
                    this.a.o(this.c, this.d);
                } else {
                    c.a.d("SVGAParser", "decode from input stream, inflate start");
                    byte[] bArrT = this.a.t(bArrW);
                    if (bArrT != null) {
                        Object objF = MovieEntity.ADAPTER.f(bArrT);
                        p.c(objF, "MovieEntity.ADAPTER.decode(it)");
                        final SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity((MovieEntity) objF, new File(this.c), this.a.b, this.a.c);
                        sVGAVideoEntity.t(new a<s>() { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m7invoke();
                                return s.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m7invoke() {
                                c.a.d("SVGAParser", "decode from input stream, inflate end");
                                SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1 = this;
                                sVGAParser$decodeFromInputStream$1.a.u(sVGAVideoEntity, sVGAParser$decodeFromInputStream$1.d);
                            }
                        });
                    } else {
                        this.a.v(new Exception("inflate(bytes) cause exception"), this.d);
                    }
                }
                if (!this.e) {
                    return;
                }
            } catch (Exception e) {
                this.a.v(e, this.d);
                if (!this.e) {
                    return;
                }
            }
            this.b.close();
        } catch (Throwable th3) {
            if (this.e) {
                this.b.close();
            }
            throw th3;
        }
    }
}
