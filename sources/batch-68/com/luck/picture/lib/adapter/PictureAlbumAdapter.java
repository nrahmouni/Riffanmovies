package com.luck.picture.lib.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.style.AlbumWindowStyle;
import java.util.ArrayList;
import java.util.List;
import x7.d;
import z7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class PictureAlbumAdapter extends RecyclerView.Adapter<b> {
    public List<LocalMediaFolder> i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c8.a f9j;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ LocalMediaFolder b;

        public a(int i, LocalMediaFolder localMediaFolder) {
            this.a = i;
            this.b = localMediaFolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PictureAlbumAdapter.this.f9j == null) {
                return;
            }
            PictureAlbumAdapter.this.f9j.a(this.a, this.b);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public ImageView b;
        public TextView c;
        public TextView d;

        public b(View view) {
            super(view);
            this.b = (ImageView) view.findViewById(R.id.first_image);
            this.c = (TextView) view.findViewById(R.id.tv_folder_name);
            this.d = (TextView) view.findViewById(R.id.tv_select_tag);
            AlbumWindowStyle albumWindowStyleA = PictureSelectionConfig.S0.a();
            int iA = albumWindowStyleA.a();
            if (iA != 0) {
                view.setBackgroundResource(iA);
            }
            int iB = albumWindowStyleA.b();
            if (iB != 0) {
                this.d.setBackgroundResource(iB);
            }
            int iC = albumWindowStyleA.c();
            if (iC != 0) {
                this.c.setTextColor(iC);
            }
            int iD = albumWindowStyleA.d();
            if (iD > 0) {
                this.c.setTextSize(iD);
            }
        }
    }

    public void d(List<LocalMediaFolder> list) {
        this.i = new ArrayList(list);
    }

    public List<LocalMediaFolder> e() {
        List<LocalMediaFolder> list = this.i;
        return list != null ? list : new ArrayList();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public void onBindViewHolder(b bVar, int i) {
        LocalMediaFolder localMediaFolder = this.i.get(i);
        String strF = localMediaFolder.f();
        int iG = localMediaFolder.g();
        String strD = localMediaFolder.d();
        bVar.d.setVisibility(localMediaFolder.i() ? 0 : 4);
        LocalMediaFolder localMediaFolderJ = g8.a.j();
        ((RecyclerView.ViewHolder) bVar).itemView.setSelected(localMediaFolderJ != null && localMediaFolder.a() == localMediaFolderJ.a());
        if (d.d(localMediaFolder.e())) {
            bVar.b.setImageResource(R.drawable.ps_audio_placeholder);
        } else {
            f fVar = PictureSelectionConfig.J0;
            if (fVar != null) {
                fVar.e(((RecyclerView.ViewHolder) bVar).itemView.getContext(), strD, bVar.b);
            }
        }
        bVar.c.setText(((RecyclerView.ViewHolder) bVar).itemView.getContext().getString(R.string.ps_camera_roll_num, strF, Integer.valueOf(iG)));
        ((RecyclerView.ViewHolder) bVar).itemView.setOnClickListener(new a(i, localMediaFolder));
    }

    public int getItemCount() {
        return this.i.size();
    }

    public void h(c8.a aVar) {
        this.f9j = aVar;
    }

    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        int iA = x7.b.a(viewGroup.getContext(), 6);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (iA == 0) {
            iA = R.layout.ps_album_folder_item;
        }
        return new b(layoutInflaterFrom.inflate(iA, viewGroup, false));
    }
}
