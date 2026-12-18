package android.graphics;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class ImageDecoder implements AutoCloseable {
    static {
        throw new NoClassDefFoundError();
    }

    @NonNull
    public static native /* synthetic */ Source createSource(@NonNull File file);

    @NonNull
    public static native /* synthetic */ Source createSource(@NonNull ByteBuffer byteBuffer);

    @NonNull
    public static native /* synthetic */ Bitmap decodeBitmap(@NonNull Source source, @NonNull OnHeaderDecodedListener onHeaderDecodedListener) throws IOException;

    @NonNull
    public static native /* synthetic */ Drawable decodeDrawable(@NonNull Source source) throws IOException;

    @NonNull
    public static native /* synthetic */ Drawable decodeDrawable(@NonNull Source source, @NonNull OnHeaderDecodedListener onHeaderDecodedListener) throws IOException;

    public native /* synthetic */ void setAllocator(int i);

    public native /* synthetic */ void setMemorySizePolicy(int i);

    public native /* synthetic */ void setOnPartialImageListener(@Nullable OnPartialImageListener onPartialImageListener);

    public native /* synthetic */ void setTargetColorSpace(ColorSpace colorSpace);

    public native /* synthetic */ void setTargetSize(int i, int i2);
}
