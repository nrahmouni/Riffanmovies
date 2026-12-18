package com.unity3d.services.core.network.domain;

import java.io.File;
import kotlin.jvm.internal.FunctionReferenceImpl;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: CleanupDirectory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public /* synthetic */ class CleanupDirectory$invoke$cachedFiles$1 extends FunctionReferenceImpl implements l<File, Boolean> {
    public static final CleanupDirectory$invoke$cachedFiles$1 INSTANCE = new CleanupDirectory$invoke$cachedFiles$1();

    public CleanupDirectory$invoke$cachedFiles$1() {
        super(1, File.class, "isFile", "isFile()Z", 0);
    }

    public final Boolean invoke(File file) {
        p.g(file, "p0");
        return Boolean.valueOf(file.isFile());
    }
}
