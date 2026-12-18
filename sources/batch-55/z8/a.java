package z8;

import androidx.annotation.NonNull;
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
import okhttp3.MultipartBody;

/* JADX INFO: compiled from: AppRepository.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a extends sj.a implements a9.a, a9.b {
    public static volatile a c;
    public final a9.a a;
    public final a9.b b;

    public static a Y(a9.a aVar, a9.b bVar) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(aVar, bVar);
                }
            }
        }
        return c;
    }

    public t<BaseResponse<VideoComment1Entry>> A(Map<String, Object> map) {
        return this.a.A(map);
    }

    public t<BaseResponse<List<RecommandVideosEntity>>> B(Map<String, Object> map) {
        return this.a.B(map);
    }

    public t<BaseResponse<UrgeMoreEntry>> C(Map<String, Object> map) {
        return this.a.C(map);
    }

    public t<BaseResponse<List<VideoCollectionBeanEntry>>> D(Map<String, Object> map) {
        return this.a.D(map);
    }

    public t<BaseResponse<List<HotNewSearchEntry>>> E() {
        return this.a.E();
    }

    public t<BaseResponse<AdInfoEntry>> F() {
        return this.a.F();
    }

    public t<BaseResponse<UserDeviceEntity>> G(Map<String, Object> map) {
        return this.a.G(map);
    }

    public t<BaseResponse<String>> H(Map<String, Object> map) {
        return this.a.H(map);
    }

    public t<BaseResponse<List<BarrageListEntry>>> I(Map<String, Object> map) {
        return this.a.I(map);
    }

    public t<BaseResponse<List<VideoCollectionEntry>>> J(Map<String, Object> map) {
        return this.a.J(map);
    }

    public t<BaseResponse<RankVideoEntry>> K(Map<String, Object> map) {
        return this.a.K(map);
    }

    public t<BaseResponse<VideoShareDataEntry>> L(Map<String, Object> map) {
        return this.a.L(map);
    }

    public t<BaseResponse<ExtensionShareEntry>> M() {
        return this.a.M();
    }

    public t<BaseResponse<List<OrderListEntry>>> N() {
        return this.a.N();
    }

    public t<BaseResponse<AdSysConfEntry>> O(Map<String, Object> map) {
        return this.a.O(map);
    }

    public t<BaseResponse<String>> P(Map<String, Object> map) {
        return this.a.P(map);
    }

    public t<BaseResponse<List<FeedbackRecordEntry>>> Q(Map<String, Object> map) {
        return this.a.Q(map);
    }

    public t<BaseResponse<List<ShortVideoSysConfEntry>>> R(Map<String, Object> map) {
        return this.a.R(map);
    }

    public t<BaseResponse<MineUserInfo>> S(Map<String, Object> map) {
        return this.a.S(map);
    }

    public t<BaseResponse<String>> T(Map<String, Object> map) {
        return this.a.T(map);
    }

    public t<BaseResponse<HomeVideoPageEntry>> U(Map<String, Object> map) {
        return this.a.U(map);
    }

    public t<BaseResponse<List<RecommandVideosEntity>>> V(Map<String, Object> map) {
        return this.a.V(map);
    }

    public t<BaseResponse<String>> W(Map<String, Object> map) {
        return this.a.W(map);
    }

    public t<BaseResponse<VideoMoreEntry>> a(Map<String, Object> map) {
        return this.a.a(map);
    }

    public t<BaseResponse<MineUserInfo>> b(Map<String, Object> map) {
        return this.a.b(map);
    }

    public t<BaseResponse<List<HomeTitleEntry>>> c(Map<String, Object> map) {
        return this.a.c(map);
    }

    public t<BaseResponse<List<SpecialCollectionEntry>>> d(Map<String, Object> map) {
        return this.a.d(map);
    }

    public t<BaseResponse<CollectionVideoEntry>> e(Map<String, Object> map) {
        return this.a.e(map);
    }

    public t<BaseResponse<RankTopicEntry>> f(Map<String, Object> map) {
        return this.a.f(map);
    }

    public t<BaseResponse<String>> g(Map<String, Object> map) {
        return this.a.g(map);
    }

    public t<BaseResponse<RecommandVideosEntity>> h(Map<String, Object> map) {
        return this.a.h(map);
    }

    public t<BaseResponse<String>> i(Map<String, Object> map) {
        return this.a.i(map);
    }

    public t<BaseResponse<List<HomeMultipleEntry>>> j(Map<String, Object> map) {
        return this.a.j(map);
    }

    public t<BaseResponse<List<RecommandVideosEntity>>> k(Map<String, Object> map) {
        return this.a.k(map);
    }

    public t<BaseResponse<List<RecommandVideosEntity>>> l(Map<String, Object> map) {
        return this.a.l(map);
    }

    public t<BaseResponse<List<ChannnelFilterEntry>>> m() {
        return this.a.m();
    }

    public t<BaseResponse<List<SearchExtendEntry>>> n(Map<String, Object> map) {
        return this.a.n(map);
    }

    public t<BaseResponse<RankVideoEntry>> o(Map<String, Object> map) {
        return this.a.o(map);
    }

    public t<BaseResponse<ExtensionRecordEntry>> p() {
        return this.a.p();
    }

    public t<BaseResponse<List<RecommandVideosEntity>>> q(Map<String, Object> map) {
        return this.a.q(map);
    }

    public t<BaseResponse<LoginUserEntity>> r(Map<String, Object> map) {
        return this.a.r(map);
    }

    public t<BaseResponse<String>> s(Map<String, Object> map) {
        return this.a.s(map);
    }

    public t<BaseResponse<String>> t(Map<String, Object> map) {
        return this.a.t(map);
    }

    public t<BaseResponse<String>> u(Map<String, Object> map) {
        return this.a.u(map);
    }

    public t<BaseResponse<String>> v(Map<String, Object> map) {
        return this.a.v(map);
    }

    public t<BaseResponse<List<RecommandVideosEntity>>> w(Map<String, Object> map) {
        return this.a.w(map);
    }

    public t<BaseResponse<String>> x(Map<String, Object> map) {
        return this.a.x(map);
    }

    public t<BaseResponse<UploadFileEntry>> y(MultipartBody.Part part) {
        return this.a.y(part);
    }

    public t<BaseResponse<RegisterEntity>> z(Map<String, Object> map) {
        return this.a.z(map);
    }

    public a(@NonNull a9.a aVar, @NonNull a9.b bVar) {
        this.a = aVar;
        this.b = bVar;
    }
}
