package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.internal.a0;
import com.facebook.internal.g0;
import com.facebook.internal.j0;
import com.facebook.internal.k0;
import fi.b0;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import jh.n;
import o1.d0;
import o1.f0;
import o1.t;
import o1.u;
import o1.v;
import o1.w;
import o1.x;
import o1.y;
import o1.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: GraphRequest.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class GraphRequest {
    public static final c n = new c(null);
    public static final String o = GraphRequest.class.getSimpleName();
    public static final String p;
    public static String q;
    public static final Pattern r;
    public static volatile String s;
    public AccessToken a;
    public String b;
    public JSONObject c;
    public String d;
    public String e;
    public boolean f;
    public Bundle g;
    public Object h;
    public String i;
    public b j;
    public HttpMethod k;
    public boolean l;
    public String m;

    /* JADX INFO: compiled from: GraphRequest.kt */
    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {
        public final String a;
        public final RESOURCE b;
        public static final b c = new b(null);
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = new a();

        /* JADX INFO: compiled from: GraphRequest.kt */
        public static final class a implements Parcelable.Creator<ParcelableResourceWithMimeType<?>> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public ParcelableResourceWithMimeType<?> createFromParcel(Parcel parcel) {
                p.g(parcel, "source");
                return new ParcelableResourceWithMimeType<>(parcel, (i) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public ParcelableResourceWithMimeType<?>[] newArray(int i) {
                return new ParcelableResourceWithMimeType[i];
            }
        }

        /* JADX INFO: compiled from: GraphRequest.kt */
        public static final class b {
            public b() {
            }

            public /* synthetic */ b(i iVar) {
                this();
            }
        }

        public /* synthetic */ ParcelableResourceWithMimeType(Parcel parcel, i iVar) {
            this(parcel);
        }

        public ParcelableResourceWithMimeType(RESOURCE resource, String str) {
            this.a = str;
            this.b = resource;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        public final String a() {
            return this.a;
        }

        public final RESOURCE b() {
            return this.b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            p.g(parcel, "out");
            parcel.writeString(this.a);
            parcel.writeParcelable(this.b, i);
        }

        public ParcelableResourceWithMimeType(Parcel parcel) {
            this.a = parcel.readString();
            this.b = (RESOURCE) parcel.readParcelable(t.l().getClassLoader());
        }
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public static final class a {
        public final GraphRequest a;
        public final Object b;

        public a(GraphRequest graphRequest, Object obj) {
            p.g(graphRequest, "request");
            this.a = graphRequest;
            this.b = obj;
        }

        public final GraphRequest a() {
            return this.a;
        }

        public final Object b() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public interface b {
        void a(z zVar);
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(i iVar) {
            this();
        }

        public static final void H(ArrayList arrayList, y yVar) {
            p.g(arrayList, "$callbacks");
            p.g(yVar, "$requests");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                b bVar = (b) pair.first;
                Object obj = pair.second;
                p.f(obj, "pair.second");
                bVar.a((z) obj);
            }
            Iterator it2 = yVar.p().iterator();
            while (it2.hasNext()) {
                ((y.a) it2.next()).a(yVar);
            }
        }

        public static final void z(d dVar, z zVar) {
            p.g(zVar, "response");
            if (dVar == null) {
                return;
            }
            dVar.a(zVar.c(), zVar);
        }

        public final GraphRequest A(AccessToken accessToken, String str, JSONObject jSONObject, b bVar) {
            GraphRequest graphRequest = new GraphRequest(accessToken, str, null, HttpMethod.POST, bVar, null, 32, null);
            graphRequest.E(jSONObject);
            return graphRequest;
        }

        public final GraphRequest B(AccessToken accessToken, String str, Bundle bundle, b bVar) {
            return new GraphRequest(accessToken, str, bundle, HttpMethod.POST, bVar, null, 32, null);
        }

        public final String C(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (!(obj instanceof Date)) {
                throw new IllegalArgumentException("Unsupported parameter type.");
            }
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
            p.f(str, "iso8601DateFormat.format(value)");
            return str;
        }

        public final void F(y yVar, a0 a0Var, int i, URL url, OutputStream outputStream, boolean z) throws JSONException, IOException {
            g gVar = new g(outputStream, a0Var, z);
            if (i != 1) {
                String strP = p(yVar);
                if (strP.length() == 0) {
                    throw new FacebookException("App ID was not specified at the request or Settings.");
                }
                gVar.a("batch_app_id", strP);
                HashMap map = new HashMap();
                K(gVar, yVar, map);
                if (a0Var != null) {
                    a0Var.b("  Attachments:\n");
                }
                I(map, gVar);
                return;
            }
            GraphRequest graphRequestM = yVar.m(0);
            HashMap map2 = new HashMap();
            for (String str : graphRequestM.u().keySet()) {
                Object obj = graphRequestM.u().get(str);
                if (v(obj)) {
                    p.f(str, "key");
                    map2.put(str, new a(graphRequestM, obj));
                }
            }
            if (a0Var != null) {
                a0Var.b("  Parameters:\n");
            }
            J(graphRequestM.u(), gVar, graphRequestM);
            if (a0Var != null) {
                a0Var.b("  Attachments:\n");
            }
            I(map2, gVar);
            JSONObject jSONObjectQ = graphRequestM.q();
            if (jSONObjectQ != null) {
                String path = url.getPath();
                p.f(path, "url.path");
                D(jSONObjectQ, path, gVar);
            }
        }

        public final void G(y yVar, List<z> list) {
            p.g(yVar, "requests");
            p.g(list, "responses");
            int size = yVar.size();
            ArrayList arrayList = new ArrayList();
            if (size > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    GraphRequest graphRequestM = yVar.m(i);
                    if (graphRequestM.o() != null) {
                        arrayList.add(new Pair(graphRequestM.o(), list.get(i)));
                    }
                    if (i2 >= size) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            if (arrayList.size() > 0) {
                v vVar = new v(arrayList, yVar);
                Handler handlerO = yVar.o();
                if ((handlerO == null ? null : Boolean.valueOf(handlerO.post(vVar))) == null) {
                    vVar.run();
                }
            }
        }

        public final void K(g gVar, Collection<GraphRequest> collection, Map<String, a> map) throws JSONException, IOException {
            JSONArray jSONArray = new JSONArray();
            Iterator<GraphRequest> it = collection.iterator();
            while (it.hasNext()) {
                it.next().B(jSONArray, map);
            }
            gVar.l("batch", jSONArray, collection);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00f2 */
        public final void L(y yVar, HttpURLConnection httpURLConnection) throws Throwable {
            Throwable th;
            OutputStream gZIPOutputStream;
            p.g(yVar, "requests");
            p.g(httpURLConnection, "connection");
            a0 a0Var = new a0(LoggingBehavior.REQUESTS, "Request");
            int size = yVar.size();
            boolean zT = t(yVar);
            OutputStream outputStream = null;
            HttpMethod httpMethodT = size == 1 ? yVar.m(0).t() : null;
            if (httpMethodT == null) {
                httpMethodT = HttpMethod.POST;
            }
            httpURLConnection.setRequestMethod(httpMethodT.name());
            M(httpURLConnection, zT);
            URL url = httpURLConnection.getURL();
            a0Var.b("Request:\n");
            a0Var.d("Id", yVar.q());
            p.f(url, "url");
            a0Var.d("URL", url);
            Object requestMethod = httpURLConnection.getRequestMethod();
            p.f(requestMethod, "connection.requestMethod");
            a0Var.d("Method", requestMethod);
            Object requestProperty = httpURLConnection.getRequestProperty("User-Agent");
            p.f(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
            a0Var.d("User-Agent", requestProperty);
            Object requestProperty2 = httpURLConnection.getRequestProperty("Content-Type");
            p.f(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
            a0Var.d("Content-Type", requestProperty2);
            httpURLConnection.setConnectTimeout(yVar.t());
            httpURLConnection.setReadTimeout(yVar.t());
            if (!(httpMethodT == HttpMethod.POST)) {
                a0Var.e();
                return;
            }
            httpURLConnection.setDoOutput(true);
            try {
                OutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                if (zT) {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(bufferedOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = bufferedOutputStream;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        throw th;
                    }
                } else {
                    gZIPOutputStream = bufferedOutputStream;
                }
                try {
                    if (s(yVar)) {
                        d0 d0Var = new d0(yVar.o());
                        F(yVar, null, size, url, d0Var, zT);
                        gZIPOutputStream = new f0(gZIPOutputStream, yVar, d0Var.k(), d0Var.h());
                    }
                    F(yVar, a0Var, size, url, gZIPOutputStream, zT);
                    gZIPOutputStream.close();
                    a0Var.e();
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = gZIPOutputStream;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        public final void M(HttpURLConnection httpURLConnection, boolean z) {
            if (!z) {
                httpURLConnection.setRequestProperty("Content-Type", q());
            } else {
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        public final HttpURLConnection N(y yVar) throws Throwable {
            p.g(yVar, "requests");
            O(yVar);
            try {
                HttpURLConnection httpURLConnectionG = null;
                try {
                    httpURLConnectionG = g(yVar.size() == 1 ? new URL(yVar.m(0).x()) : new URL(g0.h()));
                    L(yVar, httpURLConnectionG);
                    return httpURLConnectionG;
                } catch (IOException e) {
                    j0.q(httpURLConnectionG);
                    throw new FacebookException("could not construct request body", e);
                } catch (JSONException e2) {
                    j0.q(httpURLConnectionG);
                    throw new FacebookException("could not construct request body", e2);
                }
            } catch (MalformedURLException e3) {
                throw new FacebookException("could not construct URL for request", e3);
            }
        }

        public final void O(y yVar) {
            p.g(yVar, "requests");
            Iterator it = yVar.iterator();
            while (it.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it.next();
                if (HttpMethod.GET == graphRequest.t()) {
                    j0 j0Var = j0.a;
                    if (j0.X(graphRequest.u().getString("fields"))) {
                        a0.a aVar = a0.e;
                        LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
                        StringBuilder sb = new StringBuilder();
                        sb.append("GET requests for /");
                        String strR = graphRequest.r();
                        if (strR == null) {
                            strR = "";
                        }
                        sb.append(strR);
                        sb.append(" should contain an explicit \"fields\" parameter.");
                        aVar.a(loggingBehavior, 5, "Request", sb.toString());
                    }
                }
            }
        }

        public final z h(GraphRequest graphRequest) {
            p.g(graphRequest, "request");
            List<z> listK = k(graphRequest);
            if (listK.size() == 1) {
                return listK.get(0);
            }
            throw new FacebookException("invalid state: expected a single response");
        }

        public final List<z> i(Collection<GraphRequest> collection) {
            p.g(collection, "requests");
            return j(new y(collection));
        }

        public final List<z> j(y yVar) throws Throwable {
            Throwable th;
            Exception exc;
            HttpURLConnection httpURLConnectionN;
            List listO;
            p.g(yVar, "requests");
            k0.j(yVar, "requests");
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnectionN = N(yVar);
                exc = null;
            } catch (Exception e) {
                exc = e;
                httpURLConnectionN = null;
            } catch (Throwable th2) {
                th = th2;
                j0.q(httpURLConnection);
                throw th;
            }
            try {
                if (httpURLConnectionN != null) {
                    listO = o(httpURLConnectionN, yVar);
                } else {
                    List listA = z.i.a(yVar.r(), null, new FacebookException(exc));
                    G(yVar, listA);
                    listO = listA;
                }
                j0.q(httpURLConnectionN);
                return listO;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = httpURLConnectionN;
                j0.q(httpURLConnection);
                throw th;
            }
        }

        public final List<z> k(GraphRequest... graphRequestArr) {
            p.g(graphRequestArr, "requests");
            return i(n.X(graphRequestArr));
        }

        public final x l(Collection<GraphRequest> collection) {
            p.g(collection, "requests");
            return m(new y(collection));
        }

        public final x m(y yVar) {
            p.g(yVar, "requests");
            k0.j(yVar, "requests");
            x xVar = new x(yVar);
            xVar.executeOnExecutor(t.t(), new Void[0]);
            return xVar;
        }

        public final x n(GraphRequest... graphRequestArr) {
            p.g(graphRequestArr, "requests");
            return l(n.X(graphRequestArr));
        }

        public final List<z> o(HttpURLConnection httpURLConnection, y yVar) {
            p.g(httpURLConnection, "connection");
            p.g(yVar, "requests");
            List listF = z.i.f(httpURLConnection, yVar);
            j0.q(httpURLConnection);
            int size = yVar.size();
            if (size == listF.size()) {
                G(yVar, listF);
                o1.f.f.e().h();
                return listF;
            }
            wh.v vVar = wh.v.a;
            String str = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(listF.size()), Integer.valueOf(size)}, 2));
            p.f(str, "java.lang.String.format(locale, format, *args)");
            throw new FacebookException(str);
        }

        public final String q() {
            wh.v vVar = wh.v.a;
            String str = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{GraphRequest.p}, 1));
            p.f(str, "java.lang.String.format(format, *args)");
            return str;
        }

        public final boolean v(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
        }

        public final boolean w(Object obj) {
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        public final GraphRequest x(AccessToken accessToken, String str, b bVar) {
            return new GraphRequest(accessToken, str, null, null, bVar, null, 32, null);
        }

        public final GraphRequest y(AccessToken accessToken, d dVar) {
            return new GraphRequest(accessToken, "me", null, null, new w(dVar), null, 32, null);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0023 */
        public final void D(JSONObject jSONObject, String str, e eVar) {
            boolean z;
            boolean z2;
            if (u(str)) {
                int iI0 = b0.i0(str, ":", 0, false, 6, null);
                int iI1 = b0.i0(str, "?", 0, false, 6, null);
                if (iI0 > 3 && (iI1 == -1 || iI0 < iI1)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (z && fi.y.B(next, "image", true)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p.f(next, "key");
                p.f(objOpt, "value");
                E(next, objOpt, eVar, z2);
            }
        }

        public final void E(String str, Object obj, e eVar, boolean z) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                JSONObject jSONObject = (JSONObject) obj;
                if (z) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        wh.v vVar = wh.v.a;
                        String str2 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        p.f(str2, "java.lang.String.format(format, *args)");
                        Object objOpt = jSONObject.opt(next);
                        p.f(objOpt, "jsonObject.opt(propertyName)");
                        E(str2, objOpt, eVar, z);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    String strOptString = jSONObject.optString("id");
                    p.f(strOptString, "jsonObject.optString(\"id\")");
                    E(str, strOptString, eVar, z);
                    return;
                } else if (jSONObject.has("url")) {
                    String strOptString2 = jSONObject.optString("url");
                    p.f(strOptString2, "jsonObject.optString(\"url\")");
                    E(str, strOptString2, eVar, z);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String string = jSONObject.toString();
                        p.f(string, "jsonObject.toString()");
                        E(str, string, eVar, z);
                        return;
                    }
                    return;
                }
            }
            if (JSONArray.class.isAssignableFrom(cls)) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                if (length > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        wh.v vVar2 = wh.v.a;
                        String str3 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i)}, 2));
                        p.f(str3, "java.lang.String.format(locale, format, *args)");
                        Object objOpt2 = jSONArray.opt(i);
                        p.f(objOpt2, "jsonArray.opt(i)");
                        E(str3, objOpt2, eVar, z);
                        if (i2 < length) {
                            i = i2;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                if (!String.class.isAssignableFrom(cls) && !Number.class.isAssignableFrom(cls) && !Boolean.class.isAssignableFrom(cls)) {
                    if (Date.class.isAssignableFrom(cls)) {
                        String str4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                        p.f(str4, "iso8601DateFormat.format(date)");
                        eVar.a(str, str4);
                        return;
                    }
                    j0 j0Var = j0.a;
                    j0.e0(GraphRequest.o, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
                    return;
                }
                eVar.a(str, obj.toString());
            }
        }

        public final void I(Map<String, a> map, g gVar) throws IOException {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (GraphRequest.n.v(entry.getValue().b())) {
                    gVar.j(entry.getKey(), entry.getValue().b(), entry.getValue().a());
                }
            }
        }

        public final void J(Bundle bundle, g gVar, GraphRequest graphRequest) throws IOException {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (w(obj)) {
                    p.f(str, "key");
                    gVar.j(str, obj, graphRequest);
                }
            }
        }

        public final HttpURLConnection g(URL url) throws IOException {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (uRLConnectionOpenConnection != null) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setRequestProperty("User-Agent", r());
                httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
                httpURLConnection.setChunkedStreamingMode(0);
                return httpURLConnection;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }

        public final String p(y yVar) {
            String strN = yVar.n();
            boolean z = true;
            if (strN != null && (!yVar.isEmpty())) {
                return strN;
            }
            Iterator it = yVar.iterator();
            while (it.hasNext()) {
                AccessToken accessTokenM = ((GraphRequest) it.next()).m();
                if (accessTokenM != null) {
                    return accessTokenM.c();
                }
            }
            String str = GraphRequest.q;
            if (str != null) {
                if (str.length() <= 0) {
                    z = false;
                }
                if (z) {
                    return str;
                }
            }
            return t.m();
        }

        public final String r() {
            if (GraphRequest.s == null) {
                wh.v vVar = wh.v.a;
                String str = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "15.2.0"}, 2));
                p.f(str, "java.lang.String.format(format, *args)");
                GraphRequest.s = str;
                String strA = com.facebook.internal.x.a();
                if (!j0.X(strA)) {
                    String str2 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{GraphRequest.s, strA}, 2));
                    p.f(str2, "java.lang.String.format(locale, format, *args)");
                    GraphRequest.s = str2;
                }
            }
            return GraphRequest.s;
        }

        public final boolean s(y yVar) {
            Iterator it = yVar.p().iterator();
            while (it.hasNext()) {
                if (((y.a) it.next()) instanceof y.c) {
                    return true;
                }
            }
            Iterator it2 = yVar.iterator();
            while (it2.hasNext()) {
                if (((GraphRequest) it2.next()).o() instanceof f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean t(y yVar) {
            Iterator it = yVar.iterator();
            while (it.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it.next();
                Iterator<String> it2 = graphRequest.u().keySet().iterator();
                while (it2.hasNext()) {
                    if (v(graphRequest.u().get(it2.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final boolean u(String str) {
            Matcher matcher = GraphRequest.r.matcher(str);
            if (matcher.matches()) {
                str = matcher.group(1);
                p.f(str, "matcher.group(1)");
            }
            if (fi.y.O(str, "me/", false, 2, null) || fi.y.O(str, "/me/", false, 2, null)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public interface d {
        void a(JSONObject jSONObject, z zVar);
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public interface e {
        void a(String str, String str2);
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public interface f extends b {
        void b(long j, long j2);
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public static final class g implements e {
        public final OutputStream a;
        public final a0 b;
        public boolean c;
        public final boolean d;

        public g(OutputStream outputStream, a0 a0Var, boolean z) {
            p.g(outputStream, "outputStream");
            this.a = outputStream;
            this.b = a0Var;
            this.c = true;
            this.d = z;
        }

        @Override // com.facebook.GraphRequest.e
        public void a(String str, String str2) throws IOException {
            p.g(str, "key");
            p.g(str2, "value");
            f(str, null, null);
            i("%s", str2);
            k();
            a0 a0Var = this.b;
            if (a0Var == null) {
                return;
            }
            a0Var.d(p.p("    ", str), str2);
        }

        public final RuntimeException b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        public final void c(String str, Object... objArr) throws IOException {
            p.g(str, "format");
            p.g(objArr, "args");
            if (this.d) {
                OutputStream outputStream = this.a;
                wh.v vVar = wh.v.a;
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                p.f(str2, "java.lang.String.format(locale, format, *args)");
                String strEncode = URLEncoder.encode(str2, "UTF-8");
                p.f(strEncode, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
                byte[] bytes = strEncode.getBytes(fi.c.b);
                p.f(bytes, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.c) {
                OutputStream outputStream2 = this.a;
                Charset charset = fi.c.b;
                byte[] bytes2 = "--".getBytes(charset);
                p.f(bytes2, "(this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                OutputStream outputStream3 = this.a;
                String str3 = GraphRequest.p;
                if (str3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes3 = str3.getBytes(charset);
                p.f(bytes3, "(this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                OutputStream outputStream4 = this.a;
                byte[] bytes4 = "\r\n".getBytes(charset);
                p.f(bytes4, "(this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.c = false;
            }
            OutputStream outputStream5 = this.a;
            wh.v vVar2 = wh.v.a;
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length);
            String str4 = String.format(str, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            p.f(str4, "java.lang.String.format(format, *args)");
            Charset charset2 = fi.c.b;
            if (str4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes5 = str4.getBytes(charset2);
            p.f(bytes5, "(this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        public final void d(String str, Bitmap bitmap) throws IOException {
            p.g(str, "key");
            p.g(bitmap, "bitmap");
            f(str, str, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.a);
            i("", new Object[0]);
            k();
            a0 a0Var = this.b;
            if (a0Var == null) {
                return;
            }
            a0Var.d(p.p("    ", str), "<Image>");
        }

        public final void e(String str, byte[] bArr) throws IOException {
            p.g(str, "key");
            p.g(bArr, "bytes");
            f(str, str, "content/unknown");
            this.a.write(bArr);
            i("", new Object[0]);
            k();
            a0 a0Var = this.b;
            if (a0Var == null) {
                return;
            }
            String strP = p.p("    ", str);
            wh.v vVar = wh.v.a;
            String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1));
            p.f(str2, "java.lang.String.format(locale, format, *args)");
            a0Var.d(strP, str2);
        }

        public final void f(String str, String str2, String str3) throws IOException {
            if (!this.d) {
                c("Content-Disposition: form-data; name=\"%s\"", str);
                if (str2 != null) {
                    c("; filename=\"%s\"", str2);
                }
                i("", new Object[0]);
                if (str3 != null) {
                    i("%s: %s", "Content-Type", str3);
                }
                i("", new Object[0]);
                return;
            }
            OutputStream outputStream = this.a;
            wh.v vVar = wh.v.a;
            String str4 = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1));
            p.f(str4, "java.lang.String.format(format, *args)");
            Charset charset = fi.c.b;
            if (str4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str4.getBytes(charset);
            p.f(bytes, "(this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        public final void g(String str, Uri uri, String str2) throws IOException {
            int iP;
            p.g(str, "key");
            p.g(uri, "contentUri");
            if (str2 == null) {
                str2 = "content/unknown";
            }
            f(str, str, str2);
            if (this.a instanceof d0) {
                ((d0) this.a).f(j0.x(uri));
                iP = 0;
            } else {
                InputStream inputStreamOpenInputStream = t.l().getContentResolver().openInputStream(uri);
                j0 j0Var = j0.a;
                iP = j0.p(inputStreamOpenInputStream, this.a) + 0;
            }
            i("", new Object[0]);
            k();
            a0 a0Var = this.b;
            if (a0Var == null) {
                return;
            }
            String strP = p.p("    ", str);
            wh.v vVar = wh.v.a;
            String str3 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iP)}, 1));
            p.f(str3, "java.lang.String.format(locale, format, *args)");
            a0Var.d(strP, str3);
        }

        public final void h(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws IOException {
            int iP;
            p.g(str, "key");
            p.g(parcelFileDescriptor, "descriptor");
            if (str2 == null) {
                str2 = "content/unknown";
            }
            f(str, str, str2);
            OutputStream outputStream = this.a;
            if (outputStream instanceof d0) {
                ((d0) outputStream).f(parcelFileDescriptor.getStatSize());
                iP = 0;
            } else {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
                j0 j0Var = j0.a;
                iP = j0.p(autoCloseInputStream, this.a) + 0;
            }
            i("", new Object[0]);
            k();
            a0 a0Var = this.b;
            if (a0Var == null) {
                return;
            }
            String strP = p.p("    ", str);
            wh.v vVar = wh.v.a;
            String str3 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iP)}, 1));
            p.f(str3, "java.lang.String.format(locale, format, *args)");
            a0Var.d(strP, str3);
        }

        public final void i(String str, Object... objArr) throws IOException {
            p.g(str, "format");
            p.g(objArr, "args");
            c(str, Arrays.copyOf(objArr, objArr.length));
            if (this.d) {
                return;
            }
            c("\r\n", new Object[0]);
        }

        public final void j(String str, Object obj, GraphRequest graphRequest) throws IOException {
            p.g(str, "key");
            Closeable closeable = this.a;
            if (closeable instanceof o1.g0) {
                ((o1.g0) closeable).a(graphRequest);
            }
            c cVar = GraphRequest.n;
            if (cVar.w(obj)) {
                a(str, cVar.C(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                d(str, (Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                e(str, (byte[]) obj);
                return;
            }
            if (obj instanceof Uri) {
                g(str, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                h(str, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof ParcelableResourceWithMimeType)) {
                throw b();
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) obj;
            Parcelable parcelableB = parcelableResourceWithMimeType.b();
            String strA = parcelableResourceWithMimeType.a();
            if (parcelableB instanceof ParcelFileDescriptor) {
                h(str, (ParcelFileDescriptor) parcelableB, strA);
            } else {
                if (!(parcelableB instanceof Uri)) {
                    throw b();
                }
                g(str, (Uri) parcelableB, strA);
            }
        }

        public final void k() throws IOException {
            if (!this.d) {
                i("--%s", GraphRequest.p);
                return;
            }
            OutputStream outputStream = this.a;
            byte[] bytes = "&".getBytes(fi.c.b);
            p.f(bytes, "(this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        public final void l(String str, JSONArray jSONArray, Collection<GraphRequest> collection) throws JSONException, IOException {
            p.g(str, "key");
            p.g(jSONArray, "requestJsonArray");
            p.g(collection, "requests");
            Closeable closeable = this.a;
            if (!(closeable instanceof o1.g0)) {
                String string = jSONArray.toString();
                p.f(string, "requestJsonArray.toString()");
                a(str, string);
                return;
            }
            o1.g0 g0Var = (o1.g0) closeable;
            f(str, null, null);
            c("[", new Object[0]);
            int i = 0;
            for (GraphRequest graphRequest : collection) {
                int i2 = i + 1;
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                g0Var.a(graphRequest);
                if (i > 0) {
                    c(",%s", jSONObject.toString());
                } else {
                    c("%s", jSONObject.toString());
                }
                i = i2;
            }
            c("]", new Object[0]);
            a0 a0Var = this.b;
            if (a0Var == null) {
                return;
            }
            String strP = p.p("    ", str);
            String string2 = jSONArray.toString();
            p.f(string2, "requestJsonArray.toString()");
            a0Var.d(strP, string2);
        }
    }

    /* JADX INFO: compiled from: GraphRequest.kt */
    public static final class h implements e {
        public final /* synthetic */ ArrayList<String> a;

        public h(ArrayList<String> arrayList) {
            this.a = arrayList;
        }

        @Override // com.facebook.GraphRequest.e
        public void a(String str, String str2) throws IOException {
            p.g(str, "key");
            p.g(str2, "value");
            ArrayList<String> arrayList = this.a;
            wh.v vVar = wh.v.a;
            String str3 = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, "UTF-8")}, 2));
            p.f(str3, "java.lang.String.format(locale, format, *args)");
            arrayList.add(str3);
        }
    }

    public GraphRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    public /* synthetic */ GraphRequest(AccessToken accessToken, String str, Bundle bundle, HttpMethod httpMethod, b bVar, String str2, int i, i iVar) {
        this((i & 1) != 0 ? null : accessToken, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : bundle, (i & 8) != 0 ? null : httpMethod, (i & 16) != 0 ? null : bVar, (i & 32) != 0 ? null : str2);
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        p.f(charArray, "(this as java.lang.String).toCharArray()");
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        if (iNextInt > 0) {
            int i = 0;
            do {
                i++;
                sb.append(charArray[secureRandom.nextInt(charArray.length)]);
            } while (i < iNextInt);
        }
        String string = sb.toString();
        p.f(string, "buffer.toString()");
        p = string;
        r = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, HttpMethod httpMethod, b bVar, String str2) {
        this.f = true;
        this.a = accessToken;
        this.b = str;
        this.i = str2;
        C(bVar);
        F(httpMethod);
        if (bundle != null) {
            this.g = new Bundle(bundle);
        } else {
            this.g = new Bundle();
        }
        if (this.i == null) {
            this.i = t.w();
        }
    }

    public static final void b(b bVar, z zVar) {
        p.g(zVar, "response");
        JSONObject jSONObjectC = zVar.c();
        JSONObject jSONObjectOptJSONObject = jSONObjectC == null ? null : jSONObjectC.optJSONObject("__debug__");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONArray("messages");
        if (jSONArrayOptJSONArray != null) {
            int i = 0;
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString(PglCryptUtils.KEY_MESSAGE);
                    String strOptString2 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("type");
                    String strOptString3 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("link");
                    if (strOptString != null && strOptString2 != null) {
                        LoggingBehavior loggingBehavior = LoggingBehavior.GRAPH_API_DEBUG_INFO;
                        if (p.b(strOptString2, "warning")) {
                            loggingBehavior = LoggingBehavior.GRAPH_API_DEBUG_WARNING;
                        }
                        if (!j0.X(strOptString3)) {
                            strOptString = ((Object) strOptString) + " Link: " + ((Object) strOptString3);
                        }
                        a0.a aVar = a0.e;
                        String str = o;
                        p.f(str, "TAG");
                        aVar.b(loggingBehavior, str, strOptString);
                    }
                    if (i2 >= length) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
        }
        if (bVar == null) {
            return;
        }
        bVar.a(zVar);
    }

    public final void B(JSONArray jSONArray, Map<String, a> map) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        String str = this.d;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put("omit_response_on_success", this.f);
        }
        String str2 = this.e;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String strV = v();
        jSONObject.put("relative_url", strV);
        jSONObject.put("method", this.k);
        AccessToken accessToken = this.a;
        if (accessToken != null) {
            a0.e.d(accessToken.l());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.g.keySet().iterator();
        while (it.hasNext()) {
            Object obj = this.g.get(it.next());
            if (n.v(obj)) {
                wh.v vVar = wh.v.a;
                String str3 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map.size())}, 2));
                p.f(str3, "java.lang.String.format(locale, format, *args)");
                arrayList.add(str3);
                map.put(str3, new a(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(",", arrayList));
        }
        JSONObject jSONObject2 = this.c;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            n.D(jSONObject2, strV, new h(arrayList2));
            jSONObject.put("body", TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    public final void C(b bVar) {
        t tVar = t.a;
        if (t.H(LoggingBehavior.GRAPH_API_DEBUG_INFO) || t.H(LoggingBehavior.GRAPH_API_DEBUG_WARNING)) {
            this.j = new u(bVar);
        } else {
            this.j = bVar;
        }
    }

    public final void D(boolean z) {
        this.l = z;
    }

    public final void E(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public final void F(HttpMethod httpMethod) {
        if (this.m != null && httpMethod != HttpMethod.GET) {
            throw new FacebookException("Can't change HTTP method on request with overridden URL.");
        }
        if (httpMethod == null) {
            httpMethod = HttpMethod.GET;
        }
        this.k = httpMethod;
    }

    public final void G(Bundle bundle) {
        p.g(bundle, "<set-?>");
        this.g = bundle;
    }

    public final void H(Object obj) {
        this.h = obj;
    }

    public final void i() {
        Bundle bundle = this.g;
        if (I()) {
            bundle.putString("access_token", p());
        } else {
            String strN = n();
            if (strN != null) {
                bundle.putString("access_token", strN);
            }
        }
        if (!bundle.containsKey("access_token")) {
            j0 j0Var = j0.a;
            if (j0.X(t.r())) {
                Log.w(o, "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
            }
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        t tVar = t.a;
        if (t.H(LoggingBehavior.GRAPH_API_DEBUG_INFO)) {
            bundle.putString("debug", "info");
        } else if (t.H(LoggingBehavior.GRAPH_API_DEBUG_WARNING)) {
            bundle.putString("debug", "warning");
        }
    }

    public final String j(String str, boolean z) {
        if (!z && this.k == HttpMethod.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.g.keySet()) {
            Object obj = this.g.get(str2);
            if (obj == null) {
                obj = "";
            }
            c cVar = n;
            if (cVar.w(obj)) {
                builderBuildUpon.appendQueryParameter(str2, cVar.C(obj).toString());
            } else if (this.k != HttpMethod.GET) {
                wh.v vVar = wh.v.a;
                String str3 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                p.f(str3, "java.lang.String.format(locale, format, *args)");
                throw new IllegalArgumentException(str3);
            }
        }
        String string = builderBuildUpon.toString();
        p.f(string, "uriBuilder.toString()");
        return string;
    }

    public final z k() {
        return n.h(this);
    }

    public final x l() {
        return n.n(this);
    }

    public final AccessToken m() {
        return this.a;
    }

    public final String n() {
        AccessToken accessToken = this.a;
        if (accessToken != null) {
            if (!this.g.containsKey("access_token")) {
                String strL = accessToken.l();
                a0.e.d(strL);
                return strL;
            }
        } else if (!this.g.containsKey("access_token")) {
            return p();
        }
        return this.g.getString("access_token");
    }

    public final b o() {
        return this.j;
    }

    public final JSONObject q() {
        return this.c;
    }

    public final String r() {
        return this.b;
    }

    public final String s() {
        if (r.matcher(this.b).matches()) {
            return this.b;
        }
        wh.v vVar = wh.v.a;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{this.i, this.b}, 2));
        p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final HttpMethod t() {
        return this.k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{Request: ");
        sb.append(" accessToken: ");
        Object obj = this.a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.b);
        sb.append(", graphObject: ");
        sb.append(this.c);
        sb.append(", httpMethod: ");
        sb.append(this.k);
        sb.append(", parameters: ");
        sb.append(this.g);
        sb.append("}");
        String string = sb.toString();
        p.f(string, "StringBuilder()\n        .append(\"{Request: \")\n        .append(\" accessToken: \")\n        .append(if (accessToken == null) \"null\" else accessToken)\n        .append(\", graphPath: \")\n        .append(graphPath)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", httpMethod: \")\n        .append(httpMethod)\n        .append(\", parameters: \")\n        .append(parameters)\n        .append(\"}\")\n        .toString()");
        return string;
    }

    public final Bundle u() {
        return this.g;
    }

    public final String v() {
        if (this.m != null) {
            throw new FacebookException("Can't override URL for a batch request");
        }
        String strY = y(g0.h());
        i();
        Uri uri = Uri.parse(j(strY, true));
        wh.v vVar = wh.v.a;
        String str = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
        p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final Object w() {
        return this.h;
    }

    public final String x() {
        String strI;
        String str = this.m;
        if (str != null) {
            return String.valueOf(str);
        }
        String str2 = this.b;
        if (this.k == HttpMethod.POST && str2 != null && fi.y.A(str2, "/videos", false, 2, null)) {
            strI = g0.j();
        } else {
            g0 g0Var = g0.a;
            strI = g0.i(t.x());
        }
        String strY = y(strI);
        i();
        return j(strY, false);
    }

    public final boolean z() {
        if (this.b == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("^/?");
        sb.append(t.m());
        sb.append("/?.*");
        return this.l || Pattern.matches(sb.toString(), this.b) || Pattern.matches("^/?app/?.*", this.b);
    }

    public final boolean A() {
        if (!p.b(t.x(), "instagram.com")) {
            return true;
        }
        return !z();
    }

    public final boolean I() {
        boolean zU;
        boolean z;
        String strN = n();
        if (strN == null) {
            zU = false;
        } else {
            zU = b0.U(strN, "|", false, 2, null);
        }
        if (strN != null && fi.y.O(strN, "IG", false, 2, null) && !zU) {
            z = true;
        } else {
            z = false;
        }
        if (z && z()) {
            return true;
        }
        if (A() || zU) {
            return false;
        }
        return true;
    }

    public final String p() {
        boolean z;
        String strM = t.m();
        String strR = t.r();
        boolean z2 = true;
        if (strM.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (strR.length() <= 0) {
                z2 = false;
            }
            if (z2) {
                return strM + '|' + strR;
            }
        }
        j0 j0Var = j0.a;
        j0.e0(o, "Warning: Request without access token missing application ID or client token.");
        return null;
    }

    public final String y(String str) {
        if (!A()) {
            str = g0.f();
        }
        wh.v vVar = wh.v.a;
        String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, s()}, 2));
        p.f(str2, "java.lang.String.format(format, *args)");
        return str2;
    }
}
