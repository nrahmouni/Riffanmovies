package com.instagram.common.viewpoint.core;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0027pf {
    public final InterfaceC0029pk A00;
    public final String A01;
    public final Collection<pu> A02;
    public final Collection<pu> A03;
    public final List<Rect> A04;

    public C0027pf(String str, InterfaceC0029pk interfaceC0029pk, List<Rect> rects, Collection<pu> collection, Collection<pu> collection2) {
        this.A01 = str;
        this.A00 = interfaceC0029pk;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
