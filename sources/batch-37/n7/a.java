package n7;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import t7.d;

/* JADX INFO: compiled from: DownloadEventPoolImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public final Executor a = t7.b.a(10, "EventPool");
    public final HashMap<String, LinkedList<c>> b = new HashMap<>();

    /* JADX INFO: renamed from: n7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DownloadEventPoolImpl.java */
    public class RunnableC0007a implements Runnable {
        public final /* synthetic */ b a;

        public RunnableC0007a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.c(this.a);
        }
    }

    public boolean a(String str, c cVar) {
        boolean zAdd;
        if (d.a) {
            d.h(this, "setListener %s", new Object[]{str});
        }
        if (cVar == null) {
            throw new IllegalArgumentException("listener must not be null!");
        }
        LinkedList<c> linkedList = this.b.get(str);
        if (linkedList == null) {
            synchronized (str.intern()) {
                linkedList = this.b.get(str);
                if (linkedList == null) {
                    HashMap<String, LinkedList<c>> map = this.b;
                    LinkedList<c> linkedList2 = new LinkedList<>();
                    map.put(str, linkedList2);
                    linkedList = linkedList2;
                }
            }
        }
        synchronized (str.intern()) {
            zAdd = linkedList.add(cVar);
        }
        return zAdd;
    }

    public void b(b bVar) {
        if (d.a) {
            d.h(this, "asyncPublishInNewThread %s", new Object[]{bVar.a()});
        }
        if (bVar == null) {
            throw new IllegalArgumentException("event must not be null!");
        }
        this.a.execute(new RunnableC0007a(bVar));
    }

    public boolean c(b bVar) {
        if (d.a) {
            d.h(this, "publish %s", new Object[]{bVar.a()});
        }
        if (bVar == null) {
            throw new IllegalArgumentException("event must not be null!");
        }
        String strA = bVar.a();
        LinkedList<c> linkedList = this.b.get(strA);
        if (linkedList == null) {
            synchronized (strA.intern()) {
                linkedList = this.b.get(strA);
                if (linkedList == null) {
                    if (d.a) {
                        d.a(this, "No listener for this event %s", new Object[]{strA});
                    }
                    return false;
                }
            }
        }
        d(linkedList, bVar);
        return true;
    }

    public final void d(LinkedList<c> linkedList, b bVar) {
        for (Object obj : linkedList.toArray()) {
            if (obj != null && ((c) obj).d(bVar)) {
                break;
            }
        }
        Runnable runnable = bVar.a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
