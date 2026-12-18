package com.iab.omid.library.appodeal.internal;

import android.content.Context;
import android.os.Handler;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.iab.omid.library.appodeal.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class i implements d.a, com.iab.omid.library.appodeal.devicevolume.c {
    private static i f;
    private float a = StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD;
    private final com.iab.omid.library.appodeal.devicevolume.e b;
    private final com.iab.omid.library.appodeal.devicevolume.b c;
    private com.iab.omid.library.appodeal.devicevolume.d d;
    private c e;

    public i(com.iab.omid.library.appodeal.devicevolume.e eVar, com.iab.omid.library.appodeal.devicevolume.b bVar) {
        this.b = eVar;
        this.c = bVar;
    }

    private c a() {
        if (this.e == null) {
            this.e = c.c();
        }
        return this.e;
    }

    public static i c() {
        if (f == null) {
            f = new i(new com.iab.omid.library.appodeal.devicevolume.e(), new com.iab.omid.library.appodeal.devicevolume.b());
        }
        return f;
    }

    public void a(float f2) {
        this.a = f2;
        Iterator<com.iab.omid.library.appodeal.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(f2);
        }
    }

    public void a(Context context) {
        this.d = this.b.a(new Handler(), context, this.c.a(), this);
    }

    @Override // com.iab.omid.library.appodeal.internal.d.a
    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }

    public float b() {
        return this.a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.d.d();
    }
}
