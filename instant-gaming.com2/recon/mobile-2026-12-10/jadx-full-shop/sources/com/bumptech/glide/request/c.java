package com.bumptech.glide.request;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c implements RequestCoordinator, l3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RequestCoordinator f7136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile l3.b f7138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile l3.b f7139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f7140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f7141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7142g;

    public c(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f7140e = requestState;
        this.f7141f = requestState;
        this.f7137b = obj;
        this.f7136a = requestCoordinator;
    }

    private boolean a() {
        RequestCoordinator requestCoordinator = this.f7136a;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f7136a;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f7136a;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, l3.b
    public boolean b() {
        boolean z10;
        synchronized (this.f7137b) {
            try {
                z10 = this.f7139d.b() || this.f7138c.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void c(l3.b bVar) {
        synchronized (this.f7137b) {
            try {
                if (bVar.equals(this.f7139d)) {
                    this.f7141f = RequestCoordinator.RequestState.SUCCESS;
                    return;
                }
                this.f7140e = RequestCoordinator.RequestState.SUCCESS;
                RequestCoordinator requestCoordinator = this.f7136a;
                if (requestCoordinator != null) {
                    requestCoordinator.c(this);
                }
                if (!this.f7141f.b()) {
                    this.f7139d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l3.b
    public void clear() {
        synchronized (this.f7137b) {
            this.f7142g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f7140e = requestState;
            this.f7141f = requestState;
            this.f7139d.clear();
            this.f7138c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(l3.b bVar) {
        boolean z10;
        synchronized (this.f7137b) {
            try {
                z10 = l() && bVar.equals(this.f7138c) && !b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean e(l3.b bVar) {
        boolean z10;
        synchronized (this.f7137b) {
            try {
                z10 = m() && (bVar.equals(this.f7138c) || this.f7140e != RequestCoordinator.RequestState.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(l3.b bVar) {
        boolean z10;
        synchronized (this.f7137b) {
            try {
                z10 = a() && bVar.equals(this.f7138c) && this.f7140e != RequestCoordinator.RequestState.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // l3.b
    public boolean g() {
        boolean z10;
        synchronized (this.f7137b) {
            z10 = this.f7140e == RequestCoordinator.RequestState.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f7137b) {
            try {
                RequestCoordinator requestCoordinator = this.f7136a;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // l3.b
    public void h() {
        synchronized (this.f7137b) {
            try {
                this.f7142g = true;
                try {
                    if (this.f7140e != RequestCoordinator.RequestState.SUCCESS) {
                        RequestCoordinator.RequestState requestState = this.f7141f;
                        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState != requestState2) {
                            this.f7141f = requestState2;
                            this.f7139d.h();
                        }
                    }
                    if (this.f7142g) {
                        RequestCoordinator.RequestState requestState3 = this.f7140e;
                        RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState3 != requestState4) {
                            this.f7140e = requestState4;
                            this.f7138c.h();
                        }
                    }
                    this.f7142g = false;
                } catch (Throwable th) {
                    this.f7142g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void i(l3.b bVar) {
        synchronized (this.f7137b) {
            try {
                if (!bVar.equals(this.f7138c)) {
                    this.f7141f = RequestCoordinator.RequestState.FAILED;
                    return;
                }
                this.f7140e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f7136a;
                if (requestCoordinator != null) {
                    requestCoordinator.i(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l3.b
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f7137b) {
            z10 = this.f7140e == RequestCoordinator.RequestState.RUNNING;
        }
        return z10;
    }

    @Override // l3.b
    public boolean j() {
        boolean z10;
        synchronized (this.f7137b) {
            z10 = this.f7140e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z10;
    }

    @Override // l3.b
    public boolean k(l3.b bVar) {
        if (bVar instanceof c) {
            c cVar = (c) bVar;
            if (this.f7138c != null ? this.f7138c.k(cVar.f7138c) : cVar.f7138c == null) {
                if (this.f7139d == null) {
                    if (cVar.f7139d == null) {
                        return true;
                    }
                } else if (this.f7139d.k(cVar.f7139d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void n(l3.b bVar, l3.b bVar2) {
        this.f7138c = bVar;
        this.f7139d = bVar2;
    }

    @Override // l3.b
    public void pause() {
        synchronized (this.f7137b) {
            try {
                if (!this.f7141f.b()) {
                    this.f7141f = RequestCoordinator.RequestState.PAUSED;
                    this.f7139d.pause();
                }
                if (!this.f7140e.b()) {
                    this.f7140e = RequestCoordinator.RequestState.PAUSED;
                    this.f7138c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
