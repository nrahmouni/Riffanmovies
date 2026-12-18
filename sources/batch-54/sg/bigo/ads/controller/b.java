package sg.bigo.ads.controller;

import androidx.annotation.NonNull;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b implements e<sg.bigo.ads.controller.g.a, String, Object> {
    @Override // sg.bigo.ads.controller.e
    public final /* bridge */ /* synthetic */ void a(int i, @NonNull sg.bigo.ads.controller.g.a aVar, @NonNull String[] strArr) {
        a(i, strArr);
    }

    public abstract void a(int i, @NonNull String str);

    public final void a(int i, @NonNull String... strArr) {
        a(i, (String) k.b(strArr));
    }
}
