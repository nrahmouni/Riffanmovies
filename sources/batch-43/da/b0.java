package da;

import android.annotation.SuppressLint;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.http.interceptor.logging.Level;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: RetrofitClient.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static OkHttpClient f105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Retrofit f106e;
    public Cache a;
    public File b;
    public static String c = z8.b.b();
    public static String f = "";

    /* JADX INFO: compiled from: RetrofitClient.java */
    public class a implements Interceptor {
        public a() {
        }

        public Response intercept(Interceptor.Chain chain) throws IOException {
            String str = System.currentTimeMillis() + "";
            Request.Builder builderNewBuilder = chain.request().newBuilder();
            builderNewBuilder.addHeader("app_id", "moviees");
            builderNewBuilder.addHeader("package_name", "com.esmoviecine.movie_es");
            builderNewBuilder.addHeader(VastAttributes.VERSION, "30000");
            builderNewBuilder.addHeader("sys_platform", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
            builderNewBuilder.addHeader("mob_mfr", Build.MANUFACTURER.toLowerCase());
            builderNewBuilder.addHeader("mobmodel", Build.MODEL);
            builderNewBuilder.addHeader("sysrelease", Build.VERSION.RELEASE);
            builderNewBuilder.addHeader("device_id", f9.a.a(ak.r.a()));
            builderNewBuilder.addHeader("gaid", ak.k.h(ak.r.a()).g("key_gaid", ""));
            builderNewBuilder.addHeader("channel_code", e.f(BaseApplication.getInstance()));
            builderNewBuilder.addHeader("androidid", Settings.System.getString(ak.r.a().getContentResolver(), "android_id"));
            builderNewBuilder.addHeader("cur_time", str);
            builderNewBuilder.addHeader("token", l0.O());
            builderNewBuilder.addHeader("sign", e.x(e.y(str)).toUpperCase());
            builderNewBuilder.addHeader("is_vvv", ak.r.f() ? "1" : "0");
            builderNewBuilder.addHeader("is_language", ak.r.d());
            builderNewBuilder.addHeader("is_display", ak.r.b());
            builderNewBuilder.addHeader("app_language", l0.l());
            if (e.f(BaseApplication.getInstance()).equals("freecineph_6001")) {
                builderNewBuilder.addHeader("en_al", "0");
            } else {
                builderNewBuilder.addHeader("en_al", l0.J() + "");
            }
            Response responseProceed = chain.proceed(builderNewBuilder.build());
            if (responseProceed.code() == 401) {
                f9.b.a("登录失效");
            }
            return responseProceed;
        }
    }

    /* JADX INFO: compiled from: RetrofitClient.java */
    public static class b {
        public static b0 a = new b0(null);
    }

    /* JADX INFO: compiled from: RetrofitClient.java */
    public static class c implements HostnameVerifier {
        public c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: compiled from: RetrofitClient.java */
    public static class d implements X509TrustManager {
        public d() {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public /* synthetic */ b0(a aVar) {
        this();
    }

    @SuppressLint({"TrulyRandom"})
    public static SSLSocketFactory b() {
        a aVar = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new d(aVar)}, new SecureRandom());
            return sSLContext.getSocketFactory();
        } catch (Exception unused) {
            return null;
        }
    }

    public b0() {
        this(c, null);
    }

    public static b0 c() {
        f = "";
        return b.a;
    }

    public <T> T a(Class<T> cls) {
        if (cls != null) {
            return (T) f106e.create(cls);
        }
        throw new RuntimeException("Api service is null!");
    }

    public b0(String str, Map<String, String> map) {
        a aVar = null;
        this.a = null;
        str = TextUtils.isEmpty(str) ? c : str;
        if (this.b == null) {
            this.b = new File(ak.r.a().getCacheDir(), "goldze_cache");
        }
        try {
            if (this.a == null) {
                this.a = new Cache(this.b, 10485760L);
            }
        } catch (Exception e2) {
            f9.b.e("Could not create http cache", e2);
        }
        z8.b.c();
        OkHttpClient.Builder builderAddInterceptor = RetrofitUrlManager.getInstance().with(new OkHttpClient.Builder()).cookieJar(new uj.a(new vj.b(ak.r.a()))).addInterceptor(new wj.b(ak.r.a())).addInterceptor(new wj.a(map)).sslSocketFactory(b(), new d(aVar)).hostnameVerifier(new c(aVar)).addInterceptor(new a()).addInterceptor(new xj.c.b().i(false).l(Level.BASIC).h(4).j("Request").k("Response").b("log-header", "I am the log request header.").c());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f105d = builderAddInterceptor.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).proxy(Proxy.NO_PROXY).connectionPool(new ConnectionPool(8, 15L, timeUnit)).build();
        f106e = new Retrofit.Builder().client(f105d).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).baseUrl(str).build();
    }
}
