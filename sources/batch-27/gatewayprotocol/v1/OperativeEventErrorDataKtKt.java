package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: OperativeEventErrorDataKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class OperativeEventErrorDataKtKt {
    /* JADX INFO: renamed from: -initializeoperativeEventErrorData, reason: not valid java name */
    public static final OperativeEventRequestOuterClass.OperativeEventErrorData m12initializeoperativeEventErrorData(l<? super OperativeEventErrorDataKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final OperativeEventRequestOuterClass.OperativeEventErrorData copy(OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData, l<? super OperativeEventErrorDataKt.Dsl, s> lVar) {
        p.g(operativeEventErrorData, "<this>");
        p.g(lVar, "block");
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = operativeEventErrorData.toBuilder();
        p.f(builder, "this.toBuilder()");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create((OperativeEventRequestOuterClass.OperativeEventErrorData.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
