package wd;

import android.net.Uri;
import io.bidmachine.media3.datasource.DataSourceBitmapLoader;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class c implements Callable {
    public final /* synthetic */ DataSourceBitmapLoader a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ c(DataSourceBitmapLoader dataSourceBitmapLoader, Uri uri) {
        this.a = dataSourceBitmapLoader;
        this.b = uri;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return DataSourceBitmapLoader.b(this.a, this.b);
    }
}
