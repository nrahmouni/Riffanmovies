package okio;

import ih.d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import jh.b0;
import okio.internal.FixedLengthSource;
import okio.internal.ZipEntry;
import okio.internal.ZipKt;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ZipFileSystem.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ZipFileSystem extends FileSystem {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final Path ROOT = Path.Companion.get$default(Path.Companion, "/", false, 1, null);
    private final String comment;
    private final Map<Path, ZipEntry> entries;
    private final FileSystem fileSystem;
    private final Path zipPath;

    public List<Path> list(Path path) throws IOException {
        p.g(path, "dir");
        List<Path> list = list(path, true);
        p.d(list);
        return list;
    }

    /* JADX INFO: compiled from: ZipFileSystem.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Path getROOT() {
            return ZipFileSystem.ROOT;
        }
    }

    public ZipFileSystem(Path path, FileSystem fileSystem, Map<Path, ZipEntry> map, String str) {
        p.g(path, "zipPath");
        p.g(fileSystem, "fileSystem");
        p.g(map, "entries");
        this.zipPath = path;
        this.fileSystem = fileSystem;
        this.entries = map;
        this.comment = str;
    }

    private final Path canonicalizeInternal(Path path) {
        return ROOT.resolve(path, true);
    }

    private final List<Path> list(Path path, boolean z) throws IOException {
        ZipEntry zipEntry = this.entries.get(canonicalizeInternal(path));
        if (zipEntry != null) {
            return b0.B0(zipEntry.getChildren());
        }
        if (z) {
            throw new IOException(p.p("not a directory: ", path));
        }
        return null;
    }

    public Sink appendingSink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        throw new IOException("zip file systems are read-only");
    }

    public void atomicMove(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        throw new IOException("zip file systems are read-only");
    }

    public Path canonicalize(Path path) {
        p.g(path, "path");
        return canonicalizeInternal(path);
    }

    public void createDirectory(Path path, boolean z) throws IOException {
        p.g(path, "dir");
        throw new IOException("zip file systems are read-only");
    }

    public void createSymlink(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        throw new IOException("zip file systems are read-only");
    }

    public void delete(Path path, boolean z) throws IOException {
        p.g(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    public List<Path> listOrNull(Path path) {
        p.g(path, "dir");
        return list(path, false);
    }

    public FileMetadata metadataOrNull(Path path) throws Throwable {
        BufferedSource bufferedSourceBuffer;
        p.g(path, "path");
        ZipEntry zipEntry = this.entries.get(canonicalizeInternal(path));
        Throwable th = null;
        if (zipEntry == null) {
            return null;
        }
        FileMetadata fileMetadata = new FileMetadata(!zipEntry.isDirectory(), zipEntry.isDirectory(), null, zipEntry.isDirectory() ? null : Long.valueOf(zipEntry.getSize()), null, zipEntry.getLastModifiedAtMillis(), null, null, 128, null);
        if (zipEntry.getOffset() == -1) {
            return fileMetadata;
        }
        FileHandle fileHandleOpenReadOnly = this.fileSystem.openReadOnly(this.zipPath);
        try {
            bufferedSourceBuffer = Okio.buffer(fileHandleOpenReadOnly.source(zipEntry.getOffset()));
        } catch (Throwable th2) {
            th = th2;
            bufferedSourceBuffer = null;
        }
        if (fileHandleOpenReadOnly != null) {
            try {
                fileHandleOpenReadOnly.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    d.a(th, th3);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        p.d(bufferedSourceBuffer);
        return ZipKt.readLocalHeader(bufferedSourceBuffer, fileMetadata);
    }

    public FileHandle openReadOnly(Path path) {
        p.g(path, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        p.g(path, "file");
        throw new IOException("zip entries are not writable");
    }

    public Sink sink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        throw new IOException("zip file systems are read-only");
    }

    public Source source(Path path) throws Throwable {
        BufferedSource bufferedSourceBuffer;
        p.g(path, "path");
        ZipEntry zipEntry = this.entries.get(canonicalizeInternal(path));
        if (zipEntry == null) {
            throw new FileNotFoundException(p.p("no such file: ", path));
        }
        FileHandle fileHandleOpenReadOnly = this.fileSystem.openReadOnly(this.zipPath);
        Throwable th = null;
        try {
            bufferedSourceBuffer = Okio.buffer(fileHandleOpenReadOnly.source(zipEntry.getOffset()));
        } catch (Throwable th2) {
            bufferedSourceBuffer = null;
            th = th2;
        }
        if (fileHandleOpenReadOnly != null) {
            try {
                fileHandleOpenReadOnly.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    d.a(th, th3);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        p.d(bufferedSourceBuffer);
        ZipKt.skipLocalHeader(bufferedSourceBuffer);
        return zipEntry.getCompressionMethod() == 0 ? new FixedLengthSource(bufferedSourceBuffer, zipEntry.getSize(), true) : new FixedLengthSource(new InflaterSource(new FixedLengthSource(bufferedSourceBuffer, zipEntry.getCompressedSize(), true), new Inflater(true)), zipEntry.getSize(), false);
    }
}
