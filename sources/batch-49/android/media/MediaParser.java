package android.media;

import android.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class MediaParser {
    static {
        throw new NoClassDefFoundError();
    }

    @NonNull
    public static native /* synthetic */ MediaParser create(@NonNull OutputConsumer outputConsumer, @NonNull String... strArr);

    @NonNull
    public static native /* synthetic */ MediaParser createByName(@NonNull String str, @NonNull OutputConsumer outputConsumer);

    public native /* synthetic */ boolean advance(@NonNull SeekableInputReader seekableInputReader) throws IOException;

    @NonNull
    public native /* synthetic */ String getParserName();

    public native /* synthetic */ void release();

    public native /* synthetic */ void seek(@NonNull SeekPoint seekPoint);

    @NonNull
    public native /* synthetic */ MediaParser setParameter(@NonNull String str, @NonNull Object obj);
}
