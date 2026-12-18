package com.google.protobuf;

import com.google.protobuf.kotlin.ProtoDslMarker;
import com.ironsource.a9;

/* JADX INFO: compiled from: SourceContextKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class SourceContextKt {
    public static final SourceContextKt INSTANCE = new SourceContextKt();

    /* JADX INFO: compiled from: SourceContextKt.kt */
    @ProtoDslMarker
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final SourceContext.Builder _builder;

        /* JADX INFO: compiled from: SourceContextKt.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(wh.i iVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(SourceContext.Builder builder) {
                wh.p.g(builder, "builder");
                return new Dsl(builder);
            }
        }

        private Dsl(SourceContext.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ SourceContext _build() {
            GeneratedMessageLite generatedMessageLiteBuild = this._builder.build();
            wh.p.f(generatedMessageLiteBuild, "_builder.build()");
            return (SourceContext) generatedMessageLiteBuild;
        }

        public final void clearFileName() {
            this._builder.clearFileName();
        }

        public final String getFileName() {
            String fileName = this._builder.getFileName();
            wh.p.f(fileName, "_builder.getFileName()");
            return fileName;
        }

        public final void setFileName(String str) {
            wh.p.g(str, a9.h.X);
            this._builder.setFileName(str);
        }
    }

    private SourceContextKt() {
    }
}
