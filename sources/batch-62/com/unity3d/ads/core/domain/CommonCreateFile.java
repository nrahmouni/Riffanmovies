package com.unity3d.ads.core.domain;

import java.io.File;
import wh.p;

/* JADX INFO: compiled from: CommonCreateFile.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CommonCreateFile implements CreateFile {
    public File invoke(File file, String str) {
        p.g(file, "parent");
        p.g(str, "child");
        return new File(file, str);
    }

    public File invoke(String str) {
        p.g(str, "pathname");
        return new File(str);
    }
}
