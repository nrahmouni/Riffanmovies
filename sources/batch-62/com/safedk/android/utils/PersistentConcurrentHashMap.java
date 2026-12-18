package com.safedk.android.utils;

import android.content.SharedPreferences;
import android.os.Build;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import com.safedk.android.analytics.brandsafety.RedirectData;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoAndCountPair;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.base.StatsEvent;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidParameterException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PersistentConcurrentHashMap<K, V> extends ConcurrentHashMap<K, V> {
    public static final String a = "SafeDKCache";
    private static final String d = "PersistentConcurrentHashMap";
    public String b;
    private LinkedHashSet<K> h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f37e = d();
    private String f = "";
    private int g = -1;
    public boolean c = true;

    public void a(String str) {
        this.f += "|" + str;
        Logger.d(d, "sdk_null_check added value " + str);
    }

    public String a() {
        return this.f;
    }

    public PersistentConcurrentHashMap(String sharePrefsKey) {
        a(sharePrefsKey, -1);
    }

    public PersistentConcurrentHashMap(String sharePrefsKey, int capacityLimit) {
        a(sharePrefsKey, capacityLimit);
    }

    private synchronized void a(String str, int i2) {
        if (str == null || (str != null && str.length() == 0)) {
            throw new InvalidParameterException("argument sharePrefsKey cannot be empty");
        }
        this.b = str;
        this.g = i2;
        if (i2 > -1) {
            this.h = new LinkedHashSet<>(i2, 1.0f);
            Logger.d(d, "PersistentConcurrentHashMap filename = " + f() + ", capacity limit = " + i2);
        }
        Logger.d(d, "PersistentConcurrentHashMap instance created, filename = " + f());
        i();
    }

    public PersistentConcurrentHashMap() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041 */
    public synchronized K b() {
        K next;
        if (this.h != null) {
            Iterator<K> it = this.h.iterator();
            if (it.hasNext()) {
                next = it.next();
                Logger.d(d, "instance created, filename = " + f() + "getFirst returned key " + next.toString());
            } else {
                next = null;
            }
        } else {
            next = null;
        }
        return next;
    }

    private PersistentConcurrentHashMap(int initialCapacity) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    private PersistentConcurrentHashMap(Map m) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    private PersistentConcurrentHashMap(int initialCapacity, float loadFactor) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    private PersistentConcurrentHashMap(int initialCapacity, float loadFactor, int concurrencyLevel) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized void putAll(Map map) {
        Logger.v(d, "putAll started");
        for (K k : map.keySet()) {
            put(k, map.get(k));
            if (this.h != null) {
                this.h.add(k);
            }
        }
        if (this.c) {
            g();
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized V put(K key, V value) {
        if (keySet().contains(key)) {
            super.remove(key);
            if (this.h != null) {
                this.h.remove(key);
            }
            Logger.d(d, "put filename = " + f() + ", removed existing key " + key);
        }
        super.put(key, value);
        e();
        if (this.h != null) {
            this.h.add(key);
        }
        Logger.d(d, "put filename = " + f() + ", added key " + key);
        if (this.c) {
            g();
        }
        return value;
    }

    private synchronized void e() {
        if (this.g > -1 && size() > this.g) {
            K kB = b();
            if (kB != null) {
                remove(kB);
                Logger.d(d, "removeOldestEntryIfNecessary filename = " + f() + ", removed key " + kB);
            } else {
                Logger.d(d, "removeOldestEntryIfNecessary filename = " + f() + ", first item is null");
            }
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized boolean remove(Object key, Object value) {
        V vRemove;
        vRemove = remove(key);
        if (this.h != null) {
            this.h.remove(key);
        }
        Logger.d(d, "remove filename = " + f() + ", removed key " + vRemove);
        return vRemove != null;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized V remove(Object obj) {
        V v;
        try {
            if (obj == null) {
                Logger.d(d, "remove filename = " + f() + ", key is null, skipping");
                v = null;
            } else {
                v = (V) super.remove(obj);
                if (this.h != null) {
                    this.h.remove(obj);
                }
                Logger.v(d, "remove filename=" + f() + ", removed key " + obj);
                if (this.c) {
                    g();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return v;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized boolean replace(K key, V oldValue, V newValue) {
        boolean zReplace;
        zReplace = super.replace(key, oldValue, newValue);
        Logger.d(d, "replace filename = " + f() + ", replace key " + key.toString());
        if (this.c) {
            g();
        }
        return zReplace;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized V replace(K k, V v) {
        V v2;
        v2 = (V) super.replace(k, v);
        Logger.d(d, "replace filename = " + f() + ", replace key " + k.toString());
        if (this.c) {
            g();
        }
        return v2;
    }

    private String f() {
        return "SafeDKCache_" + this.b;
    }

    public boolean c() {
        return this.c;
    }

    public void a(boolean z) {
        this.c = z;
        if (this.c) {
            g();
        }
    }

    private synchronized void g() {
        Logger.d(d, "saveMap started, map key=" + f() + ", size before filtering=" + entrySet().size());
        try {
            SharedPreferences sharedPreferences = SafeDK.getInstance().l().getSharedPreferences(f(), 0);
            if (sharedPreferences != null) {
                String strA = h.a(h());
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (sharedPreferences.contains(this.b)) {
                    editorEdit.remove(this.b).apply();
                }
                editorEdit.putString(this.b, strA);
                editorEdit.apply();
                Logger.v(d, "Map saved, key=" + f() + ", content length=" + (strA != null ? Integer.valueOf(strA.length()) : "null"));
            } else {
                Logger.d(d, "saveMap cannot get share prefs object");
            }
        } catch (Exception e3) {
            Logger.d(d, "Exception while saving map data", e3);
        }
    }

    private ConcurrentHashMap<K, V> h() {
        Logger.d(d, "filtering items for saving started, key=" + this.b + ", max items=" + SafeDK.getInstance().R());
        ConcurrentHashMap<K, V> concurrentHashMap = new ConcurrentHashMap<>();
        synchronized (concurrentHashMap) {
            if (concurrentHashMap.size() <= SafeDK.getInstance().R()) {
                for (Map.Entry<K, V> entry : entrySet()) {
                    if (entry.getValue() instanceof CreativeInfo) {
                        if (a((CreativeInfo) entry.getValue())) {
                            concurrentHashMap.put(entry.getKey(), entry.getValue());
                        }
                    } else if (entry.getValue() instanceof CreativeInfoAndCountPair) {
                        CreativeInfoAndCountPair creativeInfoAndCountPair = (CreativeInfoAndCountPair) entry.getValue();
                        if (creativeInfoAndCountPair != null && a(creativeInfoAndCountPair.a())) {
                            concurrentHashMap.put(entry.getKey(), entry.getValue());
                        }
                    } else {
                        concurrentHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        Logger.d(d, "filtering items for saving " + f() + " Filtered map contains " + concurrentHashMap.size());
        return concurrentHashMap;
    }

    private boolean a(CreativeInfo creativeInfo) {
        if (!SafeDK.getInstance().S().contains(creativeInfo.Q())) {
            return false;
        }
        if (creativeInfo.Y() != null && creativeInfo.Y().before(new Timestamp(System.currentTimeMillis()))) {
            return false;
        }
        return true;
    }

    private void i() {
        Logger.d(d, "loadMap started, map key=" + f());
        try {
            try {
                try {
                    SharedPreferences sharedPreferences = SafeDK.getInstance().l().getSharedPreferences(f(), 0);
                    new ConcurrentHashMap();
                    if (sharedPreferences != null) {
                        String string = sharedPreferences.getString(this.b, null);
                        if (string != null) {
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) h.a(string);
                            Logger.d(d, "loadMap (" + f() + ") content length = " + string.length() + ", concurrentHashMap size = " + concurrentHashMap.size());
                            this.c = false;
                            for (Map.Entry<K, V> entry : concurrentHashMap.entrySet()) {
                                if (entry.getValue() instanceof CreativeInfo) {
                                    CreativeInfo creativeInfo = (CreativeInfo) entry.getValue();
                                    if (creativeInfo != null) {
                                        Logger.d(d, "loadMap including item " + creativeInfo.L() + " ,AdType is " + creativeInfo.K().name() + ", persistentContentSize(" + f() + "):" + string.length());
                                        creativeInfo.a("prd", new ImpressionLog.a[0]);
                                        creativeInfo.ac();
                                        put(entry.getKey(), entry.getValue());
                                        if (this.h != null) {
                                            this.h.add(entry.getKey());
                                        }
                                    }
                                } else if (entry.getValue() instanceof CreativeInfoAndCountPair) {
                                    CreativeInfoAndCountPair creativeInfoAndCountPair = (CreativeInfoAndCountPair) entry.getValue();
                                    if (creativeInfoAndCountPair != null && creativeInfoAndCountPair.a() != null) {
                                        CreativeInfo creativeInfoA = creativeInfoAndCountPair.a();
                                        Logger.d(d, "loadMap including item " + creativeInfoA.L() + " ,AdType is " + creativeInfoA.K().name() + ", persistentContentSize(" + f() + "):" + string.length());
                                        creativeInfoA.a("prd", new ImpressionLog.a[0]);
                                        creativeInfoA.ac();
                                        put(entry.getKey(), entry.getValue());
                                        if (this.h != null) {
                                            this.h.add(entry.getKey());
                                        }
                                    }
                                } else if (entry.getValue() instanceof Boolean) {
                                    put(entry.getKey(), entry.getValue());
                                    if (this.h != null) {
                                        this.h.add(entry.getKey());
                                    }
                                } else if (entry.getValue() instanceof StatsEvent) {
                                    put(entry.getKey(), entry.getValue());
                                    if (this.h != null) {
                                        this.h.add(entry.getKey());
                                    }
                                } else if (entry.getValue() instanceof RedirectData) {
                                    Logger.d(d, "loadMap item key: " + entry.getKey() + ", value: " + entry.getValue());
                                    put(entry.getKey(), entry.getValue());
                                    if (this.h != null) {
                                        this.h.add(entry.getKey());
                                    }
                                }
                            }
                        } else {
                            Logger.d(d, "loadMap map is empty");
                        }
                        Logger.d(d, "loadMap loaded map " + f() + " : " + size() + " items");
                    }
                    this.c = true;
                } catch (Throwable th) {
                    Logger.e(d, "loadMap Error loading Map from file", th);
                    g();
                    this.c = true;
                }
            } catch (InvalidClassException e3) {
                Logger.d(d, "loadMap Exception loading Map from file : " + e3.getMessage(), e3);
                g();
                this.c = true;
            } catch (IllegalArgumentException e5) {
                Logger.d(d, "loadMap Data mismatch exception loading Map from file : " + e5.getMessage(), e5);
                g();
                this.c = true;
            }
        } catch (Throwable th2) {
            this.c = true;
            throw th2;
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized void clear() {
        super.clear();
        g();
    }

    public static String d() {
        try {
            String str = (String) Class.forName("android.app.ActivityThread").getDeclaredMethod(Build.VERSION.SDK_INT >= 18 ? "currentProcessName" : "currentPackageName", new Class[0]).invoke(null, new Object[0]);
            Logger.d(d, "getProcessName : " + str);
            return str;
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException(e3);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException(e5);
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }
}
