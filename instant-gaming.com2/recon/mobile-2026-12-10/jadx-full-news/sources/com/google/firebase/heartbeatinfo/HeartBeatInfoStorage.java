package com.google.firebase.heartbeatinfo;

import android.content.Context;
import androidx.datastore.preferences.core.MutablePreferences;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.datastorage.JavaDataStorageKt;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class HeartBeatInfoStorage {
    private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
    private static final int HEART_BEAT_COUNT_LIMIT = 30;
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static HeartBeatInfoStorage instance;
    private final JavaDataStorage firebaseDataStore;
    private static final androidx.datastore.preferences.core.c.a GLOBAL = androidx.datastore.preferences.core.f.f("fire-global");
    private static final androidx.datastore.preferences.core.c.a HEART_BEAT_COUNT_TAG = androidx.datastore.preferences.core.f.f("fire-count");
    private static final androidx.datastore.preferences.core.c.a LAST_STORED_DATE = androidx.datastore.preferences.core.f.g("last-used-date");

    public HeartBeatInfoStorage(Context context, String str) {
        this.firebaseDataStore = new JavaDataStorage(context, HEARTBEAT_PREFERENCES_NAME + str);
    }

    public static /* synthetic */ m a(long j10, MutablePreferences mutablePreferences) {
        mutablePreferences.j(GLOBAL, Long.valueOf(j10));
        return null;
    }

    public static /* synthetic */ m b(HeartBeatInfoStorage heartBeatInfoStorage, String str, String str2, androidx.datastore.preferences.core.c.a aVar, MutablePreferences mutablePreferences) {
        heartBeatInfoStorage.getClass();
        androidx.datastore.preferences.core.c.a aVar2 = LAST_STORED_DATE;
        if (((String) JavaDataStorageKt.getOrDefault(mutablePreferences, aVar2, "")).equals(str)) {
            androidx.datastore.preferences.core.c.a storedUserAgentString = heartBeatInfoStorage.getStoredUserAgentString(mutablePreferences, str);
            if (storedUserAgentString == null || storedUserAgentString.a().equals(str2)) {
                return null;
            }
            heartBeatInfoStorage.updateStoredUserAgent(mutablePreferences, aVar, str);
            return null;
        }
        androidx.datastore.preferences.core.c.a aVar3 = HEART_BEAT_COUNT_TAG;
        long jLongValue = ((Long) JavaDataStorageKt.getOrDefault(mutablePreferences, aVar3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = heartBeatInfoStorage.cleanUpStoredHeartBeats(mutablePreferences);
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(mutablePreferences, aVar, new HashSet()));
        hashSet.add(str);
        mutablePreferences.j(aVar, hashSet);
        mutablePreferences.j(aVar3, Long.valueOf(jLongValue + 1));
        mutablePreferences.j(aVar2, str);
        return null;
    }

    public static /* synthetic */ m c(HeartBeatInfoStorage heartBeatInfoStorage, MutablePreferences mutablePreferences) {
        heartBeatInfoStorage.getClass();
        long j10 = 0;
        for (Map.Entry entry : mutablePreferences.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                androidx.datastore.preferences.core.c.a aVar = (androidx.datastore.preferences.core.c.a) entry.getKey();
                Set set = (Set) entry.getValue();
                String formattedDate = heartBeatInfoStorage.getFormattedDate(System.currentTimeMillis());
                if (set.contains(formattedDate)) {
                    mutablePreferences.j(aVar, f.a(new Object[]{formattedDate}));
                    j10++;
                } else {
                    mutablePreferences.i(aVar);
                }
            }
        }
        if (j10 == 0) {
            mutablePreferences.i(HEART_BEAT_COUNT_TAG);
            return null;
        }
        mutablePreferences.j(HEART_BEAT_COUNT_TAG, Long.valueOf(j10));
        return null;
    }

    private long cleanUpStoredHeartBeats(MutablePreferences mutablePreferences) {
        long jLongValue = ((Long) JavaDataStorageKt.getOrDefault(mutablePreferences, HEART_BEAT_COUNT_TAG, 0L)).longValue();
        Set hashSet = new HashSet();
        String str = null;
        String strA = "";
        for (Map.Entry entry : mutablePreferences.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Set<String> set = (Set) entry.getValue();
                for (String str2 : set) {
                    if (str == null || str.compareTo(str2) > 0) {
                        strA = ((androidx.datastore.preferences.core.c.a) entry.getKey()).a();
                        hashSet = set;
                        str = str2;
                    }
                }
            }
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.remove(str);
        mutablePreferences.j(androidx.datastore.preferences.core.f.h(strA), hashSet2);
        long j10 = jLongValue - 1;
        mutablePreferences.j(HEART_BEAT_COUNT_TAG, Long.valueOf(j10));
        return j10;
    }

    public static /* synthetic */ m d(HeartBeatInfoStorage heartBeatInfoStorage, String str, MutablePreferences mutablePreferences) {
        heartBeatInfoStorage.getClass();
        mutablePreferences.j(LAST_STORED_DATE, str);
        heartBeatInfoStorage.removeStoredDate(mutablePreferences, str);
        return null;
    }

    private String getFormattedDate(long j10) {
        return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private androidx.datastore.preferences.core.c.a getStoredUserAgentString(MutablePreferences mutablePreferences, String str) {
        for (Map.Entry entry : mutablePreferences.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return androidx.datastore.preferences.core.f.h(((androidx.datastore.preferences.core.c.a) entry.getKey()).a());
                    }
                }
            }
        }
        return null;
    }

    private void removeStoredDate(MutablePreferences mutablePreferences, String str) {
        androidx.datastore.preferences.core.c.a storedUserAgentString = getStoredUserAgentString(mutablePreferences, str);
        if (storedUserAgentString == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(mutablePreferences, storedUserAgentString, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            mutablePreferences.i(storedUserAgentString);
        } else {
            mutablePreferences.j(storedUserAgentString, hashSet);
        }
    }

    private void updateStoredUserAgent(MutablePreferences mutablePreferences, androidx.datastore.preferences.core.c.a aVar, String str) {
        removeStoredDate(mutablePreferences, str);
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(mutablePreferences, aVar, new HashSet()));
        hashSet.add(str);
        mutablePreferences.j(aVar, hashSet);
    }

    synchronized void deleteAllHeartBeats() {
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.h
            @Override // m8.l
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.c(this.f11981a, (MutablePreferences) obj);
            }
        });
    }

    synchronized List<HeartBeatResult> getAllHeartBeats() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String formattedDate = getFormattedDate(System.currentTimeMillis());
            for (Map.Entry<androidx.datastore.preferences.core.c.a, Object> entry : this.firebaseDataStore.getAllSync().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(formattedDate);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(HeartBeatResult.create(entry.getKey().a(), new ArrayList(hashSet)));
                    }
                }
            }
            updateGlobalHeartBeat(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    int getHeartBeatCount() {
        return ((Long) this.firebaseDataStore.getSync(HEART_BEAT_COUNT_TAG, 0L)).intValue();
    }

    synchronized long getLastGlobalHeartBeat() {
        return ((Long) this.firebaseDataStore.getSync(GLOBAL, -1L)).longValue();
    }

    boolean isSameDateUtc(long j10, long j11) {
        return getFormattedDate(j10).equals(getFormattedDate(j11));
    }

    synchronized void postHeartBeatCleanUp() {
        final String formattedDate = getFormattedDate(System.currentTimeMillis());
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.i
            @Override // m8.l
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.d(this.f11982a, formattedDate, (MutablePreferences) obj);
            }
        });
    }

    synchronized boolean shouldSendGlobalHeartBeat(long j10) {
        return shouldSendSdkHeartBeat(GLOBAL, j10);
    }

    synchronized boolean shouldSendSdkHeartBeat(androidx.datastore.preferences.core.c.a aVar, long j10) {
        if (isSameDateUtc(((Long) this.firebaseDataStore.getSync(aVar, -1L)).longValue(), j10)) {
            return false;
        }
        this.firebaseDataStore.putSync(aVar, Long.valueOf(j10));
        return true;
    }

    synchronized void storeHeartBeat(long j10, final String str) {
        final String formattedDate = getFormattedDate(j10);
        final androidx.datastore.preferences.core.c.a aVarH = androidx.datastore.preferences.core.f.h(str);
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.g
            @Override // m8.l
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.b(this.f11977a, formattedDate, str, aVarH, (MutablePreferences) obj);
            }
        });
    }

    synchronized void updateGlobalHeartBeat(final long j10) {
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.j
            @Override // m8.l
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.a(j10, (MutablePreferences) obj);
            }
        });
    }

    HeartBeatInfoStorage(JavaDataStorage javaDataStorage) {
        this.firebaseDataStore = javaDataStorage;
    }
}
