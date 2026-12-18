package io.bidmachine.rendering.measurer;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class CompositeHtmlMeasurer extends BaseCompositeMeasurer<HtmlMeasurer, WebView> implements HtmlMeasurer {
    public CompositeHtmlMeasurer(@NonNull List<HtmlMeasurer> list) {
        super(list);
    }

    @NonNull
    public String prepareCreativeForMeasure(@NonNull String str) {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            str = ((HtmlMeasurer) it.next()).prepareCreativeForMeasure(str);
        }
        return str;
    }
}
