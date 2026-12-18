package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.ORDERLISTVIEWMODEL;
import com.mgs.carparking.netbean.OrderListEntry;
import com.vungle.ads.internal.Constants;

/* JADX INFO: compiled from: ITEMORDERLISTVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d2 extends mj.c<ORDERLISTVIEWMODEL> {
    public OrderListEntry b;
    public ObservableField<String> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f156e;
    public ObservableField<String> f;
    public ObservableField<String> g;

    public d2(@NonNull ORDERLISTVIEWMODEL orderlistviewmodel, OrderListEntry orderListEntry) {
        super(orderlistviewmodel);
        this.c = new ObservableField<>();
        this.f155d = new ObservableField<>();
        this.f156e = new ObservableField<>();
        this.f = new ObservableField<>();
        this.g = new ObservableField<>();
        this.b = orderListEntry;
        if (orderListEntry.getPay_status().equals(Constants.AD_VISIBILITY_INVISIBLE)) {
            this.f156e.set(ak.r.a().getResources().getString(R.string.str_order_status1));
        } else {
            this.f156e.set(ak.r.a().getResources().getString(R.string.str_order_status));
        }
        this.g.set(orderListEntry.getTitle());
        this.f.set(orderListEntry.getPrice());
        this.f155d.set(ak.r.a().getResources().getString(R.string.str_order_id) + ":" + String.valueOf(orderListEntry.getId()));
    }
}
