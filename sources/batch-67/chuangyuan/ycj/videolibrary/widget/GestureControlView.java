package chuangyuan.ycj.videolibrary.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import chuangyuan.ycj.videolibrary.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class GestureControlView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f39a;
    public View b;
    public View c;
    public View d;
    public AppCompatImageView e;
    public AppCompatImageView f;
    public ProgressBar g;
    public ProgressBar h;
    public AppCompatTextView i;
    public AppCompatImageView j;
    public AppCompatImageView k;

    public GestureControlView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureControlView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2;
        super(context, attributeSet, i);
        setBackgroundColor(0);
        int resourceId = R.layout.simple_exo_video_progress_dialog;
        int i3 = R.layout.simple_video_audio_brightness_dialog;
        int resourceId2 = R.layout.simple_video_fast_forward_dialog;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.GestureControlView, 0, 0);
            try {
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.GestureControlView_player_gesture_audio_layout_id, i3);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.GestureControlView_player_gesture_progress_layout_id, resourceId);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.GestureControlView_player_gesture_bright_layout_id, i3);
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.GestureControlView_player_gesture_longclick_layout_id, resourceId2);
                typedArrayObtainStyledAttributes.recycle();
                i2 = resourceId4;
                i3 = resourceId3;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i2 = i3;
        }
        a(i3, i2, resourceId, resourceId2);
    }

    public void b(int i, int i2) {
        View view = this.c;
        if (view != null) {
            if (view.getVisibility() != 0) {
                this.h.setMax(i);
                this.f.setImageResource(R.drawable.ic_brightness_6_white_48px);
            }
            this.c.setVisibility(0);
            this.h.setProgress(i2);
        }
    }

    public void c(boolean z, @NonNull SpannableString spannableString) {
        View view = this.f39a;
        if (view != null) {
            view.setVisibility(0);
            this.i.setText(spannableString);
            if (z) {
                this.j.setImageResource(R.drawable.ic_video_go);
            } else {
                this.j.setImageResource(R.drawable.ic_video_go_back);
            }
        }
    }

    public void d(int i, int i2) {
        View view = this.b;
        if (view != null) {
            if (view.getVisibility() != 0) {
                this.g.setMax(i);
            }
            this.b.setVisibility(0);
            this.g.setProgress(i2);
            this.e.setImageResource(i2 == 0 ? R.drawable.ic_volume_off_white_48px : R.drawable.ic_volume_up_white_48px);
        }
    }

    public void e(int i) {
        View view = this.b;
        if (view != null) {
            view.setVisibility(i);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(i);
        }
        View view3 = this.f39a;
        if (view3 != null) {
            view3.setVisibility(i);
        }
        View view4 = this.d;
        if (view4 != null) {
            view4.setVisibility(i);
        }
    }

    public View getDialogProLayout() {
        return this.f39a;
    }

    public View getExoAudioLayout() {
        return this.b;
    }

    public View getExoBrightnessLayout() {
        return this.c;
    }

    public View getExoFastForwardLayout() {
        return this.d;
    }

    public void setFastForwardPosition(int i) {
        if (this.d != null) {
            this.k.setImageResource(R.drawable.ic_video_fast);
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        this.b = View.inflate(getContext(), i, null);
        this.c = View.inflate(getContext(), i2, null);
        this.f39a = View.inflate(getContext(), i3, null);
        this.d = View.inflate(getContext(), i4, null);
        this.f39a.setVisibility(8);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        addView(this.f39a, getChildCount());
        addView(this.b, getChildCount());
        addView(this.c, getChildCount());
        addView(this.d, getChildCount());
        int i5 = R.layout.simple_video_audio_brightness_dialog;
        if (i == i5) {
            this.e = (AppCompatImageView) this.b.findViewById(R.id.exo_video_audio_brightness_img);
            this.g = (ProgressBar) this.b.findViewById(R.id.exo_video_audio_brightness_pro);
        }
        if (i2 == i5) {
            this.f = (AppCompatImageView) this.c.findViewById(R.id.exo_video_audio_brightness_img);
            this.h = (ProgressBar) this.c.findViewById(R.id.exo_video_audio_brightness_pro);
        }
        if (i3 == R.layout.simple_exo_video_progress_dialog) {
            this.i = (AppCompatTextView) this.f39a.findViewById(R.id.exo_video_dialog_pro_text);
            this.j = (AppCompatImageView) this.f39a.findViewById(R.id.exo_video_dialog_pro_img);
        }
        if (i4 == R.layout.simple_video_fast_forward_dialog) {
            this.k = (AppCompatImageView) this.d.findViewById(R.id.exo_video_fast_img);
        }
    }
}
