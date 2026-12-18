package androidx.datastore.core;

import android.os.FileObserver;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.a1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MulticastFileObserver extends FileObserver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f2991c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f2992d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f2993e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f2995b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final a1 d(File file, final m8.l lVar) {
            final String key = file.getCanonicalFile().getPath();
            synchronized (MulticastFileObserver.f2992d) {
                try {
                    Map mapC = MulticastFileObserver.f2991c.c();
                    kotlin.jvm.internal.k.e(key, "key");
                    Object multicastFileObserver = mapC.get(key);
                    if (multicastFileObserver == null) {
                        multicastFileObserver = new MulticastFileObserver(key, null);
                        mapC.put(key, multicastFileObserver);
                    }
                    MulticastFileObserver multicastFileObserver2 = (MulticastFileObserver) multicastFileObserver;
                    multicastFileObserver2.f2995b.add(lVar);
                    if (multicastFileObserver2.f2995b.size() == 1) {
                        multicastFileObserver2.startWatching();
                    }
                    z7.m mVar = z7.m.f18828a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new a1() { // from class: androidx.datastore.core.q
                @Override // kotlinx.coroutines.a1
                public final void d() {
                    MulticastFileObserver.Companion.f(key, lVar);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(String str, m8.l observer) {
            kotlin.jvm.internal.k.f(observer, "$observer");
            synchronized (MulticastFileObserver.f2992d) {
                try {
                    Companion companion = MulticastFileObserver.f2991c;
                    MulticastFileObserver multicastFileObserver = (MulticastFileObserver) companion.c().get(str);
                    if (multicastFileObserver != null) {
                        multicastFileObserver.f2995b.remove(observer);
                        if (multicastFileObserver.f2995b.isEmpty()) {
                            companion.c().remove(str);
                            multicastFileObserver.stopWatching();
                        }
                    }
                    z7.m mVar = z7.m.f18828a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final Map c() {
            return MulticastFileObserver.f2993e;
        }

        public final kotlinx.coroutines.flow.b e(File file) {
            kotlin.jvm.internal.k.f(file, "file");
            return kotlinx.coroutines.flow.d.f(new MulticastFileObserver$Companion$observe$1(file, null));
        }

        private Companion() {
        }
    }

    public /* synthetic */ MulticastFileObserver(String str, kotlin.jvm.internal.f fVar) {
        this(str);
    }

    @Override // android.os.FileObserver
    public void onEvent(int i10, String str) {
        Iterator it = this.f2995b.iterator();
        while (it.hasNext()) {
            ((m8.l) it.next()).invoke(str);
        }
    }

    private MulticastFileObserver(String str) {
        super(str, 128);
        this.f2994a = str;
        this.f2995b = new CopyOnWriteArrayList();
    }
}
