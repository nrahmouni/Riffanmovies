package yg;

import fg.r;
import io.reactivex.internal.queue.SpscArrayQueue;

/* JADX INFO: compiled from: QueueDrainHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k {
    public static <T, U> void c(og.g<T> gVar, r<? super U> rVar, boolean z, jg.b bVar, h<T, U> hVar) {
        int iC = 1;
        while (!a(hVar.e(), gVar.isEmpty(), rVar, z, gVar, bVar, hVar)) {
            while (true) {
                boolean zE = hVar.e();
                T tPoll = gVar.poll();
                boolean z3 = tPoll == null;
                if (a(zE, z3, rVar, z, gVar, bVar, hVar)) {
                    return;
                }
                if (z3) {
                    break;
                } else {
                    hVar.d(rVar, tPoll);
                }
            }
            iC = hVar.c(-iC);
            if (iC == 0) {
                return;
            }
        }
    }

    public static <T> og.h<T> b(int i) {
        return i < 0 ? new wg.a(-i) : new SpscArrayQueue(i);
    }

    public static <T, U> boolean a(boolean z, boolean z3, r<?> rVar, boolean z4, og.h<?> hVar, jg.b bVar, h<T, U> hVar2) {
        if (hVar2.f()) {
            hVar.clear();
            bVar.dispose();
            return true;
        }
        if (z) {
            if (z4) {
                if (z3) {
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    Throwable thA = hVar2.a();
                    if (thA != null) {
                        rVar.onError(thA);
                    } else {
                        rVar.onComplete();
                    }
                    return true;
                }
                return false;
            }
            Throwable thA2 = hVar2.a();
            if (thA2 != null) {
                hVar.clear();
                if (bVar != null) {
                    bVar.dispose();
                }
                rVar.onError(thA2);
                return true;
            }
            if (z3) {
                if (bVar != null) {
                    bVar.dispose();
                }
                rVar.onComplete();
                return true;
            }
            return false;
        }
        return false;
    }
}
