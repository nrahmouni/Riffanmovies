package android.content.pm;

import android.annotation.NonNull;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public /* synthetic */ class ShortcutInfo$Builder {
    static {
        throw new NoClassDefFoundError();
    }

    public /* synthetic */ ShortcutInfo$Builder(Context context, String str) {
    }

    @NonNull
    public native /* synthetic */ ShortcutInfo build();

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setActivity(@NonNull ComponentName componentName);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setCategories(Set<String> set);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setDisabledMessage(@NonNull CharSequence charSequence);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setExtras(@NonNull PersistableBundle persistableBundle);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setIcon(Icon icon);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setIntents(@NonNull Intent[] intentArr);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setLongLabel(@NonNull CharSequence charSequence);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setRank(int i);

    @NonNull
    public native /* synthetic */ ShortcutInfo$Builder setShortLabel(@NonNull CharSequence charSequence);
}
