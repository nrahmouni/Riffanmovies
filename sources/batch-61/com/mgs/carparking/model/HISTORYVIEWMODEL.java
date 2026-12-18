package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.db.VideoLookHistoryDao;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import i9.h0;
import i9.i0;
import i9.v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class HISTORYVIEWMODEL extends ToolbarViewModel<z8.a> {
    public ObservableBoolean n;
    public ObservableField<String> o;
    public SingleLiveEvent<VideoLookHistoryEntry> p;
    public List<VideoLookHistoryEntry> q;
    public ObservableArrayList<v1> r;
    public ObservableArrayList<v1> s;
    public c<v1> t;
    public b u;
    public b v;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        for (v1 v1Var : this.r) {
            this.s.remove(v1Var);
            VideoLookHistoryDao.getInstance().deleteHistory(v1Var.b);
        }
        if (this.s.size() == 0) {
            ((ToolbarViewModel) this).h.set(false);
            this.n.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        if (!((String) this.o.get()).equals(r.a().getResources().getString(R.string.text_all_select))) {
            Iterator it = this.s.iterator();
            while (it.hasNext()) {
                ((v1) it.next()).d.set(Boolean.FALSE);
                this.r.clear();
            }
            this.o.set(r.a().getResources().getString(R.string.text_all_select));
            return;
        }
        for (v1 v1Var : this.s) {
            v1Var.d.set(Boolean.TRUE);
            this.r.add(v1Var);
        }
        this.o.set(r.a().getResources().getString(R.string.text_unall_select));
    }

    public void m() {
        if (!this.n.get()) {
            ((ToolbarViewModel) this).j.set(ContextCompat.getDrawable(getApplication(), R.drawable.ic_edit_close));
            this.n.set(true);
            return;
        }
        this.n.set(false);
        this.r.clear();
        ((ToolbarViewModel) this).j.set(ContextCompat.getDrawable(getApplication(), R.drawable.ic_edits));
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ((v1) it.next()).d.set(Boolean.FALSE);
        }
    }

    public void p(VideoLookHistoryEntry videoLookHistoryEntry) {
        this.p.setValue(videoLookHistoryEntry);
    }

    public HISTORYVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField<>(r.a().getResources().getString(R.string.text_all_select));
        this.p = new SingleLiveEvent<>();
        this.q = new ArrayList();
        this.r = new ObservableArrayList<>();
        this.s = new ObservableArrayList<>();
        this.t = c.c(7, R.layout.item_mine_history);
        this.u = new b(new h0(this));
        this.v = new b(new i0(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.text_mine_history));
        ((ToolbarViewModel) this).h.set(true);
    }

    public void s() {
        ArrayList arrayListQueryHistory = VideoLookHistoryDao.getInstance().queryHistory();
        this.q = arrayListQueryHistory;
        if (arrayListQueryHistory.size() == 0) {
            ((ToolbarViewModel) this).h.set(false);
        } else {
            ((ToolbarViewModel) this).h.set(true);
            ((ToolbarViewModel) this).g.set("");
            ((ToolbarViewModel) this).j.set(ContextCompat.getDrawable(getApplication(), R.drawable.ic_edits));
        }
        this.s.clear();
        Iterator<VideoLookHistoryEntry> it = this.q.iterator();
        while (it.hasNext()) {
            this.s.add(new v1(this, it.next()));
        }
    }
}
