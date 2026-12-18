package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.MY.IlO;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.MY.vCE;
import com.bytedance.sdk.openadsdk.utils.tV;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class PAGVideoMediaView extends PAGMediaView implements IlO.IlO {
    private final com.bytedance.sdk.openadsdk.IlO.MY.IlO EO;
    private vCE MY;
    private oeT tV;

    private void IlO(View view) {
        if (view instanceof vCE) {
            vCE vce = (vCE) view;
            this.MY = vce;
            addView(vce, -1, -1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private boolean MY() {
        vCE vce = this.MY;
        if (vce != null) {
            return vce.hp();
        }
        return false;
    }

    public void close() {
        vCE vce = this.MY;
        if (vce != null) {
            vce.zPa();
        }
    }

    public long getVideoProgress() {
        vCE vce = this.MY;
        if (vce == null || vce.getNativeVideoController() == null) {
            return 0L;
        }
        return this.MY.getNativeVideoController().Cc();
    }

    public void setMaterialMeta(oeT oet) {
        this.tV = oet;
    }

    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.IlO.MY.IlO ilO = this.EO;
        if (ilO == null) {
            return;
        }
        ilO.IlO(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

    public PAGVideoMediaView(Context context, @Nullable View view, @Nullable com.bytedance.sdk.openadsdk.IlO.MY.IlO ilO) {
        super(context);
        IlO(view);
        this.EO = ilO;
    }

    public void handleInterruptVideo() {
        if (!MY()) {
            IlO();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV.IlO(this, this.tV);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof IlO) {
            ((IlO) onClickListener).IlO(this);
        }
    }

    private void IlO() {
        vCE vce = this.MY;
        if (vce != null) {
            vce.ea();
        }
    }
}
