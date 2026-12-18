package io.bidmachine;

import io.bidmachine.protobuf.sdk.ContextualData;
import io.bidmachine.protobuf.sdk.Session;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class i5 implements Executable {
    public final /* synthetic */ Session.Context.Builder a;

    public /* synthetic */ i5(Session.Context.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        this.a.addData((ContextualData.Builder) obj);
    }
}
