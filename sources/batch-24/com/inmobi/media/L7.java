package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class L7 extends n8 {
    public /* synthetic */ L7(String str, String str2, K7 k7, String str3, String str4) {
        this(str, str2, k7, str3, new ArrayList(), str4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7(String str, String str2, K7 k7, String str3, List list, String str4) {
        super(str, str2, "CTA", k7, str3);
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(k7, "assetStyle");
        wh.p.g(list, "trackers");
        wh.p.g(str4, "interactionMode");
        wh.p.g(list, "trackers");
        ((D7) this).s.addAll(list);
        wh.p.g(str4, "<set-?>");
        ((D7) this).g = str4;
    }
}
