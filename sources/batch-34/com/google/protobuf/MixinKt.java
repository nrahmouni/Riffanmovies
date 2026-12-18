package com.google.protobuf;

import com.google.protobuf.kotlin.ProtoDslMarker;
import com.ironsource.a9;

/* JADX INFO: compiled from: MixinKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class MixinKt {
    public static final MixinKt INSTANCE = new MixinKt();

    /* JADX INFO: compiled from: MixinKt.kt */
    @ProtoDslMarker
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final Mixin.Builder _builder;

        /* JADX INFO: compiled from: MixinKt.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(wh.i iVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(Mixin.Builder builder) {
                wh.p.g(builder, "builder");
                return new Dsl(builder);
            }
        }

        private Dsl(Mixin.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ Mixin _build() {
            GeneratedMessageLite generatedMessageLiteBuild = this._builder.build();
            wh.p.f(generatedMessageLiteBuild, "_builder.build()");
            return (Mixin) generatedMessageLiteBuild;
        }

        public final void clearName() {
            this._builder.clearName();
        }

        public final void clearRoot() {
            this._builder.clearRoot();
        }

        public final String getName() {
            String name = this._builder.getName();
            wh.p.f(name, "_builder.getName()");
            return name;
        }

        public final String getRoot() {
            String root = this._builder.getRoot();
            wh.p.f(root, "_builder.getRoot()");
            return root;
        }

        public final void setName(String str) {
            wh.p.g(str, a9.h.X);
            this._builder.setName(str);
        }

        public final void setRoot(String str) {
            wh.p.g(str, a9.h.X);
            this._builder.setRoot(str);
        }
    }

    private MixinKt() {
    }
}
