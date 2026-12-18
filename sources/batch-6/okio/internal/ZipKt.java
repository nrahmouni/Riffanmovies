package okio.internal;

import fi.y;
import ih.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jh.b0;
import kotlin.jvm.internal.Ref;
import lh.a;
import okio.BufferedSource;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.ZipFileSystem;
import th.b;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: zip.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ZipKt {
    private static final int BIT_FLAG_ENCRYPTED = 1;
    private static final int BIT_FLAG_UNSUPPORTED_MASK = 1;
    private static final int CENTRAL_FILE_HEADER_SIGNATURE = 33639248;
    public static final int COMPRESSION_METHOD_DEFLATED = 8;
    public static final int COMPRESSION_METHOD_STORED = 0;
    private static final int END_OF_CENTRAL_DIRECTORY_SIGNATURE = 101010256;
    private static final int HEADER_ID_EXTENDED_TIMESTAMP = 21589;
    private static final int HEADER_ID_ZIP64_EXTENDED_INFO = 1;
    private static final int LOCAL_FILE_HEADER_SIGNATURE = 67324752;
    private static final long MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE = 4294967295L;
    private static final int ZIP64_EOCD_RECORD_SIGNATURE = 101075792;
    private static final int ZIP64_LOCATOR_SIGNATURE = 117853008;

    private static final Long dosDateTimeToEpochMillis(int i, int i2) {
        if (i2 == -1) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(((i >> 9) & 127) + 1980, ((i >> 5) & 15) - 1, i & 31, (i2 >> 11) & 31, (i2 >> 5) & 63, (i2 & 31) << 1);
        return Long.valueOf(gregorianCalendar.getTime().getTime());
    }

    public static final ZipFileSystem openZip(Path path, FileSystem fileSystem, l<? super ZipEntry, Boolean> lVar) throws IOException {
        p.g(path, "zipPath");
        p.g(fileSystem, "fileSystem");
        p.g(lVar, "predicate");
        FileHandle fileHandleOpenReadOnly = fileSystem.openReadOnly(path);
        long j = 0;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(FileHandle.source$default(fileHandleOpenReadOnly, 0L, 1, null));
            try {
                int intLe = bufferedSourceBuffer.readIntLe();
                if (intLe != LOCAL_FILE_HEADER_SIGNATURE) {
                    if (intLe == END_OF_CENTRAL_DIRECTORY_SIGNATURE) {
                        throw new IOException("unsupported zip: empty");
                    }
                    throw new IOException("not a zip: expected " + getHex(LOCAL_FILE_HEADER_SIGNATURE) + " but was " + getHex(intLe));
                }
                s sVar = s.a;
                b.a(bufferedSourceBuffer, null);
                long size = fileHandleOpenReadOnly.size() - ((long) 22);
                if (size < 0) {
                    throw new IOException(p.p("not a zip: size=", Long.valueOf(fileHandleOpenReadOnly.size())));
                }
                long jMax = Math.max(size - 65536, 0L);
                do {
                    BufferedSource bufferedSourceBuffer2 = Okio.buffer(fileHandleOpenReadOnly.source(size));
                    try {
                        if (bufferedSourceBuffer2.readIntLe() == END_OF_CENTRAL_DIRECTORY_SIGNATURE) {
                            EocdRecord eocdRecord = readEocdRecord(bufferedSourceBuffer2);
                            String utf8 = bufferedSourceBuffer2.readUtf8(eocdRecord.getCommentByteCount());
                            bufferedSourceBuffer2.close();
                            long j2 = size - ((long) 20);
                            if (j2 > 0) {
                                BufferedSource bufferedSourceBuffer3 = Okio.buffer(fileHandleOpenReadOnly.source(j2));
                                try {
                                    if (bufferedSourceBuffer3.readIntLe() == ZIP64_LOCATOR_SIGNATURE) {
                                        int intLe2 = bufferedSourceBuffer3.readIntLe();
                                        long longLe = bufferedSourceBuffer3.readLongLe();
                                        if (bufferedSourceBuffer3.readIntLe() != 1 || intLe2 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        BufferedSource bufferedSourceBuffer4 = Okio.buffer(fileHandleOpenReadOnly.source(longLe));
                                        try {
                                            int intLe3 = bufferedSourceBuffer4.readIntLe();
                                            if (intLe3 != ZIP64_EOCD_RECORD_SIGNATURE) {
                                                throw new IOException("bad zip: expected " + getHex(ZIP64_EOCD_RECORD_SIGNATURE) + " but was " + getHex(intLe3));
                                            }
                                            EocdRecord zip64EocdRecord = readZip64EocdRecord(bufferedSourceBuffer4, eocdRecord);
                                            s sVar2 = s.a;
                                            b.a(bufferedSourceBuffer4, null);
                                            eocdRecord = zip64EocdRecord;
                                        } catch (Throwable th2) {
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                b.a(bufferedSourceBuffer4, th2);
                                                throw th3;
                                            }
                                        }
                                        try {
                                            throw th;
                                        } catch (Throwable th4) {
                                            b.a(fileHandleOpenReadOnly, th);
                                            throw th4;
                                        }
                                    }
                                    s sVar3 = s.a;
                                    b.a(bufferedSourceBuffer3, null);
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        b.a(bufferedSourceBuffer3, th5);
                                        throw th6;
                                    }
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            BufferedSource bufferedSourceBuffer5 = Okio.buffer(fileHandleOpenReadOnly.source(eocdRecord.getCentralDirectoryOffset()));
                            try {
                                long entryCount = eocdRecord.getEntryCount();
                                if (0 < entryCount) {
                                    do {
                                        j++;
                                        ZipEntry entry = readEntry(bufferedSourceBuffer5);
                                        if (entry.getOffset() >= eocdRecord.getCentralDirectoryOffset()) {
                                            throw new IOException("bad zip: local file header offset >= central directory offset");
                                        }
                                        if (((Boolean) lVar.invoke(entry)).booleanValue()) {
                                            arrayList.add(entry);
                                        }
                                    } while (j < entryCount);
                                }
                                s sVar4 = s.a;
                                b.a(bufferedSourceBuffer5, null);
                                ZipFileSystem zipFileSystem = new ZipFileSystem(path, fileSystem, buildIndex(arrayList), utf8);
                                b.a(fileHandleOpenReadOnly, null);
                                return zipFileSystem;
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    b.a(bufferedSourceBuffer5, th7);
                                    throw th8;
                                }
                            }
                        }
                        bufferedSourceBuffer2.close();
                        size--;
                    } catch (Throwable th9) {
                        bufferedSourceBuffer2.close();
                        throw th9;
                    }
                } while (size >= jMax);
                throw new IOException("not a zip: end of central directory signature not found");
            } catch (Throwable th10) {
                try {
                    throw th10;
                } catch (Throwable th11) {
                    b.a(bufferedSourceBuffer, th10);
                    throw th11;
                }
            }
        } catch (Throwable th12) {
            try {
                throw th12;
            } catch (Throwable th13) {
                b.a(fileHandleOpenReadOnly, th12);
                throw th13;
            }
        }
    }

    private static final void readExtra(BufferedSource bufferedSource, int i, vh.p<? super Integer, ? super Long, s> pVar) throws IOException {
        long j = i;
        while (j != 0) {
            if (j < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int shortLe = bufferedSource.readShortLe() & 65535;
            long shortLe2 = ((long) bufferedSource.readShortLe()) & 65535;
            long j2 = j - ((long) 4);
            if (j2 < shortLe2) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            bufferedSource.require(shortLe2);
            long size = bufferedSource.getBuffer().size();
            pVar.invoke(Integer.valueOf(shortLe), Long.valueOf(shortLe2));
            long size2 = (bufferedSource.getBuffer().size() + shortLe2) - size;
            if (size2 < 0) {
                throw new IOException(p.p("unsupported zip: too many bytes processed for ", Integer.valueOf(shortLe)));
            }
            if (size2 > 0) {
                bufferedSource.getBuffer().skip(size2);
            }
            j = j2 - shortLe2;
        }
    }

    private static final Map<Path, ZipEntry> buildIndex(List<ZipEntry> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ZipEntry zipEntry : b0.v0(list, new Comparator() { // from class: okio.internal.ZipKt$buildIndex$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return a.a(((ZipEntry) t).getCanonicalPath(), ((ZipEntry) t2).getCanonicalPath());
            }
        })) {
            if (((ZipEntry) linkedHashMap.put(zipEntry.getCanonicalPath(), zipEntry)) == null) {
                while (true) {
                    Path pathParent = zipEntry.getCanonicalPath().parent();
                    if (pathParent == null) {
                        break;
                    }
                    ZipEntry zipEntry2 = (ZipEntry) linkedHashMap.get(pathParent);
                    if (zipEntry2 != null) {
                        zipEntry2.getChildren().add(zipEntry.getCanonicalPath());
                        break;
                    }
                    ZipEntry zipEntry3 = new ZipEntry(pathParent, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null);
                    linkedHashMap.put(pathParent, zipEntry3);
                    zipEntry3.getChildren().add(zipEntry.getCanonicalPath());
                    zipEntry = zipEntry3;
                }
            }
        }
        return linkedHashMap;
    }

    private static final String getHex(int i) {
        String string = Integer.toString(i, fi.a.a(16));
        p.f(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        return p.p("0x", string);
    }

    public static /* synthetic */ ZipFileSystem openZip$default(Path path, FileSystem fileSystem, l lVar, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            lVar = new l<ZipEntry, Boolean>() { // from class: okio.internal.ZipKt.openZip.1
                public final Boolean invoke(ZipEntry zipEntry) {
                    p.g(zipEntry, "it");
                    return Boolean.TRUE;
                }
            };
        }
        return openZip(path, fileSystem, lVar);
    }

    public static final ZipEntry readEntry(final BufferedSource bufferedSource) throws IOException {
        p.g(bufferedSource, "<this>");
        int intLe = bufferedSource.readIntLe();
        if (intLe != CENTRAL_FILE_HEADER_SIGNATURE) {
            throw new IOException("bad zip: expected " + getHex(CENTRAL_FILE_HEADER_SIGNATURE) + " but was " + getHex(intLe));
        }
        bufferedSource.skip(4L);
        int shortLe = bufferedSource.readShortLe() & 65535;
        if ((shortLe & 1) != 0) {
            throw new IOException(p.p("unsupported zip: general purpose bit flag=", getHex(shortLe)));
        }
        int shortLe2 = bufferedSource.readShortLe() & 65535;
        Long lDosDateTimeToEpochMillis = dosDateTimeToEpochMillis(bufferedSource.readShortLe() & 65535, bufferedSource.readShortLe() & 65535);
        long intLe2 = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        int shortLe3 = bufferedSource.readShortLe() & 65535;
        int shortLe4 = bufferedSource.readShortLe() & 65535;
        int shortLe5 = bufferedSource.readShortLe() & 65535;
        bufferedSource.skip(8L);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.element = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        String utf8 = bufferedSource.readUtf8(shortLe3);
        if (fi.b0.T(utf8, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j = longRef2.element == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE ? ((long) 8) + 0 : 0L;
        if (longRef.element == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
            j += (long) 8;
        }
        if (longRef3.element == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
            j += (long) 8;
        }
        final long j2 = j;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        readExtra(bufferedSource, shortLe4, new vh.p<Integer, Long, s>() { // from class: okio.internal.ZipKt.readEntry.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
                return s.a;
            }

            public final void invoke(int i, long j3) throws IOException {
                if (i == 1) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        throw new IOException("bad zip: zip64 extra repeated");
                    }
                    booleanRef2.element = true;
                    if (j3 < j2) {
                        throw new IOException("bad zip: zip64 extra too short");
                    }
                    Ref.LongRef longRef4 = longRef2;
                    long longLe = longRef4.element;
                    if (longLe == ZipKt.MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
                        longLe = bufferedSource.readLongLe();
                    }
                    longRef4.element = longLe;
                    Ref.LongRef longRef5 = longRef;
                    longRef5.element = longRef5.element == ZipKt.MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE ? bufferedSource.readLongLe() : 0L;
                    Ref.LongRef longRef6 = longRef3;
                    longRef6.element = longRef6.element == ZipKt.MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE ? bufferedSource.readLongLe() : 0L;
                }
            }
        });
        if (j2 <= 0 || booleanRef.element) {
            return new ZipEntry(Path.Companion.get$default(Path.Companion, "/", false, 1, null).resolve(utf8), y.A(utf8, "/", false, 2, null), bufferedSource.readUtf8(shortLe5), intLe2, longRef.element, longRef2.element, shortLe2, lDosDateTimeToEpochMillis, longRef3.element);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    public static final FileMetadata readLocalHeader(BufferedSource bufferedSource, FileMetadata fileMetadata) throws IOException {
        p.g(bufferedSource, "<this>");
        p.g(fileMetadata, "basicMetadata");
        FileMetadata orSkipLocalHeader = readOrSkipLocalHeader(bufferedSource, fileMetadata);
        p.d(orSkipLocalHeader);
        return orSkipLocalHeader;
    }

    private static final FileMetadata readOrSkipLocalHeader(final BufferedSource bufferedSource, FileMetadata fileMetadata) throws IOException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = fileMetadata == null ? null : fileMetadata.getLastModifiedAtMillis();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        int intLe = bufferedSource.readIntLe();
        if (intLe != LOCAL_FILE_HEADER_SIGNATURE) {
            throw new IOException("bad zip: expected " + getHex(LOCAL_FILE_HEADER_SIGNATURE) + " but was " + getHex(intLe));
        }
        bufferedSource.skip(2L);
        int shortLe = bufferedSource.readShortLe() & 65535;
        if ((shortLe & 1) != 0) {
            throw new IOException(p.p("unsupported zip: general purpose bit flag=", getHex(shortLe)));
        }
        bufferedSource.skip(18L);
        long shortLe2 = ((long) bufferedSource.readShortLe()) & 65535;
        int shortLe3 = bufferedSource.readShortLe() & 65535;
        bufferedSource.skip(shortLe2);
        if (fileMetadata == null) {
            bufferedSource.skip(shortLe3);
            return null;
        }
        readExtra(bufferedSource, shortLe3, new vh.p<Integer, Long, s>() { // from class: okio.internal.ZipKt.readOrSkipLocalHeader.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
                return s.a;
            }

            public final void invoke(int i, long j) throws IOException {
                if (i == ZipKt.HEADER_ID_EXTENDED_TIMESTAMP) {
                    if (j < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    int i2 = bufferedSource.readByte() & 255;
                    boolean z = (i2 & 1) == 1;
                    boolean z2 = (i2 & 2) == 2;
                    boolean z3 = (i2 & 4) == 4;
                    BufferedSource bufferedSource2 = bufferedSource;
                    long j2 = z ? 5L : 1L;
                    if (z2) {
                        j2 += 4;
                    }
                    if (z3) {
                        j2 += 4;
                    }
                    if (j < j2) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z) {
                        objectRef.element = Long.valueOf(((long) bufferedSource2.readIntLe()) * 1000);
                    }
                    if (z2) {
                        objectRef2.element = Long.valueOf(((long) bufferedSource.readIntLe()) * 1000);
                    }
                    if (z3) {
                        objectRef3.element = Long.valueOf(((long) bufferedSource.readIntLe()) * 1000);
                    }
                }
            }
        });
        return new FileMetadata(fileMetadata.isRegularFile(), fileMetadata.isDirectory(), null, fileMetadata.getSize(), (Long) objectRef3.element, (Long) objectRef.element, (Long) objectRef2.element, null, 128, null);
    }

    private static final EocdRecord readZip64EocdRecord(BufferedSource bufferedSource, EocdRecord eocdRecord) throws IOException {
        bufferedSource.skip(12L);
        int intLe = bufferedSource.readIntLe();
        int intLe2 = bufferedSource.readIntLe();
        long longLe = bufferedSource.readLongLe();
        if (longLe != bufferedSource.readLongLe() || intLe != 0 || intLe2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        bufferedSource.skip(8L);
        return new EocdRecord(longLe, bufferedSource.readLongLe(), eocdRecord.getCommentByteCount());
    }

    public static final void skipLocalHeader(BufferedSource bufferedSource) throws IOException {
        p.g(bufferedSource, "<this>");
        readOrSkipLocalHeader(bufferedSource, null);
    }

    private static final EocdRecord readEocdRecord(BufferedSource bufferedSource) throws IOException {
        int shortLe = bufferedSource.readShortLe() & 65535;
        int shortLe2 = bufferedSource.readShortLe() & 65535;
        long shortLe3 = bufferedSource.readShortLe() & 65535;
        if (shortLe3 == (bufferedSource.readShortLe() & 65535) && shortLe == 0 && shortLe2 == 0) {
            bufferedSource.skip(4L);
            return new EocdRecord(shortLe3, MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE & ((long) bufferedSource.readIntLe()), bufferedSource.readShortLe() & 65535);
        }
        throw new IOException("unsupported zip: spanned");
    }
}
