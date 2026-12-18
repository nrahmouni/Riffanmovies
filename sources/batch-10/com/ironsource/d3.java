package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d3 {
    public static final a b = new a(null);
    private static final int c = -1;
    private final j1 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return lh.a.a(Integer.valueOf(((LevelPlayAdSize) t2).getWidth()), Integer.valueOf(((LevelPlayAdSize) t).getWidth()));
        }
    }

    public static final class c<T> implements Comparator {
        public final /* synthetic */ Comparator a;

        public c(Comparator comparator) {
            this.a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            return iCompare != 0 ? iCompare : lh.a.a(Integer.valueOf(((LevelPlayAdSize) t2).getHeight()), Integer.valueOf(((LevelPlayAdSize) t).getHeight()));
        }
    }

    public d3(j1 j1Var) {
        wh.p.g(j1Var, "adSizeTools");
        this.a = j1Var;
    }

    private final int a(Integer num, Context context) {
        if (num != null && num.intValue() < 0) {
            IronLog.API.info(j1.a(this.a, "Width is invalid, screen width will be used", null, 2, null));
        } else if (num != null) {
            return num.intValue();
        }
        return ya.a.b(context);
    }

    private final List<LevelPlayAdSize> a() {
        return jh.b0.v0(this.a.b(), new c(new b()));
    }

    private final List<LevelPlayAdSize> a(List<LevelPlayAdSize> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
            if (levelPlayAdSize.getHeight() <= i && levelPlayAdSize.getWidth() <= i2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final LevelPlayAdSize a(Context context, Integer num) {
        IronLog ironLog;
        j1 j1Var;
        String str;
        LevelPlayAdSize levelPlayAdSize;
        int i;
        LevelPlayAdSize levelPlayAdSizeCreateCustomSize;
        wh.p.g(context, "context");
        if (this.a.d()) {
            Integer numB = this.a.b(context);
            if (numB != null) {
                int iIntValue = numB.intValue();
                int iA = a(num, context);
                int iA2 = this.a.a(iA);
                List<LevelPlayAdSize> listA = a();
                Iterator<T> it = a(listA, iIntValue, iA).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        levelPlayAdSize = null;
                        break;
                    }
                    levelPlayAdSize = (LevelPlayAdSize) it.next();
                    if (levelPlayAdSize.getWidth() <= iA && (levelPlayAdSize.getHeight() <= iA2 || iA2 == -1)) {
                        iA2 = Math.max(iA2, levelPlayAdSize.getHeight());
                        break;
                    }
                }
                if (levelPlayAdSize == null) {
                    int height = ((LevelPlayAdSize) jh.b0.h0(listA)).getHeight();
                    i = height;
                    levelPlayAdSizeCreateCustomSize = LevelPlayAdSize.Companion.createCustomSize(iA, height);
                } else {
                    i = iA2;
                    levelPlayAdSizeCreateCustomSize = levelPlayAdSize;
                }
                IronLog.INTERNAL.info(j1.a(this.a, "Adaptive: " + iA + 'x' + i + " Fallback: " + levelPlayAdSizeCreateCustomSize, null, 2, null));
                return new LevelPlayAdSize(iA, i, "CUSTOM", true, levelPlayAdSizeCreateCustomSize);
            }
            ironLog = IronLog.API;
            j1Var = this.a;
            str = "Error getting max current orientation banner height";
        } else {
            ironLog = IronLog.API;
            j1Var = this.a;
            str = "The SDK must be successfully initialized to create an Adaptive Ad Size";
        }
        ironLog.error(j1.a(j1Var, str, null, 2, null));
        return null;
    }
}
