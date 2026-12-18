package hh;

import java.util.Enumeration;

/* JADX INFO: compiled from: HttpSession.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface e {
    void a(String str, Object obj);

    Enumeration<String> b();

    Object getAttribute(String str);

    String getId();

    void invalidate();

    void removeAttribute(String str);
}
