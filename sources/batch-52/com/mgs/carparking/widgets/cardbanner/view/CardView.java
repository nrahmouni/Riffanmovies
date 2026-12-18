package com.mgs.carparking.widgets.cardbanner.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class CardView extends RecyclerView implements View.OnClickListener {
    public int a;
    public boolean b;
    public qa.a c;
    public boolean d;
    public b e;
    public View f;
    public c g;
    public boolean h;
    public boolean i;
    public int j;
    public Handler k;
    public d l;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (CardView.this.j > 0) {
                CardView cardView = CardView.this;
                cardView.scrollToPosition(268435455 >> (2 % cardView.j));
            }
        }
    }

    public interface b {
        void a(View view);
    }

    public interface c {
        void a(int i);

        void b(int i, int i2);

        void c(int i, int i2, int i3, int i4);
    }

    public interface d {
        void a(View view);
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.b = false;
        return super.onTouchEvent(motionEvent);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        this.i = true;
        this.k = new a();
        setOverScrollMode(2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar = this.e;
        if (bVar != null) {
            bVar.a(view);
        }
    }

    public void onScrollStateChanged(int i) {
        View view;
        if (i == 0) {
            View viewC = c();
            this.f = viewC;
            if (viewC != null && this.e != null) {
                viewC.setOnClickListener(this);
            }
            d dVar = this.l;
            if (dVar != null && (view = this.f) != null) {
                dVar.a(view);
            }
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.a(i);
        }
    }

    public void setDataCount(int i) {
        this.j = i;
    }

    public void setNeedLoop(boolean z) {
        this.d = z;
    }

    public void setOnCenterItemClickListener(b bVar) {
        this.e = bVar;
    }

    public void setOnScrollListener(c cVar) {
        this.g = cVar;
    }

    public void setOnScrollPosition(d dVar) {
        this.l = dVar;
    }

    public void setViewMode(qa.a aVar) {
        this.c = aVar;
    }

    public View b(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int left = childAt.getLeft();
            int top = childAt.getTop();
            int width = childAt.getWidth() + left;
            int height = childAt.getHeight() + top;
            if (i >= left && i <= width && i2 >= top && i2 <= height) {
                return childAt;
            }
        }
        return null;
    }

    public View c() {
        if (getLayoutManager().canScrollVertically()) {
            return b(0, getHeight() / 2);
        }
        if (getLayoutManager().canScrollHorizontally()) {
            return b(getWidth() / 2, 0);
        }
        return null;
    }

    public void d(View view) {
        int i;
        float x;
        int width;
        if (getLayoutManager() instanceof LinearLayoutManager) {
            if (getLayoutManager().canScrollVertically()) {
                x = view.getY() + (view.getHeight() * 0.5f);
                width = getHeight();
            } else {
                if (getLayoutManager().canScrollHorizontally()) {
                    x = view.getX() + (view.getWidth() * 0.5f);
                    width = getWidth();
                } else {
                    i = 0;
                }
                smoothScrollBy(i, i);
                return;
            }
            i = (int) (x - (width * 0.5f));
            smoothScrollBy(i, i);
            return;
        }
        throw new IllegalArgumentException("CircleRecyclerView just support T extend LinearLayoutManager!");
    }

    public int getCurrentItem() {
        this.f = c();
        try {
            return ((Integer) c().getTag(R.id.key_item)).intValue();
        } catch (Exception e) {
            Log.i("cardView", e.toString());
            return 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.i) {
            if (this.d) {
                if (!this.h) {
                    this.h = true;
                    this.k.sendEmptyMessage(0);
                }
                View viewC = c();
                this.f = viewC;
                if (viewC != null) {
                    d(viewC);
                }
            }
            View view = this.f;
            if (view != null) {
                view.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.c != null) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != this.f && this.e != null) {
                    childAt.setOnClickListener(null);
                }
                this.c.a(childAt, this);
            }
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.c(i, i2, i3, i4);
        }
    }

    public void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
        c cVar = this.g;
        if (cVar != null) {
            cVar.b(i, i2);
        }
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        this.a = adapter.getItemCount();
        super.setAdapter(adapter);
        if (this.i) {
            this.i = false;
        } else {
            this.k.sendEmptyMessage(0);
        }
    }
}
