package com.vungle.ads.fpd;

import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.p0;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@f
public final class Location {
    public static final Companion Companion = new Companion(null);
    private String country;
    private Integer dma;
    private String regionState;

    /* JADX INFO: compiled from: Location.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<Location> serializer() {
            return Location$$serializer.INSTANCE;
        }
    }

    public Location() {
    }

    private static /* synthetic */ void getCountry$annotations() {
    }

    private static /* synthetic */ void getDma$annotations() {
    }

    private static /* synthetic */ void getRegionState$annotations() {
    }

    public /* synthetic */ Location(int i, String str, String str2, Integer num, u1 u1Var) {
        if ((i & 0) != 0) {
            k1.a(i, 0, Location$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.country = null;
        } else {
            this.country = str;
        }
        if ((i & 2) == 0) {
            this.regionState = null;
        } else {
            this.regionState = str2;
        }
        if ((i & 4) == 0) {
            this.dma = null;
        } else {
            this.dma = num;
        }
    }

    public static final void write$Self(Location location, d dVar, ti.f fVar) {
        p.g(location, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || location.country != null) {
            dVar.G(fVar, 0, z1.a, location.country);
        }
        if (dVar.h(fVar, 1) || location.regionState != null) {
            dVar.G(fVar, 1, z1.a, location.regionState);
        }
        if (dVar.h(fVar, 2) || location.dma != null) {
            dVar.G(fVar, 2, p0.a, location.dma);
        }
    }

    public final Location setCountry(String str) {
        p.g(str, "country");
        this.country = str;
        return this;
    }

    public final Location setRegionState(String str) {
        p.g(str, "regionState");
        this.regionState = str;
        return this;
    }

    public final Location setDma(int i) {
        this.dma = Integer.valueOf(i);
        return this;
    }
}
