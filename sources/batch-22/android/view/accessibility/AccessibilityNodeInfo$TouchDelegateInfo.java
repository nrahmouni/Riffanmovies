package android.view.accessibility;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.Region;
import android.os.Parcelable;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class AccessibilityNodeInfo$TouchDelegateInfo implements Parcelable {
    static {
        throw new NoClassDefFoundError();
    }

    public /* synthetic */ AccessibilityNodeInfo$TouchDelegateInfo(@NonNull Map<Region, View> map) {
    }

    @NonNull
    public native /* synthetic */ Region getRegionAt(int i);

    public native /* synthetic */ int getRegionCount();

    @Nullable
    public native /* synthetic */ AccessibilityNodeInfo getTargetForRegion(@NonNull Region region);
}
