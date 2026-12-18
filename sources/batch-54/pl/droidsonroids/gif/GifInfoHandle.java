package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class GifInfoHandle {
    public volatile long a;

    public GifInfoHandle() {
    }

    private static native void bindSurface(long j4, Surface surface, long[] jArr);

    public static native int createTempNativeFileDescriptor() throws GifIOException;

    public static native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z) throws GifIOException;

    private static native void free(long j4);

    private static native long getAllocationByteCount(long j4);

    private static native int getCurrentFrameIndex(long j4);

    private static native int getCurrentLoop(long j4);

    private static native int getCurrentPosition(long j4);

    private static native int getDuration(long j4);

    private static native int getHeight(long j4);

    private static native int getLoopCount(long j4);

    private static native long getMetadataByteCount(long j4);

    private static native int getNativeErrorCode(long j4);

    private static native int getNumberOfFrames(long j4);

    private static native long[] getSavedState(long j4);

    private static native int getWidth(long j4);

    private static native boolean isOpaque(long j4);

    public static native long openByteArray(byte[] bArr) throws GifIOException;

    public static native long openDirectByteBuffer(ByteBuffer byteBuffer) throws GifIOException;

    public static native long openFile(String str) throws GifIOException;

    public static native long openNativeFileDescriptor(int i, long j4) throws GifIOException;

    public static native long openStream(InputStream inputStream) throws GifIOException;

    private static native void postUnbindSurface(long j4);

    private static native long renderFrame(long j4, Bitmap bitmap);

    private static native boolean reset(long j4);

    private static native long restoreRemainder(long j4);

    private static native int restoreSavedState(long j4, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j4);

    private static native void seekToTime(long j4, int i, Bitmap bitmap);

    private static native void setLoopCount(long j4, char c);

    private static native void setOptions(long j4, char c, boolean z);

    private static native void setSpeedFactor(long j4, float f);

    public void C(@FloatRange(from = 0.0d, fromInclusive = false) float f) {
        if (f <= 0.0f || Float.isNaN(f)) {
            throw new IllegalArgumentException("Speed factor is not positive");
        }
        if (f < 4.656613E-10f) {
            f = 4.656613E-10f;
        }
        synchronized (this) {
            setSpeedFactor(this.a, f);
        }
    }

    public synchronized long b() {
        return getAllocationByteCount(this.a);
    }

    public synchronized int c() {
        return getCurrentFrameIndex(this.a);
    }

    public synchronized int d() {
        return getCurrentLoop(this.a);
    }

    public synchronized int e() {
        return getCurrentPosition(this.a);
    }

    public synchronized int f() {
        return getDuration(this.a);
    }

    public synchronized int g() {
        return getHeight(this.a);
    }

    public synchronized int h() {
        return getLoopCount(this.a);
    }

    public synchronized long i() {
        return getMetadataByteCount(this.a);
    }

    public synchronized int j() {
        return getNativeErrorCode(this.a);
    }

    public synchronized int l() {
        return getNumberOfFrames(this.a);
    }

    public synchronized long[] m() {
        return getSavedState(this.a);
    }

    public synchronized int n() {
        return getWidth(this.a);
    }

    public synchronized boolean o() {
        return isOpaque(this.a);
    }

    public synchronized boolean p() {
        return this.a == 0;
    }

    public synchronized void s() {
        postUnbindSurface(this.a);
    }

    public synchronized void t() {
        free(this.a);
        this.a = 0L;
    }

    public synchronized long u(Bitmap bitmap) {
        return renderFrame(this.a, bitmap);
    }

    public synchronized boolean v() {
        return reset(this.a);
    }

    public synchronized long w() {
        return restoreRemainder(this.a);
    }

    public synchronized int x(long[] jArr, Bitmap bitmap) {
        return restoreSavedState(this.a, jArr, bitmap);
    }

    public synchronized void y() {
        saveRemainder(this.a);
    }

    public synchronized void z(@IntRange(from = 0, to = 2147483647L) int i, Bitmap bitmap) {
        seekToTime(this.a, i, bitmap);
    }

    public GifInfoHandle(FileDescriptor fileDescriptor) throws GifIOException {
        this.a = q(fileDescriptor, 0L, true);
    }

    public static long q(FileDescriptor fileDescriptor, long j4, boolean z) throws GifIOException {
        int iK;
        if (Build.VERSION.SDK_INT > 27) {
            try {
                iK = k(fileDescriptor, z);
            } catch (Exception e) {
                throw new GifIOException(GifError.OPEN_FAILED.errorCode, e.getMessage());
            }
        } else {
            iK = extractNativeFileDescriptor(fileDescriptor, z);
        }
        return openNativeFileDescriptor(iK, j4);
    }

    public void A(@IntRange(from = 0, to = 65535) int i) {
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException("Loop count of range <0, 65535>");
        }
        synchronized (this) {
            setLoopCount(this.a, (char) i);
        }
    }

    public void B(char c, boolean z) {
        setOptions(this.a, c, z);
    }

    public void a(Surface surface, long[] jArr) {
        bindSurface(this.a, surface, jArr);
    }

    static {
        h.a();
    }

    @RequiresApi(21)
    public static int k(FileDescriptor fileDescriptor, boolean z) throws GifIOException, ErrnoException {
        try {
            int iCreateTempNativeFileDescriptor = createTempNativeFileDescriptor();
            Os.dup2(fileDescriptor, iCreateTempNativeFileDescriptor);
            return iCreateTempNativeFileDescriptor;
        } finally {
            if (z) {
                Os.close(fileDescriptor);
            }
        }
    }

    public static GifInfoHandle r(ContentResolver contentResolver, Uri uri) throws IOException {
        if ("file".equals(uri.getScheme())) {
            return new GifInfoHandle(uri.getPath());
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return new GifInfoHandle(assetFileDescriptorOpenAssetFileDescriptor);
        }
        throw new IOException("Could not open AssetFileDescriptor for " + uri);
    }

    public void finalize() throws Throwable {
        try {
            t();
        } finally {
            super.finalize();
        }
    }

    public GifInfoHandle(byte[] bArr) throws GifIOException {
        this.a = openByteArray(bArr);
    }

    public GifInfoHandle(ByteBuffer byteBuffer) throws GifIOException {
        this.a = openDirectByteBuffer(byteBuffer);
    }

    public GifInfoHandle(String str) throws GifIOException {
        this.a = openFile(str);
    }

    public GifInfoHandle(InputStream inputStream) throws GifIOException {
        if (inputStream.markSupported()) {
            this.a = openStream(inputStream);
            return;
        }
        throw new IllegalArgumentException("InputStream does not support marking");
    }

    public GifInfoHandle(AssetFileDescriptor assetFileDescriptor) throws IOException {
        try {
            this.a = q(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), false);
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }
}
