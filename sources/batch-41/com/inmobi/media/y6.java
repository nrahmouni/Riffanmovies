package com.inmobi.media;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y6 implements LocationListener {
    public static final y6 a = new y6();
    public static final LocationManager b;
    public static final HandlerThread c;
    public static GoogleApiClient d;
    public static final String e;
    public static boolean f;

    public static boolean c() {
        try {
            return P9.a(Kb.d(), "android.permission.ACCESS_FINE_LOCATION") || P9.a(Kb.d(), "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception unused) {
            wh.p.f(e, "TAG");
            return false;
        }
    }

    public final void a() {
        LocationManager locationManager = b;
        if (locationManager != null) {
            Criteria criteria = new Criteria();
            criteria.setBearingAccuracy(2);
            criteria.setPowerRequirement(2);
            criteria.setCostAllowed(false);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                wh.p.f(e, "TAG");
                locationManager.requestSingleUpdate(bestProvider, this, c.getLooper());
            } else {
                String str = e;
                wh.p.f(str, "TAG");
                wh.p.f(str, "TAG");
            }
        }
        ih.s sVar = ih.s.a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007c */
    /* JADX WARN: Code duplicated, block: B:32:0x0096 */
    /* JADX WARN: Code duplicated, block: B:33:0x0098 */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd */
    /* JADX WARN: Code duplicated, block: B:49:0x00df */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 */
    /* JADX WARN: Code duplicated, block: B:56:0x010c */
    /* JADX WARN: Code duplicated, block: B:57:0x010e */
    /* JADX WARN: Code duplicated, block: B:59:0x0111 */
    /* JADX WARN: Code duplicated, block: B:60:0x0113 */
    /* JADX WARN: Code duplicated, block: B:63:0x0118 */
    /* JADX WARN: Code duplicated, block: B:64:0x011a */
    /* JADX WARN: Code duplicated, block: B:66:0x011d */
    /* JADX WARN: Code duplicated, block: B:72:0x0133 */
    /* JADX WARN: Code duplicated, block: B:93:0x002a */
    public final synchronized HashMap b() {
        HashMap map;
        Location location;
        Location locationA;
        long time;
        boolean z;
        boolean z2;
        boolean z3;
        int accuracy;
        boolean z4;
        boolean z5;
        boolean z6;
        map = new HashMap();
        String strH = Kb.a.h();
        if (strH != null) {
            LinkedHashMap linkedHashMap = K2.a;
            Config configA = I2.a("signals", strH, null);
            wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            if (((SignalsConfig) configA).getIceConfig().isLocationEnabled()) {
                try {
                    if (e() || !c()) {
                        location = null;
                        locationA = null;
                    } else {
                        if (f) {
                            try {
                                Context contextD = Kb.d();
                                wh.p.d(contextD);
                                FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(contextD);
                                wh.p.f(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
                                Task lastLocation = fusedLocationProviderClient.getLastLocation();
                                wh.p.f(lastLocation, "getLastLocation(...)");
                                location = (Location) lastLocation.getResult();
                            } catch (Exception unused) {
                                location = null;
                            } catch (IncompatibleClassChangeError e2) {
                                wh.p.f(e, "TAG");
                                e2.toString();
                                location = null;
                            }
                        } else {
                            location = null;
                        }
                        try {
                            if (b == null || !P9.a(Kb.d(), "android.permission.ACCESS_COARSE_LOCATION")) {
                                locationA = null;
                            } else {
                                locationA = a(2, 2);
                            }
                        } catch (Exception unused2) {
                            wh.p.f(e, "TAG");
                        }
                    }
                } catch (Exception unused3) {
                    location = null;
                }
                if (location != null && locationA == null) {
                    wh.p.f(e, "TAG");
                    location = null;
                } else if (location == null) {
                    wh.p.f(e, "TAG");
                    Objects.toString(locationA);
                    if (locationA != null) {
                        locationA.getTime();
                    }
                    location = locationA;
                } else if (locationA == null) {
                    wh.p.f(e, "TAG");
                    location.toString();
                    location.getTime();
                } else {
                    time = location.getTime() - locationA.getTime();
                    if (time > 120000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (time < -120000) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (time > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z) {
                        wh.p.f(e, "TAG");
                        location.toString();
                        location.getTime();
                    } else if (z2) {
                        wh.p.f(e, "TAG");
                        locationA.toString();
                        locationA.getTime();
                        location = locationA;
                    } else {
                        accuracy = (int) (location.getAccuracy() - locationA.getAccuracy());
                        if (accuracy > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (accuracy < 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (accuracy > 200) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z5 || (z3 && !(z4 && z6))) {
                            wh.p.f(e, "TAG");
                            location.toString();
                            location.getTime();
                        } else {
                            wh.p.f(e, "TAG");
                            locationA.toString();
                            locationA.getTime();
                            location = locationA;
                        }
                    }
                }
            } else {
                location = null;
            }
        } else {
            try {
                if (e()) {
                    location = null;
                    locationA = null;
                } else {
                    location = null;
                    locationA = null;
                }
            } catch (Exception unused4) {
                location = null;
            }
            if (location != null) {
                if (location == null) {
                    wh.p.f(e, "TAG");
                    Objects.toString(locationA);
                    if (locationA != null) {
                        locationA.getTime();
                    }
                    location = locationA;
                } else if (locationA == null) {
                    wh.p.f(e, "TAG");
                    location.toString();
                    location.getTime();
                } else {
                    time = location.getTime() - locationA.getTime();
                    if (time > 120000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (time < -120000) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (time > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z) {
                        wh.p.f(e, "TAG");
                        location.toString();
                        location.getTime();
                    } else if (z2) {
                        wh.p.f(e, "TAG");
                        locationA.toString();
                        locationA.getTime();
                        location = locationA;
                    } else {
                        accuracy = (int) (location.getAccuracy() - locationA.getAccuracy());
                        if (accuracy > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (accuracy < 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (accuracy > 200) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5) {
                            wh.p.f(e, "TAG");
                            location.toString();
                            location.getTime();
                        } else {
                            wh.p.f(e, "TAG");
                            location.toString();
                            location.getTime();
                        }
                    }
                }
            } else if (location == null) {
                wh.p.f(e, "TAG");
                Objects.toString(locationA);
                if (locationA != null) {
                    locationA.getTime();
                }
                location = locationA;
            } else if (locationA == null) {
                wh.p.f(e, "TAG");
                location.toString();
                location.getTime();
            } else {
                time = location.getTime() - locationA.getTime();
                if (time > 120000) {
                    z = true;
                } else {
                    z = false;
                }
                if (time < -120000) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (time > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    wh.p.f(e, "TAG");
                    location.toString();
                    location.getTime();
                } else if (z2) {
                    wh.p.f(e, "TAG");
                    locationA.toString();
                    locationA.getTime();
                    location = locationA;
                } else {
                    accuracy = (int) (location.getAccuracy() - locationA.getAccuracy());
                    if (accuracy > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (accuracy < 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (accuracy > 200) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z5) {
                        wh.p.f(e, "TAG");
                        location.toString();
                        location.getTime();
                    } else {
                        wh.p.f(e, "TAG");
                        location.toString();
                        location.getTime();
                    }
                }
            }
        }
        HashMap mapA = location != null ? a(location, true, P9.a(Kb.d(), "android.permission.ACCESS_FINE_LOCATION") ? a(1, 3) : null) : a(ca.b(), false, null);
        for (Map.Entry entry : mapA.entrySet()) {
            map.put((String) entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    public final synchronized void d() {
        try {
            if (c() && e()) {
                a();
                try {
                    wh.s.b(GoogleApiClient.class).f();
                    wh.s.b(FusedLocationProviderClient.class).f();
                    wh.s.b(LocationServices.class).f();
                    a(Kb.d());
                } catch (NoClassDefFoundError unused) {
                }
            }
        } catch (Exception unused2) {
            wh.p.f(e, "TAG");
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        wh.p.g(str, "provider");
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        wh.p.g(str, "provider");
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }

    static {
        HandlerThread handlerThread = new HandlerThread("LThread");
        c = handlerThread;
        e = y6.class.getSimpleName();
        q4.a(handlerThread, "LThread");
        Context contextD = Kb.d();
        if (contextD != null) {
            Object systemService = contextD.getSystemService("location");
            b = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        LocationManager locationManager;
        wh.p.g(location, "location");
        try {
            wh.p.f(e, "TAG");
            location.getTime();
            location.getLatitude();
            location.getLongitude();
            location.getAccuracy();
            if (!c() || (locationManager = b) == null) {
                return;
            }
            locationManager.removeUpdates(this);
        } catch (Exception e2) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e2, "event"));
        }
    }

    public static boolean e() {
        int i;
        Context contextD = Kb.d();
        if (contextD == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = b;
            if (locationManager == null || !androidx.core.location.q.a(locationManager)) {
                return false;
            }
            return true;
        }
        try {
            i = Settings.Secure.getInt(contextD.getContentResolver(), "location_mode");
        } catch (Settings.SettingNotFoundException unused) {
            i = 0;
        }
        if (i == 0) {
            return false;
        }
        return true;
    }

    public static void a(Context context) {
        try {
            GoogleApiClient googleApiClient = d;
            if (googleApiClient == null) {
                wh.p.f(e, "TAG");
                wh.p.d(context);
                GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(context).addConnectionCallbacks(new x6()).addOnConnectionFailedListener(new z6.i7()).addApi(LocationServices.API).build();
                d = googleApiClientBuild;
                if (googleApiClientBuild != null) {
                    googleApiClientBuild.connect();
                }
            } else {
                googleApiClient.connect();
            }
        } catch (Exception unused) {
            wh.p.f(e, "TAG");
        }
    }

    public static final void a(ConnectionResult connectionResult) {
        wh.p.g(connectionResult, "it");
        f = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056 */
    /* JADX WARN: Code duplicated, block: B:25:0x0059 */
    /* JADX WARN: Code duplicated, block: B:37:0x005c */
    public static Location a(int i, int i2) {
        String bestProvider;
        Location lastKnownLocation;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i);
        criteria.setPowerRequirement(i2);
        criteria.setCostAllowed(false);
        LocationManager locationManager = b;
        Location lastKnownLocation2 = null;
        if (locationManager != null && (bestProvider = locationManager.getBestProvider(criteria, true)) != null) {
            try {
                lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
            } catch (Exception unused) {
                lastKnownLocation = null;
            }
            if (lastKnownLocation != null || i == 1) {
                lastKnownLocation2 = lastKnownLocation;
            } else {
                LocationManager locationManager2 = b;
                if (locationManager2 != null) {
                    wh.p.d(locationManager2);
                    List<String> providers = locationManager2.getProviders(true);
                    wh.p.f(providers, "getProviders(...)");
                    int size = providers.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i3 = size - 1;
                            String str = providers.get(size);
                            try {
                                LocationManager locationManager3 = b;
                                if (locationManager3 != null && locationManager3.isProviderEnabled(str)) {
                                    try {
                                        lastKnownLocation2 = locationManager3.getLastKnownLocation(str);
                                    } catch (SecurityException unused2) {
                                    }
                                    if (lastKnownLocation2 != null) {
                                        break;
                                    }
                                    if (i3 < 0) {
                                        break;
                                        break;
                                    }
                                    size = i3;
                                } else {
                                    if (i3 < 0) {
                                        break;
                                    }
                                    size = i3;
                                }
                            } catch (Exception unused3) {
                            }
                        }
                    }
                }
            }
        }
        wh.p.f(e, "TAG");
        return lastKnownLocation2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007c */
    public static HashMap a(Location location, boolean z, Location location2) {
        HashMap map = new HashMap();
        Context contextD = Kb.d();
        if (contextD == null) {
            return map;
        }
        if (location != null) {
            if (location.getTime() > 0) {
                map.put("u-ll-ts", Long.valueOf(location.getTime()));
            }
            StringBuilder sb = new StringBuilder();
            sb.append(location.getLatitude());
            sb.append(',');
            sb.append(location.getLongitude());
            sb.append(',');
            sb.append((int) location.getAccuracy());
            map.put("u-latlong-accu", sb.toString());
            map.put("sdk-collected", Integer.valueOf(z ? 1 : 0));
        }
        String strH = Kb.a.h();
        if (strH != null) {
            LinkedHashMap linkedHashMap = K2.a;
            Config configA = I2.a("signals", strH, null);
            wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            if (((SignalsConfig) configA).getIceConfig().isLocationEnabled()) {
                map.put("loc-allowed", Integer.valueOf(e() ? 1 : 0));
            }
        } else {
            map.put("loc-allowed", Integer.valueOf(e() ? 1 : 0));
        }
        if (location2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(location2.getLatitude());
            sb2.append(',');
            sb2.append(location2.getLongitude());
            sb2.append(',');
            sb2.append((int) location2.getAccuracy());
            map.put("u-latlong-accu-fine", sb2.toString());
            map.put("u-ll-ts-fine", Long.valueOf(location2.getTime()));
        }
        if (e() && c()) {
            if (P9.a(contextD, "android.permission.ACCESS_COARSE_LOCATION")) {
                map.put("loc-granularity", "coarse");
            }
        } else {
            map.put("loc-granularity", "none");
        }
        return map;
    }
}
