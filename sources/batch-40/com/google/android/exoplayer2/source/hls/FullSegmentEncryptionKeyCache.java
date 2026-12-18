package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import e5.a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class FullSegmentEncryptionKeyCache {
    public final LinkedHashMap<Uri, byte[]> a;

    @Nullable
    public byte[] a(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.a.get(uri);
    }

    @Nullable
    public byte[] b(Uri uri, byte[] bArr) {
        return this.a.put((Uri) a.e(uri), (byte[]) a.e(bArr));
    }

    @Nullable
    public byte[] c(Uri uri) {
        return this.a.remove(a.e(uri));
    }

    public FullSegmentEncryptionKeyCache(final int i) {
        this.a = new LinkedHashMap<Uri, byte[]>(i + 1, 1.0f, false) { // from class: com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
                if (size() > i) {
                    return true;
                }
                return false;
            }
        };
    }
}
