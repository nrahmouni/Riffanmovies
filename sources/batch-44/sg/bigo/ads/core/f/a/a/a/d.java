package sg.bigo.ads.core.f.a.a.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d implements sg.bigo.ads.core.f.a.a.d {

    @NonNull
    private final Node a;
    private final String b;
    private final int c;
    private final int d;
    private String g;
    private sg.bigo.ads.core.f.a.a.a h;
    private String i;
    private final List<sg.bigo.ads.core.f.a.a.g> e = new ArrayList();
    private final List<String> f = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<sg.bigo.ads.core.f.a.a.c> f39j = new ArrayList();

    public d(@NonNull Node node) {
        this.a = node;
        this.b = sg.bigo.ads.core.f.a.e(node, "id");
        this.c = sg.bigo.ads.core.f.a.d(node, "width").intValue();
        this.d = sg.bigo.ads.core.f.a.d(node, "height").intValue();
        g();
    }

    private void g() {
        List<Node> listB = sg.bigo.ads.core.f.a.b(this.a, "StaticResource", null, null);
        if (!k.a(listB)) {
            for (Node node : listB) {
                this.e.add(new g(sg.bigo.ads.core.f.a.e(node, "creativeType"), sg.bigo.ads.core.f.a.a(node)));
            }
        }
        List listB2 = sg.bigo.ads.core.f.a.b(this.a, "IFrameResource", null, null);
        if (!k.a(listB2)) {
            Iterator it = listB2.iterator();
            while (it.hasNext()) {
                this.e.add(new f(sg.bigo.ads.core.f.a.b((Node) it.next())));
            }
        }
        List listB3 = sg.bigo.ads.core.f.a.b(this.a, "HTMLResource", null, null);
        if (!k.a(listB3)) {
            Iterator it2 = listB3.iterator();
            while (it2.hasNext()) {
                this.e.add(new e(sg.bigo.ads.core.f.a.b((Node) it2.next())));
            }
        }
        Node nodeA = sg.bigo.ads.core.f.a.a(this.a, "AltText", null, null);
        if (nodeA != null) {
            this.g = sg.bigo.ads.core.f.a.b(nodeA);
        }
        Node nodeA2 = sg.bigo.ads.core.f.a.a(this.a, "AdParameters", null, null);
        if (nodeA2 != null) {
            this.h = new a(TextUtils.equals(sg.bigo.ads.core.f.a.e(nodeA2, "xmlEncoded"), "true"), sg.bigo.ads.core.f.a.b(nodeA2));
        }
        Node nodeA3 = sg.bigo.ads.core.f.a.a(this.a, "CompanionClickThrough", null, null);
        if (nodeA3 != null) {
            this.i = sg.bigo.ads.core.f.a.a(nodeA3);
        }
        List<Node> listB4 = sg.bigo.ads.core.f.a.b(this.a, "CompanionClickTracking", null, null);
        if (!k.a(listB4)) {
            for (Node node2 : listB4) {
                this.f39j.add(new c(sg.bigo.ads.core.f.a.e(node2, "id"), sg.bigo.ads.core.f.a.a(node2)));
            }
        }
        Node nodeA4 = sg.bigo.ads.core.f.a.a(this.a, "TrackingEvents", null, null);
        if (nodeA4 != null) {
            List listB5 = sg.bigo.ads.core.f.a.b(nodeA4, "Tracking", "event", Arrays.asList("creativeView"));
            if (k.a(listB5)) {
                return;
            }
            Iterator it3 = listB5.iterator();
            while (it3.hasNext()) {
                String strA = sg.bigo.ads.core.f.a.a((Node) it3.next());
                if (!TextUtils.isEmpty(strA)) {
                    this.f.add(strA);
                }
            }
        }
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    public final List<sg.bigo.ads.core.f.a.a.g> c() {
        return this.e;
    }

    public final String d() {
        return this.i;
    }

    public final List<sg.bigo.ads.core.f.a.a.c> e() {
        return this.f39j;
    }

    public final List<String> f() {
        return this.f;
    }
}
