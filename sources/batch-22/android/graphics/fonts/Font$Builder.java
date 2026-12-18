package android.graphics.fonts;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.res.Resources;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class Font$Builder {
    static {
        throw new NoClassDefFoundError();
    }

    public /* synthetic */ Font$Builder(@NonNull Resources resources, int i) {
    }

    public /* synthetic */ Font$Builder(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
    }

    @NonNull
    public native /* synthetic */ Font build() throws IOException;

    @NonNull
    public native /* synthetic */ Font$Builder setFontVariationSettings(@Nullable String str);

    @NonNull
    public native /* synthetic */ Font$Builder setSlant(int i);

    @NonNull
    public native /* synthetic */ Font$Builder setTtcIndex(int i);

    @NonNull
    public native /* synthetic */ Font$Builder setWeight(int i);
}
