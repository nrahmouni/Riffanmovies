package com.unity3d.ads.core.domain;

import android.net.Uri;
import wh.p;

/* JADX INFO: compiled from: AndroidRemoveUrlQuery.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class AndroidRemoveUrlQuery implements RemoveUrlQuery {
    @Override // com.unity3d.ads.core.domain.RemoveUrlQuery
    public String invoke(String str) {
        p.g(str, "url");
        String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
        p.f(string, "parse(url).buildUpon().c…uery().build().toString()");
        return string;
    }
}
