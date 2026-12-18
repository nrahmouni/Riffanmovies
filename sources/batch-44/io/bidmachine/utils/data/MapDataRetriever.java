package io.bidmachine.utils.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.Function;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MapDataRetriever<K> implements DataRetriever<K> {

    @NonNull
    private final DataConverter dataConverter;

    @NonNull
    private final Map<K, Object> params;

    public MapDataRetriever() {
        this(new ConcurrentHashMap(), new SmartDataConverter());
    }

    public /* bridge */ /* synthetic */ boolean getBoolean(@NonNull Object obj) {
        return super.getBoolean(obj);
    }

    public boolean getBoolean(@NonNull K k, boolean z) {
        return this.dataConverter.toBoolean(getObjectOrNull(k, Boolean.valueOf(z)), z);
    }

    @Nullable
    public /* bridge */ /* synthetic */ Boolean getBooleanOrNull(@NonNull Object obj) {
        return super.getBooleanOrNull(obj);
    }

    @Nullable
    public Boolean getBooleanOrNull(@NonNull K k, @Nullable Boolean bool) {
        return this.dataConverter.toBooleanOrNull(getObjectOrNull(k, bool), bool);
    }

    public /* bridge */ /* synthetic */ double getDouble(@NonNull Object obj) {
        return super.getDouble(obj);
    }

    public double getDouble(@NonNull K k, double d) {
        return this.dataConverter.toDouble(getObjectOrNull(k, Double.valueOf(d)), d);
    }

    @Nullable
    public /* bridge */ /* synthetic */ Double getDoubleOrNull(@NonNull Object obj) {
        return super.getDoubleOrNull(obj);
    }

    @Nullable
    public Double getDoubleOrNull(@NonNull K k, @Nullable Double d) {
        return this.dataConverter.toDoubleOrNull(getObjectOrNull(k, d), d);
    }

    public /* bridge */ /* synthetic */ float getFloat(@NonNull Object obj) {
        return super.getFloat(obj);
    }

    public float getFloat(@NonNull K k, float f) {
        return this.dataConverter.toFloat(getObjectOrNull(k, Float.valueOf(f)), f);
    }

    @Nullable
    public /* bridge */ /* synthetic */ Float getFloatOrNull(@NonNull Object obj) {
        return super.getFloatOrNull(obj);
    }

    @Nullable
    public Float getFloatOrNull(@NonNull K k, @Nullable Float f) {
        return this.dataConverter.toFloatOrNull(getObjectOrNull(k, f), f);
    }

    public /* bridge */ /* synthetic */ int getInteger(@NonNull Object obj) {
        return super.getInteger(obj);
    }

    public int getInteger(@NonNull K k, int i) {
        return this.dataConverter.toInteger(getObjectOrNull(k, Integer.valueOf(i)), i);
    }

    @Nullable
    public /* bridge */ /* synthetic */ Integer getIntegerOrNull(@NonNull Object obj) {
        return super.getIntegerOrNull(obj);
    }

    @Nullable
    public Integer getIntegerOrNull(@NonNull K k, @Nullable Integer num) {
        return this.dataConverter.toIntegerOrNull(getObjectOrNull(k, num), num);
    }

    @Nullable
    public /* bridge */ /* synthetic */ Object getObjectOrNull(@NonNull Object obj) {
        return super.getObjectOrNull(obj);
    }

    @Nullable
    public Object getObjectOrNull(@NonNull K k, @Nullable Object obj) {
        return contains(k) ? getParams().get(k) : obj;
    }

    @Nullable
    public /* bridge */ /* synthetic */ Object getOrNull(@NonNull Object obj) throws Exception {
        return super.getOrNull(obj);
    }

    @Nullable
    public <T> T getOrNull(@NonNull K k, @Nullable T t) throws Exception {
        return (T) this.dataConverter.toOrNull(getObjectOrNull(k, t), t);
    }

    @Nullable
    public /* bridge */ /* synthetic */ Object getOrNullSafely(@NonNull Object obj, @NonNull Function function) {
        return super.getOrNullSafely(obj, function);
    }

    @Nullable
    public /* bridge */ /* synthetic */ Object getOrNullSafely(@NonNull Object obj, @Nullable Object obj2, @NonNull Function function) {
        return super.getOrNullSafely(obj, obj2, function);
    }

    @Nullable
    public /* bridge */ /* synthetic */ String getStringOrNull(@NonNull Object obj) {
        return super.getStringOrNull(obj);
    }

    @Nullable
    public String getStringOrNull(@NonNull K k, @Nullable String str) {
        return this.dataConverter.toStringOrNull(getObjectOrNull(k, str), str);
    }

    public MapDataRetriever(@NonNull Map<K, Object> map, @NonNull DataConverter dataConverter) {
        this.params = map;
        this.dataConverter = dataConverter;
    }

    @Nullable
    public List<Object> getListOrNull(@NonNull K k) {
        return this.dataConverter.toListOrNull(getObjectOrNull(k, null));
    }

    @Nullable
    public Map<Object, Object> getMapOrNull(@NonNull K k) {
        return this.dataConverter.toMapOrNull(getObjectOrNull(k, null));
    }

    @NonNull
    public Map<K, Object> getParams() {
        return this.params;
    }

    public void clear() {
        getParams().clear();
    }

    public boolean contains(@NonNull K k) {
        return getParams().containsKey(k);
    }

    public void put(@NonNull K k, @NonNull Object obj) {
        getParams().put(k, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setParams(@Nullable Map<K, Object> map) {
        clear();
        if (map != 0) {
            getParams().putAll(map);
        }
    }
}
