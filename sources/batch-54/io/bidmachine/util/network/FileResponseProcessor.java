package io.bidmachine.util.network;

import android.content.Context;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.io.InputStream;
import java.net.URLConnection;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FileResponseProcessor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FileResponseProcessor implements ResponseProcessor<File> {
    private final Context applicationContext;
    private final File file;
    private final File tempDir;

    public FileResponseProcessor(Context context, File file, File file2) {
        p.g(context, "context");
        p.g(file, "file");
        this.file = file;
        this.tempDir = file2;
        Context applicationContext = context.getApplicationContext();
        p.f(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
    }

    /* JADX INFO: renamed from: process, reason: from bridge method before code generation */
    public File m142process(URLConnection uRLConnection) throws Throwable {
        p.g(uRLConnection, "urlConnection");
        File cacheDir = this.tempDir;
        if (cacheDir == null) {
            cacheDir = this.applicationContext.getCacheDir();
        }
        if (cacheDir == null) {
            throw new IllegalStateException("Can't create temp file, temp dir is null".toString());
        }
        boolean z = true;
        File fileCreateTempFile$default = FileUtilsKt.createTempFile$default(cacheDir, null, 1, null);
        long contentLength = uRLConnection.getContentLength();
        try {
            InputStream inputStream = uRLConnection.getInputStream();
            p.f(inputStream, "urlConnection.getInputStream()");
            if (UtilsKt.readIntoFile(inputStream, fileCreateTempFile$default) != contentLength) {
                z = false;
            }
            if (!z) {
                throw new IllegalStateException("The downloaded file size does not match the stated size".toString());
            }
            if (!FileUtilsKt.renameToSafely(fileCreateTempFile$default, this.file) && !FileUtilsKt.hasContent(this.file)) {
                throw new IllegalStateException("Can't rename temp file".toString());
            }
            return this.file;
        } catch (Throwable th) {
            FileUtilsKt.deleteFile(fileCreateTempFile$default);
            throw th;
        }
    }

    public /* synthetic */ FileResponseProcessor(Context context, File file, File file2, int i, i iVar) {
        this(context, file, (i & 4) != 0 ? null : file2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FileResponseProcessor(Context context, File file) {
        this(context, file, null);
        p.g(context, "context");
        p.g(file, "file");
    }
}
