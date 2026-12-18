package com.iab.omid.library.appodeal.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a extends b {
    public final HashSet<String> c;
    public final JSONObject d;
    public final long e;

    public a(b.InterfaceC0000b interfaceC0000b, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(interfaceC0000b);
        this.c = new HashSet<>(hashSet);
        this.d = jSONObject;
        this.e = j;
    }
}
