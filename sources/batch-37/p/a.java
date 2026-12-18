package p;

import android.content.Context;
import c5.f;
import c5.m;
import e5.h0;

/* JADX INFO: compiled from: JDefaultDataSourceFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a implements f.a {
    public final Context a;
    public final f.a b;

    public f createDataSource() {
        return new com.google.android.exoplayer2.upstream.a(this.a, this.b.createDataSource());
    }

    public a(Context context) {
        String strV = h0.V(context, context.getPackageName());
        this.a = context.getApplicationContext();
        this.b = new m(context, strV);
    }
}
