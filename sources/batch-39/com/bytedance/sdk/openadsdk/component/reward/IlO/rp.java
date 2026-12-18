package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class rp {
    private boolean EO = true;
    public int IlO;
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO MY;
    private IlO tV;

    public static abstract class IlO implements View.OnLayoutChangeListener {
        private int IlO;
        private int MY;

        private IlO() {
        }

        public abstract void IlO(int i, int i2);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.IlO && i10 == this.MY) {
                return;
            }
            this.IlO = i9;
            this.MY = i10;
            IlO(i9, i10);
        }
    }

    public void MY(vSq vsq) {
        try {
            com.bytedance.sdk.openadsdk.activity.vCE vce = this.MY.ED;
            if (vce == null || vce.DmF <= 0) {
                final boolean z = true;
                final boolean z2 = this.EO && com.bytedance.sdk.openadsdk.core.cl.tV().nvX() == 1;
                if (!this.EO || !BS.EO(this.MY.BS)) {
                    z = false;
                }
                if (z || z2) {
                    if (this.tV == null) {
                        this.tV = new IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.2
                            public boolean IlO;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super();
                            }

                            @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.rp.IlO
                            public void IlO(int i, int i2) {
                                int iAbs;
                                float fIlO;
                                try {
                                    if (rp.this.MY.fdM == 2 && rp.this.MY.BS.getResources().getConfiguration().orientation == 2) {
                                        iAbs = Math.abs(BS.rp(rp.this.MY.BS) - rp.this.MY.BS.getWindow().getDecorView().getWidth());
                                    } else {
                                        iAbs = Math.abs(BS.EV(rp.this.MY.BS) - rp.this.MY.BS.getWindow().getDecorView().getHeight());
                                    }
                                    View decorView = rp.this.MY.BS.getWindow().getDecorView();
                                    int paddingLeft = decorView.getPaddingLeft();
                                    int paddingRight = decorView.getPaddingRight();
                                    int paddingBottom = decorView.getPaddingBottom();
                                    if (iAbs != 0) {
                                        if (this.IlO) {
                                            decorView.setPadding(paddingLeft, 0, paddingRight, paddingBottom);
                                            this.IlO = false;
                                            return;
                                        }
                                        return;
                                    }
                                    int paddingTop = decorView.getPaddingTop();
                                    if (rp.this.MY.fdM == 1 && rp.this.MY.BS.getResources().getConfiguration().orientation == 1) {
                                        fIlO = BS.IlO();
                                        paddingTop += (int) fIlO;
                                    } else if (rp.this.MY.fdM == 2 && rp.this.MY.BS.getResources().getConfiguration().orientation == 2) {
                                        if (z) {
                                            paddingLeft += (int) BS.IlO();
                                        }
                                        if (z2) {
                                            fIlO = BS.IlO();
                                            paddingTop += (int) fIlO;
                                        }
                                    }
                                    if (decorView.isAttachedToWindow()) {
                                        decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                                        this.IlO = true;
                                    }
                                    if (rp.this.MY.hL == 100.0f) {
                                        decorView.setBackgroundColor(-16777216);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        };
                    }
                    this.MY.BS.getWindow().getDecorView().addOnLayoutChangeListener(this.tV);
                }
                this.EO = false;
            }
        } catch (Exception unused) {
        }
    }

    private float Cc() {
        return BS.EO(this.MY.BS, BS.rp(this.MY.BS));
    }

    private void EO() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        ilO.hL = ilO.MY.La();
        if (26 != Build.VERSION.SDK_INT) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
            ilO2.fdM = ilO2.MY.BES();
        } else if (this.MY.BS.getResources().getConfiguration().orientation == 1) {
            this.MY.fdM = 1;
        } else {
            this.MY.fdM = 2;
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void tV() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO.fdM != 2) {
            IlO(ilO.BS, 1);
        } else if (ilO.nm) {
            IlO(ilO.BS, 8);
        } else {
            IlO(ilO.BS, 0);
        }
    }

    private float vCE() {
        return BS.EO(this.MY.BS, BS.EV(this.MY.BS));
    }

    public void IlO(vSq vsq) {
        if (vsq == null) {
            return;
        }
        vsq.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = rp.this.MY.BS.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    public rp(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        this.IlO = 0;
        this.MY = ilO;
        EO();
        if (ilO.IlO == 2) {
            return;
        }
        try {
            this.IlO = BS.EO(ilO.BS, BS.IlO());
            if (!ilO.BS.getWindow().hasFeature(1)) {
                ilO.BS.requestWindowFeature(1);
            }
            ilO.BS.getWindow().addFlags(16777344);
            if (ilO.fdM == 2 || !BS.EO(ilO.BS)) {
                ilO.BS.getWindow().addFlags(1024);
            }
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3 */
    public void IlO(boolean z) {
        float fMin;
        float fMax;
        int iMax;
        int iMax2;
        int i = Build.VERSION.SDK_INT;
        if (i != 26) {
            if (i == 27) {
                try {
                    tV();
                } catch (Throwable unused) {
                }
            } else {
                tV();
            }
        }
        float fCc = Cc();
        float fVCE = vCE();
        if (this.MY.fdM == 2) {
            fMin = Math.max(fCc, fVCE);
            fMax = Math.min(fCc, fVCE);
        } else {
            fMin = Math.min(fCc, fVCE);
            fMax = Math.max(fCc, fVCE);
        }
        Activity activity = this.MY.BS;
        int iEO = BS.EO(activity, BS.IlO());
        if (this.MY.fdM != 2) {
            if (BS.EO(activity)) {
                fMax -= iEO;
            }
        } else if (BS.EO(activity)) {
            fMin -= iEO;
        }
        if (z) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
            ilO.Jz = (int) fMin;
            ilO.wD = (int) fMax;
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
        int i2 = 20;
        int i3 = 0;
        if (ilO2.fdM != 2) {
            float f = ilO2.hL;
            if (f == 0.0f || f == 100.0f) {
                iMax = 0;
                iMax2 = 0;
                i2 = 0;
            } else {
                iMax2 = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                i3 = iMax2;
                iMax = 20;
            }
        } else {
            float f2 = ilO2.hL;
            if (f2 == 0.0f || f2 == 100.0f) {
                iMax = 0;
                iMax2 = 0;
                i2 = 0;
            } else {
                iMax = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * f2)) / 2.0f, 0.0f);
                iMax2 = 20;
                i3 = 20;
                i2 = iMax;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.MY;
        float f3 = i2;
        float f4 = iMax;
        ilO3.Jz = (int) ((fMin - f3) - f4);
        float f5 = i3;
        float f6 = iMax2;
        ilO3.wD = (int) ((fMax - f5) - f6);
        com.bytedance.sdk.openadsdk.activity.vCE vce = ilO3.ED;
        if (vce == null || vce.DmF <= 0) {
            activity.getWindow().getDecorView().setPadding(BS.MY(activity, f3), BS.MY(activity, f5), BS.MY(activity, f4), BS.MY(activity, f6));
        }
    }

    private float[] MY(int i) {
        float fVCE = vCE();
        float fCc = Cc();
        int i2 = this.MY.fdM;
        if ((i2 == 1) != (fVCE > fCc)) {
            float f = fVCE + fCc;
            fCc = f - fCc;
            fVCE = f - fCc;
        }
        if (i2 == 1) {
            fVCE -= i;
        } else {
            fCc -= i;
        }
        return new float[]{fCc, fVCE};
    }

    public void MY() {
        if (this.tV != null) {
            this.MY.BS.getWindow().getDecorView().removeOnLayoutChangeListener(this.tV);
            this.tV = null;
        }
    }

    public float[] IlO(int i) {
        float[] fArrMY = new float[2];
        Activity activity = this.MY.BS;
        View decorView = activity.getWindow().getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35 && this.MY.MY.La() == 100.0f) {
            fArrMY[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArrMY[1] = decorView.getHeight() - decorView.getPaddingTop();
        } else {
            fArrMY[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArrMY[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        }
        fArrMY[0] = BS.EO(activity, fArrMY[0]);
        float fEO = BS.EO(activity, fArrMY[1]);
        fArrMY[1] = fEO;
        if (fArrMY[0] < 10.0f || fEO < 10.0f) {
            fArrMY = MY(this.IlO);
        }
        if (i2 != 26 && i2 != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i) {
                if (i == 2) {
                    float f = fArrMY[0];
                    float f2 = fArrMY[1];
                    if (f < f2) {
                        fArrMY[1] = f;
                        fArrMY[0] = f2;
                    }
                } else {
                    float f3 = fArrMY[0];
                    float f4 = fArrMY[1];
                    if (f3 > f4) {
                        fArrMY[1] = f3;
                        fArrMY[0] = f4;
                    }
                }
            }
        }
        return fArrMY;
    }

    public void IlO() {
        BS.IlO(this.MY.BS);
        this.MY.BS.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (rp.this.MY.BS.isFinishing()) {
                            return;
                        }
                        rp.this.MY.BS.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BS.IlO(rp.this.MY.BS);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        oeT.EO("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }

    private static void IlO(Activity activity, int i) {
        if (activity.getRequestedOrientation() == i) {
            return;
        }
        activity.setRequestedOrientation(i);
    }
}
