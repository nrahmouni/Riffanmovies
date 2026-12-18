package sg.bigo.ads.controller.a;

import android.os.Parcel;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k implements sg.bigo.ads.common.f {
    public String a;
    public boolean b;
    private String c;

    public k() {
    }

    public k(String str, String str2, boolean z) {
        this.c = str;
        this.a = str2;
        this.b = z;
    }

    @CallSuper
    public void a(@NonNull Parcel parcel) {
        parcel.writeString(this.c);
        parcel.writeString(this.a);
        n.a(parcel, this.b);
    }

    @CallSuper
    public void b(@NonNull Parcel parcel) {
        this.c = n.a(parcel, kf.b.ANONYMOUS_REGION_ID);
        this.a = n.a(parcel, kf.b.ANONYMOUS_REGION_ID);
        this.b = n.b(parcel, false);
    }

    @NonNull
    public String toString() {
        return super.toString();
    }
}
