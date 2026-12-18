package com.mgs.carparking.widgets.rv;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class TopSmoothScroller extends LinearSmoothScroller {
    public int getHorizontalSnapPreference() {
        return -1;
    }

    public int getVerticalSnapPreference() {
        return -1;
    }

    public TopSmoothScroller(Context context) {
        super(context);
    }
}
