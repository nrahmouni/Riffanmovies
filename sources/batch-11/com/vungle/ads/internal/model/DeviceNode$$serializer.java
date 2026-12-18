package com.vungle.ads.internal.model;

import io.bidmachine.media3.exoplayer.upstream.CmcdData;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ri.b;
import si.a;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vi.g0;
import vi.p0;
import vi.u1;
import vi.z1;
import wh.p;

/* JADX INFO: compiled from: DeviceNode.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DeviceNode$$serializer implements g0<DeviceNode> {
    public static final DeviceNode$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    private DeviceNode$$serializer() {
    }

    /* JADX INFO: renamed from: deserialize, reason: from bridge method before code generation */
    public DeviceNode m41deserialize(e eVar) {
        Object objX;
        String strU;
        Object objX2;
        Object objX3;
        Object objX4;
        Object objX5;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        String str3;
        p.g(eVar, "decoder");
        f descriptor2 = getDescriptor();
        c cVarB = eVar.b(descriptor2);
        int i5 = 10;
        int i6 = 9;
        if (cVarB.j()) {
            String strU2 = cVarB.u(descriptor2, 0);
            String strU3 = cVarB.u(descriptor2, 1);
            String strU4 = cVarB.u(descriptor2, 2);
            z1 z1Var = z1.a;
            objX5 = cVarB.x(descriptor2, 3, z1Var, null);
            String strU5 = cVarB.u(descriptor2, 4);
            int iY = cVarB.y(descriptor2, 5);
            int iY2 = cVarB.y(descriptor2, 6);
            objX4 = cVarB.x(descriptor2, 7, z1Var, null);
            Object objX6 = cVarB.x(descriptor2, 8, z1Var, null);
            objX2 = cVarB.x(descriptor2, 9, p0.a, null);
            objX3 = cVarB.x(descriptor2, 10, DeviceNode$VungleExt$$serializer.INSTANCE, null);
            i2 = iY2;
            i3 = iY;
            str3 = strU5;
            strU = strU3;
            str = strU2;
            str2 = strU4;
            objX = objX6;
            i = 2047;
        } else {
            boolean z = true;
            int iY3 = 0;
            int i7 = 0;
            Object objX7 = null;
            Object objX8 = null;
            objX = null;
            Object objX9 = null;
            String strU6 = null;
            strU = null;
            String strU7 = null;
            String strU8 = null;
            Object objX10 = null;
            int iY4 = 0;
            while (z) {
                int iP = cVarB.p(descriptor2);
                switch (iP) {
                    case -1:
                        z = false;
                        i5 = 10;
                        break;
                    case 0:
                        strU6 = cVarB.u(descriptor2, 0);
                        i7 |= 1;
                        i5 = 10;
                        i6 = 9;
                        break;
                    case 1:
                        strU = cVarB.u(descriptor2, 1);
                        i7 |= 2;
                        i5 = 10;
                        i6 = 9;
                        break;
                    case 2:
                        strU7 = cVarB.u(descriptor2, 2);
                        i7 |= 4;
                        i5 = 10;
                        i6 = 9;
                        break;
                    case 3:
                        objX10 = cVarB.x(descriptor2, 3, z1.a, objX10);
                        i7 |= 8;
                        i5 = 10;
                        i6 = 9;
                        break;
                    case 4:
                        strU8 = cVarB.u(descriptor2, 4);
                        i7 |= 16;
                        i5 = 10;
                        break;
                    case 5:
                        iY4 = cVarB.y(descriptor2, 5);
                        i7 |= 32;
                        break;
                    case 6:
                        iY3 = cVarB.y(descriptor2, 6);
                        i7 |= 64;
                        break;
                    case 7:
                        objX9 = cVarB.x(descriptor2, 7, z1.a, objX9);
                        i7 |= 128;
                        break;
                    case 8:
                        objX = cVarB.x(descriptor2, 8, z1.a, objX);
                        i7 |= 256;
                        break;
                    case 9:
                        objX7 = cVarB.x(descriptor2, i6, p0.a, objX7);
                        i7 |= 512;
                        break;
                    case 10:
                        objX8 = cVarB.x(descriptor2, i5, DeviceNode$VungleExt$$serializer.INSTANCE, objX8);
                        i7 |= 1024;
                        break;
                    default:
                        throw new UnknownFieldException(iP);
                }
            }
            objX2 = objX7;
            objX3 = objX8;
            objX4 = objX9;
            objX5 = objX10;
            i = i7;
            str = strU6;
            str2 = strU7;
            i2 = iY3;
            i3 = iY4;
            str3 = strU8;
        }
        cVarB.c(descriptor2);
        return new DeviceNode(i, str, strU, str2, (String) objX5, str3, i3, i2, (String) objX4, (String) objX, (Integer) objX2, (DeviceNode.VungleExt) objX3, (u1) null);
    }

    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(ui.f fVar, DeviceNode deviceNode) {
        p.g(fVar, "encoder");
        p.g(deviceNode, "value");
        f descriptor2 = getDescriptor();
        d dVarB = fVar.b(descriptor2);
        DeviceNode.write$Self(deviceNode, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    static {
        DeviceNode$$serializer deviceNode$$serializer = new DeviceNode$$serializer();
        INSTANCE = deviceNode$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode", deviceNode$$serializer, 11);
        pluginGeneratedSerialDescriptor.k("make", false);
        pluginGeneratedSerialDescriptor.k("model", false);
        pluginGeneratedSerialDescriptor.k("osv", false);
        pluginGeneratedSerialDescriptor.k("carrier", true);
        pluginGeneratedSerialDescriptor.k("os", false);
        pluginGeneratedSerialDescriptor.k("w", false);
        pluginGeneratedSerialDescriptor.k(CmcdData.Factory.STREAMING_FORMAT_HLS, false);
        pluginGeneratedSerialDescriptor.k("ua", true);
        pluginGeneratedSerialDescriptor.k("ifa", true);
        pluginGeneratedSerialDescriptor.k("lmt", true);
        pluginGeneratedSerialDescriptor.k("ext", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    public b<?>[] childSerializers() {
        z1 z1Var = z1.a;
        p0 p0Var = p0.a;
        return new b[]{z1Var, z1Var, z1Var, a.s(z1Var), z1Var, p0Var, p0Var, a.s(z1Var), a.s(z1Var), a.s(p0Var), a.s(DeviceNode$VungleExt$$serializer.INSTANCE)};
    }

    public b<?>[] typeParametersSerializers() {
        return g0.a.a(this);
    }
}
