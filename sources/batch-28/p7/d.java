package p7;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MessageSnapshotThreadPool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class d {
    public final List<a> a = new ArrayList();
    public final c.b b;

    /* JADX INFO: compiled from: MessageSnapshotThreadPool.java */
    public class a {
        public final List<Integer> a = new ArrayList();
        public final Executor b;

        /* JADX INFO: renamed from: p7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MessageSnapshotThreadPool.java */
        public class RunnableC0010a implements Runnable {
            public final /* synthetic */ MessageSnapshot a;

            public RunnableC0010a(MessageSnapshot messageSnapshot) {
                this.a = messageSnapshot;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.b.g(this.a);
                a.this.a.remove(Integer.valueOf(this.a.e()));
            }
        }

        public a(int i) {
            this.b = t7.b.a(1, "Flow-" + i);
        }

        public void b(int i) {
            this.a.add(Integer.valueOf(i));
        }

        public void c(MessageSnapshot messageSnapshot) {
            this.b.execute(new RunnableC0010a(messageSnapshot));
        }
    }

    public void b(MessageSnapshot messageSnapshot) {
        a aVar = null;
        try {
            synchronized (this.a) {
                int iE = messageSnapshot.e();
                for (a aVar2 : this.a) {
                    if (aVar2.a.contains(Integer.valueOf(iE))) {
                        aVar = aVar2;
                        break;
                    }
                }
                if (aVar == null) {
                    int size = 0;
                    for (a aVar3 : this.a) {
                        if (aVar3.a.size() <= 0) {
                            aVar = aVar3;
                            break;
                        } else if (size == 0 || aVar3.a.size() < size) {
                            size = aVar3.a.size();
                            aVar = aVar3;
                        }
                    }
                }
                aVar.b(iE);
            }
            aVar.c(messageSnapshot);
        } catch (Throwable th) {
            aVar.c(messageSnapshot);
            throw th;
        }
    }

    public d(int i, c.b bVar) {
        this.b = bVar;
        for (int i2 = 0; i2 < i; i2++) {
            this.a.add(new a(i2));
        }
    }
}
