package w7;

import android.app.Activity;
import android.content.Intent;
import c8.b0;
import com.luck.picture.lib.R;
import com.luck.picture.lib.basic.PictureSelectorSupporterActivity;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: PictureSelectionModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i {
    public final PictureSelectionConfig a;
    public final j b;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public i b(z7.b bVar) {
        PictureSelectionConfig.L0 = bVar;
        this.a.t0 = true;
        return this;
    }

    public i c(z7.d dVar) {
        PictureSelectionConfig.N0 = dVar;
        return this;
    }

    public i d(z7.f fVar) {
        PictureSelectionConfig.J0 = fVar;
        return this;
    }

    public i e(int i) {
        PictureSelectionConfig pictureSelectionConfig = this.a;
        if (pictureSelectionConfig.j == 1) {
            i = 1;
        }
        pictureSelectionConfig.k = i;
        return this;
    }

    public i f(int i) {
        PictureSelectionConfig pictureSelectionConfig = this.a;
        if (pictureSelectionConfig.a == x7.e.d()) {
            i = 0;
        }
        pictureSelectionConfig.m = i;
        return this;
    }

    public i g(int i) {
        this.a.l = i;
        return this;
    }

    public i h(k8.a aVar) {
        if (aVar != null) {
            PictureSelectionConfig.S0 = aVar;
        }
        return this;
    }

    public i(j jVar, int i) {
        this.b = jVar;
        PictureSelectionConfig pictureSelectionConfigB = PictureSelectionConfig.b();
        this.a = pictureSelectionConfigB;
        pictureSelectionConfigB.a = i;
        f(pictureSelectionConfigB.m);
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
                    if (PictureSelectionConfig.J0 == null && pictureSelectionConfig.a != x7.e.b()) {
                        throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
                    }
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent(activity, (Class<?>) PictureSelectorSupporterActivity.class));
                    activity.overridePendingTransition(PictureSelectionConfig.S0.e().a, R.anim.ps_anim_fade_in);
                    return;
                }
                throw new NullPointerException("OnResultCallbackListener cannot be null");
            }
            throw new NullPointerException("Activity cannot be null");
        }
    }
}
