package z4;

import android.text.SpannableStringBuilder;
import e5.h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: WebvttSubtitle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i implements r4.e {
    public final List<e> a;
    public final int b;
    public final long[] c;
    public final long[] d;

    public long getEventTime(int i) {
        e5.a.a(i >= 0);
        e5.a.a(i < this.d.length);
        return this.d[i];
    }

    public List<r4.b> getCues(long j) {
        ArrayList arrayList = new ArrayList();
        SpannableStringBuilder spannableStringBuilder = null;
        e eVar = null;
        for (int i = 0; i < this.b; i++) {
            long[] jArr = this.c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                e eVar2 = this.a.get(i);
                if (!eVar2.a()) {
                    arrayList.add(eVar2);
                } else if (eVar == null) {
                    eVar = eVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) e5.a.e(((r4.b) eVar).a)).append((CharSequence) "\n").append((CharSequence) e5.a.e(((r4.b) eVar2).a));
                } else {
                    spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) e5.a.e(((r4.b) eVar2).a));
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new e.b().o(spannableStringBuilder).a());
        } else if (eVar != null) {
            arrayList.add(eVar);
        }
        return arrayList;
    }

    public int getEventTimeCount() {
        return this.d.length;
    }

    public int getNextEventTimeIndex(long j) {
        int iE = h0.e(this.d, j, false, false);
        if (iE < this.d.length) {
            return iE;
        }
        return -1;
    }

    public i(List<e> list) {
        this.a = list;
        int size = list.size();
        this.b = size;
        this.c = new long[size * 2];
        for (int i = 0; i < this.b; i++) {
            e eVar = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.c;
            jArr[i2] = eVar.p;
            jArr[i2 + 1] = eVar.q;
        }
        long[] jArr2 = this.c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }
}
