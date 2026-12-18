package xd;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.datasource.cache.CacheSpan;
import io.bidmachine.media3.datasource.cache.ContentMetadataMutations;
import io.bidmachine.media3.datasource.cache.DefaultContentMetadata;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: CachedContent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d {
    private static final String TAG = "CachedContent";
    private final TreeSet<h> cachedSpans;
    public final int id;
    public final String key;
    private final ArrayList<a> lockedRanges;
    private DefaultContentMetadata metadata;

    /* JADX INFO: compiled from: CachedContent.java */
    public static final class a {
        public final long length;
        public final long position;

        public boolean contains(long j, long j2) {
            long j3 = this.length;
            if (j3 == -1) {
                return j >= this.position;
            }
            if (j2 == -1) {
                return false;
            }
            long j4 = this.position;
            return j4 <= j && j + j2 <= j4 + j3;
        }

        public boolean intersects(long j, long j2) {
            long j3 = this.position;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.length;
            return j4 == -1 || j3 + j4 > j;
        }

        public a(long j, long j2) {
            this.position = j;
            this.length = j2;
        }
    }

    public d(int i, String str) {
        this(i, str, DefaultContentMetadata.EMPTY);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.id == dVar.id && this.key.equals(dVar.key) && this.cachedSpans.equals(dVar.cachedSpans) && this.metadata.equals(dVar.metadata);
    }

    public boolean isFullyLocked(long j, long j2) {
        for (int i = 0; i < this.lockedRanges.size(); i++) {
            if (this.lockedRanges.get(i).contains(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public boolean lockRange(long j, long j2) {
        for (int i = 0; i < this.lockedRanges.size(); i++) {
            if (this.lockedRanges.get(i).intersects(j, j2)) {
                return false;
            }
        }
        this.lockedRanges.add(new a(j, j2));
        return true;
    }

    public void unlockRange(long j) {
        for (int i = 0; i < this.lockedRanges.size(); i++) {
            if (this.lockedRanges.get(i).position == j) {
                this.lockedRanges.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public d(int i, String str, DefaultContentMetadata defaultContentMetadata) {
        this.id = i;
        this.key = str;
        this.metadata = defaultContentMetadata;
        this.cachedSpans = new TreeSet<>();
        this.lockedRanges = new ArrayList<>();
    }

    public void addSpan(h hVar) {
        this.cachedSpans.add(hVar);
    }

    public boolean applyMetadataMutations(ContentMetadataMutations contentMetadataMutations) {
        DefaultContentMetadata defaultContentMetadata = this.metadata;
        DefaultContentMetadata defaultContentMetadataCopyWithMutationsApplied = defaultContentMetadata.copyWithMutationsApplied(contentMetadataMutations);
        this.metadata = defaultContentMetadataCopyWithMutationsApplied;
        return !defaultContentMetadataCopyWithMutationsApplied.equals(defaultContentMetadata);
    }

    public long getCachedBytesLength(long j, long j2) {
        Assertions.checkArgument(j >= 0);
        Assertions.checkArgument(j2 >= 0);
        h span = getSpan(j, j2);
        if (span.isHoleSpan()) {
            return -Math.min(span.isOpenEnded() ? Long.MAX_VALUE : ((CacheSpan) span).length, j2);
        }
        long j3 = j + j2;
        long j4 = j3 >= 0 ? j3 : Long.MAX_VALUE;
        long jMax = ((CacheSpan) span).position + ((CacheSpan) span).length;
        if (jMax < j4) {
            for (h hVar : this.cachedSpans.tailSet(span, false)) {
                long j6 = ((CacheSpan) hVar).position;
                if (j6 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j6 + ((CacheSpan) hVar).length);
                if (jMax >= j4) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public DefaultContentMetadata getMetadata() {
        return this.metadata;
    }

    public h getSpan(long j, long j2) {
        h hVarCreateLookup = h.createLookup(this.key, j);
        h hVarFloor = this.cachedSpans.floor(hVarCreateLookup);
        if (hVarFloor != null && ((CacheSpan) hVarFloor).position + ((CacheSpan) hVarFloor).length > j) {
            return hVarFloor;
        }
        h hVarCeiling = this.cachedSpans.ceiling(hVarCreateLookup);
        if (hVarCeiling != null) {
            long j3 = ((CacheSpan) hVarCeiling).position - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return h.createHole(this.key, j, j2);
    }

    public TreeSet<h> getSpans() {
        return this.cachedSpans;
    }

    public int hashCode() {
        return (((this.id * 31) + this.key.hashCode()) * 31) + this.metadata.hashCode();
    }

    public boolean isEmpty() {
        return this.cachedSpans.isEmpty();
    }

    public boolean isFullyUnlocked() {
        return this.lockedRanges.isEmpty();
    }

    public boolean removeSpan(CacheSpan cacheSpan) {
        if (!this.cachedSpans.remove(cacheSpan)) {
            return false;
        }
        File file = cacheSpan.file;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public h setLastTouchTimestamp(h hVar, long j, boolean z) {
        Assertions.checkState(this.cachedSpans.remove(hVar));
        File file = (File) Assertions.checkNotNull(((CacheSpan) hVar).file);
        if (z) {
            File cacheFile = h.getCacheFile((File) Assertions.checkNotNull(file.getParentFile()), this.id, ((CacheSpan) hVar).position, j);
            if (file.renameTo(cacheFile)) {
                file = cacheFile;
            } else {
                Log.w(TAG, "Failed to rename " + file + " to " + cacheFile);
            }
        }
        h hVarCopyWithFileAndLastTouchTimestamp = hVar.copyWithFileAndLastTouchTimestamp(file, j);
        this.cachedSpans.add(hVarCopyWithFileAndLastTouchTimestamp);
        return hVarCopyWithFileAndLastTouchTimestamp;
    }
}
