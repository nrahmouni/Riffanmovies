package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.redexgen.X.JU;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class b0 implements View.OnTouchListener {
    public static String[] A01 = {"Ag1edxGPmMygd2ZYlIUVji8noIaHMiLQ", "WBm6rd5teeEdNPvhq6Xy4yUZakZyqmkG", "ECfpblw4grbEX8THFPRM2kFRttXYDoHg", "puAZOL7My1RDIFuoQdQlIGU8uD74vctF", "rOVXccWrouvhHaM6oOMABT92DHzQ0mnK", "DC0vFQcYgsBFza3ppzX1spbq624HEpuf", "poJar2xzbFJI41pUq505BIfUZ51x22BX", "IrxdQF8UtoekkpFzNw9qcg8fTKi13Wor"};
    public final /* synthetic */ JU A00;

    public b0(JU ju) {
        this.A00 = ju;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getActionMasked();
        switch (action) {
            case 0:
                JU.A01(this.A00, motionEvent.getY());
                return true;
            case 1:
                float browserFinalY = motionEvent.getY();
                if (JU.A00(this.A00) >= browserFinalY) {
                    return true;
                }
                JU ju = this.A00;
                String[] strArr = A01;
                String str = strArr[6];
                String str2 = strArr[2];
                int iCharAt = str.charAt(3);
                int action2 = str2.charAt(3);
                if (iCharAt != action2) {
                    A01[3] = "IGAgl0ADkCINtDuAhI065JcG0AD0YiJn";
                    JU.A0e(ju, false);
                    return true;
                }
                throw new RuntimeException();
            default:
                return true;
        }
    }
}
