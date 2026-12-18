package ib;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;

/* JADX INFO: compiled from: RippleDrawableUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b {
    public Drawable a;
    public Drawable b;

    @RequiresApi(api = MobileAdsBridge.CODE_21)
    public RippleDrawable a(@NonNull ColorStateList colorStateList) {
        return new RippleDrawable(colorStateList, this.a, this.b);
    }

    public b(Object obj, Object obj2) {
        Drawable drawable;
        if (obj == null) {
            drawable = null;
        } else {
            drawable = (Drawable) obj;
        }
        this.a = drawable;
        this.b = obj2 != null ? (Drawable) obj2 : null;
    }
}
