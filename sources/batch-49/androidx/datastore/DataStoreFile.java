package androidx.datastore;

import android.content.Context;
import java.io.File;
import wh.p;

/* JADX INFO: compiled from: DataStoreFile.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class DataStoreFile {
    public static final File dataStoreFile(Context context, String str) {
        p.g(context, "<this>");
        p.g(str, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), p.p("datastore/", str));
    }
}
