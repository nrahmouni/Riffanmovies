package sg.bigo.ads.controller.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import okhttp3.internal.ws.WebSocketProtocol;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.core.q;
import sg.bigo.ads.common.u.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<T extends sg.bigo.ads.common.u.a> {
    public final int a;
    public final sg.bigo.ads.common.g b;
    public final sg.bigo.ads.controller.a.b c;
    public final long d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;
    public final q h;
    public String i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.b, sg.bigo.ads.common.u.c.d> f81j;

    /* JADX INFO: renamed from: sg.bigo.ads.controller.g.a$a, reason: collision with other inner class name */
    public static class C0016a extends sg.bigo.ads.common.u.b.b<sg.bigo.ads.controller.a.f> {
        private final long o;

        public C0016a(Context context, int i, @NonNull sg.bigo.ads.controller.a.f fVar, long j2) {
            super(i, fVar, context);
            this.o = j2;
        }

        public final void h() {
            super.h();
            sg.bigo.ads.controller.a.f fVar = (sg.bigo.ads.controller.a.f) ((sg.bigo.ads.common.u.b.c) this).j;
            HashMap map = new HashMap();
            map.put("pre_host", fVar.f());
            map.put("host_cfg_clear", Integer.valueOf(fVar.h() ? 1 : 0));
            map.put("host_src", fVar.i());
            sg.bigo.ads.controller.a.j jVarG = fVar.g();
            if (jVarG != null) {
                map.put("host_type", Integer.valueOf(jVarG.d()));
            }
            a(map);
            long j2 = this.o;
            if (j2 > 0) {
                fVar.a(j2);
            }
        }
    }

    public interface b {
        void a(String str, Object obj);
    }

    public a(@NonNull sg.bigo.ads.common.g gVar, @Nullable sg.bigo.ads.controller.a.b bVar) {
        this(gVar, bVar, 15000L);
    }

    public a(@NonNull sg.bigo.ads.common.g gVar, @Nullable sg.bigo.ads.controller.a.b bVar, long j2) {
        this.h = new q();
        this.i = null;
        this.f81j = new sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.b, sg.bigo.ads.common.u.c.d>() { // from class: sg.bigo.ads.controller.g.a.1
            private long b = -1L;
            private boolean c = false;

            public final /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar) {
                return new sg.bigo.ads.common.u.c.d(aVar);
            }

            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar) {
                super.a((sg.bigo.ads.common.u.b.b) cVar);
                this.b = SystemClock.elapsedRealtime();
                this.c = sg.bigo.ads.common.f.b.d();
            }

            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
                sg.bigo.ads.common.u.b.b bVar2 = (sg.bigo.ads.common.u.b.b) cVar;
                sg.bigo.ads.common.u.c.d dVar = (sg.bigo.ads.common.u.c.d) cVar2;
                String strA = dVar.a();
                if (bVar2.f) {
                    try {
                        if (TextUtils.isEmpty(strA) || !strA.trim().startsWith("{")) {
                            String strA2 = sg.bigo.ads.common.j.a.a(strA, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F", null);
                            if (TextUtils.isEmpty(strA2)) {
                                bVar2.g = 0;
                            } else {
                                try {
                                    bVar2.g = 1;
                                    strA = strA2;
                                } catch (Exception unused) {
                                    strA = strA2;
                                    bVar2.g = 2;
                                    try {
                                        bVar2.h = dVar.a("logid");
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                        } else {
                            bVar2.g = 3;
                        }
                        bVar2.h = dVar.a("logid");
                    } catch (Exception unused3) {
                    }
                }
                a aVar = a.this;
                q qVar = aVar.h;
                boolean z = bVar2.e;
                boolean z2 = bVar2.f;
                int i = bVar2.g;
                String str = bVar2.h;
                qVar.a = z;
                qVar.b = z2;
                qVar.c = i;
                qVar.d = str;
                if (z && (!z2 || i != 1)) {
                    if (z2) {
                        aVar.i();
                    } else {
                        sg.bigo.ads.common.x.a.u();
                    }
                }
                sg.bigo.ads.controller.h.a aVar2 = new sg.bigo.ads.controller.h.a(strA);
                if (aVar2.a()) {
                    a.this.a(bVar2.g(), aVar2.c, aVar2.d);
                } else {
                    a.this.a(bVar2.g(), WebSocketProtocol.CLOSE_NO_STATUS_CODE, aVar2.a, aVar2.b, aVar2.d);
                }
                a.a(a.this, sg.bigo.ads.common.utils.l.a(aVar2.d, "host_cfg"), bVar2.g(), this.b);
                if (a.this.g() && a.this.i == null) {
                    long jElapsedRealtime = this.b > 0 ? SystemClock.elapsedRealtime() - this.b : 0L;
                    sg.bigo.ads.common.u.a aVar3 = ((sg.bigo.ads.common.u.b.c) bVar2).j;
                    String strD = aVar3.e() ? aVar3.d() : kf.b.ANONYMOUS_REGION_ID;
                    String strG = bVar2.g();
                    int i2 = dVar.a.a;
                    boolean z3 = this.c;
                    int iE = bVar2.e();
                    a aVar4 = a.this;
                    String str2 = aVar4.e;
                    String str3 = aVar4.f;
                    String str4 = aVar4.g;
                    sg.bigo.ads.common.g gVar2 = aVar4.b;
                    sg.bigo.ads.core.d.b.a(strG, strD, true, jElapsedRealtime, i2, kf.b.ANONYMOUS_REGION_ID, z3, iE, str2, str3, str4, gVar2 != null ? gVar2.X() : null, bVar2.e, bVar2.f, bVar2.g, bVar2.h);
                }
            }

            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.h hVar) {
                String str;
                sg.bigo.ads.common.u.b.b bVar2 = (sg.bigo.ads.common.u.b.b) cVar;
                if (a.this.g() && a.this.i == null) {
                    long jElapsedRealtime = this.b > 0 ? SystemClock.elapsedRealtime() - this.b : 0L;
                    String strG = bVar2.g();
                    if (hVar.a == 900) {
                        strG = "https://invalid.url";
                    }
                    String str2 = strG;
                    sg.bigo.ads.common.u.a aVar = ((sg.bigo.ads.common.u.b.c) bVar2).j;
                    String strD = aVar.e() ? aVar.d() : kf.b.ANONYMOUS_REGION_ID;
                    int i = hVar.a;
                    String message = hVar.getMessage();
                    boolean z = this.c;
                    int iE = bVar2.e();
                    a aVar2 = a.this;
                    String str3 = aVar2.e;
                    String str4 = aVar2.f;
                    String str5 = aVar2.g;
                    sg.bigo.ads.common.g gVar2 = aVar2.b;
                    sg.bigo.ads.core.d.b.a(str2, strD, false, jElapsedRealtime, i, message, z, iE, str3, str4, str5, gVar2 == null ? null : gVar2.X(), bVar2.e, bVar2.f, bVar2.g, bVar2.h);
                }
                int i2 = 1025;
                int i3 = hVar.a;
                if (i3 == 701 || i3 == 702) {
                    str = "Request timeout.";
                } else {
                    str = "(" + hVar.a + ") " + hVar.getMessage();
                    i2 = 1026;
                }
                a.this.a(bVar2.g(), i2, hVar.a, str, null);
                a.this.a(bVar2.g());
            }
        };
        this.a = sg.bigo.ads.common.y.a.a();
        this.b = gVar;
        this.c = bVar;
        this.d = j2;
        this.e = gVar.Q();
        this.f = gVar.R();
        this.g = gVar.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.c != null && h() && this.i == null) {
            this.c.a(100L, str);
        }
    }

    public static /* synthetic */ void a(a aVar, final String str, final String str2, final long j2) {
        if (aVar.c != null) {
            if (TextUtils.isEmpty(str)) {
                aVar.a(str2);
            } else {
                sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.g.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVar2 = a.this;
                        sg.bigo.ads.controller.a.b bVar = aVar2.c;
                        if (bVar == null || bVar.a(str, str2, j2, aVar2.g()).d == 0) {
                            return;
                        }
                        a.this.a(str2);
                    }
                });
            }
        }
    }

    public final int a() {
        return this.a;
    }

    @NonNull
    @CallSuper
    public StringBuilder a(long j2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.a()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.b()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.c()));
        sb.append(",");
        sb.append(this.b.d());
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.i()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.j()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.y()));
        sb.append(",50400");
        sb.append(",");
        sb.append(j2);
        boolean zQ = sg.bigo.ads.common.x.a.q();
        sb.append(",");
        if (zQ) {
            sb.append(",");
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.C()));
            sb.append(",");
        } else {
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.A()));
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.B()));
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.C()));
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.G()));
        }
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(str));
        return sb;
    }

    public abstract void a(int i, int i2, String str);

    @CallSuper
    public void a(String str, int i, int i2, String str2, @Nullable Map<String, Object> map) {
        a(i, i2, str2);
    }

    @CallSuper
    public void a(String str, @NonNull String str2, @NonNull Map<String, Object> map) {
        a(str2, map);
    }

    public abstract void a(@NonNull String str, @NonNull Map<String, Object> map);

    public abstract void a(@NonNull b bVar);

    public final void b() {
        final JSONObject jSONObject;
        String str;
        Object objA;
        String str2;
        sg.bigo.ads.common.u.a aVarF = f();
        sg.bigo.ads.common.u.b.b c0016a = aVarF instanceof sg.bigo.ads.controller.a.f ? new C0016a(this.b.af(), this.a, (sg.bigo.ads.controller.a.f) aVarF, e()) : new sg.bigo.ads.common.u.b.b(this.a, aVarF, this.b.af());
        boolean z = false;
        int i = 0;
        z = false;
        if (sg.bigo.ads.common.x.a.q() && !(this instanceof l)) {
            String str3 = "Missing CCPA consent";
            if (sg.bigo.ads.common.x.a.m() == 2) {
                str2 = "Missing GDPR consent";
                i = 1;
            } else {
                str2 = "Missing CCPA consent";
            }
            if (sg.bigo.ads.common.x.a.o() == 2) {
                i++;
                str2 = "Missing LGPD consent";
            }
            if (sg.bigo.ads.common.x.a.n() == 2) {
                i++;
            } else {
                str3 = str2;
            }
            if (sg.bigo.ads.common.x.a.p() == 2) {
                i++;
                str3 = "Missing COPPA consent";
            }
            if (i > 1) {
                str3 = "Missing user consent";
            }
            this.f81j.a(c0016a, new sg.bigo.ads.common.u.h(800, str3));
            return;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt("app_key", sg.bigo.ads.common.utils.q.a(this.b.a()));
            jSONObject.putOpt("pkg_name", sg.bigo.ads.common.utils.q.a(this.b.b()));
            jSONObject.putOpt("pkg_ver", sg.bigo.ads.common.utils.q.a(this.b.c()));
            jSONObject.putOpt("pkg_vc", Integer.valueOf(this.b.d()));
            jSONObject.putOpt("pkg_ch", this.b.e());
            jSONObject.putOpt("os", sg.bigo.ads.common.utils.q.a(this.b.i()));
            jSONObject.putOpt("os_ver", sg.bigo.ads.common.utils.q.a(this.b.j()));
            jSONObject.putOpt("os_lang", this.b.k());
            jSONObject.putOpt("vendor", this.b.l());
            jSONObject.putOpt("model", this.b.m());
            jSONObject.putOpt("resolution", this.b.o());
            jSONObject.putOpt("dpi", Integer.valueOf(this.b.p()));
            jSONObject.putOpt("dpi_f", this.b.q());
            jSONObject.putOpt("net", this.b.r());
            jSONObject.putOpt("timezone", this.b.s());
            jSONObject.putOpt("country", this.b.t());
            jSONObject.putOpt("sdk_ver", sg.bigo.ads.common.utils.q.a(this.b.y()));
            jSONObject.putOpt("sdk_vc", 50400);
            if (sg.bigo.ads.common.x.a.q()) {
                str = "consent_status";
                objA = Integer.valueOf(sg.bigo.ads.core.d.b.b());
            } else {
                jSONObject.putOpt("gaid", sg.bigo.ads.common.utils.q.a(this.b.A()));
                jSONObject.putOpt("hw_id", sg.bigo.ads.common.utils.q.a(this.b.G()));
                jSONObject.putOpt("fire_id", sg.bigo.ads.common.utils.q.a(this.b.ae()));
                str = "af_id";
                objA = sg.bigo.ads.common.utils.q.a(this.b.B());
            }
            jSONObject.putOpt(str, objA);
            jSONObject.putOpt("uid", sg.bigo.ads.common.utils.q.a(this.b.C()));
            long jD = this.b.D();
            jSONObject.putOpt("timestamp", Long.valueOf(jD));
            jSONObject.putOpt("abflags", this.b.E());
            jSONObject.putOpt("batsa", Integer.valueOf(this.b.ag() ? 1 : 0));
            jSONObject.putOpt("datasa", Integer.valueOf(this.b.ah()));
            jSONObject.putOpt("root", Integer.valueOf(this.b.ai() ? 1 : 0));
            String string = UUID.randomUUID().toString();
            jSONObject.putOpt("request_id", sg.bigo.ads.common.utils.q.a(string));
            jSONObject.putOpt("sdk_channel", this.b.aa());
            jSONObject.putOpt("simulator_file", Integer.valueOf(this.b.ab()));
            jSONObject.putOpt("sim_country", this.f);
            jSONObject.putOpt("system_country", this.g);
            jSONObject.putOpt("inst_src", this.b.T());
            a(new b() { // from class: sg.bigo.ads.controller.g.a.3
                @Override // sg.bigo.ads.controller.g.a.b
                public final void a(String str4, Object obj) {
                    if (TextUtils.isEmpty(str4)) {
                        return;
                    }
                    try {
                        jSONObject.putOpt(str4, obj);
                    } catch (JSONException unused) {
                    }
                }
            });
            jSONObject.putOpt("sign", sg.bigo.ads.common.utils.m.a(a(jD, string).toString()));
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (sg.bigo.ads.common.x.a.t() && j()) {
            z = true;
        }
        sg.bigo.ads.common.u.f fVarD = d();
        c0016a.b = jSONObject;
        c0016a.c = null;
        c0016a.d = fVarD;
        c0016a.e = z;
        ((sg.bigo.ads.common.u.b.c) c0016a).l = this.d;
        c0016a.a("SDK-Version-Code", BigoAdSdk.getSDKVersion());
        ((sg.bigo.ads.common.u.b.c) c0016a).k = c();
        sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.b, sg.bigo.ads.common.u.c.d> bVar = this.f81j;
        if (bVar == null) {
            bVar = sg.bigo.ads.common.u.b.d;
        }
        sg.bigo.ads.common.u.g.a.a(c0016a, bVar);
    }

    @Nullable
    public abstract sg.bigo.ads.common.n.e c();

    public sg.bigo.ads.common.u.f d() {
        return sg.bigo.ads.common.u.b.b.a;
    }

    public long e() {
        return 0L;
    }

    @NonNull
    public abstract T f();

    public boolean g() {
        return true;
    }

    public boolean h() {
        return true;
    }

    public abstract void i();

    public abstract boolean j();
}
