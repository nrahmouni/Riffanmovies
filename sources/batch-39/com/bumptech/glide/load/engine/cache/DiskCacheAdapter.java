package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DiskCacheAdapter implements DiskCache {

    public static final class Factory implements DiskCache.Factory {
        public DiskCache build() {
            return new DiskCacheAdapter();
        }
    }

    public void clear() {
    }

    public void delete(Key key) {
    }

    public File get(Key key) {
        return null;
    }

    public void put(Key key, DiskCache.Writer writer) {
    }
}
