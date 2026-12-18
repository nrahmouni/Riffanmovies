package com.inmobi.media;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x7 implements sd {
    public final Rect a = new Rect();

    public final boolean a(View view, View view2, int i) {
        wh.p.g(view, "rootView");
        wh.p.g(view2, "adView");
        return true;
    }

    public final boolean a(View view, View view2, int i, Object obj) {
        g8 mediaPlayer;
        if (!(obj instanceof t7) || ((t7) obj).t) {
            return false;
        }
        if (((view2 instanceof L8) && (mediaPlayer = ((L8) view2).getMediaPlayer()) != null && 3 != mediaPlayer.a) || view2 == null || !view2.isShown()) {
            return false;
        }
        if ((view != null ? view.getParent() : null) == null || !view2.getGlobalVisibleRect(this.a)) {
            return false;
        }
        long jHeight = ((long) this.a.height()) * ((long) this.a.width());
        long width = ((long) view.getWidth()) * ((long) view.getHeight());
        return width > 0 && ((long) 100) * jHeight >= ((long) i) * width;
    }
}
