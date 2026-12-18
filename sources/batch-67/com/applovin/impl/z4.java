package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class z4 extends w4 implements k3.a {
    public final com.applovin.impl.sdk.ad.b g;
    private AppLovinAdLoadListener h;
    private final com.applovin.impl.sdk.m i;
    private final Collection j;
    private boolean k;

    public void a(q2 q2Var) {
        if (q2Var.O().equalsIgnoreCase(this.g.M())) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Updating flag for timeout...");
            }
            f();
        }
        ((w4) this).a.Z().b(this);
    }

    public Uri b(String str, List list, boolean z) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Caching video " + str + "...");
        }
        String strA = this.i.a(a(), str, this.g.getCachePrefix(), list, z, ((w4) this).a.H().a(str, this.g), this.g.i0(), a2.a(this.g));
        if (!StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Failed to cache video: " + str);
            }
            ((w4) this).a.E().a(y1.r0, "cacheVideo", CollectionUtils.hashMap(ImagesContract.URL, str));
            a(-202);
            return null;
        }
        File fileA = this.i.a(strA, a());
        if (fileA == null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Unable to retrieve File from cached video filename = " + strA);
            }
            ((w4) this).a.E().a(y1.r0, "retrieveVideoFile", CollectionUtils.hashMap(ImagesContract.URL, strA));
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileA);
        if (uriFromFile != null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Finish caching video for ad #" + this.g.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strA);
            }
            return uriFromFile;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "Unable to create URI from cached video file = " + fileA);
        }
        ((w4) this).a.E().a(y1.r0, "extractUriFromVideoFile", CollectionUtils.hashMap(ImagesContract.URL, strA));
        return null;
    }

    public Uri c(String str) {
        return b(str, this.g.c0(), true);
    }

    public void e() {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Rendered new ad:" + this.g);
        }
        AppLovinSdkUtils.runOnUiThread(new uf(this));
    }

    public void f() {
        this.k = true;
    }

    private Collection g() {
        HashSet hashSet = new HashSet();
        for (char c : ((String) ((w4) this).a.a(l4.E0)).toCharArray()) {
            hashSet.add(Character.valueOf(c));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.h;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.g);
            this.h = null;
        }
    }

    public String c(String str, List list, boolean z) {
        try {
            InputStream inputStreamA = this.i.a(str, list, z, a2.a(this.g));
            if (inputStreamA == null) {
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                return null;
            }
            try {
                String strA = this.i.a(inputStreamA);
                inputStreamA.close();
                return strA;
            } catch (Throwable th) {
                try {
                    inputStreamA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Unknown failure to read input stream.", th3);
            }
            ((w4) this).c.a(((w4) this).b, th3);
            ((w4) this).a.E().a(((w4) this).b, "readInputStreamAsString", th3);
            return null;
        }
    }

    public void j() {
        ((w4) this).a.Z().b(this);
        MaxAdFormat maxAdFormatD = this.g.getAdZone().d();
        if (((Boolean) ((w4) this).a.a(l4.T0)).booleanValue() && maxAdFormatD != null && maxAdFormatD.isFullscreenAd()) {
            ((w4) this).a.h().b(this.g);
        }
    }

    public boolean k() {
        return this.k;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g.k1()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Subscribing to timeout events...");
            }
            ((w4) this).a.Z().a(this);
        }
    }

    public z4(String str, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, kVar);
        if (bVar != null) {
            this.g = bVar;
            this.h = appLovinAdLoadListener;
            this.i = kVar.H();
            this.j = g();
            return;
        }
        throw new IllegalArgumentException("No ad specified.");
    }

    public void i() {
        if (k0.d()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Caching mute images...");
        }
        Uri uriA = a(this.g.Q(), "mute");
        if (uriA != null) {
            this.g.b(uriA);
        }
        Uri uriA2 = a(this.g.j0(), "unmute");
        if (uriA2 != null) {
            this.g.c(uriA2);
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Ad updated with muteImageFilename = " + this.g.Q() + ", unmuteImageFilename = " + this.g.j0());
        }
    }

    public Uri a(Uri uri, String str) {
        if (uri == null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "No " + str + " image to cache");
            }
            return null;
        }
        String string = uri.toString();
        if (TextUtils.isEmpty(string)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Failed to cache " + str + " image");
            }
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Caching " + str + " image...");
        }
        return b(string);
    }

    public Uri a(String str, List list, boolean z) {
        try {
            String strA = this.i.a(a(), str, this.g.getCachePrefix(), list, z, ((w4) this).a.H().a(str, this.g), this.g.i0(), a2.a(this.g));
            if (StringUtils.isValidString(strA)) {
                File fileA = this.i.a(strA, a());
                if (fileA != null) {
                    Uri uriFromFile = Uri.fromFile(fileA);
                    if (uriFromFile != null) {
                        return uriFromFile;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        ((w4) this).c.b(((w4) this).b, "Unable to extract Uri from image file");
                    }
                    ((w4) this).a.E().a(y1.r0, "extractUriFromImageFile", CollectionUtils.hashMap(ImagesContract.URL, strA));
                    return null;
                }
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.b(((w4) this).b, "Unable to retrieve File from cached image filename = " + strA);
                }
                ((w4) this).a.E().a(y1.r0, "retrieveImageFile", CollectionUtils.hashMap(ImagesContract.URL, strA));
                return null;
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Failed to cache image: " + str);
            }
            ((w4) this).a.E().a(y1.r0, "cacheImageResource", CollectionUtils.hashMap(ImagesContract.URL, str));
            return null;
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Failed to cache image at url = " + str, th);
            }
            ((w4) this).a.E().a(((w4) this).b, "cacheImageResource", th, CollectionUtils.hashMap(ImagesContract.URL, str));
            return null;
        }
    }

    public Uri b(String str) {
        return a(str, this.g.c0(), true);
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        String strL0 = bVar.l0();
        if (bVar.V0() && StringUtils.isValidString(strL0)) {
            String strA = a(strL0, bVar.c0(), bVar);
            bVar.c(strA);
            ((w4) this).c.f(((w4) this).b, "Ad updated with video button HTML assets cached = " + strA);
        }
    }

    public String a(String str, List list, com.applovin.impl.sdk.ad.b bVar) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!((Boolean) ((w4) this).a.a(l4.F0)).booleanValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Resource caching is disabled, skipping cache...");
            }
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        List listA0 = bVar.a0();
        List listR = bVar.R();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            int iIndexOf = 0;
            int i = 0;
            while (iIndexOf < sb.length()) {
                if (k()) {
                    return str;
                }
                iIndexOf = sb.indexOf(str2, i);
                if (iIndexOf == -1) {
                    break;
                }
                int length = sb.length();
                int i2 = iIndexOf;
                while (!this.j.contains(Character.valueOf(sb.charAt(i2))) && i2 < length) {
                    i2++;
                }
                if (i2 > iIndexOf && i2 != length) {
                    String strSubstring = sb.substring(str2.length() + iIndexOf, i2);
                    String str3 = str2 + strSubstring;
                    if (StringUtils.isValidString(strSubstring) && !listR.contains(str3)) {
                        Uri uriA = a(str2, strSubstring);
                        if (uriA != null) {
                            sb.replace(iIndexOf, i2, uriA.toString());
                            bVar.a(uriA);
                        } else {
                            if (listA0.contains(str3)) {
                                a(-203);
                                this.k = true;
                            }
                            if (com.applovin.impl.sdk.o.a()) {
                                ((w4) this).c.b(((w4) this).b, "Failed to cache HTML Resource: " + str3);
                            }
                            ((w4) this).a.E().a(y1.r0, "cacheHtmlResource", CollectionUtils.hashMap(ImagesContract.URL, str3));
                        }
                    } else if (com.applovin.impl.sdk.o.a()) {
                        ((w4) this).c.a(((w4) this).b, "Skip caching of optional or non-resource: " + strSubstring);
                    }
                    i = i2;
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        ((w4) this).c.b(((w4) this).b, "Unable to cache resource; ad HTML is invalid.");
                    }
                    return str;
                }
            }
        }
        return sb.toString();
    }

    private Uri a(String str, String str2) {
        File fileA = this.i.a(a7.a(Uri.parse(str2), this.g.getCachePrefix(), ((w4) this).a), com.applovin.impl.sdk.k.o());
        if (fileA == null) {
            return null;
        }
        if (!((Boolean) ((w4) this).a.a(l4.m6)).booleanValue() && this.i.a(fileA)) {
            return Uri.parse("file://" + fileA.getAbsolutePath());
        }
        String str3 = str + str2;
        if (!this.i.a(fileA, str3, Arrays.asList(str), ((w4) this).a.H().a(str3, this.g), this.g.i0(), a2.a(this.g))) {
            return null;
        }
        return Uri.parse("file://" + fileA.getAbsolutePath());
    }

    public void a(int i) {
        if (this.h != null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Calling back ad load failed with error code: " + i);
            }
            this.h.failedToReceiveAd(i);
            this.h = null;
        }
        f();
    }
}
