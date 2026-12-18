package com.bykv.vk.openvk.preload.geckox.f.a;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: FileLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f252a;

    public abstract InputStream a(File file, String str) throws IOException;

    public abstract boolean b(File file, String str) throws IOException;

    public final InputStream a(String str) throws IOException {
        return a(this.f252a, str);
    }

    public final boolean b(String str) throws IOException {
        return b(this.f252a, str);
    }

    public a(File file) {
        this.f252a = file;
    }
}
