package hm;

import java.util.Map;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.support.shared.AbstractMap;
import ul.d0;

/* JADX INFO: compiled from: EventedValueChannelVolume.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g extends dm.b<c> {
    public Map.Entry<String, String>[] a() {
        return new Map.Entry[]{new AbstractMap.SimpleEntry("val", new d0().e(new org.fourthline.cling.model.types.d(((c) d()).b().intValue()))), new AbstractMap.SimpleEntry("channel", ((c) d()).a().name())};
    }

    public Datatype b() {
        return null;
    }

    public g(c cVar) {
        super(cVar);
    }

    public String toString() {
        return ((c) d()).toString();
    }
}
