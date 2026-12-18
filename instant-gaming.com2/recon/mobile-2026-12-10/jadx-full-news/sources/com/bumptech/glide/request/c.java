package com.bumptech.glide.request;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c implements RequestCoordinator, l3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RequestCoordinator f7123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile l3.b f7125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile l3.b f7126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f7127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f7128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7129g;

    public c(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f7127e = requestState;
        this.f7128f = requestState;
        this.f7124b = obj;
        this.f7123a = requestCoordinator;
    }

    private boolean a() {
        RequestCoordinator requestCoordinator = this.f7123a;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f7123a;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f7123a;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, l3.b
    public boolean b() {
        boolean z10;
        synchronized (this.f7124b) {
            try {
                z10 = this.f7126d.b() || this.f7125c.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void c(l3.b bVar) {
        synchronized (this.f7124b) {
            try {
                if (bVar.equals(this.f7126d)) {
                    this.f7128f = RequestCoordinator.RequestState.SUCCESS;
                    return;
                }
                this.f7127e = RequestCoordinator.RequestState.SUCCESS;
                RequestCoordinator requestCoordinator = this.f7123a;
                if (requestCoordinator != null) {
                    requestCoordinator.c(this);
                }
                if (!this.f7128f.b()) {
                    this.f7126d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l3.b
    public void clear() {
        synchronized (this.f7124b) {
            this.f7129g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f7127e = requestState;
            this.f7128f = requestState;
            this.f7126d.clear();
            this.f7125c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(l3.b bVar) {
        boolean z10;
        synchronized (this.f7124b) {
            try {
                z10 = l() && bVar.equals(this.f7125c) && !b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean e(l3.b bVar) {
        boolean z10;
        synchronized (this.f7124b) {
            try {
                z10 = m() && (bVar.equals(this.f7125c) || this.f7127e != RequestCoordinator.RequestState.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(l3.b bVar) {
        boolean z10;
        synchronized (this.f7124b) {
            try {
                z10 = a() && bVar.equals(this.f7125c) && this.f7127e != RequestCoordinator.RequestState.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // l3.b
    public boolean g() {
        boolean z10;
        synchronized (this.f7124b) {
            z10 = this.f7127e == RequestCoordinator.RequestState.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f7124b) {
            try {
                RequestCoordinator requestCoordinator = this.f7123a;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // l3.b
    public void h() {
        synchronized (this.f7124b) {
            try {
                this.f7129g = true;
                try {
                    if (this.f7127e != RequestCoordinator.RequestState.SUCCESS) {
                        RequestCoordinator.RequestState requestState = this.f7128f;
                        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState != requestState2) {
                            this.f7128f = requestState2;
                            this.f7126d.h();
                        }
                    }
                    if (this.f7129g) {
                        RequestCoordinator.RequestState requestState3 = this.f7127e;
                        RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState3 != requestState4) {
                            this.f7127e = requestState4;
                            this.f7125c.h();
                        }
                    }
                    this.f7129g = false;
                } catch (Throwable th) {
                    this.f7129g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void i(l3.b bVar) {
        synchronized (this.f7124b) {
            try {
                if (!bVar.equals(this.f7125c)) {
                    this.f7128f = RequestCoordinator.RequestState.FAILED;
                    return;
                }
                this.f7127e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f7123a;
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
        synchronized (this.f7124b) {
            z10 = this.f7127e == RequestCoordinator.RequestState.RUNNING;
        }
        return z10;
    }

    @Override // l3.b
    public boolean j() {
        boolean z10;
        synchronized (this.f7124b) {
            z10 = this.f7127e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z10;
    }

    @Override // l3.b
    public boolean k(l3.b bVar) {
        if (bVar instanceof c) {
            c cVar = (c) bVar;
            if (this.f7125c != null ? this.f7125c.k(cVar.f7125c) : cVar.f7125c == null) {
                if (this.f7126d == null) {
                    if (cVar.f7126d == null) {
                        return true;
                    }
                } else if (this.f7126d.k(cVar.f7126d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void n(l3.b bVar, l3.b bVar2) {
        this.f7125c = bVar;
        this.f7126d = bVar2;
    }

    @Override // l3.b
    public void pause() {
        synchronized (this.f7124b) {
            try {
                if (!this.f7128f.b()) {
                    this.f7128f = RequestCoordinator.RequestState.PAUSED;
                    this.f7126d.pause();
                }
                if (!this.f7127e.b()) {
                    this.f7127e = RequestCoordinator.RequestState.PAUSED;
                    this.f7125c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
