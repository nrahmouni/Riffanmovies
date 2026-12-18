package okio.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.b0;
import jh.t;
import jh.x;
import okio.Buffer;
import okio.ByteString;
import okio.Path;
import wh.p;

/* JADX INFO: compiled from: -Path.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class _PathKt {
    private static final ByteString ANY_SLASH;
    private static final ByteString BACKSLASH;
    private static final ByteString DOT;
    private static final ByteString DOT_DOT;
    private static final ByteString SLASH;

    public static final Path commonResolve(Path path, String str, boolean z) {
        p.g(path, "<this>");
        p.g(str, "child");
        return commonResolve(path, toPath(new Buffer().writeUtf8(str), false), z);
    }

    private static /* synthetic */ void getANY_SLASH$annotations() {
    }

    private static /* synthetic */ void getBACKSLASH$annotations() {
    }

    private static /* synthetic */ void getDOT$annotations() {
    }

    private static /* synthetic */ void getDOT_DOT$annotations() {
    }

    private static /* synthetic */ void getSLASH$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteString toSlash(String str) {
        if (p.b(str, "/")) {
            return SLASH;
        }
        if (p.b(str, "\\")) {
            return BACKSLASH;
        }
        throw new IllegalArgumentException(p.p("not a directory separator: ", str));
    }

    static {
        ByteString.Companion companion = ByteString.Companion;
        SLASH = companion.encodeUtf8("/");
        BACKSLASH = companion.encodeUtf8("\\");
        ANY_SLASH = companion.encodeUtf8("/\\");
        DOT = companion.encodeUtf8(".");
        DOT_DOT = companion.encodeUtf8("..");
    }

    public static final int commonCompareTo(Path path, Path path2) {
        p.g(path, "<this>");
        p.g(path2, "other");
        return path.getBytes$okio().compareTo(path2.getBytes$okio());
    }

    public static final boolean commonEquals(Path path, Object obj) {
        p.g(path, "<this>");
        return (obj instanceof Path) && p.b(((Path) obj).getBytes$okio(), path.getBytes$okio());
    }

    public static final int commonHashCode(Path path) {
        p.g(path, "<this>");
        return path.getBytes$okio().hashCode();
    }

    public static final boolean commonIsAbsolute(Path path) {
        p.g(path, "<this>");
        return rootLength(path) != -1;
    }

    public static final boolean commonIsRelative(Path path) {
        p.g(path, "<this>");
        return rootLength(path) == -1;
    }

    public static final boolean commonIsRoot(Path path) {
        p.g(path, "<this>");
        return rootLength(path) == path.getBytes$okio().size();
    }

    public static final String commonName(Path path) {
        p.g(path, "<this>");
        return path.nameBytes().utf8();
    }

    public static final ByteString commonNameBytes(Path path) {
        p.g(path, "<this>");
        int indexOfLastSlash = getIndexOfLastSlash(path);
        if (indexOfLastSlash != -1) {
            return ByteString.substring$default(path.getBytes$okio(), indexOfLastSlash + 1, 0, 2, null);
        }
        return (path.volumeLetter() == null || path.getBytes$okio().size() != 2) ? path.getBytes$okio() : ByteString.EMPTY;
    }

    public static final Path commonNormalized(Path path) {
        p.g(path, "<this>");
        return Path.Companion.get(path.toString(), true);
    }

    public static final Path commonParent(Path path) {
        p.g(path, "<this>");
        if (p.b(path.getBytes$okio(), DOT) || p.b(path.getBytes$okio(), SLASH) || p.b(path.getBytes$okio(), BACKSLASH) || lastSegmentIsDotDot(path)) {
            return null;
        }
        int indexOfLastSlash = getIndexOfLastSlash(path);
        if (indexOfLastSlash == 2 && path.volumeLetter() != null) {
            if (path.getBytes$okio().size() == 3) {
                return null;
            }
            return new Path(ByteString.substring$default(path.getBytes$okio(), 0, 3, 1, null));
        }
        if (indexOfLastSlash == 1 && path.getBytes$okio().startsWith(BACKSLASH)) {
            return null;
        }
        if (indexOfLastSlash != -1 || path.volumeLetter() == null) {
            if (indexOfLastSlash == -1) {
                return new Path(DOT);
            }
            return indexOfLastSlash == 0 ? new Path(ByteString.substring$default(path.getBytes$okio(), 0, 1, 1, null)) : new Path(ByteString.substring$default(path.getBytes$okio(), 0, indexOfLastSlash, 1, null));
        }
        if (path.getBytes$okio().size() == 2) {
            return null;
        }
        return new Path(ByteString.substring$default(path.getBytes$okio(), 0, 2, 1, null));
    }

    public static final Path commonRelativeTo(Path path, Path path2) {
        p.g(path, "<this>");
        p.g(path2, "other");
        if (!p.b(path.getRoot(), path2.getRoot())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + path + " and " + path2).toString());
        }
        List segmentsBytes = path.getSegmentsBytes();
        List segmentsBytes2 = path2.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i = 0;
        while (i < iMin && p.b(segmentsBytes.get(i), segmentsBytes2.get(i))) {
            i++;
        }
        if (i == iMin && path.getBytes$okio().size() == path2.getBytes$okio().size()) {
            return Path.Companion.get$default(Path.Companion, ".", false, 1, null);
        }
        if (!(segmentsBytes2.subList(i, segmentsBytes2.size()).indexOf(DOT_DOT) == -1)) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + path + " and " + path2).toString());
        }
        Buffer buffer = new Buffer();
        ByteString slash = getSlash(path2);
        if (slash == null && (slash = getSlash(path)) == null) {
            slash = toSlash(Path.DIRECTORY_SEPARATOR);
        }
        int size = segmentsBytes2.size();
        if (i < size) {
            int i2 = i;
            do {
                i2++;
                buffer.write(DOT_DOT);
                buffer.write(slash);
            } while (i2 < size);
        }
        int size2 = segmentsBytes.size();
        if (i < size2) {
            while (true) {
                int i3 = i + 1;
                buffer.write((ByteString) segmentsBytes.get(i));
                buffer.write(slash);
                if (i3 >= size2) {
                    break;
                }
                i = i3;
            }
        }
        return toPath(buffer, false);
    }

    public static final Path commonRoot(Path path) {
        p.g(path, "<this>");
        int iRootLength = rootLength(path);
        if (iRootLength == -1) {
            return null;
        }
        return new Path(path.getBytes$okio().substring(0, iRootLength));
    }

    public static final List<String> commonSegments(Path path) {
        p.g(path, "<this>");
        ArrayList arrayList = new ArrayList();
        int iRootLength = rootLength(path);
        if (iRootLength == -1) {
            iRootLength = 0;
        } else if (iRootLength < path.getBytes$okio().size() && path.getBytes$okio().getByte(iRootLength) == ((byte) 92)) {
            iRootLength++;
        }
        int size = path.getBytes$okio().size();
        if (iRootLength < size) {
            int i = iRootLength;
            while (true) {
                int i2 = iRootLength + 1;
                if (path.getBytes$okio().getByte(iRootLength) == ((byte) 47) || path.getBytes$okio().getByte(iRootLength) == ((byte) 92)) {
                    arrayList.add(path.getBytes$okio().substring(i, iRootLength));
                    i = i2;
                }
                if (i2 >= size) {
                    break;
                }
                iRootLength = i2;
            }
            iRootLength = i;
        }
        if (iRootLength < path.getBytes$okio().size()) {
            arrayList.add(path.getBytes$okio().substring(iRootLength, path.getBytes$okio().size()));
        }
        ArrayList arrayList2 = new ArrayList(t.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ByteString) it.next()).utf8());
        }
        return arrayList2;
    }

    public static final List<ByteString> commonSegmentsBytes(Path path) {
        p.g(path, "<this>");
        ArrayList arrayList = new ArrayList();
        int iRootLength = rootLength(path);
        if (iRootLength == -1) {
            iRootLength = 0;
        } else if (iRootLength < path.getBytes$okio().size() && path.getBytes$okio().getByte(iRootLength) == ((byte) 92)) {
            iRootLength++;
        }
        int size = path.getBytes$okio().size();
        if (iRootLength < size) {
            int i = iRootLength;
            while (true) {
                int i2 = iRootLength + 1;
                if (path.getBytes$okio().getByte(iRootLength) == ((byte) 47) || path.getBytes$okio().getByte(iRootLength) == ((byte) 92)) {
                    arrayList.add(path.getBytes$okio().substring(i, iRootLength));
                    i = i2;
                }
                if (i2 >= size) {
                    break;
                }
                iRootLength = i2;
            }
            iRootLength = i;
        }
        if (iRootLength < path.getBytes$okio().size()) {
            arrayList.add(path.getBytes$okio().substring(iRootLength, path.getBytes$okio().size()));
        }
        return arrayList;
    }

    public static final Path commonToPath(String str, boolean z) {
        p.g(str, "<this>");
        return toPath(new Buffer().writeUtf8(str), z);
    }

    public static final String commonToString(Path path) {
        p.g(path, "<this>");
        return path.getBytes$okio().utf8();
    }

    public static final Character commonVolumeLetter(Path path) {
        p.g(path, "<this>");
        boolean z = false;
        if (ByteString.indexOf$default(path.getBytes$okio(), SLASH, 0, 2, null) != -1 || path.getBytes$okio().size() < 2 || path.getBytes$okio().getByte(1) != ((byte) 58)) {
            return null;
        }
        char c = (char) path.getBytes$okio().getByte(0);
        if (!('a' <= c && c <= 'z')) {
            if ('A' <= c && c <= 'Z') {
                z = true;
            }
            if (!z) {
                return null;
            }
        }
        return Character.valueOf(c);
    }

    private static final boolean startsWithVolumeLetterAndColon(Buffer buffer, ByteString byteString) {
        if (!p.b(byteString, BACKSLASH) || buffer.size() < 2 || buffer.getByte(1L) != ((byte) 58)) {
            return false;
        }
        char c = (char) buffer.getByte(0L);
        if (!('a' <= c && c <= 'z')) {
            if (!('A' <= c && c <= 'Z')) {
                return false;
            }
        }
        return true;
    }

    public static final Path toPath(Buffer buffer, boolean z) {
        ByteString byteString;
        ByteString byteString2;
        p.g(buffer, "<this>");
        Buffer buffer2 = new Buffer();
        int i = 0;
        ByteString slash = null;
        int i2 = 0;
        while (true) {
            if (!buffer.rangeEquals(0L, SLASH)) {
                byteString = BACKSLASH;
                if (!buffer.rangeEquals(0L, byteString)) {
                    break;
                }
            }
            byte b = buffer.readByte();
            if (slash == null) {
                slash = toSlash(b);
            }
            i2++;
        }
        boolean z2 = i2 >= 2 && p.b(slash, byteString);
        if (z2) {
            p.d(slash);
            buffer2.write(slash);
            buffer2.write(slash);
        } else if (i2 > 0) {
            p.d(slash);
            buffer2.write(slash);
        } else {
            long jIndexOfElement = buffer.indexOfElement(ANY_SLASH);
            if (slash == null) {
                slash = jIndexOfElement == -1 ? toSlash(Path.DIRECTORY_SEPARATOR) : toSlash(buffer.getByte(jIndexOfElement));
            }
            if (startsWithVolumeLetterAndColon(buffer, slash)) {
                if (jIndexOfElement == 2) {
                    buffer2.write(buffer, 3L);
                } else {
                    buffer2.write(buffer, 2L);
                }
            }
        }
        boolean z3 = buffer2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!buffer.exhausted()) {
            long jIndexOfElement2 = buffer.indexOfElement(ANY_SLASH);
            if (jIndexOfElement2 == -1) {
                byteString2 = buffer.readByteString();
            } else {
                byteString2 = buffer.readByteString(jIndexOfElement2);
                buffer.readByte();
            }
            ByteString byteString3 = DOT_DOT;
            if (p.b(byteString2, byteString3)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || p.b(b0.h0(arrayList), byteString3)))) {
                        arrayList.add(byteString2);
                    } else if (!z2 || arrayList.size() != 1) {
                        x.E(arrayList);
                    }
                }
            } else if (!p.b(byteString2, DOT) && !p.b(byteString2, ByteString.EMPTY)) {
                arrayList.add(byteString2);
            }
        }
        int size = arrayList.size();
        if (size > 0) {
            while (true) {
                int i3 = i + 1;
                if (i > 0) {
                    buffer2.write(slash);
                }
                buffer2.write((ByteString) arrayList.get(i));
                if (i3 >= size) {
                    break;
                }
                i = i3;
            }
        }
        if (buffer2.size() == 0) {
            buffer2.write(DOT);
        }
        return new Path(buffer2.readByteString());
    }

    public static final Path commonResolve(Path path, ByteString byteString, boolean z) {
        p.g(path, "<this>");
        p.g(byteString, "child");
        return commonResolve(path, toPath(new Buffer().write(byteString), false), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getIndexOfLastSlash(Path path) {
        int iLastIndexOf$default = ByteString.lastIndexOf$default(path.getBytes$okio(), SLASH, 0, 2, null);
        if (iLastIndexOf$default != -1) {
            return iLastIndexOf$default;
        }
        return ByteString.lastIndexOf$default(path.getBytes$okio(), BACKSLASH, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteString getSlash(Path path) {
        ByteString bytes$okio = path.getBytes$okio();
        ByteString byteString = SLASH;
        if (ByteString.indexOf$default(bytes$okio, byteString, 0, 2, null) == -1) {
            ByteString bytes$okio2 = path.getBytes$okio();
            ByteString byteString2 = BACKSLASH;
            if (ByteString.indexOf$default(bytes$okio2, byteString2, 0, 2, null) == -1) {
                return null;
            }
            return byteString2;
        }
        return byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lastSegmentIsDotDot(Path path) {
        if (!path.getBytes$okio().endsWith(DOT_DOT) || (path.getBytes$okio().size() != 2 && !path.getBytes$okio().rangeEquals(path.getBytes$okio().size() - 3, SLASH, 0, 1) && !path.getBytes$okio().rangeEquals(path.getBytes$okio().size() - 3, BACKSLASH, 0, 1))) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int rootLength(Path path) {
        boolean z;
        if (path.getBytes$okio().size() == 0) {
            return -1;
        }
        boolean z2 = false;
        if (path.getBytes$okio().getByte(0) == ((byte) 47)) {
            return 1;
        }
        byte b = (byte) 92;
        if (path.getBytes$okio().getByte(0) == b) {
            if (path.getBytes$okio().size() <= 2 || path.getBytes$okio().getByte(1) != b) {
                return 1;
            }
            int iIndexOf = path.getBytes$okio().indexOf(BACKSLASH, 2);
            if (iIndexOf == -1) {
                return path.getBytes$okio().size();
            }
            return iIndexOf;
        }
        if (path.getBytes$okio().size() <= 2 || path.getBytes$okio().getByte(1) != ((byte) 58) || path.getBytes$okio().getByte(2) != b) {
            return -1;
        }
        char c = (char) path.getBytes$okio().getByte(0);
        if ('a' <= c && c <= 'z') {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if ('A' <= c && c <= 'Z') {
                z2 = true;
            }
            if (!z2) {
                return -1;
            }
            return 3;
        }
        return 3;
    }

    private static final ByteString toSlash(byte b) {
        if (b == 47) {
            return SLASH;
        }
        if (b == 92) {
            return BACKSLASH;
        }
        throw new IllegalArgumentException(p.p("not a directory separator: ", Byte.valueOf(b)));
    }

    public static final Path commonResolve(Path path, Buffer buffer, boolean z) {
        p.g(path, "<this>");
        p.g(buffer, "child");
        return commonResolve(path, toPath(buffer, false), z);
    }

    public static final Path commonResolve(Path path, Path path2, boolean z) {
        p.g(path, "<this>");
        p.g(path2, "child");
        if (path2.isAbsolute() || path2.volumeLetter() != null) {
            return path2;
        }
        ByteString slash = getSlash(path);
        if (slash == null && (slash = getSlash(path2)) == null) {
            slash = toSlash(Path.DIRECTORY_SEPARATOR);
        }
        Buffer buffer = new Buffer();
        buffer.write(path.getBytes$okio());
        if (buffer.size() > 0) {
            buffer.write(slash);
        }
        buffer.write(path2.getBytes$okio());
        return toPath(buffer, z);
    }
}
