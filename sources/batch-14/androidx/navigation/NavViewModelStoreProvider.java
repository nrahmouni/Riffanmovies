package androidx.navigation;

import androidx.annotation.RestrictTo;
import androidx.lifecycle.ViewModelStore;

/* JADX INFO: compiled from: NavViewModelStoreProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface NavViewModelStoreProvider {
    ViewModelStore getViewModelStore(String str);
}
