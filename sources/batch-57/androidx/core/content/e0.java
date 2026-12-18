package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;
import androidx.core.util.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UriMatcher f53a;

    public /* synthetic */ e0(UriMatcher uriMatcher) {
        this.f53a = uriMatcher;
    }

    public final boolean test(Object obj) {
        return UriMatcherCompat.a(this.f53a, (Uri) obj);
    }
}
