package io.bidmachine.iab.vast.processor;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.VastSpecError;
import io.bidmachine.iab.vast.VastUrlProcessorRegistry;
import io.bidmachine.iab.vast.tags.AdContentTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class VastProcessorResult {
    private VastAd b;
    private VastSpecError c;
    private final List a = new ArrayList();
    private boolean d = true;

    public List a() {
        return this.a;
    }

    public boolean b() {
        return this.d;
    }

    @Nullable
    public VastAd getVastAd() {
        return this.b;
    }

    @Nullable
    public VastSpecError getVastSpecError() {
        return this.c;
    }

    public boolean hasVastAd() {
        return this.b != null;
    }

    public void a(AdContentTag adContentTag, VastSpecError vastSpecError) {
        a(vastSpecError);
        Bundle bundle = new Bundle();
        bundle.putInt("params_error_code", vastSpecError.getCode());
        List errorUrlList = adContentTag.getErrorUrlList();
        if (errorUrlList == null || errorUrlList.isEmpty()) {
            return;
        }
        Iterator it = errorUrlList.iterator();
        while (it.hasNext()) {
            String strProcessUrl = VastUrlProcessorRegistry.processUrl((String) it.next(), bundle);
            if (!TextUtils.isEmpty(strProcessUrl)) {
                this.a.add(strProcessUrl);
            }
        }
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void a(VastAd vastAd) {
        this.b = vastAd;
    }

    public void a(VastSpecError vastSpecError) {
        this.c = vastSpecError;
    }
}
