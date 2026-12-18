package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgwv;
import com.google.android.gms.internal.ads.zzgww;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzgwv<MessageType extends zzgww<MessageType, BuilderType>, BuilderType extends zzgwv<MessageType, BuilderType>> implements zzhaf {
    @Override // 
    public abstract BuilderType zzaP();

    public abstract BuilderType zzaD(MessageType messagetype);

    /* JADX INFO: renamed from: zzaI, reason: from bridge method before code generation */
    public BuilderType zzaU(byte[] bArr) throws zzgzk {
        return (BuilderType) zzaZ(bArr, 0, bArr.length);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaK, reason: from bridge method before code generation */
    public abstract BuilderType zzaW(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException;

    /* JADX INFO: renamed from: zzaM, reason: from bridge method before code generation */
    public BuilderType zzaY(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (BuilderType) zzba(bArr, 0, bArr.length, zzgyfVar);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaN, reason: from bridge method before code generation */
    public BuilderType zzaZ(byte[] bArr, int i, int i2) throws zzgzk {
        try {
            zzgxt zzgxtVarZzH = zzgxt.zzH(bArr, i, i2, false);
            zzaR(zzgxtVarZzH);
            zzgxtVarZzH.zzy(0);
            return this;
        } catch (zzgzk e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaO, reason: from bridge method before code generation */
    public BuilderType zzba(byte[] bArr, int i, int i2, zzgyf zzgyfVar) throws zzgzk {
        try {
            zzgxt zzgxtVarZzH = zzgxt.zzH(bArr, i, i2, false);
            zzaW(zzgxtVarZzH, zzgyfVar);
            zzgxtVarZzH.zzy(0);
            return this;
        } catch (zzgzk e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof zzhar) {
                ((zzhar) list).zze(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    zzc(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i = 0; i < size3; i++) {
            a.h hVar = (Object) list2.get(i);
            if (hVar == null) {
                zzc(list, size2);
            }
            list.add(hVar);
        }
    }

    public static zzhbk zzbb(zzhag zzhagVar) {
        return new zzhbk(zzhagVar);
    }

    @Deprecated
    public static <T> void zzbc(Iterable<T> iterable, Collection<? super T> collection) {
        zzbd(iterable, (List) collection);
    }

    public static <T> void zzbd(Iterable<T> iterable, List<? super T> list) {
        Charset charset = zzgzi.zza;
        iterable.getClass();
        if (!(iterable instanceof zzgzs)) {
            if (iterable instanceof zzhap) {
                list.addAll((Collection) iterable);
                return;
            } else {
                zzb(iterable, list);
                return;
            }
        }
        List listZza = ((zzgzs) iterable).zza();
        zzgzs zzgzsVar = (zzgzs) list;
        int size = list.size();
        for (Object obj : listZza) {
            if (obj == null) {
                String str = "Element at index " + (zzgzsVar.size() - size) + " is null.";
                int size2 = zzgzsVar.size();
                while (true) {
                    size2--;
                    if (size2 < size) {
                        throw new NullPointerException(str);
                    }
                    zzgzsVar.remove(size2);
                }
            } else if (obj instanceof zzgxn) {
                zzgzsVar.zzb();
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                zzgxn.zzv(bArr, 0, bArr.length);
                zzgzsVar.zzb();
            } else {
                zzgzsVar.add((String) obj);
            }
        }
    }

    /* JADX INFO: renamed from: zzaF, reason: from bridge method before code generation */
    public BuilderType zzaR(zzgxt zzgxtVar) throws IOException {
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        return (BuilderType) zzaW(zzgxtVar, zzgyf.zza);
    }

    public BuilderType zzaH(InputStream inputStream) throws IOException {
        zzgxt zzgxtVarZzG = zzgxt.zzG(inputStream, 4096);
        zzaR(zzgxtVarZzG);
        zzgxtVarZzG.zzy(0);
        return this;
    }

    public BuilderType zzaL(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        zzgxt zzgxtVarZzG = zzgxt.zzG(inputStream, 4096);
        zzaW(zzgxtVarZzG, zzgyfVar);
        zzgxtVarZzG.zzy(0);
        return this;
    }

    public boolean zzbe(InputStream inputStream) throws IOException {
        zzgyf zzgyfVar = zzgyf.zza;
        int i = zzhaq.zza;
        return zzbf(inputStream, zzgyf.zza);
    }

    private String zza(String str) {
        return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
    }

    private static void zzc(List<?> list, int i) {
        String str = "Element at index " + (list.size() - i) + " is null.";
        int size = list.size();
        while (true) {
            size--;
            if (size >= i) {
                list.remove(size);
            } else {
                throw new NullPointerException(str);
            }
        }
    }

    public BuilderType zzaE(zzgxn zzgxnVar) throws zzgzk {
        try {
            zzgxt zzgxtVarZzl = zzgxnVar.zzl();
            zzaR(zzgxtVarZzl);
            zzgxtVarZzl.zzy(0);
            return this;
        } catch (zzgzk e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("ByteString"), e2);
        }
    }

    /* JADX INFO: renamed from: zzaG, reason: from bridge method before code generation */
    public BuilderType zzaS(zzhag zzhagVar) {
        if (zzbt().getClass().isInstance(zzhagVar)) {
            return (BuilderType) zzaD((zzgww) zzhagVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public BuilderType zzaJ(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        try {
            zzgxt zzgxtVarZzl = zzgxnVar.zzl();
            zzaW(zzgxtVarZzl, zzgyfVar);
            zzgxtVarZzl.zzy(0);
            return this;
        } catch (zzgzk e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("ByteString"), e2);
        }
    }

    public /* bridge */ /* synthetic */ zzhaf zzaQ(zzgxn zzgxnVar) throws zzgzk {
        zzaE(zzgxnVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhaf zzaT(InputStream inputStream) throws IOException {
        zzaH(inputStream);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhaf zzaV(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        zzaJ(zzgxnVar, zzgyfVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhaf zzaX(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        zzaL(inputStream, zzgyfVar);
        return this;
    }

    public boolean zzbf(InputStream inputStream, zzgyf zzgyfVar) throws IOException {
        int i = inputStream.read();
        if (i == -1) {
            return false;
        }
        zzaL(new zzgwu(inputStream, zzgxt.zzE(i, inputStream)), zzgyfVar);
        return true;
    }
}
