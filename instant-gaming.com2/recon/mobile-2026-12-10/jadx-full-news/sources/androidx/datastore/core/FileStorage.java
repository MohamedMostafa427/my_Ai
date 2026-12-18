package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class FileStorage implements w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2964d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f2965e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f2966f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f2967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f2968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m8.a f2969c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Set a() {
            return FileStorage.f2965e;
        }

        public final Object b() {
            return FileStorage.f2966f;
        }

        private a() {
        }
    }

    public FileStorage(t serializer, m8.l coordinatorProducer, m8.a produceFile) {
        kotlin.jvm.internal.k.f(serializer, "serializer");
        kotlin.jvm.internal.k.f(coordinatorProducer, "coordinatorProducer");
        kotlin.jvm.internal.k.f(produceFile, "produceFile");
        this.f2967a = serializer;
        this.f2968b = coordinatorProducer;
        this.f2969c = produceFile;
    }

    @Override // androidx.datastore.core.w
    public x a() throws IOException {
        final File file = ((File) this.f2969c.invoke()).getCanonicalFile();
        synchronized (f2966f) {
            String path = file.getAbsolutePath();
            Set set = f2965e;
            if (set.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            kotlin.jvm.internal.k.e(path, "path");
            set.add(path);
        }
        kotlin.jvm.internal.k.e(file, "file");
        return new FileStorageConnection(file, this.f2967a, (m) this.f2968b.invoke(file), new m8.a() { // from class: androidx.datastore.core.FileStorage$createConnection$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                FileStorage.a aVar = FileStorage.f2964d;
                Object objB = aVar.b();
                File file2 = file;
                synchronized (objB) {
                    aVar.a().remove(file2.getAbsolutePath());
                    z7.m mVar = z7.m.f18828a;
                }
            }

            @Override // m8.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return z7.m.f18828a;
            }
        });
    }

    public /* synthetic */ FileStorage(t tVar, m8.l lVar, m8.a aVar, int i10, kotlin.jvm.internal.f fVar) {
        this(tVar, (i10 & 2) != 0 ? new m8.l() { // from class: androidx.datastore.core.FileStorage.1
            @Override // m8.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final m invoke(File it) {
                kotlin.jvm.internal.k.f(it, "it");
                return o.a(it);
            }
        } : lVar, aVar);
    }
}
