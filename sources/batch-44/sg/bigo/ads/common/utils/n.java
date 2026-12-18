package sg.bigo.ads.common.utils;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class n {
    private long a;
    public final long d;
    public long e;
    public long f;
    public long g;
    public boolean h = false;
    public boolean i = false;

    @SuppressLint({"HandlerLeak"})
    private final Handler b = new Handler() { // from class: sg.bigo.ads.common.utils.n.1
        /* JADX WARN: Code duplicated, block: B:17:0x0039 */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            long j2;
            synchronized (n.this) {
                n nVar = n.this;
                if (!nVar.h && !nVar.i) {
                    long jElapsedRealtime = nVar.e - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        n nVar2 = n.this;
                        nVar2.i = true;
                        nVar2.a();
                    } else {
                        n nVar3 = n.this;
                        long j5 = nVar3.f;
                        if (j5 > 0) {
                            long j6 = nVar3.g;
                            if (j6 > 0) {
                                j2 = nVar3.d - (j6 - j5);
                                nVar3.g = 0L;
                            } else {
                                j2 = nVar3.d;
                            }
                        } else {
                            j2 = nVar3.d;
                        }
                        while (j2 < 0) {
                            j2 += n.this.d;
                        }
                        n.this.a(jElapsedRealtime);
                        n.this.f = SystemClock.elapsedRealtime();
                        sendMessageDelayed(obtainMessage(1), j2);
                    }
                }
            }
        }
    };

    public n(long j2, long j5) {
        this.d = j5;
        this.a = j2;
    }

    public abstract void a();

    public abstract void a(long j2);

    public final synchronized void b() {
        this.h = true;
        this.b.removeMessages(1);
    }

    public final synchronized n c() {
        this.h = false;
        if (this.a <= 0) {
            if (!this.i) {
                this.i = true;
                a();
            }
            return this;
        }
        this.e = SystemClock.elapsedRealtime() + this.a;
        Handler handler = this.b;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public final void d() {
        if (this.i || this.h) {
            return;
        }
        b();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.g = jElapsedRealtime;
        this.a = this.e - jElapsedRealtime;
    }

    public final boolean e() {
        return !this.i && this.h;
    }
}
