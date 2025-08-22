package com.facebook.stetho.inspector.helper;

import android.util.SparseArray;
import java.util.IdentityHashMap;
import java.util.Map;

public class ObjectIdMapper {
    private SparseArray<Object> mIdToObjectMap = new SparseArray<>();
    private int mNextId = 1;
    private final Map<Object, Integer> mObjectToIdMap = new IdentityHashMap();
    protected final Object mSync = new Object();

    public void clear() {
        SparseArray<Object> sparseArray;
        synchronized (this.mSync) {
            sparseArray = this.mIdToObjectMap;
            this.mObjectToIdMap.clear();
            this.mIdToObjectMap = new SparseArray<>();
        }
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            onUnmapped(sparseArray.valueAt(i6), sparseArray.keyAt(i6));
        }
    }

    public boolean containsId(int i6) {
        boolean z9;
        synchronized (this.mSync) {
            if (this.mIdToObjectMap.get(i6) != null) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    public boolean containsObject(Object obj) {
        boolean containsKey;
        synchronized (this.mSync) {
            containsKey = this.mObjectToIdMap.containsKey(obj);
        }
        return containsKey;
    }

    public Integer getIdForObject(Object obj) {
        Integer num;
        synchronized (this.mSync) {
            num = this.mObjectToIdMap.get(obj);
        }
        return num;
    }

    public Object getObjectForId(int i6) {
        Object obj;
        synchronized (this.mSync) {
            obj = this.mIdToObjectMap.get(i6);
        }
        return obj;
    }

    public void onMapped(Object obj, int i6) {
    }

    public void onUnmapped(Object obj, int i6) {
    }

    public int putObject(Object obj) {
        synchronized (this.mSync) {
            try {
                Integer num = this.mObjectToIdMap.get(obj);
                if (num != null) {
                    int intValue = num.intValue();
                    return intValue;
                }
                int i6 = this.mNextId;
                this.mNextId = i6 + 1;
                this.mObjectToIdMap.put(obj, Integer.valueOf(i6));
                this.mIdToObjectMap.put(i6, obj);
                onMapped(obj, i6);
                return i6;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public Integer removeObject(Object obj) {
        synchronized (this.mSync) {
            try {
                Integer remove = this.mObjectToIdMap.remove(obj);
                if (remove == null) {
                    return null;
                }
                this.mIdToObjectMap.remove(remove.intValue());
                onUnmapped(obj, remove.intValue());
                return remove;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public Object removeObjectById(int i6) {
        synchronized (this.mSync) {
            try {
                Object obj = this.mIdToObjectMap.get(i6);
                if (obj == null) {
                    return null;
                }
                this.mIdToObjectMap.remove(i6);
                this.mObjectToIdMap.remove(obj);
                onUnmapped(obj, i6);
                return obj;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public int size() {
        int size;
        synchronized (this.mSync) {
            size = this.mObjectToIdMap.size();
        }
        return size;
    }
}
