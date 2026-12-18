package android.text;

import android.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public /* synthetic */ class PrecomputedText implements Spannable {
    static {
        throw new NoClassDefFoundError();
    }

    public static native /* synthetic */ PrecomputedText create(@NonNull CharSequence charSequence, @NonNull Params params);

    public native /* synthetic */ int getParagraphCount();

    public native /* synthetic */ int getParagraphEnd(int i);

    public native /* synthetic */ int getParagraphStart(int i);

    @Override // android.text.Spanned
    public native /* synthetic */ <T> T[] getSpans(int i, int i2, Class<T> cls);

    @Override // android.text.Spannable
    public native /* synthetic */ void removeSpan(Object obj);

    @Override // android.text.Spannable
    public native /* synthetic */ void setSpan(Object obj, int i, int i2, int i3);
}
