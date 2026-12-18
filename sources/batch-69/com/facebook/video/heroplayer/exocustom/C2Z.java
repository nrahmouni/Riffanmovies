package com.facebook.video.heroplayer.exocustom;

import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.Vl;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.db;
import com.facebook.ads.redexgen.X.e0;
import com.facebook.ads.redexgen.X.eU;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2Z, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C2Z extends AbstractC0319Da implements View.OnClickListener {
    public final DX A00;
    public final DR A01;
    public final DP A02;
    public final DN A03;
    public final e0 A04;

    public C2Z(dL dLVar) {
        this(dLVar, null);
    }

    public C2Z(dL dLVar, AttributeSet attributeSet) {
        this(dLVar, attributeSet, 0);
    }

    public C2Z(dL dLVar, AttributeSet attributeSet, int i) {
        super(dLVar, attributeSet, i);
        this.A03 = new DN() { // from class: com.facebook.ads.redexgen.X.2o
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(DO r3) {
                this.A00.setVisibility(0);
            }
        };
        this.A01 = new DR() { // from class: com.facebook.ads.redexgen.X.2m
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(C3Y c3y) {
                this.A00.A04.setChecked(true);
            }
        };
        this.A02 = new DP() { // from class: com.facebook.ads.redexgen.X.2k
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(DQ dq) {
                this.A00.A04.setChecked(false);
            }
        };
        this.A00 = new DX() { // from class: com.facebook.ads.redexgen.X.2j
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(C00783d c00783d) {
                this.A00.A04.setChecked(true);
            }
        };
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.A04 = new e0(dLVar);
        this.A04.setChecked(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (displayMetrics.density * 25.0f), (int) (displayMetrics.density * 25.0f));
        setVisibility(8);
        addView(this.A04, layoutParams);
        setClickable(true);
        setFocusable(true);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0319Da
    public final void A07() {
        super.A07();
        setOnClickListener(this);
        this.A04.setOnClickListener(this);
        if (getVideoView() != null) {
            getVideoView().getEventBus().A03(new Tf[]{this.A03, this.A00, this.A01, this.A02});
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0319Da
    public final void A08() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(new Tf[]{this.A02, this.A01, this.A00, this.A03});
        }
        setOnClickListener(null);
        this.A04.setOnClickListener(null);
        super.A08();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            E1 videoView = getVideoView();
            if (videoView == null) {
                return;
            }
            if (videoView.getState() == eU.A07 || videoView.getState() == eU.A05 || videoView.getState() == eU.A06) {
                videoView.A0h(db.A04, 11);
            } else if (videoView.getState() == eU.A0A) {
                videoView.A0l(true, 7);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }

    public void setPauseAccessibilityLabel(String str) {
        this.A04.setPauseAccessibilityLabel(str);
    }

    public void setPlayAccessibilityLabel(String str) {
        this.A04.setPlayAccessibilityLabel(str);
    }
}
