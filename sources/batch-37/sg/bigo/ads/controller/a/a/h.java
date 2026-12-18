package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class h implements sg.bigo.ads.common.f {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;

    public final void a(@NonNull Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.a);
            parcel.writeLong(this.b);
            parcel.writeLong(this.c);
            parcel.writeLong(this.d);
            parcel.writeLong(this.e);
        }
    }

    public final void b(@NonNull Parcel parcel) {
        synchronized (this) {
            this.a = n.a(parcel, 0L);
            this.b = n.a(parcel, 0L);
            this.c = n.a(parcel, 0L);
            this.d = n.a(parcel, 0L);
            this.e = n.a(parcel, 0L);
        }
    }

    @NonNull
    public final String toString() {
        return super.toString();
    }
}
