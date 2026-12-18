package da;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.mgs.carparking.netbean.DownloadInfoEntry;
import com.mgs.carparking.netbean.UpdateEvent;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: GsonUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class k {
    public static final k a = new k();

    /* JADX INFO: compiled from: GsonUtils.kt */
    public static final class a {
        public static final a a = new a();
        public static final Gson b = new Gson();

        public final Gson a() {
            return b;
        }
    }

    /* JADX INFO: compiled from: GsonUtils.kt */
    public static final class b extends v5.a<List<? extends DownloadInfoEntry>> {
    }

    /* JADX INFO: compiled from: GsonUtils.kt */
    public static final class c extends v5.a<UpdateEvent> {
    }

    public static final <T> T b(String str, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        return (T) a.a().fromJson(str, cls);
    }

    public static final <T> T c(String str, Type type) {
        return (T) a.a().fromJson(str, type);
    }

    public final Gson a() {
        return a.a.a();
    }

    public static final boolean d(String str, Class<?> cls) {
        if (ak.o.b(str)) {
            return false;
        }
        try {
            c(str, new b().getType());
            return true;
        } catch (JsonSyntaxException unused) {
            return false;
        }
    }

    public static final boolean e(String str, Class<?> cls) {
        if (ak.o.b(str)) {
            return false;
        }
        try {
            c(str, new c().getType());
            return true;
        } catch (JsonSyntaxException unused) {
            return false;
        }
    }
}
