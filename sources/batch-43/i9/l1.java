package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.EXTENSIONRECORDVIEWMODEL;
import com.mgs.carparking.netbean.ExtensionRecordEntry;

/* JADX INFO: compiled from: ITEMEXTENSIONRECORDVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class l1 extends mj.c<EXTENSIONRECORDVIEWMODEL> {
    public ExtensionRecordEntry.InvitedList b;
    public ObservableField<String> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f156e;

    public l1(@NonNull EXTENSIONRECORDVIEWMODEL extensionrecordviewmodel, ExtensionRecordEntry.InvitedList invitedList) {
        super(extensionrecordviewmodel);
        this.c = new ObservableField<>();
        this.f155d = new ObservableField<>();
        this.f156e = new ObservableField<>();
        this.b = invitedList;
        this.c.set(invitedList.getHead_img());
        this.f155d.set(invitedList.getNickname());
        this.f156e.set(ak.r.a().getResources().getString(R.string.str_extension_histroy_register_time) + invitedList.getCreate_at());
    }
}
