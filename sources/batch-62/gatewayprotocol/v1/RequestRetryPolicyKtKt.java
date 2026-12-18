package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: RequestRetryPolicyKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class RequestRetryPolicyKtKt {
    /* JADX INFO: renamed from: -initializerequestRetryPolicy, reason: not valid java name */
    public static final NativeConfigurationOuterClass.RequestRetryPolicy m31initializerequestRetryPolicy(l<? super RequestRetryPolicyKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        RequestRetryPolicyKt.Dsl.Companion companion = RequestRetryPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestRetryPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestRetryPolicy.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        RequestRetryPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NativeConfigurationOuterClass.RequestRetryPolicy copy(NativeConfigurationOuterClass.RequestRetryPolicy requestRetryPolicy, l<? super RequestRetryPolicyKt.Dsl, s> lVar) {
        p.g(requestRetryPolicy, "<this>");
        p.g(lVar, "block");
        RequestRetryPolicyKt.Dsl.Companion companion = RequestRetryPolicyKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = requestRetryPolicy.toBuilder();
        p.f(builder, "this.toBuilder()");
        RequestRetryPolicyKt.Dsl dsl_create = companion._create((NativeConfigurationOuterClass.RequestRetryPolicy.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
