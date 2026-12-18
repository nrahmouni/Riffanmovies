package com.bytedance.adsdk.ugeno.DmF.vCE;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.e;
import androidx.core.view.GravityCompat;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.MY.EO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY extends EO<IlO> {
    private int Aw;
    private int BC;
    private float BES;
    private float CQo;
    private float Fv;
    private float IRy;
    public String IlO;
    private float KS;
    private int La;
    private int NST;

    @Deprecated
    private float Os;

    @Deprecated
    private float QfH;
    private float XvI;

    @Deprecated
    private TextUtils.TruncateAt aP;
    private TextUtils.TruncateAt ao;
    private int eDn;
    public int eeU;
    private float qyG;
    private int uF;
    private boolean xJ;

    private void DmF() {
        float f = this.XvI;
        if (f <= 3.0f) {
            ((IlO) ((EO) this).Cc).setLineSpacing(0.0f, f);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(lEW.IlO(((EO) this).MY, (f - (this.BES * 1.2f)) / 2.0f));
            int paddingTop = ((IlO) ((EO) this).Cc).getPaddingTop() + iRound;
            int paddingBottom = ((IlO) ((EO) this).Cc).getPaddingBottom() + iRound;
            View view = ((EO) this).Cc;
            ((IlO) view).setPadding(((IlO) view).getPaddingLeft(), paddingTop, ((IlO) ((EO) this).Cc).getPaddingRight(), paddingBottom);
            ((IlO) ((EO) this).Cc).setLineHeight(Math.round(lEW.IlO(((EO) this).MY, this.XvI)));
        }
    }

    private void tV() {
        ((IlO) ((EO) this).Cc).setLineSpacing(0.0f, this.XvI);
    }

    public void Bc(String str) {
        this.IlO = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.IlO = "";
        }
        ((IlO) ((EO) this).Cc).setText(this.IlO);
    }

    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public IlO IlO() {
        IlO ilO = new IlO(((EO) this).MY);
        ilO.IlO(this);
        return ilO;
    }

    public void IlO(int i) {
        this.NST = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((IlO) ((EO) this).Cc).setPaintFlags(i);
    }

    public MY(Context context) {
        super(context);
        this.eeU = -16777216;
        this.BES = 12.0f;
        this.Aw = Integer.MAX_VALUE;
        this.eDn = GravityCompat.START;
        this.ao = TextUtils.TruncateAt.END;
        this.XvI = -1.0f;
        this.IRy = 400.0f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int EV(String str) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b = 0;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    b = 1;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    b = 2;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    b = 3;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    b = 4;
                }
                break;
        }
        switch (b) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 2:
            default:
                return 3;
            case 3:
                return 5;
            case 4:
                return 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035 */
    private int NV(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1178781136) {
            if (iHashCode != -1039745817) {
                if (iHashCode == 3029637 && str.equals("bold")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str.equals("normal")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("italic")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            return 1;
        }
        if (b != 1) {
            return 0;
        }
        return 2;
    }

    private TextUtils.TruncateAt lEW(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.aP = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.aP = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.aP = TextUtils.TruncateAt.START;
                break;
            default:
                this.aP = null;
                break;
        }
        return this.aP;
    }

    private int rp(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    public void MY() {
        super.MY();
        if (TextUtils.equals("null", this.IlO)) {
            this.IlO = "";
        }
        Bc(this.IlO);
        boolean z = true;
        ((IlO) ((EO) this).Cc).setTextSize(1, this.BES);
        ((IlO) ((EO) this).Cc).setTextColor(this.eeU);
        ((IlO) ((EO) this).Cc).setLines(this.uF);
        ((IlO) ((EO) this).Cc).setMaxLines(this.Aw);
        ((IlO) ((EO) this).Cc).setGravity(this.eDn);
        ((IlO) ((EO) this).Cc).setIncludeFontPadding(false);
        IlO(this.NST);
        if (oc()) {
            IlO(this.ao);
        } else {
            IlO(this.aP);
        }
        if (this.XvI > 0.0f) {
            if (oc()) {
                DmF();
            } else {
                tV();
            }
        }
        int i = Build.VERSION.SDK_INT;
        ((IlO) ((EO) this).Cc).setBreakStrategy(0);
        if (oc()) {
            if (this.xJ) {
                if (this.qyG <= 0.0f) {
                    this.qyG = 1.0E-5f;
                }
                ((IlO) ((EO) this).Cc).setShadowLayer(this.qyG, this.KS, this.CQo, this.BC);
            }
        } else {
            ((IlO) ((EO) this).Cc).setShadowLayer(this.qyG, this.QfH, this.Os, this.BC);
        }
        int i2 = this.La;
        if (i2 == 1) {
            ((IlO) ((EO) this).Cc).setTypeface(Typeface.DEFAULT, i2);
        } else if (i >= 28) {
            Typeface typeface = Typeface.DEFAULT;
            int i3 = (int) this.IRy;
            if (i2 != 2) {
                z = false;
            }
            ((IlO) ((EO) this).Cc).setTypeface(e.a(typeface, i3, z));
        } else if (this.IRy >= 500.0f) {
            ((IlO) ((EO) this).Cc).setTypeface(Typeface.DEFAULT, 1);
        }
        if (lEW.IlO(((EO) this).MY, this.BES) > 0.0f) {
            ((IlO) ((EO) this).Cc).setLetterSpacing(this.Fv / lEW.IlO(((EO) this).MY, this.BES));
        }
    }

    public void IlO(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((IlO) ((EO) this).Cc).setEllipsize(truncateAt);
    }

    public void IlO(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.IlO(str, str2);
        str.hashCode();
        switch (str) {
            case "shadowRadius":
            case "shadowBlur":
                this.qyG = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case "shadowColor":
                this.BC = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                this.xJ = true;
                break;
            case "shadowOffsetX":
                this.KS = lEW.IlO(((EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.CQo = lEW.IlO(((EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case "textAlign":
                this.eDn = EV(str2);
                break;
            case "textColor":
                this.eeU = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                break;
            case "textStyle":
                this.La = NV(str2);
                break;
            case "textSize":
                this.BES = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case "textDecoration":
                this.NST = rp(str2);
                break;
            case "shadowDx":
                this.QfH = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case "shadowDy":
                this.Os = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case "fontWeight":
                float fIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, -1.0f);
                this.IRy = fIlO;
                if (fIlO < 1.0f || fIlO > 1000.0f) {
                    this.IRy = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.XvI = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 1.0f);
                break;
            case "text":
                this.IlO = str2;
                break;
            case "lines":
                this.uF = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0);
                break;
            case "ellipsis":
                this.ao = DmF(str2);
                break;
            case "maxLines":
                int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, Integer.MAX_VALUE);
                this.Aw = iIlO > 0 ? iIlO : Integer.MAX_VALUE;
                break;
            case "ellipsize":
                this.aP = lEW(str2);
                break;
            case "letterSpacing":
                this.Fv = lEW.IlO(((EO) this).MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
        }
    }

    private TextUtils.TruncateAt DmF(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }
}
