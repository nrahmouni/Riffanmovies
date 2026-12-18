package v9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.mine.SettingActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class c0 implements Observer {
    public final /* synthetic */ SettingActivity a;

    public /* synthetic */ c0(SettingActivity settingActivity) {
        this.a = settingActivity;
    }

    public final void onChanged(Object obj) {
        SettingActivity.o(this.a, (Boolean) obj);
    }
}
