package com.bytedance.sdk.component.IlO;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class NV {
    public boolean Bc;
    public Context Cc;
    public hp DmF;
    public WebView IlO;
    public IlO MY;
    public bWL NV;
    public boolean bWL;
    public boolean ea;
    public boolean lEW;
    public lEW tV;
    public boolean vCE;
    public EV.IlO zPa;
    public String EO = "IESJSBridge";
    public String EV = "host";
    public final Set<String> rp = new LinkedHashSet();
    public final Set<String> hp = new LinkedHashSet();

    public NV(WebView webView) {
        this.IlO = webView;
    }

    public NV IlO(IlO ilO) {
        this.MY = ilO;
        return this;
    }

    public NV MY(boolean z) {
        this.Bc = z;
        return this;
    }

    private void EO() {
        if ((this.IlO == null && !this.bWL && this.MY == null) || ((TextUtils.isEmpty(this.EO) && this.IlO != null) || this.tV == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    public NV IlO(String str) {
        this.EO = str;
        return this;
    }

    public cl MY() {
        EO();
        return new cl(this);
    }

    public NV IlO(rp rpVar) {
        this.tV = lEW.IlO(rpVar);
        return this;
    }

    public NV IlO(boolean z) {
        this.vCE = z;
        return this;
    }

    public NV IlO() {
        this.ea = true;
        return this;
    }

    public NV() {
    }
}
