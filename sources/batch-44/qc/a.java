package qc;

import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import io.bidmachine.media3.common.text.Cue;

/* JADX INFO: compiled from: ImmersiveManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a {
    public static void a(AppCompatActivity appCompatActivity, int i, int i2, boolean z) {
        b(appCompatActivity, false, false, i, i2, z);
    }

    public static void b(AppCompatActivity appCompatActivity, boolean z, boolean z2, int i, int i2, boolean z3) {
        boolean z4;
        try {
            Window window = appCompatActivity.getWindow();
            boolean z5 = false;
            boolean z6 = true;
            if (z && z2) {
                window.clearFlags(201326592);
                if (i == 0) {
                    z5 = true;
                }
                b.d(appCompatActivity, true, true, z5, z3);
                window.addFlags(Cue.TYPE_UNSET);
            } else if (!z && !z2) {
                window.requestFeature(1);
                window.clearFlags(201326592);
                if (i != 0) {
                    z6 = false;
                }
                b.d(appCompatActivity, false, false, z6, z3);
                window.addFlags(Cue.TYPE_UNSET);
            } else if (!z) {
                window.requestFeature(1);
                window.clearFlags(201326592);
                if (i == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                b.d(appCompatActivity, false, true, z4, z3);
                window.addFlags(Cue.TYPE_UNSET);
            } else {
                return;
            }
            window.setStatusBarColor(i);
            window.setNavigationBarColor(i2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
