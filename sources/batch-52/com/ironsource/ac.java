package com.ironsource;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface ac<T> {

    public static final class a<T> implements ac<T> {
        private final ArrayList<T> a;
        private final ArrayList<T> b;

        public a(ArrayList<T> arrayList, ArrayList<T> arrayList2) {
            wh.p.g(arrayList, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_A);
            wh.p.g(arrayList2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
            this.a = arrayList;
            this.b = arrayList2;
        }

        @Override // com.ironsource.ac
        public boolean contains(T t) {
            return this.a.contains(t) || this.b.contains(t);
        }

        @Override // com.ironsource.ac
        public int size() {
            return this.a.size() + this.b.size();
        }

        @Override // com.ironsource.ac
        public List<T> value() {
            return jh.b0.n0(this.a, this.b);
        }
    }

    public static final class b<T> implements ac<T> {
        private final ac<T> a;
        private final Comparator<T> b;

        public b(ac<T> acVar, Comparator<T> comparator) {
            wh.p.g(acVar, VideoDownloadEntity.COLLECTION);
            wh.p.g(comparator, "comparator");
            this.a = acVar;
            this.b = comparator;
        }

        @Override // com.ironsource.ac
        public boolean contains(T t) {
            return this.a.contains(t);
        }

        @Override // com.ironsource.ac
        public int size() {
            return this.a.size();
        }

        @Override // com.ironsource.ac
        public List<T> value() {
            return jh.b0.v0(this.a.value(), this.b);
        }
    }

    public static final class c<T> implements ac<T> {
        private final int a;
        private final List<T> b;

        public c(ac<T> acVar, int i) {
            wh.p.g(acVar, VideoDownloadEntity.COLLECTION);
            this.a = i;
            this.b = acVar.value();
        }

        public final List<T> a() {
            int size = this.b.size();
            int i = this.a;
            if (size <= i) {
                return jh.s.h();
            }
            List<T> list = this.b;
            return list.subList(i, list.size());
        }

        public final List<T> b() {
            List<T> list = this.b;
            return list.subList(0, ci.i.d(list.size(), this.a));
        }

        @Override // com.ironsource.ac
        public boolean contains(T t) {
            return this.b.contains(t);
        }

        @Override // com.ironsource.ac
        public int size() {
            return this.b.size();
        }

        @Override // com.ironsource.ac
        public List<T> value() {
            return this.b;
        }
    }

    boolean contains(T t);

    int size();

    List<T> value();
}
