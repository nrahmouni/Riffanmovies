package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@oh.d(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {414, 416}, m = "invokeSuspend")
public final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements vh.p<ei.i<? super View>, mh.c<? super ih.s>, Object> {
    public final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, mh.c<? super ViewKt$allViews$1> cVar) {
        super(2, cVar);
        this.$this_allViews = view;
    }

    public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, cVar);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    public final Object invoke(ei.i<? super View> iVar, mh.c<? super ih.s> cVar) {
        return ((ViewKt$allViews$1) create(iVar, cVar)).invokeSuspend(ih.s.a);
    }

    public final Object invokeSuspend(Object obj) {
        ei.i iVar;
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                iVar = (ei.i) this.L$0;
                kotlin.c.b(obj);
            }
            return ih.s.a;
        }
        kotlin.c.b(obj);
        iVar = (ei.i) this.L$0;
        View view = this.$this_allViews;
        this.L$0 = iVar;
        this.label = 1;
        if (iVar.a(view, this) == objF) {
            return objF;
        }
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            ei.g descendants = ViewGroupKt.getDescendants((ViewGroup) view2);
            this.L$0 = null;
            this.label = 2;
            if (iVar.b(descendants, this) == objF) {
                return objF;
            }
        }
        return ih.s.a;
    }
}
