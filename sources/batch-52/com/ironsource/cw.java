package com.ironsource;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class cw {
    public static final boolean a(View view, Rect rect) {
        wh.p.g(view, "<this>");
        wh.p.g(rect, "rect");
        return view.isShown() && view.hasWindowFocus() && view.getGlobalVisibleRect(rect);
    }
}
