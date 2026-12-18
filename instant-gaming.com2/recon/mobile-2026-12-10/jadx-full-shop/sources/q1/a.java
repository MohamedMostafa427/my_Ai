package q1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f16847f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static a f16848g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f16850b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f16851c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f16852d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f16853e;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class HandlerC0230a extends Handler {
        HandlerC0230a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f16855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f16856b;

        b(Intent intent, ArrayList arrayList) {
            this.f16855a = intent;
            this.f16856b = arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final IntentFilter f16857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f16858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f16859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f16860d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f16857a = intentFilter;
            this.f16858b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f16858b);
            sb.append(" filter=");
            sb.append(this.f16857a);
            if (this.f16860d) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    private a(Context context) {
        this.f16849a = context;
        this.f16853e = new HandlerC0230a(context.getMainLooper());
    }

    public static a b(Context context) {
        a aVar;
        synchronized (f16847f) {
            try {
                if (f16848g == null) {
                    f16848g = new a(context.getApplicationContext());
                }
                aVar = f16848g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f16850b) {
                try {
                    size = this.f16852d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f16852d.toArray(bVarArr);
                    this.f16852d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f16856b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = (c) bVar.f16856b.get(i11);
                    if (!cVar.f16860d) {
                        cVar.f16858b.onReceive(this.f16849a, bVar.f16855a);
                    }
                }
            }
        }
    }

    public void c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f16850b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.f16850b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f16850b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList arrayList2 = (ArrayList) this.f16851c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f16851c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(Intent intent) {
        int iMatch;
        synchronized (this.f16850b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f16849a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) this.f16851c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        c cVar = (c) arrayList.get(i10);
                        if (z10) {
                            Objects.toString(cVar.f16857a);
                        }
                        if (!cVar.f16859c && (iMatch = cVar.f16857a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z10) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f16859c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f16859c = false;
                        }
                        this.f16852d.add(new b(intent, arrayList2));
                        if (!this.f16853e.hasMessages(1)) {
                            this.f16853e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f16850b) {
            try {
                ArrayList arrayList = (ArrayList) this.f16850b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f16860d = true;
                    for (int i10 = 0; i10 < cVar.f16857a.countActions(); i10++) {
                        String action = cVar.f16857a.getAction(i10);
                        ArrayList arrayList2 = (ArrayList) this.f16851c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f16858b == broadcastReceiver) {
                                    cVar2.f16860d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f16851c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
