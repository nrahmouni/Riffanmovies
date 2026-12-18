package io.bidmachine.iab.utils;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IabLoadingWrapper extends IabElementWrapper<CircularProgressBar> {
    public IabLoadingWrapper(@Nullable View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    public IabElementStyle c(Context context, IabElementStyle iabElementStyle) {
        return Assets.DEF_LOADING_STYLE;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public CircularProgressBar b(Context context, IabElementStyle iabElementStyle) {
        return new CircularProgressBar(context);
    }
}
