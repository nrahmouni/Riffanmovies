package com.fyber.inneractive.sdk.config.cellular;

import android.content.Context;
import com.fyber.inneractive.sdk.util.Z;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a implements h {
    public final d a;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public Z b = Z.UNKNOWN;

    @Override // com.fyber.inneractive.sdk.config.cellular.h
    public final void a(Z z) {
        this.b = z;
        for (h hVar : this.c) {
            if (hVar != null) {
                hVar.a(this.b);
            }
        }
    }

    public a(Context context) {
        this.a = e.a(context);
    }
}
