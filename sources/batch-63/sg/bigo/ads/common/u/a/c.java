package sg.bigo.ads.common.u.a;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import sg.bigo.ads.common.g;
import sg.bigo.ads.common.u.f;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public final sg.bigo.ads.common.u.b.c<? extends sg.bigo.ads.common.u.a> a;
    public URL b;
    public boolean c;
    private final b d;
    private final g e;

    @Nullable
    private final URL f;
    private int g;
    private HttpURLConnection h;

    private c(@NonNull sg.bigo.ads.common.u.b.c cVar, @Nullable URL url, @Nullable URL url2, @NonNull b bVar, @Nullable g gVar) {
        this.c = false;
        this.a = cVar;
        this.b = url;
        this.f = url2;
        this.d = bVar;
        this.e = gVar;
        sg.bigo.ads.common.t.a.a(0, 3, "HttpRequest", "request, " + cVar + ", redirectURL= " + url2 + ", content=" + cVar.d());
    }

    public c(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull b bVar, @Nullable g gVar) {
        this(cVar, null, null, bVar, gVar);
    }

    private URL a(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (this.e == null || !this.a.n) {
            return new URL(uri.toString());
        }
        Uri.Builder builderBuildUpon = Uri.parse(uri.toString()).buildUpon();
        a(builderBuildUpon, "sdk_ver", this.e.y());
        a(builderBuildUpon, "sdk_vc", "50400");
        a(builderBuildUpon, "country", this.e.U());
        a(builderBuildUpon, "app_key", this.e.a());
        a(builderBuildUpon, "pkg_ver", this.e.c());
        StringBuilder sb = new StringBuilder();
        sb.append(this.e.d());
        a(builderBuildUpon, "pkg_vc", sb.toString());
        a(builderBuildUpon, "os", this.e.i());
        a(builderBuildUpon, "os_ver", this.e.j());
        a(builderBuildUpon, "os_lang", this.e.k());
        a(builderBuildUpon, "vendor", this.e.l());
        a(builderBuildUpon, "model", this.e.m());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.e.p());
        a(builderBuildUpon, "dpi", sb2.toString());
        a(builderBuildUpon, "dpi_f", this.e.q());
        a(builderBuildUpon, "resolution", this.e.o());
        a(builderBuildUpon, "net", this.e.r());
        a(builderBuildUpon, "tz", this.e.s());
        if (this.a.f()) {
            a(builderBuildUpon, "enc", "1");
        }
        return new URL(builderBuildUpon.build().toString());
    }

    private static void a(Uri.Builder builder, String str, String str2) {
        if (builder == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public final HttpURLConnection a() throws IOException {
        URL urlA = this.f;
        if (urlA == null) {
            this.a.a("PreHost");
            sg.bigo.ads.common.u.a aVar = this.a.j;
            String strA = aVar.a();
            String strF = aVar.f();
            String strD = aVar.d();
            if (!TextUtils.isEmpty(strF) && !TextUtils.isEmpty(strD) && !TextUtils.equals(strF, strD)) {
                this.a.a("PreHost", strF);
            }
            if (aVar.e()) {
                this.a.a("Host", strD);
            }
            this.a.h();
            urlA = a(Uri.parse(strA));
            this.b = urlA;
        } else if (urlA != null && this.e != null && this.a.n) {
            urlA = a(Uri.parse(urlA.toString()));
        }
        boolean zEqualsIgnoreCase = "HTTPS".equalsIgnoreCase(urlA.getProtocol());
        URLConnection uRLConnectionOpenConnection = urlA.openConnection();
        this.h = zEqualsIgnoreCase ? (HttpsURLConnection) uRLConnectionOpenConnection : (HttpURLConnection) uRLConnectionOpenConnection;
        this.h.setInstanceFollowRedirects(false);
        this.h.setDoInput(true);
        this.h.setUseCaches(false);
        this.h.setConnectTimeout((int) this.a.l);
        this.h.setReadTimeout((int) this.a.l);
        this.h.setRequestMethod(this.a.a());
        Map map = this.a.m;
        if (!map.containsKey("Connection")) {
            map.put("Connection", new HashSet(Collections.singletonList("Keep-Alive")));
        }
        Set set = (Set) map.get("Range");
        Set set2 = (Set) map.get("Accept-Encoding");
        if (k.a(set) && k.a(set2)) {
            this.c = true;
            map.put("Accept-Encoding", new HashSet(Collections.singletonList("gzip")));
        }
        if (!map.containsKey("Host")) {
            String str = null;
            try {
                b bVar = this.d;
                String host = this.h.getURL().getHost();
                str = TextUtils.isEmpty(host) ? kf.b.ANONYMOUS_REGION_ID : bVar.a.get(host);
            } catch (Exception unused) {
            }
            if (!TextUtils.isEmpty(str)) {
                map.put("Host", new HashSet(Collections.singletonList(str)));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            Set<String> set3 = (Set) entry.getValue();
            if (!TextUtils.isEmpty(str2) && !k.a(set3)) {
                for (String str3 : set3) {
                    if (!TextUtils.isEmpty(str3)) {
                        this.h.addRequestProperty(str2, str3);
                    }
                }
            }
        }
        byte[] bArrC = this.a.c();
        if (bArrC != null && bArrC.length > 0) {
            f fVarB = this.a.b();
            if (fVarB != null) {
                this.h.setRequestProperty("Content-Type", fVarB.toString());
            }
            this.h.setDoOutput(true);
            this.h.setRequestProperty("Content-Length", Long.toString(this.a.e()));
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.h.getOutputStream());
            bufferedOutputStream.write(bArrC);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        }
        return this.h;
    }

    @NonNull
    public final c a(@NonNull URL url) {
        c cVar = new c(this.a, this.b, url, this.d, this.e);
        cVar.g = this.g + 1;
        return cVar;
    }

    public final boolean b() {
        return this.f != null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f != null) {
            sb.append("originUrl=");
            sb.append(this.a.g());
            sb.append(", redirectURL=");
            sb.append(this.f);
            sb.append(", redirectCount=");
            sb.append(this.g);
        } else {
            sb.append("requestUrl=");
            sb.append(this.a.g());
        }
        return sb.toString();
    }
}
