package com.facebook.appevents;

import a4.i;
import android.content.Context;
import com.facebook.z;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import kotlin.jvm.internal.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7353a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7354b = c.class.getName();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a extends ObjectInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0108a f7355a = new C0108a(null);

        /* JADX INFO: renamed from: com.facebook.appevents.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0108a {
            public /* synthetic */ C0108a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0108a() {
            }
        }

        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        protected ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
            if (j.a(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                resultClassDescriptor = ObjectStreamClass.lookup(AccessTokenAppIdPair.SerializationProxyV1.class);
            } else if (j.a(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                resultClassDescriptor = ObjectStreamClass.lookup(AppEvent.SerializationProxyV2.class);
            }
            j.e(resultClassDescriptor, "resultClassDescriptor");
            return resultClassDescriptor;
        }
    }

    private c() {
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x003e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:63), block:B:16:0x003e */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0040: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:65), block:B:17:0x0040 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0042: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:67), block:B:18:0x0042 */
    public static final synchronized PersistedEvents a() {
        PersistedEvents persistedEvents;
        File fileStreamPath;
        PersistedEvents persistedEvents2;
        PersistedEvents persistedEvents3;
        PersistedEvents persistedEvents4;
        Throwable th;
        i.b();
        Context contextM = z.m();
        PersistedEvents persistedEvents5 = null;
        try {
            try {
                try {
                    try {
                        FileInputStream fileInputStreamOpenFileInput = contextM.openFileInput("AppEventsLogger.persistedevents");
                        j.e(fileInputStreamOpenFileInput, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");
                        a aVar = new a(new BufferedInputStream(fileInputStreamOpenFileInput));
                        try {
                            Object object = aVar.readObject();
                            j.d(object, "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
                            persistedEvents = (PersistedEvents) object;
                            try {
                                m mVar = m.f18844a;
                                j8.b.a(aVar, null);
                                try {
                                    contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                                } catch (Exception unused) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    j8.b.a(aVar, th);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        try {
                            contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                        } catch (Exception unused2) {
                        }
                        throw th5;
                    }
                } catch (FileNotFoundException unused3) {
                    persistedEvents5 = persistedEvents4;
                    fileStreamPath = contextM.getFileStreamPath("AppEventsLogger.persistedevents");
                    fileStreamPath.delete();
                    persistedEvents = persistedEvents5;
                } catch (IOException unused4) {
                    persistedEvents5 = persistedEvents3;
                    fileStreamPath = contextM.getFileStreamPath("AppEventsLogger.persistedevents");
                    fileStreamPath.delete();
                    persistedEvents = persistedEvents5;
                } catch (ClassNotFoundException unused5) {
                    persistedEvents5 = persistedEvents2;
                    fileStreamPath = contextM.getFileStreamPath("AppEventsLogger.persistedevents");
                    fileStreamPath.delete();
                    persistedEvents = persistedEvents5;
                }
            } catch (FileNotFoundException unused6) {
                fileStreamPath = contextM.getFileStreamPath("AppEventsLogger.persistedevents");
                fileStreamPath.delete();
                persistedEvents = persistedEvents5;
            } catch (IOException unused7) {
                fileStreamPath = contextM.getFileStreamPath("AppEventsLogger.persistedevents");
                fileStreamPath.delete();
                persistedEvents = persistedEvents5;
            } catch (ClassNotFoundException unused8) {
                fileStreamPath = contextM.getFileStreamPath("AppEventsLogger.persistedevents");
                fileStreamPath.delete();
                persistedEvents = persistedEvents5;
            }
        } catch (Exception unused9) {
        }
        if (persistedEvents == null) {
            persistedEvents = new PersistedEvents();
        }
        return persistedEvents;
    }

    public static final void b(PersistedEvents persistedEvents) {
        Context contextM = z.m();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(contextM.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream.writeObject(persistedEvents);
                m mVar = m.f18844a;
                j8.b.a(objectOutputStream, null);
            } catch (Throwable th) {
                try {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        j8.b.a(objectOutputStream, th);
                        throw th2;
                    }
                } catch (Exception unused) {
                }
            }
        } catch (IOException unused2) {
            contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
        }
    }
}
