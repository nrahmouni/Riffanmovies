package com.unity3d.ads.core.extensions;

import java.io.File;
import java.util.LinkedList;
import wh.p;

/* JADX INFO: compiled from: FileExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class FileExtensionsKt {
    public static final long getDirectorySize(File file) {
        File[] fileArrListFiles;
        p.g(file, "<this>");
        long length = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(file);
        while (true) {
            if (!(!linkedList.isEmpty())) {
                return length;
            }
            File file2 = (File) linkedList.remove(0);
            if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null) {
                if (!(fileArrListFiles.length == 0)) {
                    for (File file3 : fileArrListFiles) {
                        if (file3.isDirectory()) {
                            p.f(file3, "child");
                            linkedList.add(file3);
                        } else {
                            length += file3.length();
                        }
                    }
                }
            }
        }
    }
}
