package io.bidmachine.util.network;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.net.URLConnection;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FileUriResponseProcessor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class FileUriResponseProcessor implements ResponseProcessor<Uri> {
    private final FileResponseProcessor fileResponseProcessor;

    public FileUriResponseProcessor(Context context, File file, File file2) {
        p.g(context, "context");
        p.g(file, "file");
        this.fileResponseProcessor = new FileResponseProcessor(context, file, file2);
    }

    /* JADX INFO: renamed from: process, reason: from bridge method before code generation */
    public Uri m4process(URLConnection uRLConnection) throws Throwable {
        p.g(uRLConnection, "urlConnection");
        return FileUtilsKt.toUri(this.fileResponseProcessor.process(uRLConnection));
    }

    public /* synthetic */ FileUriResponseProcessor(Context context, File file, File file2, int i, i iVar) {
        this(context, file, (i & 4) != 0 ? null : file2);
    }
}
