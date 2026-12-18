package com.fyber.inneractive.sdk.network;

import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e implements E {
    public final /* synthetic */ String a;
    public final /* synthetic */ JSONArray b;
    public final /* synthetic */ long c;

    public e(String str, JSONArray jSONArray, long j) {
        this.a = str;
        this.b = jSONArray;
        this.c = j;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        IAlog.a("Event Request: Hitting URL finished: %s, body: %s", new Object[]{this.a, this.b});
        if (exc == null) {
            IAlog.a("Event Request: Hitting URL response code: %s", new Object[]{str});
        } else {
            IAlog.a("Event Request: Hitting URL failed: %s", new Object[]{exc});
        }
        IAlog.a("Event Request: Url hit took %s millis", new Object[]{Long.valueOf(System.currentTimeMillis() - this.c)});
    }
}
