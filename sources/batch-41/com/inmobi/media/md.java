package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class md {
    public final x a;
    public X7 b;
    public WeakReference c;
    public final AdConfig d;

    public abstract View a(View view, ViewGroup viewGroup, boolean z);

    public abstract void a(byte b);

    public abstract void a(Context context, byte b);

    public abstract void a(View view);

    public abstract void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose);

    public abstract void a(HashMap map);

    public View d() {
        return null;
    }

    public abstract void e();

    public md(x xVar) {
        wh.p.g(xVar, "container");
        this.a = xVar;
        this.d = xVar.getAdConfig();
    }

    public void a() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    public View b() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public X7 c() {
        return this.b;
    }
}
