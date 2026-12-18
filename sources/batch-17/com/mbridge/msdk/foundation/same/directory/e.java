package com.mbridge.msdk.foundation.same.directory;

import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.r0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MBridgeDirManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class e {
    private static volatile e c;
    private final b a;
    private final ArrayList<a> b = new ArrayList<>();

    public static File a(c cVar) {
        try {
            if (b() == null || b().b == null || b().b.isEmpty()) {
                return null;
            }
            for (a aVar : b().b) {
                if (aVar.b.equals(cVar)) {
                    return aVar.a;
                }
            }
            return null;
        } catch (Throwable th) {
            o0.b("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    public static String b(c cVar) {
        File fileA = a(cVar);
        if (fileA != null) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: compiled from: MBridgeDirManager.java */
    public static final class a {
        public File a;
        public c b;

        public a(c cVar, File file) {
            this.b = cVar;
            this.a = file;
        }
    }

    private e(b bVar) {
        this.a = bVar;
    }

    public static synchronized e b() {
        if (c == null && com.mbridge.msdk.foundation.controller.c.m().d() != null) {
            r0.a(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        return c;
    }

    public static synchronized void a(b bVar) {
        if (c == null) {
            c = new e(bVar);
        }
    }

    public boolean a() {
        return a(this.a.a());
    }

    private boolean a(com.mbridge.msdk.foundation.same.directory.a aVar) {
        String strB;
        com.mbridge.msdk.foundation.same.directory.a aVarC = aVar.c();
        if (aVarC == null) {
            strB = aVar.b();
        } else {
            File fileA = a(aVarC.d());
            if (fileA == null) {
                return false;
            }
            strB = fileA.getAbsolutePath() + File.separator + aVar.b();
        }
        File file = new File(strB);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.b.add(new a(aVar.d(), file));
        List listA = aVar.a();
        if (listA != null) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                if (!a((com.mbridge.msdk.foundation.same.directory.a) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
