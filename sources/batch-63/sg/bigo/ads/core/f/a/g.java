package sg.bigo.ads.core.f.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g {
    public final List<sg.bigo.ads.core.f.a.a.b> a = new ArrayList();

    @NonNull
    public final Node b;

    public g(@NonNull Node node) {
        this.b = node;
    }

    @NonNull
    public final List<n> a() {
        ArrayList arrayList = new ArrayList();
        List<Node> listC = sg.bigo.ads.core.f.a.c(this.b, "Error");
        if (listC == null) {
            return arrayList;
        }
        Iterator<Node> it = listC.iterator();
        while (it.hasNext()) {
            String strA = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(strA)) {
                arrayList.add(new n(strA));
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<h> a(String... strArr) {
        List<Node> listC;
        ArrayList arrayList = new ArrayList();
        Node nodeA = sg.bigo.ads.core.f.a.a(this.b, "Creatives");
        if (nodeA == null || (listC = sg.bigo.ads.core.f.a.c(nodeA, "Creative")) == null) {
            return arrayList;
        }
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("Linear");
        if (!sg.bigo.ads.common.utils.k.a(strArr)) {
            linkedHashSet.addAll(Arrays.asList(strArr));
        }
        for (Node node : listC) {
            for (String str : linkedHashSet) {
                Node nodeA2 = sg.bigo.ads.core.f.a.a(node, str);
                if (nodeA2 != null) {
                    str.hashCode();
                    if (str.equals("Linear")) {
                        arrayList.add(new h(nodeA2));
                    } else if (str.equals("CompanionAds")) {
                        this.a.add(new sg.bigo.ads.core.f.a.a.a.b(nodeA2));
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<n> b() {
        List<Node> listB = sg.bigo.ads.core.f.a.b(this.b, "Impression", null, null);
        ArrayList arrayList = new ArrayList();
        if (listB == null) {
            return arrayList;
        }
        Iterator<Node> it = listB.iterator();
        while (it.hasNext()) {
            String strA = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(strA)) {
                arrayList.add(new n(strA));
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<n> c() {
        List<Node> listC;
        Node nodeA = sg.bigo.ads.core.f.a.a(this.b, "ViewableImpression", null, null);
        ArrayList arrayList = new ArrayList();
        if (nodeA == null || (listC = sg.bigo.ads.core.f.a.c(nodeA, "Viewable")) == null) {
            return arrayList;
        }
        Iterator<Node> it = listC.iterator();
        while (it.hasNext()) {
            String strA = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(strA)) {
                arrayList.add(new n(strA));
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<n> d() {
        List<Node> listC;
        Node nodeA = sg.bigo.ads.core.f.a.a(this.b, "ViewableImpression", null, null);
        ArrayList arrayList = new ArrayList();
        if (nodeA == null || (listC = sg.bigo.ads.core.f.a.c(nodeA, "NotViewable")) == null) {
            return arrayList;
        }
        Iterator<Node> it = listC.iterator();
        while (it.hasNext()) {
            String strA = sg.bigo.ads.core.f.a.a(it.next());
            if (!TextUtils.isEmpty(strA)) {
                arrayList.add(new n(strA));
            }
        }
        return arrayList;
    }

    public final int e() {
        String strB = sg.bigo.ads.core.f.a.b(this.b, "Expires");
        if (sg.bigo.ads.common.utils.q.a(strB)) {
            return 0;
        }
        try {
            return Integer.parseInt(strB);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @NonNull
    public final String f() {
        String strB = sg.bigo.ads.core.f.a.b(this.b, "AdTitle");
        return strB == null ? kf.b.ANONYMOUS_REGION_ID : strB;
    }

    @NonNull
    public final String g() {
        String strB = sg.bigo.ads.core.f.a.b(this.b, "Description");
        return strB == null ? kf.b.ANONYMOUS_REGION_ID : strB;
    }

    @NonNull
    public final String h() {
        String strB = sg.bigo.ads.core.f.a.b(this.b, "AdSystem");
        return strB == null ? kf.b.ANONYMOUS_REGION_ID : strB;
    }

    public final int i() {
        List<Node> listB;
        Node nodeA = sg.bigo.ads.core.f.a.a(this.b, "Extensions", null, null);
        if (nodeA != null && (listB = sg.bigo.ads.core.f.a.b(nodeA, "Extension", null, null)) != null && !listB.isEmpty()) {
            Iterator<Node> it = listB.iterator();
            while (it.hasNext()) {
                String strB = sg.bigo.ads.core.f.a.b(it.next(), "Mute");
                if (sg.bigo.ads.common.utils.q.b(strB)) {
                    return sg.bigo.ads.common.utils.q.a(strB, -1);
                }
            }
        }
        return -1;
    }

    @Nullable
    public final List<sg.bigo.ads.core.c.a> j() {
        List<Node> listB;
        List<Node> listC;
        Node namedItem;
        NodeList childNodes;
        String strTrim;
        NodeList childNodes2;
        String nodeValue;
        String nodeValue2;
        Node nodeA = sg.bigo.ads.core.f.a.a(this.b, "Extensions", null, null);
        if (nodeA == null || (listB = sg.bigo.ads.core.f.a.b(nodeA, "Extension", null, null)) == null || listB.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Node> it = listB.iterator();
        while (it.hasNext()) {
            Node nodeA2 = sg.bigo.ads.core.f.a.a(it.next(), "AdVerifications");
            if (nodeA2 != null && (listC = sg.bigo.ads.core.f.a.c(nodeA2, "Verification")) != null && !listC.isEmpty()) {
                for (Node node : listC) {
                    NamedNodeMap attributes = node.getAttributes();
                    if (attributes != null && (namedItem = attributes.getNamedItem("vendor")) != null) {
                        sg.bigo.ads.core.c.a aVar = new sg.bigo.ads.core.c.a();
                        aVar.b = namedItem.getNodeValue();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add("omid");
                        Node nodeA3 = sg.bigo.ads.core.f.a.a(node, "JavaScriptResource", "apiFramework", arrayList2);
                        if (nodeA3 != null && (childNodes = nodeA3.getChildNodes()) != null) {
                            int i = 0;
                            while (true) {
                                if (i >= childNodes.getLength()) {
                                    strTrim = kf.b.ANONYMOUS_REGION_ID;
                                    break;
                                }
                                Node nodeItem = childNodes.item(i);
                                if (nodeItem != null && (nodeValue2 = nodeItem.getNodeValue()) != null && nodeValue2.trim().startsWith("http")) {
                                    strTrim = nodeValue2.trim();
                                    break;
                                }
                                i++;
                            }
                            if (!strTrim.isEmpty()) {
                                aVar.a = strTrim;
                                Node nodeA4 = sg.bigo.ads.core.f.a.a(node, "VerificationParameters");
                                if (nodeA4 != null && (childNodes2 = nodeA4.getChildNodes()) != null) {
                                    for (int i2 = 0; i2 < childNodes2.getLength(); i2++) {
                                        Node nodeItem2 = childNodes2.item(i2);
                                        if (nodeItem2 != null && (nodeValue = nodeItem2.getNodeValue()) != null && nodeValue.trim().length() > 0) {
                                            aVar.c = nodeValue.trim();
                                            break;
                                        }
                                    }
                                }
                                arrayList.add(aVar);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
