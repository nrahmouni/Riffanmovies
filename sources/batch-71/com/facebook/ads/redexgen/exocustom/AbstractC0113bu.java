package com.facebook.ads.redexgen.exocustom;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0113bu {
    public static String[] A00 = {"M7M7680JiQXMJzeuHBUdBK3CqcsunIE3", "7YJQc0MEUr6fNb1HoLhvfznehf2fNPi1", "fqXve0BGHc", "EJDyhBK8ScH8NN0H4G45MCvGKFSIU6i3", "lE5hsHUrpnTpaSUAUiDOdKdDJm2EXpBt", "fXhWa5fzMs", "jGMjXmbPjJmsUXbAj46daPhZmilD9JtA", "gy7nSuWAyo"};
    public static final Map<String, WeakReference<C0112bt>> A01 = new HashMap();

    public static int A00() {
        Map<String, WeakReference<C0112bt>> map = A01;
        if (A00[4].charAt(3) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "KcOG1rzwVGm5OqslsWQoAqhkYEC7FRij";
        strArr[1] = "Dhj4Lprngz6YVn4AutwbBiUWJOZdaDii";
        return map.size();
    }

    public static C0112bt A01(dL dLVar, AbstractC0263hy abstractC0263hy, int i, InterfaceC0110br interfaceC0110br) {
        C0112bt c0112bt = new C0112bt(dLVar, abstractC0263hy, dLVar.A02().A0A(), i);
        c0112bt.A0b(interfaceC0110br);
        c0112bt.A0X();
        A01.put(abstractC0263hy.A17(), new WeakReference<>(c0112bt));
        return c0112bt;
    }

    public static C0112bt A02(String str) {
        WeakReference<C0112bt> weakReference = A01.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC0263hy abstractC0263hy, C0112bt c0112bt) {
        A01.put(abstractC0263hy.A17(), new WeakReference<>(c0112bt));
    }

    public static void A04(String str) {
        A01.remove(str);
    }
}
