package hm;

import java.util.Map;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.support.shared.AbstractMap;

/* JADX INFO: compiled from: EventedValueChannelMute.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f extends dm.b<b> {
    public Map.Entry<String, String>[] a() {
        return new Map.Entry[]{new AbstractMap.SimpleEntry("val", new ul.c().i(((b) d()).b())), new AbstractMap.SimpleEntry("channel", ((b) d()).a().name())};
    }

    public Datatype b() {
        return null;
    }

    public f(b bVar) {
        super(bVar);
    }

    public String toString() {
        return ((b) d()).toString();
    }
}
