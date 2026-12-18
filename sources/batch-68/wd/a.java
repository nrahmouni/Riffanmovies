package wd;

import android.net.Uri;
import io.bidmachine.media3.datasource.ByteArrayDataSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements ByteArrayDataSource.UriResolver {
    public final /* synthetic */ byte[] a;

    public /* synthetic */ a(byte[] bArr) {
        this.a = bArr;
    }

    public final byte[] resolve(Uri uri) {
        return ByteArrayDataSource.b(this.a, uri);
    }
}
