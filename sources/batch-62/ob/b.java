package ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import lb.c;
import lb.d;
import lb.e;
import lb.f;

/* JADX INFO: compiled from: SimpleComponent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b extends RelativeLayout implements lb.a {
    public View a;
    public mb.b b;
    public lb.a c;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NonNull View view) {
        this(view, view instanceof lb.a ? (lb.a) view : null);
    }

    public b(@NonNull View view, @Nullable lb.a aVar) {
        super(view.getContext(), null, 0);
        this.a = view;
        this.c = aVar;
        if ((this instanceof c) && (aVar instanceof d) && aVar.getSpinnerStyle() == mb.b.h) {
            aVar.getView().setScaleY(-1.0f);
            return;
        }
        if (this instanceof d) {
            lb.a aVar2 = this.c;
            if ((aVar2 instanceof c) && aVar2.getSpinnerStyle() == mb.b.h) {
                aVar.getView().setScaleY(-1.0f);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public boolean b(boolean z) {
        lb.a aVar = this.c;
        return (aVar instanceof c) && ((c) aVar).b(z);
    }

    public int c(@NonNull f fVar, boolean z) {
        lb.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return 0;
        }
        return aVar.c(fVar, z);
    }

    public void d(float f, int i2, int i4) {
        lb.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.d(f, i2, i4);
    }

    public boolean e() {
        lb.a aVar = this.c;
        return (aVar == null || aVar == this || !aVar.e()) ? false : true;
    }

    public void g(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        lb.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        if ((this instanceof c) && (aVar instanceof d)) {
            if (refreshState.isFooter) {
                refreshState = refreshState.toHeader();
            }
            if (refreshState2.isFooter) {
                refreshState2 = refreshState2.toHeader();
            }
        } else if ((this instanceof d) && (aVar instanceof c)) {
            if (refreshState.isHeader) {
                refreshState = refreshState.toFooter();
            }
            if (refreshState2.isHeader) {
                refreshState2 = refreshState2.toFooter();
            }
        }
        lb.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.g(fVar, refreshState, refreshState2);
        }
    }

    @NonNull
    public mb.b getSpinnerStyle() {
        int i2;
        mb.b bVar = this.b;
        if (bVar != null) {
            return bVar;
        }
        lb.a aVar = this.c;
        if (aVar != null && aVar != this) {
            return aVar.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                mb.b bVar2 = ((SmartRefreshLayout.LayoutParams) layoutParams).b;
                this.b = bVar2;
                if (bVar2 != null) {
                    return bVar2;
                }
            }
            if (layoutParams != null && ((i2 = layoutParams.height) == 0 || i2 == -1)) {
                for (mb.b bVar3 : mb.b.i) {
                    if (bVar3.c) {
                        this.b = bVar3;
                        return bVar3;
                    }
                }
            }
        }
        mb.b bVar4 = mb.b.d;
        this.b = bVar4;
        return bVar4;
    }

    @NonNull
    public View getView() {
        View view = this.a;
        return view == null ? this : view;
    }

    public void k(@NonNull e eVar, int i2, int i4) {
        lb.a aVar = this.c;
        if (aVar != null && aVar != this) {
            aVar.k(eVar, i2, i4);
            return;
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.LayoutParams) {
                eVar.e(this, ((SmartRefreshLayout.LayoutParams) layoutParams).a);
            }
        }
    }

    public void o(@NonNull f fVar, int i2, int i4) {
        lb.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.o(fVar, i2, i4);
    }

    public void p(boolean z, float f, int i2, int i4, int i5) {
        lb.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.p(z, f, i2, i4, i5);
    }

    public void q(@NonNull f fVar, int i2, int i4) {
        lb.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.q(fVar, i2, i4);
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        lb.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.setPrimaryColors(iArr);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if ((obj instanceof lb.a) && getView() == ((lb.a) obj).getView()) {
            return true;
        }
        return false;
    }

    public b(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
