package l6;

import java.util.List;

/* JADX INFO: compiled from: BitArrayBuilder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public static a6.a a(List<b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).c() == null) {
            size--;
        }
        a6.a aVar = new a6.a(size * 12);
        int i = 0;
        int iB = list.get(0).c().b();
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & iB) != 0) {
                aVar.q(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            b bVar = list.get(i3);
            int iB2 = bVar.b().b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & iB2) != 0) {
                    aVar.q(i);
                }
                i++;
            }
            if (bVar.c() != null) {
                int iB3 = bVar.c().b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & iB3) != 0) {
                        aVar.q(i);
                    }
                    i++;
                }
            }
        }
        return aVar;
    }
}
