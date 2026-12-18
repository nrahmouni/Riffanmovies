package com.green.hand.library;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EmojiGridAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<Integer> i = new ArrayList();
    public b j;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EmojiGridAdapter.this.j != null) {
                EmojiGridAdapter.this.j.a(this.a);
            }
        }
    }

    public interface b {
        void a(int i);
    }

    public class c extends RecyclerView.ViewHolder {
        public c(ImageView imageView) {
            super(imageView);
        }
    }

    public void d(b bVar) {
        this.j = bVar;
    }

    public void e(List<Integer> list) {
        this.i.clear();
        this.i.addAll(list);
    }

    public int getItemCount() {
        return this.i.size();
    }

    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        ImageView imageView = (ImageView) viewHolder.itemView;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, w6.b.a(23.0f));
        layoutParams.topMargin = w6.b.a(10.0f);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(this.i.get(i).intValue());
        imageView.setOnClickListener(new a(i));
    }

    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new c(new ImageView(viewGroup.getContext()));
    }
}
