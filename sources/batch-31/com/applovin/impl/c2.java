package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c2 {
    private final com.applovin.impl.sdk.k a;
    private final Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlertDialog f96c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f97d;

    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        this.f97d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        AlertDialog alertDialog = this.f96c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f96c = new AlertDialog.Builder(this.b).setTitle((CharSequence) this.a.a(l4.c1)).setMessage((CharSequence) this.a.a(l4.d1)).setCancelable(false).setPositiveButton((CharSequence) this.a.a(l4.f1), new x8(this)).setNegativeButton((CharSequence) this.a.a(l4.e1), new y8(this)).show();
    }

    public void a(a aVar) {
        this.f97d = aVar;
    }

    public void a() {
        this.b.runOnUiThread(new Runnable() { // from class: com.applovin.impl.a9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
    }

    public boolean b() {
        AlertDialog alertDialog = this.f96c;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    public void e() {
        this.b.runOnUiThread(new z8(this));
    }

    public c2(Activity activity, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        this.f97d.b();
    }
}
