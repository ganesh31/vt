package com.google.appinventor.components.runtime.util;

import android.content.Context;
import android.util.Log;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.ReplForm;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeSet;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpReceiver;
import org.webrtc.SdpObserver;
import org.webrtc.SessionDescription;

/* loaded from: classes.dex */
public class WebRTCNativeMgr {
    private static final String a = "AppInvWebRTC";

    /* renamed from: a, reason: collision with other field name */
    private static final CharsetDecoder f1974a = Charset.forName("UTF-8").newDecoder();

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f1975a = true;

    /* renamed from: a, reason: collision with other field name */
    private ReplForm f1976a;

    /* renamed from: a, reason: collision with other field name */
    private List<PeerConnection.IceServer> f1977a;

    /* renamed from: a, reason: collision with other field name */
    private PeerConnection f1984a;
    private String b;
    private String c;
    private String d;

    /* renamed from: a, reason: collision with other field name */
    private TreeSet<String> f1980a = new TreeSet<>();

    /* renamed from: b, reason: collision with other field name */
    private boolean f1986b = false;

    /* renamed from: c, reason: collision with other field name */
    private volatile boolean f1987c = true;

    /* renamed from: d, reason: collision with other field name */
    private volatile boolean f1988d = false;
    private boolean e = true;

    /* renamed from: a, reason: collision with other field name */
    private Random f1978a = new Random();

    /* renamed from: a, reason: collision with other field name */
    private DataChannel f1982a = null;

    /* renamed from: a, reason: collision with other field name */
    Timer f1979a = new Timer();

