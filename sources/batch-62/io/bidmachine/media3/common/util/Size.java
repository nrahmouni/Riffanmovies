package io.bidmachine.media3.common.util;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public final class Size {
    public static final Size UNKNOWN = new Size(-1, -1);
    public static final Size ZERO = new Size(0, 0);
    private final int height;
    private final int width;

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.width == size.width && this.height == size.height;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i2 = this.height;
        int i4 = this.width;
        return i2 ^ ((i4 >>> 16) | (i4 << 16));
    }

    public String toString() {
        return this.width + "x" + this.height;
    }

    public Size(int i2, int i4) {
        boolean z;
        if ((i2 != -1 && i2 < 0) || (i4 != -1 && i4 < 0)) {
            z = false;
        } else {
            z = true;
        }
        Assertions.checkArgument(z);
        this.width = i2;
        this.height = i4;
    }
}
