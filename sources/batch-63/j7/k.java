package j7;

import com.liulishuo.filedownloader.message.BlockCompleteMessage;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: FileDownloadMessenger.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k implements u {
    public a.b a;
    public a.d b;
    public Queue<MessageSnapshot> c;
    public boolean d = false;

    public String toString() {
        Object[] objArr = new Object[2];
        a.b bVar = this.a;
        objArr[0] = Integer.valueOf(bVar == null ? -1 : bVar.t().getId());
        objArr[1] = super.toString();
        return t7.f.o("%d:%s", objArr);
    }

    @Override // j7.u
    public void a(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            t7.d.a(this, "notify pending %s", new Object[]{this.a});
        }
        this.b.g();
        q(messageSnapshot);
    }

    @Override // j7.u
    public void b(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            t7.d.a(this, "notify started %s", new Object[]{this.a});
        }
        this.b.g();
        q(messageSnapshot);
    }

    @Override // j7.u
    public void c(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            t7.d.a(this, "notify paused %s", new Object[]{this.a});
        }
        this.b.h();
        q(messageSnapshot);
    }

    @Override // j7.u
    public void d(MessageSnapshot messageSnapshot) {
        a aVarT = this.a.t();
        if (t7.d.a) {
            t7.d.a(this, "notify progress %s %d %d", new Object[]{aVarT, Long.valueOf(aVarT.p()), Long.valueOf(aVarT.r())});
        }
        if (aVarT.l() > 0) {
            this.b.g();
            q(messageSnapshot);
        } else if (t7.d.a) {
            t7.d.a(this, "notify progress but client not request notify %s", new Object[]{this.a});
        }
    }

    @Override // j7.u
    public boolean e() {
        return this.c.peek().getStatus() == 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j7.u
    public void f() {
        if (this.d) {
            return;
        }
        MessageSnapshot messageSnapshotPoll = this.c.poll();
        byte status = messageSnapshotPoll.getStatus();
        a.b bVar = this.a;
        if (bVar == null) {
            throw new IllegalArgumentException(t7.f.o("can't handover the message, no master to receive this message(status[%d]) size[%d]", new Object[]{Integer.valueOf(status), Integer.valueOf(this.c.size())}));
        }
        a aVarT = bVar.t();
        i listener = aVarT.getListener();
        y.a aVarF = bVar.F();
        o(status);
        if (listener == null || listener.isInvalid()) {
            return;
        }
        if (status == 4) {
            try {
                listener.blockComplete(aVarT);
                p(((BlockCompleteMessage) messageSnapshotPoll).b());
                return;
            } catch (Throwable th) {
                h(aVarF.e(th));
                return;
            }
        }
        g gVar = listener instanceof g ? (g) listener : null;
        if (status == -4) {
            listener.warn(aVarT);
            return;
        }
        if (status == -3) {
            listener.completed(aVarT);
            return;
        }
        if (status == -2) {
            if (gVar != null) {
                gVar.b(aVarT, messageSnapshotPoll.f(), messageSnapshotPoll.g());
                return;
            } else {
                listener.paused(aVarT, messageSnapshotPoll.i(), messageSnapshotPoll.j());
                return;
            }
        }
        if (status == -1) {
            listener.error(aVarT, messageSnapshotPoll.k());
            return;
        }
        if (status == 1) {
            if (gVar != null) {
                gVar.c(aVarT, messageSnapshotPoll.f(), messageSnapshotPoll.g());
                return;
            } else {
                listener.pending(aVarT, messageSnapshotPoll.i(), messageSnapshotPoll.j());
                return;
            }
        }
        if (status == 2) {
            if (gVar != null) {
                gVar.a(aVarT, messageSnapshotPoll.c(), messageSnapshotPoll.m(), aVarT.p(), messageSnapshotPoll.g());
                return;
            } else {
                listener.connected(aVarT, messageSnapshotPoll.c(), messageSnapshotPoll.m(), aVarT.z(), messageSnapshotPoll.j());
                return;
            }
        }
        if (status == 3) {
            if (gVar != null) {
                gVar.d(aVarT, messageSnapshotPoll.f(), aVarT.r());
                return;
            } else {
                listener.progress(aVarT, messageSnapshotPoll.i(), aVarT.v());
                return;
            }
        }
        if (status != 5) {
            if (status != 6) {
                return;
            }
            listener.started(aVarT);
        } else if (gVar != null) {
            gVar.e(aVarT, messageSnapshotPoll.k(), messageSnapshotPoll.h(), messageSnapshotPoll.f());
        } else {
            listener.retry(aVarT, messageSnapshotPoll.k(), messageSnapshotPoll.h(), messageSnapshotPoll.i());
        }
    }

    @Override // j7.u
    public boolean g() {
        return this.a.t().u();
    }

    @Override // j7.u
    public void h(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            a.b bVar = this.a;
            t7.d.a(this, "notify error %s %s", new Object[]{bVar, bVar.t().a()});
        }
        this.b.h();
        q(messageSnapshot);
    }

    @Override // j7.u
    public void i(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            a aVarT = this.a.t();
            t7.d.a(this, "notify retry %s %d %d %s", new Object[]{this.a, Integer.valueOf(aVarT.j()), Integer.valueOf(aVarT.d()), aVarT.a()});
        }
        this.b.g();
        q(messageSnapshot);
    }

    @Override // j7.u
    public void j(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            t7.d.a(this, "notify connected %s", new Object[]{this.a});
        }
        this.b.g();
        q(messageSnapshot);
    }

    @Override // j7.u
    public boolean k() {
        if (t7.d.a) {
            t7.d.a(this, "notify begin %s", new Object[]{this.a});
        }
        if (this.a == null) {
            t7.d.i(this, "can't begin the task, the holder fo the messenger is nil, %d", new Object[]{Integer.valueOf(this.c.size())});
            return false;
        }
        this.b.onBegin();
        return true;
    }

    @Override // j7.u
    public void l(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            t7.d.a(this, "notify warn %s", new Object[]{this.a});
        }
        this.b.h();
        q(messageSnapshot);
    }

    @Override // j7.u
    public void m(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            t7.d.a(this, "notify block completed %s %s", new Object[]{this.a, Thread.currentThread().getName()});
        }
        this.b.g();
        q(messageSnapshot);
    }

    public final void n(a.b bVar, a.d dVar) {
        this.a = bVar;
        this.b = dVar;
        this.c = new LinkedBlockingQueue();
    }

    public void p(MessageSnapshot messageSnapshot) {
        if (t7.d.a) {
            t7.d.a(this, "notify completed %s", new Object[]{this.a});
        }
        this.b.h();
        q(messageSnapshot);
    }

    public final void q(MessageSnapshot messageSnapshot) {
        a.b bVar = this.a;
        if (bVar == null) {
            if (t7.d.a) {
                t7.d.a(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", new Object[]{Integer.valueOf(messageSnapshot.e()), Byte.valueOf(messageSnapshot.getStatus())});
            }
        } else {
            if (!this.d && bVar.t().getListener() != null) {
                this.c.offer(messageSnapshot);
                j.d().i(this);
                return;
            }
            if ((l.b() || this.a.J()) && messageSnapshot.getStatus() == 4) {
                this.b.h();
            }
            o(messageSnapshot.getStatus());
        }
    }

    public k(a.b bVar, a.d dVar) {
        n(bVar, dVar);
    }

    public final void o(int i) {
        if (q7.b.e(i)) {
            if (!this.c.isEmpty()) {
                MessageSnapshot messageSnapshotPeek = this.c.peek();
                t7.d.i(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", new Object[]{this, Integer.valueOf(messageSnapshotPeek.e()), Integer.valueOf(this.c.size()), Byte.valueOf(messageSnapshotPeek.getStatus())});
            }
            this.a = null;
        }
    }
}
