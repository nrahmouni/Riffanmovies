package android.view;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class ContentInfo implements Parcelable {
    static {
        throw new NoClassDefFoundError();
    }

    @NonNull
    public native /* synthetic */ ClipData getClip();

    @Nullable
    public native /* synthetic */ Bundle getExtras();

    public native /* synthetic */ int getFlags();

    @Nullable
    public native /* synthetic */ Uri getLinkUri();

    public native /* synthetic */ int getSource();
}
