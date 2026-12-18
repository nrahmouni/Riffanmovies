package y9;

import android.view.View;
import com.mgs.carparking.ui.mine.languageswitching.LanguageSwitchingDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ LanguageSwitchingDialog a;

    public /* synthetic */ a(LanguageSwitchingDialog languageSwitchingDialog) {
        this.a = languageSwitchingDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LanguageSwitchingDialog.b(this.a, view);
    }
}
