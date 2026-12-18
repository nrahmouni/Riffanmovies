package s4;

import android.text.Layout;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Cea708Cue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends r4.b implements Comparable<b> {
    public final int p;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int compareTo(@NonNull b bVar) {
        int i = bVar.p;
        int i2 = this.p;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    public b(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3, z, i4);
        this.p = i5;
    }
}
