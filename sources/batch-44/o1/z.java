package o1;

import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: GraphResponse.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class z {
    public static final a i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f20j = z.class.getCanonicalName();
    public final GraphRequest a;
    public final HttpURLConnection b;
    public final String c;
    public final JSONObject d;
    public final JSONArray e;
    public final FacebookRequestError f;
    public final JSONObject g;
    public final JSONArray h;

    /* JADX INFO: compiled from: GraphResponse.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final List<z> a(List<GraphRequest> list, HttpURLConnection httpURLConnection, FacebookException facebookException) {
            wh.p.g(list, "requests");
            ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new z((GraphRequest) it.next(), httpURLConnection, new FacebookRequestError(httpURLConnection, facebookException)));
            }
            return arrayList;
        }

        public final z b(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object obj, Object obj2) throws JSONException {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                FacebookRequestError facebookRequestErrorA = FacebookRequestError.o.a(jSONObject, obj2, httpURLConnection);
                if (facebookRequestErrorA != null) {
                    Log.e(z.f20j, facebookRequestErrorA.toString());
                    if (facebookRequestErrorA.b() == 190) {
                        com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
                        if (com.facebook.internal.j0.T(graphRequest.m())) {
                            if (facebookRequestErrorA.g() != 493) {
                                AccessToken.l.h(null);
                            } else {
                                AccessToken.c cVar = AccessToken.l;
                                AccessToken accessTokenE = cVar.e();
                                if (wh.p.b(accessTokenE != null ? Boolean.valueOf(accessTokenE.n()) : null, Boolean.FALSE)) {
                                    cVar.d();
                                }
                            }
                        }
                    }
                    return new z(graphRequest, httpURLConnection, facebookRequestErrorA);
                }
                Object objK = com.facebook.internal.j0.K(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (objK instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objK;
                    return new z(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (objK instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objK;
                    return new z(graphRequest, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                obj = JSONObject.NULL;
                wh.p.f(obj, "NULL");
            }
            if (obj == JSONObject.NULL) {
                return new z(graphRequest, httpURLConnection, obj.toString(), (JSONObject) null);
            }
            throw new FacebookException(wh.p.p("Got unexpected object type in response, class: ", obj.getClass().getSimpleName()));
        }

        public final List<z> d(InputStream inputStream, HttpURLConnection httpURLConnection, y yVar) throws JSONException, FacebookException, IOException {
            wh.p.g(yVar, "requests");
            String strN0 = com.facebook.internal.j0.n0(inputStream);
            com.facebook.internal.a0.e.c(LoggingBehavior.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", new Object[]{Integer.valueOf(strN0.length()), strN0});
            return e(strN0, httpURLConnection, yVar);
        }

        public final List<z> e(String str, HttpURLConnection httpURLConnection, y yVar) throws JSONException, FacebookException, IOException {
            wh.p.g(str, "responseString");
            wh.p.g(yVar, "requests");
            Object objNextValue = new JSONTokener(str).nextValue();
            wh.p.f(objNextValue, "resultObject");
            List<z> listC = c(httpURLConnection, yVar, objNextValue);
            com.facebook.internal.a0.e.c(LoggingBehavior.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", new Object[]{yVar.q(), Integer.valueOf(str.length()), listC});
            return listC;
        }

        public final List<z> f(HttpURLConnection httpURLConnection, y yVar) {
            List<z> listA;
            wh.p.g(httpURLConnection, "connection");
            wh.p.g(yVar, "requests");
            InputStream errorStream = null;
            try {
                try {
                    if (!t.E()) {
                        Log.e(z.f20j, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                    }
                    errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                    listA = d(errorStream, httpURLConnection, yVar);
                    com.facebook.internal.j0.j(errorStream);
                    return listA;
                } catch (FacebookException e) {
                    com.facebook.internal.a0.e.c(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", new Object[]{e});
                    listA = a(yVar, httpURLConnection, e);
                } catch (Exception e2) {
                    com.facebook.internal.a0.e.c(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", new Object[]{e2});
                    listA = a(yVar, httpURLConnection, new FacebookException(e2));
                }
            } catch (Throwable th) {
                com.facebook.internal.j0.j(null);
                throw th;
            }
        }

        public final List<z> c(HttpURLConnection httpURLConnection, List<GraphRequest> list, Object obj) throws JSONException, FacebookException {
            Object obj2;
            int responseCode;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            int i = 0;
            if (size == 1) {
                GraphRequest graphRequest = list.get(0);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("body", obj);
                    if (httpURLConnection == null) {
                        responseCode = 200;
                    } else {
                        responseCode = httpURLConnection.getResponseCode();
                    }
                    jSONObject.put("code", responseCode);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    obj2 = jSONArray;
                } catch (IOException e) {
                    arrayList.add(new z(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e)));
                    obj2 = obj;
                } catch (JSONException e2) {
                    arrayList.add(new z(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e2)));
                    obj2 = obj;
                }
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj2;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    if (length > 0) {
                        while (true) {
                            int i2 = i + 1;
                            GraphRequest graphRequest2 = list.get(i);
                            try {
                                Object obj3 = ((JSONArray) obj2).get(i);
                                wh.p.f(obj3, "obj");
                                arrayList.add(b(graphRequest2, httpURLConnection, obj3, obj));
                            } catch (FacebookException e3) {
                                arrayList.add(new z(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e3)));
                            } catch (JSONException e4) {
                                arrayList.add(new z(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e4)));
                            }
                            if (i2 >= length) {
                                break;
                            }
                            i = i2;
                        }
                    }
                    return arrayList;
                }
            }
            throw new FacebookException("Unexpected number of results");
        }
    }

    public z(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        wh.p.g(graphRequest, "request");
        this.a = graphRequest;
        this.b = httpURLConnection;
        this.c = str;
        this.d = jSONObject;
        this.e = jSONArray;
        this.f = facebookRequestError;
        this.g = jSONObject;
        this.h = jSONArray;
    }

    public final FacebookRequestError b() {
        return this.f;
    }

    public final JSONObject c() {
        return this.d;
    }

    public final JSONObject d() {
        return this.g;
    }

    public String toString() {
        String str;
        try {
            wh.v vVar = wh.v.a;
            Locale locale = Locale.US;
            Object[] objArr = new Object[1];
            HttpURLConnection httpURLConnection = this.b;
            objArr[0] = Integer.valueOf(httpURLConnection == null ? 200 : httpURLConnection.getResponseCode());
            str = String.format(locale, "%d", Arrays.copyOf(objArr, 1));
            wh.p.f(str, "java.lang.String.format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.d + ", error: " + this.f + "}";
        wh.p.f(str2, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(graphRequest, httpURLConnection, str, jSONObject, null, null);
        wh.p.g(graphRequest, "request");
        wh.p.g(str, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONArray jSONArray) {
        this(graphRequest, httpURLConnection, str, null, jSONArray, null);
        wh.p.g(graphRequest, "request");
        wh.p.g(str, "rawResponse");
        wh.p.g(jSONArray, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(GraphRequest graphRequest, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(graphRequest, httpURLConnection, null, null, null, facebookRequestError);
        wh.p.g(graphRequest, "request");
        wh.p.g(facebookRequestError, "error");
    }
}
