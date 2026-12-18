package xyz.doikki.videocontroller;

import an.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import xm.b;
import xyz.doikki.videocontroller.component.CompleteView;
import xyz.doikki.videocontroller.component.ErrorView;
import xyz.doikki.videocontroller.component.GestureView;
import xyz.doikki.videocontroller.component.LiveControlView;
import xyz.doikki.videocontroller.component.PrepareView;
import xyz.doikki.videocontroller.component.TitleView;
import xyz.doikki.videocontroller.component.VodControlView;
import xyz.doikki.videoplayer.controller.BaseVideoController;
import xyz.doikki.videoplayer.controller.GestureVideoController;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class StandardVideoController extends GestureVideoController implements View.OnClickListener {
    private boolean isBuffering;
    public ProgressBar mLoadingProgress;
    public ImageView mLockButton;

    public StandardVideoController(@NonNull Context context) {
        this(context, null);
    }

    public void onLockStateChanged(boolean z) {
        if (z) {
            this.mLockButton.setSelected(true);
            Toast.makeText(getContext(), R.string.dkplayer_locked, 0).show();
        } else {
            this.mLockButton.setSelected(false);
            Toast.makeText(getContext(), R.string.dkplayer_unlocked, 0).show();
        }
    }

    public StandardVideoController(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void addDefaultControlComponent(String str, boolean z) {
        b completeView = new CompleteView(getContext());
        b errorView = new ErrorView(getContext());
        PrepareView prepareView = new PrepareView(getContext());
        prepareView.l();
        TitleView titleView = new TitleView(getContext());
        titleView.setTitle(str);
        addControlComponent(new b[]{completeView, errorView, prepareView, titleView});
        if (z) {
            addControlComponent(new b[]{new LiveControlView(getContext())});
        } else {
            addControlComponent(new b[]{new VodControlView(getContext())});
        }
        addControlComponent(new b[]{new GestureView(getContext())});
        setCanChangePosition(!z);
    }

    public int getLayoutId() {
        return R.layout.dkplayer_layout_standard_controller;
    }

    public void onVisibilityChanged(boolean z, Animation animation) {
        if (((BaseVideoController) this).mControlWrapper.isFullScreen()) {
            if (!z) {
                this.mLockButton.setVisibility(8);
                if (animation != null) {
                    this.mLockButton.startAnimation(animation);
                    return;
                }
                return;
            }
            if (this.mLockButton.getVisibility() == 8) {
                this.mLockButton.setVisibility(0);
                if (animation != null) {
                    this.mLockButton.startAnimation(animation);
                }
            }
        }
    }

    public StandardVideoController(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }

    public void initView() {
        super.initView();
        ImageView imageView = (ImageView) findViewById(R$id.lock);
        this.mLockButton = imageView;
        imageView.setOnClickListener(this);
        this.mLoadingProgress = (ProgressBar) findViewById(R$id.loading);
    }

    public boolean onBackPressed() {
        if (isLocked()) {
            show();
            Toast.makeText(getContext(), R.string.dkplayer_lock_tip, 0).show();
            return true;
        }
        if (((BaseVideoController) this).mControlWrapper.isFullScreen()) {
            return stopFullScreen();
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.lock) {
            ((BaseVideoController) this).mControlWrapper.b();
        }
    }

    public void onPlayStateChanged(int i) {
        super.onPlayStateChanged(i);
        switch (i) {
            case -1:
            case 2:
            case 3:
            case 4:
            case 7:
                if (i == 7) {
                    this.isBuffering = false;
                }
                if (!this.isBuffering) {
                    this.mLoadingProgress.setVisibility(8);
                }
                break;
            case 0:
                this.mLockButton.setSelected(false);
                this.mLoadingProgress.setVisibility(8);
                break;
            case 1:
            case 6:
                this.mLoadingProgress.setVisibility(0);
                if (i == 6) {
                    this.isBuffering = true;
                }
                break;
            case 5:
                this.mLoadingProgress.setVisibility(8);
                this.mLockButton.setVisibility(8);
                this.mLockButton.setSelected(false);
                break;
        }
    }

    public void onPlayerStateChanged(int i) {
        super.onPlayerStateChanged(i);
        if (i != 10) {
            if (i == 11) {
                if (isShowing()) {
                    this.mLockButton.setVisibility(0);
                } else {
                    this.mLockButton.setVisibility(8);
                }
            }
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.mLockButton.setVisibility(8);
        }
        if (((BaseVideoController) this).mActivity != null && hasCutout()) {
            int requestedOrientation = ((BaseVideoController) this).mActivity.getRequestedOrientation();
            int iA = c.a(getContext(), 24.0f);
            int cutoutHeight = getCutoutHeight();
            if (requestedOrientation == 1) {
                ((FrameLayout.LayoutParams) this.mLockButton.getLayoutParams()).setMargins(iA, 0, iA, 0);
                return;
            }
            if (requestedOrientation == 0) {
                int i2 = iA + cutoutHeight;
                ((FrameLayout.LayoutParams) this.mLockButton.getLayoutParams()).setMargins(i2, 0, i2, 0);
            } else if (requestedOrientation == 8) {
                ((FrameLayout.LayoutParams) this.mLockButton.getLayoutParams()).setMargins(iA, 0, iA, 0);
            }
        }
    }
}
