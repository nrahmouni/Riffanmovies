package fm;

import em.e;
import java.util.Arrays;

/* JADX INFO: compiled from: VideoItem.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b extends a {
    public static final em.a.C0001a k = new em.a.C0001a("object.item.videoItem");

    public b(String str, String str2, String str3, String str4, e... eVarArr) {
        super(str, str2, str3, str4, k);
        if (eVarArr != null) {
            getResources().addAll(Arrays.asList(eVarArr));
        }
    }
}
