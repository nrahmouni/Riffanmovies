package da;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: OkHttp3Util.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class x {
    public static int a = 120;
    public static OkHttpClient b;

    /* JADX INFO: compiled from: OkHttp3Util.java */
    public static class a implements Callback {
        public b a;

        public void onFailure(Call call, IOException iOException) {
            this.a.a(iOException);
        }

        public void onResponse(Call call, Response response) throws IOException {
            this.a.b(response);
        }

        public a(b bVar) {
            this.a = bVar;
        }
    }

    /* JADX INFO: compiled from: OkHttp3Util.java */
    public interface b {
        void a(IOException iOException);

        void b(Response response);
    }

    public static void a(String str, b bVar) {
        b.newCall(new Request.Builder().url(str).get().build()).enqueue(new a(bVar));
    }

    public static synchronized OkHttpClient b() {
        if (b == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            long j = a;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            b = builder.readTimeout(j, timeUnit).connectTimeout(a, timeUnit).writeTimeout(a, timeUnit).retryOnConnectionFailure(true).addNetworkInterceptor(new u()).build();
        }
        return b;
    }
}
