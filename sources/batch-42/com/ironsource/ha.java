package com.ironsource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class ha implements t8 {
    public static final ha a = new ha();

    private ha() {
    }

    @Override // com.ironsource.t8
    public InputStream a(String str) throws IOException {
        wh.p.g(str, "url");
        InputStream inputStreamOpenStream = new URL(str).openStream();
        wh.p.f(inputStreamOpenStream, "URL(url).openStream()");
        return inputStreamOpenStream;
    }
}
