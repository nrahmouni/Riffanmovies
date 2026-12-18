package com.fyber.inneractive.sdk.player.ui;

import android.view.ViewGroup;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.fyber.inneractive.sdk.util.h0;
import com.fyber.inneractive.sdk.util.m0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class h implements a {
    @Override // com.fyber.inneractive.sdk.player.ui.a
    public final h0 a(UnitDisplayType unitDisplayType, int i, int i2, boolean z, h0 h0Var, int i3, int i4, int i5, int i6) {
        if (h0Var == null) {
            return null;
        }
        if (unitDisplayType == UnitDisplayType.SQUARE) {
            int iMin = Math.min(i3, i5) - AbstractC0022o.a(i6 * 2);
            h0Var.a = iMin;
            h0Var.b = iMin;
        } else if (unitDisplayType == UnitDisplayType.LANDSCAPE) {
            int iMin2 = Math.min(i3, i5) - AbstractC0022o.a(i6 * 2);
            h0Var.a = iMin2;
            h0Var.b = (iMin2 * 9) / 16;
        } else if (unitDisplayType == UnitDisplayType.MRECT) {
            h0Var.a = AbstractC0022o.a(300);
            h0Var.b = AbstractC0022o.a(250);
        } else if (unitDisplayType == UnitDisplayType.DEFAULT && z) {
            m0.a(unitDisplayType, h0Var, i, i2, i3, i4);
        } else {
            h0Var.a = 0;
            h0Var.b = 0;
        }
        return h0Var;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.a
    public final h0 a(UnitDisplayType unitDisplayType, int i, int i2, h0 h0Var, int i3, ViewGroup viewGroup) {
        h0 h0Var2 = new h0(0, 0);
        if (unitDisplayType == UnitDisplayType.SQUARE) {
            int i4 = h0Var.a;
            m0.a(unitDisplayType, h0Var2, i, i2, i4, i4);
        } else {
            m0.a(unitDisplayType, h0Var2, i, i2, h0Var.a, h0Var.b);
        }
        return h0Var2;
    }
}
