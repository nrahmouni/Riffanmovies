package io.bidmachine.iab.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.view.IabTextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IabCtaWrapper extends IabElementWrapper<IabTextView> {

    @NonNull
    public static final String LEARN_MORE_TEXT = "Learn more";

    public IabCtaWrapper(@Nullable View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    public IabElementStyle c(Context context, IabElementStyle iabElementStyle) {
        return Assets.DEF_CTA_STYLE;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public IabTextView b(Context context, IabElementStyle iabElementStyle) {
        return new IabTextView(context);
    }

    public void a(Context context, IabTextView iabTextView, IabElementStyle iabElementStyle) {
        super.a(context, (View) iabTextView, iabElementStyle);
        iabTextView.setText(!TextUtils.isEmpty(iabElementStyle.getContent()) ? iabElementStyle.getContent() : LEARN_MORE_TEXT);
    }
}
