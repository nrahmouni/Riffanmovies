package com.mbridge.msdk.video.dynview.util.draw;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.video.dynview.c;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ChoiceOneDrawBitBg.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f26d;
    private View a;
    private Bitmap b;
    private Bitmap c;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChoiceOneDrawBitBg.java */
    public class RunnableC0005a implements Runnable {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f27d;

        /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChoiceOneDrawBitBg.java */
        public class RunnableC0006a implements Runnable {
            public final /* synthetic */ com.mbridge.msdk.video.dynview.shape.a.b a;

            public RunnableC0006a(com.mbridge.msdk.video.dynview.shape.a.b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.a == null || this.a.a() == null) {
                    return;
                }
                a.this.a.setBackground(this.a.a());
            }
        }

        public RunnableC0005a(Bitmap bitmap, int i, float f, float f2) {
            this.a = bitmap;
            this.b = i;
            this.c = f;
            this.f27d = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Bitmap bitmapA = y.a(this.a, 10);
                Bitmap bitmapA2 = y.a(this.a, 10);
                com.mbridge.msdk.video.dynview.shape.a.b bVarA = com.mbridge.msdk.video.dynview.shape.a.a();
                bVarA.a(this.b).b(bitmapA).a(bitmapA2);
                if (this.b == 2) {
                    float f = this.c;
                    float f2 = this.f27d;
                    if (f > f2) {
                        bVarA.b(f).a(this.f27d);
                    } else {
                        bVarA.b(f2).a(this.c);
                    }
                } else {
                    bVarA.b(this.c).a(this.f27d);
                }
                if (a.this.a != null) {
                    a.this.a.post(new RunnableC0006a(bVarA));
                }
            } catch (Exception e2) {
                o0.b("ChoiceOneDrawBitBg", e2.getMessage());
            }
        }
    }

    public static a a() {
        a aVar;
        if (f26d != null) {
            return f26d;
        }
        synchronized (a.class) {
            if (f26d == null) {
                f26d = new a();
            }
            aVar = f26d;
        }
        return aVar;
    }

    public void b() {
        if (this.a != null) {
            this.a = null;
        }
        Bitmap bitmap = this.b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.b.recycle();
            this.b = null;
        }
        Bitmap bitmap2 = this.c;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.c.recycle();
        this.c = null;
    }

    private a() {
    }

    public void a(Map<String, Bitmap> map, c cVar, View view) {
        if (view == null || cVar == null || map == null || map.size() == 0 || map.size() < 2 || cVar.b() == null || cVar.b().size() < 2) {
            return;
        }
        this.a = view;
        int iH = cVar.h();
        float fM = cVar.m();
        float fK = cVar.k();
        try {
            List listB = cVar.b();
            String md5 = listB.get(0) != null ? SameMD5.getMD5(((CampaignEx) listB.get(0)).getImageUrl()) : "";
            String md6 = listB.get(1) != null ? SameMD5.getMD5(((CampaignEx) listB.get(1)).getImageUrl()) : "";
            Bitmap bitmap = (TextUtils.isEmpty(md5) || !map.containsKey(md5)) ? null : map.get(md5);
            Bitmap bitmap2 = (TextUtils.isEmpty(md6) || !map.containsKey(md6)) ? null : map.get(md6);
            if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            a(iH, fM, fK, bitmap, bitmap2);
        } catch (Exception e2) {
            o0.b("ChoiceOneDrawBitBg", e2.getMessage());
        }
    }

    private synchronized void a(int i, float f, float f2, Bitmap bitmap, Bitmap bitmap2) {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new RunnableC0005a(bitmap, i, f, f2));
        } catch (Exception e2) {
            o0.a("ChoiceOneDrawBitBg", e2.getMessage());
        }
    }
}
