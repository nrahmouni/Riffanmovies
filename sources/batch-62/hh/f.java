package hh;

import java.util.EventListener;
import javax.servlet.http.HttpSessionEvent;

/* JADX INFO: compiled from: HttpSessionActivationListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface f extends EventListener {
    void sessionDidActivate(HttpSessionEvent httpSessionEvent);

    void sessionWillPassivate(HttpSessionEvent httpSessionEvent);
}
