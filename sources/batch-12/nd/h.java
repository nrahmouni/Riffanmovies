package nd;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.models.AdObjectParams;

/* JADX INFO: compiled from: IabAdObjectParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class h extends AdObjectParams {
    public h(@NonNull Ad ad) {
        super(ad);
        getData().put("creativeId", ad.getId());
    }

    public boolean isValid() {
        Object obj = getData().get("creativeAdm");
        if ((obj instanceof CharSequence) && !TextUtils.isEmpty((CharSequence) obj)) {
            return true;
        }
        return false;
    }

    public void setCreativeAdm(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getData().put("creativeAdm", str);
    }
}
