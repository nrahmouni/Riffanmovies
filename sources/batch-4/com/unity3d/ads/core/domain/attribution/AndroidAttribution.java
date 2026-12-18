package com.unity3d.ads.core.domain.attribution;

import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.os.ext.SdkExtensions;
import android.view.InputEvent;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import hi.e1;
import ih.h;
import ih.s;
import ki.q;
import kotlin.Result;
import kotlin.b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import mh.c;
import mh.f;
import vh.a;
import wh.p;

/* JADX INFO: compiled from: AndroidAttribution.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"NewApi", "MissingPermission"})
public final class AndroidAttribution {
    private final ISDKDispatchers dispatchers;
    private final h measurementManager$delegate;
    private final SessionRepository sessionRepository;

    private final MeasurementManager getMeasurementManager() {
        return (MeasurementManager) this.measurementManager$delegate.getValue();
    }

    public AndroidAttribution(final Context context, ISDKDispatchers iSDKDispatchers, SessionRepository sessionRepository) {
        p.g(context, "context");
        p.g(iSDKDispatchers, "dispatchers");
        p.g(sessionRepository, "sessionRepository");
        this.dispatchers = iSDKDispatchers;
        this.sessionRepository = sessionRepository;
        this.measurementManager$delegate = b.b(new a<MeasurementManager>() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$measurementManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final MeasurementManager m19invoke() {
                return this.this$0.getMeasurementManager(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeasurementManager getMeasurementManager(Context context) {
        if (Device.getApiLevel() >= 33 && SdkExtensions.getExtensionVersion(1000000) >= 4) {
            return (MeasurementManager) context.getSystemService(MeasurementManager.class);
        }
        return null;
    }

    private final Uri getUri(String str, AdObject adObject) {
        Uri uri = Uri.parse(str);
        p.f(uri, "parse(this)");
        Uri uriBuild = uri.buildUpon().appendQueryParameter("sessionToken", ProtobufExtensionsKt.toBase64$default(this.sessionRepository.getSessionToken(), false, 1, null)).appendQueryParameter("trackingToken", ProtobufExtensionsKt.toBase64$default(adObject.getTrackingToken(), false, 1, null)).build();
        p.f(uriBuild, "baseUrl.toUri()\n        …4())\n            .build()");
        return uriBuild;
    }

    public final Object isAvailable(c<? super Boolean> cVar) {
        s sVar;
        if (Device.getApiLevel() < 33) {
            return oh.a.a(false);
        }
        if (SdkExtensions.getExtensionVersion(1000000) < 4) {
            return oh.a.a(false);
        }
        if (getMeasurementManager() == null) {
            return oh.a.a(false);
        }
        if (!AdServicesState.isAdServicesStateEnabled()) {
            return oh.a.a(false);
        }
        final f fVar = new f(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.getMeasurementApiStatus(e1.a(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$isAvailable$2$1
                @Override // android.os.OutcomeReceiver
                public /* bridge */ /* synthetic */ void onResult(Object obj) {
                    onResult(((Number) obj).intValue());
                }

                @Override // android.os.OutcomeReceiver
                public void onError(Exception exc) {
                    p.g(exc, "error");
                    c<Boolean> cVar2 = fVar;
                    Result.a aVar = Result.Companion;
                    cVar2.resumeWith(Result.constructor-impl(Boolean.FALSE));
                }

                public void onResult(int i) {
                    c<Boolean> cVar2 = fVar;
                    Result.a aVar = Result.Companion;
                    cVar2.resumeWith(Result.constructor-impl(Boolean.valueOf(i == 1)));
                }
            });
            sVar = s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            Result.a aVar = Result.Companion;
            fVar.resumeWith(Result.constructor-impl(oh.a.a(false)));
        }
        Object objA = fVar.a();
        if (objA == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objA;
    }

    public final Object registerClick(String str, AdObject adObject, c<? super Boolean> cVar) {
        WebViewContainer webViewContainer;
        q lastInputEvent;
        InputEvent inputEvent;
        s sVar;
        if (getMeasurementManager() == null) {
            return oh.a.a(false);
        }
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer != null && (webViewContainer = adPlayer.getWebViewContainer()) != null && (lastInputEvent = webViewContainer.getLastInputEvent()) != null && (inputEvent = (InputEvent) lastInputEvent.getValue()) != null) {
            final f fVar = new f(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
            MeasurementManager measurementManager = getMeasurementManager();
            if (measurementManager != null) {
                measurementManager.registerSource(getUri(str, adObject), inputEvent, e1.a(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerClick$2$1
                    @Override // android.os.OutcomeReceiver
                    public void onError(Exception exc) {
                        p.g(exc, "error");
                        c<Boolean> cVar2 = fVar;
                        Result.a aVar = Result.Companion;
                        cVar2.resumeWith(Result.constructor-impl(Boolean.FALSE));
                    }

                    @Override // android.os.OutcomeReceiver
                    public void onResult(Object obj) {
                        p.g(obj, "p0");
                        c<Boolean> cVar2 = fVar;
                        Result.a aVar = Result.Companion;
                        cVar2.resumeWith(Result.constructor-impl(Boolean.TRUE));
                    }
                });
                sVar = s.a;
            } else {
                sVar = null;
            }
            if (sVar == null) {
                Result.a aVar = Result.Companion;
                fVar.resumeWith(Result.constructor-impl(oh.a.a(false)));
            }
            Object objA = fVar.a();
            if (objA == nh.a.f()) {
                oh.f.c(cVar);
            }
            return objA;
        }
        return oh.a.a(false);
    }

    public final Object registerView(String str, AdObject adObject, c<? super Boolean> cVar) {
        if (getMeasurementManager() == null) {
            return oh.a.a(false);
        }
        final f fVar = new f(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        s sVar = null;
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), null, e1.a(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerView$2$1
                @Override // android.os.OutcomeReceiver
                public void onError(Exception exc) {
                    p.g(exc, "error");
                    c<Boolean> cVar2 = fVar;
                    Result.a aVar = Result.Companion;
                    cVar2.resumeWith(Result.constructor-impl(Boolean.FALSE));
                }

                @Override // android.os.OutcomeReceiver
                public void onResult(Object obj) {
                    p.g(obj, "p0");
                    c<Boolean> cVar2 = fVar;
                    Result.a aVar = Result.Companion;
                    cVar2.resumeWith(Result.constructor-impl(Boolean.TRUE));
                }
            });
            sVar = s.a;
        }
        if (sVar == null) {
            Result.a aVar = Result.Companion;
            fVar.resumeWith(Result.constructor-impl(oh.a.a(false)));
        }
        Object objA = fVar.a();
        if (objA == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objA;
    }
}
