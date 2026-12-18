package sg.bigo.ads.controller.b;

import android.os.Parcel;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.a.k;
import sg.bigo.ads.common.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g implements k, sg.bigo.ads.common.f {
    public boolean a = true;
    public boolean b = false;
    public int c = 0;

    public final void a(@NonNull Parcel parcel) {
        n.a(parcel, this.a);
        n.a(parcel, this.b);
        parcel.writeInt(this.c);
    }

    public final boolean a() {
        return this.a;
    }

    public final void b(@NonNull Parcel parcel) {
        this.a = n.b(parcel, true);
        this.a = n.b(parcel, false);
        this.c = n.a(parcel, 0);
    }

    public final boolean b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    @NonNull
    public final String toString() {
        return "{isNativeVideoClickable=" + this.a + ", isNativeVideoClickable=" + this.a + ", clickTriggerType=" + this.c + '}';
    }
}
