package android.graphics.fonts;

import android.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class FontFamily {

    public final /* synthetic */ class Builder {
        static {
            throw new NoClassDefFoundError();
        }

        public /* synthetic */ Builder(@NonNull Font font) {
        }

        @NonNull
        public native /* synthetic */ Builder addFont(@NonNull Font font);

        @NonNull
        public native /* synthetic */ FontFamily build();
    }

    static {
        throw new NoClassDefFoundError();
    }

    @NonNull
    public native /* synthetic */ Font getFont(int i);

    public native /* synthetic */ int getSize();
}
