package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: InitializationDeviceInfoKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class InitializationDeviceInfoKtKt {
    /* JADX INFO: renamed from: -initializeinitializationDeviceInfo, reason: not valid java name */
    public static final InitializationRequestOuterClass.InitializationDeviceInfo m29initializeinitializationDeviceInfo(l<? super InitializationDeviceInfoKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        InitializationDeviceInfoKt.Dsl.Companion companion = InitializationDeviceInfoKt.Dsl.Companion;
        InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        InitializationDeviceInfoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.InitializationDeviceInfo copy(InitializationRequestOuterClass.InitializationDeviceInfo initializationDeviceInfo, l<? super InitializationDeviceInfoKt.Dsl, s> lVar) {
        p.g(initializationDeviceInfo, "<this>");
        p.g(lVar, "block");
        InitializationDeviceInfoKt.Dsl.Companion companion = InitializationDeviceInfoKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = initializationDeviceInfo.toBuilder();
        p.f(builder, "this.toBuilder()");
        InitializationDeviceInfoKt.Dsl dsl_create = companion._create((InitializationRequestOuterClass.InitializationDeviceInfo.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
