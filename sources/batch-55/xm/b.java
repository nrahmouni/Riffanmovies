package xm;

import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: IControlComponent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface b {
    void a(boolean z2);

    void d(boolean z2, Animation animation);

    void e(@NonNull a aVar);

    void f(int i, int i2);

    @Nullable
    View getView();

    void onPlayStateChanged(int i);

    void onPlayerStateChanged(int i);
}
