package android.view;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class ContentInfo$Builder {
    static {
        throw new NoClassDefFoundError();
    }

    public /* synthetic */ ContentInfo$Builder(@NonNull ClipData clipData, int i) {
    }

    public /* synthetic */ ContentInfo$Builder(@NonNull ContentInfo contentInfo) {
    }

    @NonNull
    public native /* synthetic */ ContentInfo build();

    @NonNull
    public native /* synthetic */ ContentInfo$Builder setClip(@NonNull ClipData clipData);

    @NonNull
    public native /* synthetic */ ContentInfo$Builder setExtras(@Nullable Bundle bundle);

    @NonNull
    public native /* synthetic */ ContentInfo$Builder setFlags(int i);

    @NonNull
    public native /* synthetic */ ContentInfo$Builder setLinkUri(@Nullable Uri uri);

    @NonNull
    public native /* synthetic */ ContentInfo$Builder setSource(int i);
}
