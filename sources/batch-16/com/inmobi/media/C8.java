package com.inmobi.media;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class C8 extends D7 {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public int D;
    public int E;
    public HashMap F;
    public final boolean x;
    public final ArrayList y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8(String str, String str2, B8 b8, kd kdVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ArrayList arrayList, boolean z6) {
        super(str, str2, "VIDEO", b8, 16);
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(b8, "assetStyle");
        this.x = z6;
        this.e = kdVar;
        wh.p.g("EXTERNAL", "<set-?>");
        this.g = "EXTERNAL";
        this.z = z;
        this.A = z2;
        this.B = z3;
        this.C = z4;
        this.y = new ArrayList();
        Map map = null;
        this.p = kdVar != null ? ((jd) kdVar).k : null;
        ArrayList<u8> arrayList2 = kdVar != null ? ((jd) kdVar).h : null;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                u8 u8Var = (u8) it.next();
                if (wh.p.b("OMID_VIEWABILITY", u8Var.b)) {
                    map = u8Var.c;
                    if (!TextUtils.isEmpty(u8Var.d) && wh.w.j(arrayList2)) {
                        arrayList2.add(u8Var);
                    }
                } else if (wh.w.j(arrayList2)) {
                    arrayList2.add(u8Var);
                }
            }
        }
        if (arrayList2 != null) {
            for (u8 u8Var2 : arrayList2) {
                if (wh.p.b("OMID_VIEWABILITY", u8Var2.b)) {
                    u8Var2.c = map;
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            wh.p.g(arrayList2, "trackers");
            this.s.addAll(arrayList2);
        }
        HashMap map2 = this.t;
        map2.put("placementType", (byte) 0);
        map2.put("lastVisibleTimestamp", Integer.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        map2.put("visible", bool);
        map2.put("seekPosition", 0);
        map2.put("didStartPlaying", bool);
        map2.put("didPause", bool);
        map2.put("didCompleteQ1", bool);
        map2.put("didCompleteQ2", bool);
        map2.put("didCompleteQ3", bool);
        map2.put("didCompleteQ4", bool);
        map2.put("didRequestFullScreen", bool);
        map2.put("isFullScreen", bool);
        map2.put("didImpressionFire", bool);
        map2.put("mapViewabilityParams", new HashMap());
        map2.put("didSignalVideoCompleted", bool);
        map2.put("shouldAutoPlay", Boolean.valueOf(z5));
        map2.put("lastMediaVolume", 0);
        map2.put("currentMediaVolume", 0);
        map2.put("didQ4Fire", bool);
    }

    public final void a(HashMap map) {
        this.F = new HashMap(map);
    }

    public final boolean c() {
        if (this.x) {
            return this.z && !Kb.o();
        }
        return this.z;
    }

    public final void d(int i) {
        this.E = i;
    }

    public final void a(C8 c8) {
        HashMap map;
        wh.p.g(c8, "source");
        this.t.putAll(c8.t);
        HashMap map2 = c8.F;
        if (map2 != null && (map = this.F) != null) {
            map.putAll(map2);
        }
        ArrayList arrayList = c8.s;
        wh.p.g(arrayList, "trackers");
        this.s.addAll(arrayList);
    }

    public final int b() {
        return this.D;
    }

    public final kd d() {
        Object obj = this.e;
        if (obj instanceof kd) {
            return (kd) obj;
        }
        return null;
    }

    public final void c(int i) {
        this.D = i;
    }
}
