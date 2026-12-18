package dm;

import java.net.URI;
import java.util.logging.Logger;
import org.fourthline.cling.model.types.Datatype;

/* JADX INFO: compiled from: EventedValueURI.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g extends b<URI> {
    public static final Logger b = Logger.getLogger(g.class.getName());

    @Override // dm.b
    public Datatype b() {
        return Datatype.Builtin.URI.getDatatype();
    }

    public g(URI uri) {
        super(uri);
    }
}
