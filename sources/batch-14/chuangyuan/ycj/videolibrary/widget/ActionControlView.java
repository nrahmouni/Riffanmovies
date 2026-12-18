package chuangyuan.ycj.videolibrary.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import chuangyuan.ycj.videolibrary.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ActionControlView extends FrameLayout {
    public View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f44b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f45c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;

    public void a() {
        this.g.setVisibility(8);
        this.a.setVisibility(8);
        this.f.setVisibility(8);
        this.f44b.setVisibility(8);
    }

    public void b(int i) {
        View view = this.f45c;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void c(int i) {
        View view = this.g;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void d(int i) {
        View view = this.a;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void e(int i) {
        View view = this.e;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void f(int i) {
        View view = this.h;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void g(int i) {
        View view = this.f;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public View getExoPlayAdRewardLayout() {
        return this.f45c;
    }

    public View getExoPlayErrorLayout() {
        return this.a;
    }

    public View getExoPlayShareLayout() {
        return this.f44b;
    }

    public View getExoPlayerLelinkLayout() {
        return this.e;
    }

    public View getPlayBtnHintLayout() {
        return this.g;
    }

    public View getPlayReplayLayout() {
        return this.f;
    }

    public void h(int i) {
        View view = this.f44b;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void i(int i) {
        View view = this.d;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public ActionControlView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2;
        super(context, attributeSet, i);
        int resourceId = R.layout.simple_exo_play_replay;
        int resourceId2 = R.layout.simple_exo_play_error;
        int resourceId3 = R.layout.simple_exo_play_share;
        int i3 = R.layout.simple_exo_play_ad_reward;
        int resourceId4 = R.layout.simple_exo_play_vip_my;
        int resourceId5 = R.layout.simple_exo_play_btn_hint;
        int resourceId6 = R.layout.simple_exo_play_load_first;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.VideoPlayerView, 0, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_replay_layout_id, resourceId);
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_error_layout_id, resourceId2);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_share_layout_id, resourceId3);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_ad_reward_layout_id, i3);
                resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_vip_layout_id, resourceId4);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_lelink_layout_id, i3);
                resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_hint_layout_id, resourceId5);
                resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoPlayerView_player_load_first_id, resourceId6);
                typedArrayObtainStyledAttributes.recycle();
                i2 = resourceId8;
                i3 = resourceId7;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i2 = i3;
        }
        this.a = View.inflate(context, resourceId2, null);
        this.f44b = View.inflate(context, resourceId3, null);
        this.f45c = View.inflate(context, i3, null);
        this.d = View.inflate(context, resourceId4, null);
        this.e = View.inflate(context, i2, null);
        this.f = View.inflate(context, resourceId, null);
        this.g = View.inflate(context, resourceId5, null);
        this.h = View.inflate(context, resourceId6, null);
        this.a.setVisibility(8);
        this.f44b.setVisibility(8);
        this.f45c.setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        addView(this.a, getChildCount());
        addView(this.f, getChildCount());
        addView(this.g, getChildCount());
        addView(this.h, getChildCount());
        addView(this.f44b, getChildCount());
        addView(this.f45c, getChildCount());
        addView(this.d, getChildCount());
        addView(this.e, getChildCount());
    }
}
