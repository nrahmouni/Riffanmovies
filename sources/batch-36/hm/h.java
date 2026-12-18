package hm;

import java.util.Map;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.support.shared.AbstractMap;
import ul.d0;

/* JADX INFO: compiled from: EventedValueChannelVolumeDB.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class h extends dm.b<d> {
    public Map.Entry<String, String>[] a() {
        return new Map.Entry[]{new AbstractMap.SimpleEntry("val", new d0().e(new org.fourthline.cling.model.types.d(((d) d()).b().intValue()))), new AbstractMap.SimpleEntry("channel", ((d) d()).a().name())};
    }

    public Datatype b() {
        return null;
    }

    public h(d dVar) {
        super(dVar);
    }

    public String toString() {
        return ((d) d()).toString();
    }
}
