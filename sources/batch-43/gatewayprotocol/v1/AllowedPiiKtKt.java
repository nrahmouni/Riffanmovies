package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: AllowedPiiKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AllowedPiiKtKt {
    /* JADX INFO: renamed from: -initializeallowedPii, reason: not valid java name */
    public static final AllowedPiiOuterClass.AllowedPii m26initializeallowedPii(l<? super AllowedPiiKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        AllowedPiiKt.Dsl.Companion companion = AllowedPiiKt.Dsl.Companion;
        AllowedPiiOuterClass.AllowedPii.Builder builderNewBuilder = AllowedPiiOuterClass.AllowedPii.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        AllowedPiiKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AllowedPiiOuterClass.AllowedPii copy(AllowedPiiOuterClass.AllowedPii allowedPii, l<? super AllowedPiiKt.Dsl, s> lVar) {
        p.g(allowedPii, "<this>");
        p.g(lVar, "block");
        AllowedPiiKt.Dsl.Companion companion = AllowedPiiKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = allowedPii.toBuilder();
        p.f(builder, "this.toBuilder()");
        AllowedPiiKt.Dsl dsl_create = companion._create((AllowedPiiOuterClass.AllowedPii.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
