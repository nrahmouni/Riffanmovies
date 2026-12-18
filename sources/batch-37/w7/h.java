package w7;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import c8.b0;
import com.luck.picture.lib.PictureOnlyCameraFragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;

/* JADX INFO: compiled from: PictureSelectionCameraModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class h {
    public final PictureSelectionConfig a;
    public final j b;

    public h b(z7.b bVar) {
        PictureSelectionConfig.L0 = bVar;
        this.a.t0 = true;
        return this;
    }

    public h c(z7.d dVar) {
        PictureSelectionConfig.N0 = dVar;
        return this;
    }

    public h(j jVar, int i) {
        this.b = jVar;
        PictureSelectionConfig pictureSelectionConfigB = PictureSelectionConfig.b();
        this.a = pictureSelectionConfigB;
        pictureSelectionConfigB.a = i;
        pictureSelectionConfigB.b = true;
        pictureSelectionConfigB.y0 = false;
        pictureSelectionConfigB.K = false;
        pictureSelectionConfigB.L = false;
        pictureSelectionConfigB.M = false;
    }

    public void a(b0<LocalMedia> b0Var) {
        if (!l8.f.a()) {
            Activity activity = this.b.getActivity();
            if (activity != null) {
                if (b0Var != null) {
                    PictureSelectionConfig pictureSelectionConfig = this.a;
                    pictureSelectionConfig.q0 = true;
                    pictureSelectionConfig.s0 = false;
                    PictureSelectionConfig.V0 = b0Var;
                    FragmentManager supportFragmentManager = null;
                    if (activity instanceof AppCompatActivity) {
                        supportFragmentManager = ((AppCompatActivity) activity).getSupportFragmentManager();
                    } else if (activity instanceof FragmentActivity) {
                        supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                    }
                    if (supportFragmentManager != null) {
                        String str = PictureOnlyCameraFragment.m;
                        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
                        if (fragmentFindFragmentByTag != null) {
                            supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
                        }
                        a.b(supportFragmentManager, str, PictureOnlyCameraFragment.O0());
                        return;
                    }
                    throw new NullPointerException("FragmentManager cannot be null");
                }
                throw new NullPointerException("OnResultCallbackListener cannot be null");
            }
            throw new NullPointerException("Activity cannot be null");
        }
    }
}
