package com.google.protobuf;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.protobuf.kotlin.ProtoDslMarker;

/* JADX INFO: compiled from: BytesValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class BytesValueKt {
    public static final BytesValueKt INSTANCE = new BytesValueKt();

    /* JADX INFO: compiled from: BytesValueKt.kt */
    @ProtoDslMarker
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final BytesValue.Builder _builder;

        /* JADX INFO: compiled from: BytesValueKt.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(wh.i iVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(BytesValue.Builder builder) {
                wh.p.g(builder, "builder");
                return new Dsl(builder);
            }
        }

        private Dsl(BytesValue.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ BytesValue _build() {
            GeneratedMessageLite generatedMessageLiteBuild = this._builder.build();
            wh.p.f(generatedMessageLiteBuild, "_builder.build()");
            return (BytesValue) generatedMessageLiteBuild;
        }

        public final void clearValue() {
            this._builder.clearValue();
        }

        public final ByteString getValue() {
            ByteString value = this._builder.getValue();
            wh.p.f(value, "_builder.getValue()");
            return value;
        }

        public final void setValue(ByteString byteString) {
            wh.p.g(byteString, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this._builder.setValue(byteString);
        }
    }

    private BytesValueKt() {
    }
}
