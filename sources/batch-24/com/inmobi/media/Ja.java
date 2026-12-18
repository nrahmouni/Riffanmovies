package com.inmobi.media;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Ja implements rd {
    public final /* synthetic */ Ya a;

    public Ja(Ya ya) {
        this.a = ya;
    }

    public final void a(View view, boolean z) {
        wh.p.g(view, "view");
        if (view instanceof Ya) {
            if (this.a.hasWindowFocus()) {
                this.a.c(z);
            } else {
                this.a.c(false);
            }
        }
    }
}
