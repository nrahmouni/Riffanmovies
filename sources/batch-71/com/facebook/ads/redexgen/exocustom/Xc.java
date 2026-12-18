package com.facebook.ads.redexgen.exocustom;

import android.content.DialogInterface;
import android.widget.EditText;
import com.facebook.ads.redexgen.X.Om;
import com.facebook.ads.redexgen.X.Op;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class Xc implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ Om A01;

    public Xc(Om om, EditText editText) {
        this.A01 = om;
        this.A00 = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Om.A05(this.A01).execute(new Op(this, dialogInterface));
    }
}
