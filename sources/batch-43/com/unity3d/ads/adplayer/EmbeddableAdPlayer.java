package com.unity3d.ads.adplayer;

import androidx.annotation.CallSuper;
import ih.s;
import mh.c;
import wh.p;

/* JADX INFO: compiled from: EmbeddableAdPlayer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface EmbeddableAdPlayer extends AdPlayer {

    /* JADX INFO: compiled from: EmbeddableAdPlayer.kt */
    public static final class DefaultImpls {
        public static void show(EmbeddableAdPlayer embeddableAdPlayer, ShowOptions showOptions) {
            p.g(showOptions, "showOptions");
            AdPlayer.DefaultImpls.show(embeddableAdPlayer, showOptions);
        }

        @CallSuper
        public static Object destroy(EmbeddableAdPlayer embeddableAdPlayer, c<? super s> cVar) {
            Object objDestroy = AdPlayer.DefaultImpls.destroy(embeddableAdPlayer, cVar);
            if (objDestroy == nh.a.f()) {
                return objDestroy;
            }
            return s.a;
        }
    }
}
