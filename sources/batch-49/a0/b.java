package a0;

import android.content.Context;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ContentDirectoryServiceController.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements a0.a {
    public static final a c = new a(null);
    public static final String[] d = {"_id", "title", "_data", "mime_type", "_size"};
    public final v.b a;
    public final Context b;

    /* JADX INFO: compiled from: ContentDirectoryServiceController.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    public b(Context context) {
        p.g(context, "context");
        this.a = v.b.b.a("ContentDirectoryService");
        Context applicationContext = context.getApplicationContext();
        p.f(applicationContext, "getApplicationContext(...)");
        this.b = applicationContext;
    }
}
