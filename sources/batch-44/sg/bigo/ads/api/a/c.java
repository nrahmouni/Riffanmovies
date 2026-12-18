package sg.bigo.ads.api.a;

import android.os.Parcel;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c implements sg.bigo.ads.common.f {
    public static final c a = new c();
    public static final sg.bigo.ads.common.f.a<c> b = new sg.bigo.ads.common.f.a<c>() { // from class: sg.bigo.ads.api.a.c.1
        public final /* synthetic */ sg.bigo.ads.common.f a() {
            return new c((byte) 0);
        }
    };
    private String c;

    private c() {
    }

    public /* synthetic */ c(byte b2) {
        this();
    }

    public c(String str) {
        this.c = str;
    }

    public final void a(@NonNull Parcel parcel) {
        parcel.writeString(this.c);
    }

    public final void b(@NonNull Parcel parcel) {
        this.c = parcel.readString();
    }

    public final String toString() {
        return q.a(this.c);
    }
}
