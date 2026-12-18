package il;

import java.beans.PropertyChangeSupport;
import java.util.Collection;

/* JADX INFO: compiled from: ServiceManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface j<T> {
    void a(a<T> aVar) throws Exception;

    PropertyChangeSupport b();

    Collection<tl.d> getCurrentState() throws Exception;

    T getImplementation();
}
