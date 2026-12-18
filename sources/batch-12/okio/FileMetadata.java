package okio;

import di.c;
import di.d;
import java.util.ArrayList;
import java.util.Map;
import jh.b0;
import kotlin.collections.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FileMetadata.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FileMetadata {
    private final Long createdAtMillis;
    private final Map<c<?>, Object> extras;
    private final boolean isDirectory;
    private final boolean isRegularFile;
    private final Long lastAccessedAtMillis;
    private final Long lastModifiedAtMillis;
    private final Long size;
    private final Path symlinkTarget;

    public FileMetadata() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    public FileMetadata(boolean z, boolean z2, Path path, Long l, Long l2, Long l3, Long l5, Map<c<?>, ? extends Object> map) {
        p.g(map, "extras");
        this.isRegularFile = z;
        this.isDirectory = z2;
        this.symlinkTarget = path;
        this.size = l;
        this.createdAtMillis = l2;
        this.lastModifiedAtMillis = l3;
        this.lastAccessedAtMillis = l5;
        this.extras = a.x(map);
    }

    public final FileMetadata copy(boolean z, boolean z2, Path path, Long l, Long l2, Long l3, Long l5, Map<c<?>, ? extends Object> map) {
        p.g(map, "extras");
        return new FileMetadata(z, z2, path, l, l2, l3, l5, map);
    }

    public final <T> T extra(c<? extends T> cVar) {
        p.g(cVar, "type");
        Object obj = this.extras.get(cVar);
        if (obj == null) {
            return null;
        }
        return (T) d.a(cVar, obj);
    }

    public final Long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public final Map<c<?>, Object> getExtras() {
        return this.extras;
    }

    public final Long getLastAccessedAtMillis() {
        return this.lastAccessedAtMillis;
    }

    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    public final Long getSize() {
        return this.size;
    }

    public final Path getSymlinkTarget() {
        return this.symlinkTarget;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isRegularFile() {
        return this.isRegularFile;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.isRegularFile) {
            arrayList.add("isRegularFile");
        }
        if (this.isDirectory) {
            arrayList.add("isDirectory");
        }
        Long l = this.size;
        if (l != null) {
            arrayList.add(p.p("byteCount=", l));
        }
        Long l2 = this.createdAtMillis;
        if (l2 != null) {
            arrayList.add(p.p("createdAt=", l2));
        }
        Long l3 = this.lastModifiedAtMillis;
        if (l3 != null) {
            arrayList.add(p.p("lastModifiedAt=", l3));
        }
        Long l5 = this.lastAccessedAtMillis;
        if (l5 != null) {
            arrayList.add(p.p("lastAccessedAt=", l5));
        }
        if (!this.extras.isEmpty()) {
            arrayList.add(p.p("extras=", this.extras));
        }
        return b0.f0(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public /* synthetic */ FileMetadata(boolean z, boolean z2, Path path, Long l, Long l2, Long l3, Long l5, Map map, int i, i iVar) {
        this((i & 1) != 0 ? false : z, (i & 2) == 0 ? z2 : false, (i & 4) != 0 ? null : path, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) == 0 ? l5 : null, (i & 128) != 0 ? a.h() : map);
    }
}
