package hm;

import java.util.Map;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.support.shared.AbstractMap;

/* JADX INFO: compiled from: EventedValueChannelLoudness.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends dm.b<a> {
    public Map.Entry<String, String>[] a() {
        return new Map.Entry[]{new AbstractMap.SimpleEntry("val", new ul.c().i(((a) d()).b())), new AbstractMap.SimpleEntry("channel", ((a) d()).a().name())};
    }

    public Datatype b() {
        return null;
    }

    public e(a aVar) {
        super(aVar);
    }

    public String toString() {
        return ((a) d()).toString();
    }
}
