package okio;

import ei.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.w;
import kotlin.sequences.SequencesKt___SequencesKt;
import vh.l;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: ForwardingFileSystem.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ForwardingFileSystem extends FileSystem {
    private final FileSystem delegate;

    public Path onPathParameter(Path path, String str, String str2) {
        p.g(path, "path");
        p.g(str, "functionName");
        p.g(str2, "parameterName");
        return path;
    }

    public Path onPathResult(Path path, String str) {
        p.g(path, "path");
        p.g(str, "functionName");
        return path;
    }

    public ForwardingFileSystem(FileSystem fileSystem) {
        p.g(fileSystem, "delegate");
        this.delegate = fileSystem;
    }

    public Sink appendingSink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        return this.delegate.appendingSink(onPathParameter(path, "appendingSink", "file"), z);
    }

    public void atomicMove(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        this.delegate.atomicMove(onPathParameter(path, "atomicMove", "source"), onPathParameter(path2, "atomicMove", "target"));
    }

    public Path canonicalize(Path path) throws IOException {
        p.g(path, "path");
        return onPathResult(this.delegate.canonicalize(onPathParameter(path, "canonicalize", "path")), "canonicalize");
    }

    public void createDirectory(Path path, boolean z) throws IOException {
        p.g(path, "dir");
        this.delegate.createDirectory(onPathParameter(path, "createDirectory", "dir"), z);
    }

    public void createSymlink(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        this.delegate.createSymlink(onPathParameter(path, "createSymlink", "source"), onPathParameter(path2, "createSymlink", "target"));
    }

    public final FileSystem delegate() {
        return this.delegate;
    }

    public void delete(Path path, boolean z) throws IOException {
        p.g(path, "path");
        this.delegate.delete(onPathParameter(path, "delete", "path"), z);
    }

    public List<Path> list(Path path) throws IOException {
        p.g(path, "dir");
        List list = this.delegate.list(onPathParameter(path, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "list"));
        }
        w.u(arrayList);
        return arrayList;
    }

    public List<Path> listOrNull(Path path) {
        p.g(path, "dir");
        List listListOrNull = this.delegate.listOrNull(onPathParameter(path, "listOrNull", "dir"));
        if (listListOrNull == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOrNull.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "listOrNull"));
        }
        w.u(arrayList);
        return arrayList;
    }

    public g<Path> listRecursively(Path path, boolean z) {
        p.g(path, "dir");
        return SequencesKt___SequencesKt.y(this.delegate.listRecursively(onPathParameter(path, "listRecursively", "dir"), z), new l<Path, Path>() { // from class: okio.ForwardingFileSystem.listRecursively.1
            {
                super(1);
            }

            public final Path invoke(Path path2) {
                p.g(path2, "it");
                return ForwardingFileSystem.this.onPathResult(path2, "listRecursively");
            }
        });
    }

    public FileMetadata metadataOrNull(Path path) throws IOException {
        p.g(path, "path");
        FileMetadata fileMetadataMetadataOrNull = this.delegate.metadataOrNull(onPathParameter(path, "metadataOrNull", "path"));
        if (fileMetadataMetadataOrNull == null) {
            return null;
        }
        return fileMetadataMetadataOrNull.getSymlinkTarget() == null ? fileMetadataMetadataOrNull : fileMetadataMetadataOrNull.copy((251 & 1) != 0 ? fileMetadataMetadataOrNull.isRegularFile : false, (251 & 2) != 0 ? fileMetadataMetadataOrNull.isDirectory : false, (251 & 4) != 0 ? fileMetadataMetadataOrNull.symlinkTarget : onPathResult(fileMetadataMetadataOrNull.getSymlinkTarget(), "metadataOrNull"), (251 & 8) != 0 ? fileMetadataMetadataOrNull.size : null, (251 & 16) != 0 ? fileMetadataMetadataOrNull.createdAtMillis : null, (251 & 32) != 0 ? fileMetadataMetadataOrNull.lastModifiedAtMillis : null, (251 & 64) != 0 ? fileMetadataMetadataOrNull.lastAccessedAtMillis : null, (251 & 128) != 0 ? fileMetadataMetadataOrNull.extras : null);
    }

    public FileHandle openReadOnly(Path path) throws IOException {
        p.g(path, "file");
        return this.delegate.openReadOnly(onPathParameter(path, "openReadOnly", "file"));
    }

    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        p.g(path, "file");
        return this.delegate.openReadWrite(onPathParameter(path, "openReadWrite", "file"), z, z2);
    }

    public Sink sink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        return this.delegate.sink(onPathParameter(path, "sink", "file"), z);
    }

    public Source source(Path path) throws IOException {
        p.g(path, "file");
        return this.delegate.source(onPathParameter(path, "source", "file"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) s.b(getClass()).f());
        sb.append('(');
        sb.append(this.delegate);
        sb.append(')');
        return sb.toString();
    }
}
