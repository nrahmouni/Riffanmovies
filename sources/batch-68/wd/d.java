package wd;

import io.bidmachine.media3.datasource.DataSourceBitmapLoader;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class d implements Callable {
    public final /* synthetic */ DataSourceBitmapLoader a;
    public final /* synthetic */ byte[] b;

    public /* synthetic */ d(DataSourceBitmapLoader dataSourceBitmapLoader, byte[] bArr) {
        this.a = dataSourceBitmapLoader;
        this.b = bArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return DataSourceBitmapLoader.a(this.a, this.b);
    }
}
