package b9;

import com.google.gson.Gson;
import com.mgs.carparking.dbtable.SpecialCollectionEntry;
import com.mgs.carparking.dbtable.VideoCollectionEntry;
import com.mgs.carparking.netbean.AdInfoEntry;
import com.mgs.carparking.netbean.AdSysConfEntry;
import com.mgs.carparking.netbean.BarrageListEntry;
import com.mgs.carparking.netbean.ChannnelFilterEntry;
import com.mgs.carparking.netbean.CollectionVideoEntry;
import com.mgs.carparking.netbean.ExtensionRecordEntry;
import com.mgs.carparking.netbean.ExtensionShareEntry;
import com.mgs.carparking.netbean.FeedbackRecordEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.HomeTitleEntry;
import com.mgs.carparking.netbean.HomeVideoPageEntry;
import com.mgs.carparking.netbean.HotNewSearchEntry;
import com.mgs.carparking.netbean.LoginUserEntity;
import com.mgs.carparking.netbean.MineUserInfo;
import com.mgs.carparking.netbean.OrderListEntry;
import com.mgs.carparking.netbean.RankTopicEntry;
import com.mgs.carparking.netbean.RankVideoEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.RegisterEntity;
import com.mgs.carparking.netbean.SearchExtendEntry;
import com.mgs.carparking.netbean.ShortVideoSysConfEntry;
import com.mgs.carparking.netbean.UploadFileEntry;
import com.mgs.carparking.netbean.UrgeMoreEntry;
import com.mgs.carparking.netbean.UserDeviceEntity;
import com.mgs.carparking.netbean.VideoCollectionBeanEntry;
import com.mgs.carparking.netbean.VideoComment1Entry;
import com.mgs.carparking.netbean.VideoMoreEntry;
import com.mgs.carparking.netbean.VideoShareDataEntry;
import fg.t;
import java.util.List;
import java.util.Map;
import me.goldze.mvvmhabit.http.BaseResponse;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: HttpDataSourceImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b implements a9.a {
    public static volatile b b;
    public static MediaType c = MediaType.parse("application/json; charset=utf-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f93a;

    public static b X(a aVar) {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b(aVar);
                }
            }
        }
        return b;
    }

    @Override // a9.a
    public t<BaseResponse<VideoComment1Entry>> A(Map<String, Object> map) {
        return this.f93a.A(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<RecommandVideosEntity>>> B(Map<String, Object> map) {
        return this.f93a.B(map);
    }

    @Override // a9.a
    public t<BaseResponse<UrgeMoreEntry>> C(Map<String, Object> map) {
        return this.f93a.C(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<VideoCollectionBeanEntry>>> D(Map<String, Object> map) {
        return this.f93a.D(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<HotNewSearchEntry>>> E() {
        return this.f93a.E();
    }

    @Override // a9.a
    public t<BaseResponse<AdInfoEntry>> F() {
        return this.f93a.F();
    }

    @Override // a9.a
    public t<BaseResponse<UserDeviceEntity>> G(Map<String, Object> map) {
        return this.f93a.G(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> H(Map<String, Object> map) {
        return this.f93a.H(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<BarrageListEntry>>> I(Map<String, Object> map) {
        return this.f93a.I(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<VideoCollectionEntry>>> J(Map<String, Object> map) {
        return this.f93a.J(map);
    }

    @Override // a9.a
    public t<BaseResponse<RankVideoEntry>> K(Map<String, Object> map) {
        return this.f93a.K(map);
    }

    @Override // a9.a
    public t<BaseResponse<VideoShareDataEntry>> L(Map<String, Object> map) {
        return this.f93a.L(map);
    }

    @Override // a9.a
    public t<BaseResponse<ExtensionShareEntry>> M() {
        return this.f93a.M();
    }

    @Override // a9.a
    public t<BaseResponse<List<OrderListEntry>>> N() {
        return this.f93a.N();
    }

    @Override // a9.a
    public t<BaseResponse<AdSysConfEntry>> O(Map<String, Object> map) {
        return this.f93a.O(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> P(Map<String, Object> map) {
        return this.f93a.P(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<FeedbackRecordEntry>>> Q(Map<String, Object> map) {
        return this.f93a.Q(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<ShortVideoSysConfEntry>>> R(Map<String, Object> map) {
        return this.f93a.R(map);
    }

    @Override // a9.a
    public t<BaseResponse<MineUserInfo>> S(Map<String, Object> map) {
        return this.f93a.S(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> T(Map<String, Object> map) {
        return this.f93a.H(map);
    }

    @Override // a9.a
    public t<BaseResponse<HomeVideoPageEntry>> U(Map<String, Object> map) {
        return this.f93a.U(RequestBody.create(c, new Gson().toJson(map)));
    }

    @Override // a9.a
    public t<BaseResponse<List<RecommandVideosEntity>>> V(Map<String, Object> map) {
        return this.f93a.V(RequestBody.create(c, new Gson().toJson(map)));
    }

    @Override // a9.a
    public t<BaseResponse<String>> W(Map<String, Object> map) {
        return this.f93a.T(RequestBody.create(c, new Gson().toJson(map)));
    }

    @Override // a9.a
    public t<BaseResponse<VideoMoreEntry>> a(Map<String, Object> map) {
        return this.f93a.a(map);
    }

    @Override // a9.a
    public t<BaseResponse<MineUserInfo>> b(Map<String, Object> map) {
        return this.f93a.b(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<HomeTitleEntry>>> c(Map<String, Object> map) {
        return this.f93a.c(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<SpecialCollectionEntry>>> d(Map<String, Object> map) {
        return this.f93a.d(map);
    }

    @Override // a9.a
    public t<BaseResponse<CollectionVideoEntry>> e(Map<String, Object> map) {
        return this.f93a.e(map);
    }

    @Override // a9.a
    public t<BaseResponse<RankTopicEntry>> f(Map<String, Object> map) {
        return this.f93a.f(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> g(Map<String, Object> map) {
        return this.f93a.g(map);
    }

    @Override // a9.a
    public t<BaseResponse<RecommandVideosEntity>> h(Map<String, Object> map) {
        return this.f93a.h(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> i(Map<String, Object> map) {
        return this.f93a.i(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<HomeMultipleEntry>>> j(Map<String, Object> map) {
        return this.f93a.j(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<RecommandVideosEntity>>> k(Map<String, Object> map) {
        return this.f93a.k(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<RecommandVideosEntity>>> l(Map<String, Object> map) {
        return this.f93a.l(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<ChannnelFilterEntry>>> m() {
        return this.f93a.m();
    }

    @Override // a9.a
    public t<BaseResponse<List<SearchExtendEntry>>> n(Map<String, Object> map) {
        return this.f93a.n(map);
    }

    @Override // a9.a
    public t<BaseResponse<RankVideoEntry>> o(Map<String, Object> map) {
        return this.f93a.o(map);
    }

    @Override // a9.a
    public t<BaseResponse<ExtensionRecordEntry>> p() {
        return this.f93a.p();
    }

    @Override // a9.a
    public t<BaseResponse<List<RecommandVideosEntity>>> q(Map<String, Object> map) {
        return this.f93a.q(map);
    }

    @Override // a9.a
    public t<BaseResponse<LoginUserEntity>> r(Map<String, Object> map) {
        return this.f93a.r(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> s(Map<String, Object> map) {
        return this.f93a.s(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> t(Map<String, Object> map) {
        return this.f93a.t(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> u(Map<String, Object> map) {
        return this.f93a.u(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> v(Map<String, Object> map) {
        return this.f93a.v(map);
    }

    @Override // a9.a
    public t<BaseResponse<List<RecommandVideosEntity>>> w(Map<String, Object> map) {
        return this.f93a.w(map);
    }

    @Override // a9.a
    public t<BaseResponse<String>> x(Map<String, Object> map) {
        return this.f93a.x(map);
    }

    @Override // a9.a
    public t<BaseResponse<UploadFileEntry>> y(MultipartBody.Part part) {
        return this.f93a.y(part);
    }

    @Override // a9.a
    public t<BaseResponse<RegisterEntity>> z(Map<String, Object> map) {
        return this.f93a.z(map);
    }

    public b(a aVar) {
        this.f93a = aVar;
    }
}
