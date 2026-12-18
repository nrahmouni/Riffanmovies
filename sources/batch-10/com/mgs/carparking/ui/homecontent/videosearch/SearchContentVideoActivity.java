package com.mgs.carparking.ui.homecontent.videosearch;

import ak.o;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.adapter.MyPagerListAdapter;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivitySearchVideoBinding;
import com.mgs.carparking.databinding.DialogSearchHistoryClearBinding;
import com.mgs.carparking.db.SearchHistoryDao;
import com.mgs.carparking.dbtable.SearchHistoryEntity;
import com.mgs.carparking.model.SEARCHCONTENTVIDEOVIEWMODEL;
import da.s;
import fg.k;
import fg.p;
import fg.r;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import lg.q;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import r9.j;
import r9.l;
import r9.m;
import r9.n;
import sa.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SearchContentVideoActivity extends BaseActivity<ActivitySearchVideoBinding, SEARCHCONTENTVIDEOVIEWMODEL> {
    public MyPagerListAdapter f;
    public LinearLayout.LayoutParams j;
    public DialogSearchHistoryClearBinding k;
    public Dialog l;
    public ArrayList<BaseFragment> g = new ArrayList<>();
    public ArrayList<String> h = new ArrayList<>();
    public List<SearchHistoryEntity> i = new ArrayList();
    public Handler m = new Handler();
    public String n = "";

    public class a implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).C.b();
            return true;
        }

        public a() {
        }
    }

    public class b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public b() {
        }
    }

    public class c implements r<String> {
        public void onComplete() {
        }

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public c() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(String str) {
            SearchContentVideoActivity.this.n = str.trim();
            if (!((String) ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).n.get()).equals(SearchContentVideoActivity.this.n)) {
                ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).k.set(false);
                ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).j.set(true);
            }
            if (o.b(SearchContentVideoActivity.this.n)) {
                ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).f.set(SearchContentVideoActivity.this.getResources().getString(R.string.text_cannel));
                ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).l.set(Boolean.FALSE);
                return;
            }
            if (((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).k.get()) {
                ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).f.set(SearchContentVideoActivity.this.getResources().getString(R.string.text_cannel));
            } else {
                ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).f.set(SearchContentVideoActivity.this.getResources().getString(R.string.text_home_videosearch_search));
            }
            ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).l.set(Boolean.TRUE);
            ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).F(SearchContentVideoActivity.this.n);
        }
    }

    public class d implements lg.o<i7.c, p<String>> {
        public d() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public p<String> apply(i7.c cVar) throws Exception {
            String string = cVar.e().toString();
            f9.b.c(cVar.e().toString());
            return k.just(string);
        }
    }

    public class e implements q<i7.c> {
        public e() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public boolean test(i7.c cVar) throws Exception {
            cVar.e().toString();
            return true;
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ SearchHistoryEntity a;

        public f(SearchHistoryEntity searchHistoryEntity) {
            this.a = searchHistoryEntity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).g.set(this.a.getContent());
            ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) SearchContentVideoActivity.this).b).C.b();
        }
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_search_video;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(String str) {
        SearchHistoryEntity searchHistoryEntity = new SearchHistoryEntity();
        searchHistoryEntity.setCreateTime(System.currentTimeMillis());
        searchHistoryEntity.setContent(str);
        addItemHistory(searchHistoryEntity, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).j.set(false);
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).k.set(true);
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).f.set(ak.r.a().getResources().getString(R.string.text_cannel));
        this.f.a(((ActivitySearchVideoBinding) ((BaseActivity) this).a).f);
        this.g.clear();
        this.g.add(HomeContentSearchListFragment.newInstance(0, str));
        this.g.add(HomeContentSearchListFragment.newInstance(2, str));
        this.g.add(HomeContentSearchListFragment.newInstance(1, str));
        this.f.b(this.g);
        ((ActivitySearchVideoBinding) ((BaseActivity) this).a).f.setAdapter(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(Void r2) {
        s.c((EditText) ((ActivitySearchVideoBinding) ((BaseActivity) this).a).getRoot().findViewById(R.id.et_search));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Boolean bool) {
        if (bool == null || this.i == null) {
            return;
        }
        toggleClearHistoryDialog(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Boolean bool) {
        if (((ActivitySearchVideoBinding) ((BaseActivity) this).a).b != null) {
            ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).u.set(Boolean.FALSE);
            ((ActivitySearchVideoBinding) ((BaseActivity) this).a).b.removeAllViews();
            SearchHistoryDao.getInstance().clearHistory();
        }
        Dialog dialog = this.l;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Void r2) {
        Log.i("wangyi", "内容为：" + ((String) ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).g.get()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Void r2) {
        if (AppApplication.adInfoEntry.getAd_position_3() == null || AppApplication.adInfoEntry.getAd_position_3().size() <= 0) {
            return;
        }
        da.b.j(this, ((ActivitySearchVideoBinding) ((BaseActivity) this).a).c, AppApplication.adInfoEntry.getAd_position_3());
    }

    public void addHistory(List<SearchHistoryEntity> list) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.j = layoutParams;
        layoutParams.setMargins(10, 10, 10, 10);
        ViewDataBinding viewDataBinding = ((BaseActivity) this).a;
        if (((ActivitySearchVideoBinding) viewDataBinding).b != null) {
            ((ActivitySearchVideoBinding) viewDataBinding).b.removeAllViews();
        }
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                addItemHistory(list.get(i), false);
            }
        }
    }

    public void addItemHistory(SearchHistoryEntity searchHistoryEntity, boolean z) {
        if (z && SearchHistoryDao.getInstance().insertHistory(searchHistoryEntity) == 0) {
            return;
        }
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).u.set(Boolean.TRUE);
        TextView textView = (TextView) LayoutInflater.from(this).inflate(R.layout.item_history_search, (ViewGroup) ((ActivitySearchVideoBinding) ((BaseActivity) this).a).b, false).findViewById(R.id.tv_name);
        textView.setText(searchHistoryEntity.getContent());
        textView.setOnClickListener(new f(searchHistoryEntity));
        ((ActivitySearchVideoBinding) ((BaseActivity) this).a).b.addView(textView, 0, this.j);
        if (((ActivitySearchVideoBinding) ((BaseActivity) this).a).b.getChildCount() == 11) {
            ((ActivitySearchVideoBinding) ((BaseActivity) this).a).b.removeViewAt(10);
        }
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public SEARCHCONTENTVIDEOVIEWMODEL m328initViewModel() {
        return new SEARCHCONTENTVIDEOVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    public void toggleClearHistoryDialog(boolean z) {
        if (z) {
            if (this.l == null) {
                this.l = h.a(this, this.k.getRoot(), true);
            }
            this.l.show();
        } else {
            Dialog dialog = this.l;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public void ext(EditText editText) {
        i7.b.a(editText).debounce(500L, TimeUnit.MILLISECONDS).filter(new e()).flatMap(new d()).subscribe(new c());
    }

    public void initData() {
        super.initData();
        DialogSearchHistoryClearBinding dialogSearchHistoryClearBinding = (DialogSearchHistoryClearBinding) DataBindingUtil.inflate(LayoutInflater.from(ak.r.a()), R.layout.dialog_search_history_clear, null, false);
        this.k = dialogSearchHistoryClearBinding;
        dialogSearchHistoryClearBinding.a((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b);
        ArrayList arrayListQueryHistory = SearchHistoryDao.getInstance().queryHistory();
        this.i = arrayListQueryHistory;
        if (arrayListQueryHistory.size() == 0) {
            ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).u.set(Boolean.FALSE);
        }
        addHistory(this.i);
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).E();
        for (int i = 0; i < 5; i++) {
            if (i == 0) {
                ViewDataBinding viewDataBinding = ((BaseActivity) this).a;
                ((ActivitySearchVideoBinding) viewDataBinding).e.addTab(((ActivitySearchVideoBinding) viewDataBinding).e.newTab().setText(ak.r.a().getResources().getString(R.string.text_video_type_all)));
                this.h.add(ak.r.a().getResources().getString(R.string.text_video_type_all));
            } else if (i == 1) {
                ViewDataBinding viewDataBinding2 = ((BaseActivity) this).a;
                ((ActivitySearchVideoBinding) viewDataBinding2).e.addTab(((ActivitySearchVideoBinding) viewDataBinding2).e.newTab().setText(ak.r.a().getResources().getString(R.string.text_tv)));
                this.h.add(ak.r.a().getResources().getString(R.string.text_tv));
            } else if (i == 2) {
                ViewDataBinding viewDataBinding3 = ((BaseActivity) this).a;
                ((ActivitySearchVideoBinding) viewDataBinding3).e.addTab(((ActivitySearchVideoBinding) viewDataBinding3).e.newTab().setText(ak.r.a().getResources().getString(R.string.text_movie)));
                this.h.add(ak.r.a().getResources().getString(R.string.text_movie));
            }
        }
        ((ActivitySearchVideoBinding) ((BaseActivity) this).a).e.setTabMode(0);
        this.f = new MyPagerListAdapter(getSupportFragmentManager());
        ViewDataBinding viewDataBinding4 = ((BaseActivity) this).a;
        ((ActivitySearchVideoBinding) viewDataBinding4).e.setupWithViewPager(((ActivitySearchVideoBinding) viewDataBinding4).f);
        this.f.b(this.g);
        this.f.c(this.h);
        ((ActivitySearchVideoBinding) ((BaseActivity) this).a).f.setAdapter(this.f);
        s.b().d(((ActivitySearchVideoBinding) ((BaseActivity) this).a).a);
        ((ActivitySearchVideoBinding) ((BaseActivity) this).a).a.setOnEditorActionListener(new a());
        ext(((ActivitySearchVideoBinding) ((BaseActivity) this).a).a);
        ((ActivitySearchVideoBinding) ((BaseActivity) this).a).a.addTextChangedListener(new b());
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).p.observe(this, new j(this));
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).r.observe(this, new r9.k(this));
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).q.observe(this, new l(this));
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).s.observe(this, new m(this));
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).t.observe(this, new n(this));
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).o.observe(this, new r9.o(this));
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((BaseActivity) this).b).v.observe(this, new r9.p(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ak.n.a(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.l != null) {
            this.l = null;
        }
        Handler handler = this.m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.m = null;
        }
    }
}
