package com.fyber.inneractive.sdk.network;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class K implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((U) obj).m().ordinal() - ((U) obj2).m().ordinal();
    }
}
