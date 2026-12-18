package sg.bigo.ads.controller.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.MimeTypeMap;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.core.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l extends b implements sg.bigo.ads.core.a.a {
    private static final AtomicInteger N = new AtomicInteger();
    public String D;

    @Nullable
    public sg.bigo.ads.api.core.o.a E;

    @Nullable
    public sg.bigo.ads.api.core.o.a[] F;

    @Nullable
    public sg.bigo.ads.api.core.o.c G;
    public int H;
    public int I;

    @Nullable
    public sg.bigo.ads.api.core.o.b J;

    @Nullable
    public sg.bigo.ads.api.core.o.d K;
    public int L;

    @Nullable
    public sg.bigo.ads.api.core.i.b M;

    @Nullable
    private sg.bigo.ads.core.f.a.p O;

    @Nullable
    private sg.bigo.ads.api.core.n P;
    private boolean Q;
    private String R;

    @NonNull
    private int S;
    private int T;

    @NonNull
    private long U;
    private sg.bigo.ads.core.f.a.a.a V;
    private sg.bigo.ads.core.f.a.a.a W;
    private boolean X;
    private boolean Y;
    private int Z;
    private int aa;
    private int ab;
    private int ac;
    private Pair<Bitmap, String> ad;
    private boolean ae;
    private final String af;
    private String ag;
    private boolean ah;
    private u ai;

    public l(long j, @NonNull sg.bigo.ads.api.core.h hVar, @NonNull sg.bigo.ads.api.a.l lVar, @NonNull JSONObject jSONObject) {
        super(j, hVar, lVar, jSONObject);
        this.I = 0;
        this.L = 0;
        this.Q = false;
        this.S = 0;
        this.T = 0;
        this.X = false;
        this.Y = false;
        this.Z = 4;
        this.aa = 6;
        this.ab = 4;
        this.ac = 0;
        this.ae = false;
        this.D = jSONObject.optString("iurl");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icon");
        if (jSONObjectOptJSONObject != null) {
            this.E = new i(jSONObjectOptJSONObject);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList.add(new i(jSONObjectOptJSONObject2));
                }
            }
            i[] iVarArr = new i[arrayList.size()];
            this.F = iVarArr;
            this.F = (sg.bigo.ads.api.core.o.a[]) arrayList.toArray(iVarArr);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject3 != null) {
            this.G = new r(jSONObjectOptJSONObject3);
        }
        this.J = new j(jSONObject);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ad_play_cfg");
        if (jSONObjectOptJSONObject4 != null) {
            this.K = new s(jSONObjectOptJSONObject4);
        }
        this.H = jSONObject.optInt("immersive_ad_type", 0);
        try {
            if (1 == this.A) {
                List<sg.bigo.ads.api.core.c> list = this.a;
                if (!sg.bigo.ads.common.utils.k.a(list)) {
                    sg.bigo.ads.api.a.m mVar = this.y;
                    if (mVar == null || mVar.a("multi_ads.multi_ads_type") != 1) {
                        this.I = 1;
                    } else {
                        this.I = 2;
                    }
                    for (sg.bigo.ads.api.core.c cVar : list) {
                        if (cVar instanceof l) {
                            ((l) cVar).I = this.I;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("display");
        if (jSONObjectOptJSONObject5 != null) {
            this.M = new h(jSONObjectOptJSONObject5);
        }
        this.af = this.f41l + "_" + this.c + "_" + N.addAndGet(1);
    }

    @Nullable
    private sg.bigo.ads.core.f.a.b bp() {
        sg.bigo.ads.core.f.a.p pVar = this.O;
        if (pVar != null) {
            return pVar.n;
        }
        return null;
    }

    @NonNull
    public final String a(Context context) {
        return aR() ? sg.bigo.ads.common.o.c(context) : sg.bigo.ads.common.o.b(context);
    }

    public final void a(Pair<Bitmap, String> pair) {
        this.ad = pair;
    }

    public final void a(sg.bigo.ads.api.core.n nVar) {
        sg.bigo.ads.api.core.n nVar2 = this.P;
        if (nVar2 == null || nVar2.c <= 0 || nVar.c != 0) {
            this.P = nVar;
        }
    }

    public final void a(sg.bigo.ads.core.f.a.a.a aVar) {
        this.V = aVar;
    }

    public final void a(sg.bigo.ads.core.f.a.p pVar) {
        this.O = pVar;
        if (pVar != null && sg.bigo.ads.common.utils.q.b(pVar.m)) {
            N().a(this.O.m);
        }
        sg.bigo.ads.api.core.o.d dVar = this.K;
        if (dVar != null) {
            dVar.a(aT());
        }
    }

    @Nullable
    public final sg.bigo.ads.api.core.o.d aA() {
        return this.K;
    }

    public final int aB() {
        return this.S;
    }

    public final int aC() {
        return this.T;
    }

    public final long aD() {
        return this.U;
    }

    public final boolean aE() {
        sg.bigo.ads.core.f.a.a.a aVar = this.W;
        return aVar != null && aVar.a();
    }

    public final boolean aF() {
        sg.bigo.ads.core.f.a.a.a aVar = this.V;
        return aVar != null && aVar.a();
    }

    public final int aG() {
        return this.I;
    }

    public final String aH() {
        return this.ag;
    }

    public final String aI() {
        return !TextUtils.isEmpty(this.af) ? this.af : String.valueOf(this.j);
    }

    @Nullable
    public final String aJ() {
        sg.bigo.ads.core.f.a.b bVarBp = bp();
        if (bVarBp != null) {
            return bVarBp.c;
        }
        return null;
    }

    public final long aK() {
        sg.bigo.ads.api.core.o.d dVar = this.K;
        if (dVar != null) {
            return dVar.a();
        }
        return 0L;
    }

    public final int aL() {
        return this.L;
    }

    public final String aM() {
        sg.bigo.ads.core.f.a.b bVarBp = bp();
        String str = bVarBp != null ? bVarBp.e : null;
        if (sg.bigo.ads.common.utils.q.b(str)) {
            return str;
        }
        sg.bigo.ads.core.f.a.p pVar = this.O;
        if (pVar != null) {
            return pVar.o;
        }
        return null;
    }

    public final boolean aN() {
        sg.bigo.ads.api.core.o.d dVar;
        if (!aR() && (dVar = this.K) != null && dVar.b() && dVar.c() < 100) {
            sg.bigo.ads.core.f.a.b bVarBp = bp();
            if (bVarBp != null ? "video/mp4".equals(bVarBp.d) : false) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String aO() {
        return aJ();
    }

    @Nullable
    public final String aP() {
        String strAM = aM();
        if (!sg.bigo.ads.common.utils.q.a(strAM)) {
            return strAM;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(hashCode());
        return sb.toString();
    }

    public final boolean aQ() {
        return this.h == 2;
    }

    public final boolean aR() {
        sg.bigo.ads.core.f.a.b bVarBp = bp();
        return bVarBp != null && bVarBp.a();
    }

    public final String aS() {
        sg.bigo.ads.api.core.o.a aVar;
        sg.bigo.ads.api.core.o.a[] aVarArr = this.F;
        if (aVarArr == null || aVarArr.length <= 0 || (aVar = aVarArr[0]) == null) {
            return null;
        }
        return aVar.c();
    }

    public final long aT() {
        sg.bigo.ads.core.f.a.p pVar = this.O;
        if (pVar != null) {
            return pVar.s;
        }
        return 0L;
    }

    @Nullable
    public final sg.bigo.ads.api.core.n aU() {
        return this.P;
    }

    public final boolean aV() {
        return this.Q;
    }

    public final void aW() {
        this.Q = true;
    }

    public final String aX() {
        String strAS;
        if (!sg.bigo.ads.common.utils.q.a(this.R)) {
            return this.R;
        }
        if (aQ()) {
            sg.bigo.ads.core.f.a.b bVarBp = bp();
            if (bVarBp != null) {
                this.R = bVarBp.d;
            }
            if (!sg.bigo.ads.common.utils.q.a(this.R)) {
                return this.R;
            }
            strAS = aJ();
        } else {
            strAS = aS();
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(strAS));
        this.R = mimeTypeFromExtension;
        return mimeTypeFromExtension;
    }

    public final boolean aY() {
        return this.ae;
    }

    public final void aZ() {
        this.ae = true;
    }

    @Nullable
    public final sg.bigo.ads.api.core.o.a au() {
        return this.E;
    }

    @Nullable
    public final sg.bigo.ads.api.core.i.b av() {
        return this.M;
    }

    @Nullable
    public final sg.bigo.ads.api.core.o.a[] aw() {
        return this.F;
    }

    @Nullable
    public final sg.bigo.ads.api.core.o.c ax() {
        return this.G;
    }

    @Nullable
    public final String ay() {
        return this.D;
    }

    @Nullable
    public final sg.bigo.ads.api.core.o.b az() {
        return this.J;
    }

    @NonNull
    public final String b(Context context) {
        return a(context) + File.separator + aP();
    }

    public final void b(long j) {
        this.U = j;
    }

    public final void b(sg.bigo.ads.core.f.a.a.a aVar) {
        this.W = aVar;
    }

    public final boolean ba() {
        return this.X;
    }

    public final void bb() {
        this.X = true;
    }

    public final int bc() {
        return this.Z;
    }

    public final int bd() {
        return this.aa;
    }

    public final int be() {
        return this.ab;
    }

    public final int bf() {
        return this.ac;
    }

    public final Pair<Bitmap, String> bg() {
        return this.ad;
    }

    public final boolean bh() {
        return this.Y;
    }

    public final void bi() {
        this.Y = true;
    }

    public final void bj() {
        this.ah = true;
    }

    public final boolean bk() {
        return this.ah;
    }

    public final sg.bigo.ads.core.f.a.a.a bl() {
        return this.V;
    }

    public final sg.bigo.ads.core.f.a.a.a bm() {
        return this.W;
    }

    @NonNull
    public final u bn() {
        if (this.ai == null) {
            this.ai = new u(this.C);
        }
        return this.ai;
    }

    public final sg.bigo.ads.core.f.a.p bo() {
        return this.O;
    }

    public final String c(Context context) {
        Pair pair;
        if (!aN()) {
            this.L = 0;
            return b(context);
        }
        sg.bigo.ads.core.player.a.d dVarB = sg.bigo.ads.core.player.b.a().b();
        String strAJ = aJ();
        String strA = a(context);
        String strAP = aP();
        File file = new File(strA, strAP);
        if (file.exists()) {
            pair = new Pair(Uri.fromFile(file).toString(), 1);
        } else if (dVarB.a()) {
            StringBuilder sb = new StringBuilder(strAJ);
            if (strAJ.contains("?")) {
                sb.append("&");
            } else {
                sb.append("?");
            }
            sb.append("path=");
            sb.append(strA);
            sb.append("&");
            sb.append("name=");
            sb.append(strAP);
            pair = new Pair(String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(dVarB.c), sg.bigo.ads.common.utils.q.e(sb.toString())), 2);
        } else {
            pair = new Pair(strAJ, 3);
        }
        this.L = ((Integer) pair.second).intValue();
        return (String) pair.first;
    }

    public final void c(String str) {
        if (this.I == 2) {
            this.I = 3;
            List<sg.bigo.ads.api.core.c> list = this.a;
            if (!sg.bigo.ads.common.utils.k.a(list)) {
                for (sg.bigo.ads.api.core.c cVar : list) {
                    if (cVar instanceof l) {
                        ((l) cVar).I = this.I;
                    }
                }
            }
        }
        if (this.ag == null) {
            this.ag = str;
            return;
        }
        this.ag += "," + str;
    }

    public final boolean c(@IntRange(from = 1, to = 100) long j) {
        sg.bigo.ads.api.core.o.d dVar = this.K;
        return j >= ((long) (dVar != null ? dVar.c() : 50));
    }

    public final void d(String str) {
        if ("video/mp4".equals(this.R) || sg.bigo.ads.common.utils.q.a(str)) {
            return;
        }
        this.R = str;
    }

    public final void f(int i) {
        this.S = i;
    }

    public final void g(int i) {
        this.T = i;
    }

    public final void h(int i) {
        this.Z = i;
    }

    public final void i(int i) {
        this.aa = i;
    }

    public final void j(int i) {
        this.ab = i;
    }

    public final void k(int i) {
        this.ac = i;
    }

    @Override // sg.bigo.ads.controller.c.b
    public final String s() {
        sg.bigo.ads.core.f.a.p pVar = this.O;
        return (pVar == null || !sg.bigo.ads.common.utils.q.b(pVar.p)) ? super.s() : this.O.p;
    }

    @Override // sg.bigo.ads.controller.c.b
    public final String t() {
        sg.bigo.ads.core.f.a.p pVar = this.O;
        return (pVar == null || !sg.bigo.ads.common.utils.q.b(pVar.q)) ? super.t() : this.O.q;
    }
}
