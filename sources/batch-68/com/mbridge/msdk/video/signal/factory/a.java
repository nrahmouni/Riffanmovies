package com.mbridge.msdk.video.signal.factory;

import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.i;
import com.mbridge.msdk.video.signal.impl.e;
import com.mbridge.msdk.video.signal.impl.h;
import com.mbridge.msdk.video.signal.j;

/* JADX INFO: compiled from: DefaultJSFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class a implements IJSFactory {
    public com.mbridge.msdk.video.signal.b a;
    public d b;
    public j c;
    public g d;
    public f e;
    public i f;
    public c g;

    public com.mbridge.msdk.video.signal.b getActivityProxy() {
        if (this.a == null) {
            this.a = new com.mbridge.msdk.video.signal.impl.b();
        }
        return this.a;
    }

    public i getIJSRewardVideoV1() {
        if (this.f == null) {
            this.f = new com.mbridge.msdk.video.signal.impl.g();
        }
        return this.f;
    }

    public c getJSBTModule() {
        if (this.g == null) {
            this.g = new com.mbridge.msdk.video.signal.impl.c();
        }
        return this.g;
    }

    public d getJSCommon() {
        if (this.b == null) {
            this.b = new com.mbridge.msdk.video.signal.impl.d();
        }
        return this.b;
    }

    public f getJSContainerModule() {
        if (this.e == null) {
            this.e = new e();
        }
        return this.e;
    }

    public g getJSNotifyProxy() {
        if (this.d == null) {
            this.d = new com.mbridge.msdk.video.signal.impl.f();
        }
        return this.d;
    }

    public j getJSVideoModule() {
        if (this.c == null) {
            this.c = new h();
        }
        return this.c;
    }
}
