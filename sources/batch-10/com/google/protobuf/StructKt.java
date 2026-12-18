package com.google.protobuf;

import com.google.protobuf.kotlin.DslMap;
import com.google.protobuf.kotlin.DslProxy;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.Map;

/* JADX INFO: compiled from: StructKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StructKt {
    public static final StructKt INSTANCE = new StructKt();

    /* JADX INFO: compiled from: StructKt.kt */
    @ProtoDslMarker
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final Struct.Builder _builder;

        /* JADX INFO: compiled from: StructKt.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(wh.i iVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(Struct.Builder builder) {
                wh.p.g(builder, "builder");
                return new Dsl(builder);
            }
        }

        private Dsl(Struct.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: StructKt.kt */
        public static final class FieldsProxy extends DslProxy {
            private FieldsProxy() {
            }
        }

        public final /* synthetic */ Struct _build() {
            GeneratedMessageLite generatedMessageLiteBuild = this._builder.build();
            wh.p.f(generatedMessageLiteBuild, "_builder.build()");
            return (Struct) generatedMessageLiteBuild;
        }

        public final /* synthetic */ void clearFields(DslMap dslMap) {
            wh.p.g(dslMap, "<this>");
            this._builder.clearFields();
        }

        public final /* synthetic */ DslMap getFieldsMap() {
            Map fieldsMap = this._builder.getFieldsMap();
            wh.p.f(fieldsMap, "_builder.getFieldsMap()");
            return new DslMap(fieldsMap);
        }

        public final /* synthetic */ void putAllFields(DslMap dslMap, Map map) {
            wh.p.g(dslMap, "<this>");
            wh.p.g(map, "map");
            this._builder.putAllFields(map);
        }

        public final void putFields(DslMap<String, Value, FieldsProxy> dslMap, String str, Value value) {
            wh.p.g(dslMap, "<this>");
            wh.p.g(str, "key");
            wh.p.g(value, "value");
            this._builder.putFields(str, value);
        }

        public final /* synthetic */ void removeFields(DslMap dslMap, String str) {
            wh.p.g(dslMap, "<this>");
            wh.p.g(str, "key");
            this._builder.removeFields(str);
        }

        public final /* synthetic */ void setFields(DslMap<String, Value, FieldsProxy> dslMap, String str, Value value) {
            wh.p.g(dslMap, "<this>");
            wh.p.g(str, "key");
            wh.p.g(value, "value");
            putFields(dslMap, str, value);
        }
    }

    private StructKt() {
    }
}
