package io.bidmachine.media3.datasource;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.base.Suppliers;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BitmapLoader;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import k5.p;
import o5.i;
import o5.k;
import wd.c;
import wd.d;
import wd.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@UnstableApi
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final p<k> DEFAULT_EXECUTOR_SERVICE = Suppliers.a(new e());
    private final DataSource.Factory dataSourceFactory;
    private final k listeningExecutorService;

    @Nullable
    private final BitmapFactory.Options options;

    public DataSourceBitmapLoader(Context context) {
        this((k) Assertions.checkStateNotNull((k) DEFAULT_EXECUTOR_SERVICE.get()), new DefaultDataSource.Factory(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$decodeBitmap$1(byte[] bArr) throws Exception {
        return BitmapUtil.decode(bArr, bArr.length, this.options);
    }

    @Nullable
    public /* bridge */ /* synthetic */ i loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        return super.loadBitmapFromMetadata(mediaMetadata);
    }

    public DataSourceBitmapLoader(k kVar, DataSource.Factory factory) {
        this(kVar, factory, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$loadBitmap$2(Uri uri) throws Exception {
        return load(this.dataSourceFactory.createDataSource(), uri, this.options);
    }

    private static Bitmap load(DataSource dataSource, Uri uri, @Nullable BitmapFactory.Options options) throws IOException {
        try {
            dataSource.open(new DataSpec(uri));
            byte[] toEnd = DataSourceUtil.readToEnd(dataSource);
            return BitmapUtil.decode(toEnd, toEnd.length, options);
        } finally {
            dataSource.close();
        }
    }

    public i<Bitmap> decodeBitmap(byte[] bArr) {
        return this.listeningExecutorService.submit((Callable) new d(this, bArr));
    }

    public i<Bitmap> loadBitmap(Uri uri) {
        return this.listeningExecutorService.submit((Callable) new c(this, uri));
    }

    public DataSourceBitmapLoader(k kVar, DataSource.Factory factory, @Nullable BitmapFactory.Options options) {
        this.listeningExecutorService = kVar;
        this.dataSourceFactory = factory;
        this.options = options;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k lambda$static$0() {
        return com.google.common.util.concurrent.c.b(Executors.newSingleThreadExecutor());
    }

    public boolean supportsMimeType(String str) {
        return Util.isBitmapFactorySupportedMimeType(str);
    }
}
