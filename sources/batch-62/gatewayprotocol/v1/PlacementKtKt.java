package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: PlacementKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class PlacementKtKt {
    /* JADX INFO: renamed from: -initializeplacement, reason: not valid java name */
    public static final InitializationResponseOuterClass.Placement m30initializeplacement(l<? super PlacementKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        PlacementKt.Dsl.Companion companion = PlacementKt.Dsl.Companion;
        InitializationResponseOuterClass.Placement.Builder builderNewBuilder = InitializationResponseOuterClass.Placement.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        PlacementKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationResponseOuterClass.Placement copy(InitializationResponseOuterClass.Placement placement, l<? super PlacementKt.Dsl, s> lVar) {
        p.g(placement, "<this>");
        p.g(lVar, "block");
        PlacementKt.Dsl.Companion companion = PlacementKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = placement.toBuilder();
        p.f(builder, "this.toBuilder()");
        PlacementKt.Dsl dsl_create = companion._create((InitializationResponseOuterClass.Placement.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
