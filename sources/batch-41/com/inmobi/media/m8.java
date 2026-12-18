package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m8 extends E7 {
    public int l;
    public final byte m;
    public String n;
    public ArrayList o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4, int i9, byte b, String str5, List list, p8 p8Var) {
        super(i, i2, i3, i4, i5, i6, i7, i8, "fill", str, str2, str3, str4, p8Var);
        wh.p.g(str, "borderStrokeStyle");
        wh.p.g(str2, "borderCornerStyle");
        wh.p.g(str3, "borderColor");
        wh.p.g(str4, "backgroundColor");
        wh.p.g(str5, "textColor");
        wh.p.g(list, "textStyles");
        this.l = i9;
        this.m = b;
        this.n = str5.length() == 0 ? "#ff000000" : str5;
        int iMin = Math.min(list.size(), 4);
        this.o = new ArrayList();
        for (int i10 = 0; i10 < iMin; i10++) {
            this.o.add(list.get(i10));
        }
    }

    public final String a() {
        String str = ((E7) this).j;
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
