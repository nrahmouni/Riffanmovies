package com.green.hand.library.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.green.hand.library.EmojiGridAdapter;
import com.green.hand.library.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EmojiBoard extends LinearLayout {
    public ViewPager a;
    public c b;
    public d c;
    public int d;
    public int e;
    public int f;
    public Context g;

    public class a implements ViewPager.OnPageChangeListener {
        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public a() {
        }

        public void onPageSelected(int i) {
            EmojiBoard.this.b.a(i);
        }
    }

    public class b extends PagerAdapter {
        public List<View> h = new ArrayList();

        public class a implements EmojiGridAdapter.b {
            public final /* synthetic */ EmojiBoard a;
            public final /* synthetic */ EmojiGridAdapter b;

            public a(EmojiBoard emojiBoard, EmojiGridAdapter emojiGridAdapter) {
                this.a = emojiBoard;
                this.b = emojiGridAdapter;
            }

            public void a(int i) {
                String str;
                if (EmojiBoard.this.c != null) {
                    if (i == this.b.getItemCount() - 1) {
                        str = "/DEL";
                    } else {
                        String str2 = "";
                        for (char c : Character.toChars(w6.a.a((EmojiBoard.this.a.getCurrentItem() * w6.b.b()) + i))) {
                            str2 = str2 + Character.toString(c);
                        }
                        str = str2;
                    }
                    EmojiBoard.this.c.onClick(str);
                }
            }
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public b() {
            int iC = w6.b.c();
            int i = 0;
            while (i < iC) {
                RecyclerView recyclerView = new RecyclerView(EmojiBoard.this.g);
                recyclerView.setLayoutManager(new GridLayoutManager(EmojiBoard.this.g, 7));
                EmojiGridAdapter emojiGridAdapter = new EmojiGridAdapter();
                int iB = w6.b.b() * i;
                i++;
                int iB2 = w6.b.b() * i;
                iB2 = w6.a.d() < iB2 ? w6.a.d() : iB2;
                if (EmojiBoard.this.isInEditMode()) {
                    return;
                }
                List listC = w6.a.c(iB, iB2);
                if (EmojiBoard.this.d == -1) {
                    listC.add(Integer.valueOf(R.mipmap.input_emoji_delete));
                } else {
                    listC.add(Integer.valueOf(EmojiBoard.this.d));
                }
                emojiGridAdapter.e(listC);
                recyclerView.setAdapter(emojiGridAdapter);
                emojiGridAdapter.d(new a(EmojiBoard.this, emojiGridAdapter));
                this.h.add(recyclerView);
            }
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        public int getCount() {
            return this.h.size();
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            viewGroup.addView(this.h.get(i));
            return this.h.get(i);
        }
    }

    public class c {
        public ViewGroup a;
        public List<ImageView> b = new ArrayList();

        public void a(int i) {
            for (int i2 = 0; i2 < this.b.size(); i2++) {
                if (i2 != i) {
                    if (EmojiBoard.this.e == -1) {
                        this.b.get(i2).setImageResource(R.mipmap.input_emoji_indicator);
                    } else {
                        this.b.get(i2).setImageResource(EmojiBoard.this.e);
                    }
                } else if (EmojiBoard.this.f == -1) {
                    this.b.get(i2).setImageResource(R.mipmap.input_emoji_indicator_hover);
                } else {
                    this.b.get(i2).setImageResource(EmojiBoard.this.f);
                }
            }
        }

        public c(ViewGroup viewGroup) {
            this.a = viewGroup;
            int iC = w6.b.c();
            for (int i = 0; i < iC; i++) {
                ImageView imageView = new ImageView(EmojiBoard.this.getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i2 = (int) ((EmojiBoard.this.g.getResources().getDisplayMetrics().density * 4.0f) + 0.5f);
                layoutParams.setMargins(i2, 0, i2, 0);
                imageView.setLayoutParams(layoutParams);
                if (i == 0) {
                    if (EmojiBoard.this.f == -1) {
                        imageView.setImageResource(R.mipmap.input_emoji_indicator_hover);
                    } else {
                        imageView.setImageResource(EmojiBoard.this.f);
                    }
                } else if (EmojiBoard.this.e == -1) {
                    imageView.setImageResource(R.mipmap.input_emoji_indicator);
                } else {
                    imageView.setImageResource(EmojiBoard.this.e);
                }
                this.b.add(imageView);
                this.a.addView(imageView);
            }
        }
    }

    public interface d {
        void onClick(String str);
    }

    public EmojiBoard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = context;
        h(attributeSet);
    }

    public void setItemClickListener(d dVar) {
        this.c = dVar;
    }

    public final void h(AttributeSet attributeSet) {
        LayoutInflater.from(getContext()).inflate(R.layout.input_emoji_board, this);
        this.a = (ViewPager) findViewById(R.id.view_pager);
        this.b = new c((ViewGroup) findViewById(R.id.indicator));
        this.a.setAdapter(new b());
        this.a.addOnPageChangeListener(new a());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.g.obtainStyledAttributes(attributeSet, R.styleable.EmojiBoard);
            this.d = typedArrayObtainStyledAttributes.getResourceId(R.styleable.EmojiBoard_deleteIcon, -1);
            this.e = typedArrayObtainStyledAttributes.getResourceId(R.styleable.EmojiBoard_emojiIndicator, -1);
            this.f = typedArrayObtainStyledAttributes.getResourceId(R.styleable.EmojiBoard_emojiIndicatorHover, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public EmojiBoard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = context;
        h(attributeSet);
    }
}
