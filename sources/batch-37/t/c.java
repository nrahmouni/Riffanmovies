package t;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.f;
import chuangyuan.ycj.videolibrary.R;
import i4.i;
import i4.l;
import i4.r;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: MediaSourceBuilder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c {
    public Context a;
    public r b;
    public q.b c;
    public int d;
    public List<String> e;
    public String f;

    public c(@NonNull Context context) {
        this(context, null);
    }

    public c(@NonNull Context context, @Nullable q.b bVar) {
        this.d = -1;
        this.c = bVar;
        this.a = context.getApplicationContext();
    }

    public void a() {
        q.b bVar = this.c;
        if (bVar != null) {
            f fVarCreateDataSource = bVar.a().createDataSource();
            if (fVarCreateDataSource instanceof com.google.android.exoplayer2.upstream.cache.a) {
                try {
                    ((com.google.android.exoplayer2.upstream.cache.a) fVarCreateDataSource).close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            this.c = null;
        }
        this.d = -1;
        this.e = null;
    }

    public f.a b() {
        q.b bVar = this.c;
        return bVar != null ? bVar.a() : new p.a(this.a);
    }

    public int c() {
        return this.d;
    }

    public r d() {
        return this.b;
    }

    public List<String> e() {
        return this.e;
    }

    public r f(Uri uri) {
        o3.e eVar = new o3.e();
        eVar.a(1);
        if (s.e.h(uri) != 3) {
            throw new IllegalStateException(this.a.getString(R.string.media_error));
        }
        l.b bVarE = new l.b(b()).c(eVar).e(5);
        String string = this.f;
        if (string == null) {
            string = uri.toString();
        }
        return bVarE.b(string).a(uri);
    }

    public void g(int i) {
        r rVar = this.b;
        if (rVar instanceof i) {
            i iVar = (i) rVar;
            iVar.T(i).c(null);
            iVar.d0(i);
        }
    }

    public void h(@NonNull Uri uri) {
        this.b = f(uri);
    }
}
