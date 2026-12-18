package com.unity3d.ads.core.domain;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import fi.b0;
import hi.h;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Result;
import kotlin.c;
import wh.p;

/* JADX INFO: compiled from: GetCachedAsset.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class GetCachedAsset {
    private final CacheRepository cacheRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final Context context;

    public GetCachedAsset(CacheRepository cacheRepository, Context context, CacheWebViewAssets cacheWebViewAssets) {
        p.g(cacheRepository, "cacheRepository");
        p.g(context, "context");
        p.g(cacheWebViewAssets, "cacheWebViewAssets");
        this.cacheRepository = cacheRepository;
        this.context = context;
        this.cacheWebViewAssets = cacheWebViewAssets;
    }

    public static /* synthetic */ WebResourceResponse invoke$default(GetCachedAsset getCachedAsset, Uri uri, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return getCachedAsset.invoke(uri, str);
    }

    private final WebResourceResponse tryGetWebViewAsset(Uri uri, String str) {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('/');
        String string = uri.toString();
        p.f(string, "uri.toString()");
        sb.append(b0.X0(b0.b1(string, "?", null, 2, null), "/", null, 2, null));
        String string2 = sb.toString();
        File file = (File) this.cacheWebViewAssets.getCached().get(string2);
        if (file == null) {
            return null;
        }
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(new FileInputStream(file));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(c.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        FileInputStream fileInputStream = (FileInputStream) obj;
        if (fileInputStream == null) {
            return null;
        }
        String strGuessMimeType = StringExtensionsKt.guessMimeType(string2);
        if (strGuessMimeType == null || b0.k0(strGuessMimeType)) {
            return null;
        }
        return new WebResourceResponse(strGuessMimeType, null, fileInputStream);
    }

    public final WebResourceResponse invoke(Uri uri, String str) {
        p.g(uri, "uri");
        p.g(str, "webviewType");
        String host = uri.getHost();
        if (host != null) {
            int iHashCode = host.hashCode();
            if (iHashCode != -1921537799) {
                if (iHashCode == -1920242293 && host.equals(UnityAdsConstants.DefaultUrls.AD_CACHE_DOMAIN)) {
                    return getCachedAsset(uri);
                }
            } else if (host.equals(UnityAdsConstants.DefaultUrls.AD_ASSET_DOMAIN)) {
                return getBundledAsset(uri);
            }
        }
        return tryGetWebViewAsset(uri, str);
    }

    private final WebResourceResponse getBundledAsset(Uri uri) {
        String strT0 = b0.T0(String.valueOf(uri.getPath()), "/", null, 2, null);
        try {
            InputStream inputStreamOpen = this.context.getAssets().open(strT0);
            p.f(inputStreamOpen, "context.assets.open(fileName)");
            return new WebResourceResponse(StringExtensionsKt.guessMimeType(strT0), null, inputStreamOpen);
        } catch (Exception unused) {
            return null;
        }
    }

    private final WebResourceResponse getCachedAsset(Uri uri) {
        File file;
        Object obj;
        String string = uri.toString();
        p.f(string, "uri.toString()");
        GetCachedAsset$getCachedAsset$result$1 getCachedAsset$getCachedAsset$result$1 = new GetCachedAsset$getCachedAsset$result$1(this, b0.X0(string, "/", null, 2, null), null);
        boolean z = true;
        CacheResult cacheResult = (CacheResult) h.f(null, getCachedAsset$getCachedAsset$result$1, 1, null);
        if (!(cacheResult instanceof CacheResult.Success) || (file = ((CacheResult.Success) cacheResult).getCachedFile().getFile()) == null) {
            return null;
        }
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(new FileInputStream(file));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(c.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        FileInputStream fileInputStream = (FileInputStream) obj;
        if (fileInputStream == null) {
            return null;
        }
        String absolutePath = file.getAbsolutePath();
        p.f(absolutePath, "filePath");
        String strGuessMimeType = StringExtensionsKt.guessMimeType(absolutePath);
        if (strGuessMimeType != null && !b0.k0(strGuessMimeType)) {
            z = false;
        }
        if (z) {
            return null;
        }
        return new WebResourceResponse(strGuessMimeType, null, fileInputStream);
    }
}
