package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgyp;
import com.google.android.gms.internal.ads.zzgyv;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzgyv<MessageType extends zzgyv<MessageType, BuilderType>, BuilderType extends zzgyp<MessageType, BuilderType>> extends zzgww<MessageType, BuilderType> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, zzgyv<?, ?>> zzc = new ConcurrentHashMap();
    public static final int zzr = Integer.MAX_VALUE;
    public static final int zzs = 0;
    private int zzd = -1;
    public zzhbm zzt = zzhbm.zzc();

    public static <T extends zzgyv<T, ?>> T zzbq(T t, byte[] bArr) throws zzgzk {
        int length = bArr.length;
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        T t2 = (T) zzi(t, bArr, 0, length, zzgyf.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzbx(T t, byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        T t2 = (T) zzi(t, bArr, 0, bArr.length, zzgyfVar);
        zzf(t2);
        return t2;
    }

    private void zzj() {
        if (this.zzt == zzhbm.zzc()) {
            this.zzt = zzhbm.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgww
    public int zzaL() {
        return this.zzd & Integer.MAX_VALUE;
    }

    public int zzaX() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzhag
    public int zzaY() {
        return zzaM(null);
    }

    void zzbS() {
        this.zzq = 0;
    }

    public void zzbV() {
        this.zzd &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzhah
    public final boolean zzbw() {
        return zzk(this, true);
    }

    public void zzca(int i) {
        this.zzq = i;
    }

    public boolean zzcc() {
        return zzaX() == 0;
    }

    public boolean zzcd() {
        return (this.zzd & zza) != 0;
    }

    public abstract Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2);

    public static Object zzbQ(zzhag zzhagVar, String str, Object[] objArr) {
        return new zzhas(zzhagVar, str, objArr);
    }

    public static <ContainingType extends zzhag, Type> zzgyt<ContainingType, Type> zzbf(ContainingType containingtype, Type type, zzhag zzhagVar, zzgza zzgzaVar, int i, zzhby zzhbyVar, Class cls) {
        return new zzgyt<>(containingtype, type, zzhagVar, new zzgys(zzgzaVar, i, zzhbyVar, false, false), cls);
    }

    public static <T extends zzgyv> T zzbh(Class<T> cls) {
        zzgyv<?, ?> zzgyvVarZzbt = zzc.get(cls);
        if (zzgyvVarZzbt == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgyvVarZzbt = zzc.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzgyvVarZzbt == null) {
            zzgyvVarZzbt = ((zzgyv) zzhbs.zzg(cls)).zzbt();
            if (zzgyvVarZzbt == null) {
                throw new IllegalStateException();
            }
            zzc.put(cls, zzgyvVarZzbt);
        }
        return zzgyvVarZzbt;
    }

    public static <T extends zzgyv<T, ?>> T zzbk(T t, InputStream inputStream) throws zzgzk {
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        T t2 = (T) zzg(t, inputStream, zzgyf.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzbm(T t, zzgxn zzgxnVar) throws zzgzk {
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        T t2 = (T) zzbr(t, zzgxnVar, zzgyf.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzbn(T t, zzgxt zzgxtVar) throws zzgzk {
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        return (T) zzbs(t, zzgxtVar, zzgyf.zza);
    }

    public static <T extends zzgyv<T, ?>> T zzbo(T t, InputStream inputStream) throws zzgzk {
        zzgxt zzgxtVarZzG = zzgxt.zzG(inputStream, 4096);
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        T t2 = (T) zzbz(t, zzgxtVarZzG, zzgyf.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzbp(T t, ByteBuffer byteBuffer) throws zzgzk {
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        return (T) zzbv(t, byteBuffer, zzgyf.zza);
    }

    public static <T extends zzgyv<T, ?>> T zzbu(T t, InputStream inputStream, zzgyf zzgyfVar) throws zzgzk {
        T t2 = (T) zzbz(t, zzgxt.zzG(inputStream, 4096), zzgyfVar);
        zzf(t2);
        return t2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035 */
    public static <T extends zzgyv<T, ?>> T zzbv(T t, ByteBuffer byteBuffer, zzgyf zzgyfVar) throws zzgzk {
        zzgxt zzgxtVarZzH;
        int i = zzgxt.zze;
        if (byteBuffer.hasArray()) {
            zzgxtVarZzH = zzgxt.zzH(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect()) {
            int i2 = zzgxr.zza;
            if (zzhbs.zzB()) {
                zzgxtVarZzH = new zzgxr(byteBuffer, false, null);
            } else {
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.duplicate().get(bArr);
                zzgxtVarZzH = zzgxt.zzH(bArr, 0, iRemaining, true);
            }
        } else {
            int iRemaining2 = byteBuffer.remaining();
            byte[] bArr2 = new byte[iRemaining2];
            byteBuffer.duplicate().get(bArr2);
            zzgxtVarZzH = zzgxt.zzH(bArr2, 0, iRemaining2, true);
        }
        T t2 = (T) zzbs(t, zzgxtVarZzH, zzgyfVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzby(T t, zzgxt zzgxtVar) throws zzgzk {
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        return (T) zzbz(t, zzgxtVar, zzgyf.zza);
    }

    private int zzc(zzhaz<?> zzhazVar) {
        if (zzhazVar != null) {
            return zzhazVar.zza(this);
        }
        return zzhaq.zza().zzb(getClass()).zza(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zzgyr<MessageType, BuilderType>, BuilderType, T> zzgyt<MessageType, T> zzd(zzgyd<MessageType, T> zzgydVar) {
        return (zzgyt) zzgydVar;
    }

    private static <T extends zzgyv<T, ?>> T zzf(T t) throws zzgzk {
        if (t == null || t.zzbw()) {
            return t;
        }
        throw t.zzaP().zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends zzgyv<T, ?>> T zzi(T t, byte[] bArr, int i, int i2, zzgyf zzgyfVar) throws zzgzk {
        if (i2 == 0) {
            return t;
        }
        T t2 = (T) t.zzbj();
        try {
            zzhaz zzhazVarZzb = zzhaq.zza().zzb(t2.getClass());
            zzhazVarZzb.zzi(t2, bArr, i, i + i2, new zzgxb(zzgyfVar));
            zzhazVarZzb.zzf(t2);
            return t2;
        } catch (zzgzk e) {
            if (e.zzb()) {
                throw new zzgzk(e);
            }
            throw e;
        } catch (zzhbk e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzgzk) {
                throw ((zzgzk) e3.getCause());
            }
            throw new zzgzk(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzgyv<T, ?>> boolean zzk(T t, boolean z) {
        byte bByteValue = ((Byte) t.zzdd(zzgyu.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzhaq.zza().zzb(t.getClass()).zzl(t);
        if (z) {
            t.zzdd(zzgyu.zzb, true != zZzl ? null : t, null);
        }
        return zZzl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzhaq.zza().zzb(getClass()).zzk(this, (zzgyv) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgww
    public zzhal zzaO() {
        throw new UnsupportedOperationException("Lite does not support the mutable API.");
    }

    @Override // com.google.android.gms.internal.ads.zzgww
    public void zzaS(int i) {
        if (i >= 0) {
            this.zzd = i | (this.zzd & zza);
            return;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + i);
    }

    public final <MessageType2 extends zzgyv<MessageType2, BuilderType2>, BuilderType2 extends zzgyp<MessageType2, BuilderType2>> BuilderType2 zzaZ() {
        return (BuilderType2) zzdd(zzgyu.zze, null, null);
    }

    public final zzhao<MessageType> zzbN() {
        return (zzhao) zzdd(zzgyu.zzg, null, null);
    }

    public Object zzbO() throws Exception {
        return zzdd(zzgyu.zzc, null, null);
    }

    public final void zzbX(zzhbm zzhbmVar) {
        this.zzt = zzhbm.zze(this.zzt, zzhbmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhag
    /* JADX INFO: renamed from: zzbb, reason: from bridge method before code generation */
    public final BuilderType zzcY() {
        return (BuilderType) zzdd(zzgyu.zze, null, null);
    }

    /* JADX INFO: renamed from: zzbc, reason: from bridge method before code generation */
    public final BuilderType zzbM() {
        BuilderType buildertype = (BuilderType) zzdd(zzgyu.zze, null, null);
        buildertype.zzbj(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.ads.zzhah
    /* JADX INFO: renamed from: zzbi, reason: from bridge method before code generation */
    public final MessageType zzbt() {
        return (MessageType) zzdd(zzgyu.zzf, null, null);
    }

    public MessageType zzbj() {
        return (MessageType) zzdd(zzgyu.zzd, null, null);
    }

    public boolean zzce(int i, zzgxt zzgxtVar) throws IOException {
        if ((i & 7) == 4) {
            return false;
        }
        zzj();
        return this.zzt.zzm(i, zzgxtVar);
    }

    public static zzgyx zzbA() {
        return zzgxd.zzd();
    }

    public static zzgyx zzbB(zzgyx zzgyxVar) {
        int size = zzgyxVar.size();
        return zzgyxVar.zze(size + size);
    }

    public static zzgyy zzbC() {
        return zzgyc.zze();
    }

    public static zzgyy zzbD(zzgyy zzgyyVar) {
        int size = zzgyyVar.size();
        return zzgyyVar.zzg(size + size);
    }

    public static zzgzc zzbE() {
        return zzgym.zze();
    }

    public static zzgzc zzbF(zzgzc zzgzcVar) {
        int size = zzgzcVar.size();
        return zzgzcVar.zzg(size + size);
    }

    public static zzgzd zzbG() {
        return zzgyw.zzg();
    }

    public static zzgzd zzbH(zzgzd zzgzdVar) {
        int size = zzgzdVar.size();
        return zzgzdVar.zzh(size + size);
    }

    public static zzgzg zzbI() {
        return zzgzv.zzh();
    }

    public static zzgzg zzbJ(zzgzg zzgzgVar) {
        int size = zzgzgVar.size();
        return zzgzgVar.zze(size + size);
    }

    public static <E> zzgzh<E> zzbK() {
        return zzhar.zzd();
    }

    public static <E> zzgzh<E> zzbL(zzgzh<E> zzgzhVar) {
        int size = zzgzhVar.size();
        return zzgzhVar.zzf(size + size);
    }

    public static Object zzbP(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static Method zzbR(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e);
        }
    }

    public static <T extends zzgyv> void zzbZ(Class<T> cls, T t) {
        t.zzbV();
        zzc.put(cls, t);
    }

    public static <ContainingType extends zzhag, Type> zzgyt<ContainingType, Type> zzbe(ContainingType containingtype, zzhag zzhagVar, zzgza zzgzaVar, int i, zzhby zzhbyVar, boolean z, Class cls) {
        return new zzgyt<>(containingtype, zzhar.zzd(), zzhagVar, new zzgys(zzgzaVar, i, zzhbyVar, true, z), cls);
    }

    public static <T extends zzgyv<T, ?>> T zzbl(T t, InputStream inputStream, zzgyf zzgyfVar) throws zzgzk {
        T t2 = (T) zzg(t, inputStream, zzgyfVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzbr(T t, zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        T t2 = (T) zzh(t, zzgxnVar, zzgyfVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzbs(T t, zzgxt zzgxtVar, zzgyf zzgyfVar) throws zzgzk {
        T t2 = (T) zzbz(t, zzgxtVar, zzgyfVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgyv<T, ?>> T zzbz(T t, zzgxt zzgxtVar, zzgyf zzgyfVar) throws zzgzk {
        T t2 = (T) t.zzbj();
        try {
            zzhaz zzhazVarZzb = zzhaq.zza().zzb(t2.getClass());
            zzhazVarZzb.zzh(t2, zzgxu.zzq(zzgxtVar), zzgyfVar);
            zzhazVarZzb.zzf(t2);
            return t2;
        } catch (zzgzk e) {
            if (e.zzb()) {
                throw new zzgzk(e);
            }
            throw e;
        } catch (zzhbk e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzgzk) {
                throw ((zzgzk) e3.getCause());
            }
            throw new zzgzk(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzgzk) {
                throw ((zzgzk) e4.getCause());
            }
            throw e4;
        }
    }

    private static <T extends zzgyv<T, ?>> T zzg(T t, InputStream inputStream, zzgyf zzgyfVar) throws zzgzk {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            zzgxt zzgxtVarZzG = zzgxt.zzG(new zzgwu(inputStream, zzgxt.zzE(i, inputStream)), 4096);
            T t2 = (T) zzbz(t, zzgxtVarZzG, zzgyfVar);
            try {
                zzgxtVarZzG.zzy(0);
                return t2;
            } catch (zzgzk e) {
                throw e;
            }
        } catch (zzgzk e2) {
            if (e2.zzb()) {
                throw new zzgzk(e2);
            }
            throw e2;
        } catch (IOException e3) {
            throw new zzgzk(e3);
        }
    }

    private static <T extends zzgyv<T, ?>> T zzh(T t, zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        zzgxt zzgxtVarZzl = zzgxnVar.zzl();
        T t2 = (T) zzbz(t, zzgxtVarZzl, zzgyfVar);
        try {
            zzgxtVarZzl.zzy(0);
            return t2;
        } catch (zzgzk e) {
            throw e;
        }
    }

    public int hashCode() {
        if (zzcd()) {
            return zzaW();
        }
        if (zzcc()) {
            zzca(zzaW());
        }
        return zzaX();
    }

    public String toString() {
        return zzhai.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzgww
    public int zzaM(zzhaz zzhazVar) {
        if (zzcd()) {
            int iZzc = zzc(zzhazVar);
            if (iZzc >= 0) {
                return iZzc;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZzc);
        }
        if (zzaL() != Integer.MAX_VALUE) {
            return zzaL();
        }
        int iZzc2 = zzc(zzhazVar);
        zzaS(iZzc2);
        return iZzc2;
    }

    public int zzaW() {
        return zzhaq.zza().zzb(getClass()).zzb(this);
    }

    public void zzbT() {
        zzaS(Integer.MAX_VALUE);
    }

    public void zzbU() {
        zzhaq.zza().zzb(getClass()).zzf(this);
        zzbV();
    }

    public void zzbW(int i, zzgxn zzgxnVar) {
        zzj();
        zzhbm zzhbmVar = this.zzt;
        zzhbmVar.zzg();
        if (i != 0) {
            zzhbmVar.zzj((i << 3) | 2, zzgxnVar);
            return;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    public void zzbY(int i, int i2) {
        zzj();
        zzhbm zzhbmVar = this.zzt;
        zzhbmVar.zzg();
        if (i != 0) {
            zzhbmVar.zzj(i << 3, Long.valueOf(i2));
            return;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    public final <MessageType2 extends zzgyv<MessageType2, BuilderType2>, BuilderType2 extends zzgyp<MessageType2, BuilderType2>> BuilderType2 zzba(MessageType2 messagetype2) {
        BuilderType2 buildertype2 = (BuilderType2) zzaZ();
        buildertype2.zzbj(messagetype2);
        return buildertype2;
    }

    @Override // com.google.android.gms.internal.ads.zzhag
    public void zzcZ(zzgya zzgyaVar) throws IOException {
        zzhaq.zza().zzb(getClass()).zzj(this, zzgyb.zza(zzgyaVar));
    }
}
