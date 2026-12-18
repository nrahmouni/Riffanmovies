package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.CreationExtras;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ViewModelLazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ViewModelLazy<VM extends ViewModel> implements ih.h<VM> {
    private VM cached;
    private final vh.a<CreationExtras> extrasProducer;
    private final vh.a<ViewModelProvider.Factory> factoryProducer;
    private final vh.a<ViewModelStore> storeProducer;
    private final di.c<VM> viewModelClass;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(di.c<VM> cVar, vh.a<? extends ViewModelStore> aVar, vh.a<? extends ViewModelProvider.Factory> aVar2) {
        this(cVar, aVar, aVar2, null, 8, null);
        p.g(cVar, "viewModelClass");
        p.g(aVar, "storeProducer");
        p.g(aVar2, "factoryProducer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(di.c<VM> cVar, vh.a<? extends ViewModelStore> aVar, vh.a<? extends ViewModelProvider.Factory> aVar2, vh.a<? extends CreationExtras> aVar3) {
        p.g(cVar, "viewModelClass");
        p.g(aVar, "storeProducer");
        p.g(aVar2, "factoryProducer");
        p.g(aVar3, "extrasProducer");
        this.viewModelClass = cVar;
        this.storeProducer = aVar;
        this.factoryProducer = aVar2;
        this.extrasProducer = aVar3;
    }

    /* JADX INFO: renamed from: getValue, reason: from bridge method before code generation */
    public VM m7getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new ViewModelProvider((ViewModelStore) this.storeProducer.invoke(), (ViewModelProvider.Factory) this.factoryProducer.invoke(), (CreationExtras) this.extrasProducer.invoke()).get(uh.a.a(this.viewModelClass));
        this.cached = vm2;
        return vm2;
    }

    public boolean isInitialized() {
        return this.cached != null;
    }

    public /* synthetic */ ViewModelLazy(di.c cVar, vh.a aVar, vh.a aVar2, vh.a aVar3, int i, i iVar) {
        this(cVar, aVar, aVar2, (i & 8) != 0 ? new vh.a<CreationExtras.Empty>() { // from class: androidx.lifecycle.ViewModelLazy.1
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final CreationExtras.Empty m8invoke() {
                return CreationExtras.Empty.INSTANCE;
            }
        } : aVar3);
    }
}
