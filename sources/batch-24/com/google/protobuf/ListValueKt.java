package com.google.protobuf;

import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.List;

/* JADX INFO: compiled from: ListValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ListValueKt {
    public static final ListValueKt INSTANCE = new ListValueKt();

    /* JADX INFO: compiled from: ListValueKt.kt */
    @ProtoDslMarker
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final ListValue.Builder _builder;

        /* JADX INFO: compiled from: ListValueKt.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(wh.i iVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(ListValue.Builder builder) {
                wh.p.g(builder, "builder");
                return new Dsl(builder);
            }
        }

        private Dsl(ListValue.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: ListValueKt.kt */
        public static final class ValuesProxy extends DslProxy {
            private ValuesProxy() {
            }
        }

        public final /* synthetic */ ListValue _build() {
            GeneratedMessageLite generatedMessageLiteBuild = this._builder.build();
            wh.p.f(generatedMessageLiteBuild, "_builder.build()");
            return (ListValue) generatedMessageLiteBuild;
        }

        public final /* synthetic */ void addAllValues(DslList dslList, Iterable iterable) {
            wh.p.g(dslList, "<this>");
            wh.p.g(iterable, "values");
            this._builder.addAllValues(iterable);
        }

        public final /* synthetic */ void addValues(DslList dslList, Value value) {
            wh.p.g(dslList, "<this>");
            wh.p.g(value, "value");
            this._builder.addValues(value);
        }

        public final /* synthetic */ void clearValues(DslList dslList) {
            wh.p.g(dslList, "<this>");
            this._builder.clearValues();
        }

        public final /* synthetic */ DslList getValues() {
            List valuesList = this._builder.getValuesList();
            wh.p.f(valuesList, "_builder.getValuesList()");
            return new DslList(valuesList);
        }

        public final /* synthetic */ void plusAssignAllValues(DslList<Value, ValuesProxy> dslList, Iterable<Value> iterable) {
            wh.p.g(dslList, "<this>");
            wh.p.g(iterable, "values");
            addAllValues(dslList, iterable);
        }

        public final /* synthetic */ void plusAssignValues(DslList<Value, ValuesProxy> dslList, Value value) {
            wh.p.g(dslList, "<this>");
            wh.p.g(value, "value");
            addValues(dslList, value);
        }

        public final /* synthetic */ void setValues(DslList dslList, int i, Value value) {
            wh.p.g(dslList, "<this>");
            wh.p.g(value, "value");
            this._builder.setValues(i, value);
        }
    }

    private ListValueKt() {
    }
}
