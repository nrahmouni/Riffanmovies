package nc;

import androidx.annotation.NonNull;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: OkHttpClientStore.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public static final a b = new a();
    public OkHttpClient a;

    @NonNull
    public OkHttpClient a() {
        if (this.a == null) {
            this.a = new OkHttpClient();
        }
        return this.a;
    }
}
