package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class H7 extends D7 implements Iterable, xh.a {
    public final ArrayList A;
    public int B;
    public final boolean C;
    public final boolean D;
    public final int x;
    public long y;
    public final byte z;

    public /* synthetic */ H7(String str, String str2, E7 e7, String str3, JSONObject jSONObject, byte b) {
        this(str, str2, e7, new ArrayList(), str3, jSONObject, b);
    }

    public final void a(D7 d7) {
        wh.p.g(d7, "child");
        int i = this.B;
        if (i < this.x) {
            this.B = i + 1;
            this.A.add(d7);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new G7(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H7(String str, String str2, E7 e7, List list, String str3, JSONObject jSONObject, byte b) {
        super(str, str2, "CONTAINER", e7, list);
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(e7, "assetStyle");
        wh.p.g(list, "trackers");
        wh.p.g(str3, "interactionMode");
        wh.p.g(jSONObject, "rawAssetJson");
        this.x = 16;
        this.z = b;
        this.A = new ArrayList();
        wh.p.g(str3, "<set-?>");
        this.g = str3;
        this.C = fi.y.B("root", str2, true);
        this.D = fi.y.B("card_scrollable", str2, true);
    }
}
