package c5;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: DefaultDataSourceFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m implements f.a {
    public final Context a;

    @Nullable
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.a f19c;

    public m(Context context, String str) {
        this(context, str, (q) null);
    }

    public m(Context context, String str, @Nullable q qVar) {
        this(context, qVar, new com.google.android.exoplayer2.upstream.c(str, qVar));
    }

    @Override // c5.f.a
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public com.google.android.exoplayer2.upstream.a createDataSource() {
        com.google.android.exoplayer2.upstream.a aVar = new com.google.android.exoplayer2.upstream.a(this.a, this.f19c.createDataSource());
        q qVar = this.b;
        if (qVar != null) {
            aVar.a(qVar);
        }
        return aVar;
    }

    public m(Context context, @Nullable q qVar, f.a aVar) {
        this.a = context.getApplicationContext();
        this.b = qVar;
        this.f19c = aVar;
    }
}
