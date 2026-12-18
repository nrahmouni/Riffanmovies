package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: PiiKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class PiiKtKt {
    /* JADX INFO: renamed from: -initializepii, reason: not valid java name */
    public static final PiiOuterClass.Pii m13initializepii(l<? super PiiKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        PiiKt.Dsl.Companion companion = PiiKt.Dsl.Companion;
        PiiOuterClass.Pii.Builder builderNewBuilder = PiiOuterClass.Pii.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        PiiKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final PiiOuterClass.Pii copy(PiiOuterClass.Pii pii, l<? super PiiKt.Dsl, s> lVar) {
        p.g(pii, "<this>");
        p.g(lVar, "block");
        PiiKt.Dsl.Companion companion = PiiKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = pii.toBuilder();
        p.f(builder, "this.toBuilder()");
        PiiKt.Dsl dsl_create = companion._create((PiiOuterClass.Pii.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
