package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: AdOperationsConfigurationKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AdOperationsConfigurationKtKt {
    /* JADX INFO: renamed from: -initializeadOperationsConfiguration, reason: not valid java name */
    public static final NativeConfigurationOuterClass.AdOperationsConfiguration m54initializeadOperationsConfiguration(l<? super AdOperationsConfigurationKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        AdOperationsConfigurationKt.Dsl.Companion companion = AdOperationsConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.AdOperationsConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.AdOperationsConfiguration.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        AdOperationsConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NativeConfigurationOuterClass.AdOperationsConfiguration copy(NativeConfigurationOuterClass.AdOperationsConfiguration adOperationsConfiguration, l<? super AdOperationsConfigurationKt.Dsl, s> lVar) {
        p.g(adOperationsConfiguration, "<this>");
        p.g(lVar, "block");
        AdOperationsConfigurationKt.Dsl.Companion companion = AdOperationsConfigurationKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = adOperationsConfiguration.toBuilder();
        p.f(builder, "this.toBuilder()");
        AdOperationsConfigurationKt.Dsl dsl_create = companion._create((NativeConfigurationOuterClass.AdOperationsConfiguration.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
