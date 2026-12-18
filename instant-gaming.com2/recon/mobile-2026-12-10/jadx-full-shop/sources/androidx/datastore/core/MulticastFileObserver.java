package androidx.datastore.core;

import android.os.FileObserver;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.a1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class MulticastFileObserver extends FileObserver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f2986c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f2987d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f2988e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f2990b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final a1 d(File file, final m8.l lVar) {
            final String key = file.getCanonicalFile().getPath();
            synchronized (MulticastFileObserver.f2987d) {
                try {
                    Map mapC = MulticastFileObserver.f2986c.c();
                    kotlin.jvm.internal.j.e(key, "key");
                    Object multicastFileObserver = mapC.get(key);
                    if (multicastFileObserver == null) {
                        multicastFileObserver = new MulticastFileObserver(key, null);
                        mapC.put(key, multicastFileObserver);
                    }
                    MulticastFileObserver multicastFileObserver2 = (MulticastFileObserver) multicastFileObserver;
                    multicastFileObserver2.f2990b.add(lVar);
                    if (multicastFileObserver2.f2990b.size() == 1) {
                        multicastFileObserver2.startWatching();
                    }
                    z7.m mVar = z7.m.f18844a;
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
            kotlin.jvm.internal.j.f(observer, "$observer");
            synchronized (MulticastFileObserver.f2987d) {
                try {
                    Companion companion = MulticastFileObserver.f2986c;
                    MulticastFileObserver multicastFileObserver = (MulticastFileObserver) companion.c().get(str);
                    if (multicastFileObserver != null) {
                        multicastFileObserver.f2990b.remove(observer);
                        if (multicastFileObserver.f2990b.isEmpty()) {
                            companion.c().remove(str);
                            multicastFileObserver.stopWatching();
                        }
                    }
                    z7.m mVar = z7.m.f18844a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final Map c() {
            return MulticastFileObserver.f2988e;
        }

        public final kotlinx.coroutines.flow.b e(File file) {
            kotlin.jvm.internal.j.f(file, "file");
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
        Iterator it = this.f2990b.iterator();
        while (it.hasNext()) {
            ((m8.l) it.next()).invoke(str);
        }
    }

    private MulticastFileObserver(String str) {
        super(str, 128);
        this.f2989a = str;
        this.f2990b = new CopyOnWriteArrayList();
    }
}
