package kl;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.net.URL;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.gena.CancelReason;
import ql.f;
import ql.m;
import tl.d;

/* JADX INFO: compiled from: LocalGENASubscription.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b extends a<f> implements PropertyChangeListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Logger f9j = Logger.getLogger(b.class.getName());
    public final List<URL> g;
    public final Map<String, Long> h;
    public final Map<String, Long> i;

    public synchronized void L(CancelReason cancelReason) {
        try {
            H().q().b().removePropertyChangeListener(this);
        } catch (Exception e) {
            f9j.warning("Removal of local service property change listener failed: " + om.a.a(e));
        }
        M(cancelReason);
    }

    public abstract void M(CancelReason cancelReason);

    public synchronized void N() {
        b();
    }

    public synchronized List<URL> O() {
        return this.g;
    }

    public synchronized void P() {
        this.e.d(true);
    }

    public synchronized Set<String> Q(long j2, Collection<d> collection) {
        HashSet hashSet;
        hashSet = new HashSet();
        for (d dVar : collection) {
            m mVarD = dVar.d();
            String strB = dVar.d().b();
            if (mVarD.a().a() == 0 && mVarD.a().b() == 0) {
                f9j.finer("Variable is not moderated: " + mVarD);
            } else if (!this.h.containsKey(strB)) {
                f9j.finer("Variable is moderated but was never sent before: " + mVarD);
            } else if (mVarD.a().a() > 0 && j2 <= this.h.get(strB).longValue() + ((long) mVarD.a().a())) {
                f9j.finer("Excluding state variable with maximum rate: " + mVarD);
                hashSet.add(strB);
            } else if (mVarD.e() && this.i.get(strB) != null) {
                long jLongValue = Long.valueOf(this.i.get(strB).longValue()).longValue();
                long jLongValue2 = Long.valueOf(dVar.toString()).longValue();
                long jB = mVarD.a().b();
                if (jLongValue2 > jLongValue && jLongValue2 - jLongValue < jB) {
                    f9j.finer("Excluding state variable with minimum delta: " + mVarD);
                    hashSet.add(strB);
                } else if (jLongValue2 < jLongValue && jLongValue - jLongValue2 < jB) {
                    f9j.finer("Excluding state variable with minimum delta: " + mVarD);
                    hashSet.add(strB);
                }
            }
        }
        return hashSet;
    }

    public synchronized void R() {
        H().q().b().addPropertyChangeListener(this);
    }

    public synchronized void S(Integer num) {
        int iIntValue = num == null ? 1800 : num.intValue();
        this.c = iIntValue;
        J(iIntValue);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.beans.PropertyChangeListener
    public synchronized void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if (propertyChangeEvent.getPropertyName().equals("_EventedStateVariables")) {
            f9j.fine("Eventing triggered, getting state for subscription: " + I());
            long time = new Date().getTime();
            Collection<d> collection = (Collection) propertyChangeEvent.getNewValue();
            Set<String> setQ = Q(time, collection);
            this.f.clear();
            for (d dVar : collection) {
                String strB = dVar.d().b();
                if (!setQ.contains(strB)) {
                    f9j.fine("Adding state variable value to current values of event: " + dVar.d() + " = " + dVar);
                    this.f.put(dVar.d().b(), (d<S>) dVar);
                    this.h.put(strB, Long.valueOf(time));
                    if (dVar.d().e()) {
                        this.i.put(strB, Long.valueOf(dVar.toString()));
                    }
                }
            }
            if (this.f.size() > 0) {
                f9j.fine("Propagating new state variable values to subscription: " + this);
                j();
            } else {
                f9j.fine("No state variable values for event (all moderated out?), not triggering event");
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public b(f fVar, Integer num, List<URL> list) throws Exception {
        super(fVar);
        this.h = new HashMap();
        this.i = new HashMap();
        S(num);
        f9j.fine("Reading initial state of local service at subscription time");
        long time = new Date().getTime();
        this.f.clear();
        Collection<d> currentState = H().q().getCurrentState();
        f9j.finer("Got evented state variable values: " + currentState.size());
        for (d dVar : currentState) {
            this.f.put(dVar.d().b(), (d<S>) dVar);
            if (f9j.isLoggable(Level.FINEST)) {
                f9j.finer("Read state variable value '" + dVar.d().b() + "': " + dVar.toString());
            }
            this.h.put(dVar.d().b(), Long.valueOf(time));
            if (dVar.d().e()) {
                this.i.put(dVar.d().b(), Long.valueOf(dVar.toString()));
            }
        }
        this.b = "uuid:" + UUID.randomUUID();
        this.e = new org.fourthline.cling.model.types.b(0L);
        this.g = list;
    }
}
