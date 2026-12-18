package hh;

import gh.p;
import java.util.Enumeration;
import javax.servlet.http.Cookie;

/* JADX INFO: compiled from: HttpServletRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface a extends p {
    String e();

    String g();

    String getMethod();

    Cookie[] j();

    Enumeration<String> k();

    String l();

    String m(String str);

    String n();

    Enumeration<String> o(String str);

    e p(boolean z);

    StringBuffer r();

    String t();

    long u(String str);

    String v();
}
