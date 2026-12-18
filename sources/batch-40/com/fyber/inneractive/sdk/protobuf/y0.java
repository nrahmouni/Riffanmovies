package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y0 {
    public static final w0 b = new w0();
    public final C0 a;

    public y0() {
        C0 c0;
        try {
            c0 = (C0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            c0 = b;
        }
        x0 x0Var = new x0(S.a, c0);
        Charset charset = m0.a;
        this.a = x0Var;
    }
}
