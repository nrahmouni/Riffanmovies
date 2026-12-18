package com.unity3d.ads.core.data.repository;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import gatewayprotocol.v1.PiiOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.util.List;
import java.util.UUID;
import ki.b;
import ki.h;
import ki.r;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: AndroidDeviceInfoRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidDeviceInfoRepository implements DeviceInfoRepository {
    private final h<AllowedPiiOuterClass.AllowedPii> allowedPii;
    private final String analyticsUserId;
    private final DynamicDeviceInfoDataSource dynamicDeviceInfoDataSource;
    private final PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource;
    private final SessionRepository sessionRepository;
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;
    private final b<VolumeSettingsChange> volumeSettingsChange;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository$getAuidByteString$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidDeviceInfoRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository", f = "AndroidDeviceInfoRepository.kt", l = {38}, m = "getAuidByteString")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidDeviceInfoRepository.this.getAuidByteString(this);
        }
    }

    public AndroidDeviceInfoRepository(StaticDeviceInfoDataSource staticDeviceInfoDataSource, DynamicDeviceInfoDataSource dynamicDeviceInfoDataSource, PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource, SessionRepository sessionRepository) {
        p.g(staticDeviceInfoDataSource, "staticDeviceInfoDataSource");
        p.g(dynamicDeviceInfoDataSource, "dynamicDeviceInfoDataSource");
        p.g(privacyDeviceInfoDataSource, "privacyDeviceInfoDataSource");
        p.g(sessionRepository, "sessionRepository");
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.dynamicDeviceInfoDataSource = dynamicDeviceInfoDataSource;
        this.privacyDeviceInfoDataSource = privacyDeviceInfoDataSource;
        this.sessionRepository = sessionRepository;
        AllowedPiiOuterClass.AllowedPii defaultInstance = AllowedPiiOuterClass.AllowedPii.getDefaultInstance();
        p.f(defaultInstance, "getDefaultInstance()");
        this.allowedPii = r.a(defaultInstance);
        this.analyticsUserId = staticDeviceInfoDataSource.getAnalyticsUserId();
        this.volumeSettingsChange = dynamicDeviceInfoDataSource.getVolumeSettingsChange();
    }

    public StaticDeviceInfoOuterClass.StaticDeviceInfo cachedStaticDeviceInfo() {
        return this.staticDeviceInfoDataSource.fetchCached();
    }

    public h<AllowedPiiOuterClass.AllowedPii> getAllowedPii() {
        return this.allowedPii;
    }

    public String getAnalyticsUserId() {
        return this.analyticsUserId;
    }

    public String getAppName() {
        return this.staticDeviceInfoDataSource.getAppName();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object getAuidByteString(c<? super ByteString> cVar) {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object auidString = anonymousClass1.result;
        Object objF = a.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.c.b(auidString);
            anonymousClass1.label = 1;
            auidString = getAuidString(anonymousClass1);
            if (auidString == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(auidString);
        }
        String str = (String) auidString;
        if (str == null) {
            return null;
        }
        try {
            UUID uuidFromString = UUID.fromString(str);
            p.f(uuidFromString, "fromString(auidString)");
            return ProtobufExtensionsKt.toByteString(uuidFromString);
        } catch (Throwable unused) {
            return null;
        }
    }

    public Object getAuidString(c<? super String> cVar) {
        return this.staticDeviceInfoDataSource.getAuid(cVar);
    }

    public String getConnectionTypeStr() {
        return this.dynamicDeviceInfoDataSource.getConnectionTypeStr();
    }

    public int getCurrentUiTheme() {
        return this.dynamicDeviceInfoDataSource.getCurrentUiTheme();
    }

    public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
        return this.dynamicDeviceInfoDataSource.fetch();
    }

    public boolean getHasInternet() {
        return this.dynamicDeviceInfoDataSource.hasInternet();
    }

    public Object getIdfi(c<? super String> cVar) {
        return this.staticDeviceInfoDataSource.getIdfi(cVar);
    }

    public List<String> getLocaleList() {
        return this.dynamicDeviceInfoDataSource.getLocaleList();
    }

    public String getManufacturer() {
        return this.staticDeviceInfoDataSource.getManufacturer();
    }

    public String getModel() {
        return this.staticDeviceInfoDataSource.getModel();
    }

    public String getOrientation() {
        return this.dynamicDeviceInfoDataSource.getOrientation();
    }

    public String getOsVersion() {
        return this.staticDeviceInfoDataSource.getOsVersion();
    }

    public PiiOuterClass.Pii getPiiData() {
        return this.privacyDeviceInfoDataSource.fetch((AllowedPiiOuterClass.AllowedPii) getAllowedPii().getValue());
    }

    public int getRingerMode() {
        return this.dynamicDeviceInfoDataSource.getRingerMode();
    }

    public long getSystemBootTime() {
        return this.staticDeviceInfoDataSource.getSystemBootTime();
    }

    public b<VolumeSettingsChange> getVolumeSettingsChange() {
        return this.volumeSettingsChange;
    }

    public Object staticDeviceInfo(c<? super StaticDeviceInfoOuterClass.StaticDeviceInfo> cVar) {
        StaticDeviceInfoDataSource staticDeviceInfoDataSource = this.staticDeviceInfoDataSource;
        List additionalStorePackagesList = this.sessionRepository.getNativeConfiguration().getAdditionalStorePackagesList();
        p.f(additionalStorePackagesList, "sessionRepository.native…ditionalStorePackagesList");
        return staticDeviceInfoDataSource.fetch(additionalStorePackagesList, cVar);
    }
}
