package com.inmobi.media;

import android.util.SparseArray;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.Map;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Na extends Lambda implements vh.p {
    public static final Na a = new Na();

    public Na() {
        super(2);
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Map map = (Map) obj2;
        wh.p.g(str, "trackerName");
        wh.p.g(map, "macros");
        SparseArray sparseArray = InMobiAdActivity.k;
        wh.p.g(str, "trackerName");
        wh.p.g(map, "macros");
        Ya ya = InMobiAdActivity.l;
        if (ya != null) {
            ya.a(str, map);
        }
        return ih.s.a;
    }
}
