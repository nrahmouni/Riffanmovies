package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface qg<T> {

    public static final class a implements qg<ISDemandOnlyInterstitialListener> {
        private pg a = new pg();
        private final Map<String, pg> b = new HashMap();

        @Override // com.ironsource.qg
        public void a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            wh.p.g(iSDemandOnlyInterstitialListener, "listener");
            this.a.a(iSDemandOnlyInterstitialListener);
            Iterator<String> it = this.b.keySet().iterator();
            while (it.hasNext()) {
                pg pgVar = this.b.get(it.next());
                if (pgVar != null) {
                    pgVar.a(iSDemandOnlyInterstitialListener);
                }
            }
        }

        @Override // com.ironsource.qg
        public void a(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            wh.p.g(str, "instanceId");
            wh.p.g(iSDemandOnlyInterstitialListener, "listener");
            if (!this.b.containsKey(str)) {
                this.b.put(str, new pg(iSDemandOnlyInterstitialListener));
                return;
            }
            pg pgVar = this.b.get(str);
            if (pgVar != null) {
                pgVar.a(iSDemandOnlyInterstitialListener);
            }
        }

        @Override // com.ironsource.qg
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ISDemandOnlyInterstitialListener a(String str) {
            wh.p.g(str, "instanceId");
            pg pgVar = this.b.get(str);
            return pgVar != null ? pgVar : this.a;
        }
    }

    public static final class b implements qg<ISDemandOnlyRewardedVideoListener> {
        private sg a = new sg();
        private final Map<String, sg> b = new HashMap();

        @Override // com.ironsource.qg
        public void a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            wh.p.g(iSDemandOnlyRewardedVideoListener, "listener");
            this.a.a(iSDemandOnlyRewardedVideoListener);
            Iterator<String> it = this.b.keySet().iterator();
            while (it.hasNext()) {
                sg sgVar = this.b.get(it.next());
                if (sgVar != null) {
                    sgVar.a(iSDemandOnlyRewardedVideoListener);
                }
            }
        }

        @Override // com.ironsource.qg
        public void a(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            wh.p.g(str, "instanceId");
            wh.p.g(iSDemandOnlyRewardedVideoListener, "listener");
            if (!this.b.containsKey(str)) {
                this.b.put(str, new sg(iSDemandOnlyRewardedVideoListener));
                return;
            }
            sg sgVar = this.b.get(str);
            if (sgVar != null) {
                sgVar.a(iSDemandOnlyRewardedVideoListener);
            }
        }

        @Override // com.ironsource.qg
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ISDemandOnlyRewardedVideoListener a(String str) {
            wh.p.g(str, "instanceId");
            sg sgVar = this.b.get(str);
            return sgVar != null ? sgVar : this.a;
        }
    }

    T a(String str);

    void a(T t);

    void a(String str, T t);
}
