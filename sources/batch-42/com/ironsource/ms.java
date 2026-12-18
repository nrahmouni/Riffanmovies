package com.ironsource;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ms {
    private final String a;
    private final List<String> b;
    private final boolean c;

    public ms(String str, List<String> list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    public /* synthetic */ ms(String str, List list, boolean z, int i, wh.i iVar) {
        this(str, list, (i & 4) != 0 ? false : z);
    }

    public final boolean a() {
        boolean z;
        boolean z2;
        if (this.c) {
            List<String> list = this.b;
            if (list == null) {
                return false;
            }
            if (!list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    String str = (String) it.next();
                    String str2 = this.a;
                    if (str2 != null && fi.y.O(str2, str, false, 2, null)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (!z2) {
                return false;
            }
        } else {
            List<String> list2 = this.b;
            if (list2 == null) {
                return false;
            }
            if (!list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    String str3 = (String) it2.next();
                    String str4 = this.a;
                    if (str4 != null && fi.b0.U(str4, str3, false, 2, null)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final String b() {
        return this.a;
    }
}
