package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.o0;

/* JADX INFO: compiled from: DefaultJSRewardVideoV1.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g implements com.mbridge.msdk.video.signal.i {
    public void a(String str) {
        o0.a("js", "setOrientation,landscape=" + str);
    }

    public String b() {
        o0.a("js", "getEndScreenInfo");
        return "{}";
    }

    public void handlerPlayableException(String str) {
        o0.a("js", "handlerPlayableException，msg=" + str);
    }

    public void notifyCloseBtn(int i) {
        o0.a("js", "notifyCloseBtn,state=" + i);
    }

    public void toggleCloseBtn(int i) {
        o0.a("js", "toggleCloseBtn,state=" + i);
    }

    public void triggerCloseBtn(String str) {
        o0.a("js", "triggerCloseBtn,state=" + str);
    }
}
