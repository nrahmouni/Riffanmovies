package s4;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import r4.h;
import r4.i;

/* JADX INFO: compiled from: CeaDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class e implements r4.f {
    public final ArrayDeque<b> a = new ArrayDeque<>();
    public final ArrayDeque<i> b;
    public final PriorityQueue<b> c;
    public b d;
    public long e;
    public long f;

    /* JADX INFO: compiled from: CeaDecoder.java */
    public static final class b extends h implements Comparable<b> {
        public long h;

        public b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
        public int compareTo(@NonNull b bVar) {
            if (isEndOfStream() != bVar.isEndOfStream()) {
                if (isEndOfStream()) {
                    return 1;
                }
                return -1;
            }
            long j = ((m3.e) this).d - ((m3.e) bVar).d;
            if (j == 0) {
                j = this.h - bVar.h;
                if (j == 0) {
                    return 0;
                }
            }
            if (j > 0) {
                return 1;
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: CeaDecoder.java */
    public final class c extends i {
        public c() {
        }

        public final void release() {
            e.this.h(this);
        }
    }

    public abstract r4.e a();

    public abstract void b(h hVar);

    public abstract boolean e();

    public void release() {
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public h dequeueInputBuffer() throws SubtitleDecoderException {
        e5.a.f(this.d == null);
        if (this.a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.a.pollFirst();
        this.d = bVarPollFirst;
        return bVarPollFirst;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public i dequeueOutputBuffer() throws SubtitleDecoderException {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && ((m3.e) this.c.peek()).d <= this.e) {
            b bVarPoll = this.c.poll();
            if (bVarPoll.isEndOfStream()) {
                i iVarPollFirst = this.b.pollFirst();
                iVarPollFirst.addFlag(4);
                g(bVarPoll);
                return iVarPollFirst;
            }
            b(bVarPoll);
            if (e()) {
                r4.e eVarA = a();
                if (!bVarPoll.isDecodeOnly()) {
                    i iVarPollFirst2 = this.b.pollFirst();
                    iVarPollFirst2.a(((m3.e) bVarPoll).d, eVarA, Long.MAX_VALUE);
                    g(bVarPoll);
                    return iVarPollFirst2;
                }
            }
            g(bVarPoll);
        }
        return null;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public void queueInputBuffer(h hVar) throws SubtitleDecoderException {
        e5.a.a(hVar == this.d);
        if (hVar.isDecodeOnly()) {
            g(this.d);
        } else {
            b bVar = this.d;
            long j = this.f;
            this.f = 1 + j;
            bVar.h = j;
            this.c.add(this.d);
        }
        this.d = null;
    }

    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            g(this.c.poll());
        }
        b bVar = this.d;
        if (bVar != null) {
            g(bVar);
            this.d = null;
        }
    }

    public void setPositionUs(long j) {
        this.e = j;
    }

    public e() {
        int i = 0;
        while (true) {
            if (i >= 10) {
                break;
            }
            this.a.add(new b());
            i++;
        }
        this.b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.add(new c());
        }
        this.c = new PriorityQueue<>();
    }

    public final void g(b bVar) {
        bVar.clear();
        this.a.add(bVar);
    }

    public void h(i iVar) {
        iVar.clear();
        this.b.add(iVar);
    }
}
