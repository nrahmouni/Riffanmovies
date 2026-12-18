package xj;

import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import me.goldze.mvvmhabit.http.interceptor.logging.Level;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: LoggingInterceptor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c implements Interceptor {
    public boolean a;
    public b b;

    /* JADX INFO: compiled from: LoggingInterceptor.java */
    public static class b {
        public static String h = "LoggingI";
        public boolean a;
        public String c;
        public String d;
        public xj.b g;
        public int b = 4;
        public Level e = Level.BASIC;
        public Headers.Builder f = new Headers.Builder();

        public b b(String str, String str2) {
            this.f.set(str, str2);
            return this;
        }

        public c c() {
            return new c(this);
        }

        public Headers d() {
            return this.f.build();
        }

        public Level e() {
            return this.e;
        }

        public xj.b f() {
            return this.g;
        }

        public String g(boolean z) {
            if (z) {
                return TextUtils.isEmpty(this.c) ? h : this.c;
            }
            return TextUtils.isEmpty(this.d) ? h : this.d;
        }

        public int getType() {
            return this.b;
        }

        public b h(int i) {
            this.b = i;
            return this;
        }

        public b i(boolean z) {
            this.a = z;
            return this;
        }

        public b j(String str) {
            this.c = str;
            return this;
        }

        public b k(String str) {
            this.d = str;
            return this;
        }

        public b l(Level level) {
            this.e = level;
            return this;
        }
    }

    public c(b bVar) {
        this.b = bVar;
        this.a = bVar.a;
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        if (this.a) {
            this.b.l(Level.BASIC);
        } else {
            this.b.l(Level.NONE);
        }
        Request request = chain.request();
        if (this.b.d().size() > 0) {
            Headers headers = request.headers();
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.headers(this.b.d());
            for (String str : headers.names()) {
                builderNewBuilder.addHeader(str, headers.get(str));
            }
            request = builderNewBuilder.build();
        }
        MediaType mediaTypeContentType = request.body() != null ? request.body().contentType() : null;
        String strSubtype = mediaTypeContentType != null ? mediaTypeContentType.subtype() : null;
        if (strSubtype == null || !(strSubtype.contains("json") || strSubtype.contains("xml") || strSubtype.contains("plain") || strSubtype.contains("html"))) {
            if (this.a) {
                d.h(this.b, request);
            }
        } else if (this.a) {
            d.j(this.b, request);
        }
        long jNanoTime = System.nanoTime();
        Response responseProceed = chain.proceed(request);
        List listEncodedPathSegments = responseProceed.request().url().encodedPathSegments();
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
        String string = responseProceed.headers().toString();
        int iCode = responseProceed.code();
        boolean zIsSuccessful = responseProceed.isSuccessful();
        ResponseBody responseBodyBody = responseProceed.body();
        MediaType mediaTypeContentType2 = responseBodyBody.contentType();
        String strSubtype2 = mediaTypeContentType2 != null ? mediaTypeContentType2.subtype() : null;
        if (strSubtype2 == null || !(strSubtype2.contains("json") || strSubtype2.contains("xml") || strSubtype2.contains("plain") || strSubtype2.contains("html"))) {
            if (this.a) {
                d.i(this.b, millis, zIsSuccessful, iCode, string, listEncodedPathSegments);
            }
            return responseProceed;
        }
        String strC = d.c(ak.a.a(responseBodyBody.string()));
        if (this.a) {
            d.k(this.b, millis, zIsSuccessful, iCode, string, strC, listEncodedPathSegments);
        }
        return responseProceed.newBuilder().body(ResponseBody.create(mediaTypeContentType2, strC)).build();
    }
}
