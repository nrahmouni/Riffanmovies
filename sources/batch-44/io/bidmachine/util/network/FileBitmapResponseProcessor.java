package io.bidmachine.util.network;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import io.bidmachine.util.ImageUtilsKt;
import java.io.File;
import java.net.URLConnection;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FileBitmapResponseProcessor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class FileBitmapResponseProcessor implements ResponseProcessor<Bitmap> {
    private final BitmapFactory.Options bitmapFactoryOptions;
    private final FileResponseProcessor fileResponseProcessor;

    public FileBitmapResponseProcessor(Context context, File file, File file2, BitmapFactory.Options options) {
        p.g(context, "context");
        p.g(file, "file");
        p.g(options, "bitmapFactoryOptions");
        this.bitmapFactoryOptions = options;
        this.fileResponseProcessor = new FileResponseProcessor(context, file, file2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.bidmachine.util.network.ResponseProcessor
    public Bitmap process(URLConnection uRLConnection) throws Throwable {
        p.g(uRLConnection, "urlConnection");
        return ImageUtilsKt.decodeToBitmap(this.fileResponseProcessor.process(uRLConnection), this.bitmapFactoryOptions);
    }

    public /* synthetic */ FileBitmapResponseProcessor(Context context, File file, File file2, BitmapFactory.Options options, int i, i iVar) {
        this(context, file, (i & 4) != 0 ? null : file2, options);
    }
}
