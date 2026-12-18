package okio;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.t;
import okio.internal._PathKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Path implements Comparable<Path> {
    public static final Companion Companion = new Companion(null);
    public static final String DIRECTORY_SEPARATOR;
    private final ByteString bytes;

    /* JADX INFO: compiled from: Path.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public static /* synthetic */ Path get$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.get(str, z);
        }

        public final Path get(File file) {
            p.g(file, "<this>");
            return get$default(this, file, false, 1, (Object) null);
        }

        public final Path get(String str) {
            p.g(str, "<this>");
            return get$default(this, str, false, 1, (Object) null);
        }

        public final Path get(String str, boolean z) {
            p.g(str, "<this>");
            return _PathKt.commonToPath(str, z);
        }

        @IgnoreJRERequirement
        public final Path get(java.nio.file.Path path) {
            p.g(path, "<this>");
            return get$default(this, path, false, 1, (Object) null);
        }

        public static /* synthetic */ Path get$default(Companion companion, File file, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.get(file, z);
        }

        public final Path get(File file, boolean z) {
            p.g(file, "<this>");
            String string = file.toString();
            p.f(string, "toString()");
            return get(string, z);
        }

        public static /* synthetic */ Path get$default(Companion companion, java.nio.file.Path path, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.get(path, z);
        }

        @IgnoreJRERequirement
        public final Path get(java.nio.file.Path path, boolean z) {
            p.g(path, "<this>");
            return get(path.toString(), z);
        }
    }

    public static final Path get(File file) {
        return Companion.get(file);
    }

    public static final Path get(File file, boolean z) {
        return Companion.get(file, z);
    }

    public static final Path get(String str) {
        return Companion.get(str);
    }

    public static final Path get(String str, boolean z) {
        return Companion.get(str, z);
    }

    @IgnoreJRERequirement
    public static final Path get(java.nio.file.Path path) {
        return Companion.get(path);
    }

    @IgnoreJRERequirement
    public static final Path get(java.nio.file.Path path, boolean z) {
        return Companion.get(path, z);
    }

    public static /* synthetic */ Path resolve$default(Path path, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return path.resolve(str, z);
    }

    public final Path resolve(Path path) {
        p.g(path, "child");
        return _PathKt.commonResolve(this, path, false);
    }

    static {
        String str = File.separator;
        p.f(str, "separator");
        DIRECTORY_SEPARATOR = str;
    }

    public Path(ByteString byteString) {
        p.g(byteString, "bytes");
        this.bytes = byteString;
    }

    public static /* synthetic */ Path resolve$default(Path path, ByteString byteString, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return path.resolve(byteString, z);
    }

    @Override // java.lang.Comparable
    public int compareTo(Path path) {
        p.g(path, "other");
        return getBytes$okio().compareTo(path.getBytes$okio());
    }

    public boolean equals(Object obj) {
        return (obj instanceof Path) && p.b(((Path) obj).getBytes$okio(), getBytes$okio());
    }

    public final ByteString getBytes$okio() {
        return this.bytes;
    }

    public final List<String> getSegments() {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = _PathKt.access$rootLength(this);
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < getBytes$okio().size() && getBytes$okio().getByte(iAccess$rootLength) == ((byte) 92)) {
            iAccess$rootLength++;
        }
        int size = getBytes$okio().size();
        if (iAccess$rootLength < size) {
            int i = iAccess$rootLength;
            while (true) {
                int i2 = iAccess$rootLength + 1;
                if (getBytes$okio().getByte(iAccess$rootLength) == ((byte) 47) || getBytes$okio().getByte(iAccess$rootLength) == ((byte) 92)) {
                    arrayList.add(getBytes$okio().substring(i, iAccess$rootLength));
                    i = i2;
                }
                if (i2 >= size) {
                    break;
                }
                iAccess$rootLength = i2;
            }
            iAccess$rootLength = i;
        }
        if (iAccess$rootLength < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(iAccess$rootLength, getBytes$okio().size()));
        }
        ArrayList arrayList2 = new ArrayList(t.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ByteString) it.next()).utf8());
        }
        return arrayList2;
    }

    public final List<ByteString> getSegmentsBytes() {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = _PathKt.access$rootLength(this);
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < getBytes$okio().size() && getBytes$okio().getByte(iAccess$rootLength) == ((byte) 92)) {
            iAccess$rootLength++;
        }
        int size = getBytes$okio().size();
        if (iAccess$rootLength < size) {
            int i = iAccess$rootLength;
            while (true) {
                int i2 = iAccess$rootLength + 1;
                if (getBytes$okio().getByte(iAccess$rootLength) == ((byte) 47) || getBytes$okio().getByte(iAccess$rootLength) == ((byte) 92)) {
                    arrayList.add(getBytes$okio().substring(i, iAccess$rootLength));
                    i = i2;
                }
                if (i2 >= size) {
                    break;
                }
                iAccess$rootLength = i2;
            }
            iAccess$rootLength = i;
        }
        if (iAccess$rootLength < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(iAccess$rootLength, getBytes$okio().size()));
        }
        return arrayList;
    }

    public final Path normalized() {
        return Companion.get(toString(), true);
    }

    public final Path relativeTo(Path path) {
        p.g(path, "other");
        if (!p.b(getRoot(), path.getRoot())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + path).toString());
        }
        List<ByteString> segmentsBytes = getSegmentsBytes();
        List<ByteString> segmentsBytes2 = path.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i = 0;
        while (i < iMin && p.b(segmentsBytes.get(i), segmentsBytes2.get(i))) {
            i++;
        }
        if (i == iMin && getBytes$okio().size() == path.getBytes$okio().size()) {
            return Companion.get$default(Companion, ".", false, 1, (Object) null);
        }
        if (!(segmentsBytes2.subList(i, segmentsBytes2.size()).indexOf(_PathKt.access$getDOT_DOT$p()) == -1)) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + path).toString());
        }
        Buffer buffer = new Buffer();
        ByteString byteStringAccess$getSlash = _PathKt.access$getSlash(path);
        if (byteStringAccess$getSlash == null && (byteStringAccess$getSlash = _PathKt.access$getSlash(this)) == null) {
            byteStringAccess$getSlash = _PathKt.access$toSlash(DIRECTORY_SEPARATOR);
        }
        int size = segmentsBytes2.size();
        if (i < size) {
            int i2 = i;
            do {
                i2++;
                buffer.write(_PathKt.access$getDOT_DOT$p());
                buffer.write(byteStringAccess$getSlash);
            } while (i2 < size);
        }
        int size2 = segmentsBytes.size();
        if (i < size2) {
            while (true) {
                int i3 = i + 1;
                buffer.write(segmentsBytes.get(i));
                buffer.write(byteStringAccess$getSlash);
                if (i3 >= size2) {
                    break;
                }
                i = i3;
            }
        }
        return _PathKt.toPath(buffer, false);
    }

    public final Path resolve(Path path, boolean z) {
        p.g(path, "child");
        return _PathKt.commonResolve(this, path, z);
    }

    public final File toFile() {
        return new File(toString());
    }

    public static /* synthetic */ Path resolve$default(Path path, Path path2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return path.resolve(path2, z);
    }

    public final Path getRoot() {
        int iAccess$rootLength = _PathKt.access$rootLength(this);
        if (iAccess$rootLength == -1) {
            return null;
        }
        return new Path(getBytes$okio().substring(0, iAccess$rootLength));
    }

    public int hashCode() {
        return getBytes$okio().hashCode();
    }

    public final boolean isAbsolute() {
        if (_PathKt.access$rootLength(this) != -1) {
            return true;
        }
        return false;
    }

    public final boolean isRelative() {
        if (_PathKt.access$rootLength(this) == -1) {
            return true;
        }
        return false;
    }

    public final boolean isRoot() {
        if (_PathKt.access$rootLength(this) == getBytes$okio().size()) {
            return true;
        }
        return false;
    }

    public final String name() {
        return nameBytes().utf8();
    }

    public final ByteString nameBytes() {
        int iAccess$getIndexOfLastSlash = _PathKt.access$getIndexOfLastSlash(this);
        if (iAccess$getIndexOfLastSlash != -1) {
            return ByteString.substring$default(getBytes$okio(), iAccess$getIndexOfLastSlash + 1, 0, 2, null);
        }
        if (volumeLetter() != null && getBytes$okio().size() == 2) {
            return ByteString.EMPTY;
        }
        return getBytes$okio();
    }

    public final Path parent() {
        Path path;
        if (p.b(getBytes$okio(), _PathKt.access$getDOT$p()) || p.b(getBytes$okio(), _PathKt.access$getSLASH$p()) || p.b(getBytes$okio(), _PathKt.access$getBACKSLASH$p()) || _PathKt.access$lastSegmentIsDotDot(this)) {
            return null;
        }
        int iAccess$getIndexOfLastSlash = _PathKt.access$getIndexOfLastSlash(this);
        if (iAccess$getIndexOfLastSlash == 2 && volumeLetter() != null) {
            if (getBytes$okio().size() == 3) {
                return null;
            }
            path = new Path(ByteString.substring$default(getBytes$okio(), 0, 3, 1, null));
        } else {
            if (iAccess$getIndexOfLastSlash == 1 && getBytes$okio().startsWith(_PathKt.access$getBACKSLASH$p())) {
                return null;
            }
            if (iAccess$getIndexOfLastSlash == -1 && volumeLetter() != null) {
                if (getBytes$okio().size() == 2) {
                    return null;
                }
                path = new Path(ByteString.substring$default(getBytes$okio(), 0, 2, 1, null));
            } else {
                if (iAccess$getIndexOfLastSlash == -1) {
                    return new Path(_PathKt.access$getDOT$p());
                }
                if (iAccess$getIndexOfLastSlash == 0) {
                    path = new Path(ByteString.substring$default(getBytes$okio(), 0, 1, 1, null));
                } else {
                    return new Path(ByteString.substring$default(getBytes$okio(), 0, iAccess$getIndexOfLastSlash, 1, null));
                }
            }
        }
        return path;
    }

    public final Path resolve(String str) {
        p.g(str, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().writeUtf8(str), false), false);
    }

    @IgnoreJRERequirement
    public final java.nio.file.Path toNioPath() {
        java.nio.file.Path path = Paths.get(toString(), new String[0]);
        p.f(path, "get(toString())");
        return path;
    }

    public String toString() {
        return getBytes$okio().utf8();
    }

    public final Character volumeLetter() {
        boolean z;
        boolean z3 = false;
        if (ByteString.indexOf$default(getBytes$okio(), _PathKt.access$getSLASH$p(), 0, 2, null) != -1 || getBytes$okio().size() < 2 || getBytes$okio().getByte(1) != ((byte) 58)) {
            return null;
        }
        char c = (char) getBytes$okio().getByte(0);
        if ('a' <= c && c <= 'z') {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if ('A' <= c && c <= 'Z') {
                z3 = true;
            }
            if (!z3) {
                return null;
            }
        }
        return Character.valueOf(c);
    }

    public final Path resolve(ByteString byteString) {
        p.g(byteString, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().write(byteString), false), false);
    }

    public final Path resolve(String str, boolean z) {
        p.g(str, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().writeUtf8(str), false), z);
    }

    public final Path resolve(ByteString byteString, boolean z) {
        p.g(byteString, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().write(byteString), false), z);
    }
}
