package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ls implements ci {
    public void a(Context context, String str, int i) {
        wh.p.g(context, "context");
        wh.p.g(str, "key");
        IronSourceUtils.saveIntToSharedPrefs(context, str, i);
    }

    public void a(Context context, String str, long j) {
        wh.p.g(context, "context");
        wh.p.g(str, "key");
        IronSourceUtils.saveLongToSharedPrefs(context, str, j);
    }

    public int b(Context context, String str, int i) {
        wh.p.g(context, "context");
        wh.p.g(str, "key");
        return IronSourceUtils.getIntFromSharedPrefs(context, str, i);
    }

    public long b(Context context, String str, long j) {
        wh.p.g(context, "context");
        wh.p.g(str, "key");
        return IronSourceUtils.getLongFromSharedPrefs(context, str, j);
    }
}
