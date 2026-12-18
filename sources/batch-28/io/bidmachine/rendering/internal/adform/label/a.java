package io.bidmachine.rendering.internal.adform.label;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import io.bidmachine.rendering.internal.adform.c;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.internal.j;
import io.bidmachine.rendering.internal.z;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AppearanceParams;
import io.bidmachine.rendering.model.Border;
import io.bidmachine.rendering.model.FontStyleType;
import io.bidmachine.util.UtilsKt;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a extends io.bidmachine.rendering.internal.adform.a {
    public static final C0000a s = new C0000a(null);
    private final TextView r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, io.bidmachine.rendering.internal.repository.a aVar, AdElementParams adElementParams, c cVar, b bVar, io.bidmachine.rendering.internal.detector.brokencreative.a aVar2) {
        super(context, aVar, adElementParams, cVar, bVar, aVar2);
        p.g(context, "context");
        p.g(aVar, "repository");
        p.g(adElementParams, "adElementParams");
        p.g(cVar, "adFormListener");
        p.g(bVar, "eventCallback");
        this.r = new TextView(context);
    }

    public void a(View view, z zVar) {
        p.g(view, "view");
        int cornerRadiusPxOrDefault$default = AppearanceParams.getCornerRadiusPxOrDefault$default(u(), v(), 0, 2, null);
        Border border = u().getBorder(v());
        if (zVar != null) {
            zVar.a(this.r, Integer.valueOf(cornerRadiusPxOrDefault$default), border);
            return;
        }
        TextView textView = this.r;
        j jVar = new j();
        jVar.b(AppearanceParams.getBackgroundOrDefault$default(u(), 0, 1, null));
        jVar.a(cornerRadiusPxOrDefault$default);
        if (border != null) {
            j.a(jVar, border.getStrokeWidthPx(), border.getStrokeColor(), 0.0f, 0.0f, 12, null);
            this.r.setPadding(border.getStrokeWidthPx(), border.getStrokeWidthPx() - UtilsKt.dpToPx(v(), 2.0f), border.getStrokeWidthPx(), border.getStrokeWidthPx() + UtilsKt.dpToPx(v(), 2.0f));
        }
        textView.setBackground(jVar);
    }

    public void c() {
        this.r.setText(h().getText());
        Integer strokeColor = u().getStrokeColor();
        if (strokeColor != null) {
            this.r.setTextColor(strokeColor.intValue());
        }
        Float fontSize = u().getFontSize();
        if (fontSize != null && fontSize.floatValue() > 0.0f) {
            this.r.setTextSize(1, fontSize.floatValue());
        }
        FontStyleType fontStyleType = u().getFontStyleType();
        if (fontStyleType != null) {
            this.r.setTypeface(Typeface.create(Typeface.DEFAULT, fontStyleType.getTypeface()));
        }
        Integer textMaxLines = u().getTextMaxLines();
        if (textMaxLines != null && textMaxLines.intValue() > 0) {
            this.r.setMaxLines(textMaxLines.intValue());
        }
        Integer textLineSpacingPx = u().getTextLineSpacingPx(v());
        if (textLineSpacingPx != null) {
            this.r.setLineSpacing(textLineSpacingPx.intValue(), 1.0f);
        }
        this.r.setGravity(u().getTextHorizontalGravity().getValue() | 16);
        Integer shadowColor = u().getShadowColor();
        if (shadowColor != null) {
            int iIntValue = shadowColor.intValue();
            float fDpToPx = UtilsKt.dpToPx(v(), 1.0f);
            this.r.setShadowLayer(UtilsKt.dpToPx(v(), 1.0f), fDpToPx, fDpToPx, iIntValue);
        }
        this.r.setIncludeFontPadding(false);
        t().b(this);
    }

    public View x() {
        return this.r;
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.label.a$a, reason: collision with other inner class name */
    public static final class C0000a {
        private C0000a() {
        }

        public /* synthetic */ C0000a(i iVar) {
            this();
        }
    }
}
