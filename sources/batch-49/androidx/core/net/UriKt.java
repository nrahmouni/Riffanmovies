package androidx.core.net;

import android.net.Uri;
import java.io.File;
import wh.p;

/* JADX INFO: compiled from: Uri.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class UriKt {
    public static final Uri toUri(String str) {
        p.g(str, "<this>");
        Uri uri = Uri.parse(str);
        p.f(uri, "parse(this)");
        return uri;
    }

    public static final File toFile(Uri uri) {
        p.g(uri, "<this>");
        if (!p.b(uri.getScheme(), "file")) {
            throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
    }

    public static final Uri toUri(File file) {
        p.g(file, "<this>");
        Uri uriFromFile = Uri.fromFile(file);
        p.f(uriFromFile, "fromFile(this)");
        return uriFromFile;
    }
}
