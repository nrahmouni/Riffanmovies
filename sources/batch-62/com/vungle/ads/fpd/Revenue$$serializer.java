package com.vungle.ads.fpd;

import io.bidmachine.iab.IabError;
import io.bidmachine.media3.extractor.mp4.a;
import java.util.List;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.f0;
import vi.g0;
import vi.i;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: Revenue.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class Revenue$$serializer implements g0<Revenue> {
    public static final Revenue$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private Revenue$$serializer() {
    }

    @Override // ri.a
    public Revenue deserialize(e eVar) {
        int i2;
        Object obj;
        Object objX;
        Object objX2;
        Object obj2;
        Object objX3;
        Object objX4;
        Object obj3;
        Object objX5;
        Object objX6;
        Object objX7;
        Object objX8;
        Object objX9;
        Object objX10;
        Object objX11;
        Object objX12;
        Object objX13;
        Object objX14;
        Object objX15;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        if (cVarB.j()) {
            f0 f0Var = f0.a;
            Object objX16 = cVarB.x(descriptor2, 0, f0Var, null);
            objX7 = cVarB.x(descriptor2, 1, f0Var, null);
            Object objX17 = cVarB.x(descriptor2, 2, new vi.f(z1.a), null);
            i iVar = i.a;
            objX6 = cVarB.x(descriptor2, 3, iVar, null);
            objX4 = cVarB.x(descriptor2, 4, iVar, null);
            objX11 = cVarB.x(descriptor2, 5, f0Var, null);
            objX13 = cVarB.x(descriptor2, 6, f0Var, null);
            objX10 = cVarB.x(descriptor2, 7, f0Var, null);
            objX12 = cVarB.x(descriptor2, 8, f0Var, null);
            objX9 = cVarB.x(descriptor2, 9, f0Var, null);
            objX14 = cVarB.x(descriptor2, 10, f0Var, null);
            objX8 = cVarB.x(descriptor2, 11, f0Var, null);
            objX3 = cVarB.x(descriptor2, 12, f0Var, null);
            objX2 = cVarB.x(descriptor2, 13, f0Var, null);
            objX = cVarB.x(descriptor2, 14, f0Var, null);
            Object objX18 = cVarB.x(descriptor2, 15, f0Var, null);
            obj3 = objX16;
            objX5 = cVarB.x(descriptor2, 16, f0Var, null);
            i2 = 131071;
            obj = objX18;
            obj2 = objX17;
        } else {
            boolean z = true;
            Object objX19 = null;
            Object objX20 = null;
            Object objX21 = null;
            Object objX22 = null;
            Object objX23 = null;
            Object objX24 = null;
            Object objX25 = null;
            Object objX26 = null;
            Object objX27 = null;
            Object objX28 = null;
            Object objX29 = null;
            Object objX30 = null;
            Object objX31 = null;
            Object objX32 = null;
            Object objX33 = null;
            Object obj4 = null;
            int i4 = 0;
            Object objX34 = null;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        objX15 = obj4;
                        z = false;
                        objX21 = objX21;
                        objX19 = objX19;
                        obj4 = objX15;
                        objX34 = objX34;
                        break;
                    case 0:
                        objX15 = cVarB.x(descriptor2, 0, f0.a, obj4);
                        i4 |= 1;
                        objX21 = objX21;
                        objX19 = objX19;
                        obj4 = objX15;
                        objX34 = objX34;
                        break;
                    case 1:
                        objX22 = cVarB.x(descriptor2, 1, f0.a, objX22);
                        i4 |= 2;
                        objX21 = objX21;
                        objX34 = objX34;
                        break;
                    case 2:
                        objX34 = cVarB.x(descriptor2, 2, new vi.f(z1.a), objX34);
                        i4 |= 4;
                        objX22 = objX22;
                        break;
                    case 3:
                        objX20 = cVarB.x(descriptor2, 3, i.a, objX20);
                        i4 |= 8;
                        objX22 = objX22;
                        break;
                    case 4:
                        objX19 = cVarB.x(descriptor2, 4, i.a, objX19);
                        i4 |= 16;
                        objX22 = objX22;
                        break;
                    case 5:
                        objX27 = cVarB.x(descriptor2, 5, f0.a, objX27);
                        i4 |= 32;
                        objX22 = objX22;
                        break;
                    case IabError.ERROR_CODE_EXPIRED /* 6 */:
                        objX28 = cVarB.x(descriptor2, 6, f0.a, objX28);
                        i4 |= 64;
                        objX22 = objX22;
                        break;
                    case 7:
                        objX26 = cVarB.x(descriptor2, 7, f0.a, objX26);
                        i4 |= 128;
                        objX22 = objX22;
                        break;
                    case 8:
                        objX25 = cVarB.x(descriptor2, 8, f0.a, objX25);
                        i4 |= 256;
                        objX22 = objX22;
                        break;
                    case 9:
                        objX24 = cVarB.x(descriptor2, 9, f0.a, objX24);
                        i4 |= 512;
                        objX22 = objX22;
                        break;
                    case 10:
                        objX29 = cVarB.x(descriptor2, 10, f0.a, objX29);
                        i4 |= 1024;
                        objX22 = objX22;
                        break;
                    case 11:
                        objX23 = cVarB.x(descriptor2, 11, f0.a, objX23);
                        i4 |= 2048;
                        objX22 = objX22;
                        break;
                    case a.FULL_HEADER_SIZE /* 12 */:
                        objX22 = objX22;
                        objX30 = cVarB.x(descriptor2, 12, f0.a, objX30);
                        i4 |= 4096;
                        objX31 = objX31;
                        objX22 = objX22;
                        break;
                    case 13:
                        objX22 = objX22;
                        objX31 = cVarB.x(descriptor2, 13, f0.a, objX31);
                        i4 |= 8192;
                        objX32 = objX32;
                        objX22 = objX22;
                        break;
                    case 14:
                        objX22 = objX22;
                        objX32 = cVarB.x(descriptor2, 14, f0.a, objX32);
                        i4 |= 16384;
                        objX33 = objX33;
                        objX22 = objX22;
                        break;
                    case 15:
                        objX33 = cVarB.x(descriptor2, 15, f0.a, objX33);
                        i4 |= 32768;
                        objX22 = objX22;
                        break;
                    case a.LONG_HEADER_SIZE /* 16 */:
                        objX21 = cVarB.x(descriptor2, 16, f0.a, objX21);
                        i4 |= 65536;
                        objX22 = objX22;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            Object obj5 = objX34;
            Object obj6 = objX21;
            Object obj7 = obj4;
            Object obj8 = objX19;
            i2 = i4;
            obj = objX33;
            objX = objX32;
            objX2 = objX31;
            obj2 = obj5;
            objX3 = objX30;
            objX4 = obj8;
            obj3 = obj7;
            objX5 = obj6;
            Object obj9 = objX22;
            objX6 = objX20;
            objX7 = obj9;
            Object obj10 = objX29;
            objX8 = objX23;
            objX9 = objX24;
            objX10 = objX26;
            objX11 = objX27;
            objX12 = objX25;
            objX13 = objX28;
            objX14 = obj10;
        }
        cVarB.c(descriptor2);
        return new Revenue(i2, (Float) obj3, (Float) objX7, (List) obj2, (Boolean) objX6, (Boolean) objX4, (Float) objX11, (Float) objX13, (Float) objX10, (Float) objX12, (Float) objX9, (Float) objX14, (Float) objX8, (Float) objX3, (Float) objX2, (Float) objX, (Float) obj, (Float) objX5, null);
    }

    @Override // ri.b, ri.g, ri.a
    public f getDescriptor() {
        return descriptor;
    }

    @Override // ri.g
    public void serialize(ui.f fVar, Revenue revenue) {
        p.g(fVar, "encoder");
        p.g(revenue, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        Revenue.write$Self(revenue, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        Revenue$$serializer revenue$$serializer = new Revenue$$serializer();
        INSTANCE = revenue$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Revenue", revenue$$serializer, 17);
        pluginGeneratedSerialDescriptor.k("total_earnings_usd", true);
        pluginGeneratedSerialDescriptor.k("earnings_by_placement_usd", true);
        pluginGeneratedSerialDescriptor.k("top_n_adomain", true);
        pluginGeneratedSerialDescriptor.k("is_user_a_purchaser", true);
        pluginGeneratedSerialDescriptor.k("is_user_a_subscriber", true);
        pluginGeneratedSerialDescriptor.k("last_7_days_total_spend_usd", true);
        pluginGeneratedSerialDescriptor.k("last_7_days_median_spend_usd", true);
        pluginGeneratedSerialDescriptor.k("last_7_days_mean_spend_usd", true);
        pluginGeneratedSerialDescriptor.k("last_30_days_total_spend_usd", true);
        pluginGeneratedSerialDescriptor.k("last_30_days_median_spend_usd", true);
        pluginGeneratedSerialDescriptor.k("last_30_days_mean_spend_usd", true);
        pluginGeneratedSerialDescriptor.k("last_7_days_user_pltv_usd", true);
        pluginGeneratedSerialDescriptor.k("last_7_days_user_ltv_usd", true);
        pluginGeneratedSerialDescriptor.k("last_30_days_user_pltv_usd", true);
        pluginGeneratedSerialDescriptor.k("last_30_days_user_ltv_usd", true);
        pluginGeneratedSerialDescriptor.k("last_7_days_placement_fill_rate", true);
        pluginGeneratedSerialDescriptor.k("last_30_days_placement_fill_rate", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // vi.g0
    public b<?>[] childSerializers() {
        f0 f0Var = f0.a;
        i iVar = i.a;
        return new b[]{si.a.s(f0Var), si.a.s(f0Var), si.a.s(new vi.f(z1.a)), si.a.s(iVar), si.a.s(iVar), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var), si.a.s(f0Var)};
    }

    @Override // vi.g0
    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
