package com.luck.picture.lib;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c8.p;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import i8.b;
import i8.c;
import l8.l;
import l8.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PictureOnlyCameraFragment extends PictureCommonFragment {
    public static final String m = PictureOnlyCameraFragment.class.getSimpleName();

    public class a implements c {
        public final /* synthetic */ String[] a;

        public a(String[] strArr) {
            this.a = strArr;
        }

        public void a() {
            PictureOnlyCameraFragment.this.Q(this.a);
        }

        public void onGranted() {
            PictureOnlyCameraFragment.this.u0();
        }
    }

    public void F(LocalMedia localMedia) {
        if (u(localMedia, false) == 0) {
            H();
        } else {
            j0();
        }
    }

    public void R(String[] strArr) {
        boolean zC;
        m0(false, null);
        p pVar = PictureSelectionConfig.Z0;
        if (pVar != null) {
            zC = pVar.a(this, strArr);
        } else {
            zC = i8.a.c(getContext());
            if (!l.e()) {
                zC = i8.a.i(getContext());
            }
        }
        if (zC) {
            u0();
        } else {
            if (!i8.a.c(getContext())) {
                r.c(getContext(), getString(R.string.ps_camera));
            } else if (!i8.a.i(getContext())) {
                r.c(getContext(), getString(R.string.ps_jurisdiction));
            }
            j0();
        }
        b.a = new String[0];
    }

    public static PictureOnlyCameraFragment O0() {
        return new PictureOnlyCameraFragment();
    }

    public int N() {
        return R.layout.ps_empty;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == 0) {
            j0();
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            if (l.e()) {
                u0();
            } else {
                String[] strArrB = b.b(((PictureCommonFragment) this).e.a);
                i8.a.b().requestPermissions(this, strArrB, new a(strArrB));
            }
        }
    }
}
