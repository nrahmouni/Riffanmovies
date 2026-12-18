package d0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: HttpProxyCacheServerClients.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g {
    public final AtomicInteger a = new AtomicInteger(0);
    public final String b;
    public volatile e c;
    public final List<b> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f16e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f17f;

    /* JADX INFO: compiled from: HttpProxyCacheServerClients.java */
    public static final class a extends Handler implements b {
        public final String a;
        public final List<b> b;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator<b> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a((File) message.obj, this.a, message.arg1);
            }
        }

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.a = str;
            this.b = list;
        }

        public void a(File file, String str, int i) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }
    }

    public final synchronized void a() {
        if (this.a.decrementAndGet() <= 0) {
            this.c.m();
            this.c = null;
        }
    }

    public final synchronized void e() throws ProxyCacheException {
        this.c = this.c == null ? c() : this.c;
    }

    public int b() {
        return this.a.get();
    }

    public final e c() throws ProxyCacheException {
        String str = this.b;
        c cVar = this.f17f;
        e eVar = new e(new h(str, cVar.d, cVar.e), new e0.b(this.f17f.a(this.b), this.f17f.c));
        eVar.t(this.f16e);
        return eVar;
    }

    public g(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.d = copyOnWriteArrayList;
        this.b = (String) k.c(str);
        this.f17f = (c) k.c(cVar);
        this.f16e = new a(str, copyOnWriteArrayList);
    }

    public void d(d dVar, Socket socket) throws IOException, ProxyCacheException {
        e();
        try {
            this.a.incrementAndGet();
            this.c.s(dVar, socket);
        } finally {
            a();
        }
    }
}
