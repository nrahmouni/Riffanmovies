package sg.bigo.ads.core.f.a.a.a;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements sg.bigo.ads.core.f.a.a.b {

    @NonNull
    private final Node a;
    private List<sg.bigo.ads.core.f.a.a.d> b;

    public b(@NonNull Node node) {
        this.a = node;
    }

    public final List<sg.bigo.ads.core.f.a.a.d> a() {
        if (this.b == null) {
            this.b = new ArrayList();
            Iterator it = sg.bigo.ads.core.f.a.c(this.a, "Companion").iterator();
            while (it.hasNext()) {
                this.b.add(new d((Node) it.next()));
            }
        }
        return this.b;
    }
}
