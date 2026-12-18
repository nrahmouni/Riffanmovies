package a5;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackSelectionArray.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {
    public final int a;
    public final com.google.android.exoplayer2.trackselection.c[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9c;

    @Nullable
    public com.google.android.exoplayer2.trackselection.c a(int i) {
        return this.b[i];
    }

    public com.google.android.exoplayer2.trackselection.c[] b() {
        return (com.google.android.exoplayer2.trackselection.c[]) this.b.clone();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.b, ((c) obj).b);
    }

    public int hashCode() {
        if (this.f9c == 0) {
            this.f9c = 527 + Arrays.hashCode(this.b);
        }
        return this.f9c;
    }

    public c(com.google.android.exoplayer2.trackselection.c... cVarArr) {
        this.b = cVarArr;
        this.a = cVarArr.length;
    }
}
