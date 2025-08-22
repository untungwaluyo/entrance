package com.facebook.stetho.inspector.helper;

import com.facebook.stetho.common.LogRedirector;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.PendingRequestCallback;
import java.nio.channels.NotYetConnectedException;
import java.util.HashMap;
import java.util.Map;

public class ChromePeerManager {
    private static final String TAG = "ChromePeerManager";
    private PeerRegistrationListener mListener;
    private final Map<JsonRpcPeer, DisconnectReceiver> mReceivingPeers = new HashMap();
    private JsonRpcPeer[] mReceivingPeersSnapshot;

    public class UnregisterOnDisconnect implements DisconnectReceiver {
        private final JsonRpcPeer mPeer;

        public UnregisterOnDisconnect(JsonRpcPeer jsonRpcPeer) {
            this.mPeer = jsonRpcPeer;
        }

        public void onDisconnect() {
            ChromePeerManager.this.removePeer(this.mPeer);
        }
    }

    private synchronized JsonRpcPeer[] getReceivingPeersSnapshot() {
        try {
            if (this.mReceivingPeersSnapshot == null) {
                this.mReceivingPeersSnapshot = (JsonRpcPeer[]) this.mReceivingPeers.keySet().toArray(new JsonRpcPeer[this.mReceivingPeers.size()]);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.mReceivingPeersSnapshot;
    }

    private void sendMessageToPeers(String str, Object obj, PendingRequestCallback pendingRequestCallback) {
        for (JsonRpcPeer invokeMethod : getReceivingPeersSnapshot()) {
            try {
                invokeMethod.invokeMethod(str, obj, pendingRequestCallback);
            } catch (NotYetConnectedException e9) {
                LogRedirector.e(TAG, "Error delivering data to Chrome", e9);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0027, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean addPeer(com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.Map<com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer, com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver> r0 = r2.mReceivingPeers     // Catch:{ all -> 0x0024 }
            boolean r0 = r0.containsKey(r3)     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x000c
            monitor-exit(r2)
            r3 = 0
            return r3
        L_0x000c:
            com.facebook.stetho.inspector.helper.ChromePeerManager$UnregisterOnDisconnect r0 = new com.facebook.stetho.inspector.helper.ChromePeerManager$UnregisterOnDisconnect     // Catch:{ all -> 0x0024 }
            r0.<init>(r3)     // Catch:{ all -> 0x0024 }
            r3.registerDisconnectReceiver(r0)     // Catch:{ all -> 0x0024 }
            java.util.Map<com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer, com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver> r1 = r2.mReceivingPeers     // Catch:{ all -> 0x0024 }
            r1.put(r3, r0)     // Catch:{ all -> 0x0024 }
            r0 = 0
            r2.mReceivingPeersSnapshot = r0     // Catch:{ all -> 0x0024 }
            com.facebook.stetho.inspector.helper.PeerRegistrationListener r0 = r2.mListener     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0026
            r0.onPeerRegistered(r3)     // Catch:{ all -> 0x0024 }
            goto L_0x0026
        L_0x0024:
            r3 = move-exception
            goto L_0x0029
        L_0x0026:
            monitor-exit(r2)
            r3 = 1
            return r3
        L_0x0029:
            monitor-exit(r2)     // Catch:{ all -> 0x0024 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.inspector.helper.ChromePeerManager.addPeer(com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer):boolean");
    }

    public synchronized boolean hasRegisteredPeers() {
        return !this.mReceivingPeers.isEmpty();
    }

    public void invokeMethodOnPeers(String str, Object obj, PendingRequestCallback pendingRequestCallback) {
        Util.throwIfNull(pendingRequestCallback);
        sendMessageToPeers(str, obj, pendingRequestCallback);
    }

    public synchronized void removePeer(JsonRpcPeer jsonRpcPeer) {
        if (this.mReceivingPeers.remove(jsonRpcPeer) != null) {
            this.mReceivingPeersSnapshot = null;
            PeerRegistrationListener peerRegistrationListener = this.mListener;
            if (peerRegistrationListener != null) {
                peerRegistrationListener.onPeerUnregistered(jsonRpcPeer);
            }
        }
    }

    public void sendNotificationToPeers(String str, Object obj) {
        sendMessageToPeers(str, obj, (PendingRequestCallback) null);
    }

    public synchronized void setListener(PeerRegistrationListener peerRegistrationListener) {
        this.mListener = peerRegistrationListener;
    }
}
