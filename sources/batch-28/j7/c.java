package j7;

import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: DownloadTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c implements j7.a, j7.a.b, d.a {
    public final y a;
    public final y.a b;
    public int c;
    public ArrayList<j7.a.a> d;
    public final String e;
    public String f;
    public String g;
    public boolean h;
    public FileDownloadHeader i;
    public i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f10k;
    public final Object t;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11l = 0;
    public boolean m = false;
    public boolean n = false;
    public int o = 100;
    public int p = 10;
    public boolean q = false;
    public volatile int r = 0;
    public boolean s = false;
    public final Object u = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f12v = false;

    /* JADX INFO: compiled from: DownloadTask.java */
    public static final class b implements j7.a.c {
        public final c a;

        public b(c cVar) {
            this.a = cVar;
            cVar.s = true;
        }

        public int a() {
            int id = this.a.getId();
            if (t7.d.a) {
                t7.d.a(this, "add the task[%d] to the queue", new Object[]{Integer.valueOf(id)});
            }
            h.e().b(this.a);
            return id;
        }
    }

    public void C() {
        this.f12v = true;
    }

    public j7.a D(String str) {
        return N(str, false);
    }

    public j7.a.b h() {
        return this;
    }

    public j7.a t() {
        return this;
    }

    public String toString() {
        return t7.f.o("%d@%s", new Object[]{Integer.valueOf(getId()), super.toString()});
    }

    public j7.a A(i iVar) {
        this.j = iVar;
        if (t7.d.a) {
            t7.d.a(this, "setListener %s", new Object[]{iVar});
        }
        return this;
    }

    public boolean B() {
        return this.h;
    }

    public y.a F() {
        return this.b;
    }

    public boolean H() {
        return this.f12v;
    }

    public boolean I() {
        return this.q;
    }

    public boolean J() {
        ArrayList<j7.a.a> arrayList = this.d;
        return arrayList != null && arrayList.size() > 0;
    }

    public boolean M() {
        return this.a.getStatus() != 0;
    }

    public j7.a N(String str, boolean z) {
        this.f = str;
        if (t7.d.a) {
            t7.d.a(this, "setPath %s", new Object[]{str});
        }
        this.h = z;
        if (z) {
            this.g = null;
        } else {
            this.g = new File(str).getName();
        }
        return this;
    }

    public Throwable a() {
        return this.a.a();
    }

    public FileDownloadHeader b() {
        return this.i;
    }

    public j7.a c(int i) {
        this.a.c(i);
        return this;
    }

    public int d() {
        return this.a.d();
    }

    public int e() {
        return this.r;
    }

    public j7.a.c f() {
        return new b();
    }

    public void free() {
        this.a.free();
        if (h.e().g(this)) {
            this.f12v = false;
        }
    }

    public int g() {
        return this.p;
    }

    public int getId() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.f) || TextUtils.isEmpty(this.e)) {
            return 0;
        }
        int iS = t7.f.s(this.e, this.f, this.h);
        this.c = iS;
        return iS;
    }

    public i getListener() {
        return this.j;
    }

    public String getPath() {
        return this.f;
    }

    public byte getStatus() {
        return this.a.getStatus();
    }

    public Object getTag() {
        return this.f10k;
    }

    public String getUrl() {
        return this.e;
    }

    public int j() {
        return this.f11l;
    }

    public Object k() {
        return this.t;
    }

    public int l() {
        return this.o;
    }

    public j7.a m(int i) {
        this.o = i;
        return this;
    }

    public String n() {
        return this.g;
    }

    public long p() {
        return this.a.j();
    }

    public ArrayList<j7.a.a> q() {
        return this.d;
    }

    public long r() {
        return this.a.m();
    }

    public int start() {
        if (this.s) {
            throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
        }
        return O();
    }

    public boolean u() {
        return this.m;
    }

    public int v() {
        if (this.a.m() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.a.m();
    }

    public void w(String str) {
        this.g = str;
    }

    public boolean x() {
        return this.r != 0;
    }

    public boolean y() {
        return this.n;
    }

    public int z() {
        if (this.a.j() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.a.j();
    }

    public c(String str) {
        this.e = str;
        Object obj = new Object();
        this.t = obj;
        d dVar = new d(this, obj);
        this.a = dVar;
        this.b = dVar;
    }

    public String E() {
        return t7.f.B(getPath(), B(), n());
    }

    public void G() {
        int iHashCode;
        if (getListener() != null) {
            iHashCode = getListener().hashCode();
        } else {
            iHashCode = hashCode();
        }
        this.r = iHashCode;
    }

    public boolean L() {
        if (r.c().d().b(this)) {
            return true;
        }
        return q7.b.a(getStatus());
    }

    public final int O() {
        if (M()) {
            if (L()) {
                throw new IllegalStateException(t7.f.o("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", new Object[]{Integer.valueOf(getId())}));
            }
            throw new IllegalStateException("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again." + this.a.toString());
        }
        if (!x()) {
            G();
        }
        this.a.f();
        return getId();
    }

    public boolean i(int i) {
        if (getId() == i) {
            return true;
        }
        return false;
    }

    public void o() {
        O();
    }

    public boolean s() {
        return q7.b.e(getStatus());
    }
}
