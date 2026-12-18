package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.protobuf.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RequiresApi(Field.Kind.TYPE_SINT64_VALUE)
class ViewOverlayApi18 implements ViewOverlayImpl {
    private final ViewOverlay viewOverlay;

    public void add(@NonNull Drawable drawable) {
        this.viewOverlay.add(drawable);
    }

    public void remove(@NonNull Drawable drawable) {
        this.viewOverlay.remove(drawable);
    }

    public ViewOverlayApi18(@NonNull View view) {
        this.viewOverlay = view.getOverlay();
    }
}
