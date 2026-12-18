package com.ironsource;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import java.io.File;
import java.io.InputStream;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class li implements mi {
    private final t8 a;

    public li() {
        this(null, 1, null);
    }

    public li(t8 t8Var) {
        wh.p.g(t8Var, "connectionFactory");
        this.a = t8Var;
    }

    public /* synthetic */ li(t8 t8Var, int i, wh.i iVar) {
        this((i & 1) != 0 ? ha.a : t8Var);
    }

    private final Object b(String str) {
        Exception exc;
        File file = new File(str);
        if (file.exists()) {
            Drawable drawableCreateFromPath = Drawable.createFromPath(file.getPath());
            if (drawableCreateFromPath != null) {
                return Result.constructor-impl(drawableCreateFromPath);
            }
            Result.a aVar = Result.Companion;
            exc = new Exception("failed to create a drawable");
        } else {
            Result.a aVar2 = Result.Companion;
            exc = new Exception("file does not exists");
        }
        return Result.constructor-impl(kotlin.c.a(exc));
    }

    private final Object c(String str) {
        InputStream inputStreamA = this.a.a(str);
        try {
            Object objCreateFromStream = Drawable.createFromStream(inputStreamA, new File(str).getName());
            th.b.a(inputStreamA, null);
            if (objCreateFromStream == null) {
                Result.a aVar = Result.Companion;
                objCreateFromStream = kotlin.c.a(new Exception("failed to create a drawable"));
            }
            return Result.constructor-impl(objCreateFromStream);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                th.b.a(inputStreamA, th);
                throw th2;
            }
        }
    }

    private final boolean d(String str) {
        return URLUtil.isHttpsUrl(str);
    }

    @Override // com.ironsource.mi
    public Object a(String str) {
        wh.p.g(str, "url");
        try {
            return d(str) ? c(str) : b(str);
        } catch (Exception e) {
            n9.d().a(e);
            Result.a aVar = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(e));
        }
    }
}
