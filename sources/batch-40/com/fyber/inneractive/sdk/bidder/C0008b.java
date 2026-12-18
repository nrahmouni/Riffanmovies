package com.fyber.inneractive.sdk.bidder;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.Topic;
import android.app.NotificationManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.W;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveUserConfig;
import com.fyber.inneractive.sdk.protobuf.U;
import com.fyber.inneractive.sdk.protobuf.Z;
import com.fyber.inneractive.sdk.protobuf.a0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.bidder.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class C0008b implements InterfaceC0011e, W, com.fyber.inneractive.sdk.config.cellular.h {
    public static final C0008b h = new C0008b();
    public final C0017k a;
    public final com.fyber.inneractive.sdk.serverapi.c b;
    public final C0010d c;
    public C0012f d;
    public final AtomicReference e = new AtomicReference(null);
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final Object g = new Object();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final byte[] a() {
        JSONArray jSONArrayA;
        L l;
        byte b;
        byte b2;
        S s;
        L l2;
        String str;
        C0017k c0017k = this.a;
        ((U) c0017k).b = (a0) ((U) c0017k).b.dynamicMethod(Z.NEW_MUTABLE_INSTANCE);
        C0017k c0017k2 = this.a;
        this.c.getClass();
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA = AbstractC0014h.a("1.2");
        c0017k2.c();
        TokenParametersOuterClass.TokenParameters.access$9300((TokenParametersOuterClass.TokenParameters) ((U) c0017k2).b, nullableStringA);
        if (this.e.get() != null) {
            this.c.a();
        }
        C0017k c0017k3 = this.a;
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA2 = AbstractC0014h.a(this.c.b);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$9600((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA2);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA3 = AbstractC0014h.a(this.c.c);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$9900((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA3);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA4 = AbstractC0014h.a(this.c.d);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$10200((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA4);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA5 = AbstractC0014h.a(this.c.e);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$10500((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA5);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA6 = AbstractC0014h.a(this.c.f);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$10800((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA6);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA7 = AbstractC0014h.a("Android");
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$11100((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA7);
        TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt32A = AbstractC0014h.a(Build.VERSION.SDK_INT);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$11400((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableUInt32A);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA8 = AbstractC0014h.a(Build.VERSION.RELEASE);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$11700((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA8);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA9 = AbstractC0014h.a(this.c.g);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$12000((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA9);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA10 = AbstractC0014h.a(this.c.h);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$14100((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA10);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA11 = AbstractC0014h.a(this.c.i);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$14400((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA11);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA12 = AbstractC0014h.a(this.c.j);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$14700((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA12);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA13 = AbstractC0014h.a(this.c.k);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$15000((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA13);
        Long l3 = this.c.l;
        x xVarNewBuilder = TokenParametersOuterClass.TokenParameters.NullableSInt32.newBuilder();
        if (l3 != null) {
            int iIntValue = l3.intValue();
            xVarNewBuilder.c();
            TokenParametersOuterClass.TokenParameters.NullableSInt32.access$6800((TokenParametersOuterClass.TokenParameters.NullableSInt32) ((U) xVarNewBuilder).b, iIntValue);
        }
        TokenParametersOuterClass.TokenParameters.NullableSInt32 nullableSInt32 = (TokenParametersOuterClass.TokenParameters.NullableSInt32) xVarNewBuilder.a();
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$17300((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableSInt32);
        IAConfigManager iAConfigManager = IAConfigManager.O;
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA14 = AbstractC0014h.a(iAConfigManager.D.g);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$17900((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA14);
        TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt32A2 = AbstractC0014h.a(this.c.m);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$12600((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableUInt32A2);
        TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt32A3 = AbstractC0014h.a(this.c.n);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$12900((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableUInt32A3);
        EnumC0023q enumC0023q = this.c.o;
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$13600((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, enumC0023q);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA15 = AbstractC0014h.a(this.c.p);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$15300((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA15);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA16 = AbstractC0014h.a(this.c.H);
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$13200((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA16);
        this.c.getClass();
        com.fyber.inneractive.sdk.ignite.l lVar = iAConfigManager.E.p;
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA17 = AbstractC0014h.a(lVar != null ? lVar.getOdt() : "");
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$31900((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableStringA17);
        Integer numA = com.fyber.inneractive.sdk.serverapi.b.a();
        z zVarNewBuilder = TokenParametersOuterClass.TokenParameters.NullableUInt32.newBuilder();
        if (numA != null) {
            int iIntValue2 = numA.intValue();
            zVarNewBuilder.c();
            TokenParametersOuterClass.TokenParameters.NullableUInt32.access$7200((TokenParametersOuterClass.TokenParameters.NullableUInt32) ((U) zVarNewBuilder).b, iIntValue2);
        }
        TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt32 = (TokenParametersOuterClass.TokenParameters.NullableUInt32) zVarNewBuilder.a();
        c0017k3.c();
        TokenParametersOuterClass.TokenParameters.access$34000((TokenParametersOuterClass.TokenParameters) ((U) c0017k3).b, nullableUInt32);
        com.fyber.inneractive.sdk.config.g gVar = iAConfigManager.D;
        if (gVar != null) {
            C0017k c0017k4 = this.a;
            if (gVar.d == null) {
                gVar.e = gVar.h();
            }
            if (com.fyber.inneractive.sdk.util.o.a == null) {
                str = null;
            } else {
                str = gVar.d;
                if (str == null) {
                    str = gVar.e;
                }
            }
            TokenParametersOuterClass.TokenParameters.NullableString nullableStringA18 = AbstractC0014h.a(str);
            c0017k4.c();
            TokenParametersOuterClass.TokenParameters.access$16700((TokenParametersOuterClass.TokenParameters) ((U) c0017k4).b, nullableStringA18);
            TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA = AbstractC0014h.a(gVar.d());
            c0017k4.c();
            TokenParametersOuterClass.TokenParameters.access$16400((TokenParametersOuterClass.TokenParameters) ((U) c0017k4).b, nullableBoolA);
            TokenParametersOuterClass.TokenParameters.NullableString nullableStringA19 = AbstractC0014h.a(com.fyber.inneractive.sdk.util.o.a == null ? null : gVar.h);
            c0017k4.c();
            TokenParametersOuterClass.TokenParameters.access$17000((TokenParametersOuterClass.TokenParameters) ((U) c0017k4).b, nullableStringA19);
            TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA2 = AbstractC0014h.a(com.fyber.inneractive.sdk.util.o.a == null ? null : gVar.i);
            c0017k4.c();
            TokenParametersOuterClass.TokenParameters.access$30400((TokenParametersOuterClass.TokenParameters) ((U) c0017k4).b, nullableBoolA2);
            Boolean bool = gVar.j;
            if (bool != null && bool.booleanValue()) {
                C0017k c0017k5 = this.a;
                TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA3 = AbstractC0014h.a(bool);
                c0017k5.c();
                TokenParametersOuterClass.TokenParameters.access$31600((TokenParametersOuterClass.TokenParameters) ((U) c0017k5).b, nullableBoolA3);
            }
        }
        char c = 0;
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            C0017k c0017k6 = this.a;
            com.fyber.inneractive.sdk.config.v vVar = com.fyber.inneractive.sdk.config.u.a.b;
            boolean z = vVar != null ? vVar.b : false;
            c0017k6.c();
            TokenParametersOuterClass.TokenParameters.access$16200((TokenParametersOuterClass.TokenParameters) ((U) c0017k6).b, z);
        }
        C0017k c0017k7 = this.a;
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA20 = AbstractC0014h.a(this.c.q);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$18200((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableStringA20);
        D d = this.c.r;
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$21500((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, d);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA4 = AbstractC0014h.a(this.c.B);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$21700((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA4);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA5 = AbstractC0014h.a(this.c.s);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$22300((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA5);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA6 = AbstractC0014h.a(this.c.t);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$22600((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA6);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA7 = AbstractC0014h.a(this.c.u);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$23200((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA7);
        boolean z2 = this.c.v;
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$23500((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, z2);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA8 = AbstractC0014h.a(this.c.w);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$23700((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA8);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA9 = AbstractC0014h.a(this.c.x);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$24000((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA9);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA10 = AbstractC0014h.a(this.c.y);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$24300((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA10);
        TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt32A4 = AbstractC0014h.a(this.c.z);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$25500((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableUInt32A4);
        String str2 = this.c.C;
        z zVarNewBuilder2 = TokenParametersOuterClass.TokenParameters.NullableUInt32.newBuilder();
        if (!TextUtils.isEmpty(str2)) {
            int i = Integer.parseInt(str2);
            zVarNewBuilder2.c();
            TokenParametersOuterClass.TokenParameters.NullableUInt32.access$7200((TokenParametersOuterClass.TokenParameters.NullableUInt32) ((U) zVarNewBuilder2).b, i);
        }
        TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt33 = (TokenParametersOuterClass.TokenParameters.NullableUInt32) zVarNewBuilder2.a();
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$22000((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableUInt33);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA11 = AbstractC0014h.a(Boolean.valueOf(TextUtils.equals(iAConfigManager.x.a(UnitDisplayType.INTERSTITIAL, "LAST_VAST_SKIPED"), "1")));
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$27700((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA11);
        TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt32A5 = AbstractC0014h.a(this.c.D);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$18700((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableUInt32A5);
        InneractiveUserConfig.Gender gender = this.c.E;
        N n = gender == InneractiveUserConfig.Gender.FEMALE ? N.FEMALE : gender == InneractiveUserConfig.Gender.MALE ? N.MALE : N.UNKNOWN;
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$19100((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, n);
        TokenParametersOuterClass.TokenParameters.NullableString nullableStringA21 = AbstractC0014h.a(this.c.G);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$19300((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableStringA21);
        boolean z3 = this.c.F;
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$18500((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, z3);
        TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA12 = AbstractC0014h.a(this.c.L);
        c0017k7.c();
        TokenParametersOuterClass.TokenParameters.access$32200((TokenParametersOuterClass.TokenParameters) ((U) c0017k7).b, nullableBoolA12);
        com.fyber.inneractive.sdk.config.v vVar2 = com.fyber.inneractive.sdk.config.u.a.b;
        if (vVar2 != null ? vVar2.c : false) {
            C0017k c0017k8 = this.a;
            TokenParametersOuterClass.TokenParameters.NullableString nullableStringA22 = AbstractC0014h.a(this.c.A);
            c0017k8.c();
            TokenParametersOuterClass.TokenParameters.access$24600((TokenParametersOuterClass.TokenParameters) ((U) c0017k8).b, nullableStringA22);
        } else {
            C0017k c0017k9 = this.a;
            TokenParametersOuterClass.TokenParameters.NullableString nullableStringA23 = AbstractC0014h.a(this.c.A);
            c0017k9.c();
            TokenParametersOuterClass.TokenParameters.access$24900((TokenParametersOuterClass.TokenParameters) ((U) c0017k9).b, nullableStringA23);
        }
        UnitDisplayType[] unitDisplayTypeArrValues = UnitDisplayType.values();
        int length = unitDisplayTypeArrValues.length;
        int i2 = 0;
        while (true) {
            byte b3 = 2;
            if (i2 >= length) {
                com.fyber.inneractive.sdk.serverapi.c cVar = this.b;
                cVar.getClass();
                com.fyber.inneractive.sdk.config.global.r rVarA = com.fyber.inneractive.sdk.config.global.r.a();
                cVar.a = rVarA;
                rVarA.a(false, "");
                com.fyber.inneractive.sdk.config.global.r rVar = this.b.a;
                if (rVar != null) {
                    jSONArrayA = com.fyber.inneractive.sdk.config.global.g.a(rVar.b, true);
                    IAlog.a("%s: active experiments json set = %s", new Object[]{"SupportedFeaturesProvider", jSONArrayA});
                } else {
                    jSONArrayA = null;
                }
                if (jSONArrayA != null) {
                    for (int i3 = 0; i3 < jSONArrayA.length(); i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayA.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            C0020n c0020nNewBuilder = TokenParametersOuterClass.TokenParameters.Experiment.newBuilder();
                            String strOptString = jSONObjectOptJSONObject.optString("id");
                            c0020nNewBuilder.c();
                            TokenParametersOuterClass.TokenParameters.Experiment.access$4700((TokenParametersOuterClass.TokenParameters.Experiment) ((U) c0020nNewBuilder).b, strOptString);
                            String strOptString2 = jSONObjectOptJSONObject.optString("v");
                            c0020nNewBuilder.c();
                            TokenParametersOuterClass.TokenParameters.Experiment.access$5000((TokenParametersOuterClass.TokenParameters.Experiment) ((U) c0020nNewBuilder).b, strOptString2);
                            C0017k c0017k10 = this.a;
                            TokenParametersOuterClass.TokenParameters.Experiment experiment = (TokenParametersOuterClass.TokenParameters.Experiment) c0020nNewBuilder.a();
                            c0017k10.c();
                            TokenParametersOuterClass.TokenParameters.access$29300((TokenParametersOuterClass.TokenParameters) ((U) c0017k10).b, experiment);
                        }
                    }
                }
                C0017k c0017k11 = this.a;
                int i5 = com.fyber.inneractive.sdk.config.k.a;
                String property = System.getProperty("ia.testEnvironmentConfiguration.number");
                z zVarNewBuilder3 = TokenParametersOuterClass.TokenParameters.NullableUInt32.newBuilder();
                if (!TextUtils.isEmpty(property)) {
                    int i6 = Integer.parseInt(property);
                    zVarNewBuilder3.c();
                    TokenParametersOuterClass.TokenParameters.NullableUInt32.access$7200((TokenParametersOuterClass.TokenParameters.NullableUInt32) ((U) zVarNewBuilder3).b, i6);
                }
                TokenParametersOuterClass.TokenParameters.NullableUInt32 nullableUInt34 = (TokenParametersOuterClass.TokenParameters.NullableUInt32) zVarNewBuilder3.a();
                c0017k11.c();
                TokenParametersOuterClass.TokenParameters.access$29800((TokenParametersOuterClass.TokenParameters) ((U) c0017k11).b, nullableUInt34);
                C0017k c0017k12 = this.a;
                TokenParametersOuterClass.TokenParameters.NullableString nullableStringA24 = AbstractC0014h.a(System.getProperty("ia.testEnvironmentConfiguration.response"));
                c0017k12.c();
                TokenParametersOuterClass.TokenParameters.access$30100((TokenParametersOuterClass.TokenParameters) ((U) c0017k12).b, nullableStringA24);
                C0017k c0017k13 = this.a;
                TokenParametersOuterClass.TokenParameters.NullableString nullableStringA25 = AbstractC0014h.a(this.c.I);
                c0017k13.c();
                TokenParametersOuterClass.TokenParameters.access$30700((TokenParametersOuterClass.TokenParameters) ((U) c0017k13).b, nullableStringA25);
                C0017k c0017k14 = this.a;
                TokenParametersOuterClass.TokenParameters.NullableString nullableStringA26 = AbstractC0014h.a(this.c.J);
                c0017k14.c();
                TokenParametersOuterClass.TokenParameters.access$31000((TokenParametersOuterClass.TokenParameters) ((U) c0017k14).b, nullableStringA26);
                if (this.c.K) {
                    C0017k c0017k15 = this.a;
                    TokenParametersOuterClass.TokenParameters.NullableBool nullableBoolA13 = AbstractC0014h.a(Boolean.TRUE);
                    c0017k15.c();
                    TokenParametersOuterClass.TokenParameters.access$31300((TokenParametersOuterClass.TokenParameters) ((U) c0017k15).b, nullableBoolA13);
                }
                ArrayList<EncryptedTopic> arrayList = this.c.M;
                if (IAConfigManager.c() && arrayList != null && !arrayList.isEmpty()) {
                    for (EncryptedTopic encryptedTopic : arrayList) {
                        C0018l c0018lNewBuilder = TokenParametersOuterClass.TokenParameters.EncryptedTopic.newBuilder();
                        byte[] encryptedTopic2 = encryptedTopic.getEncryptedTopic();
                        com.fyber.inneractive.sdk.protobuf.q qVar = com.fyber.inneractive.sdk.protobuf.s.b;
                        int length2 = encryptedTopic2.length;
                        com.fyber.inneractive.sdk.protobuf.s.a(0, length2, encryptedTopic2.length);
                        com.fyber.inneractive.sdk.protobuf.o oVar = com.fyber.inneractive.sdk.protobuf.s.c;
                        com.fyber.inneractive.sdk.protobuf.q qVar2 = new com.fyber.inneractive.sdk.protobuf.q(oVar.a(encryptedTopic2, 0, length2));
                        c0018lNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.EncryptedTopic.access$7600((TokenParametersOuterClass.TokenParameters.EncryptedTopic) ((U) c0018lNewBuilder).b, qVar2);
                        String keyIdentifier = encryptedTopic.getKeyIdentifier();
                        c0018lNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.EncryptedTopic.access$7800((TokenParametersOuterClass.TokenParameters.EncryptedTopic) ((U) c0018lNewBuilder).b, keyIdentifier);
                        byte[] encapsulatedKey = encryptedTopic.getEncapsulatedKey();
                        int length3 = encapsulatedKey.length;
                        com.fyber.inneractive.sdk.protobuf.s.a(0, length3, encapsulatedKey.length);
                        com.fyber.inneractive.sdk.protobuf.q qVar3 = new com.fyber.inneractive.sdk.protobuf.q(oVar.a(encapsulatedKey, 0, length3));
                        c0018lNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.EncryptedTopic.access$8100((TokenParametersOuterClass.TokenParameters.EncryptedTopic) ((U) c0018lNewBuilder).b, qVar3);
                        TokenParametersOuterClass.TokenParameters.EncryptedTopic encryptedTopic3 = (TokenParametersOuterClass.TokenParameters.EncryptedTopic) c0018lNewBuilder.a();
                        C0017k c0017k16 = this.a;
                        c0017k16.c();
                        TokenParametersOuterClass.TokenParameters.access$32900((TokenParametersOuterClass.TokenParameters) ((U) c0017k16).b, encryptedTopic3);
                    }
                }
                ArrayList<Topic> arrayList2 = this.c.N;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    for (Topic topic : arrayList2) {
                        G gNewBuilder = TokenParametersOuterClass.TokenParameters.Topic.newBuilder();
                        int topicId = topic.getTopicId();
                        gNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.Topic.access$8500((TokenParametersOuterClass.TokenParameters.Topic) ((U) gNewBuilder).b, topicId);
                        long modelVersion = topic.getModelVersion();
                        gNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.Topic.access$8900((TokenParametersOuterClass.TokenParameters.Topic) ((U) gNewBuilder).b, modelVersion);
                        long taxonomyVersion = topic.getTaxonomyVersion();
                        gNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.Topic.access$8700((TokenParametersOuterClass.TokenParameters.Topic) ((U) gNewBuilder).b, taxonomyVersion);
                        TokenParametersOuterClass.TokenParameters.Topic topic2 = (TokenParametersOuterClass.TokenParameters.Topic) gNewBuilder.a();
                        C0017k c0017k17 = this.a;
                        c0017k17.c();
                        TokenParametersOuterClass.TokenParameters.access$33500((TokenParametersOuterClass.TokenParameters) ((U) c0017k17).b, topic2);
                    }
                }
                return ((TokenParametersOuterClass.TokenParameters) this.a.a()).toByteArray();
            }
            UnitDisplayType unitDisplayType = unitDisplayTypeArrValues[i2];
            if (!unitDisplayType.isDeprecated()) {
                int[] iArr = AbstractC0013g.a;
                int i7 = iArr[unitDisplayType.ordinal()];
                if (i7 == 1) {
                    l = L.BANNER;
                } else if (i7 == 2) {
                    l = L.INTERSTITIAL;
                } else if (i7 != 3) {
                    l = i7 != 4 ? L.UNITDISPLAYTYPEUNKNOWN : L.MRECT;
                } else {
                    l = L.REWARDED;
                }
                com.fyber.inneractive.sdk.serverapi.a aVar = com.fyber.inneractive.sdk.serverapi.b.a;
                IAConfigManager iAConfigManager2 = IAConfigManager.O;
                String strA = iAConfigManager2.x.a(unitDisplayType, "LAST_DOMAIN_SHOWED");
                if (!TextUtils.isEmpty(strA) && strA.contains(",")) {
                    strA = strA.split(",")[c];
                }
                if (!TextUtils.isEmpty(strA)) {
                    C0017k c0017k18 = this.a;
                    r rVarNewBuilder = TokenParametersOuterClass.TokenParameters.LastAdomain.newBuilder();
                    rVarNewBuilder.c();
                    TokenParametersOuterClass.TokenParameters.LastAdomain.access$400((TokenParametersOuterClass.TokenParameters.LastAdomain) ((U) rVarNewBuilder).b, strA);
                    rVarNewBuilder.c();
                    TokenParametersOuterClass.TokenParameters.LastAdomain.access$200((TokenParametersOuterClass.TokenParameters.LastAdomain) ((U) rVarNewBuilder).b, l);
                    TokenParametersOuterClass.TokenParameters.LastAdomain lastAdomain = (TokenParametersOuterClass.TokenParameters.LastAdomain) rVarNewBuilder.a();
                    c0017k18.c();
                    TokenParametersOuterClass.TokenParameters.access$25900((TokenParametersOuterClass.TokenParameters) ((U) c0017k18).b, lastAdomain);
                }
                String strA2 = iAConfigManager2.x.a(unitDisplayType, "LAST_APP_BUNDLE_ID");
                if (!TextUtils.isEmpty(strA2)) {
                    C0017k c0017k19 = this.a;
                    t tVarNewBuilder = TokenParametersOuterClass.TokenParameters.LastAdvertisedBundle.newBuilder();
                    tVarNewBuilder.c();
                    TokenParametersOuterClass.TokenParameters.LastAdvertisedBundle.access$1200((TokenParametersOuterClass.TokenParameters.LastAdvertisedBundle) ((U) tVarNewBuilder).b, strA2);
                    tVarNewBuilder.c();
                    TokenParametersOuterClass.TokenParameters.LastAdvertisedBundle.access$1000((TokenParametersOuterClass.TokenParameters.LastAdvertisedBundle) ((U) tVarNewBuilder).b, l);
                    TokenParametersOuterClass.TokenParameters.LastAdvertisedBundle lastAdvertisedBundle = (TokenParametersOuterClass.TokenParameters.LastAdvertisedBundle) tVarNewBuilder.a();
                    c0017k19.c();
                    TokenParametersOuterClass.TokenParameters.access$26500((TokenParametersOuterClass.TokenParameters) ((U) c0017k19).b, lastAdvertisedBundle);
                }
                if (TextUtils.equals(iAConfigManager2.x.a(unitDisplayType, "LAST_CLICKED"), "1")) {
                    C0017k c0017k20 = this.a;
                    int i8 = iArr[unitDisplayType.ordinal()];
                    if (i8 == 1) {
                        b = 3;
                        b2 = 4;
                        l2 = L.BANNER;
                    } else if (i8 != 2) {
                        b = 3;
                        if (i8 != 3) {
                            b2 = 4;
                            l2 = i8 != 4 ? L.UNITDISPLAYTYPEUNKNOWN : L.MRECT;
                        } else {
                            b2 = 4;
                            l2 = L.REWARDED;
                        }
                    } else {
                        b = 3;
                        b2 = 4;
                        l2 = L.INTERSTITIAL;
                    }
                    c0017k20.c();
                    TokenParametersOuterClass.TokenParameters.access$27100((TokenParametersOuterClass.TokenParameters) ((U) c0017k20).b, l2);
                } else {
                    b = 3;
                    b2 = 4;
                }
                a("display", unitDisplayType, l);
                if (unitDisplayType.isFullscreenUnit()) {
                    a("video", unitDisplayType, l);
                    String strA3 = iAConfigManager2.x.a(unitDisplayType, "LAST_VAST_CLICKED_TYPE");
                    if (!TextUtils.isEmpty(strA3)) {
                        C0017k c0017k21 = this.a;
                        A aNewBuilder = TokenParametersOuterClass.TokenParameters.PriorVideoClickType.newBuilder();
                        strA3.getClass();
                        switch (strA3.hashCode()) {
                            case 49:
                                b3 = strA3.equals("1") ? (byte) 0 : (byte) -1;
                                break;
                            case 50:
                                b3 = strA3.equals("2") ? (byte) 1 : (byte) -1;
                                break;
                            case 51:
                                if (!strA3.equals("3")) {
                                    b3 = -1;
                                }
                                break;
                            case 52:
                                b3 = strA3.equals("4") ? b : (byte) -1;
                                break;
                            case 53:
                                b3 = strA3.equals("5") ? b2 : (byte) -1;
                                break;
                            default:
                                b3 = -1;
                                break;
                        }
                        switch (b3) {
                            case 0:
                                s = S.CTABUTTON;
                                break;
                            case 1:
                                s = S.COMPANION;
                                break;
                            case 2:
                                s = S.VIDEOVIEW;
                                break;
                            case 3:
                                s = S.APPINFO;
                                break;
                            case 4:
                                s = S.STOREPROMO;
                                break;
                            default:
                                s = S.NOCLICK;
                                break;
                        }
                        aNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.PriorVideoClickType.access$2100((TokenParametersOuterClass.TokenParameters.PriorVideoClickType) ((U) aNewBuilder).b, s);
                        aNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.PriorVideoClickType.access$1800((TokenParametersOuterClass.TokenParameters.PriorVideoClickType) ((U) aNewBuilder).b, l);
                        TokenParametersOuterClass.TokenParameters.PriorVideoClickType priorVideoClickType = (TokenParametersOuterClass.TokenParameters.PriorVideoClickType) aNewBuilder.a();
                        c0017k21.c();
                        TokenParametersOuterClass.TokenParameters.access$28100((TokenParametersOuterClass.TokenParameters) ((U) c0017k21).b, priorVideoClickType);
                    }
                }
            }
            i2++;
            c = 0;
        }
    }

    public final void b() {
        if (this.f.compareAndSet(false, true)) {
            try {
                this.e.set(Base64.encodeToString(a(), 2));
            } catch (Throwable th) {
                IAlog.b("Failed to generate token with error: %s", new Object[]{th.getMessage()});
            }
            this.f.set(false);
        }
    }

    public final void c() {
        int currentInterruptionFilter = ((NotificationManager) com.fyber.inneractive.sdk.util.o.a.getSystemService("notification")).getCurrentInterruptionFilter();
        boolean z = currentInterruptionFilter >= 2 && currentInterruptionFilter <= 4;
        Boolean bool = this.c.x;
        if (bool == null || bool.booleanValue() != z) {
            this.c.x = Boolean.valueOf(z);
            d();
        }
    }

    public final void d() {
        com.fyber.inneractive.sdk.util.r.a.execute(new RunnableC0007a(this));
    }

    public C0008b() {
        com.fyber.inneractive.sdk.config.cellular.a aVar;
        com.fyber.inneractive.sdk.serverapi.c cVar = new com.fyber.inneractive.sdk.serverapi.c(com.fyber.inneractive.sdk.config.global.r.a());
        this.b = cVar;
        C0010d c0010d = new C0010d(cVar);
        this.c = c0010d;
        this.a = TokenParametersOuterClass.TokenParameters.newBuilder();
        IAConfigManager iAConfigManager = IAConfigManager.O;
        iAConfigManager.x.d = this;
        if (iAConfigManager.u.b.a(true, "bidding_token_wait_for_ua")) {
            iAConfigManager.y.e();
            c0010d.b = iAConfigManager.y.a();
        }
        if (!InneractiveAdManager.isCurrentUserAChild() && (aVar = iAConfigManager.N) != null) {
            try {
                aVar.c.add(this);
            } catch (Throwable th) {
                IAlog.a("failed to add network observer", th, new Object[0]);
            }
        }
        C0012f c0012f = new C0012f(this);
        this.d = c0012f;
        c0012f.a();
    }

    public final void a(com.fyber.inneractive.sdk.util.Z z) {
        if (TextUtils.equals(this.c.q, z.b())) {
            return;
        }
        this.c.q = z.b();
        d();
    }

    public final void a(String str, UnitDisplayType unitDisplayType, L l) {
        ArrayList<com.fyber.inneractive.sdk.cache.session.g> arrayList;
        int i;
        J j;
        IAConfigManager iAConfigManager = IAConfigManager.O;
        com.fyber.inneractive.sdk.cache.session.e eVar = iAConfigManager.x.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.cache.session.k kVar = (com.fyber.inneractive.sdk.cache.session.k) eVar.b.get(com.fyber.inneractive.sdk.cache.session.enums.c.a(unitDisplayType.value(), str));
            TokenParametersOuterClass.TokenParameters.UserSession userSession = null;
            if (kVar != null) {
                ArrayList arrayList2 = new ArrayList(kVar);
                Collections.sort(arrayList2, new com.fyber.inneractive.sdk.cache.session.j());
                arrayList = new ArrayList(arrayList2);
            } else {
                arrayList = null;
            }
            try {
                i = Integer.parseInt(iAConfigManager.u.b.a("number_of_sessions", Integer.toString(5)));
            } catch (Throwable unused) {
                i = 5;
            }
            int i2 = i >= 0 ? i : 5;
            if (i2 > 0 && arrayList != null && arrayList.size() >= i2) {
                if (str.equals("video")) {
                    j = J.VIDEO;
                } else if (!str.equals("display")) {
                    j = J.UNITCONTENTTYPEUNKNOWN;
                } else {
                    j = J.DISPLAY;
                }
                O oNewBuilder = TokenParametersOuterClass.TokenParameters.UserSession.newBuilder();
                oNewBuilder.c();
                TokenParametersOuterClass.TokenParameters.UserSession.access$2900((TokenParametersOuterClass.TokenParameters.UserSession) ((U) oNewBuilder).b, j);
                int i3 = 0;
                for (com.fyber.inneractive.sdk.cache.session.g gVar : arrayList) {
                    E eNewBuilder = TokenParametersOuterClass.TokenParameters.SessionData.newBuilder();
                    int i5 = gVar.b;
                    eNewBuilder.c();
                    TokenParametersOuterClass.TokenParameters.SessionData.access$4100((TokenParametersOuterClass.TokenParameters.SessionData) ((U) eNewBuilder).b, i5);
                    int i6 = gVar.a;
                    eNewBuilder.c();
                    TokenParametersOuterClass.TokenParameters.SessionData.access$3900((TokenParametersOuterClass.TokenParameters.SessionData) ((U) eNewBuilder).b, i6);
                    if (str.equals("video") || l.equals(L.REWARDED)) {
                        int i7 = gVar.c;
                        eNewBuilder.c();
                        TokenParametersOuterClass.TokenParameters.SessionData.access$4300((TokenParametersOuterClass.TokenParameters.SessionData) ((U) eNewBuilder).b, i7);
                    }
                    TokenParametersOuterClass.TokenParameters.SessionData sessionData = (TokenParametersOuterClass.TokenParameters.SessionData) eNewBuilder.a();
                    oNewBuilder.c();
                    TokenParametersOuterClass.TokenParameters.UserSession.access$3200((TokenParametersOuterClass.TokenParameters.UserSession) ((U) oNewBuilder).b, sessionData);
                    i3++;
                    if (i3 >= i2) {
                        break;
                    }
                }
                oNewBuilder.c();
                TokenParametersOuterClass.TokenParameters.UserSession.access$2600((TokenParametersOuterClass.TokenParameters.UserSession) ((U) oNewBuilder).b, l);
                userSession = (TokenParametersOuterClass.TokenParameters.UserSession) oNewBuilder.a();
            }
            if (userSession == null || userSession.getSessionDataItemsList().size() <= 0) {
                return;
            }
            C0017k c0017k = this.a;
            c0017k.c();
            TokenParametersOuterClass.TokenParameters.access$28700((TokenParametersOuterClass.TokenParameters) ((U) c0017k).b, userSession);
        }
    }
}
