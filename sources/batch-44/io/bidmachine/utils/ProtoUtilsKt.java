package io.bidmachine.utils;

import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import io.bidmachine.util.UtilsKt;
import java.util.Iterator;
import java.util.List;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ProtoUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ProtoUtilsKt {
    public static final String encodeToStringBase64Safely(MessageLite messageLite) {
        p.g(messageLite, "<this>");
        try {
            byte[] byteArray = messageLite.toByteArray();
            p.f(byteArray, "toByteArray()");
            return UtilsKt.encodeToStringBase64$default(byteArray, 0, 1, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Struct.Builder putField(Struct.Builder builder, String str, String str2) {
        p.g(builder, "<this>");
        p.g(str, "key");
        p.g(str2, "value");
        builder.putFields(str, toProtoValue(str2));
        return builder;
    }

    public static final Value toProtoValue(String str) {
        p.g(str, "<this>");
        Value valueBuild = Value.newBuilder().setStringValue(str).build();
        p.f(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    public static final String encodeToStringBase64Safely(MessageLite.Builder builder) {
        p.g(builder, "<this>");
        try {
            MessageLite messageLiteBuild = builder.build();
            p.f(messageLiteBuild, "build()");
            return encodeToStringBase64Safely(messageLiteBuild);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> ListValue mapNotNullToProtoListValue(List<? extends T> list, l<? super T, Value> lVar) {
        p.g(list, "<this>");
        p.g(lVar, "transform");
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Value value = (Value) lVar.invoke(it.next());
            if (value != null) {
                builderNewBuilder.addValues(value);
            }
        }
        ListValue listValueBuild = builderNewBuilder.build();
        p.f(listValueBuild, "listValueBuilder.build()");
        return listValueBuild;
    }

    public static final Struct.Builder putField(Struct.Builder builder, String str, boolean z) {
        p.g(builder, "<this>");
        p.g(str, "key");
        builder.putFields(str, toProtoValue(z));
        return builder;
    }

    public static final Struct.Builder putField(Struct.Builder builder, String str, Number number) {
        p.g(builder, "<this>");
        p.g(str, "key");
        p.g(number, "value");
        builder.putFields(str, toProtoValue(number));
        return builder;
    }

    public static final Struct.Builder putField(Struct.Builder builder, String str, Struct struct) {
        p.g(builder, "<this>");
        p.g(str, "key");
        p.g(struct, "value");
        builder.putFields(str, toProtoValue(struct));
        return builder;
    }

    public static final Value toProtoValue(boolean z) {
        Value valueBuild = Value.newBuilder().setBoolValue(z).build();
        p.f(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    public static final Struct.Builder putField(Struct.Builder builder, String str, ListValue listValue) {
        p.g(builder, "<this>");
        p.g(str, "key");
        p.g(listValue, "value");
        builder.putFields(str, toProtoValue(listValue));
        return builder;
    }

    public static final Value toProtoValue(Number number) {
        p.g(number, "<this>");
        Value.Builder builderNewBuilder = Value.newBuilder();
        Double doubleOrDefault$default = UtilsKt.toDoubleOrDefault$default(number, null, 1, null);
        Value valueBuild = builderNewBuilder.setNumberValue(doubleOrDefault$default != null ? doubleOrDefault$default.doubleValue() : number.doubleValue()).build();
        p.f(valueBuild, "newBuilder()\n        .se…ouble())\n        .build()");
        return valueBuild;
    }

    public static final Value toProtoValue(Struct struct) {
        p.g(struct, "<this>");
        Value valueBuild = Value.newBuilder().setStructValue(struct).build();
        p.f(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    public static final Value toProtoValue(Struct.Builder builder) {
        p.g(builder, "<this>");
        Struct structBuild = builder.build();
        p.f(structBuild, "build()");
        return toProtoValue(structBuild);
    }

    public static final Value toProtoValue(ListValue listValue) {
        p.g(listValue, "<this>");
        Value valueBuild = Value.newBuilder().setListValue(listValue).build();
        p.f(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    public static final Value toProtoValue(ListValue.Builder builder) {
        p.g(builder, "<this>");
        ListValue listValueBuild = builder.build();
        p.f(listValueBuild, "build()");
        return toProtoValue(listValueBuild);
    }
}
