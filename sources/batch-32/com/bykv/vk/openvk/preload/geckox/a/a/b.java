package com.bykv.vk.openvk.preload.geckox.a.a;

import android.annotation.SuppressLint;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: CachePolicy.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@SuppressLint({"CI_StaticFieldLeak"})
public abstract class b {
    public static final b a = new d();
    public static final b b;
    public a c;
    public File d;
    public List<String> e;

    public abstract void a();

    static {
        new f();
        b = new e();
    }

    public void a(a aVar, File file, List<String> list) {
        this.c = aVar;
        this.d = file;
        this.e = list;
    }
}
