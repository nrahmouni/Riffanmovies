package p7;

import com.liulishuo.filedownloader.message.MessageSnapshot;

/* JADX INFO: compiled from: MessageSnapshotFlow.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c {
    public volatile d a;
    public volatile b b;

    /* JADX INFO: compiled from: MessageSnapshotFlow.java */
    public static final class a {
        public static final c a = new c();
    }

    /* JADX INFO: compiled from: MessageSnapshotFlow.java */
    public interface b {
        void g(MessageSnapshot messageSnapshot);
    }

    public void b(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof p7.a) {
            if (this.b != null) {
                this.b.g(messageSnapshot);
            }
        } else if (this.a != null) {
            this.a.b(messageSnapshot);
        }
    }

    public void c(b bVar) {
        this.b = bVar;
        if (bVar == null) {
            this.a = null;
        } else {
            this.a = new d(5, bVar);
        }
    }

    public static c a() {
        return a.a;
    }
}
