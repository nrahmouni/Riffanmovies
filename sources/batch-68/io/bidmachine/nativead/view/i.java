package io.bidmachine.nativead.view;

import android.view.View;
import io.bidmachine.PrivacySheetData;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class i implements View.OnClickListener {
    public final /* synthetic */ PrivacySheetData a;

    public /* synthetic */ i(PrivacySheetData privacySheetData) {
        this.a = privacySheetData;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NativeAdOverlayContainer.a(this.a, view);
    }
}
