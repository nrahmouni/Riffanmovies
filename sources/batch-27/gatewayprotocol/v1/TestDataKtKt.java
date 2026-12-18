package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: TestDataKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class TestDataKtKt {
    /* JADX INFO: renamed from: -initializetestData, reason: not valid java name */
    public static final TestDataOuterClass.TestData m16initializetestData(l<? super TestDataKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        TestDataKt.Dsl.Companion companion = TestDataKt.Dsl.Companion;
        TestDataOuterClass.TestData.Builder builderNewBuilder = TestDataOuterClass.TestData.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        TestDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final TestDataOuterClass.TestData copy(TestDataOuterClass.TestData testData, l<? super TestDataKt.Dsl, s> lVar) {
        p.g(testData, "<this>");
        p.g(lVar, "block");
        TestDataKt.Dsl.Companion companion = TestDataKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = testData.toBuilder();
        p.f(builder, "this.toBuilder()");
        TestDataKt.Dsl dsl_create = companion._create((TestDataOuterClass.TestData.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
