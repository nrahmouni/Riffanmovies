package sg.bigo.ads.controller.e;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements sg.bigo.ads.common.f.a.a {
    private static final h f = new h();
    private boolean h;
    private long i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f25j;
    public boolean a = false;
    public long b = 5000L;
    private long g = 21600000L;
    public long c = 0L;
    public long d = 0L;

    @NonNull
    public final a e = new a();

    public class a {
        public final long a = System.currentTimeMillis();
        public long b = System.currentTimeMillis();
        public long c = System.currentTimeMillis();

        public a() {
        }

        public final String a(String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("start_ts", Long.valueOf(this.c));
                h hVar = h.this;
                jSONObject.putOpt("total_duration", Long.valueOf(hVar.c + hVar.b()));
                h hVar2 = h.this;
                long jB = hVar2.b();
                if (jB > hVar2.b) {
                    hVar2.d = jB;
                } else {
                    jB = hVar2.d;
                }
                jSONObject.putOpt("close_duration", Long.valueOf(jB));
                g.a aVarA = g.a().a(str);
                jSONObject.putOpt("front_total_req_times", Long.valueOf(g.a(aVarA.d) ? aVarA.a.getAndAdd(1) : aVarA.a.get()));
                g.a aVarA2 = g.a().a(str);
                jSONObject.putOpt("back_total_req_times", Long.valueOf(!g.a(aVarA2.d) ? aVarA2.b.getAndAdd(1) : aVarA2.b.get()));
                g.a aVarA3 = g.a().a(str);
                jSONObject.putOpt("close_front_req_times", Long.valueOf(g.a(aVarA3.d) ? aVarA3.c.getAndAdd(1) : aVarA3.c.get()));
                jSONObject.putOpt("req_status", Long.valueOf(h.a(h.this)));
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }
    }

    private h() {
        sg.bigo.ads.common.f.a.a().d = this;
    }

    public static /* synthetic */ int a(h hVar) {
        return hVar.h ? 1 : 2;
    }

    public static h a() {
        return f;
    }

    public final void a(long j2, long j3) {
        this.h = true;
        this.i = j2;
        a aVar = this.e;
        aVar.b = j3;
        long j4 = this.g;
        if (j4 > 0) {
            long j5 = this.f25j;
            if (j5 > 0 && j2 - j5 >= j4) {
                this.c = 0L;
                this.d = 0L;
                aVar.c = System.currentTimeMillis();
                g.a().a.clear();
            }
        }
        a aVar2 = this.e;
        if (aVar2.c == 0) {
            aVar2.c = System.currentTimeMillis();
        }
        g.a().a(true);
    }

    public final void a(n nVar) {
        this.a = nVar.a();
        this.b = nVar.b();
        this.g = nVar.c();
    }

    public final void a(boolean z, long j2, long j3, long j4) {
        this.h = false;
        this.f25j = j3;
        this.i = 0L;
        long j5 = j3 - j2;
        if (j5 > 0 && j5 > this.b) {
            this.c += j5;
            this.d = j5;
            if (this.a) {
                sg.bigo.ads.core.d.b.a(z ? 1 : 2, j4, j5);
            }
        }
        g.a().a(false);
    }

    public final long b() {
        long j2 = this.i;
        if (j2 <= 0) {
            return 0L;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        if (jElapsedRealtime <= 0 || jElapsedRealtime <= this.b) {
            return 0L;
        }
        return jElapsedRealtime;
    }
}
