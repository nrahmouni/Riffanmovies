package i4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import io.bidmachine.media3.common.C;
import j3.s0;
import java.io.IOException;

/* JADX INFO: compiled from: MaskingMediaPeriod.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o implements q, q.a {
    public final r a;
    public final r.a b;
    public final c5.b c;

    @Nullable
    public q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public q.a f62e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f63f;

    @Nullable
    public a g;
    public boolean h;
    public long i = C.TIME_UNSET;

    /* JADX INFO: compiled from: MaskingMediaPeriod.java */
    public interface a {
        void a(r.a aVar, IOException iOException);
    }

    public long d(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.i;
        if (j3 == C.TIME_UNSET || j != this.f63f) {
            j2 = j;
        } else {
            this.i = C.TIME_UNSET;
            j2 = j3;
        }
        return ((q) e5.h0.i(this.d)).d(cVarArr, zArr, i0VarArr, zArr2, j2);
    }

    public long a(long j, s0 s0Var) {
        return ((q) e5.h0.i(this.d)).a(j, s0Var);
    }

    public void b(r.a aVar) {
        long jH = h(this.f63f);
        q qVarH = this.a.h(aVar, this.c, jH);
        this.d = qVarH;
        if (this.f62e != null) {
            qVarH.f(this, jH);
        }
    }

    public boolean continueLoading(long j) {
        q qVar = this.d;
        return qVar != null && qVar.continueLoading(j);
    }

    public void discardBuffer(long j, boolean z) {
        ((q) e5.h0.i(this.d)).discardBuffer(j, z);
    }

    public void e(q qVar) {
        ((q.a) e5.h0.i(this.f62e)).e(this);
    }

    public void f(q.a aVar, long j) {
        this.f62e = aVar;
        q qVar = this.d;
        if (qVar != null) {
            qVar.f(this, h(this.f63f));
        }
    }

    public long g() {
        return this.f63f;
    }

    public long getBufferedPositionUs() {
        return ((q) e5.h0.i(this.d)).getBufferedPositionUs();
    }

    public long getNextLoadPositionUs() {
        return ((q) e5.h0.i(this.d)).getNextLoadPositionUs();
    }

    public TrackGroupArray getTrackGroups() {
        return ((q) e5.h0.i(this.d)).getTrackGroups();
    }

    public final long h(long j) {
        long j2 = this.i;
        return j2 != C.TIME_UNSET ? j2 : j;
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void c(q qVar) {
        ((q.a) e5.h0.i(this.f62e)).c(this);
    }

    public boolean isLoading() {
        q qVar = this.d;
        return qVar != null && qVar.isLoading();
    }

    public void j(long j) {
        this.i = j;
    }

    public void k() {
        q qVar = this.d;
        if (qVar != null) {
            this.a.a(qVar);
        }
    }

    public void maybeThrowPrepareError() throws IOException {
        try {
            q qVar = this.d;
            if (qVar != null) {
                qVar.maybeThrowPrepareError();
            } else {
                this.a.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e2) {
            a aVar = this.g;
            if (aVar == null) {
                throw e2;
            }
            if (this.h) {
                return;
            }
            this.h = true;
            aVar.a(this.b, e2);
        }
    }

    public long readDiscontinuity() {
        return ((q) e5.h0.i(this.d)).readDiscontinuity();
    }

    public void reevaluateBuffer(long j) {
        ((q) e5.h0.i(this.d)).reevaluateBuffer(j);
    }

    public long seekToUs(long j) {
        return ((q) e5.h0.i(this.d)).seekToUs(j);
    }

    public o(r rVar, r.a aVar, c5.b bVar, long j) {
        this.b = aVar;
        this.c = bVar;
        this.a = rVar;
        this.f63f = j;
    }
}
