package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgyp;
import com.google.android.gms.internal.ads.zzgyv;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class zzgyp<MessageType extends zzgyv<MessageType, BuilderType>, BuilderType extends zzgyp<MessageType, BuilderType>> extends zzgwv<MessageType, BuilderType> {
    public MessageType zza;
    private final MessageType zzb;

    @Override // com.google.android.gms.internal.ads.zzhah
    /* JADX INFO: renamed from: zzbp, reason: from bridge method before code generation */
    public MessageType zzbt() {
        return this.zzb;
    }

    private MessageType zza() {
        return (MessageType) this.zzb.zzbj();
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    public /* bridge */ /* synthetic */ zzgwv zzaD(zzgww zzgwwVar) {
        zzbi((zzgyv) zzgwwVar);
        return this;
    }

    public final BuilderType zzbg() {
        if (this.zzb.zzcd()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = (MessageType) zza();
        return this;
    }

    public BuilderType zzbl(byte[] bArr, int i, int i2) throws zzgzk {
        zzgyf zzgyfVar = zzgyf.zza;
        int i3 = zzhaq.zza;
        zzbm(bArr, i, i2, zzgyf.zza);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzhaf
    /* JADX INFO: renamed from: zzbo, reason: from bridge method before code generation */
    public MessageType zzbs() {
        if (!this.zza.zzcd()) {
            return this.zza;
        }
        this.zza.zzbU();
        return this.zza;
    }

    public final void zzbu() {
        if (this.zza.zzcd()) {
            return;
        }
        zzbv();
    }

    @Override // com.google.android.gms.internal.ads.zzhah
    public final boolean zzbw() {
        return zzgyv.zzk(this.zza, false);
    }

    public zzgyp(MessageType messagetype) {
        this.zzb = messagetype;
        if (!messagetype.zzcd()) {
            this.zza = (MessageType) zza();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static <MessageType> void zzb(MessageType messagetype, MessageType messagetype2) {
        zzhaq.zza().zzb(messagetype.getClass()).zzg(messagetype, messagetype2);
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    /* JADX INFO: renamed from: zzaK */
    public /* bridge */ /* synthetic */ zzgwv zzaW(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        zzbk(zzgxtVar, zzgyfVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    /* JADX INFO: renamed from: zzaN */
    public /* bridge */ /* synthetic */ zzgwv zzaZ(byte[] bArr, int i, int i2) throws zzgzk {
        zzbl(bArr, i, i2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    /* JADX INFO: renamed from: zzaO */
    public /* bridge */ /* synthetic */ zzgwv zzba(byte[] bArr, int i, int i2, zzgyf zzgyfVar) throws zzgzk {
        zzbm(bArr, i, i2, zzgyfVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    public /* bridge */ /* synthetic */ zzhaf zzaW(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        zzbk(zzgxtVar, zzgyfVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    public /* bridge */ /* synthetic */ zzhaf zzaZ(byte[] bArr, int i, int i2) throws zzgzk {
        zzbl(bArr, i, i2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    public /* bridge */ /* synthetic */ zzhaf zzba(byte[] bArr, int i, int i2, zzgyf zzgyfVar) throws zzgzk {
        zzbm(bArr, i, i2, zzgyfVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwv
    /* JADX INFO: renamed from: zzbh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public BuilderType zzaP() {
        BuilderType buildertype = (BuilderType) zzbt().zzcY();
        buildertype.zza = (MessageType) zzbs();
        return buildertype;
    }

    public BuilderType zzbi(MessageType messagetype) {
        zzbj(messagetype);
        return this;
    }

    public BuilderType zzbj(MessageType messagetype) {
        if (zzbt().equals(messagetype)) {
            return this;
        }
        zzbu();
        zzb(this.zza, messagetype);
        return this;
    }

    public BuilderType zzbk(zzgxt zzgxtVar, zzgyf zzgyfVar) throws IOException {
        zzbu();
        try {
            zzhaq.zza().zzb(this.zza.getClass()).zzh(this.zza, zzgxu.zzq(zzgxtVar), zzgyfVar);
            return this;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }

    public BuilderType zzbm(byte[] bArr, int i, int i2, zzgyf zzgyfVar) throws zzgzk {
        zzbu();
        try {
            zzhaq.zza().zzb(this.zza.getClass()).zzi(this.zza, bArr, i, i + i2, new zzgxb(zzgyfVar));
            return this;
        } catch (zzgzk e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzgzk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: zzbn, reason: from bridge method before code generation */
    public final MessageType zzbr() {
        MessageType messagetype = (MessageType) zzbs();
        if (messagetype.zzbw()) {
            return messagetype;
        }
        throw zzgwv.zzbb(messagetype);
    }

    public /* bridge */ /* synthetic */ zzhaf zzbq() {
        zzbg();
        return this;
    }

    public void zzbv() {
        MessageType messagetype = (MessageType) zza();
        zzb(messagetype, this.zza);
        this.zza = messagetype;
    }
}
