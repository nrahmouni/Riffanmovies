package io.bidmachine;

import io.bidmachine.protobuf.sdk.ContextualData;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class h5 implements Executable {
    public final /* synthetic */ ContextualData.Builder a;

    public /* synthetic */ h5(ContextualData.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        this.a.setData((ContextualData.ImpressionData.Builder) obj);
    }
}
