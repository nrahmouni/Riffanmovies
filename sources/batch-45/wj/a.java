package wj;

import java.io.IOException;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: BaseInterceptor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements Interceptor {
    public Map<String, String> a;

    public a(Map<String, String> map) {
        this.a = map;
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        Map<String, String> map = this.a;
        if (map != null && map.size() > 0) {
            for (String str : this.a.keySet()) {
                builderNewBuilder.addHeader(str, this.a.get(str)).build();
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
