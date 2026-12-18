package el;

import java.util.Set;
import java.util.logging.Logger;
import org.fourthline.cling.binding.LocalServiceBindingException;
import org.fourthline.cling.model.types.Datatype;
import ql.m;
import ql.n;
import ql.o;
import ql.p;

/* JADX INFO: compiled from: AnnotationStateVariableBinder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class c {
    public static Logger e = Logger.getLogger(b.class.getName());
    public j a;
    public String b;
    public tl.c c;
    public Set<Class> d;

    public m c() throws LocalServiceBindingException {
        String[] strArrG;
        int i;
        int iEventMaximumRateMilliseconds;
        boolean z;
        e.fine("Creating state variable '" + j() + "' with accessor: " + d());
        Datatype datatypeA = a();
        String strB = b(datatypeA);
        n nVarF = null;
        int iEventMinimumDelta = 0;
        if (Datatype.Builtin.STRING.equals(datatypeA.b())) {
            if (i().allowedValueProvider() != Void.TYPE) {
                strArrG = h();
            } else if (i().allowedValues().length > 0) {
                strArrG = i().allowedValues();
            } else if (i().allowedValuesEnum() != Void.TYPE) {
                strArrG = g(i().allowedValuesEnum());
            } else if (d() == null || !d().a().isEnum()) {
                e.finer("Not restricting allowed values (of string typed state var): " + j());
                strArrG = null;
            } else {
                strArrG = g(d().a());
            }
            if (strArrG != null && strB != null) {
                int length = strArrG.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    if (strArrG[i3].equals(strB)) {
                        z = true;
                        break;
                    }
                    i3++;
                }
                if (!z) {
                    throw new LocalServiceBindingException("Default value '" + strB + "' is not in allowed values of: " + j());
                }
            }
        } else {
            strArrG = null;
        }
        if (Datatype.Builtin.isNumeric(datatypeA.b())) {
            if (i().allowedValueRangeProvider() != Void.TYPE) {
                nVarF = e();
            } else if (i().allowedValueMinimum() > 0 || i().allowedValueMaximum() > 0) {
                nVarF = f(i().allowedValueMinimum(), i().allowedValueMaximum(), i().allowedValueStep());
            } else {
                e.finer("Not restricting allowed value range (of numeric typed state var): " + j());
            }
            if (strB != null && nVarF != null) {
                try {
                    if (!nVarF.d(Long.valueOf(strB).longValue())) {
                        throw new LocalServiceBindingException("Default value '" + strB + "' is not in allowed range of: " + j());
                    }
                } catch (Exception unused) {
                    throw new LocalServiceBindingException("Default value '" + strB + "' is not numeric (for range checking) of: " + j());
                }
            }
        }
        boolean zSendEvents = i().sendEvents();
        if (zSendEvents && d() == null) {
            throw new LocalServiceBindingException("State variable sends events but has no accessor for field or getter: " + j());
        }
        if (zSendEvents) {
            if (i().eventMaximumRateMilliseconds() > 0) {
                e.finer("Moderating state variable events using maximum rate (milliseconds): " + i().eventMaximumRateMilliseconds());
                iEventMaximumRateMilliseconds = i().eventMaximumRateMilliseconds();
            } else {
                iEventMaximumRateMilliseconds = 0;
            }
            if (i().eventMinimumDelta() > 0 && Datatype.Builtin.isNumeric(datatypeA.b())) {
                e.finer("Moderating state variable events using minimum delta: " + i().eventMinimumDelta());
                iEventMinimumDelta = i().eventMinimumDelta();
            }
            int i4 = iEventMaximumRateMilliseconds;
            i = iEventMinimumDelta;
            iEventMinimumDelta = i4;
        } else {
            i = 0;
        }
        return new m(j(), new p(datatypeA, strB, strArrG, nVarF), new o(zSendEvents, iEventMinimumDelta, i));
    }

    public tl.c d() {
        return this.c;
    }

    public n e() throws LocalServiceBindingException {
        Class clsAllowedValueRangeProvider = i().allowedValueRangeProvider();
        if (!dl.b.class.isAssignableFrom(clsAllowedValueRangeProvider)) {
            throw new LocalServiceBindingException("Allowed value range provider is not of type " + dl.b.class + ": " + j());
        }
        try {
            dl.b bVar = (dl.b) clsAllowedValueRangeProvider.newInstance();
            return f(bVar.b(), bVar.c(), bVar.a());
        } catch (Exception e2) {
            throw new LocalServiceBindingException("Allowed value range provider can't be instantiated: " + j(), e2);
        }
    }

    public n f(long j2, long j3, long j4) throws LocalServiceBindingException {
        if (j3 >= j2) {
            return new n(j2, j3, j4);
        }
        throw new LocalServiceBindingException("Allowed value range maximum is smaller than minimum: " + j());
    }

    public String[] h() throws LocalServiceBindingException {
        Class clsAllowedValueProvider = i().allowedValueProvider();
        if (dl.a.class.isAssignableFrom(clsAllowedValueProvider)) {
            try {
                return ((dl.a) clsAllowedValueProvider.newInstance()).a();
            } catch (Exception e2) {
                throw new LocalServiceBindingException("Allowed value provider can't be instantiated: " + j(), e2);
            }
        }
        throw new LocalServiceBindingException("Allowed value provider is not of type " + dl.a.class + ": " + j());
    }

    public j i() {
        return this.a;
    }

    public String j() {
        return this.b;
    }

    public Set<Class> k() {
        return this.d;
    }

    public c(j jVar, String str, tl.c cVar, Set<Class> set) {
        this.a = jVar;
        this.b = str;
        this.c = cVar;
        this.d = set;
    }

    public Datatype a() throws LocalServiceBindingException {
        String strDatatype = i().datatype();
        if (strDatatype.length() == 0 && d() != null) {
            Class clsA = d().a();
            e.finer("Using accessor return type as state variable type: " + clsA);
            if (il.f.e(k(), clsA)) {
                e.finer("Return type is string-convertible, using string datatype");
                return Datatype.Default.STRING.getBuiltinType().getDatatype();
            }
            Datatype.Default byJavaType = Datatype.Default.getByJavaType(clsA);
            if (byJavaType != null) {
                e.finer("Return type has default UPnP datatype: " + byJavaType);
                return byJavaType.getBuiltinType().getDatatype();
            }
        }
        if (strDatatype.length() == 0 && (i().allowedValues().length > 0 || i().allowedValuesEnum() != Void.TYPE)) {
            e.finer("State variable has restricted allowed values, hence using 'string' datatype");
            strDatatype = "string";
        }
        if (strDatatype.length() != 0) {
            e.finer("Trying to find built-in UPnP datatype for detected name: " + strDatatype);
            Datatype.Builtin byDescriptorName = Datatype.Builtin.getByDescriptorName(strDatatype);
            if (byDescriptorName != null) {
                e.finer("Found built-in UPnP datatype: " + byDescriptorName);
                return byDescriptorName.getDatatype();
            }
            throw new LocalServiceBindingException("No built-in UPnP datatype found, using CustomDataType (TODO: NOT IMPLEMENTED)");
        }
        throw new LocalServiceBindingException("Could not detect datatype of state variable: " + j());
    }

    public String b(Datatype datatype) throws LocalServiceBindingException {
        if (i().defaultValue().length() != 0) {
            try {
                datatype.c(i().defaultValue());
                e.finer("Found state variable default value: " + i().defaultValue());
                return i().defaultValue();
            } catch (Exception e2) {
                throw new LocalServiceBindingException("Default value doesn't match datatype of state variable '" + j() + "': " + e2.getMessage());
            }
        }
        return null;
    }

    public String[] g(Class cls) throws LocalServiceBindingException {
        if (cls.isEnum()) {
            e.finer("Restricting allowed values of state variable to Enum: " + j());
            String[] strArr = new String[cls.getEnumConstants().length];
            for (int i = 0; i < cls.getEnumConstants().length; i++) {
                Object obj = cls.getEnumConstants()[i];
                if (obj.toString().length() <= 32) {
                    e.finer("Adding allowed value (converted to string): " + obj.toString());
                    strArr[i] = obj.toString();
                } else {
                    throw new LocalServiceBindingException("Allowed value string (that is, Enum constant name) is longer than 32 characters: " + obj.toString());
                }
            }
            return strArr;
        }
        throw new LocalServiceBindingException("Allowed values type is not an Enum: " + cls);
    }
}
