package com.applovin.impl;

import android.app.Activity;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class q5 extends w4 {
    private final com.applovin.impl.sdk.k g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.g.S().a(this.g.e().b());
    }

    public q5(com.applovin.impl.sdk.k kVar) {
        super("TaskInitializeSdk", kVar, true);
        this.g = kVar;
    }

    private void f() {
        if (this.g.S().c()) {
            return;
        }
        Activity activityU0 = this.g.u0();
        if (activityU0 != null) {
            this.g.S().a(activityU0);
            return;
        }
        this.g.E().a(y1.k0, this.f257b + ":maybeInitializeAdapters()");
        this.g.q0().a(new f6(this.g, true, "initializeAdapters", new oc(this)), r5.b.CORE, TimeUnit.SECONDS.toMillis(1L));
    }

    private void g() {
        String str;
        String str2;
        boolean zC = this.g.o0().c();
        Map mapN = this.g.B().n();
        Map mapK = this.g.B().K();
        String strA = zC ? this.g.B().f().a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (zC) {
            str = mapN.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        n2 n2Var = new n2();
        n2Var.a().a("=====AppLovin SDK=====");
        n2Var.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.g.a(l4.B3)).a("Ad Review Version", i.b()).a("OM SDK Version", this.g.d0().c());
        n2Var.a("===Device Info===").a("OS", a7.d()).a("GAID", strA).a("App Set ID", str).a(ExifInterface.TAG_MODEL, mapN.get("model")).a("Locale", mapN.get("locale")).a("Emulator", mapN.get("sim")).a("Tablet", mapN.get("is_tablet"));
        n2Var.a("===App Info===").a("Application ID", mapK.get("package_name")).a("Target SDK", mapK.get("target_sdk"));
        n2Var.a("===SDK Settings===").a("SDK Key", this.g.i0()).a("Mediation Provider", this.g.V()).a("TG", z6.a(this.g)).a("MD", this.g.a(l4.t)).a("Test Mode On", Boolean.valueOf(this.g.s0().c())).a("Verbose Logging On", Boolean.valueOf(zC));
        n2Var.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(l0.a(a()));
        n2Var.a("===MAX Terms and Privcay Policy Flow===");
        p0 p0VarY = this.g.y();
        boolean zJ = p0VarY.j();
        n2Var.a("Enabled", Boolean.valueOf(zJ));
        if (zJ) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.g.w().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyD = p0VarY.d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str3 = "Other";
            if (consentFlowUserGeography == consentFlowUserGeography2) {
                str2 = "GDPR";
            } else {
                str2 = consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown";
            }
            n2Var.a("Consent Flow Geography", str2);
            if (a7.c(this.g)) {
                if (consentFlowUserGeographyD == consentFlowUserGeography2) {
                    str3 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str3 = "None";
                }
                n2Var.a("Debug User Geography", str3);
            }
        }
        n2Var.a("Privacy Policy URI", p0VarY.f()).a("Terms of Service URI", p0VarY.h());
        n2Var.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.g.r0().i());
        n2Var.a();
        com.applovin.impl.sdk.o.g("AppLovinSdk", n2Var.toString());
    }

    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.sdk.o oVar;
        String str;
        StringBuilder sb;
        String str2 = "succeeded";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (com.applovin.impl.sdk.o.a()) {
            this.f258c.a(this.f257b, "Initializing AppLovin SDK v" + AppLovinSdk.VERSION + "...");
        }
        try {
            this.g.H().b(a());
            this.g.H().e(a());
            this.g.q0().a((w4) new x4(this.g), r5.b.OTHER);
            this.g.B().U();
            this.g.l0().c();
            this.g.z().l();
            if (a7.c(this.g)) {
                this.g.a();
            }
            this.g.Y0();
            this.g.p().collectAppHubData();
            g();
            f();
            this.g.a(true);
            this.g.e0().b();
            this.g.k().maybeFireAppKilledWhilePlayingAdPostback();
            this.g.G().maybeTrackAppOpenEvent();
            this.g.A().a();
            if (((Boolean) this.g.a(l4.J2)).booleanValue()) {
                this.g.x0().b();
            }
            if (((Boolean) this.g.a(l4.T0)).booleanValue()) {
                this.g.h().b();
            } else {
                this.g.h().g();
            }
            if (this.g.U().g() || (((Boolean) this.g.a(g3.R6)).booleanValue() && a7.c(this.g) && this.g.G0())) {
                this.g.U().e();
            }
            if (this.g.g0() != null) {
                this.g.g0().b((String) this.g.a(l4.u));
            }
            this.g.d0().i();
            if (com.applovin.impl.sdk.o.a()) {
                oVar = this.f258c;
                str = this.f257b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (!this.g.B0()) {
                    str2 = "failed";
                }
                sb.append(str2);
                sb.append(" in ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms");
                oVar.a(str, sb.toString());
            }
        } catch (Throwable th) {
            try {
                com.applovin.impl.sdk.o.c("AppLovinSdk", "Failed to initialize SDK!", th);
                this.g.a(false);
                a(th);
                if (((Boolean) this.g.a(l4.i)).booleanValue()) {
                    this.g.e0().a();
                }
                if (((Boolean) this.g.a(l4.h)).booleanValue()) {
                    this.g.U0();
                }
                if (this.g.g0() != null) {
                    this.g.g0().b((String) this.g.a(l4.u));
                }
                this.g.d0().i();
                if (!com.applovin.impl.sdk.o.a()) {
                    return;
                }
                oVar = this.f258c;
                str = this.f257b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (!this.g.B0()) {
                }
            } catch (Throwable th2) {
                if (this.g.g0() != null) {
                    this.g.g0().b((String) this.g.a(l4.u));
                }
                this.g.d0().i();
                if (com.applovin.impl.sdk.o.a()) {
                    com.applovin.impl.sdk.o oVar2 = this.f258c;
                    String str3 = this.f257b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("AppLovin SDK ");
                    sb2.append(AppLovinSdk.VERSION);
                    sb2.append(" initialization ");
                    sb2.append(this.g.B0() ? "succeeded" : "failed");
                    sb2.append(" in ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append("ms");
                    oVar2.a(str3, sb2.toString());
                }
                throw th2;
            }
        }
    }
}
