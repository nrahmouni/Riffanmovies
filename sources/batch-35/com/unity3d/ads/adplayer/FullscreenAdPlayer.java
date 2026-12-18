package com.unity3d.ads.adplayer;

import androidx.annotation.CallSuper;
import ih.s;
import mh.c;
import wh.p;

/* JADX INFO: compiled from: FullscreenAdPlayer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface FullscreenAdPlayer extends AdPlayer {

    /* JADX INFO: compiled from: FullscreenAdPlayer.kt */
    public static final class DefaultImpls {
        public static void show(FullscreenAdPlayer fullscreenAdPlayer, ShowOptions showOptions) {
            p.g(showOptions, "showOptions");
            AdPlayer.DefaultImpls.show(fullscreenAdPlayer, showOptions);
        }

        @CallSuper
        public static Object destroy(FullscreenAdPlayer fullscreenAdPlayer, c<? super s> cVar) {
            Object objDestroy = AdPlayer.DefaultImpls.destroy(fullscreenAdPlayer, cVar);
            if (objDestroy == nh.a.f()) {
                return objDestroy;
            }
            return s.a;
        }
    }
}
