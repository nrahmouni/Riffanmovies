package j7;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import java.util.List;

/* JADX INFO: compiled from: MessageSnapshotGate.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b0 implements p7.c.b {
    public final boolean a(List<a.b> list, MessageSnapshot messageSnapshot) {
        boolean zI;
        if (list.size() > 1 && messageSnapshot.getStatus() == -3) {
            for (a.b bVar : list) {
                synchronized (bVar.k()) {
                    if (bVar.F().n(messageSnapshot)) {
                        t7.d.a(this, "updateMoreLikelyCompleted", new Object[0]);
                        return true;
                    }
                }
            }
        }
        for (a.b bVar2 : list) {
            synchronized (bVar2.k()) {
                if (bVar2.F().k(messageSnapshot)) {
                    t7.d.a(this, "updateKeepFlow", new Object[0]);
                    return true;
                }
            }
        }
        if (-4 == messageSnapshot.getStatus()) {
            for (a.b bVar3 : list) {
                synchronized (bVar3.k()) {
                    if (bVar3.F().l(messageSnapshot)) {
                        t7.d.a(this, "updateSampleFilePathTaskRunning", new Object[0]);
                        return true;
                    }
                }
            }
        }
        if (list.size() != 1) {
            return false;
        }
        a.b bVar4 = list.get(0);
        synchronized (bVar4.k()) {
            t7.d.a(this, "updateKeepAhead", new Object[0]);
            zI = bVar4.F().i(messageSnapshot);
        }
        return zI;
    }

    public void g(MessageSnapshot messageSnapshot) {
        synchronized (Integer.toString(messageSnapshot.e()).intern()) {
            List listF = h.e().f(messageSnapshot.e());
            if (listF.size() > 0) {
                a aVarT = listF.get(0).t();
                if (t7.d.a) {
                    t7.d.a(this, "~~~callback %s old[%s] new[%s] %d", new Object[]{Integer.valueOf(messageSnapshot.e()), Byte.valueOf(aVarT.getStatus()), Byte.valueOf(messageSnapshot.getStatus()), Integer.valueOf(listF.size())});
                }
                if (!a(listF, messageSnapshot)) {
                    StringBuilder sb = new StringBuilder("The event isn't consumed, id:" + messageSnapshot.e() + " status:" + ((int) messageSnapshot.getStatus()) + " task-count:" + listF.size());
                    for (a.b bVar : listF) {
                        sb.append(" | ");
                        sb.append((int) bVar.t().getStatus());
                    }
                    t7.d.e(this, sb.toString(), new Object[0]);
                }
            } else {
                t7.d.e(this, "Receive the event %d, but there isn't any running task in the upper layer", new Object[]{Byte.valueOf(messageSnapshot.getStatus())});
            }
        }
    }
}
