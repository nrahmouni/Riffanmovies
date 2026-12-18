package com.inmobi.media;

import android.view.ViewParent;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class W3 extends Lambda implements vh.a {
    public final /* synthetic */ Y3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W3(Y3 y3) {
        super(0);
        this.a = y3;
    }

    public final Object invoke() {
        T3 t3;
        ViewParent parent = this.a.getParent();
        Q3 q3 = parent instanceof Q3 ? (Q3) parent : null;
        if (q3 != null && (t3 = q3.d) != null) {
            x xVar = ((O4) t3).a.b;
            Ya ya = xVar instanceof Ya ? (Ya) xVar : null;
            if (ya != null) {
                ya.m();
            }
        }
        return ih.s.a;
    }
}
