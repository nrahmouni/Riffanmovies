package okio.internal;

import fi.b0;
import fi.y;
import ih.h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import jh.t;
import jh.x;
import kotlin.Pair;
import kotlin.b;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Path;
import okio.Sink;
import okio.Source;
import vh.a;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ResourceFileSystem.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ResourceFileSystem extends FileSystem {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final Path ROOT = Path.Companion.get$default(Path.Companion, "/", false, 1, null);
    private final h roots$delegate;

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Path removeBase(Path path, Path path2) {
            p.g(path, "<this>");
            p.g(path2, "base");
            return getROOT().resolve(y.J(b0.B0(path.toString(), path2.toString()), '\\', '/', false, 4, null));
        }

        public final List<Pair<FileSystem, Path>> toClasspathRoots(ClassLoader classLoader) throws IOException {
            p.g(classLoader, "<this>");
            Enumeration<URL> resources = classLoader.getResources("");
            p.f(resources, "getResources(\"\")");
            ArrayList<URL> list = Collections.list(resources);
            p.f(list, "java.util.Collections.list(this)");
            ArrayList arrayList = new ArrayList();
            for (URL url : list) {
                Companion companion = ResourceFileSystem.Companion;
                p.f(url, "it");
                Pair<FileSystem, Path> fileRoot = companion.toFileRoot(url);
                if (fileRoot != null) {
                    arrayList.add(fileRoot);
                }
            }
            Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
            p.f(resources2, "getResources(\"META-INF/MANIFEST.MF\")");
            ArrayList<URL> list2 = Collections.list(resources2);
            p.f(list2, "java.util.Collections.list(this)");
            ArrayList arrayList2 = new ArrayList();
            for (URL url2 : list2) {
                Companion companion2 = ResourceFileSystem.Companion;
                p.f(url2, "it");
                Pair<FileSystem, Path> jarRoot = companion2.toJarRoot(url2);
                if (jarRoot != null) {
                    arrayList2.add(jarRoot);
                }
            }
            return jh.b0.n0(arrayList, arrayList2);
        }

        public final Pair<FileSystem, Path> toFileRoot(URL url) {
            p.g(url, "<this>");
            if (p.b(url.getProtocol(), "file")) {
                return ih.i.a(FileSystem.SYSTEM, Path.Companion.get$default(Path.Companion, new File(url.toURI()), false, 1, null));
            }
            return null;
        }

        public final Pair<FileSystem, Path> toJarRoot(URL url) {
            int iO0;
            p.g(url, "<this>");
            String string = url.toString();
            p.f(string, "toString()");
            if (!y.O(string, "jar:file:", false, 2, null) || (iO0 = b0.o0(string, "!", 0, false, 6, null)) == -1) {
                return null;
            }
            Path.Companion companion = Path.Companion;
            String strSubstring = string.substring(4, iO0);
            p.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return ih.i.a(ZipKt.openZip(Path.Companion.get$default(companion, new File(URI.create(strSubstring)), false, 1, null), FileSystem.SYSTEM, new l<ZipEntry, Boolean>() { // from class: okio.internal.ResourceFileSystem$Companion$toJarRoot$zip$1
                public final Boolean invoke(ZipEntry zipEntry) {
                    p.g(zipEntry, "entry");
                    return Boolean.valueOf(ResourceFileSystem.Companion.keepPath(zipEntry.getCanonicalPath()));
                }
            }), getROOT());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean keepPath(Path path) {
            return !y.z(path.name(), ".class", true);
        }

        public final Path getROOT() {
            return ResourceFileSystem.ROOT;
        }
    }

    public ResourceFileSystem(final ClassLoader classLoader, boolean z) {
        p.g(classLoader, "classLoader");
        this.roots$delegate = b.b(new a<List<? extends Pair<? extends FileSystem, ? extends Path>>>() { // from class: okio.internal.ResourceFileSystem$roots$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final List<Pair<FileSystem, Path>> invoke() {
                return ResourceFileSystem.Companion.toClasspathRoots(classLoader);
            }
        });
        if (z) {
            getRoots().size();
        }
    }

    private final Path canonicalizeInternal(Path path) {
        return ROOT.resolve(path, true);
    }

    private final List<Pair<FileSystem, Path>> getRoots() {
        return (List) this.roots$delegate.getValue();
    }

    public Sink appendingSink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        throw new IOException(this + " is read-only");
    }

    public void atomicMove(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        throw new IOException(this + " is read-only");
    }

    public Path canonicalize(Path path) {
        p.g(path, "path");
        return canonicalizeInternal(path);
    }

    public void createDirectory(Path path, boolean z) throws IOException {
        p.g(path, "dir");
        throw new IOException(this + " is read-only");
    }

    public void createSymlink(Path path, Path path2) throws IOException {
        p.g(path, "source");
        p.g(path2, "target");
        throw new IOException(this + " is read-only");
    }

    public void delete(Path path, boolean z) throws IOException {
        p.g(path, "path");
        throw new IOException(this + " is read-only");
    }

    public List<Path> list(Path path) throws FileNotFoundException {
        p.g(path, "dir");
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair<FileSystem, Path> pair : getRoots()) {
            FileSystem fileSystem = (FileSystem) pair.component1();
            Path path2 = (Path) pair.component2();
            try {
                List list = fileSystem.list(path2.resolve(relativePath));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Companion.keepPath((Path) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(t.r(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Companion.removeBase((Path) it.next(), path2));
                }
                x.w(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return jh.b0.B0(linkedHashSet);
        }
        throw new FileNotFoundException(p.p("file not found: ", path));
    }

    public List<Path> listOrNull(Path path) {
        p.g(path, "dir");
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Pair<FileSystem, Path>> it = getRoots().iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair<FileSystem, Path> next = it.next();
            FileSystem fileSystem = (FileSystem) next.component1();
            Path path2 = (Path) next.component2();
            List listListOrNull = fileSystem.listOrNull(path2.resolve(relativePath));
            if (listListOrNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOrNull) {
                    if (Companion.keepPath((Path) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(t.r(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Companion.removeBase((Path) it2.next(), path2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                x.w(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return jh.b0.B0(linkedHashSet);
        }
        return null;
    }

    public FileMetadata metadataOrNull(Path path) {
        p.g(path, "path");
        if (!Companion.keepPath(path)) {
            return null;
        }
        String relativePath = toRelativePath(path);
        for (Pair<FileSystem, Path> pair : getRoots()) {
            FileMetadata fileMetadataMetadataOrNull = ((FileSystem) pair.component1()).metadataOrNull(((Path) pair.component2()).resolve(relativePath));
            if (fileMetadataMetadataOrNull != null) {
                return fileMetadataMetadataOrNull;
            }
        }
        return null;
    }

    public FileHandle openReadOnly(Path path) throws FileNotFoundException {
        p.g(path, "file");
        if (!Companion.keepPath(path)) {
            throw new FileNotFoundException(p.p("file not found: ", path));
        }
        String relativePath = toRelativePath(path);
        for (Pair<FileSystem, Path> pair : getRoots()) {
            try {
                return ((FileSystem) pair.component1()).openReadOnly(((Path) pair.component2()).resolve(relativePath));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException(p.p("file not found: ", path));
    }

    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        p.g(path, "file");
        throw new IOException("resources are not writable");
    }

    public Sink sink(Path path, boolean z) throws IOException {
        p.g(path, "file");
        throw new IOException(this + " is read-only");
    }

    public Source source(Path path) throws FileNotFoundException {
        p.g(path, "file");
        if (!Companion.keepPath(path)) {
            throw new FileNotFoundException(p.p("file not found: ", path));
        }
        String relativePath = toRelativePath(path);
        for (Pair<FileSystem, Path> pair : getRoots()) {
            try {
                return ((FileSystem) pair.component1()).source(((Path) pair.component2()).resolve(relativePath));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException(p.p("file not found: ", path));
    }

    private final String toRelativePath(Path path) {
        return canonicalizeInternal(path).relativeTo(ROOT).toString();
    }
}
