package com.mgs.carparking.widgets.dialog;

import ak.o;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.mgs.carparking.netbean.DetailsetAudioandSubtitleEntry;
import da.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DetailSetAudioPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class b extends PopupWindow {
    public RecyclerView a;
    public RecyclerView b;
    public DetailsetAudioandSubtitleAdapter c;
    public DetailsetAudioandSubtitleAdapter d;
    public c e;

    /* JADX INFO: compiled from: DetailSetAudioPop.java */
    public class a implements DetailsetAudioandSubtitleAdapter.c {
        public final /* synthetic */ List a;
        public final /* synthetic */ t.a b;

        public a(List list, t.a aVar) {
            this.a = list;
            this.b = aVar;
        }

        public void a(int i) {
            b.this.c.g(this.a, i);
            DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) this.b.D().O();
            defaultTrackSelector.L(defaultTrackSelector.v().f().g(((DetailsetAudioandSubtitleEntry) this.a.get(i)).getName()));
            c cVar = b.this.e;
            if (cVar != null) {
                cVar.b(((DetailsetAudioandSubtitleEntry) this.a.get(i)).getName());
            }
        }
    }

    /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DetailSetAudioPop.java */
    public class C0005b implements DetailsetAudioandSubtitleAdapter.c {
        public final /* synthetic */ List a;
        public final /* synthetic */ t.a b;

        public C0005b(List list, t.a aVar) {
            this.a = list;
            this.b = aVar;
        }

        public void a(int i) {
            b.this.d.g(this.a, i);
            DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) this.b.D().O();
            defaultTrackSelector.L(defaultTrackSelector.v().f().h(((DetailsetAudioandSubtitleEntry) this.a.get(i)).getName()));
            c cVar = b.this.e;
            if (cVar != null) {
                cVar.a(((DetailsetAudioandSubtitleEntry) this.a.get(i)).getName());
            }
        }
    }

    /* JADX INFO: compiled from: DetailSetAudioPop.java */
    public interface c {
        void a(String str);

        void b(String str);
    }

    public boolean a(List<DetailsetAudioandSubtitleEntry> list, DetailsetAudioandSubtitleEntry detailsetAudioandSubtitleEntry) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(detailsetAudioandSubtitleEntry.getName())) {
                return true;
            }
        }
        return false;
    }

    public b(Context context, t.a aVar, String str, String str2) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_detail_set_audio_subtitles, (ViewGroup) null);
        this.a = (RecyclerView) viewInflate.findViewById(R.id.rv_list_audio);
        this.b = (RecyclerView) viewInflate.findViewById(R.id.rv_list_subtitles);
        this.a.setLayoutManager(new LinearLayoutManager(context));
        this.b.setLayoutManager(new LinearLayoutManager(context));
        DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) aVar.D().O();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = true;
        int i = 0;
        if (str2.equals(context.getString(R.string.str_subtitles_nothing))) {
            arrayList2.add(new DetailsetAudioandSubtitleEntry(1000, context.getString(R.string.str_subtitles_nothing), context.getString(R.string.str_subtitles_nothing), true));
        } else {
            arrayList2.add(new DetailsetAudioandSubtitleEntry(1000, context.getString(R.string.str_subtitles_nothing), context.getString(R.string.str_subtitles_nothing), false));
        }
        com.google.android.exoplayer2.trackselection.b.a aVarG = defaultTrackSelector.g();
        if (aVarG != null) {
            int i2 = 0;
            while (i2 < aVarG.c()) {
                TrackGroupArray trackGroupArrayE = aVarG.e(i2);
                if ((z ? 1 : 0) == aVarG.d(i2)) {
                    int i3 = i;
                    while (i3 < trackGroupArrayE.a) {
                        TrackGroup trackGroupA = trackGroupArrayE.a(i3);
                        Log.d("checkAudio", trackGroupA.a(i).toString());
                        String str3 = trackGroupA.a(i).A;
                        if (!o.b(str3)) {
                            DetailsetAudioandSubtitleEntry detailsetAudioandSubtitleEntry = str.equals(str3) ? new DetailsetAudioandSubtitleEntry(i3, str3, t.a(str3), z) : new DetailsetAudioandSubtitleEntry(i3, str3, t.a(str3), false);
                            if (!a(arrayList, detailsetAudioandSubtitleEntry)) {
                                arrayList.add(detailsetAudioandSubtitleEntry);
                            }
                        }
                        i3++;
                        z = true;
                        i = 0;
                    }
                } else if (3 == aVarG.d(i2)) {
                    for (int i4 = 0; i4 < trackGroupArrayE.a; i4++) {
                        TrackGroup trackGroupA2 = trackGroupArrayE.a(i4);
                        Log.d("checkSubTitle", trackGroupA2.a(0).toString());
                        String str4 = trackGroupA2.a(0).A;
                        if (!o.b(str4)) {
                            DetailsetAudioandSubtitleEntry detailsetAudioandSubtitleEntry2 = str2.equals(str4) ? new DetailsetAudioandSubtitleEntry(i4, str4, t.a(str4), true) : new DetailsetAudioandSubtitleEntry(i4, str4, t.a(str4), false);
                            if (!a(arrayList2, detailsetAudioandSubtitleEntry2)) {
                                arrayList2.add(detailsetAudioandSubtitleEntry2);
                            }
                        }
                    }
                }
                i2++;
                z = true;
                i = 0;
            }
        }
        DetailsetAudioandSubtitleAdapter detailsetAudioandSubtitleAdapter = new DetailsetAudioandSubtitleAdapter(context, arrayList);
        this.c = detailsetAudioandSubtitleAdapter;
        this.a.setAdapter(detailsetAudioandSubtitleAdapter);
        this.c.f(new a(arrayList, aVar));
        DetailsetAudioandSubtitleAdapter detailsetAudioandSubtitleAdapter2 = new DetailsetAudioandSubtitleAdapter(context, arrayList2);
        this.d = detailsetAudioandSubtitleAdapter2;
        this.b.setAdapter(detailsetAudioandSubtitleAdapter2);
        this.d.f(new C0005b(arrayList2, aVar));
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(false);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.translucent));
        getContentView().setSystemUiVisibility(5894);
        viewInflate.measure(0, 0);
        setSoftInputMode(3);
        update();
    }

    public void b(c cVar) {
        this.e = cVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }
}
