package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import jh.w;
import wh.p;

/* JADX INFO: compiled from: JvmSystemFileSystem.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class JvmSystemFileSystem extends FileSystem {
    public List<Path> list(Path path) throws IOException {
        p.g(path, "dir");
        List<Path> list = list(path, true);
        p.d(list);
        return list;
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    private final List<Path> list(Path path, boolean z) throws IOException {
        File file = path.toFile();
        String[] list = file.list();
        if (list == null) {
            if (!z) {
                return null;
            }
            if (file.exists()) {
                throw new IOException(p.p("failed to list ", path));
            }
            throw new FileNotFoundException(p.p("no such file: ", path));
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            p.f(str, "it");
            arrayList.add(path.resolve(str));
        }
        w.u(arrayList);
        return arrayList;
    }

    public Sink appendingSink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        if (z) {
            requireExist(path);
        }
        return Okio.sink(path.toFile(), true);
    }

    public void atomicMove(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        if (path.toFile().renameTo(path2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + path + " to " + path2);
    }

    public Path canonicalize(Path path) throws IOException {
        p.g(path, "path");
        File canonicalFile = path.toFile().getCanonicalFile();
        if (!canonicalFile.exists()) {
            throw new FileNotFoundException("no such file");
        }
        Path.Companion companion = Path.Companion;
        p.f(canonicalFile, "canonicalFile");
        return Path.Companion.get$default(companion, canonicalFile, false, 1, null);
    }

    public void createDirectory(Path path, boolean z) throws IOException {
        p.g(path, "dir");
        if (path.toFile().mkdir()) {
            return;
        }
        FileMetadata fileMetadataMetadataOrNull = metadataOrNull(path);
        boolean z2 = false;
        if (fileMetadataMetadataOrNull != null && fileMetadataMetadataOrNull.isDirectory()) {
            z2 = true;
        }
        if (!z2) {
            throw new IOException(p.p("failed to create directory: ", path));
        }
        if (z) {
            throw new IOException(path + " already exist.");
        }
    }

    public void createSymlink(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        throw new IOException("unsupported");
    }

    public void delete(Path path, boolean z) throws IOException {
        p.g(path, "path");
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException(p.p("failed to delete ", path));
        }
        if (z) {
            throw new FileNotFoundException(p.p("no such file: ", path));
        }
    }

    public List<Path> listOrNull(Path path) {
        p.g(path, "dir");
        return list(path, false);
    }

    public FileMetadata metadataOrNull(Path path) {
        p.g(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new FileMetadata(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
        }
        return null;
    }

    public FileHandle openReadOnly(Path path) {
        p.g(path, "file");
        return new JvmFileHandle(false, new RandomAccessFile(path.toFile(), "r"));
    }

    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        p.g(path, "file");
        if (!((z && z2) ? false : true)) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.".toString());
        }
        if (z) {
            requireCreate(path);
        }
        if (z2) {
            requireExist(path);
        }
        return new JvmFileHandle(true, new RandomAccessFile(path.toFile(), "rw"));
    }

    public Sink sink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        if (z) {
            requireCreate(path);
        }
        return Okio.sink$default(path.toFile(), false, 1, null);
    }

    public Source source(Path path) {
        p.g(path, "file");
        return Okio.source(path.toFile());
    }

    private final void requireCreate(Path path) throws IOException {
        if (!exists(path)) {
            return;
        }
        throw new IOException(path + " already exists.");
    }

    private final void requireExist(Path path) throws IOException {
        if (exists(path)) {
            return;
        }
        throw new IOException(path + " doesn't exist.");
    }
}