    /* renamed from: a, reason: collision with other field name */
    SdpObserver f1985a = new SdpObserver() { // from class: com.google.appinventor.components.runtime.util.WebRTCNativeMgr.1
        public void onSetFailure(String str) {
        }

        public void onSetSuccess() {
        }

        public void onCreateFailure(String str) {
            Log.d(WebRTCNativeMgr.a, "onCreateFailure: " + str);
        }

        public void onCreateSuccess(SessionDescription sessionDescription) throws JSONException {
            try {
                Log.d(WebRTCNativeMgr.a, "sdp.type = " + sessionDescription.type.canonicalForm());
                Log.d(WebRTCNativeMgr.a, "sdp.description = " + sessionDescription.description);
                new DataChannel.Init();
                if (sessionDescription.type == SessionDescription.Type.OFFER) {
                    Log.d(WebRTCNativeMgr.a, "Got offer, about to set remote description (again?)");
                    WebRTCNativeMgr.this.f1984a.setRemoteDescription(WebRTCNativeMgr.this.f1985a, sessionDescription);
                } else if (sessionDescription.type == SessionDescription.Type.ANSWER) {
                    Log.d(WebRTCNativeMgr.a, "onCreateSuccess: type = ANSWER");
                    WebRTCNativeMgr.this.f1984a.setLocalDescription(WebRTCNativeMgr.this.f1985a, sessionDescription);
                    WebRTCNativeMgr.this.f1988d = true;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "answer");
                    jSONObject.put("sdp", sessionDescription.description);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("offer", jSONObject);
                    WebRTCNativeMgr.this.a(jSONObject2);
                }
            } catch (Exception e) {
                Log.e(WebRTCNativeMgr.a, "Exception during onCreateSuccess", e);
            }
        }
    };

    /* renamed from: a, reason: collision with other field name */
    PeerConnection.Observer f1983a = new PeerConnection.Observer() { // from class: com.google.appinventor.components.runtime.util.WebRTCNativeMgr.2
        public void onAddStream(MediaStream mediaStream) {
        }

        public void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
        }

        public void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr) {
        }

        public void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
        }

        public void onIceConnectionReceivingChange(boolean z) {
        }

        public void onRemoveStream(MediaStream mediaStream) {
        }

        public void onRenegotiationNeeded() {
        }

        public void onDataChannel(DataChannel dataChannel) {
            Log.d(WebRTCNativeMgr.a, "Have Data Channel!");
            Log.d(WebRTCNativeMgr.a, "v5");
            WebRTCNativeMgr.this.f1982a = dataChannel;
            dataChannel.registerObserver(WebRTCNativeMgr.this.f1981a);
            WebRTCNativeMgr.this.f1987c = false;
            WebRTCNativeMgr.this.f1979a.cancel();
            Log.d(WebRTCNativeMgr.a, "Poller() Canceled");
            WebRTCNativeMgr.this.f1980a.clear();
        }

        public void onIceCandidate(IceCandidate iceCandidate) throws JSONException {
            try {
                Log.d(WebRTCNativeMgr.a, "IceCandidate = " + iceCandidate.toString());
                if (iceCandidate.sdp == null) {
                    Log.d(WebRTCNativeMgr.a, "IceCandidate is null");
                } else {
                    Log.d(WebRTCNativeMgr.a, "IceCandidateSDP = " + iceCandidate.sdp);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("nonce", WebRTCNativeMgr.this.f1978a.nextInt(Form.MAX_PERMISSION_NONCE));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("candidate", iceCandidate.sdp);
                jSONObject2.put("sdpMLineIndex", iceCandidate.sdpMLineIndex);
                jSONObject2.put("sdpMid", iceCandidate.sdpMid);
                jSONObject.put("candidate", jSONObject2);
                WebRTCNativeMgr.this.a(jSONObject);
            } catch (Exception e) {
                Log.e(WebRTCNativeMgr.a, "Exception during onIceCandidate", e);
            }
        }

        public void onIceGatheringChange(PeerConnection.IceGatheringState iceGatheringState) {
            Log.d(WebRTCNativeMgr.a, "onIceGatheringChange: iceGatheringState = " + iceGatheringState);
        }

        public void onSignalingChange(PeerConnection.SignalingState signalingState) {
            Log.d(WebRTCNativeMgr.a, "onSignalingChange: signalingState = " + signalingState);
        }
    };

    /* renamed from: a, reason: collision with other field name */
    DataChannel.Observer f1981a = new DataChannel.Observer() { // from class: com.google.appinventor.components.runtime.util.WebRTCNativeMgr.3
        public void onBufferedAmountChange(long j) {
        }

        public void onStateChange() {
        }

        public void onMessage(DataChannel.Buffer buffer) {
            try {
                String string = WebRTCNativeMgr.f1974a.decode(buffer.data).toString();
                Log.d(WebRTCNativeMgr.a, "onMessage: received: " + string);
                WebRTCNativeMgr.this.f1976a.evalScheme(string);
            } catch (CharacterCodingException e) {
                Log.e(WebRTCNativeMgr.a, "onMessage decoder error", e);
            }
        }
    };

    public WebRTCNativeMgr(String str, String str2) throws JSONException {
        this.c = null;
        this.d = null;
        this.f1977a = new ArrayList();
        this.c = str;
        try {
            JSONObject jSONObject = new JSONObject((str2.isEmpty() || str2.startsWith("OK")) ? "{\"rendezvous2\" : \"rendezvous.niotron.com\",\"iceservers\" : [{ \"server\" : \"stun:stun.l.google.com:19302\" },{ \"server\" : \"turn:turn.appinventor.mit.edu:3478\",\"username\" : \"oh\",\"password\" : \"boy\"}]}" : str2);
            this.d = jSONObject.getString("rendezvous2");
            JSONArray jSONArray = jSONObject.getJSONArray("iceservers");
            this.f1977a = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                PeerConnection.IceServer.Builder builder = PeerConnection.IceServer.builder(jSONObject2.getString("server"));
                Log.d(a, "Adding iceServer = " + jSONObject2.getString("server"));
                if (jSONObject2.has("username")) {
                    builder.setUsername(jSONObject2.getString("username"));
                }
                if (jSONObject2.has("password")) {
                    builder.setPassword(jSONObject2.getString("password"));
                }
                this.f1977a.add(builder.createIceServer());
            }
        } catch (JSONException e) {
            Log.e(a, "parsing iceServers:", e);
        }
    }

    public void initiate(ReplForm replForm, Context context, String str) {
        this.f1976a = replForm;
        this.b = str;
        PeerConnectionFactory.initializeAndroidGlobals(context, false);
        PeerConnectionFactory peerConnectionFactory = new PeerConnectionFactory(new PeerConnectionFactory.Options());
        PeerConnection.RTCConfiguration rTCConfiguration = new PeerConnection.RTCConfiguration(this.f1977a);
        rTCConfiguration.continualGatheringPolicy = PeerConnection.ContinualGatheringPolicy.GATHER_CONTINUALLY;
        this.f1984a = peerConnectionFactory.createPeerConnection(rTCConfiguration, new MediaConstraints(), this.f1983a);
        this.f1979a.schedule(new TimerTask() { // from class: com.google.appinventor.components.runtime.util.WebRTCNativeMgr.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() throws Throwable {
                WebRTCNativeMgr.this.m298a();
            }
        }, 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: collision with other method in class */
    public void m298a() throws Throwable {
        try {
            if (!this.f1987c) {
                return;
            }
            Log.d(a, "Poller() Called");
            Log.d(a, "Poller: rendezvousServer2 = " + this.d);
            HttpResponse httpResponseExecute = new DefaultHttpClient().execute(new HttpGet("https://" + this.d + "/rendezvous2/" + this.b + "-s"));
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpResponseExecute.getEntity().getContent()));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
                if (!this.f1987c) {
                    Log.d(a, "keepPolling is false, we're done!");
                    return;
                }
                String string = sb.toString();
                Log.d(a, "response = " + string);
                if (string.equals("")) {
                    Log.d(a, "Received an empty response");
                    return;
                }
                JSONArray jSONArray = new JSONArray(string);
                Log.d(a, "jsonArray.length() = " + jSONArray.length());
                int i = 0;
                while (i < jSONArray.length()) {
                    Log.d(a, "i = " + i);
                    Log.d(a, "element = " + jSONArray.optString(i));
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                    if (!this.f1986b) {
                        if (jSONObject.has("offer")) {
                            JSONObject jSONObject2 = (JSONObject) jSONObject.get("offer");
                            String strOptString = jSONObject2.optString("sdp");
                            String strOptString2 = jSONObject2.optString("type");
                            this.f1986b = true;
                            Log.d(a, "sdb = " + strOptString);
                            Log.d(a, "type = " + strOptString2);
                            Log.d(a, "About to set remote offer");
                            Log.d(a, "Got offer, about to set remote description (maincode)");
                            this.f1984a.setRemoteDescription(this.f1985a, new SessionDescription(SessionDescription.Type.OFFER, strOptString));
                            this.f1984a.createAnswer(this.f1985a, new MediaConstraints());
                            Log.d(a, "createAnswer returned");
                            i = -1;
                            i++;
                        } else {
                            i++;
                        }
                    } else {
                        if (jSONObject.has("nonce")) {
                            if (!this.f1988d) {
                                Log.d(a, "Incoming candidate before local description set, punting");
                                return;
                            }
                            if (jSONObject.has("offer")) {
                                i++;
                                Log.d(a, "skipping offer, already processed");
                            } else if (jSONObject.isNull("candidate")) {
                                i++;
                            } else {
                                String strOptString3 = jSONObject.optString("nonce");
                                JSONObject jSONObject3 = (JSONObject) jSONObject.get("candidate");
                                String strOptString4 = jSONObject3.optString("candidate");
                                String strOptString5 = jSONObject3.optString("sdpMid");
                                int iOptInt = jSONObject3.optInt("sdpMLineIndex");
                                if (!this.f1980a.contains(strOptString3)) {
                                    this.f1980a.add(strOptString3);
                                    Log.d(a, "new nonce, about to add candidate!");
                                    Log.d(a, "candidate = " + strOptString4);
                                    this.f1984a.addIceCandidate(new IceCandidate(strOptString5, iOptInt, strOptString4));
                                    Log.d(a, "addIceCandidate returned");
                                }
                            }
                        }
                        i++;
                    }
                }
                Log.d(a, "exited loop");
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e) {
            Log.e(a, "Caught IOException: " + e.toString(), e);
        } catch (JSONException e2) {
            Log.e(a, "Caught JSONException: " + e2.toString(), e2);
        } catch (Exception e3) {
            Log.e(a, "Caught Exception: " + e3.toString(), e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final JSONObject jSONObject) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.util.WebRTCNativeMgr.5
            @Override // java.lang.Runnable
            public void run() throws JSONException, IOException {
                try {
                    jSONObject.put("first", WebRTCNativeMgr.this.e);
                    jSONObject.put("webrtc", true);
                    jSONObject.put("key", WebRTCNativeMgr.this.b + "-r");
                    if (WebRTCNativeMgr.this.e) {
                        WebRTCNativeMgr.this.e = false;
                        jSONObject.put("apiversion", SdkLevel.getLevel());
                    }
                    DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
                    HttpPost httpPost = new HttpPost("https://" + WebRTCNativeMgr.this.d + "/rendezvous2/");
                    try {
                        Log.d(WebRTCNativeMgr.a, "About to send = " + jSONObject.toString());
                        httpPost.setEntity(new StringEntity(jSONObject.toString()));
                        defaultHttpClient.execute(httpPost);
                    } catch (IOException e) {
                        Log.e(WebRTCNativeMgr.a, "sendRedezvous IOException", e);
                    }
                } catch (Exception e2) {
                    Log.e(WebRTCNativeMgr.a, "Exception in sendRendezvous", e2);
                }
            }
        });
    }

    public void send(String str) {
        try {
            if (this.f1982a == null) {
                Log.w(a, "No Data Channel in Send");
            } else {
                this.f1982a.send(new DataChannel.Buffer(ByteBuffer.wrap(str.getBytes("UTF-8")), false));
            }
        } catch (UnsupportedEncodingException e) {
            Log.e(a, "While encoding data to send to companion", e);
        }
    }
}
