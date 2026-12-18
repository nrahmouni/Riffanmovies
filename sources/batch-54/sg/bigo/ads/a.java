package sg.bigo.ads;

import android.content.Context;
import android.os.Parcel;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.e;
import sg.bigo.ads.common.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends e {
    public String a;

    public a(@NonNull Context context) {
        super(context);
    }

    public final String a() {
        return "bigo_app.dat";
    }

    public final void a(@NonNull Parcel parcel) {
        parcel.writeString(this.a);
    }

    public final String b() {
        return "bigo_app.dat";
    }

    public final void b(@NonNull Parcel parcel) {
        this.a = n.a(parcel, "");
    }
}
