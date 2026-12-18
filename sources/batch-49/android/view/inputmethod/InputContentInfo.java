package android.view.inputmethod;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class InputContentInfo implements Parcelable {
    static {
        throw new NoClassDefFoundError();
    }

    public /* synthetic */ InputContentInfo(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
    }

    @NonNull
    public native /* synthetic */ Uri getContentUri();

    @NonNull
    public native /* synthetic */ ClipDescription getDescription();

    @Nullable
    public native /* synthetic */ Uri getLinkUri();

    public native /* synthetic */ void releasePermission();

    public native /* synthetic */ void requestPermission();
}
