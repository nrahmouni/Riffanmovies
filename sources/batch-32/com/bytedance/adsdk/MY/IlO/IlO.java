package com.bytedance.adsdk.MY.IlO;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.MY.vCE.Cc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO extends Paint {
    public IlO() {
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }

    public IlO(int i) {
        super(i);
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            super.setAlpha(Cc.IlO(i, 0, 255));
        } else {
            setColor((Cc.IlO(i, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    public IlO(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public IlO(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
