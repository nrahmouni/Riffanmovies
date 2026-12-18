package com.inmobi.media;

import android.view.ViewParent;
import java.util.Map;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class X3 extends Lambda implements vh.p {
    public final /* synthetic */ Y3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X3(Y3 y3) {
        super(2);
        this.a = y3;
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Map map = (Map) obj2;
        wh.p.g(str, "trackerName");
        wh.p.g(map, "macros");
        ViewParent parent = this.a.getParent();
        Q3 q3 = parent instanceof Q3 ? (Q3) parent : null;
        if (q3 != null) {
            wh.p.g(str, "trackerName");
            wh.p.g(map, "macros");
            T3 t3 = q3.d;
            if (t3 != null) {
                wh.p.g(str, "trackerName");
                wh.p.g(map, "macros");
                x xVar = ((O4) t3).a.b;
                Ya ya = xVar instanceof Ya ? (Ya) xVar : null;
                if (ya != null) {
                    ya.a(str, map);
                }
            }
        }
        return ih.s.a;
    }
}
