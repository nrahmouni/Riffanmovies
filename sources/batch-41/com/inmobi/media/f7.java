package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f7 {
    public final Ya a;
    public final f5 b;
    public V6 c;
    public S6 d;
    public S6 e;
    public S6 f;

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public final void a(String str, Activity activity) {
        wh.p.g(str, "url");
        wh.p.g(activity, "activity");
        f5 f5Var = this.b;
        if (f5Var != null) {
            ((g5) f5Var).c("MraidMediaProcessor", "doPlayMedia");
        }
        V6 v6 = new V6(activity, this.b);
        this.c = v6;
        v6.setPlaybackData(str);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        V6 v7 = this.c;
        if (v7 != null) {
            v7.setLayoutParams(layoutParams);
        }
        W6 w6 = new W6(activity);
        w6.setOnTouchListener(new z6.b5());
        w6.setBackgroundColor(-16777216);
        w6.addView(this.c);
        f5 f5Var2 = this.b;
        if (f5Var2 != null) {
            ((g5) f5Var2).a("MraidMediaProcessor", "adding media view on top");
        }
        viewGroup.addView(w6, new ViewGroup.LayoutParams(-1, -1));
        V6 v8 = this.c;
        if (v8 != null) {
            v8.setViewContainer(w6);
        }
        V6 v9 = this.c;
        if (v9 != null) {
            v9.requestFocus();
        }
        V6 v10 = this.c;
        if (v10 != null) {
            v10.setOnKeyListener(new z6.c5(this));
        }
        V6 v11 = this.c;
        if (v11 != null) {
            v11.setListener(new e7(this));
        }
        V6 v12 = this.c;
        if (v12 != null) {
            v12.a();
        }
    }

    public f7(Ya ya, f5 f5Var) {
        this.a = ya;
        this.b = f5Var;
    }

    public static boolean b() {
        AudioManager audioManager;
        Context contextD = Kb.d();
        if (contextD == null) {
            return false;
        }
        Object systemService = contextD.getSystemService("audio");
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        if (audioManager == null || !audioManager.isWiredHeadsetOn()) {
            return false;
        }
        return true;
    }

    public static final boolean a(f7 f7Var, View view, int i, KeyEvent keyEvent) {
        wh.p.g(f7Var, "this$0");
        if (4 != i || keyEvent.getAction() != 0) {
            return false;
        }
        V6 v6 = f7Var.c;
        if (v6 == null) {
            return true;
        }
        v6.b();
        return true;
    }

    public final int a() {
        AdConfig.RenderingConfig renderingConfig;
        f5 f5Var = this.b;
        if (f5Var != null) {
            ((g5) f5Var).c("MraidMediaProcessor", "deviceVolume");
        }
        Context contextD = Kb.d();
        if (contextD == null) {
            return -1;
        }
        Ya ya = this.a;
        if (((ya == null || (renderingConfig = ya.getRenderingConfig()) == null) ? false : renderingConfig.getEnablePubMuteControl()) && Kb.o()) {
            return 0;
        }
        Object systemService = contextD.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }
}
