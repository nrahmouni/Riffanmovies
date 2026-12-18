package io.bidmachine.rendering.model;

import android.content.Context;
import android.view.View;
import io.bidmachine.util.UtilsKt;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class PaddingKt {
    public static final void setPadding(View view, Padding padding) {
        p.g(view, "<this>");
        if (padding == null) {
            return;
        }
        Context context = view.getContext();
        p.f(context, "context");
        int iDpToPx = UtilsKt.dpToPx(context, padding.getLeftDp());
        Context context2 = view.getContext();
        p.f(context2, "context");
        int iDpToPx2 = UtilsKt.dpToPx(context2, padding.getTopDp());
        Context context3 = view.getContext();
        p.f(context3, "context");
        int iDpToPx3 = UtilsKt.dpToPx(context3, padding.getRightDp());
        Context context4 = view.getContext();
        p.f(context4, "context");
        view.setPadding(iDpToPx, iDpToPx2, iDpToPx3, UtilsKt.dpToPx(context4, padding.getBottomDp()));
    }
}
