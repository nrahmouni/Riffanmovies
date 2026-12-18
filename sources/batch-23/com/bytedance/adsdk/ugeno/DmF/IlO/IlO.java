package com.bytedance.adsdk.ugeno.DmF.IlO;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.Bc.tV;
import com.bytedance.adsdk.ugeno.Cc;
import com.bytedance.adsdk.ugeno.DmF.vCE.MY;
import com.bytedance.adsdk.ugeno.MY.EO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class IlO extends MY {
    private String Aw;
    private String BES;
    private String La;
    private com.bytedance.adsdk.ugeno.Bc.IlO.IlO NST;
    private boolean XvI;
    private int aP;
    private boolean ao;
    private int eDn;
    private String uF;

    public void MY() {
        super.MY();
        tV();
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setGravity(17);
    }

    private void tV() {
        if (TextUtils.isEmpty(this.BES)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setCompoundDrawables(null, null, null, null);
        if (!this.BES.startsWith("local://")) {
            Cc.IlO().MY().IlO(((EO) this).DmF, this.BES, new com.bytedance.adsdk.ugeno.IlO.IlO() { // from class: com.bytedance.adsdk.ugeno.DmF.IlO.IlO.1
                public void IlO(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    lEW.IlO(new Runnable() { // from class: com.bytedance.adsdk.ugeno.DmF.IlO.IlO.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            IlO.this.MY(new BitmapDrawable(((EO) IlO.this).MY.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String strReplace = this.BES.replace("local://", "");
            Context context = ((EO) this).MY;
            MY(lEW.IlO(context, tV.IlO(context, strReplace)));
        } catch (Throwable unused) {
        }
    }

    public IlO(Context context) {
        super(context);
        this.La = "row";
    }

    public void BS() {
        super.BS();
        if (this.ao) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setTextColor(this.aP);
        }
        if (this.XvI) {
            if (((EO) this).tf) {
                IlO(this.NST);
            } else {
                tV(this.eDn);
            }
        }
    }

    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        str.hashCode();
        switch (str) {
            case "direction":
                this.La = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.aP = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                this.ao = true;
                break;
            case "image":
                this.BES = str2;
                break;
            case "highlightImage":
                this.Aw = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.Bc.IlO.EO(str2)) {
                    ((EO) this).tf = true;
                    this.NST = com.bytedance.adsdk.ugeno.Bc.IlO.MY(str2);
                } else {
                    this.eDn = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                    ((EO) this).tf = false;
                }
                this.XvI = true;
                break;
            case "highlightBackgroundImage":
                this.uF = str2;
                break;
        }
    }

    public void ssS() {
        super.ssS();
        if (this.ao) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setTextColor(((MY) this).eeU);
        }
        if (this.XvI) {
            if (((EO) this).tf) {
                IlO(((EO) this).tN);
            } else {
                tV(((EO) this).DM);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void MY(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        String str = this.La;
        byte b = -1;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    b = 2;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    b = 1;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    b = 0;
                }
                break;
            case 113114:
                if (str.equals("row")) {
                    b = 3;
                }
                break;
        }
        if (b == 0) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            return;
        }
        if (b == 1) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (b != 2) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((EO) this).Cc).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
    }
}
