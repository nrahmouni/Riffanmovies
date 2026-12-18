package com.mgs.carparking.widgets.cardbanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.widgets.cardbanner.adapter.CardAdapter;
import com.mgs.carparking.widgets.cardbanner.view.CardView;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class CardBanner extends FrameLayout {
    public na.c a;
    public Context b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f77e;
    public int f;
    public int g;
    public int h;
    public int i;
    public LinearLayoutManager j;
    public PagerSnapHelper k;
    public CardView l;
    public List<na.b> m;
    public pa.a n;
    public qa.a o;
    public int p;
    public d q;
    public oa.a r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public CardAdapter w;
    public final Runnable x;
    public e y;

    public class a implements CardView.b {
        public a() {
        }

        public void a(View view) {
            if (CardBanner.this.q != null) {
                CardBanner.this.q.a(((Integer) view.getTag(R.id.key_position)).intValue());
            }
        }
    }

    public class b implements CardView.d {
        public b() {
        }

        public void a(View view) {
            if (view == null || CardBanner.this.y == null || view.getTag(R.id.key_position) == null) {
                return;
            }
            CardBanner.this.y.a(((Integer) view.getTag(R.id.key_position)).intValue());
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CardBanner.this.t <= 1 || !CardBanner.this.s) {
                return;
            }
            CardBanner cardBanner = CardBanner.this;
            cardBanner.v = cardBanner.l.getCurrentItem() + 1;
            if (CardBanner.this.y != null) {
                CardBanner.this.y.a(CardBanner.this.v);
            }
            CardBanner.this.l.smoothScrollToPosition(CardBanner.this.v);
            CardBanner.this.a.a(CardBanner.this.x, CardBanner.this.u);
        }
    }

    public interface d {
        void a(int i);
    }

    public interface e {
        void a(int i);
    }

    public CardBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CardBanner m(oa.a aVar) {
        this.m = null;
        this.t = aVar.getCount();
        this.r = aVar;
        return this;
    }

    public CardBanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new na.c();
        this.c = -1;
        this.f76d = -1;
        this.f77e = 15;
        this.f = 12;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.k = new PagerSnapHelper();
        this.s = true;
        this.t = 0;
        this.u = 4000;
        this.v = 0;
        this.x = new c();
        this.b = context;
        l(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.s) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                k();
            } else if (action == 0) {
                q();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void k() {
        if (this.s) {
            this.a.b(this.x);
            this.a.a(this.x, this.u);
        }
    }

    public final void l(AttributeSet attributeSet) {
        r(this.b, attributeSet);
        View viewInflate = LayoutInflater.from(this.b).inflate(R.layout.layout_card_banner, (ViewGroup) this, true);
        this.p = this.b.getResources().getDisplayMetrics().widthPixels;
        this.l = (CardView) viewInflate.findViewById(R.id.card_view);
        this.o = new qa.b();
        this.j = new LinearLayoutManager(this.b, 0, false);
    }

    public final void n() {
        this.l.setLayoutManager(this.j);
        this.l.setViewMode(this.o);
        this.k.attachToRecyclerView(this.l);
        this.l.setOnCenterItemClickListener(new a());
        this.l.setOnScrollPosition(new b());
        CardAdapter cardAdapter = new CardAdapter(this.b, this.p, this.g, this.i);
        this.w = cardAdapter;
        if (this.m != null) {
            pa.a aVar = this.n;
            if (aVar == null) {
                throw new RuntimeException("[CardBanner] --> please set CardImageLoader");
            }
            cardAdapter.f(aVar);
            this.l.setDataCount(this.m.size());
            this.w.h(this.m);
        } else {
            if (this.r == null) {
                throw new RuntimeException("[CardBanner] --> please set BannerAdapter");
            }
            this.l.setDataCount(this.t);
            this.w.g(this.t);
            this.w.e(this.r);
        }
        this.w.i(this.f77e, this.f);
        this.l.setAdapter(this.w);
    }

    public void p() {
        this.a.b(this.x);
    }

    public final void q() {
        if (this.s) {
            this.a.b(this.x);
        }
    }

    public final void r(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.mgs.carparking.R.styleable.card_banner);
        ra.a aVar = ra.a.a;
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, aVar.a(context, this.g));
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, aVar.a(context, this.h));
        this.c = typedArrayObtainStyledAttributes.getColor(2, this.c);
        this.f76d = typedArrayObtainStyledAttributes.getColor(5, this.f76d);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, aVar.a(context, this.i)) / 2;
        this.f77e = aVar.b(context, typedArrayObtainStyledAttributes.getDimensionPixelSize(3, aVar.c(context, this.f77e)));
        this.f = aVar.b(context, typedArrayObtainStyledAttributes.getDimensionPixelSize(6, aVar.c(context, this.f)));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setOnItemClickListener(d dVar) {
        this.q = dVar;
    }

    public void setScrollToPosition(e eVar) {
        this.y = eVar;
    }

    public void o() {
        n();
        if (this.s) {
            k();
        }
    }
}
