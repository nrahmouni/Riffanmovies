package com.inmobi.media;

import java.util.ArrayList;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w8 extends h {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(h hVar, JSONArray jSONArray, String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        super(hVar, jSONArray);
        wh.p.g(hVar, "ad");
        wh.p.g(str, "videoUrl");
        wh.p.g(str2, "videoDuration");
        wh.p.g(arrayList, "trackers");
        wh.p.g(arrayList2, "companionAds");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = arrayList2;
    }
}
