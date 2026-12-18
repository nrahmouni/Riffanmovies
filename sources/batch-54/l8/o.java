package l8;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: SortUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class o {
    public static void e(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: l8.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return o.c((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    public static void f(List<LocalMedia> list) {
        Collections.sort(list, new Comparator() { // from class: l8.m
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return o.d((LocalMedia) obj, (LocalMedia) obj2);
            }
        });
    }

    public static /* synthetic */ int c(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.c() != null && localMediaFolder2.c() != null) {
            return Integer.compare(localMediaFolder2.g(), localMediaFolder.g());
        }
        return 0;
    }

    public static /* synthetic */ int d(LocalMedia localMedia, LocalMedia localMedia2) {
        return Long.compare(localMedia2.l(), localMedia.l());
    }
}
