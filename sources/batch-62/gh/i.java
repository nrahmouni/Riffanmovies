package gh;

import java.io.IOException;
import javax.servlet.ServletException;

/* JADX INFO: compiled from: Servlet.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface i {
    void destroy();

    void init(j jVar) throws ServletException;

    void service(p pVar, t tVar) throws ServletException, IOException;
}
