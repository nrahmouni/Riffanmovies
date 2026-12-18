package r4;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: SubtitleOutputBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class i extends m3.f implements e {

    @Nullable
    public e a;
    public long b;

    public abstract void release();

    public void a(long j2, e eVar, long j4) {
        ((m3.f) this).timeUs = j2;
        this.a = eVar;
        if (j4 != Long.MAX_VALUE) {
            j2 = j4;
        }
        this.b = j2;
    }

    @Override // r4.e
    public List<b> getCues(long j2) {
        return ((e) e5.a.e(this.a)).getCues(j2 - this.b);
    }

    @Override // r4.e
    public long getEventTime(int i) {
        return ((e) e5.a.e(this.a)).getEventTime(i) + this.b;
    }

    @Override // r4.e
    public int getEventTimeCount() {
        return ((e) e5.a.e(this.a)).getEventTimeCount();
    }

    @Override // r4.e
    public int getNextEventTimeIndex(long j2) {
        return ((e) e5.a.e(this.a)).getNextEventTimeIndex(j2 - this.b);
    }

    public void clear() {
        super.clear();
        this.a = null;
    }
}
