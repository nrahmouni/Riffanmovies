package gh;

import java.util.Enumeration;

/* JADX INFO: compiled from: ServletConfig.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface j {
    String getInitParameter(String str);

    Enumeration<String> getInitParameterNames();

    k getServletContext();

    String getServletName();
}
