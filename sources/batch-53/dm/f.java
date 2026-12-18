package dm;

import org.fourthline.cling.model.types.Datatype;

/* JADX INFO: compiled from: EventedValueString.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f extends b<String> {
    @Override // dm.b
    public Datatype b() {
        return Datatype.Builtin.STRING.getDatatype();
    }

    public f(String str) {
        super(str);
    }
}
