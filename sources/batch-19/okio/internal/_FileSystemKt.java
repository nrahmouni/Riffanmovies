package okio.internal;

import ei.g;
import ei.i;
import ei.j;
import ih.s;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Source;
import vh.p;

/* JADX INFO: compiled from: -FileSystem.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class _FileSystemKt {

    /* JADX INFO: renamed from: okio.internal._FileSystemKt$collectRecursively$1, reason: invalid class name */
    /* JADX INFO: compiled from: -FileSystem.kt */
    @d(c = "okio.internal._FileSystemKt", f = "-FileSystem.kt", l = {113, 132, 142}, m = "collectRecursively")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return _FileSystemKt.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal._FileSystemKt$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: -FileSystem.kt */
    @d(c = "okio.internal._FileSystemKt$commonListRecursively$1", f = "-FileSystem.kt", l = {93}, m = "invokeSuspend")
    public static final class C00371 extends RestrictedSuspendLambda implements p<i<? super Path>, c<? super s>, Object> {
        public final /* synthetic */ Path $dir;
        public final /* synthetic */ boolean $followSymlinks;
        public final /* synthetic */ FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00371(Path path, FileSystem fileSystem, boolean z, c<? super C00371> cVar) {
            super(2, cVar);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            C00371 c00371 = new C00371(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, cVar);
            c00371.L$0 = obj;
            return c00371;
        }

        public final Object invoke(i<? super Path> iVar, c<? super s> cVar) {
            return ((C00371) create(iVar, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            i iVar;
            jh.i iVar2;
            Iterator it;
            Object objF = a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    it = (Iterator) this.L$2;
                    jh.i iVar3 = (jh.i) this.L$1;
                    i iVar4 = (i) this.L$0;
                    kotlin.c.b(obj);
                    iVar2 = iVar3;
                    iVar = iVar4;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                i iVar5 = (i) this.L$0;
                jh.i iVar6 = new jh.i();
                iVar6.addLast(this.$dir);
                iVar = iVar5;
                iVar2 = iVar6;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            }
            while (it.hasNext()) {
                Path path = (Path) it.next();
                FileSystem fileSystem = this.$this_commonListRecursively;
                boolean z = this.$followSymlinks;
                this.L$0 = iVar;
                this.L$1 = iVar2;
                this.L$2 = it;
                this.label = 1;
                if (_FileSystemKt.collectRecursively(iVar, fileSystem, iVar2, path, z, false, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ee */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:64:0x0131 */
    /* JADX WARN: Code duplicated, block: B:66:0x0144 */
    /* JADX WARN: Code duplicated, block: B:69:0x0148 */
    /* JADX WARN: Code duplicated, block: B:76:0x011d */
    /* JADX WARN: Code duplicated, block: B:78:? */
    /* JADX WARN: Code duplicated, block: B:7:0x001b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4, types: [ei.i] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [ei.i, ei.i<? super okio.Path>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v1, types: [ei.i] */
    public static final Object collectRecursively(i<? super Path> iVar, FileSystem fileSystem, jh.i<Path> iVar2, Path path, boolean z, boolean z2, c<? super s> cVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        jh.i<Path> iVar3;
        FileSystem fileSystem2;
        jh.i<Path> iVar4;
        boolean z3;
        ?? r12;
        boolean z4;
        FileSystem fileSystem3;
        ?? r13;
        FileSystem fileSystem4;
        Path path2;
        boolean z5;
        boolean z6;
        Iterator it;
        Path path3;
        boolean z7;
        Path path4 = path;
        boolean z8 = z2;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = a.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    boolean z9 = anonymousClass1.Z$1;
                    boolean z10 = anonymousClass1.Z$0;
                    Path path5 = (Path) anonymousClass1.L$3;
                    iVar4 = (jh.i) anonymousClass1.L$2;
                    fileSystem3 = (FileSystem) anonymousClass1.L$1;
                    i iVar5 = (i) anonymousClass1.L$0;
                    kotlin.c.b(obj);
                    z8 = z9;
                    z4 = z10;
                    path4 = path5;
                    r12 = iVar5;
                } else if (i2 == 2) {
                    z6 = anonymousClass1.Z$1;
                    z5 = anonymousClass1.Z$0;
                    it = (Iterator) anonymousClass1.L$4;
                    path2 = (Path) anonymousClass1.L$3;
                    iVar3 = (jh.i) anonymousClass1.L$2;
                    fileSystem4 = (FileSystem) anonymousClass1.L$1;
                    i iVar6 = (i) anonymousClass1.L$0;
                    kotlin.c.b(obj);
                    r13 = iVar6;
                    while (it.hasNext()) {
                        path3 = (Path) it.next();
                        if (z6) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        anonymousClass1.L$0 = r13;
                        anonymousClass1.L$1 = fileSystem4;
                        anonymousClass1.L$2 = iVar3;
                        anonymousClass1.L$3 = path2;
                        anonymousClass1.L$4 = it;
                        anonymousClass1.Z$0 = z5;
                        anonymousClass1.Z$1 = z6;
                        anonymousClass1.label = 2;
                        if (collectRecursively(r13, fileSystem4, iVar3, path3, z5, z7, anonymousClass1) == objF) {
                            return objF;
                        }
                    }
                    iVar3.removeLast();
                    z8 = z6;
                    path4 = path2;
                    r12 = r13;
                    if (z8) {
                        return s.a;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 3;
                    if (r12.a(path4, anonymousClass1) == objF) {
                        return objF;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.c.b(obj);
                }
                return s.a;
            }
            kotlin.c.b(obj);
            if (z8) {
                fileSystem2 = fileSystem;
                iVar4 = iVar2;
                z3 = z;
            } else {
                anonymousClass1.L$0 = iVar;
                fileSystem2 = fileSystem;
                anonymousClass1.L$1 = fileSystem2;
                iVar4 = iVar2;
                anonymousClass1.L$2 = iVar4;
                anonymousClass1.L$3 = path4;
                z3 = z;
                anonymousClass1.Z$0 = z3;
                anonymousClass1.Z$1 = z8;
                anonymousClass1.label = 1;
                if (iVar.a(path4, anonymousClass1) == objF) {
                    return objF;
                }
            }
            r12 = iVar;
            z4 = z3;
            fileSystem3 = fileSystem2;
            List listListOrNull = fileSystem3.listOrNull(path4);
            if (listListOrNull == null) {
                listListOrNull = jh.s.h();
            }
            if (!listListOrNull.isEmpty()) {
                Path path6 = path4;
                int i3 = 0;
                while (true) {
                    if (z4 && iVar4.contains(path6)) {
                        throw new IOException(wh.p.p("symlink cycle at ", path4));
                    }
                    Path pathSymlinkTarget = symlinkTarget(fileSystem3, path6);
                    if (pathSymlinkTarget != null) {
                        i3++;
                        path6 = pathSymlinkTarget;
                    } else if (z4 || i3 == 0) {
                        iVar4.addLast(path6);
                        try {
                            r13 = r12;
                            fileSystem4 = fileSystem3;
                            iVar3 = iVar4;
                            path2 = path4;
                            z5 = z4;
                            z6 = z8;
                            it = listListOrNull.iterator();
                            while (it.hasNext()) {
                                path3 = (Path) it.next();
                                if (z6) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                anonymousClass1.L$0 = r13;
                                anonymousClass1.L$1 = fileSystem4;
                                anonymousClass1.L$2 = iVar3;
                                anonymousClass1.L$3 = path2;
                                anonymousClass1.L$4 = it;
                                anonymousClass1.Z$0 = z5;
                                anonymousClass1.Z$1 = z6;
                                anonymousClass1.label = 2;
                                if (collectRecursively(r13, fileSystem4, iVar3, path3, z5, z7, anonymousClass1) == objF) {
                                    return objF;
                                }
                            }
                            iVar3.removeLast();
                            z8 = z6;
                            path4 = path2;
                            r12 = r13;
                        } catch (Throwable th2) {
                            th = th2;
                            iVar3 = iVar4;
                            iVar3.removeLast();
                            throw th;
                        }
                    }
                }
            }
            if (z8) {
                return s.a;
            }
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            if (r12.a(path4, anonymousClass1) == objF) {
                return objF;
            }
            return s.a;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final void commonCopy(FileSystem fileSystem, Path path, Path path2) throws Throwable {
        Long lValueOf;
        Throwable th;
        Long lValueOf2;
        wh.p.g(fileSystem, "<this>");
        wh.p.g(path, "source");
        wh.p.g(path2, "target");
        Source source = fileSystem.source(path);
        Throwable th2 = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path2));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source));
                th = null;
            } catch (Throwable th3) {
                th = th3;
                lValueOf2 = null;
            }
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th4) {
                    if (th == null) {
                        th = th4;
                    } else {
                        ih.d.a(th, th4);
                    }
                }
            }
            if (th != null) {
                throw th;
            }
            wh.p.d(lValueOf2);
            lValueOf = Long.valueOf(lValueOf2.longValue());
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th5) {
                    if (th2 == null) {
                        th2 = th5;
                    } else {
                        ih.d.a(th2, th5);
                    }
                }
            }
            if (th2 != null) {
                throw th2;
            }
            wh.p.d(lValueOf);
        } catch (Throwable th6) {
            th2 = th6;
            lValueOf = null;
        }
    }

    public static final void commonCreateDirectories(FileSystem fileSystem, Path path, boolean z) throws IOException {
        wh.p.g(fileSystem, "<this>");
        wh.p.g(path, "dir");
        jh.i iVar = new jh.i();
        for (Path pathParent = path; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            iVar.addFirst(pathParent);
        }
        if (z && iVar.isEmpty()) {
            throw new IOException(path + " already exist.");
        }
        Iterator it = iVar.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(FileSystem fileSystem, Path path, boolean z) throws IOException {
        wh.p.g(fileSystem, "<this>");
        wh.p.g(path, "fileOrDirectory");
        Iterator it = j.b(new _FileSystemKt$commonDeleteRecursively$sequence$1(fileSystem, path, null)).iterator();
        while (it.hasNext()) {
            fileSystem.delete((Path) it.next(), z && !it.hasNext());
        }
    }

    public static final boolean commonExists(FileSystem fileSystem, Path path) throws IOException {
        wh.p.g(fileSystem, "<this>");
        wh.p.g(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final g<Path> commonListRecursively(FileSystem fileSystem, Path path, boolean z) throws IOException {
        wh.p.g(fileSystem, "<this>");
        wh.p.g(path, "dir");
        return j.b(new C00371(path, fileSystem, z, null));
    }

    public static final FileMetadata commonMetadata(FileSystem fileSystem, Path path) throws IOException {
        wh.p.g(fileSystem, "<this>");
        wh.p.g(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException(wh.p.p("no such file: ", path));
    }

    public static final Path symlinkTarget(FileSystem fileSystem, Path path) throws IOException {
        wh.p.g(fileSystem, "<this>");
        wh.p.g(path, "path");
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        wh.p.d(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
