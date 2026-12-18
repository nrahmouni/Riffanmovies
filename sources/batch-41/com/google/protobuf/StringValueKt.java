package com.google.protobuf;

import com.google.protobuf.kotlin.ProtoDslMarker;

/* JADX INFO: compiled from: StringValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class StringValueKt {
    public static final StringValueKt INSTANCE = new StringValueKt();

    /* JADX INFO: compiled from: StringValueKt.kt */
    @ProtoDslMarker
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final StringValue.Builder _builder;

        /* JADX INFO: compiled from: StringValueKt.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(wh.i iVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(StringValue.Builder builder) {
                wh.p.g(builder, "builder");
                return new Dsl(builder);
            }
        }

        private Dsl(StringValue.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ StringValue _build() {
            GeneratedMessageLite generatedMessageLiteBuild = this._builder.build();
            wh.p.f(generatedMessageLiteBuild, "_builder.build()");
            return (StringValue) generatedMessageLiteBuild;
        }

        public final void clearValue() {
            this._builder.clearValue();
        }

        public final String getValue() {
            String value = this._builder.getValue();
            wh.p.f(value, "_builder.getValue()");
            return value;
        }

        public final void setValue(String str) {
            wh.p.g(str, "value");
            this._builder.setValue(str);
        }
    }

    private StringValueKt() {
    }
}
