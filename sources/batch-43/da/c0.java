package da;

import android.util.Log;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.ApiconfEntry;
import com.squareup.picasso.Utils;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import okhttp3.Response;

/* JADX INFO: compiled from: RetryWithDelay.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c0 implements lg.o<fg.e<Throwable>, mm.a<?>> {
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f107d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f108e = false;
    public final int a = 6;
    public final int b = Utils.THREAD_LEAK_CLEANING_MS;

    /* JADX INFO: compiled from: RetryWithDelay.java */
    public class a implements lg.o<Throwable, mm.a<?>> {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public mm.a<?> apply(Throwable th) throws Exception {
            if (sj.b.a(BaseApplication.getInstance())) {
                if (AppApplication.apiList.size() > 0) {
                    if (!c0.this.f108e) {
                        c0 c0Var = c0.this;
                        c0Var.f(AppApplication.apiList, c0Var.f107d);
                        Log.i("wangyi", "get error, it will try after " + c0.this.b + " millisecond, retry count " + c0.this.c);
                        return fg.e.p(c0.this.b, TimeUnit.MILLISECONDS);
                    }
                } else if (!c0.this.f108e) {
                    c0.this.g();
                    Log.i("wangyi", "get net error, it will try after " + c0.this.b + " millisecond, retry count " + c0.this.c);
                    return fg.e.p(c0.this.b, TimeUnit.MILLISECONDS);
                }
            }
            return fg.e.d(th);
        }
    }

    /* JADX INFO: compiled from: RetryWithDelay.java */
    public class b implements x.b {
        @Override // da.x.b
        public void a(IOException iOException) {
        }

        public b() {
        }

        @Override // da.x.b
        public void b(Response response) {
            try {
                String strTrim = response.body().string().trim();
                l0.q0(strTrim);
                RetrofitUrlManager.getInstance().setGlobalDomain(strTrim);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void f(List<ApiconfEntry> list, int i) {
        int i2 = i + 1;
        if (i2 >= list.size()) {
            g();
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i3 == i2) {
                if (list.get(i3).is_open() == 1 || l0.k() == 1) {
                    l0.q0(list.get(i3).getApi());
                    this.f107d = i3;
                    RetrofitUrlManager.getInstance().setGlobalDomain(l0.o());
                    return;
                }
                i2++;
                this.f107d = i3;
            }
        }
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public mm.a<?> apply(fg.e<Throwable> eVar) throws Exception {
        return eVar.f(new a());
    }

    public void g() {
        Log.i("wangyi", "进入了");
        this.f108e = true;
        x.a("https://44kj.0t89s.com/error.png", new b());
    }
}
