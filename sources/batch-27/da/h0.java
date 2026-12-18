package da;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;

/* JADX INFO: compiled from: TextAndPictureUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class h0 {
    public static SpannableString a(Context context, String str, int i) {
        SpannableString spannableString = new SpannableString("  " + str);
        Drawable drawable = context.getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        spannableString.setSpan(new m0(drawable), 0, 1, 33);
        return spannableString;
    }
}
