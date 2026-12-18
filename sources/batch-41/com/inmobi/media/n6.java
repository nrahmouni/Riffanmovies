package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n6 extends Lambda implements vh.p {
    public final /* synthetic */ o6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(o6 o6Var) {
        super(2);
        this.a = o6Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Map map = (Map) obj2;
        wh.p.g(str, "trackerName");
        wh.p.g(map, "macros");
        Ra ra = this.a.d;
        if (ra != null) {
            wh.p.g(str, "trackerName");
            wh.p.g(map, "macros");
            Ya ya = ra.a;
            if (!ya.e) {
                ya.a(str, map);
            }
        }
        return ih.s.a;
    }
}
