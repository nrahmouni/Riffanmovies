package com.inmobi.commons.core.configs;

import com.inmobi.media.C0034t;
import com.inmobi.media.C0035u;
import com.inmobi.media.C0036v;
import com.inmobi.media.Q6;
import com.inmobi.media.U5;
import com.inmobi.media.tb;
import com.inmobi.media.ub;
import com.inmobi.media.v6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public static U5 a() {
        return new U5().a(new ub("cache", AdConfig.class), (tb) new Q6(new a(), AdConfig.CacheConfig.class)).a(new ub("allowedContentType", AdConfig.VastVideoConfig.class), (tb) new v6(new C0034t(), String.class)).a(new ub("gestures", AdConfig.RenderingConfig.class), (tb) new v6(new C0035u(), Integer.TYPE)).a(new ub("skipFields", AdConfig.ContextualDataConfig.class), (tb) new v6(new C0036v(), String.class));
    }
}
