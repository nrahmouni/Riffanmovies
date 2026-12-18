package com.yk.e.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum PixValue {
    dip { // from class: com.yk.e.util.PixValue.1
        @Override // com.yk.e.util.PixValue
        public int valueOf(float f) {
            return Math.round(f * PixValue.m.density);
        }
    },
    pix { // from class: com.yk.e.util.PixValue.2
        @Override // com.yk.e.util.PixValue
        public int valueOf(float f) {
            return Math.round(f / PixValue.m.density);
        }
    };

    public static DisplayMetrics m = Resources.getSystem().getDisplayMetrics();

    public abstract int valueOf(float f);
}
