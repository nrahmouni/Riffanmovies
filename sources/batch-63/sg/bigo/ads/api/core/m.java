package sg.bigo.ads.api.core;

import android.os.Parcel;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class m implements sg.bigo.ads.api.a.j, sg.bigo.ads.common.f {
    public long a = 0L;

    public final void a(@NonNull Parcel parcel) {
        parcel.writeLong(this.a);
    }

    public final boolean a(int i) {
        return (this.a & (1 << i)) != 0;
    }

    public final void b(@NonNull Parcel parcel) {
        this.a = parcel.readLong();
    }

    public final String toString() {
        return "{value=" + this.a + '}';
    }
}
