package io.bidmachine.rendering.internal.adform.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import io.bidmachine.rendering.internal.adform.c;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.Base64ResourceSource;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.Resource;
import io.bidmachine.rendering.model.ResourceSource;
import io.bidmachine.rendering.model.UrlResourceSource;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a extends io.bidmachine.rendering.internal.adform.a {
    private final ImageView r;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.image.a$a, reason: collision with other inner class name */
    public final class C0006a implements io.bidmachine.rendering.internal.repository.a.InterfaceC0007a {
        public C0006a() {
        }

        @Override // io.bidmachine.rendering.internal.repository.a.InterfaceC0007a
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(Bitmap bitmap) {
            p.g(bitmap, "bitmap");
            a.this.r.setImageBitmap(bitmap);
        }

        @Override // io.bidmachine.rendering.internal.repository.a.InterfaceC0007a
        public void onError(Error error) {
            p.g(error, "error");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, io.bidmachine.rendering.internal.repository.a aVar, AdElementParams adElementParams, c cVar, b bVar, io.bidmachine.rendering.internal.detector.brokencreative.a aVar2) {
        super(context, aVar, adElementParams, cVar, bVar, aVar2);
        p.g(context, "context");
        p.g(aVar, "repository");
        p.g(adElementParams, "adElementParams");
        p.g(cVar, "adFormListener");
        p.g(bVar, "eventCallback");
        this.r = new ImageView(context);
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public void c() {
        MediaSource mediaSourceFrom;
        MediaSource.Companion companion = MediaSource.Companion;
        a(companion.fromDefaultSettings(h().getPlaceholder()));
        t().b(this);
        Resource resource = h().getResource();
        ResourceSource source = resource != null ? resource.getSource() : null;
        if (source == null) {
            mediaSourceFrom = companion.from(h().getSource());
        } else if (source instanceof Base64ResourceSource) {
            mediaSourceFrom = companion.fromBase64(((Base64ResourceSource) source).getBase64());
        } else {
            if (!(source instanceof UrlResourceSource)) {
                b("Invalid resource type (" + source.getClass().getSimpleName() + "), it should be Base64ResourceSource or UrlResourceSource");
                return;
            }
            mediaSourceFrom = companion.fromUrl(((UrlResourceSource) source).getUrl());
        }
        a(mediaSourceFrom);
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public View x() {
        return this.r;
    }

    private final void a(MediaSource mediaSource) {
        if (mediaSource != null) {
            w().b(mediaSource, new C0006a());
        }
    }
}
