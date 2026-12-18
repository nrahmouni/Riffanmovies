package androidx.fragment.app;

import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FragmentViewModelLazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class FragmentViewModelLazyKt$viewModels$owner$4 extends Lambda implements vh.a<ViewModelStoreOwner> {
    public final /* synthetic */ vh.a<ViewModelStoreOwner> $ownerProducer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FragmentViewModelLazyKt$viewModels$owner$4(vh.a<? extends ViewModelStoreOwner> aVar) {
        super(0);
        this.$ownerProducer = aVar;
    }

    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
    public final ViewModelStoreOwner m25invoke() {
        return (ViewModelStoreOwner) this.$ownerProducer.invoke();
    }
}
