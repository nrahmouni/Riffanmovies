package android.content.pm;

import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class SigningInfo implements Parcelable {
    static {
        throw new NoClassDefFoundError();
    }

    public native /* synthetic */ Signature[] getApkContentsSigners();

    public native /* synthetic */ Signature[] getSigningCertificateHistory();

    public native /* synthetic */ boolean hasMultipleSigners();
}
