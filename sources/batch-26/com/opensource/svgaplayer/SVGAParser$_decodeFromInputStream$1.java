package com.opensource.svgaplayer;

import com.opensource.svgaplayer.proto.MovieEntity;
import db.c;
import ih.s;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import wh.p;

/* JADX INFO: compiled from: SVGAParser.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SVGAParser$_decodeFromInputStream$1 implements Runnable {
    public final /* synthetic */ SVGAParser a;
    public final /* synthetic */ InputStream b;
    public final /* synthetic */ String c;
    public final /* synthetic */ SVGAParser.c d;

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static final class a implements Runnable {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ SVGAParser$_decodeFromInputStream$1 b;

        public a(byte[] bArr, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
            this.a = bArr;
            this.b = sVGAParser$_decodeFromInputStream$1;
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            File fileE = SVGACache.c.e(this.b.c);
            File file = fileE.exists() ^ true ? fileE : null;
            if (file != null) {
                file.createNewFile();
            }
            new FileOutputStream(fileE).write(this.a);
        }
    }

    public SVGAParser$_decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.c cVar) {
        this.a = sVGAParser;
        this.b = inputStream;
        this.c = str;
        this.d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        try {
            try {
                c cVar = c.a;
                cVar.d("SVGAParser", "Input.binary change to entity");
                byte[] bArrW = this.a.w(this.b);
                if (bArrW != null) {
                    SVGAParser.h.a().execute(new a(bArrW, this));
                    cVar.d("SVGAParser", "Input.inflate start");
                    byte[] bArrT = this.a.t(bArrW);
                    if (bArrT != null) {
                        cVar.d("SVGAParser", "Input.inflate success");
                        Object objF = MovieEntity.ADAPTER.f(bArrT);
                        p.c(objF, "MovieEntity.ADAPTER.decode(inflateBytes)");
                        final SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity((MovieEntity) objF, new File(this.c), this.a.b, this.a.c);
                        sVGAVideoEntity.t(new vh.a<s>() { // from class: com.opensource.svgaplayer.SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m6invoke();
                                return s.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m6invoke() {
                                c.a.d("SVGAParser", "Input.prepare success");
                                SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1 = this;
                                sVGAParser$_decodeFromInputStream$1.a.u(sVGAVideoEntity, sVGAParser$_decodeFromInputStream$1.d);
                            }
                        });
                    } else {
                        this.a.s("Input.inflate(bytes) cause exception", this.d);
                    }
                } else {
                    this.a.s("Input.readAsBytes(inputStream) cause exception", this.d);
                }
            } catch (Exception e) {
                this.a.v(e, this.d);
            }
        } finally {
            this.b.close();
        }
    }
}
