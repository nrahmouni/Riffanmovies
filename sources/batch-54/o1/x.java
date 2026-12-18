package o1;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.facebook.GraphRequest;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: GraphRequestAsyncTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class x extends AsyncTask<Void, Void, List<? extends z>> {
    public static final a d = new a(null);
    public static final String e = x.class.getCanonicalName();
    public final HttpURLConnection a;
    public final y b;
    public Exception c;

    /* JADX INFO: compiled from: GraphRequestAsyncTask.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public x(HttpURLConnection httpURLConnection, y yVar) {
        wh.p.g(yVar, "requests");
        this.a = httpURLConnection;
        this.b = yVar;
    }

    public String toString() {
        String str = "{RequestAsyncTask:  connection: " + this.a + ", requests: " + this.b + "}";
        wh.p.f(str, "StringBuilder()\n        .append(\"{RequestAsyncTask: \")\n        .append(\" connection: \")\n        .append(connection)\n        .append(\", requests: \")\n        .append(requests)\n        .append(\"}\")\n        .toString()");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        this(null, yVar);
        wh.p.g(yVar, "requests");
    }

    @VisibleForTesting(otherwise = 4)
    public List<z> a(Void... voidArr) {
        List listO;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                wh.p.g(voidArr, "params");
                try {
                    HttpURLConnection httpURLConnection = this.a;
                    if (httpURLConnection == null) {
                        listO = this.b.h();
                    } else {
                        listO = GraphRequest.n.o(httpURLConnection, this.b);
                    }
                    return listO;
                } catch (Exception e2) {
                    this.c = e2;
                    return null;
                }
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public void b(List<z> list) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (g2.a.d(this)) {
                return;
            }
            try {
                wh.p.g(list, "result");
                super.onPostExecute(list);
                Exception exc = this.c;
                if (exc != null) {
                    com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
                    String str = e;
                    wh.v vVar = wh.v.a;
                    String str2 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    wh.p.f(str2, "java.lang.String.format(format, *args)");
                    com.facebook.internal.j0.e0(str, str2);
                }
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ List<? extends z> doInBackground(Void[] voidArr) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                return a(voidArr);
            } catch (Throwable th) {
                g2.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(List<? extends z> list) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (g2.a.d(this)) {
                return;
            }
            try {
                b(list);
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    @VisibleForTesting(otherwise = 4)
    public void onPreExecute() {
        Handler handler;
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (g2.a.d(this)) {
                return;
            }
            try {
                super.onPreExecute();
                if (t.D()) {
                    com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
                    String str = e;
                    wh.v vVar = wh.v.a;
                    String str2 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
                    wh.p.f(str2, "java.lang.String.format(format, *args)");
                    com.facebook.internal.j0.e0(str, str2);
                }
                if (this.b.o() == null) {
                    if (Thread.currentThread() instanceof HandlerThread) {
                        handler = new Handler();
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    this.b.A(handler);
                    return;
                }
                return;
            } catch (Throwable th) {
                g2.a.b(th, this);
                return;
            }
            g2.a.b(th, this);
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }
}
