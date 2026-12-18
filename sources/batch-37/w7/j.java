package w7;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.entity.LocalMedia;
import java.lang.ref.SoftReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: PictureSelector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j {
    public final SoftReference<Activity> a;
    public final SoftReference<Fragment> b;

    public j(Activity activity) {
        this(activity, null);
    }

    public j(Activity activity, Fragment fragment) {
        this.a = new SoftReference<>(activity);
        this.b = new SoftReference<>(fragment);
    }

    public static j a(Context context) {
        return new j((Activity) context);
    }

    public static Intent d(ArrayList<LocalMedia> arrayList) {
        return new Intent().putParcelableArrayListExtra("extra_result_media", arrayList);
    }

    public h b(int i) {
        return new h(this, i);
    }

    public i c(int i) {
        return new i(this, i);
    }

    @Nullable
    public Activity getActivity() {
        return this.a.get();
    }
}
