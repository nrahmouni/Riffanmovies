package com.inmobi.media;

import com.inmobi.commons.core.configs.RootConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class s2 extends Lambda implements vh.a {
    public static final s2 a = new s2();

    public s2() {
        super(0);
    }

    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.a;
        return Boolean.valueOf(!((RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null)).isMonetizationDisabled());
    }
}
