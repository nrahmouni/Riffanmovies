package com.ironsource.sdk;

import android.app.Activity;
import com.ironsource.kr;
import com.ironsource.zj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@Deprecated
public class SSAFactory {
    public static kr getPublisherInstance(Activity activity) throws Exception {
        return zj.b(activity);
    }

    public static kr getPublisherTestInstance(Activity activity, int i) throws Exception {
        return zj.a(activity, i);
    }
}
