package com.facebook.appevents.cloudbridge;

import ci.g;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.internal.a0;
import com.facebook.internal.j0;
import fi.b0;
import ih.i;
import ih.s;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jh.k0;
import jh.p0;
import kotlin.UninitializedPropertyAccessException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q1.c;
import th.b;
import wh.p;
import wh.w;

/* JADX INFO: compiled from: AppEventsConversionsAPITransformerWebRequests.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AppEventsConversionsAPITransformerWebRequests {
    public static final AppEventsConversionsAPITransformerWebRequests a = new AppEventsConversionsAPITransformerWebRequests();
    public static final HashSet<Integer> b = p0.c(new Integer[]{200, 202});
    public static final HashSet<Integer> c = p0.c(new Integer[]{503, 504, 429});
    public static a d;
    public static List<Map<String, Object>> e;
    public static int f;

    /* JADX INFO: compiled from: AppEventsConversionsAPITransformerWebRequests.kt */
    public static final class a {
        public final String a;
        public final String b;
        public final String c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p.b(this.a, aVar.a) && p.b(this.b, aVar.b) && p.b(this.c, aVar.c);
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.a + ", cloudBridgeURL=" + this.b + ", accessKey=" + this.c + ')';
        }

        public a(String str, String str2, String str3) {
            p.g(str, "datasetID");
            p.g(str2, "cloudBridgeURL");
            p.g(str3, "accessKey");
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public final String a() {
            return this.c;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.a;
        }
    }

    public static final void d(String str, String str2, String str3) {
        p.g(str, "datasetID");
        p.g(str2, "url");
        p.g(str3, "accessKey");
        a0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", new Object[]{str, str2, str3});
        AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = a;
        appEventsConversionsAPITransformerWebRequests.i(new a(str, str2, str3));
        appEventsConversionsAPITransformerWebRequests.j(new ArrayList());
    }

    public static final void l(GraphRequest graphRequest) {
        p.g(graphRequest, "request");
        j0 j0Var = j0.a;
        j0.w0(new c(graphRequest));
    }

    public static final void m(GraphRequest graphRequest) throws JSONException {
        p.g(graphRequest, "$request");
        String strR = graphRequest.r();
        List listK0 = strR == null ? null : b0.K0(strR, new String[]{"/"}, false, 0, 6, null);
        if (listK0 == null || listK0.size() != 2) {
            a0.e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", new Object[]{graphRequest});
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = a;
            String str = appEventsConversionsAPITransformerWebRequests.e().b() + "/capi/" + appEventsConversionsAPITransformerWebRequests.e().c() + "/events";
            List<Map<String, Object>> listK = appEventsConversionsAPITransformerWebRequests.k(graphRequest);
            if (listK == null) {
                return;
            }
            appEventsConversionsAPITransformerWebRequests.c(listK);
            int iMin = Math.min(appEventsConversionsAPITransformerWebRequests.f().size(), 10);
            final List listU0 = jh.b0.u0(appEventsConversionsAPITransformerWebRequests.f(), new g(0, iMin - 1));
            appEventsConversionsAPITransformerWebRequests.f().subList(0, iMin).clear();
            JSONArray jSONArray = new JSONArray((Collection) listU0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("data", jSONArray);
            linkedHashMap.put("accessKey", appEventsConversionsAPITransformerWebRequests.e().a());
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            a0.a aVar = a0.e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String string = jSONObject.toString(2);
            p.f(string, "jsonBodyStr.toString(2)");
            aVar.c(loggingBehavior, "CAPITransformerWebRequests", "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", new Object[]{str, graphRequest, string});
            appEventsConversionsAPITransformerWebRequests.h(str, "POST", jSONObject.toString(), k0.f(i.a("Content-Type", "application/json")), 60000, new vh.p<String, Integer, s>() { // from class: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (Integer) obj2);
                    return s.a;
                }

                public static final void b(Integer num, List list) {
                    p.g(list, "$processedEvents");
                    if (jh.b0.L(AppEventsConversionsAPITransformerWebRequests.b, num)) {
                        return;
                    }
                    AppEventsConversionsAPITransformerWebRequests.a.g(num, list, 5);
                }

                public final void invoke(String str2, Integer num) {
                    j0 j0Var = j0.a;
                    j0.w0(new a(num, listU0));
                }
            });
        } catch (UninitializedPropertyAccessException e2) {
            a0.e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", new Object[]{e2});
        }
    }

    public final void c(List<? extends Map<String, ? extends Object>> list) {
        if (list != null) {
            f().addAll(list);
        }
        int iMax = Math.max(0, f().size() - 1000);
        if (iMax > 0) {
            j(w.b(jh.b0.O(f(), iMax)));
        }
    }

    public final a e() {
        a aVar = d;
        if (aVar != null) {
            return aVar;
        }
        p.y("credentials");
        throw null;
    }

    public final List<Map<String, Object>> f() {
        List<Map<String, Object>> list = e;
        if (list != null) {
            return list;
        }
        p.y("transformedEvents");
        throw null;
    }

    public final void g(Integer num, List<? extends Map<String, ? extends Object>> list, int i) {
        p.g(list, "processedEvents");
        if (jh.b0.L(c, num)) {
            if (f >= i) {
                f().clear();
                f = 0;
            } else {
                f().addAll(0, list);
                f++;
            }
        }
    }

    public final void h(String str, String str2, String str3, Map<String, String> map, int i, vh.p<? super String, ? super Integer, s> pVar) {
        Set<String> setKeySet;
        p.g(str, "urlStr");
        p.g(str2, "requestMethod");
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            if (uRLConnectionOpenConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(str2);
            if (map != null && (setKeySet = map.keySet()) != null) {
                for (String str4 : setKeySet) {
                    httpURLConnection.setRequestProperty(str4, map.get(str4));
                }
            }
            httpURLConnection.setDoOutput(httpURLConnection.getRequestMethod().equals("POST") || httpURLConnection.getRequestMethod().equals("PUT"));
            httpURLConnection.setConnectTimeout(i);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
            bufferedWriter.write(str3);
            bufferedWriter.flush();
            bufferedWriter.close();
            bufferedOutputStream.close();
            StringBuilder sb = new StringBuilder();
            if (b.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                s sVar = s.a;
                b.a(bufferedReader, null);
            }
            String string = sb.toString();
            p.f(string, "connResponseSB.toString()");
            a0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", new Object[]{string, Integer.valueOf(httpURLConnection.getResponseCode())});
            if (pVar != null) {
                pVar.invoke(string, Integer.valueOf(httpURLConnection.getResponseCode()));
            }
        } catch (UnknownHostException e2) {
            a0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", new Object[]{e2.toString()});
            if (pVar != null) {
                pVar.invoke(null, 503);
            }
        } catch (IOException e3) {
            a0.e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", new Object[]{e3.toString()});
        }
    }

    public final void i(a aVar) {
        p.g(aVar, "<set-?>");
        d = aVar;
    }

    public final void j(List<Map<String, Object>> list) {
        p.g(list, "<set-?>");
        e = list;
    }

    public final List<Map<String, Object>> k(GraphRequest graphRequest) {
        JSONObject jSONObjectQ = graphRequest.q();
        if (jSONObjectQ != null) {
            Map mapZ = kotlin.collections.a.z(j0.n(jSONObjectQ));
            Object objW = graphRequest.w();
            if (objW != null) {
                mapZ.put("custom_events", objW);
                StringBuilder sb = new StringBuilder();
                for (String str : mapZ.keySet()) {
                    sb.append(str);
                    sb.append(" : ");
                    sb.append(mapZ.get(str));
                    sb.append(System.getProperty("line.separator"));
                }
                a0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", new Object[]{sb});
                return AppEventsConversionsAPITransformer.a.e(mapZ);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
        }
        return null;
    }
}
