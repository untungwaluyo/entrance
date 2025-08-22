package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.stetho.inspector.domstorage.DOMStoragePeerManager;
import com.facebook.stetho.inspector.domstorage.SharedPreferencesHelper;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.ObjectMapper;
import com.facebook.stetho.json.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class DOMStorage implements ChromeDevtoolsDomain {
    private final Context mContext;
    private final DOMStoragePeerManager mDOMStoragePeerManager;
    private final ObjectMapper mObjectMapper = new ObjectMapper();

    public static class DOMStorageAssignmentException extends Exception {
        public DOMStorageAssignmentException(String str) {
            super(str);
        }
    }

    public static class DomStorageItemAddedParams {
        @JsonProperty(required = true)
        public String key;
        @JsonProperty(required = true)
        public String newValue;
        @JsonProperty(required = true)
        public StorageId storageId;
    }

    public static class DomStorageItemRemovedParams {
        @JsonProperty(required = true)
        public String key;
        @JsonProperty(required = true)
        public StorageId storageId;
    }

    public static class DomStorageItemUpdatedParams {
        @JsonProperty(required = true)
        public String key;
        @JsonProperty(required = true)
        public String newValue;
        @JsonProperty(required = true)
        public String oldValue;
        @JsonProperty(required = true)
        public StorageId storageId;
    }

    public static class DomStorageItemsClearedParams {
        @JsonProperty(required = true)
        public StorageId storageId;
    }

    public static class GetDOMStorageItemsResult implements JsonRpcResult {
        @JsonProperty(required = true)
        public List<List<String>> entries;

        private GetDOMStorageItemsResult() {
        }
    }

    public static class StorageId {
        @JsonProperty(required = true)
        public boolean isLocalStorage;
        @JsonProperty(required = true)
        public String securityOrigin;
    }

    public DOMStorage(Context context) {
        this.mContext = context;
        this.mDOMStoragePeerManager = new DOMStoragePeerManager(context);
    }

    private static void assignByType(SharedPreferences.Editor editor, String str, Object obj) {
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Float) {
            editor.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof String) {
            editor.putString(str, (String) obj);
        } else if (obj instanceof Set) {
            editor.putStringSet(str, (Set) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type=".concat(obj.getClass().getName()));
        }
    }

    @ChromeDevtoolsMethod
    public void disable(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        this.mDOMStoragePeerManager.removePeer(jsonRpcPeer);
    }

    @ChromeDevtoolsMethod
    public void enable(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        this.mDOMStoragePeerManager.addPeer(jsonRpcPeer);
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getDOMStorageItems(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        StorageId storageId = (StorageId) this.mObjectMapper.convertValue(jSONObject.getJSONObject("storageId"), StorageId.class);
        ArrayList arrayList = new ArrayList();
        String str = storageId.securityOrigin;
        if (storageId.isLocalStorage) {
            for (Map.Entry next : SharedPreferencesHelper.getSharedPreferenceEntriesSorted(this.mContext.getSharedPreferences(str, 0))) {
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(next.getKey());
                arrayList2.add(SharedPreferencesHelper.valueToString(next.getValue()));
                arrayList.add(arrayList2);
            }
        }
        GetDOMStorageItemsResult getDOMStorageItemsResult = new GetDOMStorageItemsResult();
        getDOMStorageItemsResult.entries = arrayList;
        return getDOMStorageItemsResult;
    }

    @ChromeDevtoolsMethod
    public void removeDOMStorageItem(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        StorageId storageId = (StorageId) this.mObjectMapper.convertValue(jSONObject.getJSONObject("storageId"), StorageId.class);
        String string = jSONObject.getString("key");
        if (storageId.isLocalStorage) {
            this.mContext.getSharedPreferences(storageId.securityOrigin, 0).edit().remove(string).apply();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:4|5|6|7|9|10|11) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0048 */
    @com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setDOMStorageItem(com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer r8, org.json.JSONObject r9) {
        /*
            r7 = this;
            java.lang.String r8 = "Type mismatch setting "
            java.lang.String r0 = "Unsupported: cannot add new key "
            com.facebook.stetho.json.ObjectMapper r1 = r7.mObjectMapper
            java.lang.String r2 = "storageId"
            org.json.JSONObject r2 = r9.getJSONObject(r2)
            java.lang.Class<com.facebook.stetho.inspector.protocol.module.DOMStorage$StorageId> r3 = com.facebook.stetho.inspector.protocol.module.DOMStorage.StorageId.class
            java.lang.Object r1 = r1.convertValue(r2, r3)
            com.facebook.stetho.inspector.protocol.module.DOMStorage$StorageId r1 = (com.facebook.stetho.inspector.protocol.module.DOMStorage.StorageId) r1
            java.lang.String r2 = "key"
            java.lang.String r2 = r9.getString(r2)
            java.lang.String r3 = "value"
            java.lang.String r9 = r9.getString(r3)
            boolean r3 = r1.isLocalStorage
            if (r3 == 0) goto L_0x00b2
            android.content.Context r3 = r7.mContext
            java.lang.String r4 = r1.securityOrigin
            r5 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r4, r5)
            java.util.Map r4 = r3.getAll()
            java.lang.Object r4 = r4.get(r2)
            if (r4 == 0) goto L_0x0079
            android.content.SharedPreferences$Editor r0 = r3.edit()     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.Object r5 = com.facebook.stetho.inspector.domstorage.SharedPreferencesHelper.valueFromString(r9, r4)     // Catch:{ IllegalArgumentException -> 0x0048 }
            assignByType(r0, r2, r5)     // Catch:{ IllegalArgumentException -> 0x0048 }
            r0.apply()     // Catch:{ IllegalArgumentException -> 0x0048 }
            goto L_0x00b2
        L_0x0046:
            r8 = move-exception
            goto L_0x0090
        L_0x0048:
            com.facebook.stetho.inspector.protocol.module.DOMStorage$DOMStorageAssignmentException r0 = new com.facebook.stetho.inspector.protocol.module.DOMStorage$DOMStorageAssignmentException     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.util.Locale r5 = java.util.Locale.US     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.Class r5 = r4.getClass()     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.String r5 = r5.getSimpleName()     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r6.<init>(r8)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r6.append(r2)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.String r8 = " to "
            r6.append(r8)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r6.append(r9)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.String r8 = " (expected "
            r6.append(r8)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r6.append(r5)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.String r8 = ")"
            r6.append(r8)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.String r8 = r6.toString()     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r0.<init>(r8)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            throw r0     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
        L_0x0079:
            com.facebook.stetho.inspector.protocol.module.DOMStorage$DOMStorageAssignmentException r8 = new com.facebook.stetho.inspector.protocol.module.DOMStorage$DOMStorageAssignmentException     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r5.<init>(r0)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r5.append(r2)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.String r0 = " due to lack of type inference"
            r5.append(r0)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            java.lang.String r0 = r5.toString()     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            r8.<init>(r0)     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
            throw r8     // Catch:{ DOMStorageAssignmentException -> 0x0046 }
        L_0x0090:
            com.facebook.stetho.inspector.domstorage.DOMStoragePeerManager r0 = r7.mDOMStoragePeerManager
            com.facebook.stetho.inspector.protocol.module.Console$MessageLevel r5 = com.facebook.stetho.inspector.protocol.module.Console.MessageLevel.ERROR
            com.facebook.stetho.inspector.protocol.module.Console$MessageSource r6 = com.facebook.stetho.inspector.protocol.module.Console.MessageSource.STORAGE
            java.lang.String r8 = r8.getMessage()
            com.facebook.stetho.inspector.console.CLog.writeToConsole(r0, r5, r6, r8)
            boolean r8 = r3.contains(r2)
            if (r8 == 0) goto L_0x00ad
            com.facebook.stetho.inspector.domstorage.DOMStoragePeerManager r8 = r7.mDOMStoragePeerManager
            java.lang.String r0 = com.facebook.stetho.inspector.domstorage.SharedPreferencesHelper.valueToString(r4)
            r8.signalItemUpdated(r1, r2, r9, r0)
            goto L_0x00b2
        L_0x00ad:
            com.facebook.stetho.inspector.domstorage.DOMStoragePeerManager r8 = r7.mDOMStoragePeerManager
            r8.signalItemRemoved(r1, r2)
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.inspector.protocol.module.DOMStorage.setDOMStorageItem(com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer, org.json.JSONObject):void");
    }
}
