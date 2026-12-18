package dm;

import java.lang.Enum;
import org.fourthline.cling.model.types.Datatype;

/* JADX INFO: compiled from: EventedValueEnumArray.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class d<E extends Enum> extends b<E[]> {
    @Override // dm.b
    public Datatype b() {
        return null;
    }

    public d(E[] eArr) {
        super(eArr);
    }

    @Override // dm.b
    public String toString() {
        return il.f.g(d());
    }
}
