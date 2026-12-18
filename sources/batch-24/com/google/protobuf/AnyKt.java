package com.google.protobuf;

import com.google.protobuf.kotlin.ProtoDslMarker;

/* JADX INFO: compiled from: AnyKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AnyKt {
    public static final AnyKt INSTANCE = new AnyKt();

    /* JADX INFO: compiled from: AnyKt.kt */
    @ProtoDslMarker
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final Any.Builder _builder;

        /* JADX INFO: compiled from: AnyKt.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(wh.i iVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(Any.Builder builder) {
                wh.p.g(builder, "builder");
                return new Dsl(builder);
            }
        }

        private Dsl(Any.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ Any _build() {
            GeneratedMessageLite generatedMessageLiteBuild = this._builder.build();
            wh.p.f(generatedMessageLiteBuild, "_builder.build()");
            return (Any) generatedMessageLiteBuild;
        }

        public final void clearTypeUrl() {
            this._builder.clearTypeUrl();
        }

        public final void clearValue() {
            this._builder.clearValue();
        }

        public final String getTypeUrl() {
            String typeUrl = this._builder.getTypeUrl();
            wh.p.f(typeUrl, "_builder.getTypeUrl()");
            return typeUrl;
        }

        public final ByteString getValue() {
            ByteString value = this._builder.getValue();
            wh.p.f(value, "_builder.getValue()");
            return value;
        }

        public final void setTypeUrl(String str) {
            wh.p.g(str, "value");
            this._builder.setTypeUrl(str);
        }

        public final void setValue(ByteString byteString) {
            wh.p.g(byteString, "value");
            this._builder.setValue(byteString);
        }
    }

    private AnyKt() {
    }
}
