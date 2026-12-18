package com.unity3d.services.core.di;

import di.c;
import ih.h;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.b;
import vh.a;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: ServicesRegistry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ServicesRegistry implements IServicesRegistry {
    private final ConcurrentHashMap<ServiceKey, h<?>> _services = new ConcurrentHashMap<>();

    public static /* synthetic */ ServiceKey factory$default(ServicesRegistry servicesRegistry, String str, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, s.b(Object.class));
        servicesRegistry.updateService(serviceKey, ServiceFactoryKt.factoryOf(aVar));
        return serviceKey;
    }

    public static /* synthetic */ Object get$default(ServicesRegistry servicesRegistry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.m(4, "T");
        return servicesRegistry.resolveService(new ServiceKey(str, s.b(Object.class)));
    }

    public static /* synthetic */ Object getOrNull$default(ServicesRegistry servicesRegistry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.m(4, "T");
        return servicesRegistry.resolveServiceOrNull(new ServiceKey(str, s.b(Object.class)));
    }

    public static /* synthetic */ ServiceKey single$default(ServicesRegistry servicesRegistry, String str, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, s.b(Object.class));
        servicesRegistry.updateService(serviceKey, b.b(aVar));
        return serviceKey;
    }

    public final /* synthetic */ <T> ServiceKey factory(String str, a<? extends T> aVar) {
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, s.b(Object.class));
        updateService(serviceKey, ServiceFactoryKt.factoryOf(aVar));
        return serviceKey;
    }

    public final /* synthetic */ <T> T get(String str) {
        p.g(str, "named");
        p.m(4, "T");
        return (T) resolveService(new ServiceKey(str, s.b(Object.class)));
    }

    public final /* synthetic */ <T> T getOrNull(String str) {
        p.g(str, "named");
        p.m(4, "T");
        return (T) resolveServiceOrNull(new ServiceKey(str, s.b(Object.class)));
    }

    public <T> T getService(String str, c<?> cVar) {
        p.g(str, "named");
        p.g(cVar, "instance");
        return (T) resolveService(new ServiceKey(str, cVar));
    }

    public Map<ServiceKey, h<?>> getServices() {
        return this._services;
    }

    public <T> T resolveService(ServiceKey serviceKey) {
        p.g(serviceKey, "key");
        h<?> hVar = getServices().get(serviceKey);
        if (hVar != null) {
            return (T) hVar.getValue();
        }
        throw new IllegalStateException("No service instance found for " + serviceKey);
    }

    public <T> T resolveServiceOrNull(ServiceKey serviceKey) {
        p.g(serviceKey, "key");
        h<?> hVar = getServices().get(serviceKey);
        if (hVar == null) {
            return null;
        }
        return (T) hVar.getValue();
    }

    public final /* synthetic */ <T> ServiceKey single(String str, a<? extends T> aVar) {
        p.g(str, "named");
        p.g(aVar, "instance");
        p.m(4, "T");
        ServiceKey serviceKey = new ServiceKey(str, s.b(Object.class));
        updateService(serviceKey, b.b(aVar));
        return serviceKey;
    }

    public <T> void updateService(ServiceKey serviceKey, h<? extends T> hVar) {
        p.g(serviceKey, "key");
        p.g(hVar, "instance");
        if (!getServices().containsKey(serviceKey)) {
            this._services.put(serviceKey, hVar);
            return;
        }
        throw new IllegalStateException(("Cannot have multiple identical services: " + serviceKey).toString());
    }
}
