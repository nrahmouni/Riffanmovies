package sg.bigo.ads.common.u.a;

import android.net.TrafficStats;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.net.URL;
import org.apache.http.conn.ConnectTimeoutException;
import sg.bigo.ads.common.g;
import sg.bigo.ads.common.u.h;
import sg.bigo.ads.common.u.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a implements sg.bigo.ads.common.u.d {
    private final b a = new b();

    @Nullable
    private final g b;

    /* JADX INFO: renamed from: sg.bigo.ads.common.u.a.a$a, reason: collision with other inner class name */
    public static class C0026a implements Closeable {
        private final d a;

        public C0026a(d dVar) {
            this.a = dVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            d dVar = this.a;
            if (dVar != null) {
                dVar.a.disconnect();
            }
        }
    }

    public a(@Nullable g gVar) {
        this.b = gVar;
        e.k();
    }

    private void a(@NonNull c cVar, @NonNull sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c> bVar, boolean z) {
        Throwable th2;
        InputStream inputStreamA;
        int i;
        URL url;
        TrafficStats.setThreadStatsTag(9999000);
        boolean z3 = false;
        d dVar = null;
        try {
            d dVar2 = new d(cVar);
            try {
                d.a aVarB = dVar2.b();
                if (aVarB != null) {
                    bVar.a(cVar.a, aVarB.b, aVarB.e);
                    if (aVarB.c == 0 && (url = aVarB.a) != null) {
                        this.a.a(cVar.b, url);
                        try {
                            c cVarA = cVar.a(aVarB.a);
                            sg.bigo.ads.common.t.a.a(0, 3, "AndroidNetClient", "process redirect, " + aVarB.a);
                            if (cVar.c) {
                                cVar.a.a("Accept-Encoding");
                            }
                            a(cVarA, bVar, z);
                            sg.bigo.ads.common.utils.g.a(null);
                            dVar2.a.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            return;
                        } catch (i unused) {
                        }
                    }
                }
                if (bVar.a(cVar.a, dVar2.b)) {
                    sg.bigo.ads.common.t.a.a(0, 3, "AndroidNetClient", cVar + ", responseCode = " + dVar2.b + ", is valid.");
                    inputStreamA = dVar2.a();
                    try {
                        a(bVar, cVar, bVar.a(new sg.bigo.ads.common.u.c.a(cVar.a.i, dVar2.b, inputStreamA, dVar2.c, z ? null : new C0026a(dVar2))));
                    } catch (Throwable th3) {
                        th2 = th3;
                        dVar = dVar2;
                        try {
                            if (th2 instanceof SocketTimeoutException) {
                                i = 702;
                            } else {
                                i = th2 instanceof ConnectTimeoutException ? 701 : 700;
                            }
                            a(bVar, cVar, new h(i, th2.getMessage()));
                            sg.bigo.ads.common.t.a.a(0, "AndroidNetClient", cVar + ", error = " + th2.getMessage());
                            sg.bigo.ads.common.utils.g.a(inputStreamA);
                            if (dVar != null) {
                                dVar.a.disconnect();
                            }
                            return;
                        } finally {
                            if (z) {
                                sg.bigo.ads.common.utils.g.a(inputStreamA);
                                if (dVar != null) {
                                    dVar.a.disconnect();
                                }
                            }
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                } else {
                    String strA = aVarB != null ? aVarB.d : null;
                    InputStream errorStream = dVar2.a.getErrorStream();
                    if (TextUtils.isEmpty(strA)) {
                        strA = sg.bigo.ads.common.utils.g.a(errorStream);
                    }
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(strA)) {
                        sb.append(strA);
                        sb.append(", ");
                    }
                    sb.append("responseCode is ");
                    sb.append(dVar2.b);
                    sb.append(", validate fail.");
                    sg.bigo.ads.common.t.a.a(0, "AndroidNetClient", cVar + ", responseCode = " + dVar2.b + ", is invalid.");
                    a(bVar, cVar, new sg.bigo.ads.common.u.e(dVar2.b, sb.toString()));
                    z3 = true;
                    inputStreamA = errorStream;
                }
                if (z || z3) {
                    sg.bigo.ads.common.utils.g.a(inputStreamA);
                    dVar2.a.disconnect();
                }
                TrafficStats.clearThreadStatsTag();
            } catch (Throwable th4) {
                th2 = th4;
                inputStreamA = null;
            }
        } catch (Throwable th5) {
            th2 = th5;
            inputStreamA = null;
        }
    }

    private static void a(@NonNull sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c> bVar, @NonNull c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
        if (!cVar.b()) {
            cVar.a.j.c();
        }
        bVar.a(cVar.a, cVar2);
    }

    private static void a(@NonNull sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c> bVar, @NonNull c cVar, @NonNull h hVar) {
        if (!cVar.b()) {
            sg.bigo.ads.common.u.a aVar = cVar.a.j;
            if (hVar.getClass() == h.class) {
                aVar.b();
            } else if (hVar.getClass() == sg.bigo.ads.common.u.e.class) {
                aVar.c();
            }
        }
        bVar.a(cVar.a, hVar);
    }

    public final void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.b bVar) {
        new e(cVar.k, cVar, bVar) { // from class: sg.bigo.ads.common.u.a.a.1
            public final void a(sg.bigo.ads.common.u.b.c cVar2, sg.bigo.ads.common.u.b bVar2) {
                a.this.a(cVar2, (sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c>) bVar2, true);
            }
        }.l();
    }

    public final void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c> bVar, boolean z) {
        a(new c(cVar, this.a, this.b), bVar, z);
    }

    public final void b(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.b bVar) {
        new e(cVar.k, cVar, bVar) { // from class: sg.bigo.ads.common.u.a.a.2
            public final void a(sg.bigo.ads.common.u.b.c cVar2, sg.bigo.ads.common.u.b bVar2) {
                a.this.a(cVar2, (sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c>) bVar2, true);
            }
        }.l();
    }

    public final void c(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.b bVar) {
        a(cVar, (sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c>) bVar, false);
    }
}
