package lb;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: RefreshKernel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface e {
    e a(@NonNull a aVar);

    ValueAnimator b(int i);

    @NonNull
    f c();

    e d();

    e e(@NonNull a aVar, int i);

    e f(int i, boolean z);

    e g(@NonNull RefreshState refreshState);
}
