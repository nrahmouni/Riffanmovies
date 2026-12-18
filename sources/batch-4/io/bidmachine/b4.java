package io.bidmachine;

import io.bidmachine.protobuf.InitRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b4 implements Executable {
    public final /* synthetic */ InitRequest.AndroidPlatformData.Builder a;

    public /* synthetic */ b4(InitRequest.AndroidPlatformData.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        this.a.setMinApiLevel(((Integer) obj).intValue());
    }
}
