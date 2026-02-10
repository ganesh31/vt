package com.onesignal;

import com.onesignal.influence.domain.OSInfluenceType;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class OSOutcomeEvent {
    private static final String NOTIFICATION_IDS = "notification_ids";
    private static final String OUTCOME_ID = "id";
    private static final String SESSION = "session";
    private static final String TIMESTAMP = "timestamp";
    private static final String WEIGHT = "weight";
    private String name;
    private JSONArray notificationIds;
    private OSInfluenceType session;
    private long timestamp;
    private Float weight;

    public OSOutcomeEvent(OSInfluenceType oSInfluenceType, JSONArray jSONArray, String str, long j, float f) {
        this.session = oSInfluenceType;
        this.notificationIds = jSONArray;
        this.name = str;
        this.timestamp = j;
        this.weight = Float.valueOf(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onesignal.OSOutcomeEvent fromOutcomeEventParamsV2toOutcomeEventV1(com.onesignal.outcomes.domain.OSOutcomeEventParams r9) {
        /*
            com.onesignal.influence.domain.OSInfluenceType r0 = com.onesignal.influence.domain.OSInfluenceType.UNATTRIBUTED
            com.onesignal.outcomes.domain.OSOutcomeSource r1 = r9.getOutcomeSource()
            if (r1 == 0) goto L5e
            com.onesignal.outcomes.domain.OSOutcomeSource r1 = r9.getOutcomeSource()
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r2 = r1.getDirectBody()
            if (r2 == 0) goto L35
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r2 = r1.getDirectBody()
            org.json.JSONArray r2 = r2.getNotificationIds()
            if (r2 == 0) goto L35
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r2 = r1.getDirectBody()
            org.json.JSONArray r2 = r2.getNotificationIds()
            int r2 = r2.length()
            if (r2 <= 0) goto L35
            com.onesignal.influence.domain.OSInfluenceType r0 = com.onesignal.influence.domain.OSInfluenceType.DIRECT
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r1 = r1.getDirectBody()
            org.json.JSONArray r1 = r1.getNotificationIds()
            goto L5f
        L35:
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r2 = r1.getIndirectBody()
            if (r2 == 0) goto L5e
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r2 = r1.getIndirectBody()
            org.json.JSONArray r2 = r2.getNotificationIds()
            if (r2 == 0) goto L5e
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r2 = r1.getIndirectBody()
            org.json.JSONArray r2 = r2.getNotificationIds()
            int r2 = r2.length()
            if (r2 <= 0) goto L5e
            com.onesignal.influence.domain.OSInfluenceType r0 = com.onesignal.influence.domain.OSInfluenceType.INDIRECT
            com.onesignal.outcomes.domain.OSOutcomeSourceBody r1 = r1.getIndirectBody()
            org.json.JSONArray r1 = r1.getNotificationIds()
            goto L5f
        L5e:
            r1 = 0
        L5f:
            r3 = r0
            r4 = r1
            com.onesignal.OSOutcomeEvent r0 = new com.onesignal.OSOutcomeEvent
            java.lang.String r5 = r9.getOutcomeId()
            long r6 = r9.getTimestamp()
            float r8 = r9.getWeight()
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.OSOutcomeEvent.fromOutcomeEventParamsV2toOutcomeEventV1(com.onesignal.outcomes.domain.OSOutcomeEventParams):com.onesignal.OSOutcomeEvent");
    }

    public OSInfluenceType getSession() {
        return this.session;
    }

    public JSONArray getNotificationIds() {
        return this.notificationIds;
    }

    public String getName() {
        return this.name;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public float getWeight() {
        return this.weight.floatValue();
    }

    public JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session", this.session);
        jSONObject.put("notification_ids", this.notificationIds);
        jSONObject.put("id", this.name);
        jSONObject.put("timestamp", this.timestamp);
        jSONObject.put("weight", this.weight);
        return jSONObject;
    }

    public JSONObject toJSONObjectForMeasure() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = this.notificationIds;
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONObject.put("notification_ids", this.notificationIds);
        }
        jSONObject.put("id", this.name);
        if (this.weight.floatValue() > 0.0f) {
            jSONObject.put("weight", this.weight);
        }
        long j = this.timestamp;
        if (j > 0) {
            jSONObject.put("timestamp", j);
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OSOutcomeEvent oSOutcomeEvent = (OSOutcomeEvent) obj;
        return this.session.equals(oSOutcomeEvent.session) && this.notificationIds.equals(oSOutcomeEvent.notificationIds) && this.name.equals(oSOutcomeEvent.name) && this.timestamp == oSOutcomeEvent.timestamp && this.weight.equals(oSOutcomeEvent.weight);
    }

    public int hashCode() {
        int iHashCode = 1;
        Object[] objArr = {this.session, this.notificationIds, this.name, Long.valueOf(this.timestamp), this.weight};
        for (int i = 0; i < 5; i++) {
            Object obj = objArr[i];
            iHashCode = (iHashCode * 31) + (obj == null ? 0 : obj.hashCode());
        }
        return iHashCode;
    }

    public String toString() {
        return "OutcomeEvent{session=" + this.session + ", notificationIds=" + this.notificationIds + ", name='" + this.name + "', timestamp=" + this.timestamp + ", weight=" + this.weight + '}';
    }
}
