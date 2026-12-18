package com.fyber.inneractive.sdk.util;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l0 implements Comparable {
    public final k0 a;
    public final Uri b;
    public final List c;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.mPriority.compareTo(((l0) obj).a.mPriority);
    }

    public l0(k0 k0Var, Uri uri, List list) {
        this.a = k0Var;
        this.b = uri;
        this.c = list;
    }
}
