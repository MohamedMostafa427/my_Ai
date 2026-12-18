const __vite__mapDeps = (i, m = __vite__mapDeps, d = (m.f || (m.f = ["./BAc5PXer.js", "./j1fBrAyu.js", "./DdCdkcpR.js", "./Cl6kmAhr.js", "./DvLpOZga.js", "./CZdTPPXP.js", "./CKw_bC0z.js", "./R4RNFYJk.js", "./XZZDO9TS.js", "./DxyX-pfX.js", "./B6hEOYrF.js", "./D6RPYqob.js", "./GMSufYOc.js", "./DDw5iP-v.js", "./DT8zrtYL.js", "./BT_AvcGB.js", "./CVTvQrEV.js", "./BQCcTKJD.js", "./CytCVodW.js", "./error-404.BLrjNXsr.css", "./Bt4aPmit.js", "./error-500.DLkAwcfL.css"]))) => i.map(i => d[i]);
(function() {
    const t = document.createElement("link").relList;
    if (t && t.supports && t.supports("modulepreload")) return;
    for (const s of document.querySelectorAll('link[rel="modulepreload"]')) r(s);
    new MutationObserver(s => {
        for (const o of s)
            if (o.type === "childList")
                for (const i of o.addedNodes) i.tagName === "LINK" && i.rel === "modulepreload" && r(i)
    }).observe(document, {
        childList: !0,
        subtree: !0
    });

    function n(s) {
        const o = {};
        return s.integrity && (o.integrity = s.integrity), s.referrerPolicy && (o.referrerPolicy = s.referrerPolicy), s.crossOrigin === "use-credentials" ? o.credentials = "include" : s.crossOrigin === "anonymous" ? o.credentials = "omit" : o.credentials = "same-origin", o
    }

    function r(s) {
        if (s.ep) return;
        s.ep = !0;
        const o = n(s);
        fetch(s.href, o)
    }
})();

function Oi(e) {
    const t = Object.create(null);
    for (const n of e.split(",")) t[n] = 1;
    return n => n in t
}
const ve = {},
    Un = [],
    Mt = () => {},
    Sc = () => !1,
    Fr = e => e.charCodeAt(0) === 111 && e.charCodeAt(1) === 110 && (e.charCodeAt(2) > 122 || e.charCodeAt(2) < 97),
    Ii = e => e.startsWith("onUpdate:"),
    je = Object.assign,
    ki = (e, t) => {
        const n = e.indexOf(t);
        n > -1 && e.splice(n, 1)
    },
    Od = Object.prototype.hasOwnProperty,
    he = (e, t) => Od.call(e, t),
    Z = Array.isArray,
    jn = e => ir(e) === "[object Map]",
    Ds = e => ir(e) === "[object Set]",
    va = e => ir(e) === "[object Date]",
    Id = e => ir(e) === "[object RegExp]",
    te = e => typeof e == "function",
    Ce = e => typeof e == "string",
    Et = e => typeof e == "symbol",
    ge = e => e !== null && typeof e == "object",
    Fs = e => (ge(e) || te(e)) && te(e.then) && te(e.catch),
    Ac = Object.prototype.toString,
    ir = e => Ac.call(e),
    kd = e => ir(e).slice(8, -1),
    Pc = e => ir(e) === "[object Object]",
    $s = e => Ce(e) && e !== "NaN" && e[0] !== "-" && "" + parseInt(e, 10) === e,
    Vn = Oi(",key,ref,ref_for,ref_key,onVnodeBeforeMount,onVnodeMounted,onVnodeBeforeUpdate,onVnodeUpdated,onVnodeBeforeUnmount,onVnodeUnmounted"),
    Hs = e => {
        const t = Object.create(null);
        return (n => t[n] || (t[n] = e(n)))
    },
    Nd = /-\w/g,
    pt = Hs(e => e.replace(Nd, t => t.slice(1).toUpperCase())),
    xd = /\B([A-Z])/g,
    mn = Hs(e => e.replace(xd, "-$1").toLowerCase()),
    Us = Hs(e => e.charAt(0).toUpperCase() + e.slice(1)),
    fo = Hs(e => e ? `on${Us(e)}` : ""),
    cn = (e, t) => !Object.is(e, t),
    Bn = (e, ...t) => {
        for (let n = 0; n < e.length; n++) e[n](...t)
    },
    Oc = (e, t, n, r = !1) => {
        Object.defineProperty(e, t, {
            configurable: !0,
            enumerable: !1,
            writable: r,
            value: n
        })
    },
    Ni = e => {
        const t = parseFloat(e);
        return isNaN(t) ? e : t
    },
    Ic = e => {
        const t = Ce(e) ? Number(e) : NaN;
        return isNaN(t) ? e : t
    };
let ba;
const js = () => ba || (ba = typeof globalThis < "u" ? globalThis : typeof self < "u" ? self : typeof window < "u" ? window : typeof global < "u" ? global : {});

function Vs(e) {
    if (Z(e)) {
        const t = {};
        for (let n = 0; n < e.length; n++) {
            const r = e[n],
                s = Ce(r) ? $d(r) : Vs(r);
            if (s)
                for (const o in s) t[o] = s[o]
        }
        return t
    } else if (Ce(e) || ge(e)) return e
}
const Md = /;(?![^(]*\))/g,
    Dd = /:([^]+)/,
    Fd = /\/\*[^]*?\*\//g;

function $d(e) {
    const t = {};
    return e.replace(Fd, "").split(Md).forEach(n => {
        if (n) {
            const r = n.split(Dd);
            r.length > 1 && (t[r[0].trim()] = r[1].trim())
        }
    }), t
}

function Bs(e) {
    let t = "";
    if (Ce(e)) t = e;
    else if (Z(e))
        for (let n = 0; n < e.length; n++) {
            const r = Bs(e[n]);
            r && (t += r + " ")
        } else if (ge(e))
            for (const n in e) e[n] && (t += n + " ");
    return t.trim()
}

function Hd(e) {
    if (!e) return null;
    let {
        class: t,
        style: n
    } = e;
    return t && !Ce(t) && (e.class = Bs(t)), n && (e.style = Vs(n)), e
}
const Ud = "itemscope,allowfullscreen,formnovalidate,ismap,nomodule,novalidate,readonly",
    jd = Oi(Ud);

function kc(e) {
    return !!e || e === ""
}

function Vd(e, t) {
    if (e.length !== t.length) return !1;
    let n = !0;
    for (let r = 0; n && r < e.length; r++) n = Ws(e[r], t[r]);
    return n
}

function Ws(e, t) {
    if (e === t) return !0;
    let n = va(e),
        r = va(t);
    if (n || r) return n && r ? e.getTime() === t.getTime() : !1;
    if (n = Et(e), r = Et(t), n || r) return e === t;
    if (n = Z(e), r = Z(t), n || r) return n && r ? Vd(e, t) : !1;
    if (n = ge(e), r = ge(t), n || r) {
        if (!n || !r) return !1;
        const s = Object.keys(e).length,
            o = Object.keys(t).length;
        if (s !== o) return !1;
        for (const i in e) {
            const a = e.hasOwnProperty(i),
                l = t.hasOwnProperty(i);
            if (a && !l || !a && l || !Ws(e[i], t[i])) return !1
        }
    }
    return String(e) === String(t)
}

function Nc(e, t) {
    return e.findIndex(n => Ws(n, t))
}
const xc = e => !!(e && e.__v_isRef === !0),
    Bd = e => Ce(e) ? e : e == null ? "" : Z(e) || ge(e) && (e.toString === Ac || !te(e.toString)) ? xc(e) ? Bd(e.value) : JSON.stringify(e, Mc, 2) : String(e),
    Mc = (e, t) => xc(t) ? Mc(e, t.value) : jn(t) ? {
        [`Map(${t.size})`]: [...t.entries()].reduce((n, [r, s], o) => (n[po(r, o) + " =>"] = s, n), {})
    } : Ds(t) ? {
        [`Set(${t.size})`]: [...t.values()].map(n => po(n))
    } : Et(t) ? po(t) : ge(t) && !Z(t) && !Pc(t) ? String(t) : t,
    po = (e, t = "") => {
        var n;
        return Et(e) ? `Symbol(${(n=e.description)!=null?n:t})` : e
    };
let Ge;
class Dc {
    constructor(t = !1) {
        this.detached = t, this._active = !0, this._on = 0, this.effects = [], this.cleanups = [], this._isPaused = !1, this.parent = Ge, !t && Ge && (this.index = (Ge.scopes || (Ge.scopes = [])).push(this) - 1)
    }
    get active() {
        return this._active
    }
    pause() {
        if (this._active) {
            this._isPaused = !0;
            let t, n;
            if (this.scopes)
                for (t = 0, n = this.scopes.length; t < n; t++) this.scopes[t].pause();
            for (t = 0, n = this.effects.length; t < n; t++) this.effects[t].pause()
        }
    }
    resume() {
        if (this._active && this._isPaused) {
            this._isPaused = !1;
            let t, n;
            if (this.scopes)
                for (t = 0, n = this.scopes.length; t < n; t++) this.scopes[t].resume();
            for (t = 0, n = this.effects.length; t < n; t++) this.effects[t].resume()
        }
    }
    run(t) {
        if (this._active) {
            const n = Ge;
            try {
                return Ge = this, t()
            } finally {
                Ge = n
            }
        }
    }
    on() {
        ++this._on === 1 && (this.prevScope = Ge, Ge = this)
    }
    off() {
        this._on > 0 && --this._on === 0 && (Ge = this.prevScope, this.prevScope = void 0)
    }
    stop(t) {
        if (this._active) {
            this._active = !1;
            let n, r;
            for (n = 0, r = this.effects.length; n < r; n++) this.effects[n].stop();
            for (this.effects.length = 0, n = 0, r = this.cleanups.length; n < r; n++) this.cleanups[n]();
            if (this.cleanups.length = 0, this.scopes) {
                for (n = 0, r = this.scopes.length; n < r; n++) this.scopes[n].stop(!0);
                this.scopes.length = 0
            }
            if (!this.detached && this.parent && !t) {
                const s = this.parent.scopes.pop();
                s && s !== this && (this.parent.scopes[this.index] = s, s.index = this.index)
            }
            this.parent = void 0
        }
    }
}

function xi(e) {
    return new Dc(e)
}

function $r() {
    return Ge
}

function hs(e, t = !1) {
    Ge && Ge.cleanups.push(e)
}
let Ee;
const ho = new WeakSet;
class Fc {
    constructor(t) {
        this.fn = t, this.deps = void 0, this.depsTail = void 0, this.flags = 5, this.next = void 0, this.cleanup = void 0, this.scheduler = void 0, Ge && Ge.active && Ge.effects.push(this)
    }
    pause() {
        this.flags |= 64
    }
    resume() {
        this.flags & 64 && (this.flags &= -65, ho.has(this) && (ho.delete(this), this.trigger()))
    }
    notify() {
        this.flags & 2 && !(this.flags & 32) || this.flags & 8 || Hc(this)
    }
    run() {
        if (!(this.flags & 1)) return this.fn();
        this.flags |= 2, Ea(this), Uc(this);
        const t = Ee,
            n = vt;
        Ee = this, vt = !0;
        try {
            return this.fn()
        } finally {
            jc(this), Ee = t, vt = n, this.flags &= -3
        }
    }
    stop() {
        if (this.flags & 1) {
            for (let t = this.deps; t; t = t.nextDep) Fi(t);
            this.deps = this.depsTail = void 0, Ea(this), this.onStop && this.onStop(), this.flags &= -2
        }
    }
    trigger() {
        this.flags & 64 ? ho.add(this) : this.scheduler ? this.scheduler() : this.runIfDirty()
    }
    runIfDirty() {
        Ho(this) && this.run()
    }
    get dirty() {
        return Ho(this)
    }
}
let $c = 0,
    yr, vr;

function Hc(e, t = !1) {
    if (e.flags |= 8, t) {
        e.next = vr, vr = e;
        return
    }
    e.next = yr, yr = e
}

function Mi() {
    $c++
}

function Di() {
    if (--$c > 0) return;
    if (vr) {
        let t = vr;
        for (vr = void 0; t;) {
            const n = t.next;
            t.next = void 0, t.flags &= -9, t = n
        }
    }
    let e;
    for (; yr;) {
        let t = yr;
        for (yr = void 0; t;) {
            const n = t.next;
            if (t.next = void 0, t.flags &= -9, t.flags & 1) try {
                t.trigger()
            } catch (r) {
                e || (e = r)
            }
            t = n
        }
    }
    if (e) throw e
}

function Uc(e) {
    for (let t = e.deps; t; t = t.nextDep) t.version = -1, t.prevActiveLink = t.dep.activeLink, t.dep.activeLink = t
}

function jc(e) {
    let t, n = e.depsTail,
        r = n;
    for (; r;) {
        const s = r.prevDep;
        r.version === -1 ? (r === n && (n = s), Fi(r), Wd(r)) : t = r, r.dep.activeLink = r.prevActiveLink, r.prevActiveLink = void 0, r = s
    }
    e.deps = t, e.depsTail = n
}

function Ho(e) {
    for (let t = e.deps; t; t = t.nextDep)
        if (t.dep.version !== t.version || t.dep.computed && (Vc(t.dep.computed) || t.dep.version !== t.version)) return !0;
    return !!e._dirty
}

function Vc(e) {
    if (e.flags & 4 && !(e.flags & 16) || (e.flags &= -17, e.globalVersion === Lr) || (e.globalVersion = Lr, !e.isSSR && e.flags & 128 && (!e.deps && !e._dirty || !Ho(e)))) return;
    e.flags |= 2;
    const t = e.dep,
        n = Ee,
        r = vt;
    Ee = e, vt = !0;
    try {
        Uc(e);
        const s = e.fn(e._value);
        (t.version === 0 || cn(s, e._value)) && (e.flags |= 128, e._value = s, t.version++)
    } catch (s) {
        throw t.version++, s
    } finally {
        Ee = n, vt = r, jc(e), e.flags &= -3
    }
}

function Fi(e, t = !1) {
    const {
        dep: n,
        prevSub: r,
        nextSub: s
    } = e;
    if (r && (r.nextSub = s, e.prevSub = void 0), s && (s.prevSub = r, e.nextSub = void 0), n.subs === e && (n.subs = r, !r && n.computed)) {
        n.computed.flags &= -5;
        for (let o = n.computed.deps; o; o = o.nextDep) Fi(o, !0)
    }!t && !--n.sc && n.map && n.map.delete(n.key)
}

function Wd(e) {
    const {
        prevDep: t,
        nextDep: n
    } = e;
    t && (t.nextDep = n, e.prevDep = void 0), n && (n.prevDep = t, e.nextDep = void 0)
}
let vt = !0;
const Bc = [];

function Jt() {
    Bc.push(vt), vt = !1
}

function Qt() {
    const e = Bc.pop();
    vt = e === void 0 ? !0 : e
}

function Ea(e) {
    const {
        cleanup: t
    } = e;
    if (e.cleanup = void 0, t) {
        const n = Ee;
        Ee = void 0;
        try {
            t()
        } finally {
            Ee = n
        }
    }
}
let Lr = 0;
class Kd {
    constructor(t, n) {
        this.sub = t, this.dep = n, this.version = n.version, this.nextDep = this.prevDep = this.nextSub = this.prevSub = this.prevActiveLink = void 0
    }
}
class Ks {
    constructor(t) {
        this.computed = t, this.version = 0, this.activeLink = void 0, this.subs = void 0, this.map = void 0, this.key = void 0, this.sc = 0, this.__v_skip = !0
    }
    track(t) {
        if (!Ee || !vt || Ee === this.computed) return;
        let n = this.activeLink;
        if (n === void 0 || n.sub !== Ee) n = this.activeLink = new Kd(Ee, this), Ee.deps ? (n.prevDep = Ee.depsTail, Ee.depsTail.nextDep = n, Ee.depsTail = n) : Ee.deps = Ee.depsTail = n, Wc(n);
        else if (n.version === -1 && (n.version = this.version, n.nextDep)) {
            const r = n.nextDep;
            r.prevDep = n.prevDep, n.prevDep && (n.prevDep.nextDep = r), n.prevDep = Ee.depsTail, n.nextDep = void 0, Ee.depsTail.nextDep = n, Ee.depsTail = n, Ee.deps === n && (Ee.deps = r)
        }
        return n
    }
    trigger(t) {
        this.version++, Lr++, this.notify(t)
    }
    notify(t) {
        Mi();
        try {
            for (let n = this.subs; n; n = n.prevSub) n.sub.notify() && n.sub.dep.notify()
        } finally {
            Di()
        }
    }
}

function Wc(e) {
    if (e.dep.sc++, e.sub.flags & 4) {
        const t = e.dep.computed;
        if (t && !e.dep.subs) {
            t.flags |= 20;
            for (let r = t.deps; r; r = r.nextDep) Wc(r)
        }
        const n = e.dep.subs;
        n !== e && (e.prevSub = n, n && (n.nextSub = e)), e.dep.subs = e
    }
}
const ms = new WeakMap,
    Sn = Symbol(""),
    Uo = Symbol(""),
    Sr = Symbol("");

function qe(e, t, n) {
    if (vt && Ee) {
        let r = ms.get(e);
        r || ms.set(e, r = new Map);
        let s = r.get(n);
        s || (r.set(n, s = new Ks), s.map = r, s.key = n), s.track()
    }
}

function Wt(e, t, n, r, s, o) {
    const i = ms.get(e);
    if (!i) {
        Lr++;
        return
    }
    const a = l => {
        l && l.trigger()
    };
    if (Mi(), t === "clear") i.forEach(a);
    else {
        const l = Z(e),
            u = l && $s(n);
        if (l && n === "length") {
            const c = Number(r);
            i.forEach((f, d) => {
                (d === "length" || d === Sr || !Et(d) && d >= c) && a(f)
            })
        } else switch ((n !== void 0 || i.has(void 0)) && a(i.get(n)), u && a(i.get(Sr)), t) {
            case "add":
                l ? u && a(i.get("length")) : (a(i.get(Sn)), jn(e) && a(i.get(Uo)));
                break;
            case "delete":
                l || (a(i.get(Sn)), jn(e) && a(i.get(Uo)));
                break;
            case "set":
                jn(e) && a(i.get(Sn));
                break
        }
    }
    Di()
}

function Gd(e, t) {
    const n = ms.get(e);
    return n && n.get(t)
}

function xn(e) {
    const t = ue(e);
    return t === e ? t : (qe(t, "iterate", Sr), ot(e) ? t : t.map(wt))
}

function Gs(e) {
    return qe(e = ue(e), "iterate", Sr), e
}

function rn(e, t) {
    return Ft(e) ? un(e) ? zn(wt(t)) : zn(t) : wt(t)
}
const qd = {
    __proto__: null,
    [Symbol.iterator]() {
        return mo(this, Symbol.iterator, e => rn(this, e))
    },
    concat(...e) {
        return xn(this).concat(...e.map(t => Z(t) ? xn(t) : t))
    },
    entries() {
        return mo(this, "entries", e => (e[1] = rn(this, e[1]), e))
    },
    every(e, t) {
        return $t(this, "every", e, t, void 0, arguments)
    },
    filter(e, t) {
        return $t(this, "filter", e, t, n => n.map(r => rn(this, r)), arguments)
    },
    find(e, t) {
        return $t(this, "find", e, t, n => rn(this, n), arguments)
    },
    findIndex(e, t) {
        return $t(this, "findIndex", e, t, void 0, arguments)
    },
    findLast(e, t) {
        return $t(this, "findLast", e, t, n => rn(this, n), arguments)
    },
    findLastIndex(e, t) {
        return $t(this, "findLastIndex", e, t, void 0, arguments)
    },
    forEach(e, t) {
        return $t(this, "forEach", e, t, void 0, arguments)
    },
    includes(...e) {
        return go(this, "includes", e)
    },
    indexOf(...e) {
        return go(this, "indexOf", e)
    },
    join(e) {
        return xn(this).join(e)
    },
    lastIndexOf(...e) {
        return go(this, "lastIndexOf", e)
    },
    map(e, t) {
        return $t(this, "map", e, t, void 0, arguments)
    },
    pop() {
        return ur(this, "pop")
    },
    push(...e) {
        return ur(this, "push", e)
    },
    reduce(e, ...t) {
        return wa(this, "reduce", e, t)
    },
    reduceRight(e, ...t) {
        return wa(this, "reduceRight", e, t)
    },
    shift() {
        return ur(this, "shift")
    },
    some(e, t) {
        return $t(this, "some", e, t, void 0, arguments)
    },
    splice(...e) {
        return ur(this, "splice", e)
    },
    toReversed() {
        return xn(this).toReversed()
    },
    toSorted(e) {
        return xn(this).toSorted(e)
    },
    toSpliced(...e) {
        return xn(this).toSpliced(...e)
    },
    unshift(...e) {
        return ur(this, "unshift", e)
    },
    values() {
        return mo(this, "values", e => rn(this, e))
    }
};

function mo(e, t, n) {
    const r = Gs(e),
        s = r[t]();
    return r !== e && !ot(e) && (s._next = s.next, s.next = () => {
        const o = s._next();
        return o.done || (o.value = n(o.value)), o
    }), s
}
const Yd = Array.prototype;

function $t(e, t, n, r, s, o) {
    const i = Gs(e),
        a = i !== e && !ot(e),
        l = i[t];
    if (l !== Yd[t]) {
        const f = l.apply(e, o);
        return a ? wt(f) : f
    }
    let u = n;
    i !== e && (a ? u = function(f, d) {
        return n.call(this, rn(e, f), d, e)
    } : n.length > 2 && (u = function(f, d) {
        return n.call(this, f, d, e)
    }));
    const c = l.call(i, u, r);
    return a && s ? s(c) : c
}

function wa(e, t, n, r) {
    const s = Gs(e);
    let o = n;
    return s !== e && (ot(e) ? n.length > 3 && (o = function(i, a, l) {
        return n.call(this, i, a, l, e)
    }) : o = function(i, a, l) {
        return n.call(this, i, rn(e, a), l, e)
    }), s[t](o, ...r)
}

function go(e, t, n) {
    const r = ue(e);
    qe(r, "iterate", Sr);
    const s = r[t](...n);
    return (s === -1 || s === !1) && qs(n[0]) ? (n[0] = ue(n[0]), r[t](...n)) : s
}

function ur(e, t, n = []) {
    Jt(), Mi();
    const r = ue(e)[t].apply(e, n);
    return Di(), Qt(), r
}
const Xd = Oi("__proto__,__v_isRef,__isVue"),
    Kc = new Set(Object.getOwnPropertyNames(Symbol).filter(e => e !== "arguments" && e !== "caller").map(e => Symbol[e]).filter(Et));

function zd(e) {
    Et(e) || (e = String(e));
    const t = ue(this);
    return qe(t, "has", e), t.hasOwnProperty(e)
}
class Gc {
    constructor(t = !1, n = !1) {
        this._isReadonly = t, this._isShallow = n
    }
    get(t, n, r) {
        if (n === "__v_skip") return t.__v_skip;
        const s = this._isReadonly,
            o = this._isShallow;
        if (n === "__v_isReactive") return !s;
        if (n === "__v_isReadonly") return s;
        if (n === "__v_isShallow") return o;
        if (n === "__v_raw") return r === (s ? o ? ip : zc : o ? Xc : Yc).get(t) || Object.getPrototypeOf(t) === Object.getPrototypeOf(r) ? t : void 0;
        const i = Z(t);
        if (!s) {
            let l;
            if (i && (l = qd[n])) return l;
            if (n === "hasOwnProperty") return zd
        }
        const a = Reflect.get(t, n, Se(t) ? t : r);
        if ((Et(n) ? Kc.has(n) : Xd(n)) || (s || qe(t, "get", n), o)) return a;
        if (Se(a)) {
            const l = i && $s(n) ? a : a.value;
            return s && ge(l) ? Vo(l) : l
        }
        return ge(a) ? s ? Vo(a) : ar(a) : a
    }
}
class qc extends Gc {
    constructor(t = !1) {
        super(!1, t)
    }
    set(t, n, r, s) {
        let o = t[n];
        const i = Z(t) && $s(n);
        if (!this._isShallow) {
            const u = Ft(o);
            if (!ot(r) && !Ft(r) && (o = ue(o), r = ue(r)), !i && Se(o) && !Se(r)) return u || (o.value = r), !0
        }
        const a = i ? Number(n) < t.length : he(t, n),
            l = Reflect.set(t, n, r, Se(t) ? t : s);
        return t === ue(s) && (a ? cn(r, o) && Wt(t, "set", n, r) : Wt(t, "add", n, r)), l
    }
    deleteProperty(t, n) {
        const r = he(t, n);
        t[n];
        const s = Reflect.deleteProperty(t, n);
        return s && r && Wt(t, "delete", n, void 0), s
    }
    has(t, n) {
        const r = Reflect.has(t, n);
        return (!Et(n) || !Kc.has(n)) && qe(t, "has", n), r
    }
    ownKeys(t) {
        return qe(t, "iterate", Z(t) ? "length" : Sn), Reflect.ownKeys(t)
    }
}
class Jd extends Gc {
    constructor(t = !1) {
        super(!0, t)
    }
    set(t, n) {
        return !0
    }
    deleteProperty(t, n) {
        return !0
    }
}
const Qd = new qc,
    Zd = new Jd,
    ep = new qc(!0);
const jo = e => e,
    qr = e => Reflect.getPrototypeOf(e);

function tp(e, t, n) {
    return function(...r) {
        const s = this.__v_raw,
            o = ue(s),
            i = jn(o),
            a = e === "entries" || e === Symbol.iterator && i,
            l = e === "keys" && i,
            u = s[e](...r),
            c = n ? jo : t ? zn : wt;
        return !t && qe(o, "iterate", l ? Uo : Sn), {
            next() {
                const {
                    value: f,
                    done: d
                } = u.next();
                return d ? {
                    value: f,
                    done: d
                } : {
                    value: a ? [c(f[0]), c(f[1])] : c(f),
                    done: d
                }
            },
            [Symbol.iterator]() {
                return this
            }
        }
    }
}

function Yr(e) {
    return function(...t) {
        return e === "delete" ? !1 : e === "clear" ? void 0 : this
    }
}

function np(e, t) {
    const n = {
        get(s) {
            const o = this.__v_raw,
                i = ue(o),
                a = ue(s);
            e || (cn(s, a) && qe(i, "get", s), qe(i, "get", a));
            const {
                has: l
            } = qr(i), u = t ? jo : e ? zn : wt;
            if (l.call(i, s)) return u(o.get(s));
            if (l.call(i, a)) return u(o.get(a));
            o !== i && o.get(s)
        },
        get size() {
            const s = this.__v_raw;
            return !e && qe(ue(s), "iterate", Sn), s.size
        },
        has(s) {
            const o = this.__v_raw,
                i = ue(o),
                a = ue(s);
            return e || (cn(s, a) && qe(i, "has", s), qe(i, "has", a)), s === a ? o.has(s) : o.has(s) || o.has(a)
        },
        forEach(s, o) {
            const i = this,
                a = i.__v_raw,
                l = ue(a),
                u = t ? jo : e ? zn : wt;
            return !e && qe(l, "iterate", Sn), a.forEach((c, f) => s.call(o, u(c), u(f), i))
        }
    };
    return je(n, e ? {
        add: Yr("add"),
        set: Yr("set"),
        delete: Yr("delete"),
        clear: Yr("clear")
    } : {
        add(s) {
            !t && !ot(s) && !Ft(s) && (s = ue(s));
            const o = ue(this);
            return qr(o).has.call(o, s) || (o.add(s), Wt(o, "add", s, s)), this
        },
        set(s, o) {
            !t && !ot(o) && !Ft(o) && (o = ue(o));
            const i = ue(this),
                {
                    has: a,
                    get: l
                } = qr(i);
            let u = a.call(i, s);
            u || (s = ue(s), u = a.call(i, s));
            const c = l.call(i, s);
            return i.set(s, o), u ? cn(o, c) && Wt(i, "set", s, o) : Wt(i, "add", s, o), this
        },
        delete(s) {
            const o = ue(this),
                {
                    has: i,
                    get: a
                } = qr(o);
            let l = i.call(o, s);
            l || (s = ue(s), l = i.call(o, s)), a && a.call(o, s);
            const u = o.delete(s);
            return l && Wt(o, "delete", s, void 0), u
        },
        clear() {
            const s = ue(this),
                o = s.size !== 0,
                i = s.clear();
            return o && Wt(s, "clear", void 0, void 0), i
        }
    }), ["keys", "values", "entries", Symbol.iterator].forEach(s => {
        n[s] = tp(s, e, t)
    }), n
}

function $i(e, t) {
    const n = np(e, t);
    return (r, s, o) => s === "__v_isReactive" ? !e : s === "__v_isReadonly" ? e : s === "__v_raw" ? r : Reflect.get(he(n, s) && s in r ? n : r, s, o)
}
const rp = {
        get: $i(!1, !1)
    },
    sp = {
        get: $i(!1, !0)
    },
    op = {
        get: $i(!0, !1)
    };
const Yc = new WeakMap,
    Xc = new WeakMap,
    zc = new WeakMap,
    ip = new WeakMap;

function ap(e) {
    switch (e) {
        case "Object":
        case "Array":
            return 1;
        case "Map":
        case "Set":
        case "WeakMap":
        case "WeakSet":
            return 2;
        default:
            return 0
    }
}

function lp(e) {
    return e.__v_skip || !Object.isExtensible(e) ? 0 : ap(kd(e))
}

function ar(e) {
    return Ft(e) ? e : Hi(e, !1, Qd, rp, Yc)
}

function Gt(e) {
    return Hi(e, !1, ep, sp, Xc)
}

function Vo(e) {
    return Hi(e, !0, Zd, op, zc)
}

function Hi(e, t, n, r, s) {
    if (!ge(e) || e.__v_raw && !(t && e.__v_isReactive)) return e;
    const o = lp(e);
    if (o === 0) return e;
    const i = s.get(e);
    if (i) return i;
    const a = new Proxy(e, o === 2 ? r : n);
    return s.set(e, a), a
}

function un(e) {
    return Ft(e) ? un(e.__v_raw) : !!(e && e.__v_isReactive)
}

function Ft(e) {
    return !!(e && e.__v_isReadonly)
}

function ot(e) {
    return !!(e && e.__v_isShallow)
}

function qs(e) {
    return e ? !!e.__v_raw : !1
}

function ue(e) {
    const t = e && e.__v_raw;
    return t ? ue(t) : e
}

function cp(e) {
    return !he(e, "__v_skip") && Object.isExtensible(e) && Oc(e, "__v_skip", !0), e
}
const wt = e => ge(e) ? ar(e) : e,
    zn = e => ge(e) ? Vo(e) : e;

function Se(e) {
    return e ? e.__v_isRef === !0 : !1
}

function bt(e) {
    return Jc(e, !1)
}

function hn(e) {
    return Jc(e, !0)
}

function Jc(e, t) {
    return Se(e) ? e : new up(e, t)
}
class up {
    constructor(t, n) {
        this.dep = new Ks, this.__v_isRef = !0, this.__v_isShallow = !1, this._rawValue = n ? t : ue(t), this._value = n ? t : wt(t), this.__v_isShallow = n
    }
    get value() {
        return this.dep.track(), this._value
    }
    set value(t) {
        const n = this._rawValue,
            r = this.__v_isShallow || ot(t) || Ft(t);
        t = r ? t : ue(t), cn(t, n) && (this._rawValue = t, this._value = r ? t : wt(t), this.dep.trigger())
    }
}

function ye(e) {
    return Se(e) ? e.value : e
}

function fp(e) {
    return te(e) ? e() : ye(e)
}
const dp = {
    get: (e, t, n) => t === "__v_raw" ? e : ye(Reflect.get(e, t, n)),
    set: (e, t, n, r) => {
        const s = e[t];
        return Se(s) && !Se(n) ? (s.value = n, !0) : Reflect.set(e, t, n, r)
    }
};

function Qc(e) {
    return un(e) ? e : new Proxy(e, dp)
}
class pp {
    constructor(t) {
        this.__v_isRef = !0, this._value = void 0;
        const n = this.dep = new Ks,
            {
                get: r,
                set: s
            } = t(n.track.bind(n), n.trigger.bind(n));
        this._get = r, this._set = s
    }
    get value() {
        return this._value = this._get()
    }
    set value(t) {
        this._set(t)
    }
}

function hp(e) {
    return new pp(e)
}

function Uw(e) {
    const t = Z(e) ? new Array(e.length) : {};
    for (const n in e) t[n] = eu(e, n);
    return t
}
class mp {
    constructor(t, n, r) {
        this._object = t, this._key = n, this._defaultValue = r, this.__v_isRef = !0, this._value = void 0, this._raw = ue(t);
        let s = !0,
            o = t;
        if (!Z(t) || !$s(String(n)))
            do s = !qs(o) || ot(o); while (s && (o = o.__v_raw));
        this._shallow = s
    }
    get value() {
        let t = this._object[this._key];
        return this._shallow && (t = ye(t)), this._value = t === void 0 ? this._defaultValue : t
    }
    set value(t) {
        if (this._shallow && Se(this._raw[this._key])) {
            const n = this._object[this._key];
            if (Se(n)) {
                n.value = t;
                return
            }
        }
        this._object[this._key] = t
    }
    get dep() {
        return Gd(this._raw, this._key)
    }
}
class gp {
    constructor(t) {
        this._getter = t, this.__v_isRef = !0, this.__v_isReadonly = !0, this._value = void 0
    }
    get value() {
        return this._value = this._getter()
    }
}

function Zc(e, t, n) {
    return Se(e) ? e : te(e) ? new gp(e) : ge(e) && arguments.length > 1 ? eu(e, t, n) : bt(e)
}

function eu(e, t, n) {
    return new mp(e, t, n)
}
class _p {
    constructor(t, n, r) {
        this.fn = t, this.setter = n, this._value = void 0, this.dep = new Ks(this), this.__v_isRef = !0, this.deps = void 0, this.depsTail = void 0, this.flags = 16, this.globalVersion = Lr - 1, this.next = void 0, this.effect = this, this.__v_isReadonly = !n, this.isSSR = r
    }
    notify() {
        if (this.flags |= 16, !(this.flags & 8) && Ee !== this) return Hc(this, !0), !0
    }
    get value() {
        const t = this.dep.track();
        return Vc(this), t && (t.version = this.dep.version), this._value
    }
    set value(t) {
        this.setter && this.setter(t)
    }
}

function yp(e, t, n = !1) {
    let r, s;
    return te(e) ? r = e : (r = e.get, s = e.set), new _p(r, s, n)
}
const Xr = {},
    gs = new WeakMap;
let Cn;

function vp(e, t = !1, n = Cn) {
    if (n) {
        let r = gs.get(n);
        r || gs.set(n, r = []), r.push(e)
    }
}

function bp(e, t, n = ve) {
    const {
        immediate: r,
        deep: s,
        once: o,
        scheduler: i,
        augmentJob: a,
        call: l
    } = n, u = g => s ? g : ot(g) || s === !1 || s === 0 ? Kt(g, 1) : Kt(g);
    let c, f, d, p, E = !1,
        _ = !1;
    if (Se(e) ? (f = () => e.value, E = ot(e)) : un(e) ? (f = () => u(e), E = !0) : Z(e) ? (_ = !0, E = e.some(g => un(g) || ot(g)), f = () => e.map(g => {
            if (Se(g)) return g.value;
            if (un(g)) return u(g);
            if (te(g)) return l ? l(g, 2) : g()
        })) : te(e) ? t ? f = l ? () => l(e, 2) : e : f = () => {
            if (d) {
                Jt();
                try {
                    d()
                } finally {
                    Qt()
                }
            }
            const g = Cn;
            Cn = c;
            try {
                return l ? l(e, 3, [p]) : e(p)
            } finally {
                Cn = g
            }
        } : f = Mt, t && s) {
        const g = f,
            T = s === !0 ? 1 / 0 : s;
        f = () => Kt(g(), T)
    }
    const C = $r(),
        y = () => {
            c.stop(), C && C.active && ki(C.effects, c)
        };
    if (o && t) {
        const g = t;
        t = (...T) => {
            g(...T), y()
        }
    }
    let b = _ ? new Array(e.length).fill(Xr) : Xr;
    const h = g => {
        if (!(!(c.flags & 1) || !c.dirty && !g))
            if (t) {
                const T = c.run();
                if (s || E || (_ ? T.some((A, P) => cn(A, b[P])) : cn(T, b))) {
                    d && d();
                    const A = Cn;
                    Cn = c;
                    try {
                        const P = [T, b === Xr ? void 0 : _ && b[0] === Xr ? [] : b, p];
                        b = T, l ? l(t, 3, P) : t(...P)
                    } finally {
                        Cn = A
                    }
                }
            } else c.run()
    };
    return a && a(h), c = new Fc(f), c.scheduler = i ? () => i(h, !1) : h, p = g => vp(g, !1, c), d = c.onStop = () => {
        const g = gs.get(c);
        if (g) {
            if (l) l(g, 4);
            else
                for (const T of g) T();
            gs.delete(c)
        }
    }, t ? r ? h(!0) : b = c.run() : i ? i(h.bind(null, !0), !0) : c.run(), y.pause = c.pause.bind(c), y.resume = c.resume.bind(c), y.stop = y, y
}

function Kt(e, t = 1 / 0, n) {
    if (t <= 0 || !ge(e) || e.__v_skip || (n = n || new Map, (n.get(e) || 0) >= t)) return e;
    if (n.set(e, t), t--, Se(e)) Kt(e.value, t, n);
    else if (Z(e))
        for (let r = 0; r < e.length; r++) Kt(e[r], t, n);
    else if (Ds(e) || jn(e)) e.forEach(r => {
        Kt(r, t, n)
    });
    else if (Pc(e)) {
        for (const r in e) Kt(e[r], t, n);
        for (const r of Object.getOwnPropertySymbols(e)) Object.prototype.propertyIsEnumerable.call(e, r) && Kt(e[r], t, n)
    }
    return e
}

function Hr(e, t, n, r) {
    try {
        return r ? e(...r) : e()
    } catch (s) {
        lr(s, t, n)
    }
}

function Ct(e, t, n, r) {
    if (te(e)) {
        const s = Hr(e, t, n, r);
        return s && Fs(s) && s.catch(o => {
            lr(o, t, n)
        }), s
    }
    if (Z(e)) {
        const s = [];
        for (let o = 0; o < e.length; o++) s.push(Ct(e[o], t, n, r));
        return s
    }
}

function lr(e, t, n, r = !0) {
    const s = t ? t.vnode : null,
        {
            errorHandler: o,
            throwUnhandledErrorInProduction: i
        } = t && t.appContext.config || ve;
    if (t) {
        let a = t.parent;
        const l = t.proxy,
            u = `https://vuejs.org/error-reference/#runtime-${n}`;
        for (; a;) {
            const c = a.ec;
            if (c) {
                for (let f = 0; f < c.length; f++)
                    if (c[f](e, l, u) === !1) return
            }
            a = a.parent
        }
        if (o) {
            Jt(), Hr(o, null, 10, [e, l, u]), Qt();
            return
        }
    }
    Ep(e, n, s, r, i)
}

function Ep(e, t, n, r = !0, s = !1) {
    if (s) throw e;
    console.error(e)
}
const Je = [];
let kt = -1;
const Wn = [];
let sn = null,
    Dn = 0;
const tu = Promise.resolve();
let _s = null;

function On(e) {
    const t = _s || tu;
    return e ? t.then(this ? e.bind(this) : e) : t
}

function wp(e) {
    let t = kt + 1,
        n = Je.length;
    for (; t < n;) {
        const r = t + n >>> 1,
            s = Je[r],
            o = Ar(s);
        o < e || o === e && s.flags & 2 ? t = r + 1 : n = r
    }
    return t
}

function Ui(e) {
    if (!(e.flags & 1)) {
        const t = Ar(e),
            n = Je[Je.length - 1];
        !n || !(e.flags & 2) && t >= Ar(n) ? Je.push(e) : Je.splice(wp(t), 0, e), e.flags |= 1, nu()
    }
}

function nu() {
    _s || (_s = tu.then(ru))
}

function Bo(e) {
    Z(e) ? Wn.push(...e) : sn && e.id === -1 ? sn.splice(Dn + 1, 0, e) : e.flags & 1 || (Wn.push(e), e.flags |= 1), nu()
}

function Ca(e, t, n = kt + 1) {
    for (; n < Je.length; n++) {
        const r = Je[n];
        if (r && r.flags & 2) {
            if (e && r.id !== e.uid) continue;
            Je.splice(n, 1), n--, r.flags & 4 && (r.flags &= -2), r(), r.flags & 4 || (r.flags &= -2)
        }
    }
}

function ys(e) {
    if (Wn.length) {
        const t = [...new Set(Wn)].sort((n, r) => Ar(n) - Ar(r));
        if (Wn.length = 0, sn) {
            sn.push(...t);
            return
        }
        for (sn = t, Dn = 0; Dn < sn.length; Dn++) {
            const n = sn[Dn];
            n.flags & 4 && (n.flags &= -2), n.flags & 8 || n(), n.flags &= -2
        }
        sn = null, Dn = 0
    }
}
const Ar = e => e.id == null ? e.flags & 2 ? -1 : 1 / 0 : e.id;

function ru(e) {
    try {
        for (kt = 0; kt < Je.length; kt++) {
            const t = Je[kt];
            t && !(t.flags & 8) && (t.flags & 4 && (t.flags &= -2), Hr(t, t.i, t.i ? 15 : 14), t.flags & 4 || (t.flags &= -2))
        }
    } finally {
        for (; kt < Je.length; kt++) {
            const t = Je[kt];
            t && (t.flags &= -2)
        }
        kt = -1, Je.length = 0, ys(), _s = null, (Je.length || Wn.length) && ru()
    }
}
let Be = null,
    su = null;

function vs(e) {
    const t = Be;
    return Be = e, su = e && e.type.__scopeId || null, t
}

function ji(e, t = Be, n) {
    if (!t || e._n) return e;
    const r = (...s) => {
        r._d && Rs(-1);
        const o = vs(t);
        let i;
        try {
            i = e(...s)
        } finally {
            vs(o), r._d && Rs(1)
        }
        return i
    };
    return r._n = !0, r._c = !0, r._d = !0, r
}

function jw(e, t) {
    if (Be === null) return e;
    const n = Zs(Be),
        r = e.dirs || (e.dirs = []);
    for (let s = 0; s < t.length; s++) {
        let [o, i, a, l = ve] = t[s];
        o && (te(o) && (o = {
            mounted: o,
            updated: o
        }), o.deep && Kt(i), r.push({
            dir: o,
            instance: n,
            value: i,
            oldValue: void 0,
            arg: a,
            modifiers: l
        }))
    }
    return e
}

function Nt(e, t, n, r) {
    const s = e.dirs,
        o = t && t.dirs;
    for (let i = 0; i < s.length; i++) {
        const a = s[i];
        o && (a.oldValue = o[i].value);
        let l = a.dir[r];
        l && (Jt(), Ct(l, n, 8, [e.el, a, e, t]), Qt())
    }
}

function fn(e, t) {
    if (Ve) {
        let n = Ve.provides;
        const r = Ve.parent && Ve.parent.provides;
        r === n && (n = Ve.provides = Object.create(r)), n[e] = t
    }
}

function $e(e, t, n = !1) {
    const r = en();
    if (r || An) {
        let s = An ? An._context.provides : r ? r.parent == null || r.ce ? r.vnode.appContext && r.vnode.appContext.provides : r.parent.provides : void 0;
        if (s && e in s) return s[e];
        if (arguments.length > 1) return n && te(t) ? t.call(r && r.proxy) : t
    }
}

function Ys() {
    return !!(en() || An)
}
const Cp = Symbol.for("v-scx"),
    Rp = () => $e(Cp);

function Tp(e, t) {
    return Vi(e, null, t)
}

function ft(e, t, n) {
    return Vi(e, t, n)
}

function Vi(e, t, n = ve) {
    const {
        immediate: r,
        deep: s,
        flush: o,
        once: i
    } = n, a = je({}, n), l = t && r || !t && o !== "post";
    let u;
    if (er) {
        if (o === "sync") {
            const p = Rp();
            u = p.__watcherHandles || (p.__watcherHandles = [])
        } else if (!l) {
            const p = () => {};
            return p.stop = Mt, p.resume = Mt, p.pause = Mt, p
        }
    }
    const c = Ve;
    a.call = (p, E, _) => Ct(p, c, E, _);
    let f = !1;
    o === "post" ? a.scheduler = p => {
        Ne(p, c && c.suspense)
    } : o !== "sync" && (f = !0, a.scheduler = (p, E) => {
        E ? p() : Ui(p)
    }), a.augmentJob = p => {
        t && (p.flags |= 4), f && (p.flags |= 2, c && (p.id = c.uid, p.i = c))
    };
    const d = bp(e, t, a);
    return er && (u ? u.push(d) : l && d()), d
}

function Lp(e, t, n) {
    const r = this.proxy,
        s = Ce(e) ? e.includes(".") ? ou(r, e) : () => r[e] : e.bind(r, r);
    let o;
    te(t) ? o = t : (o = t.handler, n = t);
    const i = kn(this),
        a = Vi(s, o.bind(r), n);
    return i(), a
}

function ou(e, t) {
    const n = t.split(".");
    return () => {
        let r = e;
        for (let s = 0; s < n.length && r; s++) r = r[n[s]];
        return r
    }
}
const iu = Symbol("_vte"),
    au = e => e.__isTeleport,
    br = e => e && (e.disabled || e.disabled === ""),
    Ra = e => e && (e.defer || e.defer === ""),
    Ta = e => typeof SVGElement < "u" && e instanceof SVGElement,
    La = e => typeof MathMLElement == "function" && e instanceof MathMLElement,
    Wo = (e, t) => {
        const n = e && e.to;
        return Ce(n) ? t ? t(n) : null : n
    },
    lu = {
        name: "Teleport",
        __isTeleport: !0,
        process(e, t, n, r, s, o, i, a, l, u) {
            const {
                mc: c,
                pc: f,
                pbc: d,
                o: {
                    insert: p,
                    querySelector: E,
                    createText: _,
                    createComment: C
                }
            } = u, y = br(t.props);
            let {
                shapeFlag: b,
                children: h,
                dynamicChildren: g
            } = t;
            if (e == null) {
                const T = t.el = _(""),
                    A = t.anchor = _("");
                p(T, n, r), p(A, n, r);
                const P = (F, N) => {
                        b & 16 && c(h, F, N, s, o, i, a, l)
                    },
                    H = () => {
                        const F = t.target = Wo(t.props, E),
                            N = cu(F, t, _, p);
                        F && (i !== "svg" && Ta(F) ? i = "svg" : i !== "mathml" && La(F) && (i = "mathml"), s && s.isCE && (s.ce._teleportTargets || (s.ce._teleportTargets = new Set)).add(F), y || (P(F, N), fs(t, !1)))
                    };
                y && (P(n, A), fs(t, !0)), Ra(t.props) ? (t.el.__isMounted = !1, Ne(() => {
                    H(), delete t.el.__isMounted
                }, o)) : H()
            } else {
                if (Ra(t.props) && e.el.__isMounted === !1) {
                    Ne(() => {
                        lu.process(e, t, n, r, s, o, i, a, l, u)
                    }, o);
                    return
                }
                t.el = e.el, t.targetStart = e.targetStart;
                const T = t.anchor = e.anchor,
                    A = t.target = e.target,
                    P = t.targetAnchor = e.targetAnchor,
                    H = br(e.props),
                    F = H ? n : A,
                    N = H ? T : P;
                if (i === "svg" || Ta(A) ? i = "svg" : (i === "mathml" || La(A)) && (i = "mathml"), g ? (d(e.dynamicChildren, g, F, s, o, i, a), Yi(e, t, !0)) : l || f(e, t, F, N, s, o, i, a, !1), y) H ? t.props && e.props && t.props.to !== e.props.to && (t.props.to = e.props.to) : zr(t, n, T, u, 1);
                else if ((t.props && t.props.to) !== (e.props && e.props.to)) {
                    const j = t.target = Wo(t.props, E);
                    j && zr(t, j, null, u, 0)
                } else H && zr(t, A, P, u, 1);
                fs(t, y)
            }
        },
        remove(e, t, n, {
            um: r,
            o: {
                remove: s
            }
        }, o) {
            const {
                shapeFlag: i,
                children: a,
                anchor: l,
                targetStart: u,
                targetAnchor: c,
                target: f,
                props: d
            } = e;
            if (f && (s(u), s(c)), o && s(l), i & 16) {
                const p = o || !br(d);
                for (let E = 0; E < a.length; E++) {
                    const _ = a[E];
                    r(_, t, n, p, !!_.dynamicChildren)
                }
            }
        },
        move: zr,
        hydrate: Sp
    };

function zr(e, t, n, {
    o: {
        insert: r
    },
    m: s
}, o = 2) {
    o === 0 && r(e.targetAnchor, t, n);
    const {
        el: i,
        anchor: a,
        shapeFlag: l,
        children: u,
        props: c
    } = e, f = o === 2;
    if (f && r(i, t, n), (!f || br(c)) && l & 16)
        for (let d = 0; d < u.length; d++) s(u[d], t, n, 2);
    f && r(a, t, n)
}

function Sp(e, t, n, r, s, o, {
    o: {
        nextSibling: i,
        parentNode: a,
        querySelector: l,
        insert: u,
        createText: c
    }
}, f) {
    function d(_, C, y, b) {
        C.anchor = f(i(_), C, a(_), n, r, s, o), C.targetStart = y, C.targetAnchor = b
    }
    const p = t.target = Wo(t.props, l),
        E = br(t.props);
    if (p) {
        const _ = p._lpa || p.firstChild;
        if (t.shapeFlag & 16)
            if (E) d(e, t, _, _ && i(_));
            else {
                t.anchor = i(e);
                let C = _;
                for (; C;) {
                    if (C && C.nodeType === 8) {
                        if (C.data === "teleport start anchor") t.targetStart = C;
                        else if (C.data === "teleport anchor") {
                            t.targetAnchor = C, p._lpa = t.targetAnchor && i(t.targetAnchor);
                            break
                        }
                    }
                    C = i(C)
                }
                t.targetAnchor || cu(p, t, c, u), f(_ && i(_), t, p, n, r, s, o)
            } fs(t, E)
    } else E && t.shapeFlag & 16 && d(e, t, e, i(e));
    return t.anchor && i(t.anchor)
}
const Vw = lu;

function fs(e, t) {
    const n = e.ctx;
    if (n && n.ut) {
        let r, s;
        for (t ? (r = e.el, s = e.anchor) : (r = e.targetStart, s = e.targetAnchor); r && r !== s;) r.nodeType === 1 && r.setAttribute("data-v-owner", n.uid), r = r.nextSibling;
        n.ut()
    }
}

function cu(e, t, n, r) {
    const s = t.targetStart = n(""),
        o = t.targetAnchor = n("");
    return s[iu] = o, e && (r(s, e), r(o, e)), o
}
const Bt = Symbol("_leaveCb"),
    Jr = Symbol("_enterCb");

function Ap() {
    const e = {
        isMounted: !1,
        isLeaving: !1,
        isUnmounting: !1,
        leavingVNodes: new Map
    };
    return Qn(() => {
        e.isMounted = !0
    }), jr(() => {
        e.isUnmounting = !0
    }), e
}
const lt = [Function, Array],
    uu = {
        mode: String,
        appear: Boolean,
        persisted: Boolean,
        onBeforeEnter: lt,
        onEnter: lt,
        onAfterEnter: lt,
        onEnterCancelled: lt,
        onBeforeLeave: lt,
        onLeave: lt,
        onAfterLeave: lt,
        onLeaveCancelled: lt,
        onBeforeAppear: lt,
        onAppear: lt,
        onAfterAppear: lt,
        onAppearCancelled: lt
    },
    fu = e => {
        const t = e.subTree;
        return t.component ? fu(t.component) : t
    },
    Pp = {
        name: "BaseTransition",
        props: uu,
        setup(e, {
            slots: t
        }) {
            const n = en(),
                r = Ap();
            return () => {
                const s = t.default && hu(t.default(), !0);
                if (!s || !s.length) return;
                const o = du(s),
                    i = ue(e),
                    {
                        mode: a
                    } = i;
                if (r.isLeaving) return _o(o);
                const l = Sa(o);
                if (!l) return _o(o);
                let u = Ko(l, i, r, n, f => u = f);
                l.type !== xe && Jn(l, u);
                let c = n.subTree && Sa(n.subTree);
                if (c && c.type !== xe && !_t(c, l) && fu(n).type !== xe) {
                    let f = Ko(c, i, r, n);
                    if (Jn(c, f), a === "out-in" && l.type !== xe) return r.isLeaving = !0, f.afterLeave = () => {
                        r.isLeaving = !1, n.job.flags & 8 || n.update(), delete f.afterLeave, c = void 0
                    }, _o(o);
                    a === "in-out" && l.type !== xe ? f.delayLeave = (d, p, E) => {
                        const _ = pu(r, c);
                        _[String(c.key)] = c, d[Bt] = () => {
                            p(), d[Bt] = void 0, delete u.delayedLeave, c = void 0
                        }, u.delayedLeave = () => {
                            E(), delete u.delayedLeave, c = void 0
                        }
                    } : c = void 0
                } else c && (c = void 0);
                return o
            }
        }
    };

function du(e) {
    let t = e[0];
    if (e.length > 1) {
        for (const n of e)
            if (n.type !== xe) {
                t = n;
                break
            }
    }
    return t
}
const Op = Pp;

function pu(e, t) {
    const {
        leavingVNodes: n
    } = e;
    let r = n.get(t.type);
    return r || (r = Object.create(null), n.set(t.type, r)), r
}

function Ko(e, t, n, r, s) {
    const {
        appear: o,
        mode: i,
        persisted: a = !1,
        onBeforeEnter: l,
        onEnter: u,
        onAfterEnter: c,
        onEnterCancelled: f,
        onBeforeLeave: d,
        onLeave: p,
        onAfterLeave: E,
        onLeaveCancelled: _,
        onBeforeAppear: C,
        onAppear: y,
        onAfterAppear: b,
        onAppearCancelled: h
    } = t, g = String(e.key), T = pu(n, e), A = (F, N) => {
        F && Ct(F, r, 9, N)
    }, P = (F, N) => {
        const j = N[1];
        A(F, N), Z(F) ? F.every(x => x.length <= 1) && j() : F.length <= 1 && j()
    }, H = {
        mode: i,
        persisted: a,
        beforeEnter(F) {
            let N = l;
            if (!n.isMounted)
                if (o) N = C || l;
                else return;
            F[Bt] && F[Bt](!0);
            const j = T[g];
            j && _t(e, j) && j.el[Bt] && j.el[Bt](), A(N, [F])
        },
        enter(F) {
            let N = u,
                j = c,
                x = f;
            if (!n.isMounted)
                if (o) N = y || u, j = b || c, x = h || f;
                else return;
            let K = !1;
            const ne = F[Jr] = ce => {
                K || (K = !0, ce ? A(x, [F]) : A(j, [F]), H.delayedLeave && H.delayedLeave(), F[Jr] = void 0)
            };
            N ? P(N, [F, ne]) : ne()
        },
        leave(F, N) {
            const j = String(e.key);
            if (F[Jr] && F[Jr](!0), n.isUnmounting) return N();
            A(d, [F]);
            let x = !1;
            const K = F[Bt] = ne => {
                x || (x = !0, N(), ne ? A(_, [F]) : A(E, [F]), F[Bt] = void 0, T[j] === e && delete T[j])
            };
            T[j] = e, p ? P(p, [F, K]) : K()
        },
        clone(F) {
            const N = Ko(F, t, n, r, s);
            return s && s(N), N
        }
    };
    return H
}

function _o(e) {
    if (Ur(e)) return e = dt(e), e.children = null, e
}

function Sa(e) {
    if (!Ur(e)) return au(e.type) && e.children ? du(e.children) : e;
    if (e.component) return e.component.subTree;
    const {
        shapeFlag: t,
        children: n
    } = e;
    if (n) {
        if (t & 16) return n[0];
        if (t & 32 && te(n.default)) return n.default()
    }
}

function Jn(e, t) {
    e.shapeFlag & 6 && e.component ? (e.transition = t, Jn(e.component.subTree, t)) : e.shapeFlag & 128 ? (e.ssContent.transition = t.clone(e.ssContent), e.ssFallback.transition = t.clone(e.ssFallback)) : e.transition = t
}

function hu(e, t = !1, n) {
    let r = [],
        s = 0;
    for (let o = 0; o < e.length; o++) {
        let i = e[o];
        const a = n == null ? i.key : String(n) + String(i.key != null ? i.key : o);
        i.type === Fe ? (i.patchFlag & 128 && s++, r = r.concat(hu(i.children, t, a))) : (t || i.type !== xe) && r.push(a != null ? dt(i, {
            key: a
        }) : i)
    }
    if (s > 1)
        for (let o = 0; o < r.length; o++) r[o].patchFlag = -2;
    return r
}

function mt(e, t) {
    return te(e) ? je({
        name: e.name
    }, t, {
        setup: e
    }) : e
}

function Bi(e) {
    e.ids = [e.ids[0] + e.ids[2]++ + "-", 0, 0]
}
const bs = new WeakMap;

function Kn(e, t, n, r, s = !1) {
    if (Z(e)) {
        e.forEach((E, _) => Kn(E, t && (Z(t) ? t[_] : t), n, r, s));
        return
    }
    if (Xt(r) && !s) {
        r.shapeFlag & 512 && r.type.__asyncResolved && r.component.subTree.component && Kn(e, t, n, r.component.subTree);
        return
    }
    const o = r.shapeFlag & 4 ? Zs(r.component) : r.el,
        i = s ? null : o,
        {
            i: a,
            r: l
        } = e,
        u = t && t.r,
        c = a.refs === ve ? a.refs = {} : a.refs,
        f = a.setupState,
        d = ue(f),
        p = f === ve ? Sc : E => he(d, E);
    if (u != null && u !== l) {
        if (Aa(t), Ce(u)) c[u] = null, p(u) && (f[u] = null);
        else if (Se(u)) {
            u.value = null;
            const E = t;
            E.k && (c[E.k] = null)
        }
    }
    if (te(l)) Hr(l, a, 12, [i, c]);
    else {
        const E = Ce(l),
            _ = Se(l);
        if (E || _) {
            const C = () => {
                if (e.f) {
                    const y = E ? p(l) ? f[l] : c[l] : l.value;
                    if (s) Z(y) && ki(y, o);
                    else if (Z(y)) y.includes(o) || y.push(o);
                    else if (E) c[l] = [o], p(l) && (f[l] = c[l]);
                    else {
                        const b = [o];
                        l.value = b, e.k && (c[e.k] = b)
                    }
                } else E ? (c[l] = i, p(l) && (f[l] = i)) : _ && (l.value = i, e.k && (c[e.k] = i))
            };
            if (i) {
                const y = () => {
                    C(), bs.delete(e)
                };
                y.id = -1, bs.set(e, y), Ne(y, n)
            } else Aa(e), C()
        }
    }
}

function Aa(e) {
    const t = bs.get(e);
    t && (t.flags |= 8, bs.delete(e))
}
let Pa = !1;
const Mn = () => {
        Pa || (console.error("Hydration completed but contains mismatches."), Pa = !0)
    },
    Ip = e => e.namespaceURI.includes("svg") && e.tagName !== "foreignObject",
    kp = e => e.namespaceURI.includes("MathML"),
    Qr = e => {
        if (e.nodeType === 1) {
            if (Ip(e)) return "svg";
            if (kp(e)) return "mathml"
        }
    },
    Hn = e => e.nodeType === 8;

function Np(e) {
    const {
        mt: t,
        p: n,
        o: {
            patchProp: r,
            createText: s,
            nextSibling: o,
            parentNode: i,
            remove: a,
            insert: l,
            createComment: u
        }
    } = e, c = (h, g) => {
        if (!g.hasChildNodes()) {
            n(null, h, g), ys(), g._vnode = h;
            return
        }
        f(g.firstChild, h, null, null, null), ys(), g._vnode = h
    }, f = (h, g, T, A, P, H = !1) => {
        H = H || !!g.dynamicChildren;
        const F = Hn(h) && h.data === "[",
            N = () => _(h, g, T, A, P, F),
            {
                type: j,
                ref: x,
                shapeFlag: K,
                patchFlag: ne
            } = g;
        let ce = h.nodeType;
        g.el = h, ne === -2 && (H = !1, g.dynamicChildren = null);
        let X = null;
        switch (j) {
            case dn:
                ce !== 3 ? g.children === "" ? (l(g.el = s(""), i(h), h), X = h) : X = N() : (h.data !== g.children && (Mn(), h.data = g.children), X = o(h));
                break;
            case xe:
                b(h) ? (X = o(h), y(g.el = h.content.firstChild, h, T)) : ce !== 8 || F ? X = N() : X = o(h);
                break;
            case wr:
                if (F && (h = o(h), ce = h.nodeType), ce === 1 || ce === 3) {
                    X = h;
                    const ee = !g.children.length;
                    for (let Y = 0; Y < g.staticCount; Y++) ee && (g.children += X.nodeType === 1 ? X.outerHTML : X.data), Y === g.staticCount - 1 && (g.anchor = X), X = o(X);
                    return F ? o(X) : X
                } else N();
                break;
            case Fe:
                F ? X = E(h, g, T, A, P, H) : X = N();
                break;
            default:
                if (K & 1)(ce !== 1 || g.type.toLowerCase() !== h.tagName.toLowerCase()) && !b(h) ? X = N() : X = d(h, g, T, A, P, H);
                else if (K & 6) {
                    g.slotScopeIds = P;
                    const ee = i(h);
                    if (F ? X = C(h) : Hn(h) && h.data === "teleport start" ? X = C(h, h.data, "teleport end") : X = o(h), t(g, ee, null, T, A, Qr(ee), H), Xt(g) && !g.type.__asyncResolved) {
                        let Y;
                        F ? (Y = Re(Fe), Y.anchor = X ? X.previousSibling : ee.lastChild) : Y = h.nodeType === 3 ? Ku("") : Re("div"), Y.el = h, g.component.subTree = Y
                    }
                } else K & 64 ? ce !== 8 ? X = N() : X = g.type.hydrate(h, g, T, A, P, H, e, p) : K & 128 && (X = g.type.hydrate(h, g, T, A, Qr(i(h)), P, H, e, f))
        }
        return x != null && Kn(x, null, A, g), X
    }, d = (h, g, T, A, P, H) => {
        H = H || !!g.dynamicChildren;
        const {
            type: F,
            props: N,
            patchFlag: j,
            shapeFlag: x,
            dirs: K,
            transition: ne
        } = g, ce = F === "input" || F === "option";
        if (ce || j !== -1) {
            K && Nt(g, null, T, "created");
            let X = !1;
            if (b(h)) {
                X = Mu(null, ne) && T && T.vnode.props && T.vnode.props.appear;
                const Y = h.content.firstChild;
                if (X) {
                    const se = Y.getAttribute("class");
                    se && (Y.$cls = se), ne.beforeEnter(Y)
                }
                y(Y, h, T), g.el = h = Y
            }
            if (x & 16 && !(N && (N.innerHTML || N.textContent))) {
                let Y = p(h.firstChild, g, h, T, A, P, H);
                for (; Y;) {
                    Zr(h, 1) || Mn();
                    const se = Y;
                    Y = Y.nextSibling, a(se)
                }
            } else if (x & 8) {
                let Y = g.children;
                Y[0] === `
` && (h.tagName === "PRE" || h.tagName === "TEXTAREA") && (Y = Y.slice(1));
                const {
                    textContent: se
                } = h;
                se !== Y && se !== Y.replace(/\r\n|\r/g, `
`) && (Zr(h, 0) || Mn(), h.textContent = g.children)
            }
            if (N) {
                if (ce || !H || j & 48) {
                    const Y = h.tagName.includes("-");
                    for (const se in N)(ce && (se.endsWith("value") || se === "indeterminate") || Fr(se) && !Vn(se) || se[0] === "." || Y) && r(h, se, null, N[se], void 0, T)
                } else if (N.onClick) r(h, "onClick", null, N.onClick, void 0, T);
                else if (j & 4 && un(N.style))
                    for (const Y in N.style) N.style[Y]
            }
            let ee;
            (ee = N && N.onVnodeBeforeMount) && Ze(ee, T, g), K && Nt(g, null, T, "beforeMount"), ((ee = N && N.onVnodeMounted) || K || X) && Hu(() => {
                ee && Ze(ee, T, g), X && ne.enter(h), K && Nt(g, null, T, "mounted")
            }, A)
        }
        return h.nextSibling
    }, p = (h, g, T, A, P, H, F) => {
        F = F || !!g.dynamicChildren;
        const N = g.children,
            j = N.length;
        for (let x = 0; x < j; x++) {
            const K = F ? N[x] : N[x] = st(N[x]),
                ne = K.type === dn;
            h ? (ne && !F && x + 1 < j && st(N[x + 1]).type === dn && (l(s(h.data.slice(K.children.length)), T, o(h)), h.data = K.children), h = f(h, K, A, P, H, F)) : ne && !K.children ? l(K.el = s(""), T) : (Zr(T, 1) || Mn(), n(null, K, T, null, A, P, Qr(T), H))
        }
        return h
    }, E = (h, g, T, A, P, H) => {
        const {
            slotScopeIds: F
        } = g;
        F && (P = P ? P.concat(F) : F);
        const N = i(h),
            j = p(o(h), g, N, T, A, P, H);
        return j && Hn(j) && j.data === "]" ? o(g.anchor = j) : (Mn(), l(g.anchor = u("]"), N, j), j)
    }, _ = (h, g, T, A, P, H) => {
        if (Zr(h.parentElement, 1) || Mn(), g.el = null, H) {
            const j = C(h);
            for (;;) {
                const x = o(h);
                if (x && x !== j) a(x);
                else break
            }
        }
        const F = o(h),
            N = i(h);
        return a(h), n(null, g, N, F, T, A, Qr(N), P), T && (T.vnode.el = g.el, Qs(T, g.el)), F
    }, C = (h, g = "[", T = "]") => {
        let A = 0;
        for (; h;)
            if (h = o(h), h && Hn(h) && (h.data === g && A++, h.data === T)) {
                if (A === 0) return o(h);
                A--
            } return h
    }, y = (h, g, T) => {
        const A = g.parentNode;
        A && A.replaceChild(h, g);
        let P = T;
        for (; P;) P.vnode.el === g && (P.vnode.el = P.subTree.el = h), P = P.parent
    }, b = h => h.nodeType === 1 && h.tagName === "TEMPLATE";
    return [c, f]
}
const Oa = "data-allow-mismatch",
    xp = {
        0: "text",
        1: "children",
        2: "class",
        3: "style",
        4: "attribute"
    };

function Zr(e, t) {
    if (t === 0 || t === 1)
        for (; e && !e.hasAttribute(Oa);) e = e.parentElement;
    const n = e && e.getAttribute(Oa);
    if (n == null) return !1;
    if (n === "") return !0;
    {
        const r = n.split(",");
        return t === 0 && r.includes("children") ? !0 : r.includes(xp[t])
    }
}
js().requestIdleCallback;
js().cancelIdleCallback;

function Mp(e, t) {
    if (Hn(e) && e.data === "[") {
        let n = 1,
            r = e.nextSibling;
        for (; r;) {
            if (r.nodeType === 1) {
                if (t(r) === !1) break
            } else if (Hn(r))
                if (r.data === "]") {
                    if (--n === 0) break
                } else r.data === "[" && n++;
            r = r.nextSibling
        }
    } else t(e)
}
const Xt = e => !!e.type.__asyncLoader;

function Go(e) {
    te(e) && (e = {
        loader: e
    });
    const {
        loader: t,
        loadingComponent: n,
        errorComponent: r,
        delay: s = 200,
        hydrate: o,
        timeout: i,
        suspensible: a = !0,
        onError: l
    } = e;
    let u = null,
        c, f = 0;
    const d = () => (f++, u = null, p()),
        p = () => {
            let E;
            return u || (E = u = t().catch(_ => {
                if (_ = _ instanceof Error ? _ : new Error(String(_)), l) return new Promise((C, y) => {
                    l(_, () => C(d()), () => y(_), f + 1)
                });
                throw _
            }).then(_ => E !== u && u ? u : (_ && (_.__esModule || _[Symbol.toStringTag] === "Module") && (_ = _.default), c = _, _)))
        };
    return mt({
        name: "AsyncComponentWrapper",
        __asyncLoader: p,
        __asyncHydrate(E, _, C) {
            let y = !1;
            (_.bu || (_.bu = [])).push(() => y = !0);
            const b = () => {
                    y || C()
                },
                h = o ? () => {
                    const g = o(b, T => Mp(E, T));
                    g && (_.bum || (_.bum = [])).push(g)
                } : b;
            c ? h() : p().then(() => !_.isUnmounted && h())
        },
        get __asyncResolved() {
            return c
        },
        setup() {
            const E = Ve;
            if (Bi(E), c) return () => es(c, E);
            const _ = h => {
                u = null, lr(h, E, 13, !r)
            };
            if (a && E.suspense || er) return p().then(h => () => es(h, E)).catch(h => (_(h), () => r ? Re(r, {
                error: h
            }) : null));
            const C = bt(!1),
                y = bt(),
                b = bt(!!s);
            return s && setTimeout(() => {
                b.value = !1
            }, s), i != null && setTimeout(() => {
                if (!C.value && !y.value) {
                    const h = new Error(`Async component timed out after ${i}ms.`);
                    _(h), y.value = h
                }
            }, i), p().then(() => {
                C.value = !0, E.parent && Ur(E.parent.vnode) && E.parent.update()
            }).catch(h => {
                _(h), y.value = h
            }), () => {
                if (C.value && c) return es(c, E);
                if (y.value && r) return Re(r, {
                    error: y.value
                });
                if (n && !b.value) return es(n, E)
            }
        }
    })
}

function es(e, t) {
    const {
        ref: n,
        props: r,
        children: s,
        ce: o
    } = t.vnode, i = Re(e, r, s);
    return i.ref = n, i.ce = o, delete t.vnode.ce, i
}
const Ur = e => e.type.__isKeepAlive,
    Dp = {
        name: "KeepAlive",
        __isKeepAlive: !0,
        props: {
            include: [String, RegExp, Array],
            exclude: [String, RegExp, Array],
            max: [String, Number]
        },
        setup(e, {
            slots: t
        }) {
            const n = en(),
                r = n.ctx;
            if (!r.renderer) return () => {
                const b = t.default && t.default();
                return b && b.length === 1 ? b[0] : b
            };
            const s = new Map,
                o = new Set;
            let i = null;
            const a = n.suspense,
                {
                    renderer: {
                        p: l,
                        m: u,
                        um: c,
                        o: {
                            createElement: f
                        }
                    }
                } = r,
                d = f("div");
            r.activate = (b, h, g, T, A) => {
                const P = b.component;
                u(b, h, g, 0, a), l(P.vnode, b, h, g, P, a, T, b.slotScopeIds, A), Ne(() => {
                    P.isDeactivated = !1, P.a && Bn(P.a);
                    const H = b.props && b.props.onVnodeMounted;
                    H && Ze(H, P.parent, b)
                }, a)
            }, r.deactivate = b => {
                const h = b.component;
                ws(h.m), ws(h.a), u(b, d, null, 1, a), Ne(() => {
                    h.da && Bn(h.da);
                    const g = b.props && b.props.onVnodeUnmounted;
                    g && Ze(g, h.parent, b), h.isDeactivated = !0
                }, a)
            };

            function p(b) {
                yo(b), c(b, n, a, !0)
            }

            function E(b) {
                s.forEach((h, g) => {
                    const T = ti(Xt(h) ? h.type.__asyncResolved || {} : h.type);
                    T && !b(T) && _(g)
                })
            }

            function _(b) {
                const h = s.get(b);
                h && (!i || !_t(h, i)) ? p(h) : i && yo(i), s.delete(b), o.delete(b)
            }
            ft(() => [e.include, e.exclude], ([b, h]) => {
                b && E(g => gr(b, g)), h && E(g => !gr(h, g))
            }, {
                flush: "post",
                deep: !0
            });
            let C = null;
            const y = () => {
                C != null && (Cs(n.subTree.type) ? Ne(() => {
                    s.set(C, ts(n.subTree))
                }, n.subTree.suspense) : s.set(C, ts(n.subTree)))
            };
            return Qn(y), gu(y), jr(() => {
                s.forEach(b => {
                    const {
                        subTree: h,
                        suspense: g
                    } = n, T = ts(h);
                    if (b.type === T.type && b.key === T.key) {
                        yo(T);
                        const A = T.component.da;
                        A && Ne(A, g);
                        return
                    }
                    p(b)
                })
            }), () => {
                if (C = null, !t.default) return i = null;
                const b = t.default(),
                    h = b[0];
                if (b.length > 1) return i = null, b;
                if (!In(h) || !(h.shapeFlag & 4) && !(h.shapeFlag & 128)) return i = null, h;
                let g = ts(h);
                if (g.type === xe) return i = null, g;
                const T = g.type,
                    A = ti(Xt(g) ? g.type.__asyncResolved || {} : T),
                    {
                        include: P,
                        exclude: H,
                        max: F
                    } = e;
                if (P && (!A || !gr(P, A)) || H && A && gr(H, A)) return g.shapeFlag &= -257, i = g, h;
                const N = g.key == null ? T : g.key,
                    j = s.get(N);
                return g.el && (g = dt(g), h.shapeFlag & 128 && (h.ssContent = g)), C = N, j ? (g.el = j.el, g.component = j.component, g.transition && Jn(g, g.transition), g.shapeFlag |= 512, o.delete(N), o.add(N)) : (o.add(N), F && o.size > parseInt(F, 10) && _(o.values().next().value)), g.shapeFlag |= 256, i = g, Cs(h.type) ? h : g
            }
        }
    },
    Fp = Dp;

function gr(e, t) {
    return Z(e) ? e.some(n => gr(n, t)) : Ce(e) ? e.split(",").includes(t) : Id(e) ? (e.lastIndex = 0, e.test(t)) : !1
}

function Wi(e, t) {
    mu(e, "a", t)
}

function Ki(e, t) {
    mu(e, "da", t)
}

function mu(e, t, n = Ve) {
    const r = e.__wdc || (e.__wdc = () => {
        let s = n;
        for (; s;) {
            if (s.isDeactivated) return;
            s = s.parent
        }
        return e()
    });
    if (Xs(t, r, n), n) {
        let s = n.parent;
        for (; s && s.parent;) Ur(s.parent.vnode) && $p(r, t, n, s), s = s.parent
    }
}

function $p(e, t, n, r) {
    const s = Xs(t, e, r, !0);
    zs(() => {
        ki(r[t], s)
    }, n)
}

function yo(e) {
    e.shapeFlag &= -257, e.shapeFlag &= -513
}

function ts(e) {
    return e.shapeFlag & 128 ? e.ssContent : e
}

function Xs(e, t, n = Ve, r = !1) {
    if (n) {
        const s = n[e] || (n[e] = []),
            o = t.__weh || (t.__weh = (...i) => {
                Jt();
                const a = kn(n),
                    l = Ct(t, n, e, i);
                return a(), Qt(), l
            });
        return r ? s.unshift(o) : s.push(o), o
    }
}
const Zt = e => (t, n = Ve) => {
        (!er || e === "sp") && Xs(e, (...r) => t(...r), n)
    },
    Hp = Zt("bm"),
    Qn = Zt("m"),
    Up = Zt("bu"),
    gu = Zt("u"),
    jr = Zt("bum"),
    zs = Zt("um"),
    jp = Zt("sp"),
    Vp = Zt("rtg"),
    Bp = Zt("rtc");

function _u(e, t = Ve) {
    Xs("ec", e, t)
}
const yu = "components";

function Bw(e, t) {
    return bu(yu, e, !0, t) || e
}
const vu = Symbol.for("v-ndc");

function Wp(e) {
    return Ce(e) ? bu(yu, e, !1) || e : e || vu
}

function bu(e, t, n = !0, r = !1) {
    const s = Be || Ve;
    if (s) {
        const o = s.type;
        {
            const a = ti(o, !1);
            if (a && (a === t || a === pt(t) || a === Us(pt(t)))) return o
        }
        const i = Ia(s[e] || o[e], t) || Ia(s.appContext[e], t);
        return !i && r ? o : i
    }
}

function Ia(e, t) {
    return e && (e[t] || e[pt(t)] || e[Us(pt(t))])
}

function Ww(e, t, n, r) {
    let s;
    const o = n,
        i = Z(e);
    if (i || Ce(e)) {
        const a = i && un(e);
        let l = !1,
            u = !1;
        a && (l = !ot(e), u = Ft(e), e = Gs(e)), s = new Array(e.length);
        for (let c = 0, f = e.length; c < f; c++) s[c] = t(l ? u ? zn(wt(e[c])) : wt(e[c]) : e[c], c, void 0, o)
    } else if (typeof e == "number") {
        s = new Array(e);
        for (let a = 0; a < e; a++) s[a] = t(a + 1, a, void 0, o)
    } else if (ge(e))
        if (e[Symbol.iterator]) s = Array.from(e, (a, l) => t(a, l, void 0, o));
        else {
            const a = Object.keys(e);
            s = new Array(a.length);
            for (let l = 0, u = a.length; l < u; l++) {
                const c = a[l];
                s[l] = t(e[c], c, l, o)
            }
        }
    else s = [];
    return s
}

function Kw(e, t, n = {}, r, s) {
    if (Be.ce || Be.parent && Xt(Be.parent) && Be.parent.ce) {
        const u = Object.keys(n).length > 0;
        return ut(), xt(Fe, null, [Re("slot", n, r)], u ? -2 : 64)
    }
    let o = e[t];
    o && o._c && (o._d = !1), ut();
    const i = o && Eu(o(n)),
        a = n.key || i && i.key,
        l = xt(Fe, {
            key: (a && !Et(a) ? a : `_${t}`) + (!i && r ? "_fb" : "")
        }, i || [], i && e._ === 1 ? 64 : -2);
    return l.scopeId && (l.slotScopeIds = [l.scopeId + "-s"]), o && o._c && (o._d = !0), l
}

function Eu(e) {
    return e.some(t => In(t) ? !(t.type === xe || t.type === Fe && !Eu(t.children)) : !0) ? e : null
}
const qo = e => e ? qu(e) ? Zs(e) : qo(e.parent) : null,
    Er = je(Object.create(null), {
        $: e => e,
        $el: e => e.vnode.el,
        $data: e => e.data,
        $props: e => e.props,
        $attrs: e => e.attrs,
        $slots: e => e.slots,
        $refs: e => e.refs,
        $parent: e => qo(e.parent),
        $root: e => qo(e.root),
        $host: e => e.ce,
        $emit: e => e.emit,
        $options: e => Cu(e),
        $forceUpdate: e => e.f || (e.f = () => {
            Ui(e.update)
        }),
        $nextTick: e => e.n || (e.n = On.bind(e.proxy)),
        $watch: e => Lp.bind(e)
    }),
    vo = (e, t) => e !== ve && !e.__isScriptSetup && he(e, t),
    Kp = {
        get({
            _: e
        }, t) {
            if (t === "__v_skip") return !0;
            const {
                ctx: n,
                setupState: r,
                data: s,
                props: o,
                accessCache: i,
                type: a,
                appContext: l
            } = e;
            if (t[0] !== "$") {
                const d = i[t];
                if (d !== void 0) switch (d) {
                    case 1:
                        return r[t];
                    case 2:
                        return s[t];
                    case 4:
                        return n[t];
                    case 3:
                        return o[t]
                } else {
                    if (vo(r, t)) return i[t] = 1, r[t];
                    if (s !== ve && he(s, t)) return i[t] = 2, s[t];
                    if (he(o, t)) return i[t] = 3, o[t];
                    if (n !== ve && he(n, t)) return i[t] = 4, n[t];
                    Yo && (i[t] = 0)
                }
            }
            const u = Er[t];
            let c, f;
            if (u) return t === "$attrs" && qe(e.attrs, "get", ""), u(e);
            if ((c = a.__cssModules) && (c = c[t])) return c;
            if (n !== ve && he(n, t)) return i[t] = 4, n[t];
            if (f = l.config.globalProperties, he(f, t)) return f[t]
        },
        set({
            _: e
        }, t, n) {
            const {
                data: r,
                setupState: s,
                ctx: o
            } = e;
            return vo(s, t) ? (s[t] = n, !0) : r !== ve && he(r, t) ? (r[t] = n, !0) : he(e.props, t) || t[0] === "$" && t.slice(1) in e ? !1 : (o[t] = n, !0)
        },
        has({
            _: {
                data: e,
                setupState: t,
                accessCache: n,
                ctx: r,
                appContext: s,
                props: o,
                type: i
            }
        }, a) {
            let l;
            return !!(n[a] || e !== ve && a[0] !== "$" && he(e, a) || vo(t, a) || he(o, a) || he(r, a) || he(Er, a) || he(s.config.globalProperties, a) || (l = i.__cssModules) && l[a])
        },
        defineProperty(e, t, n) {
            return n.get != null ? e._.accessCache[t] = 0 : he(n, "value") && this.set(e, t, n.value, null), Reflect.defineProperty(e, t, n)
        }
    };

function ka(e) {
    return Z(e) ? e.reduce((t, n) => (t[n] = null, t), {}) : e
}

function Gw(e) {
    const t = en();
    let n = e();
    return Zo(), Fs(n) && (n = n.catch(r => {
        throw kn(t), r
    })), [n, () => kn(t)]
}
let Yo = !0;

function Gp(e) {
    const t = Cu(e),
        n = e.proxy,
        r = e.ctx;
    Yo = !1, t.beforeCreate && Na(t.beforeCreate, e, "bc");
    const {
        data: s,
        computed: o,
        methods: i,
        watch: a,
        provide: l,
        inject: u,
        created: c,
        beforeMount: f,
        mounted: d,
        beforeUpdate: p,
        updated: E,
        activated: _,
        deactivated: C,
        beforeDestroy: y,
        beforeUnmount: b,
        destroyed: h,
        unmounted: g,
        render: T,
        renderTracked: A,
        renderTriggered: P,
        errorCaptured: H,
        serverPrefetch: F,
        expose: N,
        inheritAttrs: j,
        components: x,
        directives: K,
        filters: ne
    } = t;
    if (u && qp(u, r, null), i)
        for (const ee in i) {
            const Y = i[ee];
            te(Y) && (r[ee] = Y.bind(n))
        }
    if (s) {
        const ee = s.call(n, n);
        ge(ee) && (e.data = ar(ee))
    }
    if (Yo = !0, o)
        for (const ee in o) {
            const Y = o[ee],
                se = te(Y) ? Y.bind(n, n) : te(Y.get) ? Y.get.bind(n, n) : Mt,
                tt = !te(Y) && te(Y.set) ? Y.set.bind(n) : Mt,
                Ye = be({
                    get: se,
                    set: tt
                });
            Object.defineProperty(r, ee, {
                enumerable: !0,
                configurable: !0,
                get: () => Ye.value,
                set: He => Ye.value = He
            })
        }
    if (a)
        for (const ee in a) wu(a[ee], r, n, ee);
    if (l) {
        const ee = te(l) ? l.call(n) : l;
        Reflect.ownKeys(ee).forEach(Y => {
            fn(Y, ee[Y])
        })
    }
    c && Na(c, e, "c");

    function X(ee, Y) {
        Z(Y) ? Y.forEach(se => ee(se.bind(n))) : Y && ee(Y.bind(n))
    }
    if (X(Hp, f), X(Qn, d), X(Up, p), X(gu, E), X(Wi, _), X(Ki, C), X(_u, H), X(Bp, A), X(Vp, P), X(jr, b), X(zs, g), X(jp, F), Z(N))
        if (N.length) {
            const ee = e.exposed || (e.exposed = {});
            N.forEach(Y => {
                Object.defineProperty(ee, Y, {
                    get: () => n[Y],
                    set: se => n[Y] = se,
                    enumerable: !0
                })
            })
        } else e.exposed || (e.exposed = {});
    T && e.render === Mt && (e.render = T), j != null && (e.inheritAttrs = j), x && (e.components = x), K && (e.directives = K), F && Bi(e)
}

function qp(e, t, n = Mt) {
    Z(e) && (e = Xo(e));
    for (const r in e) {
        const s = e[r];
        let o;
        ge(s) ? "default" in s ? o = $e(s.from || r, s.default, !0) : o = $e(s.from || r) : o = $e(s), Se(o) ? Object.defineProperty(t, r, {
            enumerable: !0,
            configurable: !0,
            get: () => o.value,
            set: i => o.value = i
        }) : t[r] = o
    }
}

function Na(e, t, n) {
    Ct(Z(e) ? e.map(r => r.bind(t.proxy)) : e.bind(t.proxy), t, n)
}

function wu(e, t, n, r) {
    let s = r.includes(".") ? ou(n, r) : () => n[r];
    if (Ce(e)) {
        const o = t[e];
        te(o) && ft(s, o)
    } else if (te(e)) ft(s, e.bind(n));
    else if (ge(e))
        if (Z(e)) e.forEach(o => wu(o, t, n, r));
        else {
            const o = te(e.handler) ? e.handler.bind(n) : t[e.handler];
            te(o) && ft(s, o, e)
        }
}

function Cu(e) {
    const t = e.type,
        {
            mixins: n,
            extends: r
        } = t,
        {
            mixins: s,
            optionsCache: o,
            config: {
                optionMergeStrategies: i
            }
        } = e.appContext,
        a = o.get(t);
    let l;
    return a ? l = a : !s.length && !n && !r ? l = t : (l = {}, s.length && s.forEach(u => Es(l, u, i, !0)), Es(l, t, i)), ge(t) && o.set(t, l), l
}

function Es(e, t, n, r = !1) {
    const {
        mixins: s,
        extends: o
    } = t;
    o && Es(e, o, n, !0), s && s.forEach(i => Es(e, i, n, !0));
    for (const i in t)
        if (!(r && i === "expose")) {
            const a = Yp[i] || n && n[i];
            e[i] = a ? a(e[i], t[i]) : t[i]
        } return e
}
const Yp = {
    data: xa,
    props: Ma,
    emits: Ma,
    methods: _r,
    computed: _r,
    beforeCreate: Xe,
    created: Xe,
    beforeMount: Xe,
    mounted: Xe,
    beforeUpdate: Xe,
    updated: Xe,
    beforeDestroy: Xe,
    beforeUnmount: Xe,
    destroyed: Xe,
    unmounted: Xe,
    activated: Xe,
    deactivated: Xe,
    errorCaptured: Xe,
    serverPrefetch: Xe,
    components: _r,
    directives: _r,
    watch: zp,
    provide: xa,
    inject: Xp
};

function xa(e, t) {
    return t ? e ? function() {
        return je(te(e) ? e.call(this, this) : e, te(t) ? t.call(this, this) : t)
    } : t : e
}

function Xp(e, t) {
    return _r(Xo(e), Xo(t))
}

function Xo(e) {
    if (Z(e)) {
        const t = {};
        for (let n = 0; n < e.length; n++) t[e[n]] = e[n];
        return t
    }
    return e
}

function Xe(e, t) {
    return e ? [...new Set([].concat(e, t))] : t
}

function _r(e, t) {
    return e ? je(Object.create(null), e, t) : t
}

function Ma(e, t) {
    return e ? Z(e) && Z(t) ? [...new Set([...e, ...t])] : je(Object.create(null), ka(e), ka(t ?? {})) : t
}

function zp(e, t) {
    if (!e) return t;
    if (!t) return e;
    const n = je(Object.create(null), e);
    for (const r in t) n[r] = Xe(e[r], t[r]);
    return n
}

function Ru() {
    return {
        app: null,
        config: {
            isNativeTag: Sc,
            performance: !1,
            globalProperties: {},
            optionMergeStrategies: {},
            errorHandler: void 0,
            warnHandler: void 0,
            compilerOptions: {}
        },
        mixins: [],
        components: {},
        directives: {},
        provides: Object.create(null),
        optionsCache: new WeakMap,
        propsCache: new WeakMap,
        emitsCache: new WeakMap
    }
}
let Jp = 0;

function Qp(e, t) {
    return function(r, s = null) {
        te(r) || (r = je({}, r)), s != null && !ge(s) && (s = null);
        const o = Ru(),
            i = new WeakSet,
            a = [];
        let l = !1;
        const u = o.app = {
            _uid: Jp++,
            _component: r,
            _props: s,
            _container: null,
            _context: o,
            _instance: null,
            version: kh,
            get config() {
                return o.config
            },
            set config(c) {},
            use(c, ...f) {
                return i.has(c) || (c && te(c.install) ? (i.add(c), c.install(u, ...f)) : te(c) && (i.add(c), c(u, ...f))), u
            },
            mixin(c) {
                return o.mixins.includes(c) || o.mixins.push(c), u
            },
            component(c, f) {
                return f ? (o.components[c] = f, u) : o.components[c]
            },
            directive(c, f) {
                return f ? (o.directives[c] = f, u) : o.directives[c]
            },
            mount(c, f, d) {
                if (!l) {
                    const p = u._ceVNode || Re(r, s);
                    return p.appContext = o, d === !0 ? d = "svg" : d === !1 && (d = void 0), f && t ? t(p, c) : e(p, c, d), l = !0, u._container = c, c.__vue_app__ = u, Zs(p.component)
                }
            },
            onUnmount(c) {
                a.push(c)
            },
            unmount() {
                l && (Ct(a, u._instance, 16), e(null, u._container), delete u._container.__vue_app__)
            },
            provide(c, f) {
                return o.provides[c] = f, u
            },
            runWithContext(c) {
                const f = An;
                An = u;
                try {
                    return c()
                } finally {
                    An = f
                }
            }
        };
        return u
    }
}
let An = null;
const Zp = (e, t) => t === "modelValue" || t === "model-value" ? e.modelModifiers : e[`${t}Modifiers`] || e[`${pt(t)}Modifiers`] || e[`${mn(t)}Modifiers`];

function eh(e, t, ...n) {
    if (e.isUnmounted) return;
    const r = e.vnode.props || ve;
    let s = n;
    const o = t.startsWith("update:"),
        i = o && Zp(r, t.slice(7));
    i && (i.trim && (s = n.map(c => Ce(c) ? c.trim() : c)), i.number && (s = n.map(Ni)));
    let a, l = r[a = fo(t)] || r[a = fo(pt(t))];
    !l && o && (l = r[a = fo(mn(t))]), l && Ct(l, e, 6, s);
    const u = r[a + "Once"];
    if (u) {
        if (!e.emitted) e.emitted = {};
        else if (e.emitted[a]) return;
        e.emitted[a] = !0, Ct(u, e, 6, s)
    }
}
const th = new WeakMap;

function Tu(e, t, n = !1) {
    const r = n ? th : t.emitsCache,
        s = r.get(e);
    if (s !== void 0) return s;
    const o = e.emits;
    let i = {},
        a = !1;
    if (!te(e)) {
        const l = u => {
            const c = Tu(u, t, !0);
            c && (a = !0, je(i, c))
        };
        !n && t.mixins.length && t.mixins.forEach(l), e.extends && l(e.extends), e.mixins && e.mixins.forEach(l)
    }
    return !o && !a ? (ge(e) && r.set(e, null), null) : (Z(o) ? o.forEach(l => i[l] = null) : je(i, o), ge(e) && r.set(e, i), i)
}

function Js(e, t) {
    return !e || !Fr(t) ? !1 : (t = t.slice(2).replace(/Once$/, ""), he(e, t[0].toLowerCase() + t.slice(1)) || he(e, mn(t)) || he(e, t))
}

function bo(e) {
    const {
        type: t,
        vnode: n,
        proxy: r,
        withProxy: s,
        propsOptions: [o],
        slots: i,
        attrs: a,
        emit: l,
        render: u,
        renderCache: c,
        props: f,
        data: d,
        setupState: p,
        ctx: E,
        inheritAttrs: _
    } = e, C = vs(e);
    let y, b;
    try {
        if (n.shapeFlag & 4) {
            const g = s || r,
                T = g;
            y = st(u.call(T, g, c, f, p, d, E)), b = a
        } else {
            const g = t;
            y = st(g.length > 1 ? g(f, {
                attrs: a,
                slots: i,
                emit: l
            }) : g(f, null)), b = t.props ? a : rh(a)
        }
    } catch (g) {
        Cr.length = 0, lr(g, e, 1), y = Re(xe)
    }
    let h = y;
    if (b && _ !== !1) {
        const g = Object.keys(b),
            {
                shapeFlag: T
            } = h;
        g.length && T & 7 && (o && g.some(Ii) && (b = sh(b, o)), h = dt(h, b, !1, !0))
    }
    return n.dirs && (h = dt(h, null, !1, !0), h.dirs = h.dirs ? h.dirs.concat(n.dirs) : n.dirs), n.transition && Jn(h, n.transition), y = h, vs(C), y
}

function nh(e, t = !0) {
    let n;
    for (let r = 0; r < e.length; r++) {
        const s = e[r];
        if (In(s)) {
            if (s.type !== xe || s.children === "v-if") {
                if (n) return;
                n = s
            }
        } else return
    }
    return n
}
const rh = e => {
        let t;
        for (const n in e)(n === "class" || n === "style" || Fr(n)) && ((t || (t = {}))[n] = e[n]);
        return t
    },
    sh = (e, t) => {
        const n = {};
        for (const r in e)(!Ii(r) || !(r.slice(9) in t)) && (n[r] = e[r]);
        return n
    };

function oh(e, t, n) {
    const {
        props: r,
        children: s,
        component: o
    } = e, {
        props: i,
        children: a,
        patchFlag: l
    } = t, u = o.emitsOptions;
    if (t.dirs || t.transition) return !0;
    if (n && l >= 0) {
        if (l & 1024) return !0;
        if (l & 16) return r ? Da(r, i, u) : !!i;
        if (l & 8) {
            const c = t.dynamicProps;
            for (let f = 0; f < c.length; f++) {
                const d = c[f];
                if (i[d] !== r[d] && !Js(u, d)) return !0
            }
        }
    } else return (s || a) && (!a || !a.$stable) ? !0 : r === i ? !1 : r ? i ? Da(r, i, u) : !0 : !!i;
    return !1
}

function Da(e, t, n) {
    const r = Object.keys(t);
    if (r.length !== Object.keys(e).length) return !0;
    for (let s = 0; s < r.length; s++) {
        const o = r[s];
        if (t[o] !== e[o] && !Js(n, o)) return !0
    }
    return !1
}

function Qs({
    vnode: e,
    parent: t
}, n) {
    for (; t;) {
        const r = t.subTree;
        if (r.suspense && r.suspense.activeBranch === e && (r.el = e.el), r === e)(e = t.vnode).el = n, t = t.parent;
        else break
    }
}
const Lu = {},
    Su = () => Object.create(Lu),
    Au = e => Object.getPrototypeOf(e) === Lu;

function ih(e, t, n, r = !1) {
    const s = {},
        o = Su();
    e.propsDefaults = Object.create(null), Pu(e, t, s, o);
    for (const i in e.propsOptions[0]) i in s || (s[i] = void 0);
    n ? e.props = r ? s : Gt(s) : e.type.props ? e.props = s : e.props = o, e.attrs = o
}

function ah(e, t, n, r) {
    const {
        props: s,
        attrs: o,
        vnode: {
            patchFlag: i
        }
    } = e, a = ue(s), [l] = e.propsOptions;
    let u = !1;
    if ((r || i > 0) && !(i & 16)) {
        if (i & 8) {
            const c = e.vnode.dynamicProps;
            for (let f = 0; f < c.length; f++) {
                let d = c[f];
                if (Js(e.emitsOptions, d)) continue;
                const p = t[d];
                if (l)
                    if (he(o, d)) p !== o[d] && (o[d] = p, u = !0);
                    else {
                        const E = pt(d);
                        s[E] = zo(l, a, E, p, e, !1)
                    }
                else p !== o[d] && (o[d] = p, u = !0)
            }
        }
    } else {
        Pu(e, t, s, o) && (u = !0);
        let c;
        for (const f in a)(!t || !he(t, f) && ((c = mn(f)) === f || !he(t, c))) && (l ? n && (n[f] !== void 0 || n[c] !== void 0) && (s[f] = zo(l, a, f, void 0, e, !0)) : delete s[f]);
        if (o !== a)
            for (const f in o)(!t || !he(t, f)) && (delete o[f], u = !0)
    }
    u && Wt(e.attrs, "set", "")
}

function Pu(e, t, n, r) {
    const [s, o] = e.propsOptions;
    let i = !1,
        a;
    if (t)
        for (let l in t) {
            if (Vn(l)) continue;
            const u = t[l];
            let c;
            s && he(s, c = pt(l)) ? !o || !o.includes(c) ? n[c] = u : (a || (a = {}))[c] = u : Js(e.emitsOptions, l) || (!(l in r) || u !== r[l]) && (r[l] = u, i = !0)
        }
    if (o) {
        const l = ue(n),
            u = a || ve;
        for (let c = 0; c < o.length; c++) {
            const f = o[c];
            n[f] = zo(s, l, f, u[f], e, !he(u, f))
        }
    }
    return i
}

function zo(e, t, n, r, s, o) {
    const i = e[n];
    if (i != null) {
        const a = he(i, "default");
        if (a && r === void 0) {
            const l = i.default;
            if (i.type !== Function && !i.skipFactory && te(l)) {
                const {
                    propsDefaults: u
                } = s;
                if (n in u) r = u[n];
                else {
                    const c = kn(s);
                    r = u[n] = l.call(null, t), c()
                }
            } else r = l;
            s.ce && s.ce._setProp(n, r)
        }
        i[0] && (o && !a ? r = !1 : i[1] && (r === "" || r === mn(n)) && (r = !0))
    }
    return r
}
const lh = new WeakMap;

function Ou(e, t, n = !1) {
    const r = n ? lh : t.propsCache,
        s = r.get(e);
    if (s) return s;
    const o = e.props,
        i = {},
        a = [];
    let l = !1;
    if (!te(e)) {
        const c = f => {
            l = !0;
            const [d, p] = Ou(f, t, !0);
            je(i, d), p && a.push(...p)
        };
        !n && t.mixins.length && t.mixins.forEach(c), e.extends && c(e.extends), e.mixins && e.mixins.forEach(c)
    }
    if (!o && !l) return ge(e) && r.set(e, Un), Un;
    if (Z(o))
        for (let c = 0; c < o.length; c++) {
            const f = pt(o[c]);
            Fa(f) && (i[f] = ve)
        } else if (o)
            for (const c in o) {
                const f = pt(c);
                if (Fa(f)) {
                    const d = o[c],
                        p = i[f] = Z(d) || te(d) ? {
                            type: d
                        } : je({}, d),
                        E = p.type;
                    let _ = !1,
                        C = !0;
                    if (Z(E))
                        for (let y = 0; y < E.length; ++y) {
                            const b = E[y],
                                h = te(b) && b.name;
                            if (h === "Boolean") {
                                _ = !0;
                                break
                            } else h === "String" && (C = !1)
                        } else _ = te(E) && E.name === "Boolean";
                    p[0] = _, p[1] = C, (_ || he(p, "default")) && a.push(f)
                }
            }
    const u = [i, a];
    return ge(e) && r.set(e, u), u
}

function Fa(e) {
    return e[0] !== "$" && !Vn(e)
}
const Gi = e => e === "_" || e === "_ctx" || e === "$stable",
    qi = e => Z(e) ? e.map(st) : [st(e)],
    ch = (e, t, n) => {
        if (t._n) return t;
        const r = ji((...s) => qi(t(...s)), n);
        return r._c = !1, r
    },
    Iu = (e, t, n) => {
        const r = e._ctx;
        for (const s in e) {
            if (Gi(s)) continue;
            const o = e[s];
            if (te(o)) t[s] = ch(s, o, r);
            else if (o != null) {
                const i = qi(o);
                t[s] = () => i
            }
        }
    },
    ku = (e, t) => {
        const n = qi(t);
        e.slots.default = () => n
    },
    Nu = (e, t, n) => {
        for (const r in t)(n || !Gi(r)) && (e[r] = t[r])
    },
    uh = (e, t, n) => {
        const r = e.slots = Su();
        if (e.vnode.shapeFlag & 32) {
            const s = t._;
            s ? (Nu(r, t, n), n && Oc(r, "_", s, !0)) : Iu(t, r)
        } else t && ku(e, t)
    },
    fh = (e, t, n) => {
        const {
            vnode: r,
            slots: s
        } = e;
        let o = !0,
            i = ve;
        if (r.shapeFlag & 32) {
            const a = t._;
            a ? n && a === 1 ? o = !1 : Nu(s, t, n) : (o = !t.$stable, Iu(t, s)), i = t
        } else t && (ku(e, t), i = {
            default: 1
        });
        if (o)
            for (const a in s) !Gi(a) && i[a] == null && delete s[a]
    },
    Ne = Hu;

function dh(e) {
    return xu(e)
}

function ph(e) {
    return xu(e, Np)
}

function xu(e, t) {
    const n = js();
    n.__VUE__ = !0;
    const {
        insert: r,
        remove: s,
        patchProp: o,
        createElement: i,
        createText: a,
        createComment: l,
        setText: u,
        setElementText: c,
        parentNode: f,
        nextSibling: d,
        setScopeId: p = Mt,
        insertStaticContent: E
    } = e, _ = (v, R, O, U = null, D = null, m = null, w = void 0, S = null, k = !!R.dynamicChildren) => {
        if (v === R) return;
        v && !_t(v, R) && (U = $(v), He(v, D, m, !0), v = null), R.patchFlag === -2 && (k = !1, R.dynamicChildren = null);
        const {
            type: M,
            ref: V,
            shapeFlag: L
        } = R;
        switch (M) {
            case dn:
                C(v, R, O, U);
                break;
            case xe:
                y(v, R, O, U);
                break;
            case wr:
                v == null && b(R, O, U, w);
                break;
            case Fe:
                x(v, R, O, U, D, m, w, S, k);
                break;
            default:
                L & 1 ? T(v, R, O, U, D, m, w, S, k) : L & 6 ? K(v, R, O, U, D, m, w, S, k) : (L & 64 || L & 128) && M.process(v, R, O, U, D, m, w, S, k, z)
        }
        V != null && D ? Kn(V, v && v.ref, m, R || v, !R) : V == null && v && v.ref != null && Kn(v.ref, null, m, v, !0)
    }, C = (v, R, O, U) => {
        if (v == null) r(R.el = a(R.children), O, U);
        else {
            const D = R.el = v.el;
            R.children !== v.children && u(D, R.children)
        }
    }, y = (v, R, O, U) => {
        v == null ? r(R.el = l(R.children || ""), O, U) : R.el = v.el
    }, b = (v, R, O, U) => {
        [v.el, v.anchor] = E(v.children, R, O, U, v.el, v.anchor)
    }, h = ({
        el: v,
        anchor: R
    }, O, U) => {
        let D;
        for (; v && v !== R;) D = d(v), r(v, O, U), v = D;
        r(R, O, U)
    }, g = ({
        el: v,
        anchor: R
    }) => {
        let O;
        for (; v && v !== R;) O = d(v), s(v), v = O;
        s(R)
    }, T = (v, R, O, U, D, m, w, S, k) => {
        if (R.type === "svg" ? w = "svg" : R.type === "math" && (w = "mathml"), v == null) A(R, O, U, D, m, w, S, k);
        else {
            const M = v.el && v.el._isVueCE ? v.el : null;
            try {
                M && M._beginPatch(), F(v, R, D, m, w, S, k)
            } finally {
                M && M._endPatch()
            }
        }
    }, A = (v, R, O, U, D, m, w, S) => {
        let k, M;
        const {
            props: V,
            shapeFlag: L,
            transition: I,
            dirs: W
        } = v;
        if (k = v.el = i(v.type, m, V && V.is, V), L & 8 ? c(k, v.children) : L & 16 && H(v.children, k, null, U, D, Eo(v, m), w, S), W && Nt(v, null, U, "created"), P(k, v, v.scopeId, w, U), V) {
            for (const ie in V) ie !== "value" && !Vn(ie) && o(k, ie, null, V[ie], m, U);
            "value" in V && o(k, "value", null, V.value, m), (M = V.onVnodeBeforeMount) && Ze(M, U, v)
        }
        W && Nt(v, null, U, "beforeMount");
        const Q = Mu(D, I);
        Q && I.beforeEnter(k), r(k, R, O), ((M = V && V.onVnodeMounted) || Q || W) && Ne(() => {
            M && Ze(M, U, v), Q && I.enter(k), W && Nt(v, null, U, "mounted")
        }, D)
    }, P = (v, R, O, U, D) => {
        if (O && p(v, O), U)
            for (let m = 0; m < U.length; m++) p(v, U[m]);
        if (D) {
            let m = D.subTree;
            if (R === m || Cs(m.type) && (m.ssContent === R || m.ssFallback === R)) {
                const w = D.vnode;
                P(v, w, w.scopeId, w.slotScopeIds, D.parent)
            }
        }
    }, H = (v, R, O, U, D, m, w, S, k = 0) => {
        for (let M = k; M < v.length; M++) {
            const V = v[M] = S ? on(v[M]) : st(v[M]);
            _(null, V, R, O, U, D, m, w, S)
        }
    }, F = (v, R, O, U, D, m, w) => {
        const S = R.el = v.el;
        let {
            patchFlag: k,
            dynamicChildren: M,
            dirs: V
        } = R;
        k |= v.patchFlag & 16;
        const L = v.props || ve,
            I = R.props || ve;
        let W;
        if (O && bn(O, !1), (W = I.onVnodeBeforeUpdate) && Ze(W, O, R, v), V && Nt(R, v, O, "beforeUpdate"), O && bn(O, !0), (L.innerHTML && I.innerHTML == null || L.textContent && I.textContent == null) && c(S, ""), M ? N(v.dynamicChildren, M, S, O, U, Eo(R, D), m) : w || Y(v, R, S, null, O, U, Eo(R, D), m, !1), k > 0) {
            if (k & 16) j(S, L, I, O, D);
            else if (k & 2 && L.class !== I.class && o(S, "class", null, I.class, D), k & 4 && o(S, "style", L.style, I.style, D), k & 8) {
                const Q = R.dynamicProps;
                for (let ie = 0; ie < Q.length; ie++) {
                    const ae = Q[ie],
                        ke = L[ae],
                        Ue = I[ae];
                    (Ue !== ke || ae === "value") && o(S, ae, ke, Ue, D, O)
                }
            }
            k & 1 && v.children !== R.children && c(S, R.children)
        } else !w && M == null && j(S, L, I, O, D);
        ((W = I.onVnodeUpdated) || V) && Ne(() => {
            W && Ze(W, O, R, v), V && Nt(R, v, O, "updated")
        }, U)
    }, N = (v, R, O, U, D, m, w) => {
        for (let S = 0; S < R.length; S++) {
            const k = v[S],
                M = R[S],
                V = k.el && (k.type === Fe || !_t(k, M) || k.shapeFlag & 198) ? f(k.el) : O;
            _(k, M, V, null, U, D, m, w, !0)
        }
    }, j = (v, R, O, U, D) => {
        if (R !== O) {
            if (R !== ve)
                for (const m in R) !Vn(m) && !(m in O) && o(v, m, R[m], null, D, U);
            for (const m in O) {
                if (Vn(m)) continue;
                const w = O[m],
                    S = R[m];
                w !== S && m !== "value" && o(v, m, S, w, D, U)
            }
            "value" in O && o(v, "value", R.value, O.value, D)
        }
    }, x = (v, R, O, U, D, m, w, S, k) => {
        const M = R.el = v ? v.el : a(""),
            V = R.anchor = v ? v.anchor : a("");
        let {
            patchFlag: L,
            dynamicChildren: I,
            slotScopeIds: W
        } = R;
        W && (S = S ? S.concat(W) : W), v == null ? (r(M, O, U), r(V, O, U), H(R.children || [], O, V, D, m, w, S, k)) : L > 0 && L & 64 && I && v.dynamicChildren && v.dynamicChildren.length === I.length ? (N(v.dynamicChildren, I, O, D, m, w, S), (R.key != null || D && R === D.subTree) && Yi(v, R, !0)) : Y(v, R, O, V, D, m, w, S, k)
    }, K = (v, R, O, U, D, m, w, S, k) => {
        R.slotScopeIds = S, v == null ? R.shapeFlag & 512 ? D.ctx.activate(R, O, U, w, k) : ne(R, O, U, D, m, w, k) : ce(v, R, k)
    }, ne = (v, R, O, U, D, m, w) => {
        const S = v.component = Lh(v, U, D);
        if (Ur(v) && (S.ctx.renderer = z), Sh(S, !1, w), S.asyncDep) {
            if (D && D.registerDep(S, X, w), !v.el) {
                const k = S.subTree = Re(xe);
                y(null, k, R, O), v.placeholder = k.el
            }
        } else X(S, v, R, O, D, m, w)
    }, ce = (v, R, O) => {
        const U = R.component = v.component;
        if (oh(v, R, O))
            if (U.asyncDep && !U.asyncResolved) {
                ee(U, R, O);
                return
            } else U.next = R, U.update();
        else R.el = v.el, U.vnode = R
    }, X = (v, R, O, U, D, m, w) => {
        const S = () => {
            if (v.isMounted) {
                let {
                    next: L,
                    bu: I,
                    u: W,
                    parent: Q,
                    vnode: ie
                } = v;
                {
                    const nt = Du(v);
                    if (nt) {
                        L && (L.el = ie.el, ee(v, L, w)), nt.asyncDep.then(() => {
                            v.isUnmounted || S()
                        });
                        return
                    }
                }
                let ae = L,
                    ke;
                bn(v, !1), L ? (L.el = ie.el, ee(v, L, w)) : L = ie, I && Bn(I), (ke = L.props && L.props.onVnodeBeforeUpdate) && Ze(ke, Q, L, ie), bn(v, !0);
                const Ue = bo(v),
                    at = v.subTree;
                v.subTree = Ue, _(at, Ue, f(at.el), $(at), v, D, m), L.el = Ue.el, ae === null && Qs(v, Ue.el), W && Ne(W, D), (ke = L.props && L.props.onVnodeUpdated) && Ne(() => Ze(ke, Q, L, ie), D)
            } else {
                let L;
                const {
                    el: I,
                    props: W
                } = R, {
                    bm: Q,
                    m: ie,
                    parent: ae,
                    root: ke,
                    type: Ue
                } = v, at = Xt(R);
                if (bn(v, !1), Q && Bn(Q), !at && (L = W && W.onVnodeBeforeMount) && Ze(L, ae, R), bn(v, !0), I && _e) {
                    const nt = () => {
                        v.subTree = bo(v), _e(I, v.subTree, v, D, null)
                    };
                    at && Ue.__asyncHydrate ? Ue.__asyncHydrate(I, v, nt) : nt()
                } else {
                    ke.ce && ke.ce._def.shadowRoot !== !1 && ke.ce._injectChildStyle(Ue);
                    const nt = v.subTree = bo(v);
                    _(null, nt, O, U, v, D, m), R.el = nt.el
                }
                if (ie && Ne(ie, D), !at && (L = W && W.onVnodeMounted)) {
                    const nt = R;
                    Ne(() => Ze(L, ae, nt), D)
                }(R.shapeFlag & 256 || ae && Xt(ae.vnode) && ae.vnode.shapeFlag & 256) && v.a && Ne(v.a, D), v.isMounted = !0, R = O = U = null
            }
        };
        v.scope.on();
        const k = v.effect = new Fc(S);
        v.scope.off();
        const M = v.update = k.run.bind(k),
            V = v.job = k.runIfDirty.bind(k);
        V.i = v, V.id = v.uid, k.scheduler = () => Ui(V), bn(v, !0), M()
    }, ee = (v, R, O) => {
        R.component = v;
        const U = v.vnode.props;
        v.vnode = R, v.next = null, ah(v, R.props, U, O), fh(v, R.children, O), Jt(), Ca(v), Qt()
    }, Y = (v, R, O, U, D, m, w, S, k = !1) => {
        const M = v && v.children,
            V = v ? v.shapeFlag : 0,
            L = R.children,
            {
                patchFlag: I,
                shapeFlag: W
            } = R;
        if (I > 0) {
            if (I & 128) {
                tt(M, L, O, U, D, m, w, S, k);
                return
            } else if (I & 256) {
                se(M, L, O, U, D, m, w, S, k);
                return
            }
        }
        W & 8 ? (V & 16 && We(M, D, m), L !== M && c(O, L)) : V & 16 ? W & 16 ? tt(M, L, O, U, D, m, w, S, k) : We(M, D, m, !0) : (V & 8 && c(O, ""), W & 16 && H(L, O, U, D, m, w, S, k))
    }, se = (v, R, O, U, D, m, w, S, k) => {
        v = v || Un, R = R || Un;
        const M = v.length,
            V = R.length,
            L = Math.min(M, V);
        let I;
        for (I = 0; I < L; I++) {
            const W = R[I] = k ? on(R[I]) : st(R[I]);
            _(v[I], W, O, null, D, m, w, S, k)
        }
        M > V ? We(v, D, m, !0, !1, L) : H(R, O, U, D, m, w, S, k, L)
    }, tt = (v, R, O, U, D, m, w, S, k) => {
        let M = 0;
        const V = R.length;
        let L = v.length - 1,
            I = V - 1;
        for (; M <= L && M <= I;) {
            const W = v[M],
                Q = R[M] = k ? on(R[M]) : st(R[M]);
            if (_t(W, Q)) _(W, Q, O, null, D, m, w, S, k);
            else break;
            M++
        }
        for (; M <= L && M <= I;) {
            const W = v[L],
                Q = R[I] = k ? on(R[I]) : st(R[I]);
            if (_t(W, Q)) _(W, Q, O, null, D, m, w, S, k);
            else break;
            L--, I--
        }
        if (M > L) {
            if (M <= I) {
                const W = I + 1,
                    Q = W < V ? R[W].el : U;
                for (; M <= I;) _(null, R[M] = k ? on(R[M]) : st(R[M]), O, Q, D, m, w, S, k), M++
            }
        } else if (M > I)
            for (; M <= L;) He(v[M], D, m, !0), M++;
        else {
            const W = M,
                Q = M,
                ie = new Map;
            for (M = Q; M <= I; M++) {
                const rt = R[M] = k ? on(R[M]) : st(R[M]);
                rt.key != null && ie.set(rt.key, M)
            }
            let ae, ke = 0;
            const Ue = I - Q + 1;
            let at = !1,
                nt = 0;
            const cr = new Array(Ue);
            for (M = 0; M < Ue; M++) cr[M] = 0;
            for (M = W; M <= L; M++) {
                const rt = v[M];
                if (ke >= Ue) {
                    He(rt, D, m, !0);
                    continue
                }
                let Pt;
                if (rt.key != null) Pt = ie.get(rt.key);
                else
                    for (ae = Q; ae <= I; ae++)
                        if (cr[ae - Q] === 0 && _t(rt, R[ae])) {
                            Pt = ae;
                            break
                        } Pt === void 0 ? He(rt, D, m, !0) : (cr[Pt - Q] = M + 1, Pt >= nt ? nt = Pt : at = !0, _(rt, R[Pt], O, null, D, m, w, S, k), ke++)
            }
            const ga = at ? hh(cr) : Un;
            for (ae = ga.length - 1, M = Ue - 1; M >= 0; M--) {
                const rt = Q + M,
                    Pt = R[rt],
                    _a = R[rt + 1],
                    ya = rt + 1 < V ? _a.el || Fu(_a) : U;
                cr[M] === 0 ? _(null, Pt, O, ya, D, m, w, S, k) : at && (ae < 0 || M !== ga[ae] ? Ye(Pt, O, ya, 2) : ae--)
            }
        }
    }, Ye = (v, R, O, U, D = null) => {
        const {
            el: m,
            type: w,
            transition: S,
            children: k,
            shapeFlag: M
        } = v;
        if (M & 6) {
            Ye(v.component.subTree, R, O, U);
            return
        }
        if (M & 128) {
            v.suspense.move(R, O, U);
            return
        }
        if (M & 64) {
            w.move(v, R, O, z);
            return
        }
        if (w === Fe) {
            r(m, R, O);
            for (let L = 0; L < k.length; L++) Ye(k[L], R, O, U);
            r(v.anchor, R, O);
            return
        }
        if (w === wr) {
            h(v, R, O);
            return
        }
        if (U !== 2 && M & 1 && S)
            if (U === 0) S.beforeEnter(m), r(m, R, O), Ne(() => S.enter(m), D);
            else {
                const {
                    leave: L,
                    delayLeave: I,
                    afterLeave: W
                } = S, Q = () => {
                    v.ctx.isUnmounted ? s(m) : r(m, R, O)
                }, ie = () => {
                    m._isLeaving && m[Bt](!0), L(m, () => {
                        Q(), W && W()
                    })
                };
                I ? I(m, Q, ie) : ie()
            }
        else r(m, R, O)
    }, He = (v, R, O, U = !1, D = !1) => {
        const {
            type: m,
            props: w,
            ref: S,
            children: k,
            dynamicChildren: M,
            shapeFlag: V,
            patchFlag: L,
            dirs: I,
            cacheIndex: W
        } = v;
        if (L === -2 && (D = !1), S != null && (Jt(), Kn(S, null, O, v, !0), Qt()), W != null && (R.renderCache[W] = void 0), V & 256) {
            R.ctx.deactivate(v);
            return
        }
        const Q = V & 1 && I,
            ie = !Xt(v);
        let ae;
        if (ie && (ae = w && w.onVnodeBeforeUnmount) && Ze(ae, R, v), V & 6) At(v.component, O, U);
        else {
            if (V & 128) {
                v.suspense.unmount(O, U);
                return
            }
            Q && Nt(v, null, R, "beforeUnmount"), V & 64 ? v.type.remove(v, R, O, z, U) : M && !M.hasOnce && (m !== Fe || L > 0 && L & 64) ? We(M, R, O, !1, !0) : (m === Fe && L & 384 || !D && V & 16) && We(k, R, O), U && Lt(v)
        }(ie && (ae = w && w.onVnodeUnmounted) || Q) && Ne(() => {
            ae && Ze(ae, R, v), Q && Nt(v, null, R, "unmounted")
        }, O)
    }, Lt = v => {
        const {
            type: R,
            el: O,
            anchor: U,
            transition: D
        } = v;
        if (R === Fe) {
            St(O, U);
            return
        }
        if (R === wr) {
            g(v);
            return
        }
        const m = () => {
            s(O), D && !D.persisted && D.afterLeave && D.afterLeave()
        };
        if (v.shapeFlag & 1 && D && !D.persisted) {
            const {
                leave: w,
                delayLeave: S
            } = D, k = () => w(O, m);
            S ? S(v.el, m, k) : k()
        } else m()
    }, St = (v, R) => {
        let O;
        for (; v !== R;) O = d(v), s(v), v = O;
        s(R)
    }, At = (v, R, O) => {
        const {
            bum: U,
            scope: D,
            job: m,
            subTree: w,
            um: S,
            m: k,
            a: M
        } = v;
        ws(k), ws(M), U && Bn(U), D.stop(), m && (m.flags |= 8, He(w, v, R, O)), S && Ne(S, R), Ne(() => {
            v.isUnmounted = !0
        }, R)
    }, We = (v, R, O, U = !1, D = !1, m = 0) => {
        for (let w = m; w < v.length; w++) He(v[w], R, O, U, D)
    }, $ = v => {
        if (v.shapeFlag & 6) return $(v.component.subTree);
        if (v.shapeFlag & 128) return v.suspense.next();
        const R = d(v.anchor || v.el),
            O = R && R[iu];
        return O ? d(O) : R
    };
    let q = !1;
    const B = (v, R, O) => {
            let U;
            v == null ? R._vnode && (He(R._vnode, null, null, !0), U = R._vnode.component) : _(R._vnode || null, v, R, null, null, null, O), R._vnode = v, q || (q = !0, Ca(U), ys(), q = !1)
        },
        z = {
            p: _,
            um: He,
            m: Ye,
            r: Lt,
            mt: ne,
            mc: H,
            pc: Y,
            pbc: N,
            n: $,
            o: e
        };
    let re, _e;
    return t && ([re, _e] = t(z)), {
        render: B,
        hydrate: re,
        createApp: Qp(B, re)
    }
}

function Eo({
    type: e,
    props: t
}, n) {
    return n === "svg" && e === "foreignObject" || n === "mathml" && e === "annotation-xml" && t && t.encoding && t.encoding.includes("html") ? void 0 : n
}

function bn({
    effect: e,
    job: t
}, n) {
    n ? (e.flags |= 32, t.flags |= 4) : (e.flags &= -33, t.flags &= -5)
}

function Mu(e, t) {
    return (!e || e && !e.pendingBranch) && t && !t.persisted
}

function Yi(e, t, n = !1) {
    const r = e.children,
        s = t.children;
    if (Z(r) && Z(s))
        for (let o = 0; o < r.length; o++) {
            const i = r[o];
            let a = s[o];
            a.shapeFlag & 1 && !a.dynamicChildren && ((a.patchFlag <= 0 || a.patchFlag === 32) && (a = s[o] = on(s[o]), a.el = i.el), !n && a.patchFlag !== -2 && Yi(i, a)), a.type === dn && (a.patchFlag !== -1 ? a.el = i.el : a.__elIndex = o + (e.type === Fe ? 1 : 0)), a.type === xe && !a.el && (a.el = i.el)
        }
}

function hh(e) {
    const t = e.slice(),
        n = [0];
    let r, s, o, i, a;
    const l = e.length;
    for (r = 0; r < l; r++) {
        const u = e[r];
        if (u !== 0) {
            if (s = n[n.length - 1], e[s] < u) {
                t[r] = s, n.push(r);
                continue
            }
            for (o = 0, i = n.length - 1; o < i;) a = o + i >> 1, e[n[a]] < u ? o = a + 1 : i = a;
            u < e[n[o]] && (o > 0 && (t[r] = n[o - 1]), n[o] = r)
        }
    }
    for (o = n.length, i = n[o - 1]; o-- > 0;) n[o] = i, i = t[i];
    return n
}

function Du(e) {
    const t = e.subTree.component;
    if (t) return t.asyncDep && !t.asyncResolved ? t : Du(t)
}

function ws(e) {
    if (e)
        for (let t = 0; t < e.length; t++) e[t].flags |= 8
}

function Fu(e) {
    if (e.placeholder) return e.placeholder;
    const t = e.component;
    return t ? Fu(t.subTree) : null
}
const Cs = e => e.__isSuspense;
let Jo = 0;
const mh = {
        name: "Suspense",
        __isSuspense: !0,
        process(e, t, n, r, s, o, i, a, l, u) {
            if (e == null) gh(t, n, r, s, o, i, a, l, u);
            else {
                if (o && o.deps > 0 && !e.suspense.isInFallback) {
                    t.suspense = e.suspense, t.suspense.vnode = t, t.el = e.el;
                    return
                }
                _h(e, t, n, r, s, i, a, l, u)
            }
        },
        hydrate: yh,
        normalize: vh
    },
    Xi = mh;

function Pr(e, t) {
    const n = e.props && e.props[t];
    te(n) && n()
}

function gh(e, t, n, r, s, o, i, a, l) {
    const {
        p: u,
        o: {
            createElement: c
        }
    } = l, f = c("div"), d = e.suspense = $u(e, s, r, t, f, n, o, i, a, l);
    u(null, d.pendingBranch = e.ssContent, f, null, r, d, o, i), d.deps > 0 ? (Pr(e, "onPending"), Pr(e, "onFallback"), u(null, e.ssFallback, t, n, r, null, o, i), Gn(d, e.ssFallback)) : d.resolve(!1, !0)
}

function _h(e, t, n, r, s, o, i, a, {
    p: l,
    um: u,
    o: {
        createElement: c
    }
}) {
    const f = t.suspense = e.suspense;
    f.vnode = t, t.el = e.el;
    const d = t.ssContent,
        p = t.ssFallback,
        {
            activeBranch: E,
            pendingBranch: _,
            isInFallback: C,
            isHydrating: y
        } = f;
    if (_) f.pendingBranch = d, _t(_, d) ? (l(_, d, f.hiddenContainer, null, s, f, o, i, a), f.deps <= 0 ? f.resolve() : C && (y || (l(E, p, n, r, s, null, o, i, a), Gn(f, p)))) : (f.pendingId = Jo++, y ? (f.isHydrating = !1, f.activeBranch = _) : u(_, s, f), f.deps = 0, f.effects.length = 0, f.hiddenContainer = c("div"), C ? (l(null, d, f.hiddenContainer, null, s, f, o, i, a), f.deps <= 0 ? f.resolve() : (l(E, p, n, r, s, null, o, i, a), Gn(f, p))) : E && _t(E, d) ? (l(E, d, n, r, s, f, o, i, a), f.resolve(!0)) : (l(null, d, f.hiddenContainer, null, s, f, o, i, a), f.deps <= 0 && f.resolve()));
    else if (E && _t(E, d)) l(E, d, n, r, s, f, o, i, a), Gn(f, d);
    else if (Pr(t, "onPending"), f.pendingBranch = d, d.shapeFlag & 512 ? f.pendingId = d.component.suspenseId : f.pendingId = Jo++, l(null, d, f.hiddenContainer, null, s, f, o, i, a), f.deps <= 0) f.resolve();
    else {
        const {
            timeout: b,
            pendingId: h
        } = f;
        b > 0 ? setTimeout(() => {
            f.pendingId === h && f.fallback(p)
        }, b) : b === 0 && f.fallback(p)
    }
}

function $u(e, t, n, r, s, o, i, a, l, u, c = !1) {
    const {
        p: f,
        m: d,
        um: p,
        n: E,
        o: {
            parentNode: _,
            remove: C
        }
    } = u;
    let y;
    const b = bh(e);
    b && t && t.pendingBranch && (y = t.pendingId, t.deps++);
    const h = e.props ? Ic(e.props.timeout) : void 0,
        g = o,
        T = {
            vnode: e,
            parent: t,
            parentComponent: n,
            namespace: i,
            container: r,
            hiddenContainer: s,
            deps: 0,
            pendingId: Jo++,
            timeout: typeof h == "number" ? h : -1,
            activeBranch: null,
            pendingBranch: null,
            isInFallback: !c,
            isHydrating: c,
            isUnmounted: !1,
            effects: [],
            resolve(A = !1, P = !1) {
                const {
                    vnode: H,
                    activeBranch: F,
                    pendingBranch: N,
                    pendingId: j,
                    effects: x,
                    parentComponent: K,
                    container: ne,
                    isInFallback: ce
                } = T;
                let X = !1;
                T.isHydrating ? T.isHydrating = !1 : A || (X = F && N.transition && N.transition.mode === "out-in", X && (F.transition.afterLeave = () => {
                    j === T.pendingId && (d(N, ne, o === g ? E(F) : o, 0), Bo(x), ce && H.ssFallback && (H.ssFallback.el = null))
                }), F && (_(F.el) === ne && (o = E(F)), p(F, K, T, !0), !X && ce && H.ssFallback && Ne(() => H.ssFallback.el = null, T)), X || d(N, ne, o, 0)), Gn(T, N), T.pendingBranch = null, T.isInFallback = !1;
                let ee = T.parent,
                    Y = !1;
                for (; ee;) {
                    if (ee.pendingBranch) {
                        ee.effects.push(...x), Y = !0;
                        break
                    }
                    ee = ee.parent
                }!Y && !X && Bo(x), T.effects = [], b && t && t.pendingBranch && y === t.pendingId && (t.deps--, t.deps === 0 && !P && t.resolve()), Pr(H, "onResolve")
            },
            fallback(A) {
                if (!T.pendingBranch) return;
                const {
                    vnode: P,
                    activeBranch: H,
                    parentComponent: F,
                    container: N,
                    namespace: j
                } = T;
                Pr(P, "onFallback");
                const x = E(H),
                    K = () => {
                        T.isInFallback && (f(null, A, N, x, F, null, j, a, l), Gn(T, A))
                    },
                    ne = A.transition && A.transition.mode === "out-in";
                ne && (H.transition.afterLeave = K), T.isInFallback = !0, p(H, F, null, !0), ne || K()
            },
            move(A, P, H) {
                T.activeBranch && d(T.activeBranch, A, P, H), T.container = A
            },
            next() {
                return T.activeBranch && E(T.activeBranch)
            },
            registerDep(A, P, H) {
                const F = !!T.pendingBranch;
                F && T.deps++;
                const N = A.vnode.el;
                A.asyncDep.catch(j => {
                    lr(j, A, 0)
                }).then(j => {
                    if (A.isUnmounted || T.isUnmounted || T.pendingId !== A.suspenseId) return;
                    A.asyncResolved = !0;
                    const {
                        vnode: x
                    } = A;
                    ei(A, j), N && (x.el = N);
                    const K = !N && A.subTree.el;
                    P(A, x, _(N || A.subTree.el), N ? null : E(A.subTree), T, i, H), K && (x.placeholder = null, C(K)), Qs(A, x.el), F && --T.deps === 0 && T.resolve()
                })
            },
            unmount(A, P) {
                T.isUnmounted = !0, T.activeBranch && p(T.activeBranch, n, A, P), T.pendingBranch && p(T.pendingBranch, n, A, P)
            }
        };
    return T
}

function yh(e, t, n, r, s, o, i, a, l) {
    const u = t.suspense = $u(t, r, n, e.parentNode, document.createElement("div"), null, s, o, i, a, !0),
        c = l(e, u.pendingBranch = t.ssContent, n, u, o, i);
    return u.deps === 0 && u.resolve(!1, !0), c
}

function vh(e) {
    const {
        shapeFlag: t,
        children: n
    } = e, r = t & 32;
    e.ssContent = $a(r ? n.default : n), e.ssFallback = r ? $a(n.fallback) : Re(xe)
}

function $a(e) {
    let t;
    if (te(e)) {
        const n = Zn && e._c;
        n && (e._d = !1, ut()), e = e(), n && (e._d = !0, t = et, Uu())
    }
    return Z(e) && (e = nh(e)), e = st(e), t && !e.dynamicChildren && (e.dynamicChildren = t.filter(n => n !== e)), e
}

function Hu(e, t) {
    t && t.pendingBranch ? Z(e) ? t.effects.push(...e) : t.effects.push(e) : Bo(e)
}

function Gn(e, t) {
    e.activeBranch = t;
    const {
        vnode: n,
        parentComponent: r
    } = e;
    let s = t.el;
    for (; !s && t.component;) t = t.component.subTree, s = t.el;
    n.el = s, r && r.subTree === n && (r.vnode.el = s, Qs(r, s))
}

function bh(e) {
    const t = e.props && e.props.suspensible;
    return t != null && t !== !1
}
const Fe = Symbol.for("v-fgt"),
    dn = Symbol.for("v-txt"),
    xe = Symbol.for("v-cmt"),
    wr = Symbol.for("v-stc"),
    Cr = [];
let et = null;

function ut(e = !1) {
    Cr.push(et = e ? null : [])
}

function Uu() {
    Cr.pop(), et = Cr[Cr.length - 1] || null
}
let Zn = 1;

function Rs(e, t = !1) {
    Zn += e, e < 0 && et && t && (et.hasOnce = !0)
}

function ju(e) {
    return e.dynamicChildren = Zn > 0 ? et || Un : null, Uu(), Zn > 0 && et && et.push(e), e
}

function Eh(e, t, n, r, s, o) {
    return ju(Bu(e, t, n, r, s, o, !0))
}

function xt(e, t, n, r, s) {
    return ju(Re(e, t, n, r, s, !0))
}

function In(e) {
    return e ? e.__v_isVNode === !0 : !1
}

function _t(e, t) {
    return e.type === t.type && e.key === t.key
}
const Vu = ({
        key: e
    }) => e ?? null,
    ds = ({
        ref: e,
        ref_key: t,
        ref_for: n
    }) => (typeof e == "number" && (e = "" + e), e != null ? Ce(e) || Se(e) || te(e) ? {
        i: Be,
        r: e,
        k: t,
        f: !!n
    } : e : null);

function Bu(e, t = null, n = null, r = 0, s = null, o = e === Fe ? 0 : 1, i = !1, a = !1) {
    const l = {
        __v_isVNode: !0,
        __v_skip: !0,
        type: e,
        props: t,
        key: t && Vu(t),
        ref: t && ds(t),
        scopeId: su,
        slotScopeIds: null,
        children: n,
        component: null,
        suspense: null,
        ssContent: null,
        ssFallback: null,
        dirs: null,
        transition: null,
        el: null,
        anchor: null,
        target: null,
        targetStart: null,
        targetAnchor: null,
        staticCount: 0,
        shapeFlag: o,
        patchFlag: r,
        dynamicProps: s,
        dynamicChildren: null,
        appContext: null,
        ctx: Be
    };
    return a ? (zi(l, n), o & 128 && e.normalize(l)) : n && (l.shapeFlag |= Ce(n) ? 8 : 16), Zn > 0 && !i && et && (l.patchFlag > 0 || o & 6) && l.patchFlag !== 32 && et.push(l), l
}
const Re = wh;

function wh(e, t = null, n = null, r = 0, s = null, o = !1) {
    if ((!e || e === vu) && (e = xe), In(e)) {
        const a = dt(e, t, !0);
        return n && zi(a, n), Zn > 0 && !o && et && (a.shapeFlag & 6 ? et[et.indexOf(e)] = a : et.push(a)), a.patchFlag = -2, a
    }
    if (Ih(e) && (e = e.__vccOpts), t) {
        t = Wu(t);
        let {
            class: a,
            style: l
        } = t;
        a && !Ce(a) && (t.class = Bs(a)), ge(l) && (qs(l) && !Z(l) && (l = je({}, l)), t.style = Vs(l))
    }
    const i = Ce(e) ? 1 : Cs(e) ? 128 : au(e) ? 64 : ge(e) ? 4 : te(e) ? 2 : 0;
    return Bu(e, t, n, r, s, i, o, !0)
}

function Wu(e) {
    return e ? qs(e) || Au(e) ? je({}, e) : e : null
}

function dt(e, t, n = !1, r = !1) {
    const {
        props: s,
        ref: o,
        patchFlag: i,
        children: a,
        transition: l
    } = e, u = t ? Gu(s || {}, t) : s, c = {
        __v_isVNode: !0,
        __v_skip: !0,
        type: e.type,
        props: u,
        key: u && Vu(u),
        ref: t && t.ref ? n && o ? Z(o) ? o.concat(ds(t)) : [o, ds(t)] : ds(t) : o,
        scopeId: e.scopeId,
        slotScopeIds: e.slotScopeIds,
        children: a,
        target: e.target,
        targetStart: e.targetStart,
        targetAnchor: e.targetAnchor,
        staticCount: e.staticCount,
        shapeFlag: e.shapeFlag,
        patchFlag: t && e.type !== Fe ? i === -1 ? 16 : i | 16 : i,
        dynamicProps: e.dynamicProps,
        dynamicChildren: e.dynamicChildren,
        appContext: e.appContext,
        dirs: e.dirs,
        transition: l,
        component: e.component,
        suspense: e.suspense,
        ssContent: e.ssContent && dt(e.ssContent),
        ssFallback: e.ssFallback && dt(e.ssFallback),
        placeholder: e.placeholder,
        el: e.el,
        anchor: e.anchor,
        ctx: e.ctx,
        ce: e.ce
    };
    return l && r && Jn(c, l.clone(c)), c
}

function Ku(e = " ", t = 0) {
    return Re(dn, null, e, t)
}

function Ch(e, t) {
    const n = Re(wr, null, e);
    return n.staticCount = t, n
}

function qw(e = "", t = !1) {
    return t ? (ut(), xt(xe, null, e)) : Re(xe, null, e)
}

function st(e) {
    return e == null || typeof e == "boolean" ? Re(xe) : Z(e) ? Re(Fe, null, e.slice()) : In(e) ? on(e) : Re(dn, null, String(e))
}

function on(e) {
    return e.el === null && e.patchFlag !== -1 || e.memo ? e : dt(e)
}

function zi(e, t) {
    let n = 0;
    const {
        shapeFlag: r
    } = e;
    if (t == null) t = null;
    else if (Z(t)) n = 16;
    else if (typeof t == "object")
        if (r & 65) {
            const s = t.default;
            s && (s._c && (s._d = !1), zi(e, s()), s._c && (s._d = !0));
            return
        } else {
            n = 32;
            const s = t._;
            !s && !Au(t) ? t._ctx = Be : s === 3 && Be && (Be.slots._ === 1 ? t._ = 1 : (t._ = 2, e.patchFlag |= 1024))
        }
    else te(t) ? (t = {
        default: t,
        _ctx: Be
    }, n = 32) : (t = String(t), r & 64 ? (n = 16, t = [Ku(t)]) : n = 8);
    e.children = t, e.shapeFlag |= n
}

function Gu(...e) {
    const t = {};
    for (let n = 0; n < e.length; n++) {
        const r = e[n];
        for (const s in r)
            if (s === "class") t.class !== r.class && (t.class = Bs([t.class, r.class]));
            else if (s === "style") t.style = Vs([t.style, r.style]);
        else if (Fr(s)) {
            const o = t[s],
                i = r[s];
            i && o !== i && !(Z(o) && o.includes(i)) && (t[s] = o ? [].concat(o, i) : i)
        } else s !== "" && (t[s] = r[s])
    }
    return t
}

function Ze(e, t, n, r = null) {
    Ct(e, t, 7, [n, r])
}
const Rh = Ru();
let Th = 0;

function Lh(e, t, n) {
    const r = e.type,
        s = (t ? t.appContext : e.appContext) || Rh,
        o = {
            uid: Th++,
            vnode: e,
            type: r,
            parent: t,
            appContext: s,
            root: null,
            next: null,
            subTree: null,
            effect: null,
            update: null,
            job: null,
            scope: new Dc(!0),
            render: null,
            proxy: null,
            exposed: null,
            exposeProxy: null,
            withProxy: null,
            provides: t ? t.provides : Object.create(s.provides),
            ids: t ? t.ids : ["", 0, 0],
            accessCache: null,
            renderCache: [],
            components: null,
            directives: null,
            propsOptions: Ou(r, s),
            emitsOptions: Tu(r, s),
            emit: null,
            emitted: null,
            propsDefaults: ve,
            inheritAttrs: r.inheritAttrs,
            ctx: ve,
            data: ve,
            props: ve,
            attrs: ve,
            slots: ve,
            refs: ve,
            setupState: ve,
            setupContext: null,
            suspense: n,
            suspenseId: n ? n.pendingId : 0,
            asyncDep: null,
            asyncResolved: !1,
            isMounted: !1,
            isUnmounted: !1,
            isDeactivated: !1,
            bc: null,
            c: null,
            bm: null,
            m: null,
            bu: null,
            u: null,
            um: null,
            bum: null,
            da: null,
            a: null,
            rtg: null,
            rtc: null,
            ec: null,
            sp: null
        };
    return o.ctx = {
        _: o
    }, o.root = t ? t.root : o, o.emit = eh.bind(null, o), e.ce && e.ce(o), o
}
let Ve = null;
const en = () => Ve || Be;
let Ts, Qo;
{
    const e = js(),
        t = (n, r) => {
            let s;
            return (s = e[n]) || (s = e[n] = []), s.push(r), o => {
                s.length > 1 ? s.forEach(i => i(o)) : s[0](o)
            }
        };
    Ts = t("__VUE_INSTANCE_SETTERS__", n => Ve = n), Qo = t("__VUE_SSR_SETTERS__", n => er = n)
}
const kn = e => {
        const t = Ve;
        return Ts(e), e.scope.on(), () => {
            e.scope.off(), Ts(t)
        }
    },
    Zo = () => {
        Ve && Ve.scope.off(), Ts(null)
    };

function qu(e) {
    return e.vnode.shapeFlag & 4
}
let er = !1;

function Sh(e, t = !1, n = !1) {
    t && Qo(t);
    const {
        props: r,
        children: s
    } = e.vnode, o = qu(e);
    ih(e, r, o, t), uh(e, s, n || t);
    const i = o ? Ah(e, t) : void 0;
    return t && Qo(!1), i
}

function Ah(e, t) {
    const n = e.type;
    e.accessCache = Object.create(null), e.proxy = new Proxy(e.ctx, Kp);
    const {
        setup: r
    } = n;
    if (r) {
        Jt();
        const s = e.setupContext = r.length > 1 ? Oh(e) : null,
            o = kn(e),
            i = Hr(r, e, 0, [e.props, s]),
            a = Fs(i);
        if (Qt(), o(), (a || e.sp) && !Xt(e) && Bi(e), a) {
            if (i.then(Zo, Zo), t) return i.then(l => {
                ei(e, l)
            }).catch(l => {
                lr(l, e, 0)
            });
            e.asyncDep = i
        } else ei(e, i)
    } else Yu(e)
}

function ei(e, t, n) {
    te(t) ? e.type.__ssrInlineRender ? e.ssrRender = t : e.render = t : ge(t) && (e.setupState = Qc(t)), Yu(e)
}

function Yu(e, t, n) {
    const r = e.type;
    e.render || (e.render = r.render || Mt);
    {
        const s = kn(e);
        Jt();
        try {
            Gp(e)
        } finally {
            Qt(), s()
        }
    }
}
const Ph = {
    get(e, t) {
        return qe(e, "get", ""), e[t]
    }
};

function Oh(e) {
    const t = n => {
        e.exposed = n || {}
    };
    return {
        attrs: new Proxy(e.attrs, Ph),
        slots: e.slots,
        emit: e.emit,
        expose: t
    }
}

function Zs(e) {
    return e.exposed ? e.exposeProxy || (e.exposeProxy = new Proxy(Qc(cp(e.exposed)), {
        get(t, n) {
            if (n in t) return t[n];
            if (n in Er) return Er[n](e)
        },
        has(t, n) {
            return n in t || n in Er
        }
    })) : e.proxy
}

function ti(e, t = !0) {
    return te(e) ? e.displayName || e.name : e.name || t && e.__name
}

function Ih(e) {
    return te(e) && "__vccOpts" in e
}
const be = (e, t) => yp(e, t, er);

function Te(e, t, n) {
    try {
        Rs(-1);
        const r = arguments.length;
        return r === 2 ? ge(t) && !Z(t) ? In(t) ? Re(e, null, [t]) : Re(e, t) : Re(e, null, t) : (r > 3 ? n = Array.prototype.slice.call(arguments, 2) : r === 3 && In(n) && (n = [n]), Re(e, t, n))
    } finally {
        Rs(1)
    }
}
const kh = "3.5.26";
let ni;
const Ha = typeof window < "u" && window.trustedTypes;
if (Ha) try {
    ni = Ha.createPolicy("vue", {
        createHTML: e => e
    })
} catch {}
const Xu = ni ? e => ni.createHTML(e) : e => e,
    Nh = "http://www.w3.org/2000/svg",
    xh = "http://www.w3.org/1998/Math/MathML",
    Vt = typeof document < "u" ? document : null,
    Ua = Vt && Vt.createElement("template"),
    Mh = {
        insert: (e, t, n) => {
            t.insertBefore(e, n || null)
        },
        remove: e => {
            const t = e.parentNode;
            t && t.removeChild(e)
        },
        createElement: (e, t, n, r) => {
            const s = t === "svg" ? Vt.createElementNS(Nh, e) : t === "mathml" ? Vt.createElementNS(xh, e) : n ? Vt.createElement(e, {
                is: n
            }) : Vt.createElement(e);
            return e === "select" && r && r.multiple != null && s.setAttribute("multiple", r.multiple), s
        },
        createText: e => Vt.createTextNode(e),
        createComment: e => Vt.createComment(e),
        setText: (e, t) => {
            e.nodeValue = t
        },
        setElementText: (e, t) => {
            e.textContent = t
        },
        parentNode: e => e.parentNode,
        nextSibling: e => e.nextSibling,
        querySelector: e => Vt.querySelector(e),
        setScopeId(e, t) {
            e.setAttribute(t, "")
        },
        insertStaticContent(e, t, n, r, s, o) {
            const i = n ? n.previousSibling : t.lastChild;
            if (s && (s === o || s.nextSibling))
                for (; t.insertBefore(s.cloneNode(!0), n), !(s === o || !(s = s.nextSibling)););
            else {
                Ua.innerHTML = Xu(r === "svg" ? `<svg>${e}</svg>` : r === "mathml" ? `<math>${e}</math>` : e);
                const a = Ua.content;
                if (r === "svg" || r === "mathml") {
                    const l = a.firstChild;
                    for (; l.firstChild;) a.appendChild(l.firstChild);
                    a.removeChild(l)
                }
                t.insertBefore(a, n)
            }
            return [i ? i.nextSibling : t.firstChild, n ? n.previousSibling : t.lastChild]
        }
    },
    tn = "transition",
    fr = "animation",
    Or = Symbol("_vtc"),
    zu = {
        name: String,
        type: String,
        css: {
            type: Boolean,
            default: !0
        },
        duration: [String, Number, Object],
        enterFromClass: String,
        enterActiveClass: String,
        enterToClass: String,
        appearFromClass: String,
        appearActiveClass: String,
        appearToClass: String,
        leaveFromClass: String,
        leaveActiveClass: String,
        leaveToClass: String
    },
    Dh = je({}, uu, zu),
    Fh = e => (e.displayName = "Transition", e.props = Dh, e),
    $h = Fh((e, {
        slots: t
    }) => Te(Op, Hh(e), t)),
    En = (e, t = []) => {
        Z(e) ? e.forEach(n => n(...t)) : e && e(...t)
    },
    ja = e => e ? Z(e) ? e.some(t => t.length > 1) : e.length > 1 : !1;

function Hh(e) {
    const t = {};
    for (const x in e) x in zu || (t[x] = e[x]);
    if (e.css === !1) return t;
    const {
        name: n = "v",
        type: r,
        duration: s,
        enterFromClass: o = `${n}-enter-from`,
        enterActiveClass: i = `${n}-enter-active`,
        enterToClass: a = `${n}-enter-to`,
        appearFromClass: l = o,
        appearActiveClass: u = i,
        appearToClass: c = a,
        leaveFromClass: f = `${n}-leave-from`,
        leaveActiveClass: d = `${n}-leave-active`,
        leaveToClass: p = `${n}-leave-to`
    } = e, E = Uh(s), _ = E && E[0], C = E && E[1], {
        onBeforeEnter: y,
        onEnter: b,
        onEnterCancelled: h,
        onLeave: g,
        onLeaveCancelled: T,
        onBeforeAppear: A = y,
        onAppear: P = b,
        onAppearCancelled: H = h
    } = t, F = (x, K, ne, ce) => {
        x._enterCancelled = ce, wn(x, K ? c : a), wn(x, K ? u : i), ne && ne()
    }, N = (x, K) => {
        x._isLeaving = !1, wn(x, f), wn(x, p), wn(x, d), K && K()
    }, j = x => (K, ne) => {
        const ce = x ? P : b,
            X = () => F(K, x, ne);
        En(ce, [K, X]), Va(() => {
            wn(K, x ? l : o), Ht(K, x ? c : a), ja(ce) || Ba(K, r, _, X)
        })
    };
    return je(t, {
        onBeforeEnter(x) {
            En(y, [x]), Ht(x, o), Ht(x, i)
        },
        onBeforeAppear(x) {
            En(A, [x]), Ht(x, l), Ht(x, u)
        },
        onEnter: j(!1),
        onAppear: j(!0),
        onLeave(x, K) {
            x._isLeaving = !0;
            const ne = () => N(x, K);
            Ht(x, f), x._enterCancelled ? (Ht(x, d), Ga(x)) : (Ga(x), Ht(x, d)), Va(() => {
                x._isLeaving && (wn(x, f), Ht(x, p), ja(g) || Ba(x, r, C, ne))
            }), En(g, [x, ne])
        },
        onEnterCancelled(x) {
            F(x, !1, void 0, !0), En(h, [x])
        },
        onAppearCancelled(x) {
            F(x, !0, void 0, !0), En(H, [x])
        },
        onLeaveCancelled(x) {
            N(x), En(T, [x])
        }
    })
}

function Uh(e) {
    if (e == null) return null;
    if (ge(e)) return [wo(e.enter), wo(e.leave)];
    {
        const t = wo(e);
        return [t, t]
    }
}

function wo(e) {
    return Ic(e)
}

function Ht(e, t) {
    t.split(/\s+/).forEach(n => n && e.classList.add(n)), (e[Or] || (e[Or] = new Set)).add(t)
}

function wn(e, t) {
    t.split(/\s+/).forEach(r => r && e.classList.remove(r));
    const n = e[Or];
    n && (n.delete(t), n.size || (e[Or] = void 0))
}

function Va(e) {
    requestAnimationFrame(() => {
        requestAnimationFrame(e)
    })
}
let jh = 0;

function Ba(e, t, n, r) {
    const s = e._endId = ++jh,
        o = () => {
            s === e._endId && r()
        };
    if (n != null) return setTimeout(o, n);
    const {
        type: i,
        timeout: a,
        propCount: l
    } = Vh(e, t);
    if (!i) return r();
    const u = i + "end";
    let c = 0;
    const f = () => {
            e.removeEventListener(u, d), o()
        },
        d = p => {
            p.target === e && ++c >= l && f()
        };
    setTimeout(() => {
        c < l && f()
    }, a + 1), e.addEventListener(u, d)
}

function Vh(e, t) {
    const n = window.getComputedStyle(e),
        r = E => (n[E] || "").split(", "),
        s = r(`${tn}Delay`),
        o = r(`${tn}Duration`),
        i = Wa(s, o),
        a = r(`${fr}Delay`),
        l = r(`${fr}Duration`),
        u = Wa(a, l);
    let c = null,
        f = 0,
        d = 0;
    t === tn ? i > 0 && (c = tn, f = i, d = o.length) : t === fr ? u > 0 && (c = fr, f = u, d = l.length) : (f = Math.max(i, u), c = f > 0 ? i > u ? tn : fr : null, d = c ? c === tn ? o.length : l.length : 0);
    const p = c === tn && /\b(?:transform|all)(?:,|$)/.test(r(`${tn}Property`).toString());
    return {
        type: c,
        timeout: f,
        propCount: d,
        hasTransform: p
    }
}

function Wa(e, t) {
    for (; e.length < t.length;) e = e.concat(e);
    return Math.max(...t.map((n, r) => Ka(n) + Ka(e[r])))
}

function Ka(e) {
    return e === "auto" ? 0 : Number(e.slice(0, -1).replace(",", ".")) * 1e3
}

function Ga(e) {
    return (e ? e.ownerDocument : document).body.offsetHeight
}

function Bh(e, t, n) {
    const r = e[Or];
    r && (t = (t ? [t, ...r] : [...r]).join(" ")), t == null ? e.removeAttribute("class") : n ? e.setAttribute("class", t) : e.className = t
}
const Ls = Symbol("_vod"),
    Ju = Symbol("_vsh"),
    Yw = {
        name: "show",
        beforeMount(e, {
            value: t
        }, {
            transition: n
        }) {
            e[Ls] = e.style.display === "none" ? "" : e.style.display, n && t ? n.beforeEnter(e) : dr(e, t)
        },
        mounted(e, {
            value: t
        }, {
            transition: n
        }) {
            n && t && n.enter(e)
        },
        updated(e, {
            value: t,
            oldValue: n
        }, {
            transition: r
        }) {
            !t != !n && (r ? t ? (r.beforeEnter(e), dr(e, !0), r.enter(e)) : r.leave(e, () => {
                dr(e, !1)
            }) : dr(e, t))
        },
        beforeUnmount(e, {
            value: t
        }) {
            dr(e, t)
        }
    };

function dr(e, t) {
    e.style.display = t ? e[Ls] : "none", e[Ju] = !t
}
const Wh = Symbol(""),
    Kh = /(?:^|;)\s*display\s*:/;

function Gh(e, t, n) {
    const r = e.style,
        s = Ce(n);
    let o = !1;
    if (n && !s) {
        if (t)
            if (Ce(t))
                for (const i of t.split(";")) {
                    const a = i.slice(0, i.indexOf(":")).trim();
                    n[a] == null && ps(r, a, "")
                } else
                    for (const i in t) n[i] == null && ps(r, i, "");
        for (const i in n) i === "display" && (o = !0), ps(r, i, n[i])
    } else if (s) {
        if (t !== n) {
            const i = r[Wh];
            i && (n += ";" + i), r.cssText = n, o = Kh.test(n)
        }
    } else t && e.removeAttribute("style");
    Ls in e && (e[Ls] = o ? r.display : "", e[Ju] && (r.display = "none"))
}
const qa = /\s*!important$/;

function ps(e, t, n) {
    if (Z(n)) n.forEach(r => ps(e, t, r));
    else if (n == null && (n = ""), t.startsWith("--")) e.setProperty(t, n);
    else {
        const r = qh(e, t);
        qa.test(n) ? e.setProperty(mn(r), n.replace(qa, ""), "important") : e[r] = n
    }
}
const Ya = ["Webkit", "Moz", "ms"],
    Co = {};

function qh(e, t) {
    const n = Co[t];
    if (n) return n;
    let r = pt(t);
    if (r !== "filter" && r in e) return Co[t] = r;
    r = Us(r);
    for (let s = 0; s < Ya.length; s++) {
        const o = Ya[s] + r;
        if (o in e) return Co[t] = o
    }
    return t
}
const Xa = "http://www.w3.org/1999/xlink";

function za(e, t, n, r, s, o = jd(t)) {
    r && t.startsWith("xlink:") ? n == null ? e.removeAttributeNS(Xa, t.slice(6, t.length)) : e.setAttributeNS(Xa, t, n) : n == null || o && !kc(n) ? e.removeAttribute(t) : e.setAttribute(t, o ? "" : Et(n) ? String(n) : n)
}

function Ja(e, t, n, r, s) {
    if (t === "innerHTML" || t === "textContent") {
        n != null && (e[t] = t === "innerHTML" ? Xu(n) : n);
        return
    }
    const o = e.tagName;
    if (t === "value" && o !== "PROGRESS" && !o.includes("-")) {
        const a = o === "OPTION" ? e.getAttribute("value") || "" : e.value,
            l = n == null ? e.type === "checkbox" ? "on" : "" : String(n);
        (a !== l || !("_value" in e)) && (e.value = l), n == null && e.removeAttribute(t), e._value = n;
        return
    }
    let i = !1;
    if (n === "" || n == null) {
        const a = typeof e[t];
        a === "boolean" ? n = kc(n) : n == null && a === "string" ? (n = "", i = !0) : a === "number" && (n = 0, i = !0)
    }
    try {
        e[t] = n
    } catch {}
    i && e.removeAttribute(s || t)
}

function Tn(e, t, n, r) {
    e.addEventListener(t, n, r)
}

function Yh(e, t, n, r) {
    e.removeEventListener(t, n, r)
}
const Qa = Symbol("_vei");

function Xh(e, t, n, r, s = null) {
    const o = e[Qa] || (e[Qa] = {}),
        i = o[t];
    if (r && i) i.value = r;
    else {
        const [a, l] = zh(t);
        if (r) {
            const u = o[t] = Zh(r, s);
            Tn(e, a, u, l)
        } else i && (Yh(e, a, i, l), o[t] = void 0)
    }
}
const Za = /(?:Once|Passive|Capture)$/;

function zh(e) {
    let t;
    if (Za.test(e)) {
        t = {};
        let r;
        for (; r = e.match(Za);) e = e.slice(0, e.length - r[0].length), t[r[0].toLowerCase()] = !0
    }
    return [e[2] === ":" ? e.slice(3) : mn(e.slice(2)), t]
}
let Ro = 0;
const Jh = Promise.resolve(),
    Qh = () => Ro || (Jh.then(() => Ro = 0), Ro = Date.now());

function Zh(e, t) {
    const n = r => {
        if (!r._vts) r._vts = Date.now();
        else if (r._vts <= n.attached) return;
        Ct(em(r, n.value), t, 5, [r])
    };
    return n.value = e, n.attached = Qh(), n
}

function em(e, t) {
    if (Z(t)) {
        const n = e.stopImmediatePropagation;
        return e.stopImmediatePropagation = () => {
            n.call(e), e._stopped = !0
        }, t.map(r => s => !s._stopped && r && r(s))
    } else return t
}
const el = e => e.charCodeAt(0) === 111 && e.charCodeAt(1) === 110 && e.charCodeAt(2) > 96 && e.charCodeAt(2) < 123,
    tm = (e, t, n, r, s, o) => {
        const i = s === "svg";
        t === "class" ? Bh(e, r, i) : t === "style" ? Gh(e, n, r) : Fr(t) ? Ii(t) || Xh(e, t, n, r, o) : (t[0] === "." ? (t = t.slice(1), !0) : t[0] === "^" ? (t = t.slice(1), !1) : nm(e, t, r, i)) ? (Ja(e, t, r), !e.tagName.includes("-") && (t === "value" || t === "checked" || t === "selected") && za(e, t, r, i, o, t !== "value")) : e._isVueCE && (/[A-Z]/.test(t) || !Ce(r)) ? Ja(e, pt(t), r, o, t) : (t === "true-value" ? e._trueValue = r : t === "false-value" && (e._falseValue = r), za(e, t, r, i))
    };

function nm(e, t, n, r) {
    if (r) return !!(t === "innerHTML" || t === "textContent" || t in e && el(t) && te(n));
    if (t === "spellcheck" || t === "draggable" || t === "translate" || t === "autocorrect" || t === "sandbox" && e.tagName === "IFRAME" || t === "form" || t === "list" && e.tagName === "INPUT" || t === "type" && e.tagName === "TEXTAREA") return !1;
    if (t === "width" || t === "height") {
        const s = e.tagName;
        if (s === "IMG" || s === "VIDEO" || s === "CANVAS" || s === "SOURCE") return !1
    }
    return el(t) && Ce(n) ? !1 : t in e
}
const Ss = e => {
    const t = e.props["onUpdate:modelValue"] || !1;
    return Z(t) ? n => Bn(t, n) : t
};

function rm(e) {
    e.target.composing = !0
}

function tl(e) {
    const t = e.target;
    t.composing && (t.composing = !1, t.dispatchEvent(new Event("input")))
}
const qn = Symbol("_assign");

function nl(e, t, n) {
    return t && (e = e.trim()), n && (e = Ni(e)), e
}
const Xw = {
        created(e, {
            modifiers: {
                lazy: t,
                trim: n,
                number: r
            }
        }, s) {
            e[qn] = Ss(s);
            const o = r || s.props && s.props.type === "number";
            Tn(e, t ? "change" : "input", i => {
                i.target.composing || e[qn](nl(e.value, n, o))
            }), (n || o) && Tn(e, "change", () => {
                e.value = nl(e.value, n, o)
            }), t || (Tn(e, "compositionstart", rm), Tn(e, "compositionend", tl), Tn(e, "change", tl))
        },
        mounted(e, {
            value: t
        }) {
            e.value = t ?? ""
        },
        beforeUpdate(e, {
            value: t,
            oldValue: n,
            modifiers: {
                lazy: r,
                trim: s,
                number: o
            }
        }, i) {
            if (e[qn] = Ss(i), e.composing) return;
            const a = (o || e.type === "number") && !/^0\d/.test(e.value) ? Ni(e.value) : e.value,
                l = t ?? "";
            a !== l && (document.activeElement === e && e.type !== "range" && (r && t === n || s && e.value.trim() === l) || (e.value = l))
        }
    },
    zw = {
        deep: !0,
        created(e, t, n) {
            e[qn] = Ss(n), Tn(e, "change", () => {
                const r = e._modelValue,
                    s = sm(e),
                    o = e.checked,
                    i = e[qn];
                if (Z(r)) {
                    const a = Nc(r, s),
                        l = a !== -1;
                    if (o && !l) i(r.concat(s));
                    else if (!o && l) {
                        const u = [...r];
                        u.splice(a, 1), i(u)
                    }
                } else if (Ds(r)) {
                    const a = new Set(r);
                    o ? a.add(s) : a.delete(s), i(a)
                } else i(Qu(e, o))
            })
        },
        mounted: rl,
        beforeUpdate(e, t, n) {
            e[qn] = Ss(n), rl(e, t, n)
        }
    };

function rl(e, {
    value: t,
    oldValue: n
}, r) {
    e._modelValue = t;
    let s;
    if (Z(t)) s = Nc(t, r.props.value) > -1;
    else if (Ds(t)) s = t.has(r.props.value);
    else {
        if (t === n) return;
        s = Ws(t, Qu(e, !0))
    }
    e.checked !== s && (e.checked = s)
}

function sm(e) {
    return "_value" in e ? e._value : e.value
}

function Qu(e, t) {
    const n = t ? "_trueValue" : "_falseValue";
    return n in e ? e[n] : t
}
const om = ["ctrl", "shift", "alt", "meta"],
    im = {
        stop: e => e.stopPropagation(),
        prevent: e => e.preventDefault(),
        self: e => e.target !== e.currentTarget,
        ctrl: e => !e.ctrlKey,
        shift: e => !e.shiftKey,
        alt: e => !e.altKey,
        meta: e => !e.metaKey,
        left: e => "button" in e && e.button !== 0,
        middle: e => "button" in e && e.button !== 1,
        right: e => "button" in e && e.button !== 2,
        exact: (e, t) => om.some(n => e[`${n}Key`] && !t.includes(n))
    },
    Jw = (e, t) => {
        const n = e._withMods || (e._withMods = {}),
            r = t.join(".");
        return n[r] || (n[r] = ((s, ...o) => {
            for (let i = 0; i < t.length; i++) {
                const a = im[t[i]];
                if (a && a(s, t)) return
            }
            return e(s, ...o)
        }))
    },
    am = {
        esc: "escape",
        space: " ",
        up: "arrow-up",
        left: "arrow-left",
        right: "arrow-right",
        down: "arrow-down",
        delete: "backspace"
    },
    Qw = (e, t) => {
        const n = e._withKeys || (e._withKeys = {}),
            r = t.join(".");
        return n[r] || (n[r] = (s => {
            if (!("key" in s)) return;
            const o = mn(s.key);
            if (t.some(i => i === o || am[i] === o)) return e(s)
        }))
    },
    Zu = je({
        patchProp: tm
    }, Mh);
let Rr, sl = !1;

function lm() {
    return Rr || (Rr = dh(Zu))
}

function cm() {
    return Rr = sl ? Rr : ph(Zu), sl = !0, Rr
}
const um = ((...e) => {
        const t = lm().createApp(...e),
            {
                mount: n
            } = t;
        return t.mount = r => {
            const s = tf(r);
            if (!s) return;
            const o = t._component;
            !te(o) && !o.render && !o.template && (o.template = s.innerHTML), s.nodeType === 1 && (s.textContent = "");
            const i = n(s, !1, ef(s));
            return s instanceof Element && (s.removeAttribute("v-cloak"), s.setAttribute("data-v-app", "")), i
        }, t
    }),
    fm = ((...e) => {
        const t = cm().createApp(...e),
            {
                mount: n
            } = t;
        return t.mount = r => {
            const s = tf(r);
            if (s) return n(s, !0, ef(s))
        }, t
    });

function ef(e) {
    if (e instanceof SVGElement) return "svg";
    if (typeof MathMLElement == "function" && e instanceof MathMLElement) return "mathml"
}

function tf(e) {
    return Ce(e) ? document.querySelector(e) : e
}
const dm = /"(?:_|\\u0{2}5[Ff]){2}(?:p|\\u0{2}70)(?:r|\\u0{2}72)(?:o|\\u0{2}6[Ff])(?:t|\\u0{2}74)(?:o|\\u0{2}6[Ff])(?:_|\\u0{2}5[Ff]){2}"\s*:/,
    pm = /"(?:c|\\u0063)(?:o|\\u006[Ff])(?:n|\\u006[Ee])(?:s|\\u0073)(?:t|\\u0074)(?:r|\\u0072)(?:u|\\u0075)(?:c|\\u0063)(?:t|\\u0074)(?:o|\\u006[Ff])(?:r|\\u0072)"\s*:/,
    hm = /^\s*["[{]|^\s*-?\d{1,16}(\.\d{1,17})?([Ee][+-]?\d+)?\s*$/;

function mm(e, t) {
    if (e === "__proto__" || e === "constructor" && t && typeof t == "object" && "prototype" in t) {
        gm(e);
        return
    }
    return t
}

function gm(e) {
    console.warn(`[destr] Dropping "${e}" key to prevent prototype pollution.`)
}

function Ji(e, t = {}) {
    if (typeof e != "string") return e;
    if (e[0] === '"' && e[e.length - 1] === '"' && e.indexOf("\\") === -1) return e.slice(1, -1);
    const n = e.trim();
    if (n.length <= 9) switch (n.toLowerCase()) {
        case "true":
            return !0;
        case "false":
            return !1;
        case "undefined":
            return;
        case "null":
            return null;
        case "nan":
            return Number.NaN;
        case "infinity":
            return Number.POSITIVE_INFINITY;
        case "-infinity":
            return Number.NEGATIVE_INFINITY
    }
    if (!hm.test(e)) {
        if (t.strict) throw new SyntaxError("[destr] Invalid JSON");
        return e
    }
    try {
        if (dm.test(e) || pm.test(e)) {
            if (t.strict) throw new Error("[destr] Possible prototype pollution");
            return JSON.parse(e, mm)
        }
        return JSON.parse(e)
    } catch (r) {
        if (t.strict) throw r;
        return e
    }
}
const _m = /#/g,
    ym = /&/g,
    vm = /\//g,
    bm = /=/g,
    Qi = /\+/g,
    Em = /%5e/gi,
    wm = /%60/gi,
    Cm = /%7c/gi,
    Rm = /%20/gi;

function Tm(e) {
    return encodeURI("" + e).replace(Cm, "|")
}

function ri(e) {
    return Tm(typeof e == "string" ? e : JSON.stringify(e)).replace(Qi, "%2B").replace(Rm, "+").replace(_m, "%23").replace(ym, "%26").replace(wm, "`").replace(Em, "^").replace(vm, "%2F")
}

function To(e) {
    return ri(e).replace(bm, "%3D")
}

function tr(e = "") {
    try {
        return decodeURIComponent("" + e)
    } catch {
        return "" + e
    }
}

function Lm(e) {
    return tr(e.replace(Qi, " "))
}

function Sm(e) {
    return tr(e.replace(Qi, " "))
}

function Zi(e = "") {
    const t = Object.create(null);
    e[0] === "?" && (e = e.slice(1));
    for (const n of e.split("&")) {
        const r = n.match(/([^=]+)=?(.*)/) || [];
        if (r.length < 2) continue;
        const s = Lm(r[1]);
        if (s === "__proto__" || s === "constructor") continue;
        const o = Sm(r[2] || "");
        t[s] === void 0 ? t[s] = o : Array.isArray(t[s]) ? t[s].push(o) : t[s] = [t[s], o]
    }
    return t
}

function Am(e, t) {
    return (typeof t == "number" || typeof t == "boolean") && (t = String(t)), t ? Array.isArray(t) ? t.map(n => `${To(e)}=${ri(n)}`).join("&") : `${To(e)}=${ri(t)}` : To(e)
}

function Pm(e) {
    return Object.keys(e).filter(t => e[t] !== void 0).map(t => Am(t, e[t])).filter(Boolean).join("&")
}
const Om = /^[\s\w\0+.-]{2,}:([/\\]{1,2})/,
    Im = /^[\s\w\0+.-]{2,}:([/\\]{2})?/,
    km = /^([/\\]\s*){2,}[^/\\]/,
    Nm = /^[\s\0]*(blob|data|javascript|vbscript):$/i,
    xm = /\/$|\/\?|\/#/,
    Mm = /^\.?\//;

function gn(e, t = {}) {
    return typeof t == "boolean" && (t = {
        acceptRelative: t
    }), t.strict ? Om.test(e) : Im.test(e) || (t.acceptRelative ? km.test(e) : !1)
}

function Dm(e) {
    return !!e && Nm.test(e)
}

function si(e = "", t) {
    return t ? xm.test(e) : e.endsWith("/")
}

function Ir(e = "", t) {
    if (!t) return (si(e) ? e.slice(0, -1) : e) || "/";
    if (!si(e, !0)) return e || "/";
    let n = e,
        r = "";
    const s = e.indexOf("#");
    s !== -1 && (n = e.slice(0, s), r = e.slice(s));
    const [o, ...i] = n.split("?");
    return ((o.endsWith("/") ? o.slice(0, -1) : o) || "/") + (i.length > 0 ? `?${i.join("?")}` : "") + r
}

function oi(e = "", t) {
    if (!t) return e.endsWith("/") ? e : e + "/";
    if (si(e, !0)) return e || "/";
    let n = e,
        r = "";
    const s = e.indexOf("#");
    if (s !== -1 && (n = e.slice(0, s), r = e.slice(s), !n)) return r;
    const [o, ...i] = n.split("?");
    return o + "/" + (i.length > 0 ? `?${i.join("?")}` : "") + r
}

function Fm(e = "") {
    return e.startsWith("/")
}

function ol(e = "") {
    return Fm(e) ? e : "/" + e
}

function $m(e, t) {
    if (nf(t) || gn(e)) return e;
    const n = Ir(t);
    return e.startsWith(n) ? e : nr(n, e)
}

function il(e, t) {
    if (nf(t)) return e;
    const n = Ir(t);
    if (!e.startsWith(n)) return e;
    const r = e.slice(n.length);
    return r[0] === "/" ? r : "/" + r
}

function eo(e, t) {
    const n = of(e),
        r = {
            ...Zi(n.search),
            ...t
        };
    return n.search = Pm(r), Vm(n)
}

function nf(e) {
    return !e || e === "/"
}

function Hm(e) {
    return e && e !== "/"
}

function nr(e, ...t) {
    let n = e || "";
    for (const r of t.filter(s => Hm(s)))
        if (n) {
            const s = r.replace(Mm, "");
            n = oi(n) + s
        } else n = r;
    return n
}

function rf(...e) {
    const t = /\/(?!\/)/,
        n = e.filter(Boolean),
        r = [];
    let s = 0;
    for (const i of n)
        if (!(!i || i === "/")) {
            for (const [a, l] of i.split(t).entries())
                if (!(!l || l === ".")) {
                    if (l === "..") {
                        if (r.length === 1 && gn(r[0])) continue;
                        r.pop(), s--;
                        continue
                    }
                    if (a === 1 && r[r.length - 1]?.endsWith(":/")) {
                        r[r.length - 1] += "/" + l;
                        continue
                    }
                    r.push(l), s++
                }
        } let o = r.join("/");
    return s >= 0 ? n[0]?.startsWith("/") && !o.startsWith("/") ? o = "/" + o : n[0]?.startsWith("./") && !o.startsWith("./") && (o = "./" + o) : o = "../".repeat(-1 * s) + o, n[n.length - 1]?.endsWith("/") && !o.endsWith("/") && (o += "/"), o
}

function Um(e, t) {
    return tr(Ir(e)) === tr(Ir(t))
}

function jm(e, t, n = {}) {
    return n.trailingSlash || (e = oi(e), t = oi(t)), n.leadingSlash || (e = ol(e), t = ol(t)), n.encoding || (e = tr(e), t = tr(t)), e === t
}
const sf = Symbol.for("ufo:protocolRelative");

function of(e = "", t) {
    const n = e.match(/^[\s\0]*(blob:|data:|javascript:|vbscript:)(.*)/i);
    if (n) {
        const [, f, d = ""] = n;
        return {
            protocol: f.toLowerCase(),
            pathname: d,
            href: f + d,
            auth: "",
            host: "",
            search: "",
            hash: ""
        }
    }
    if (!gn(e, {
            acceptRelative: !0
        })) return ii(e);
    const [, r = "", s, o = ""] = e.replace(/\\/g, "/").match(/^[\s\0]*([\w+.-]{2,}:)?\/\/([^/@]+@)?(.*)/) || [];
    let [, i = "", a = ""] = o.match(/([^#/?]*)(.*)?/) || [];
    r === "file:" && (a = a.replace(/\/(?=[A-Za-z]:)/, ""));
    const {
        pathname: l,
        search: u,
        hash: c
    } = ii(a);
    return {
        protocol: r.toLowerCase(),
        auth: s ? s.slice(0, Math.max(0, s.length - 1)) : "",
        host: i,
        pathname: l,
        search: u,
        hash: c,
        [sf]: !r
    }
}

function ii(e = "") {
    const [t = "", n = "", r = ""] = (e.match(/([^#?]*)(\?[^#]*)?(#.*)?/) || []).splice(1);
    return {
        pathname: t,
        search: n,
        hash: r
    }
}

function Vm(e) {
    const t = e.pathname || "",
        n = e.search ? (e.search.startsWith("?") ? "" : "?") + e.search : "",
        r = e.hash || "",
        s = e.auth ? e.auth + "@" : "",
        o = e.host || "";
    return (e.protocol || e[sf] ? (e.protocol || "") + "//" : "") + s + o + t + n + r
}
class Bm extends Error {
    constructor(t, n) {
        super(t, n), this.name = "FetchError", n?.cause && !this.cause && (this.cause = n.cause)
    }
}

function Wm(e) {
    const t = e.error?.message || e.error?.toString() || "",
        n = e.request?.method || e.options?.method || "GET",
        r = e.request?.url || String(e.request) || "/",
        s = `[${n}] ${JSON.stringify(r)}`,
        o = e.response ? `${e.response.status} ${e.response.statusText}` : "<no response>",
        i = `${s}: ${o}${t?` ${t}`:""}`,
        a = new Bm(i, e.error ? {
            cause: e.error
        } : void 0);
    for (const l of ["request", "options", "response"]) Object.defineProperty(a, l, {
        get() {
            return e[l]
        }
    });
    for (const [l, u] of [
            ["data", "_data"],
            ["status", "status"],
            ["statusCode", "status"],
            ["statusText", "statusText"],
            ["statusMessage", "statusText"]
        ]) Object.defineProperty(a, l, {
        get() {
            return e.response && e.response[u]
        }
    });
    return a
}
const Km = new Set(Object.freeze(["PATCH", "POST", "PUT", "DELETE"]));

function al(e = "GET") {
    return Km.has(e.toUpperCase())
}

function Gm(e) {
    if (e === void 0) return !1;
    const t = typeof e;
    return t === "string" || t === "number" || t === "boolean" || t === null ? !0 : t !== "object" ? !1 : Array.isArray(e) ? !0 : e.buffer || e instanceof FormData || e instanceof URLSearchParams ? !1 : e.constructor && e.constructor.name === "Object" || typeof e.toJSON == "function"
}
const qm = new Set(["image/svg", "application/xml", "application/xhtml", "application/html"]),
    Ym = /^application\/(?:[\w!#$%&*.^`~-]*\+)?json(;.+)?$/i;

function Xm(e = "") {
    if (!e) return "json";
    const t = e.split(";").shift() || "";
    return Ym.test(t) ? "json" : t === "text/event-stream" ? "stream" : qm.has(t) || t.startsWith("text/") ? "text" : "blob"
}

function zm(e, t, n, r) {
    const s = Jm(t?.headers ?? e?.headers, n?.headers, r);
    let o;
    return (n?.query || n?.params || t?.params || t?.query) && (o = {
        ...n?.params,
        ...n?.query,
        ...t?.params,
        ...t?.query
    }), {
        ...n,
        ...t,
        query: o,
        params: o,
        headers: s
    }
}

function Jm(e, t, n) {
    if (!t) return new n(e);
    const r = new n(t);
    if (e)
        for (const [s, o] of Symbol.iterator in e || Array.isArray(e) ? e : new n(e)) r.set(s, o);
    return r
}
async function ns(e, t) {
    if (t)
        if (Array.isArray(t))
            for (const n of t) await n(e);
        else await t(e)
}
const Qm = new Set([408, 409, 425, 429, 500, 502, 503, 504]),
    Zm = new Set([101, 204, 205, 304]);

function af(e = {}) {
    const {
        fetch: t = globalThis.fetch,
        Headers: n = globalThis.Headers,
        AbortController: r = globalThis.AbortController
    } = e;
    async function s(a) {
        const l = a.error && a.error.name === "AbortError" && !a.options.timeout || !1;
        if (a.options.retry !== !1 && !l) {
            let c;
            typeof a.options.retry == "number" ? c = a.options.retry : c = al(a.options.method) ? 0 : 1;
            const f = a.response && a.response.status || 500;
            if (c > 0 && (Array.isArray(a.options.retryStatusCodes) ? a.options.retryStatusCodes.includes(f) : Qm.has(f))) {
                const d = typeof a.options.retryDelay == "function" ? a.options.retryDelay(a) : a.options.retryDelay || 0;
                return d > 0 && await new Promise(p => setTimeout(p, d)), o(a.request, {
                    ...a.options,
                    retry: c - 1
                })
            }
        }
        const u = Wm(a);
        throw Error.captureStackTrace && Error.captureStackTrace(u, o), u
    }
    const o = async function(l, u = {}) {
        const c = {
            request: l,
            options: zm(l, u, e.defaults, n),
            response: void 0,
            error: void 0
        };
        if (c.options.method && (c.options.method = c.options.method.toUpperCase()), c.options.onRequest && (await ns(c, c.options.onRequest), c.options.headers instanceof n || (c.options.headers = new n(c.options.headers || {}))), typeof c.request == "string" && (c.options.baseURL && (c.request = $m(c.request, c.options.baseURL)), c.options.query && (c.request = eo(c.request, c.options.query), delete c.options.query), "query" in c.options && delete c.options.query, "params" in c.options && delete c.options.params), c.options.body && al(c.options.method))
            if (Gm(c.options.body)) {
                const p = c.options.headers.get("content-type");
                typeof c.options.body != "string" && (c.options.body = p === "application/x-www-form-urlencoded" ? new URLSearchParams(c.options.body).toString() : JSON.stringify(c.options.body)), p || c.options.headers.set("content-type", "application/json"), c.options.headers.has("accept") || c.options.headers.set("accept", "application/json")
            } else("pipeTo" in c.options.body && typeof c.options.body.pipeTo == "function" || typeof c.options.body.pipe == "function") && ("duplex" in c.options || (c.options.duplex = "half"));
        let f;
        if (!c.options.signal && c.options.timeout) {
            const p = new r;
            f = setTimeout(() => {
                const E = new Error("[TimeoutError]: The operation was aborted due to timeout");
                E.name = "TimeoutError", E.code = 23, p.abort(E)
            }, c.options.timeout), c.options.signal = p.signal
        }
        try {
            c.response = await t(c.request, c.options)
        } catch (p) {
            return c.error = p, c.options.onRequestError && await ns(c, c.options.onRequestError), await s(c)
        } finally {
            f && clearTimeout(f)
        }
        if ((c.response.body || c.response._bodyInit) && !Zm.has(c.response.status) && c.options.method !== "HEAD") {
            const p = (c.options.parseResponse ? "json" : c.options.responseType) || Xm(c.response.headers.get("content-type") || "");
            switch (p) {
                case "json": {
                    const E = await c.response.text(),
                        _ = c.options.parseResponse || Ji;
                    c.response._data = _(E);
                    break
                }
                case "stream": {
                    c.response._data = c.response.body || c.response._bodyInit;
                    break
                }
                default:
                    c.response._data = await c.response[p]()
            }
        }
        return c.options.onResponse && await ns(c, c.options.onResponse), !c.options.ignoreResponseError && c.response.status >= 400 && c.response.status < 600 ? (c.options.onResponseError && await ns(c, c.options.onResponseError), await s(c)) : c.response
    }, i = async function(l, u) {
        return (await o(l, u))._data
    };
    return i.raw = o, i.native = (...a) => t(...a), i.create = (a = {}, l = {}) => af({
        ...e,
        ...l,
        defaults: {
            ...e.defaults,
            ...l.defaults,
            ...a
        }
    }), i
}
const As = (function() {
        if (typeof globalThis < "u") return globalThis;
        if (typeof self < "u") return self;
        if (typeof window < "u") return window;
        if (typeof global < "u") return global;
        throw new Error("unable to locate global object")
    })(),
    eg = As.fetch ? (...e) => As.fetch(...e) : () => Promise.reject(new Error("[ofetch] global.fetch is not supported!")),
    tg = As.Headers,
    ng = As.AbortController,
    rg = af({
        fetch: eg,
        Headers: tg,
        AbortController: ng
    }),
    sg = rg,
    og = () => window?.__NUXT__?.config || window?.useNuxtApp?.().payload?.config,
    ea = () => og().app,
    ig = () => ea().baseURL,
    ag = () => ea().buildAssetsDir,
    lg = (...e) => rf(lf(), ag(), ...e),
    lf = (...e) => {
        const t = ea(),
            n = t.cdnURL || t.baseURL;
        return e.length ? rf(n, ...e) : n
    };
globalThis.__buildAssetsURL = lg, globalThis.__publicAssetsURL = lf;
globalThis.$fetch || (globalThis.$fetch = sg.create({
    baseURL: ig()
}));
"global" in globalThis || (globalThis.global = globalThis);

function ai(e, t = {}, n) {
    for (const r in e) {
        const s = e[r],
            o = n ? `${n}:${r}` : r;
        typeof s == "object" && s !== null ? ai(s, t, o) : typeof s == "function" && (t[o] = s)
    }
    return t
}
const cg = {
        run: e => e()
    },
    ug = () => cg,
    cf = typeof console.createTask < "u" ? console.createTask : ug;

function fg(e, t) {
    const n = t.shift(),
        r = cf(n);
    return e.reduce((s, o) => s.then(() => r.run(() => o(...t))), Promise.resolve())
}

function dg(e, t) {
    const n = t.shift(),
        r = cf(n);
    return Promise.all(e.map(s => r.run(() => s(...t))))
}

function Lo(e, t) {
    for (const n of [...e]) n(t)
}
class pg {
    constructor() {
        this._hooks = {}, this._before = void 0, this._after = void 0, this._deprecatedMessages = void 0, this._deprecatedHooks = {}, this.hook = this.hook.bind(this), this.callHook = this.callHook.bind(this), this.callHookWith = this.callHookWith.bind(this)
    }
    hook(t, n, r = {}) {
        if (!t || typeof n != "function") return () => {};
        const s = t;
        let o;
        for (; this._deprecatedHooks[t];) o = this._deprecatedHooks[t], t = o.to;
        if (o && !r.allowDeprecated) {
            let i = o.message;
            i || (i = `${s} hook has been deprecated` + (o.to ? `, please use ${o.to}` : "")), this._deprecatedMessages || (this._deprecatedMessages = new Set), this._deprecatedMessages.has(i) || (console.warn(i), this._deprecatedMessages.add(i))
        }
        if (!n.name) try {
            Object.defineProperty(n, "name", {
                get: () => "_" + t.replace(/\W+/g, "_") + "_hook_cb",
                configurable: !0
            })
        } catch {}
        return this._hooks[t] = this._hooks[t] || [], this._hooks[t].push(n), () => {
            n && (this.removeHook(t, n), n = void 0)
        }
    }
    hookOnce(t, n) {
        let r, s = (...o) => (typeof r == "function" && r(), r = void 0, s = void 0, n(...o));
        return r = this.hook(t, s), r
    }
    removeHook(t, n) {
        if (this._hooks[t]) {
            const r = this._hooks[t].indexOf(n);
            r !== -1 && this._hooks[t].splice(r, 1), this._hooks[t].length === 0 && delete this._hooks[t]
        }
    }
    deprecateHook(t, n) {
        this._deprecatedHooks[t] = typeof n == "string" ? {
            to: n
        } : n;
        const r = this._hooks[t] || [];
        delete this._hooks[t];
        for (const s of r) this.hook(t, s)
    }
    deprecateHooks(t) {
        Object.assign(this._deprecatedHooks, t);
        for (const n in t) this.deprecateHook(n, t[n])
    }
    addHooks(t) {
        const n = ai(t),
            r = Object.keys(n).map(s => this.hook(s, n[s]));
        return () => {
            for (const s of r.splice(0, r.length)) s()
        }
    }
    removeHooks(t) {
        const n = ai(t);
        for (const r in n) this.removeHook(r, n[r])
    }
    removeAllHooks() {
        for (const t in this._hooks) delete this._hooks[t]
    }
    callHook(t, ...n) {
        return n.unshift(t), this.callHookWith(fg, t, ...n)
    }
    callHookParallel(t, ...n) {
        return n.unshift(t), this.callHookWith(dg, t, ...n)
    }
    callHookWith(t, n, ...r) {
        const s = this._before || this._after ? {
            name: n,
            args: r,
            context: {}
        } : void 0;
        this._before && Lo(this._before, s);
        const o = t(n in this._hooks ? [...this._hooks[n]] : [], r);
        return o instanceof Promise ? o.finally(() => {
            this._after && s && Lo(this._after, s)
        }) : (this._after && s && Lo(this._after, s), o)
    }
    beforeEach(t) {
        return this._before = this._before || [], this._before.push(t), () => {
            if (this._before !== void 0) {
                const n = this._before.indexOf(t);
                n !== -1 && this._before.splice(n, 1)
            }
        }
    }
    afterEach(t) {
        return this._after = this._after || [], this._after.push(t), () => {
            if (this._after !== void 0) {
                const n = this._after.indexOf(t);
                n !== -1 && this._after.splice(n, 1)
            }
        }
    }
}

function uf() {
    return new pg
}

function hg(e = {}) {
    let t, n = !1;
    const r = i => {
        if (t && t !== i) throw new Error("Context conflict")
    };
    let s;
    if (e.asyncContext) {
        const i = e.AsyncLocalStorage || globalThis.AsyncLocalStorage;
        i ? s = new i : console.warn("[unctx] `AsyncLocalStorage` is not provided.")
    }
    const o = () => {
        if (s) {
            const i = s.getStore();
            if (i !== void 0) return i
        }
        return t
    };
    return {
        use: () => {
            const i = o();
            if (i === void 0) throw new Error("Context is not available");
            return i
        },
        tryUse: () => o(),
        set: (i, a) => {
            a || r(i), t = i, n = !0
        },
        unset: () => {
            t = void 0, n = !1
        },
        call: (i, a) => {
            r(i), t = i;
            try {
                return s ? s.run(i, a) : a()
            } finally {
                n || (t = void 0)
            }
        },
        async callAsync(i, a) {
            t = i;
            const l = () => {
                    t = i
                },
                u = () => t === i ? l : void 0;
            li.add(u);
            try {
                const c = s ? s.run(i, a) : a();
                return n || (t = void 0), await c
            } finally {
                li.delete(u)
            }
        }
    }
}

function mg(e = {}) {
    const t = {};
    return {
        get(n, r = {}) {
            return t[n] || (t[n] = hg({
                ...e,
                ...r
            })), t[n]
        }
    }
}
const Ps = typeof globalThis < "u" ? globalThis : typeof self < "u" ? self : typeof global < "u" ? global : typeof window < "u" ? window : {},
    ll = "__unctx__",
    gg = Ps[ll] || (Ps[ll] = mg()),
    _g = (e, t = {}) => gg.get(e, t),
    cl = "__unctx_async_handlers__",
    li = Ps[cl] || (Ps[cl] = new Set);

function pn(e) {
    const t = [];
    for (const s of li) {
        const o = s();
        o && t.push(o)
    }
    const n = () => {
        for (const s of t) s()
    };
    let r = e();
    return r && typeof r == "object" && "catch" in r && (r = r.catch(s => {
        throw n(), s
    })), [r, n]
}
const yg = {
        include: ["HomePage"]
    },
    vg = !1,
    ul = !1,
    fl = {
        id: "__nuxt-loader"
    },
    Zw = {
        componentName: "NuxtLink",
        prefetch: !0,
        prefetchOn: {
            visibility: !0
        }
    },
    e0 = {
        deep: !1
    },
    t0 = {},
    bg = "#__nuxt",
    ff = "nuxt-app",
    Eg = "vite:preloadError";

function df(e = ff) {
    return _g(e, {
        asyncContext: !1
    })
}
const wg = "__nuxt_plugin";

function Cg(e) {
    let t = 0;
    const n = {
        _id: e.id || ff || "nuxt-app",
        _scope: xi(),
        provide: void 0,
        versions: {
            get nuxt() {
                return "4.2.2"
            },
            get vue() {
                return n.vueApp.version
            }
        },
        payload: Gt({
            ...e.ssrContext?.payload || {},
            data: Gt({}),
            state: ar({}),
            once: new Set,
            _errors: Gt({})
        }),
        static: {
            data: {}
        },
        runWithContext(s) {
            return n._scope.active && !$r() ? n._scope.run(() => dl(n, s)) : dl(n, s)
        },
        isHydrating: !0,
        deferHydration() {
            if (!n.isHydrating) return () => {};
            t++;
            let s = !1;
            return () => {
                if (!s && (s = !0, t--, t === 0)) return n.isHydrating = !1, n.callHook("app:suspense:resolve")
            }
        },
        _asyncDataPromises: {},
        _asyncData: Gt({}),
        _payloadRevivers: {},
        ...e
    };
    {
        const s = window.__NUXT__;
        if (s)
            for (const o in s) switch (o) {
                case "data":
                case "state":
                case "_errors":
                    Object.assign(n.payload[o], s[o]);
                    break;
                default:
                    n.payload[o] = s[o]
            }
    }
    n.hooks = uf(), n.hook = n.hooks.hook, n.callHook = n.hooks.callHook, n.provide = (s, o) => {
        const i = "$" + s;
        rs(n, i, o), rs(n.vueApp.config.globalProperties, i, o)
    }, rs(n.vueApp, "$nuxt", n), rs(n.vueApp.config.globalProperties, "$nuxt", n);
    {
        window.addEventListener(Eg, o => {
            n.callHook("app:chunkError", {
                error: o.payload
            }), o.payload.message.includes("Unable to preload CSS") && o.preventDefault()
        }), window.useNuxtApp ||= oe;
        const s = n.hook("app:error", (...o) => {
            console.error("[nuxt] error caught during app initialization", ...o)
        });
        n.hook("app:mounted", s)
    }
    const r = n.payload.config;
    return n.provide("config", r), n
}

function Rg(e, t) {
    t.hooks && e.hooks.addHooks(t.hooks)
}
async function Tg(e, t) {
    if (typeof t == "function") {
        const {
            provide: n
        } = await e.runWithContext(() => t(e)) || {};
        if (n && typeof n == "object")
            for (const r in n) e.provide(r, n[r])
    }
}
async function Lg(e, t) {
    const n = new Set,
        r = [],
        s = [];
    let o, i = 0;
    async function a(l) {
        const u = l.dependsOn?.filter(c => t.some(f => f._name === c) && !n.has(c)) ?? [];
        if (u.length > 0) r.push([new Set(u), l]);
        else {
            const c = Tg(e, l).then(async () => {
                l._name && (n.add(l._name), await Promise.all(r.map(async ([f, d]) => {
                    f.has(l._name) && (f.delete(l._name), f.size === 0 && (i++, await a(d)))
                })))
            }).catch(f => {
                if (!l.parallel && !e.payload.error) throw f;
                o ||= f
            });
            l.parallel ? s.push(c) : await c
        }
    }
    for (const l of t) Rg(e, l);
    for (const l of t) await a(l);
    if (await Promise.all(s), i)
        for (let l = 0; l < i; l++) await Promise.all(s);
    if (o) throw e.payload.error || o
}

function Qe(e) {
    if (typeof e == "function") return e;
    const t = e._name || e.name;
    return delete e.name, Object.assign(e.setup || (() => {}), e, {
        [wg]: !0,
        _name: t
    })
}

function dl(e, t, n) {
    const r = () => t();
    return df(e._id).set(e), e.vueApp.runWithContext(r)
}

function Sg(e) {
    let t;
    return Ys() && (t = en()?.appContext.app.$nuxt), t ||= df(e).tryUse(), t || null
}

function oe(e) {
    const t = Sg(e);
    if (!t) throw new Error("[nuxt] instance unavailable");
    return t
}

function to(e) {
    return oe().$config
}

function rs(e, t, n) {
    Object.defineProperty(e, t, {
        get: () => n
    })
}

function So(e) {
    if (e === null || typeof e != "object") return !1;
    const t = Object.getPrototypeOf(e);
    return t !== null && t !== Object.prototype && Object.getPrototypeOf(t) !== null || Symbol.iterator in e ? !1 : Symbol.toStringTag in e ? Object.prototype.toString.call(e) === "[object Module]" : !0
}

function ci(e, t, n = ".", r) {
    if (!So(t)) return ci(e, {}, n, r);
    const s = Object.assign({}, t);
    for (const o in e) {
        if (o === "__proto__" || o === "constructor") continue;
        const i = e[o];
        i != null && (r && r(s, o, i, n) || (Array.isArray(i) && Array.isArray(s[o]) ? s[o] = [...i, ...s[o]] : So(i) && So(s[o]) ? s[o] = ci(i, s[o], (n ? `${n}.` : "") + o.toString(), r) : s[o] = i))
    }
    return s
}

function pf(e) {
    return (...t) => t.reduce((n, r) => ci(n, r, "", e), {})
}
const Ag = pf();

function Pg(e, t) {
    try {
        return t in e
    } catch {
        return !1
    }
}
class pl extends Error {
    static __h3_error__ = !0;
    statusCode = 500;
    fatal = !1;
    unhandled = !1;
    statusMessage;
    data;
    cause;
    constructor(t, n = {}) {
        super(t, n), n.cause && !this.cause && (this.cause = n.cause)
    }
    toJSON() {
        const t = {
            message: this.message,
            statusCode: ui(this.statusCode, 500)
        };
        return this.statusMessage && (t.statusMessage = hf(this.statusMessage)), this.data !== void 0 && (t.data = this.data), t
    }
}

function Og(e) {
    if (typeof e == "string") return new pl(e);
    if (Ig(e)) return e;
    const t = new pl(e.message ?? e.statusMessage ?? "", {
        cause: e.cause || e
    });
    if (Pg(e, "stack")) try {
        Object.defineProperty(t, "stack", {
            get() {
                return e.stack
            }
        })
    } catch {
        try {
            t.stack = e.stack
        } catch {}
    }
    if (e.data && (t.data = e.data), e.statusCode ? t.statusCode = ui(e.statusCode, t.statusCode) : e.status && (t.statusCode = ui(e.status, t.statusCode)), e.statusMessage ? t.statusMessage = e.statusMessage : e.statusText && (t.statusMessage = e.statusText), t.statusMessage) {
        const n = t.statusMessage;
        hf(t.statusMessage) !== n && console.warn("[h3] Please prefer using `message` for longer error messages instead of `statusMessage`. In the future, `statusMessage` will be sanitized by default.")
    }
    return e.fatal !== void 0 && (t.fatal = e.fatal), e.unhandled !== void 0 && (t.unhandled = e.unhandled), t
}

function Ig(e) {
    return e?.constructor?.__h3_error__ === !0
}
const kg = /[^\u0009\u0020-\u007E]/g;

function hf(e = "") {
    return e.replace(kg, "")
}

function ui(e, t = 200) {
    return !e || (typeof e == "string" && (e = Number.parseInt(e, 10)), e < 100 || e > 999) ? t : e
}
const mf = Symbol("layout-meta"),
    Nn = Symbol("route");
import.meta.url.replace(/\/app\/.*$/, "/");
const it = () => oe()?.$router,
    Vr = () => Ys() ? $e(Nn, oe()._route) : oe()._route;
const Ng = (e, t, n = {}) => {
        const r = oe(),
            s = n.global || typeof e != "string",
            o = t;
        if (!o) {
            console.warn("[nuxt] No route middleware passed to `addRouteMiddleware`.", e);
            return
        }
        s ? r._middleware.global.push(o) : r._middleware.named[e] = o
    },
    xg = () => {
        try {
            if (oe()._processingMiddleware) return !0
        } catch {
            return !1
        }
        return !1
    },
    fi = (e, t) => {
        e ||= "/";
        const n = typeof e == "string" ? e : "path" in e ? Mg(e) : it().resolve(e).href;
        if (t?.open) {
            const {
                target: l = "_blank",
                windowFeatures: u = {}
            } = t.open, c = [];
            for (const [f, d] of Object.entries(u)) d !== void 0 && c.push(`${f.toLowerCase()}=${d}`);
            return open(n, l, c.join(", ")), Promise.resolve()
        }
        const r = gn(n, {
                acceptRelative: !0
            }),
            s = t?.external || r;
        if (s) {
            if (!t?.external) throw new Error("Navigating to an external URL is not allowed by default. Use `navigateTo(url, { external: true })`.");
            const {
                protocol: l
            } = new URL(n, window.location.href);
            if (l && Dm(l)) throw new Error(`Cannot navigate to a URL with '${l}' protocol.`)
        }
        const o = xg();
        if (!s && o) {
            if (t?.replace) {
                if (typeof e == "string") {
                    const {
                        pathname: l,
                        search: u,
                        hash: c
                    } = of(e);
                    return {
                        path: l,
                        ...u && {
                            query: Zi(u)
                        },
                        ...c && {
                            hash: c
                        },
                        replace: !0
                    }
                }
                return {
                    ...e,
                    replace: !0
                }
            }
            return e
        }
        const i = it(),
            a = oe();
        return s ? (a._scope.stop(), t?.replace ? location.replace(n) : location.href = n, o ? a.isHydrating ? new Promise(() => {}) : !1 : Promise.resolve()) : t?.replace ? i.replace(e) : i.push(e)
    };

function Mg(e) {
    return eo(e.path || "", e.query || {}) + (e.hash || "")
}
const gf = "__nuxt_error",
    no = () => Zc(oe().payload, "error"),
    Rn = e => {
        const t = Yn(e);
        try {
            const n = no();
            oe().hooks.callHook("app:error", t), n.value ||= t
        } catch {
            throw t
        }
        return t
    },
    Dg = async (e = {}) => {
        const t = oe(),
            n = no();
        t.callHook("app:error:cleared", e), e.redirect && await it().replace(e.redirect), n.value = void 0
    }, _f = e => !!e && typeof e == "object" && gf in e, Yn = e => {
        const t = Og(e);
        return Object.defineProperty(t, gf, {
            value: !0,
            configurable: !1,
            writable: !1
        }), t
    }, Fg = new Set(["link", "style", "script", "noscript"]), $g = new Set(["title", "titleTemplate", "script", "style", "noscript"]), hl = new Set(["base", "meta", "link", "style", "script", "noscript"]), Hg = new Set(["title", "base", "htmlAttrs", "bodyAttrs", "meta", "link", "style", "script", "noscript"]), Ug = new Set(["base", "title", "titleTemplate", "bodyAttrs", "htmlAttrs", "templateParams"]), jg = new Set(["key", "tagPosition", "tagPriority", "tagDuplicateStrategy", "innerHTML", "textContent", "processTemplateParams"]), Vg = new Set(["templateParams", "htmlAttrs", "bodyAttrs"]), Bg = new Set(["theme-color", "google-site-verification", "og", "article", "book", "profile", "twitter", "author"]), Wg = ["name", "property", "http-equiv"], Kg = new Set(["viewport", "description", "keywords", "robots"]);

function yf(e) {
    const t = e.split(":");
    return t.length ? Bg.has(t[1]) : !1
}

function di(e) {
    const {
        props: t,
        tag: n
    } = e;
    if (Ug.has(n)) return n;
    if (n === "link" && t.rel === "canonical") return "canonical";
    if (t.charset) return "charset";
    if (e.tag === "meta") {
        for (const r of Wg)
            if (t[r] !== void 0) {
                const s = t[r],
                    o = s && typeof s == "string" && s.includes(":"),
                    i = s && Kg.has(s),
                    l = !(o || i) && e.key ? `:key:${e.key}` : "";
                return `${n}:${s}${l}`
            }
    }
    if (e.key) return `${n}:key:${e.key}`;
    if (t.id) return `${n}:id:${t.id}`;
    if ($g.has(n)) {
        const r = e.textContent || e.innerHTML;
        if (r) return `${n}:content:${r}`
    }
}

function ml(e) {
    const t = e._h || e._d;
    if (t) return t;
    const n = e.textContent || e.innerHTML;
    return n || `${e.tag}:${Object.entries(e.props).map(([r,s])=>`${r}:${String(s)}`).join(",")}`
}

function Os(e, t, n) {
    typeof e === "function" && (!n || n !== "titleTemplate" && !(n[0] === "o" && n[1] === "n")) && (e = e());
    const s = t ? t(n, e) : e;
    if (Array.isArray(s)) return s.map(o => Os(o, t));
    if (s?.constructor === Object) {
        const o = {};
        for (const i of Object.keys(s)) o[i] = Os(s[i], t, i);
        return o
    }
    return s
}

function Gg(e, t) {
    const n = e === "style" ? new Map : new Set;

    function r(s) {
        if (s == null || s === void 0) return;
        const o = String(s).trim();
        if (o)
            if (e === "style") {
                const [i, ...a] = o.split(":").map(l => l ? l.trim() : "");
                i && a.length && n.set(i, a.join(":"))
            } else o.split(" ").filter(Boolean).forEach(i => n.add(i))
    }
    return typeof t == "string" ? e === "style" ? t.split(";").forEach(r) : r(t) : Array.isArray(t) ? t.forEach(s => r(s)) : t && typeof t == "object" && Object.entries(t).forEach(([s, o]) => {
        o && o !== "false" && (e === "style" ? n.set(String(s).trim(), String(o)) : r(s))
    }), n
}

function vf(e, t) {
    return e.props = e.props || {}, t ? e.tag === "templateParams" ? (e.props = t, e) : (Object.entries(t).forEach(([n, r]) => {
        if (r === null) {
            e.props[n] = null;
            return
        }
        if (n === "class" || n === "style") {
            e.props[n] = Gg(n, r);
            return
        }
        if (jg.has(n)) {
            if (["textContent", "innerHTML"].includes(n) && typeof r == "object") {
                let a = t.type;
                if (t.type || (a = "application/json"), !a?.endsWith("json") && a !== "speculationrules") return;
                t.type = a, e.props.type = a, e[n] = JSON.stringify(r)
            } else e[n] = r;
            return
        }
        const s = String(r),
            o = n.startsWith("data-"),
            i = e.tag === "meta" && n === "content";
        s === "true" || s === "" ? e.props[n] = o || i ? s : !0 : !r && o && s === "false" ? e.props[n] = "false" : r !== void 0 && (e.props[n] = r)
    }), e) : e
}

function qg(e, t) {
    const n = typeof t == "object" && typeof t != "function" ? t : {
            [e === "script" || e === "noscript" || e === "style" ? "innerHTML" : "textContent"]: t
        },
        r = vf({
            tag: e,
            props: {}
        }, n);
    return r.key && Fg.has(r.tag) && (r.props["data-hid"] = r._h = r.key), r.tag === "script" && typeof r.innerHTML == "object" && (r.innerHTML = JSON.stringify(r.innerHTML), r.props.type = r.props.type || "application/json"), Array.isArray(r.props.content) ? r.props.content.map(s => ({
        ...r,
        props: {
            ...r.props,
            content: s
        }
    })) : r
}

function Yg(e, t) {
    if (!e) return [];
    typeof e == "function" && (e = e());
    const n = (s, o) => {
        for (let i = 0; i < t.length; i++) o = t[i](s, o);
        return o
    };
    e = n(void 0, e);
    const r = [];
    return e = Os(e, n), Object.entries(e || {}).forEach(([s, o]) => {
        if (o !== void 0)
            for (const i of Array.isArray(o) ? o : [o]) r.push(qg(s, i))
    }), r.flat()
}
const gl = (e, t) => e._w === t._w ? e._p - t._p : e._w - t._w,
    _l = {
        base: -10,
        title: 10
    },
    Xg = {
        critical: -8,
        high: -1,
        low: 2
    },
    yl = {
        meta: {
            "content-security-policy": -30,
            charset: -20,
            viewport: -15
        },
        link: {
            preconnect: 20,
            stylesheet: 60,
            preload: 70,
            modulepreload: 70,
            prefetch: 90,
            "dns-prefetch": 90,
            prerender: 90
        },
        script: {
            async: 30,
            defer: 80,
            sync: 50
        },
        style: {
            imported: 40,
            sync: 60
        }
    },
    zg = /@import/,
    pr = e => e === "" || e === !0;

function Jg(e, t) {
    if (typeof t.tagPriority == "number") return t.tagPriority;
    let n = 100;
    const r = Xg[t.tagPriority] || 0,
        s = e.resolvedOptions.disableCapoSorting ? {
            link: {},
            script: {},
            style: {}
        } : yl;
    if (t.tag in _l) n = _l[t.tag];
    else if (t.tag === "meta") {
        const o = t.props["http-equiv"] === "content-security-policy" ? "content-security-policy" : t.props.charset ? "charset" : t.props.name === "viewport" ? "viewport" : null;
        o && (n = yl.meta[o])
    } else if (t.tag === "link" && t.props.rel) n = s.link[t.props.rel];
    else if (t.tag === "script") {
        const o = String(t.props.type);
        pr(t.props.async) ? n = s.script.async : t.props.src && !pr(t.props.defer) && !pr(t.props.async) && o !== "module" && !o.endsWith("json") || t.innerHTML && !o.endsWith("json") ? n = s.script.sync : (pr(t.props.defer) && t.props.src && !pr(t.props.async) || o === "module") && (n = s.script.defer)
    } else t.tag === "style" && (n = t.innerHTML && zg.test(t.innerHTML) ? s.style.imported : s.style.sync);
    return (n || 100) + r
}

function vl(e, t) {
    const n = typeof t == "function" ? t(e) : t,
        r = n.key || String(e.plugins.size + 1);
    e.plugins.get(r) || (e.plugins.set(r, n), e.hooks.addHooks(n.hooks || {}))
}

function Qg(e = {}) {
    const t = uf();
    t.addHooks(e.hooks || {});
    const n = !e.document,
        r = new Map,
        s = new Map,
        o = new Set,
        i = {
            _entryCount: 1,
            plugins: s,
            dirty: !1,
            resolvedOptions: e,
            hooks: t,
            ssr: n,
            entries: r,
            headEntries() {
                return [...r.values()]
            },
            use: a => vl(i, a),
            push(a, l) {
                const u = {
                    ...l || {}
                };
                delete u.head;
                const c = u._index ?? i._entryCount++,
                    f = {
                        _i: c,
                        input: a,
                        options: u
                    },
                    d = {
                        _poll(p = !1) {
                            i.dirty = !0, !p && o.add(c), t.callHook("entries:updated", i)
                        },
                        dispose() {
                            r.delete(c) && i.invalidate()
                        },
                        patch(p) {
                            (!u.mode || u.mode === "server" && n || u.mode === "client" && !n) && (f.input = p, r.set(c, f), d._poll())
                        }
                    };
                return d.patch(a), d
            },
            async resolveTags() {
                const a = {
                    tagMap: new Map,
                    tags: [],
                    entries: [...i.entries.values()]
                };
                for (await t.callHook("entries:resolve", a); o.size;) {
                    const d = o.values().next().value;
                    o.delete(d);
                    const p = r.get(d);
                    if (p) {
                        const E = {
                            tags: Yg(p.input, e.propResolvers || []).map(_ => Object.assign(_, p.options)),
                            entry: p
                        };
                        await t.callHook("entries:normalize", E), p._tags = E.tags.map((_, C) => (_._w = Jg(i, _), _._p = (p._i << 10) + C, _._d = di(_), _))
                    }
                }
                let l = !1;
                a.entries.flatMap(d => (d._tags || []).map(p => ({
                    ...p,
                    props: {
                        ...p.props
                    }
                }))).sort(gl).reduce((d, p) => {
                    const E = String(p._d || p._p);
                    if (!d.has(E)) return d.set(E, p);
                    const _ = d.get(E);
                    if ((p?.tagDuplicateStrategy || (Vg.has(p.tag) ? "merge" : null) || (p.key && p.key === _.key ? "merge" : null)) === "merge") {
                        const y = {
                            ..._.props
                        };
                        Object.entries(p.props).forEach(([b, h]) => y[b] = b === "style" ? new Map([..._.props.style || new Map, ...h]) : b === "class" ? new Set([..._.props.class || new Set, ...h]) : h), d.set(E, {
                            ...p,
                            props: y
                        })
                    } else p._p >> 10 === _._p >> 10 && p.tag === "meta" && yf(E) ? (d.set(E, Object.assign([...Array.isArray(_) ? _ : [_], p], p)), l = !0) : (p._w === _._w ? p._p > _._p : p?._w < _?._w) && d.set(E, p);
                    return d
                }, a.tagMap);
                const u = a.tagMap.get("title"),
                    c = a.tagMap.get("titleTemplate");
                if (i._title = u?.textContent, c) {
                    const d = c?.textContent;
                    if (i._titleTemplate = d, d) {
                        let p = typeof d == "function" ? d(u?.textContent) : d;
                        typeof p == "string" && !i.plugins.has("template-params") && (p = p.replace("%s", u?.textContent || "")), u ? p === null ? a.tagMap.delete("title") : a.tagMap.set("title", {
                            ...u,
                            textContent: p
                        }) : (c.tag = "title", c.textContent = p)
                    }
                }
                a.tags = Array.from(a.tagMap.values()), l && (a.tags = a.tags.flat().sort(gl)), await t.callHook("tags:beforeResolve", a), await t.callHook("tags:resolve", a), await t.callHook("tags:afterResolve", a);
                const f = [];
                for (const d of a.tags) {
                    const {
                        innerHTML: p,
                        tag: E,
                        props: _
                    } = d;
                    if (Hg.has(E) && !(Object.keys(_).length === 0 && !d.innerHTML && !d.textContent) && !(E === "meta" && !_.content && !_["http-equiv"] && !_.charset)) {
                        if (E === "script" && p) {
                            if (String(_.type).endsWith("json")) {
                                const C = typeof p == "string" ? p : JSON.stringify(p);
                                d.innerHTML = C.replace(/</g, "\\u003C")
                            } else typeof p == "string" && (d.innerHTML = p.replace(new RegExp(`</${E}`, "g"), `<\\/${E}`));
                            d._d = di(d)
                        }
                        f.push(d)
                    }
                }
                return f
            },
            invalidate() {
                for (const a of r.values()) o.add(a._i);
                i.dirty = !0, t.callHook("entries:updated", i)
            }
        };
    return (e?.plugins || []).forEach(a => vl(i, a)), i.hooks.callHook("init", i), e.init?.forEach(a => a && i.push(a)), i
}
async function ta(e, t = {}) {
    const n = t.document || e.resolvedOptions.document;
    if (!n || !e.dirty) return;
    const r = {
        shouldRender: !0,
        tags: []
    };
    if (await e.hooks.callHook("dom:beforeRender", r), !!r.shouldRender) return e._domUpdatePromise || (e._domUpdatePromise = new Promise(async s => {
        const o = new Map,
            i = new Promise(p => {
                e.resolveTags().then(E => {
                    p(E.map(_ => {
                        const C = o.get(_._d) || 0,
                            y = {
                                tag: _,
                                id: (C ? `${_._d}:${C}` : _._d) || ml(_),
                                shouldRender: !0
                            };
                        return _._d && yf(_._d) && o.set(_._d, C + 1), y
                    }))
                })
            });
        let a = e._dom;
        if (!a) {
            a = {
                title: n.title,
                elMap: new Map().set("htmlAttrs", n.documentElement).set("bodyAttrs", n.body)
            };
            for (const p of ["body", "head"]) {
                const E = n[p]?.children;
                for (const _ of E) {
                    const C = _.tagName.toLowerCase();
                    if (!hl.has(C)) continue;
                    const y = vf({
                        tag: C,
                        props: {}
                    }, {
                        innerHTML: _.innerHTML,
                        ..._.getAttributeNames().reduce((b, h) => (b[h] = _.getAttribute(h), b), {}) || {}
                    });
                    if (y.key = _.getAttribute("data-hid") || void 0, y._d = di(y) || ml(y), a.elMap.has(y._d)) {
                        let b = 1,
                            h = y._d;
                        for (; a.elMap.has(h);) h = `${y._d}:${b++}`;
                        a.elMap.set(h, _)
                    } else a.elMap.set(y._d, _)
                }
            }
        }
        a.pendingSideEffects = {
            ...a.sideEffects
        }, a.sideEffects = {};

        function l(p, E, _) {
            const C = `${p}:${E}`;
            a.sideEffects[C] = _, delete a.pendingSideEffects[C]
        }

        function u({
            id: p,
            $el: E,
            tag: _
        }) {
            const C = _.tag.endsWith("Attrs");
            a.elMap.set(p, E), C || (_.textContent && _.textContent !== E.textContent && (E.textContent = _.textContent), _.innerHTML && _.innerHTML !== E.innerHTML && (E.innerHTML = _.innerHTML), l(p, "el", () => {
                E?.remove(), a.elMap.delete(p)
            }));
            for (const y in _.props) {
                if (!Object.prototype.hasOwnProperty.call(_.props, y)) continue;
                const b = _.props[y];
                if (y.startsWith("on") && typeof b == "function") {
                    const g = E?.dataset;
                    if (g && g[`${y}fired`]) {
                        const T = y.slice(0, -5);
                        b.call(E, new Event(T.substring(2)))
                    }
                    E.getAttribute(`data-${y}`) !== "" && ((_.tag === "bodyAttrs" ? n.defaultView : E).addEventListener(y.substring(2), b.bind(E)), E.setAttribute(`data-${y}`, ""));
                    continue
                }
                const h = `attr:${y}`;
                if (y === "class") {
                    if (!b) continue;
                    for (const g of b) C && l(p, `${h}:${g}`, () => E.classList.remove(g)), !E.classList.contains(g) && E.classList.add(g)
                } else if (y === "style") {
                    if (!b) continue;
                    for (const [g, T] of b) l(p, `${h}:${g}`, () => {
                        E.style.removeProperty(g)
                    }), E.style.setProperty(g, T)
                } else b !== !1 && b !== null && (E.getAttribute(y) !== b && E.setAttribute(y, b === !0 ? "" : String(b)), C && l(p, h, () => E.removeAttribute(y)))
            }
        }
        const c = [],
            f = {
                bodyClose: void 0,
                bodyOpen: void 0,
                head: void 0
            },
            d = await i;
        for (const p of d) {
            const {
                tag: E,
                shouldRender: _,
                id: C
            } = p;
            if (_) {
                if (E.tag === "title") {
                    n.title = E.textContent, l("title", "", () => n.title = a.title);
                    continue
                }
                p.$el = p.$el || a.elMap.get(C), p.$el ? u(p) : hl.has(E.tag) && c.push(p)
            }
        }
        for (const p of c) {
            const E = p.tag.tagPosition || "head";
            p.$el = n.createElement(p.tag.tag), u(p), f[E] = f[E] || n.createDocumentFragment(), f[E].appendChild(p.$el)
        }
        for (const p of d) await e.hooks.callHook("dom:renderTag", p, n, l);
        f.head && n.head.appendChild(f.head), f.bodyOpen && n.body.insertBefore(f.bodyOpen, n.body.firstChild), f.bodyClose && n.body.appendChild(f.bodyClose);
        for (const p in a.pendingSideEffects) a.pendingSideEffects[p]();
        e._dom = a, await e.hooks.callHook("dom:rendered", {
            renders: d
        }), s()
    }).finally(() => {
        e._domUpdatePromise = void 0, e.dirty = !1
    })), e._domUpdatePromise
}

function Zg(e = {}) {
    const t = e.domOptions?.render || ta;
    e.document = e.document || (typeof window < "u" ? document : void 0);
    const n = e.document?.head.querySelector('script[id="unhead:payload"]')?.innerHTML || !1;
    return Qg({
        ...e,
        plugins: [...e.plugins || [], {
            key: "client",
            hooks: {
                "entries:updated": t
            }
        }],
        init: [n ? JSON.parse(n) : !1, ...e.init || []]
    })
}

function e_(e, t) {
    let n = 0;
    return () => {
        const r = ++n;
        t(() => {
            n === r && e()
        })
    }
}
const t_ = (e, t) => Se(t) ? fp(t) : t,
    na = "usehead";

function n_(e) {
    return {
        install(n) {
            n.config.globalProperties.$unhead = e, n.config.globalProperties.$head = e, n.provide(na, e)
        }
    }.install
}

function r_() {
    if (Ys()) {
        const e = $e(na);
        if (!e) throw new Error("useHead() was called without provide context, ensure you call it through the setup() function.");
        return e
    }
    throw new Error("useHead() was called without provide context, ensure you call it through the setup() function.")
}

function s_(e, t = {}) {
    const n = t.head || r_();
    return n.ssr ? n.push(e || {}, t) : o_(n, e, t)
}

function o_(e, t, n = {}) {
    const r = bt(!1);
    let s;
    return Tp(() => {
        const i = r.value ? {} : Os(t, t_);
        s ? s.patch(i) : s = e.push(i, n)
    }), en() && (jr(() => {
        s.dispose()
    }), Ki(() => {
        r.value = !0
    }), Wi(() => {
        r.value = !1
    })), s
}

function i_(e = {}) {
    const t = Zg({
        domOptions: {
            render: e_(() => ta(t), n => setTimeout(n, 0))
        },
        ...e
    });
    return t.install = n_(t), t
}
const a_ = {
        disableDefaults: !0
    },
    l_ = Qe({
        name: "nuxt:head",
        enforce: "pre",
        setup(e) {
            const t = i_(a_);
            e.vueApp.use(t);
            {
                let n = !0;
                const r = async () => {
                    n = !1, await ta(t)
                };
                t.hooks.hook("dom:beforeRender", s => {
                    s.shouldRender = !n
                }), e.hooks.hook("page:start", () => {
                    n = !0
                }), e.hooks.hook("page:finish", () => {
                    e.isHydrating || r()
                }), e.hooks.hook("app:error", r), e.hooks.hook("app:suspense:resolve", r)
            }
        }
    });
const Fn = typeof document < "u";

function bf(e) {
    return typeof e == "object" || "displayName" in e || "props" in e || "__vccOpts" in e
}

function c_(e) {
    return e.__esModule || e[Symbol.toStringTag] === "Module" || e.default && bf(e.default)
}
const de = Object.assign;

function Ao(e, t) {
    const n = {};
    for (const r in t) {
        const s = t[r];
        n[r] = Rt(s) ? s.map(e) : e(s)
    }
    return n
}
const Tr = () => {},
    Rt = Array.isArray;

function bl(e, t) {
    const n = {};
    for (const r in e) n[r] = r in t ? t[r] : e[r];
    return n
}
const Ef = /#/g,
    u_ = /&/g,
    f_ = /\//g,
    d_ = /=/g,
    p_ = /\?/g,
    wf = /\+/g,
    h_ = /%5B/g,
    m_ = /%5D/g,
    Cf = /%5E/g,
    g_ = /%60/g,
    Rf = /%7B/g,
    __ = /%7C/g,
    Tf = /%7D/g,
    y_ = /%20/g;

function ra(e) {
    return e == null ? "" : encodeURI("" + e).replace(__, "|").replace(h_, "[").replace(m_, "]")
}

function v_(e) {
    return ra(e).replace(Rf, "{").replace(Tf, "}").replace(Cf, "^")
}

function pi(e) {
    return ra(e).replace(wf, "%2B").replace(y_, "+").replace(Ef, "%23").replace(u_, "%26").replace(g_, "`").replace(Rf, "{").replace(Tf, "}").replace(Cf, "^")
}

function b_(e) {
    return pi(e).replace(d_, "%3D")
}

function E_(e) {
    return ra(e).replace(Ef, "%23").replace(p_, "%3F")
}

function w_(e) {
    return E_(e).replace(f_, "%2F")
}

function kr(e) {
    if (e == null) return null;
    try {
        return decodeURIComponent("" + e)
    } catch {}
    return "" + e
}
const C_ = /\/$/,
    R_ = e => e.replace(C_, "");

function Po(e, t, n = "/") {
    let r, s = {},
        o = "",
        i = "";
    const a = t.indexOf("#");
    let l = t.indexOf("?");
    return l = a >= 0 && l > a ? -1 : l, l >= 0 && (r = t.slice(0, l), o = t.slice(l, a > 0 ? a : t.length), s = e(o.slice(1))), a >= 0 && (r = r || t.slice(0, a), i = t.slice(a, t.length)), r = A_(r ?? t, n), {
        fullPath: r + o + i,
        path: r,
        query: s,
        hash: kr(i)
    }
}

function T_(e, t) {
    const n = t.query ? e(t.query) : "";
    return t.path + (n && "?") + n + (t.hash || "")
}

function El(e, t) {
    return !t || !e.toLowerCase().startsWith(t.toLowerCase()) ? e : e.slice(t.length) || "/"
}

function L_(e, t, n) {
    const r = t.matched.length - 1,
        s = n.matched.length - 1;
    return r > -1 && r === s && rr(t.matched[r], n.matched[s]) && Lf(t.params, n.params) && e(t.query) === e(n.query) && t.hash === n.hash
}

function rr(e, t) {
    return (e.aliasOf || e) === (t.aliasOf || t)
}

function Lf(e, t) {
    if (Object.keys(e).length !== Object.keys(t).length) return !1;
    for (var n in e)
        if (!S_(e[n], t[n])) return !1;
    return !0
}

function S_(e, t) {
    return Rt(e) ? wl(e, t) : Rt(t) ? wl(t, e) : e?.valueOf() === t?.valueOf()
}

function wl(e, t) {
    return Rt(t) ? e.length === t.length && e.every((n, r) => n === t[r]) : e.length === 1 && e[0] === t
}

function A_(e, t) {
    if (e.startsWith("/")) return e;
    if (!e) return t;
    const n = t.split("/"),
        r = e.split("/"),
        s = r[r.length - 1];
    (s === ".." || s === ".") && r.push("");
    let o = n.length - 1,
        i, a;
    for (i = 0; i < r.length; i++)
        if (a = r[i], a !== ".")
            if (a === "..") o > 1 && o--;
            else break;
    return n.slice(0, o).join("/") + "/" + r.slice(i).join("/")
}
const ct = {
    path: "/",
    name: void 0,
    params: {},
    query: {},
    hash: "",
    fullPath: "/",
    matched: [],
    meta: {},
    redirectedFrom: void 0
};
let hi = (function(e) {
        return e.pop = "pop", e.push = "push", e
    })({}),
    Oo = (function(e) {
        return e.back = "back", e.forward = "forward", e.unknown = "", e
    })({});

function P_(e) {
    if (!e)
        if (Fn) {
            const t = document.querySelector("base");
            e = t && t.getAttribute("href") || "/", e = e.replace(/^\w+:\/\/[^\/]+/, "")
        } else e = "/";
    return e[0] !== "/" && e[0] !== "#" && (e = "/" + e), R_(e)
}
const O_ = /^[^#]+#/;

function I_(e, t) {
    return e.replace(O_, "#") + t
}

function k_(e, t) {
    const n = document.documentElement.getBoundingClientRect(),
        r = e.getBoundingClientRect();
    return {
        behavior: t.behavior,
        left: r.left - n.left - (t.left || 0),
        top: r.top - n.top - (t.top || 0)
    }
}
const ro = () => ({
    left: window.scrollX,
    top: window.scrollY
});

function N_(e) {
    let t;
    if ("el" in e) {
        const n = e.el,
            r = typeof n == "string" && n.startsWith("#"),
            s = typeof n == "string" ? r ? document.getElementById(n.slice(1)) : document.querySelector(n) : n;
        if (!s) return;
        t = k_(s, e)
    } else t = e;
    "scrollBehavior" in document.documentElement.style ? window.scrollTo(t) : window.scrollTo(t.left != null ? t.left : window.scrollX, t.top != null ? t.top : window.scrollY)
}

function Cl(e, t) {
    return (history.state ? history.state.position - t : -1) + e
}
const mi = new Map;

function x_(e, t) {
    mi.set(e, t)
}

function M_(e) {
    const t = mi.get(e);
    return mi.delete(e), t
}

function D_(e) {
    return typeof e == "string" || e && typeof e == "object"
}

function Sf(e) {
    return typeof e == "string" || typeof e == "symbol"
}
let Ae = (function(e) {
    return e[e.MATCHER_NOT_FOUND = 1] = "MATCHER_NOT_FOUND", e[e.NAVIGATION_GUARD_REDIRECT = 2] = "NAVIGATION_GUARD_REDIRECT", e[e.NAVIGATION_ABORTED = 4] = "NAVIGATION_ABORTED", e[e.NAVIGATION_CANCELLED = 8] = "NAVIGATION_CANCELLED", e[e.NAVIGATION_DUPLICATED = 16] = "NAVIGATION_DUPLICATED", e
})({});
const Af = Symbol("");
Ae.MATCHER_NOT_FOUND + "", Ae.NAVIGATION_GUARD_REDIRECT + "", Ae.NAVIGATION_ABORTED + "", Ae.NAVIGATION_CANCELLED + "", Ae.NAVIGATION_DUPLICATED + "";

function sr(e, t) {
    return de(new Error, {
        type: e,
        [Af]: !0
    }, t)
}

function Ut(e, t) {
    return e instanceof Error && Af in e && (t == null || !!(e.type & t))
}
const F_ = ["params", "query", "hash"];

function $_(e) {
    if (typeof e == "string") return e;
    if (e.path != null) return e.path;
    const t = {};
    for (const n of F_) n in e && (t[n] = e[n]);
    return JSON.stringify(t, null, 2)
}

function H_(e) {
    const t = {};
    if (e === "" || e === "?") return t;
    const n = (e[0] === "?" ? e.slice(1) : e).split("&");
    for (let r = 0; r < n.length; ++r) {
        const s = n[r].replace(wf, " "),
            o = s.indexOf("="),
            i = kr(o < 0 ? s : s.slice(0, o)),
            a = o < 0 ? null : kr(s.slice(o + 1));
        if (i in t) {
            let l = t[i];
            Rt(l) || (l = t[i] = [l]), l.push(a)
        } else t[i] = a
    }
    return t
}

function Rl(e) {
    let t = "";
    for (let n in e) {
        const r = e[n];
        if (n = b_(n), r == null) {
            r !== void 0 && (t += (t.length ? "&" : "") + n);
            continue
        }(Rt(r) ? r.map(s => s && pi(s)) : [r && pi(r)]).forEach(s => {
            s !== void 0 && (t += (t.length ? "&" : "") + n, s != null && (t += "=" + s))
        })
    }
    return t
}

function U_(e) {
    const t = {};
    for (const n in e) {
        const r = e[n];
        r !== void 0 && (t[n] = Rt(r) ? r.map(s => s == null ? null : "" + s) : r == null ? r : "" + r)
    }
    return t
}
const Pf = Symbol(""),
    Tl = Symbol(""),
    sa = Symbol(""),
    oa = Symbol(""),
    gi = Symbol("");

function hr() {
    let e = [];

    function t(r) {
        return e.push(r), () => {
            const s = e.indexOf(r);
            s > -1 && e.splice(s, 1)
        }
    }

    function n() {
        e = []
    }
    return {
        add: t,
        list: () => e.slice(),
        reset: n
    }
}

function j_(e, t, n) {
    const r = () => {
        e[t].delete(n)
    };
    zs(r), Ki(r), Wi(() => {
        e[t].add(n)
    }), e[t].add(n)
}

function n0(e) {
    const t = $e(Pf, {}).value;
    t && j_(t, "leaveGuards", e)
}

function an(e, t, n, r, s, o = i => i()) {
    const i = r && (r.enterCallbacks[s] = r.enterCallbacks[s] || []);
    return () => new Promise((a, l) => {
        const u = d => {
                d === !1 ? l(sr(Ae.NAVIGATION_ABORTED, {
                    from: n,
                    to: t
                })) : d instanceof Error ? l(d) : D_(d) ? l(sr(Ae.NAVIGATION_GUARD_REDIRECT, {
                    from: t,
                    to: d
                })) : (i && r.enterCallbacks[s] === i && typeof d == "function" && i.push(d), a())
            },
            c = o(() => e.call(r && r.instances[s], t, n, u));
        let f = Promise.resolve(c);
        e.length < 3 && (f = f.then(u)), f.catch(d => l(d))
    })
}

function Io(e, t, n, r, s = o => o()) {
    const o = [];
    for (const i of e)
        for (const a in i.components) {
            let l = i.components[a];
            if (!(t !== "beforeRouteEnter" && !i.instances[a]))
                if (bf(l)) {
                    const u = (l.__vccOpts || l)[t];
                    u && o.push(an(u, n, r, i, a, s))
                } else {
                    let u = l();
                    o.push(() => u.then(c => {
                        if (!c) throw new Error(`Couldn't resolve component "${a}" at "${i.path}"`);
                        const f = c_(c) ? c.default : c;
                        i.mods[a] = c, i.components[a] = f;
                        const d = (f.__vccOpts || f)[t];
                        return d && an(d, n, r, i, a, s)()
                    }))
                }
        }
    return o
}

function V_(e, t) {
    const n = [],
        r = [],
        s = [],
        o = Math.max(t.matched.length, e.matched.length);
    for (let i = 0; i < o; i++) {
        const a = t.matched[i];
        a && (e.matched.find(u => rr(u, a)) ? r.push(a) : n.push(a));
        const l = e.matched[i];
        l && (t.matched.find(u => rr(u, l)) || s.push(l))
    }
    return [n, r, s]
}
let B_ = () => location.protocol + "//" + location.host;

function Of(e, t) {
    const {
        pathname: n,
        search: r,
        hash: s
    } = t, o = e.indexOf("#");
    if (o > -1) {
        let i = s.includes(e.slice(o)) ? e.slice(o).length : 1,
            a = s.slice(i);
        return a[0] !== "/" && (a = "/" + a), El(a, "")
    }
    return El(n, e) + r + s
}

function W_(e, t, n, r) {
    let s = [],
        o = [],
        i = null;
    const a = ({
        state: d
    }) => {
        const p = Of(e, location),
            E = n.value,
            _ = t.value;
        let C = 0;
        if (d) {
            if (n.value = p, t.value = d, i && i === E) {
                i = null;
                return
            }
            C = _ ? d.position - _.position : 0
        } else r(p);
        s.forEach(y => {
            y(n.value, E, {
                delta: C,
                type: hi.pop,
                direction: C ? C > 0 ? Oo.forward : Oo.back : Oo.unknown
            })
        })
    };

    function l() {
        i = n.value
    }

    function u(d) {
        s.push(d);
        const p = () => {
            const E = s.indexOf(d);
            E > -1 && s.splice(E, 1)
        };
        return o.push(p), p
    }

    function c() {
        if (document.visibilityState === "hidden") {
            const {
                history: d
            } = window;
            if (!d.state) return;
            d.replaceState(de({}, d.state, {
                scroll: ro()
            }), "")
        }
    }

    function f() {
        for (const d of o) d();
        o = [], window.removeEventListener("popstate", a), window.removeEventListener("pagehide", c), document.removeEventListener("visibilitychange", c)
    }
    return window.addEventListener("popstate", a), window.addEventListener("pagehide", c), document.addEventListener("visibilitychange", c), {
        pauseListeners: l,
        listen: u,
        destroy: f
    }
}

function Ll(e, t, n, r = !1, s = !1) {
    return {
        back: e,
        current: t,
        forward: n,
        replaced: r,
        position: window.history.length,
        scroll: s ? ro() : null
    }
}

function K_(e) {
    const {
        history: t,
        location: n
    } = window, r = {
        value: Of(e, n)
    }, s = {
        value: t.state
    };
    s.value || o(r.value, {
        back: null,
        current: r.value,
        forward: null,
        position: t.length - 1,
        replaced: !0,
        scroll: null
    }, !0);

    function o(l, u, c) {
        const f = e.indexOf("#"),
            d = f > -1 ? (n.host && document.querySelector("base") ? e : e.slice(f)) + l : B_() + e + l;
        try {
            t[c ? "replaceState" : "pushState"](u, "", d), s.value = u
        } catch (p) {
            console.error(p), n[c ? "replace" : "assign"](d)
        }
    }

    function i(l, u) {
        o(l, de({}, t.state, Ll(s.value.back, l, s.value.forward, !0), u, {
            position: s.value.position
        }), !0), r.value = l
    }

    function a(l, u) {
        const c = de({}, s.value, t.state, {
            forward: l,
            scroll: ro()
        });
        o(c.current, c, !0), o(l, de({}, Ll(r.value, l, null), {
            position: c.position + 1
        }, u), !1), r.value = l
    }
    return {
        location: r,
        state: s,
        push: a,
        replace: i
    }
}

function G_(e) {
    e = P_(e);
    const t = K_(e),
        n = W_(e, t.state, t.location, t.replace);

    function r(o, i = !0) {
        i || n.pauseListeners(), history.go(o)
    }
    const s = de({
        location: "",
        base: e,
        go: r,
        createHref: I_.bind(null, e)
    }, t, n);
    return Object.defineProperty(s, "location", {
        enumerable: !0,
        get: () => t.location.value
    }), Object.defineProperty(s, "state", {
        enumerable: !0,
        get: () => t.state.value
    }), s
}
let Ln = (function(e) {
    return e[e.Static = 0] = "Static", e[e.Param = 1] = "Param", e[e.Group = 2] = "Group", e
})({});
var De = (function(e) {
    return e[e.Static = 0] = "Static", e[e.Param = 1] = "Param", e[e.ParamRegExp = 2] = "ParamRegExp", e[e.ParamRegExpEnd = 3] = "ParamRegExpEnd", e[e.EscapeNext = 4] = "EscapeNext", e
})(De || {});
const q_ = {
        type: Ln.Static,
        value: ""
    },
    Y_ = /[a-zA-Z0-9_]/;

function X_(e) {
    if (!e) return [
        []
    ];
    if (e === "/") return [
        [q_]
    ];
    if (!e.startsWith("/")) throw new Error(`Invalid path "${e}"`);

    function t(p) {
        throw new Error(`ERR (${n})/"${u}": ${p}`)
    }
    let n = De.Static,
        r = n;
    const s = [];
    let o;

    function i() {
        o && s.push(o), o = []
    }
    let a = 0,
        l, u = "",
        c = "";

    function f() {
        u && (n === De.Static ? o.push({
            type: Ln.Static,
            value: u
        }) : n === De.Param || n === De.ParamRegExp || n === De.ParamRegExpEnd ? (o.length > 1 && (l === "*" || l === "+") && t(`A repeatable param (${u}) must be alone in its segment. eg: '/:ids+.`), o.push({
            type: Ln.Param,
            value: u,
            regexp: c,
            repeatable: l === "*" || l === "+",
            optional: l === "*" || l === "?"
        })) : t("Invalid state to consume buffer"), u = "")
    }

    function d() {
        u += l
    }
    for (; a < e.length;) {
        if (l = e[a++], l === "\\" && n !== De.ParamRegExp) {
            r = n, n = De.EscapeNext;
            continue
        }
        switch (n) {
            case De.Static:
                l === "/" ? (u && f(), i()) : l === ":" ? (f(), n = De.Param) : d();
                break;
            case De.EscapeNext:
                d(), n = r;
                break;
            case De.Param:
                l === "(" ? n = De.ParamRegExp : Y_.test(l) ? d() : (f(), n = De.Static, l !== "*" && l !== "?" && l !== "+" && a--);
                break;
            case De.ParamRegExp:
                l === ")" ? c[c.length - 1] == "\\" ? c = c.slice(0, -1) + l : n = De.ParamRegExpEnd : c += l;
                break;
            case De.ParamRegExpEnd:
                f(), n = De.Static, l !== "*" && l !== "?" && l !== "+" && a--, c = "";
                break;
            default:
                t("Unknown state");
                break
        }
    }
    return n === De.ParamRegExp && t(`Unfinished custom RegExp for param "${u}"`), f(), i(), s
}
const Sl = "[^/]+?",
    z_ = {
        sensitive: !1,
        strict: !1,
        start: !0,
        end: !0
    };
var ze = (function(e) {
    return e[e._multiplier = 10] = "_multiplier", e[e.Root = 90] = "Root", e[e.Segment = 40] = "Segment", e[e.SubSegment = 30] = "SubSegment", e[e.Static = 40] = "Static", e[e.Dynamic = 20] = "Dynamic", e[e.BonusCustomRegExp = 10] = "BonusCustomRegExp", e[e.BonusWildcard = -50] = "BonusWildcard", e[e.BonusRepeatable = -20] = "BonusRepeatable", e[e.BonusOptional = -8] = "BonusOptional", e[e.BonusStrict = .7000000000000001] = "BonusStrict", e[e.BonusCaseSensitive = .25] = "BonusCaseSensitive", e
})(ze || {});
const J_ = /[.+*?^${}()[\]/\\]/g;

function Q_(e, t) {
    const n = de({}, z_, t),
        r = [];
    let s = n.start ? "^" : "";
    const o = [];
    for (const u of e) {
        const c = u.length ? [] : [ze.Root];
        n.strict && !u.length && (s += "/");
        for (let f = 0; f < u.length; f++) {
            const d = u[f];
            let p = ze.Segment + (n.sensitive ? ze.BonusCaseSensitive : 0);
            if (d.type === Ln.Static) f || (s += "/"), s += d.value.replace(J_, "\\$&"), p += ze.Static;
            else if (d.type === Ln.Param) {
                const {
                    value: E,
                    repeatable: _,
                    optional: C,
                    regexp: y
                } = d;
                o.push({
                    name: E,
                    repeatable: _,
                    optional: C
                });
                const b = y || Sl;
                if (b !== Sl) {
                    p += ze.BonusCustomRegExp;
                    try {
                        `${b}`
                    } catch (g) {
                        throw new Error(`Invalid custom RegExp for param "${E}" (${b}): ` + g.message)
                    }
                }
                let h = _ ? `((?:${b})(?:/(?:${b}))*)` : `(${b})`;
                f || (h = C && u.length < 2 ? `(?:/${h})` : "/" + h), C && (h += "?"), s += h, p += ze.Dynamic, C && (p += ze.BonusOptional), _ && (p += ze.BonusRepeatable), b === ".*" && (p += ze.BonusWildcard)
            }
            c.push(p)
        }
        r.push(c)
    }
    if (n.strict && n.end) {
        const u = r.length - 1;
        r[u][r[u].length - 1] += ze.BonusStrict
    }
    n.strict || (s += "/?"), n.end ? s += "$" : n.strict && !s.endsWith("/") && (s += "(?:/|$)");
    const i = new RegExp(s, n.sensitive ? "" : "i");

    function a(u) {
        const c = u.match(i),
            f = {};
        if (!c) return null;
        for (let d = 1; d < c.length; d++) {
            const p = c[d] || "",
                E = o[d - 1];
            f[E.name] = p && E.repeatable ? p.split("/") : p
        }
        return f
    }

    function l(u) {
        let c = "",
            f = !1;
        for (const d of e) {
            (!f || !c.endsWith("/")) && (c += "/"), f = !1;
            for (const p of d)
                if (p.type === Ln.Static) c += p.value;
                else if (p.type === Ln.Param) {
                const {
                    value: E,
                    repeatable: _,
                    optional: C
                } = p, y = E in u ? u[E] : "";
                if (Rt(y) && !_) throw new Error(`Provided param "${E}" is an array but it is not repeatable (* or + modifiers)`);
                const b = Rt(y) ? y.join("/") : y;
                if (!b)
                    if (C) d.length < 2 && (c.endsWith("/") ? c = c.slice(0, -1) : f = !0);
                    else throw new Error(`Missing required param "${E}"`);
                c += b
            }
        }
        return c || "/"
    }
    return {
        re: i,
        score: r,
        keys: o,
        parse: a,
        stringify: l
    }
}

function Z_(e, t) {
    let n = 0;
    for (; n < e.length && n < t.length;) {
        const r = t[n] - e[n];
        if (r) return r;
        n++
    }
    return e.length < t.length ? e.length === 1 && e[0] === ze.Static + ze.Segment ? -1 : 1 : e.length > t.length ? t.length === 1 && t[0] === ze.Static + ze.Segment ? 1 : -1 : 0
}

function If(e, t) {
    let n = 0;
    const r = e.score,
        s = t.score;
    for (; n < r.length && n < s.length;) {
        const o = Z_(r[n], s[n]);
        if (o) return o;
        n++
    }
    if (Math.abs(s.length - r.length) === 1) {
        if (Al(r)) return 1;
        if (Al(s)) return -1
    }
    return s.length - r.length
}

function Al(e) {
    const t = e[e.length - 1];
    return e.length > 0 && t[t.length - 1] < 0
}
const ey = {
    strict: !1,
    end: !0,
    sensitive: !1
};

function ty(e, t, n) {
    const r = Q_(X_(e.path), n),
        s = de(r, {
            record: e,
            parent: t,
            children: [],
            alias: []
        });
    return t && !s.record.aliasOf == !t.record.aliasOf && t.children.push(s), s
}

function ny(e, t) {
    const n = [],
        r = new Map;
    t = bl(ey, t);

    function s(f) {
        return r.get(f)
    }

    function o(f, d, p) {
        const E = !p,
            _ = Ol(f);
        _.aliasOf = p && p.record;
        const C = bl(t, f),
            y = [_];
        if ("alias" in f) {
            const g = typeof f.alias == "string" ? [f.alias] : f.alias;
            for (const T of g) y.push(Ol(de({}, _, {
                components: p ? p.record.components : _.components,
                path: T,
                aliasOf: p ? p.record : _
            })))
        }
        let b, h;
        for (const g of y) {
            const {
                path: T
            } = g;
            if (d && T[0] !== "/") {
                const A = d.record.path,
                    P = A[A.length - 1] === "/" ? "" : "/";
                g.path = d.record.path + (T && P + T)
            }
            if (b = ty(g, d, C), p ? p.alias.push(b) : (h = h || b, h !== b && h.alias.push(b), E && f.name && !Il(b) && i(f.name)), kf(b) && l(b), _.children) {
                const A = _.children;
                for (let P = 0; P < A.length; P++) o(A[P], b, p && p.children[P])
            }
            p = p || b
        }
        return h ? () => {
            i(h)
        } : Tr
    }

    function i(f) {
        if (Sf(f)) {
            const d = r.get(f);
            d && (r.delete(f), n.splice(n.indexOf(d), 1), d.children.forEach(i), d.alias.forEach(i))
        } else {
            const d = n.indexOf(f);
            d > -1 && (n.splice(d, 1), f.record.name && r.delete(f.record.name), f.children.forEach(i), f.alias.forEach(i))
        }
    }

    function a() {
        return n
    }

    function l(f) {
        const d = oy(f, n);
        n.splice(d, 0, f), f.record.name && !Il(f) && r.set(f.record.name, f)
    }

    function u(f, d) {
        let p, E = {},
            _, C;
        if ("name" in f && f.name) {
            if (p = r.get(f.name), !p) throw sr(Ae.MATCHER_NOT_FOUND, {
                location: f
            });
            C = p.record.name, E = de(Pl(d.params, p.keys.filter(h => !h.optional).concat(p.parent ? p.parent.keys.filter(h => h.optional) : []).map(h => h.name)), f.params && Pl(f.params, p.keys.map(h => h.name))), _ = p.stringify(E)
        } else if (f.path != null) _ = f.path, p = n.find(h => h.re.test(_)), p && (E = p.parse(_), C = p.record.name);
        else {
            if (p = d.name ? r.get(d.name) : n.find(h => h.re.test(d.path)), !p) throw sr(Ae.MATCHER_NOT_FOUND, {
                location: f,
                currentLocation: d
            });
            C = p.record.name, E = de({}, d.params, f.params), _ = p.stringify(E)
        }
        const y = [];
        let b = p;
        for (; b;) y.unshift(b.record), b = b.parent;
        return {
            name: C,
            path: _,
            params: E,
            matched: y,
            meta: sy(y)
        }
    }
    e.forEach(f => o(f));

    function c() {
        n.length = 0, r.clear()
    }
    return {
        addRoute: o,
        resolve: u,
        removeRoute: i,
        clearRoutes: c,
        getRoutes: a,
        getRecordMatcher: s
    }
}

function Pl(e, t) {
    const n = {};
    for (const r of t) r in e && (n[r] = e[r]);
    return n
}

function Ol(e) {
    const t = {
        path: e.path,
        redirect: e.redirect,
        name: e.name,
        meta: e.meta || {},
        aliasOf: e.aliasOf,
        beforeEnter: e.beforeEnter,
        props: ry(e),
        children: e.children || [],
        instances: {},
        leaveGuards: new Set,
        updateGuards: new Set,
        enterCallbacks: {},
        components: "components" in e ? e.components || null : e.component && {
            default: e.component
        }
    };
    return Object.defineProperty(t, "mods", {
        value: {}
    }), t
}

function ry(e) {
    const t = {},
        n = e.props || !1;
    if ("component" in e) t.default = n;
    else
        for (const r in e.components) t[r] = typeof n == "object" ? n[r] : n;
    return t
}

function Il(e) {
    for (; e;) {
        if (e.record.aliasOf) return !0;
        e = e.parent
    }
    return !1
}

function sy(e) {
    return e.reduce((t, n) => de(t, n.meta), {})
}

function oy(e, t) {
    let n = 0,
        r = t.length;
    for (; n !== r;) {
        const o = n + r >> 1;
        If(e, t[o]) < 0 ? r = o : n = o + 1
    }
    const s = iy(e);
    return s && (r = t.lastIndexOf(s, r - 1)), r
}

function iy(e) {
    let t = e;
    for (; t = t.parent;)
        if (kf(t) && If(e, t) === 0) return t
}

function kf({
    record: e
}) {
    return !!(e.name || e.components && Object.keys(e.components).length || e.redirect)
}

function kl(e) {
    const t = $e(sa),
        n = $e(oa),
        r = be(() => {
            const l = ye(e.to);
            return t.resolve(l)
        }),
        s = be(() => {
            const {
                matched: l
            } = r.value, {
                length: u
            } = l, c = l[u - 1], f = n.matched;
            if (!c || !f.length) return -1;
            const d = f.findIndex(rr.bind(null, c));
            if (d > -1) return d;
            const p = Nl(l[u - 2]);
            return u > 1 && Nl(c) === p && f[f.length - 1].path !== p ? f.findIndex(rr.bind(null, l[u - 2])) : d
        }),
        o = be(() => s.value > -1 && fy(n.params, r.value.params)),
        i = be(() => s.value > -1 && s.value === n.matched.length - 1 && Lf(n.params, r.value.params));

    function a(l = {}) {
        if (uy(l)) {
            const u = t[ye(e.replace) ? "replace" : "push"](ye(e.to)).catch(Tr);
            return e.viewTransition && typeof document < "u" && "startViewTransition" in document && document.startViewTransition(() => u), u
        }
        return Promise.resolve()
    }
    return {
        route: r,
        href: be(() => r.value.href),
        isActive: o,
        isExactActive: i,
        navigate: a
    }
}

function ay(e) {
    return e.length === 1 ? e[0] : e
}
const ly = mt({
        name: "RouterLink",
        compatConfig: {
            MODE: 3
        },
        props: {
            to: {
                type: [String, Object],
                required: !0
            },
            replace: Boolean,
            activeClass: String,
            exactActiveClass: String,
            custom: Boolean,
            ariaCurrentValue: {
                type: String,
                default: "page"
            },
            viewTransition: Boolean
        },
        useLink: kl,
        setup(e, {
            slots: t
        }) {
            const n = ar(kl(e)),
                {
                    options: r
                } = $e(sa),
                s = be(() => ({
                    [xl(e.activeClass, r.linkActiveClass, "router-link-active")]: n.isActive,
                    [xl(e.exactActiveClass, r.linkExactActiveClass, "router-link-exact-active")]: n.isExactActive
                }));
            return () => {
                const o = t.default && ay(t.default(n));
                return e.custom ? o : Te("a", {
                    "aria-current": n.isExactActive ? e.ariaCurrentValue : null,
                    href: n.href,
                    onClick: n.navigate,
                    class: s.value
                }, o)
            }
        }
    }),
    cy = ly;

function uy(e) {
    if (!(e.metaKey || e.altKey || e.ctrlKey || e.shiftKey) && !e.defaultPrevented && !(e.button !== void 0 && e.button !== 0)) {
        if (e.currentTarget && e.currentTarget.getAttribute) {
            const t = e.currentTarget.getAttribute("target");
            if (/\b_blank\b/i.test(t)) return
        }
        return e.preventDefault && e.preventDefault(), !0
    }
}

function fy(e, t) {
    for (const n in t) {
        const r = t[n],
            s = e[n];
        if (typeof r == "string") {
            if (r !== s) return !1
        } else if (!Rt(s) || s.length !== r.length || r.some((o, i) => o.valueOf() !== s[i].valueOf())) return !1
    }
    return !0
}

function Nl(e) {
    return e ? e.aliasOf ? e.aliasOf.path : e.path : ""
}
const xl = (e, t, n) => e ?? t ?? n,
    dy = mt({
        name: "RouterView",
        inheritAttrs: !1,
        props: {
            name: {
                type: String,
                default: "default"
            },
            route: Object
        },
        compatConfig: {
            MODE: 3
        },
        setup(e, {
            attrs: t,
            slots: n
        }) {
            const r = $e(gi),
                s = be(() => e.route || r.value),
                o = $e(Tl, 0),
                i = be(() => {
                    let u = ye(o);
                    const {
                        matched: c
                    } = s.value;
                    let f;
                    for (;
                        (f = c[u]) && !f.components;) u++;
                    return u
                }),
                a = be(() => s.value.matched[i.value]);
            fn(Tl, be(() => i.value + 1)), fn(Pf, a), fn(gi, s);
            const l = bt();
            return ft(() => [l.value, a.value, e.name], ([u, c, f], [d, p, E]) => {
                c && (c.instances[f] = u, p && p !== c && u && u === d && (c.leaveGuards.size || (c.leaveGuards = p.leaveGuards), c.updateGuards.size || (c.updateGuards = p.updateGuards))), u && c && (!p || !rr(c, p) || !d) && (c.enterCallbacks[f] || []).forEach(_ => _(u))
            }, {
                flush: "post"
            }), () => {
                const u = s.value,
                    c = e.name,
                    f = a.value,
                    d = f && f.components[c];
                if (!d) return Ml(n.default, {
                    Component: d,
                    route: u
                });
                const p = f.props[c],
                    E = p ? p === !0 ? u.params : typeof p == "function" ? p(u) : p : null,
                    C = Te(d, de({}, E, t, {
                        onVnodeUnmounted: y => {
                            y.component.isUnmounted && (f.instances[c] = null)
                        },
                        ref: l
                    }));
                return Ml(n.default, {
                    Component: C,
                    route: u
                }) || C
            }
        }
    });

function Ml(e, t) {
    if (!e) return null;
    const n = e(t);
    return n.length === 1 ? n[0] : n
}
const Nf = dy;

function py(e) {
    const t = ny(e.routes, e),
        n = e.parseQuery || H_,
        r = e.stringifyQuery || Rl,
        s = e.history,
        o = hr(),
        i = hr(),
        a = hr(),
        l = hn(ct);
    let u = ct;
    Fn && e.scrollBehavior && "scrollRestoration" in history && (history.scrollRestoration = "manual");
    const c = Ao.bind(null, $ => "" + $),
        f = Ao.bind(null, w_),
        d = Ao.bind(null, kr);

    function p($, q) {
        let B, z;
        return Sf($) ? (B = t.getRecordMatcher($), z = q) : z = $, t.addRoute(z, B)
    }

    function E($) {
        const q = t.getRecordMatcher($);
        q && t.removeRoute(q)
    }

    function _() {
        return t.getRoutes().map($ => $.record)
    }

    function C($) {
        return !!t.getRecordMatcher($)
    }

    function y($, q) {
        if (q = de({}, q || l.value), typeof $ == "string") {
            const R = Po(n, $, q.path),
                O = t.resolve({
                    path: R.path
                }, q),
                U = s.createHref(R.fullPath);
            return de(R, O, {
                params: d(O.params),
                hash: kr(R.hash),
                redirectedFrom: void 0,
                href: U
            })
        }
        let B;
        if ($.path != null) B = de({}, $, {
            path: Po(n, $.path, q.path).path
        });
        else {
            const R = de({}, $.params);
            for (const O in R) R[O] == null && delete R[O];
            B = de({}, $, {
                params: f(R)
            }), q.params = f(q.params)
        }
        const z = t.resolve(B, q),
            re = $.hash || "";
        z.params = c(d(z.params));
        const _e = T_(r, de({}, $, {
                hash: v_(re),
                path: z.path
            })),
            v = s.createHref(_e);
        return de({
            fullPath: _e,
            hash: re,
            query: r === Rl ? U_($.query) : $.query || {}
        }, z, {
            redirectedFrom: void 0,
            href: v
        })
    }

    function b($) {
        return typeof $ == "string" ? Po(n, $, l.value.path) : de({}, $)
    }

    function h($, q) {
        if (u !== $) return sr(Ae.NAVIGATION_CANCELLED, {
            from: q,
            to: $
        })
    }

    function g($) {
        return P($)
    }

    function T($) {
        return g(de(b($), {
            replace: !0
        }))
    }

    function A($, q) {
        const B = $.matched[$.matched.length - 1];
        if (B && B.redirect) {
            const {
                redirect: z
            } = B;
            let re = typeof z == "function" ? z($, q) : z;
            return typeof re == "string" && (re = re.includes("?") || re.includes("#") ? re = b(re) : {
                path: re
            }, re.params = {}), de({
                query: $.query,
                hash: $.hash,
                params: re.path != null ? {} : $.params
            }, re)
        }
    }

    function P($, q) {
        const B = u = y($),
            z = l.value,
            re = $.state,
            _e = $.force,
            v = $.replace === !0,
            R = A(B, z);
        if (R) return P(de(b(R), {
            state: typeof R == "object" ? de({}, re, R.state) : re,
            force: _e,
            replace: v
        }), q || B);
        const O = B;
        O.redirectedFrom = q;
        let U;
        return !_e && L_(r, z, B) && (U = sr(Ae.NAVIGATION_DUPLICATED, {
            to: O,
            from: z
        }), Ye(z, z, !0, !1)), (U ? Promise.resolve(U) : N(O, z)).catch(D => Ut(D) ? Ut(D, Ae.NAVIGATION_GUARD_REDIRECT) ? D : tt(D) : Y(D, O, z)).then(D => {
            if (D) {
                if (Ut(D, Ae.NAVIGATION_GUARD_REDIRECT)) return P(de({
                    replace: v
                }, b(D.to), {
                    state: typeof D.to == "object" ? de({}, re, D.to.state) : re,
                    force: _e
                }), q || O)
            } else D = x(O, z, !0, v, re);
            return j(O, z, D), D
        })
    }

    function H($, q) {
        const B = h($, q);
        return B ? Promise.reject(B) : Promise.resolve()
    }

    function F($) {
        const q = St.values().next().value;
        return q && typeof q.runWithContext == "function" ? q.runWithContext($) : $()
    }

    function N($, q) {
        let B;
        const [z, re, _e] = V_($, q);
        B = Io(z.reverse(), "beforeRouteLeave", $, q);
        for (const R of z) R.leaveGuards.forEach(O => {
            B.push(an(O, $, q))
        });
        const v = H.bind(null, $, q);
        return B.push(v), We(B).then(() => {
            B = [];
            for (const R of o.list()) B.push(an(R, $, q));
            return B.push(v), We(B)
        }).then(() => {
            B = Io(re, "beforeRouteUpdate", $, q);
            for (const R of re) R.updateGuards.forEach(O => {
                B.push(an(O, $, q))
            });
            return B.push(v), We(B)
        }).then(() => {
            B = [];
            for (const R of _e)
                if (R.beforeEnter)
                    if (Rt(R.beforeEnter))
                        for (const O of R.beforeEnter) B.push(an(O, $, q));
                    else B.push(an(R.beforeEnter, $, q));
            return B.push(v), We(B)
        }).then(() => ($.matched.forEach(R => R.enterCallbacks = {}), B = Io(_e, "beforeRouteEnter", $, q, F), B.push(v), We(B))).then(() => {
            B = [];
            for (const R of i.list()) B.push(an(R, $, q));
            return B.push(v), We(B)
        }).catch(R => Ut(R, Ae.NAVIGATION_CANCELLED) ? R : Promise.reject(R))
    }

    function j($, q, B) {
        a.list().forEach(z => F(() => z($, q, B)))
    }

    function x($, q, B, z, re) {
        const _e = h($, q);
        if (_e) return _e;
        const v = q === ct,
            R = Fn ? history.state : {};
        B && (z || v ? s.replace($.fullPath, de({
            scroll: v && R && R.scroll
        }, re)) : s.push($.fullPath, re)), l.value = $, Ye($, q, B, v), tt()
    }
    let K;

    function ne() {
        K || (K = s.listen(($, q, B) => {
            if (!At.listening) return;
            const z = y($),
                re = A(z, At.currentRoute.value);
            if (re) {
                P(de(re, {
                    replace: !0,
                    force: !0
                }), z).catch(Tr);
                return
            }
            u = z;
            const _e = l.value;
            Fn && x_(Cl(_e.fullPath, B.delta), ro()), N(z, _e).catch(v => Ut(v, Ae.NAVIGATION_ABORTED | Ae.NAVIGATION_CANCELLED) ? v : Ut(v, Ae.NAVIGATION_GUARD_REDIRECT) ? (P(de(b(v.to), {
                force: !0
            }), z).then(R => {
                Ut(R, Ae.NAVIGATION_ABORTED | Ae.NAVIGATION_DUPLICATED) && !B.delta && B.type === hi.pop && s.go(-1, !1)
            }).catch(Tr), Promise.reject()) : (B.delta && s.go(-B.delta, !1), Y(v, z, _e))).then(v => {
                v = v || x(z, _e, !1), v && (B.delta && !Ut(v, Ae.NAVIGATION_CANCELLED) ? s.go(-B.delta, !1) : B.type === hi.pop && Ut(v, Ae.NAVIGATION_ABORTED | Ae.NAVIGATION_DUPLICATED) && s.go(-1, !1)), j(z, _e, v)
            }).catch(Tr)
        }))
    }
    let ce = hr(),
        X = hr(),
        ee;

    function Y($, q, B) {
        tt($);
        const z = X.list();
        return z.length ? z.forEach(re => re($, q, B)) : console.error($), Promise.reject($)
    }

    function se() {
        return ee && l.value !== ct ? Promise.resolve() : new Promise(($, q) => {
            ce.add([$, q])
        })
    }

    function tt($) {
        return ee || (ee = !$, ne(), ce.list().forEach(([q, B]) => $ ? B($) : q()), ce.reset()), $
    }

    function Ye($, q, B, z) {
        const {
            scrollBehavior: re
        } = e;
        if (!Fn || !re) return Promise.resolve();
        const _e = !B && M_(Cl($.fullPath, 0)) || (z || !B) && history.state && history.state.scroll || null;
        return On().then(() => re($, q, _e)).then(v => v && N_(v)).catch(v => Y(v, $, q))
    }
    const He = $ => s.go($);
    let Lt;
    const St = new Set,
        At = {
            currentRoute: l,
            listening: !0,
            addRoute: p,
            removeRoute: E,
            clearRoutes: t.clearRoutes,
            hasRoute: C,
            getRoutes: _,
            resolve: y,
            options: e,
            push: g,
            replace: T,
            go: He,
            back: () => He(-1),
            forward: () => He(1),
            beforeEach: o.add,
            beforeResolve: i.add,
            afterEach: a.add,
            onError: X.add,
            isReady: se,
            install($) {
                $.component("RouterLink", cy), $.component("RouterView", Nf), $.config.globalProperties.$router = At, Object.defineProperty($.config.globalProperties, "$route", {
                    enumerable: !0,
                    get: () => ye(l)
                }), Fn && !Lt && l.value === ct && (Lt = !0, g(s.location).catch(z => {}));
                const q = {};
                for (const z in ct) Object.defineProperty(q, z, {
                    get: () => l.value[z],
                    enumerable: !0
                });
                $.provide(sa, At), $.provide(oa, Gt(q)), $.provide(gi, l);
                const B = $.unmount;
                St.add($), $.unmount = function() {
                    St.delete($), St.size < 1 && (u = ct, K && K(), K = null, l.value = ct, Lt = !1, ee = !1), B()
                }
            }
        };

    function We($) {
        return $.reduce((q, B) => q.then(() => F(B)), Promise.resolve())
    }
    return At
}

function xf(e) {
    return $e(oa)
}
const hy = /(:\w+)\([^)]+\)/g,
    my = /(:\w+)[?+*]/g,
    gy = /:\w+/g,
    _y = (e, t) => t.path.replace(hy, "$1").replace(my, "$1").replace(gy, n => e.params[n.slice(1)]?.toString() || ""),
    _i = (e, t) => {
        const n = e.route.matched.find(s => s.components?.default === e.Component.type),
            r = t ?? n?.meta.key ?? (n && _y(e.route, n));
        return typeof r == "function" ? r(e.route) : r
    },
    yy = (e, t) => ({
        default: () => e ? Te(Fp, e === !0 ? {} : e, t) : t
    });

function ia(e) {
    return Array.isArray(e) ? e : [e]
}
const vy = "modulepreload",
    by = function(e, t) {
        return new URL(e, t).href
    },
    Dl = {},
    J = function(t, n, r) {
        let s = Promise.resolve();
        if (n && n.length > 0) {
            let u = function(c) {
                return Promise.all(c.map(f => Promise.resolve(f).then(d => ({
                    status: "fulfilled",
                    value: d
                }), d => ({
                    status: "rejected",
                    reason: d
                }))))
            };
            const i = document.getElementsByTagName("link"),
                a = document.querySelector("meta[property=csp-nonce]"),
                l = a?.nonce || a?.getAttribute("nonce");
            s = u(n.map(c => {
                if (c = by(c, r), c in Dl) return;
                Dl[c] = !0;
                const f = c.endsWith(".css"),
                    d = f ? '[rel="stylesheet"]' : "";
                if (r)
                    for (let E = i.length - 1; E >= 0; E--) {
                        const _ = i[E];
                        if (_.href === c && (!f || _.rel === "stylesheet")) return
                    } else if (document.querySelector(`link[href="${c}"]${d}`)) return;
                const p = document.createElement("link");
                if (p.rel = f ? "stylesheet" : vy, f || (p.as = "script"), p.crossOrigin = "", p.href = c, l && p.setAttribute("nonce", l), document.head.appendChild(p), f) return new Promise((E, _) => {
                    p.addEventListener("load", E), p.addEventListener("error", () => _(new Error(`Unable to preload CSS for ${c}`)))
                })
            }))
        }

        function o(i) {
            const a = new Event("vite:preloadError", {
                cancelable: !0
            });
            if (a.payload = i, window.dispatchEvent(a), !a.defaultPrevented) throw i
        }
        return s.then(i => {
            for (const a of i || []) a.status === "rejected" && o(a.reason);
            return t().catch(o)
        })
    },
    ko = [{
        name: "index",
        path: "/",
        component: () => J(() => import("./BAc5PXer.js"), __vite__mapDeps([0, 1, 2, 3, 4, 5]), import.meta.url)
    }, {
        name: "index___de",
        path: "/de",
        component: () => J(() => import("./BAc5PXer.js"), __vite__mapDeps([0, 1, 2, 3, 4, 5]), import.meta.url)
    }, {
        name: "index___en",
        path: "/en",
        component: () => J(() => import("./BAc5PXer.js"), __vite__mapDeps([0, 1, 2, 3, 4, 5]), import.meta.url)
    }, {
        name: "index___es",
        path: "/es",
        component: () => J(() => import("./BAc5PXer.js"), __vite__mapDeps([0, 1, 2, 3, 4, 5]), import.meta.url)
    }, {
        name: "index___fr",
        path: "/fr",
        component: () => J(() => import("./BAc5PXer.js"), __vite__mapDeps([0, 1, 2, 3, 4, 5]), import.meta.url)
    }, {
        name: "index___it",
        path: "/it",
        component: () => J(() => import("./BAc5PXer.js"), __vite__mapDeps([0, 1, 2, 3, 4, 5]), import.meta.url)
    }, {
        name: "index___pt",
        path: "/pt",
        component: () => J(() => import("./BAc5PXer.js"), __vite__mapDeps([0, 1, 2, 3, 4, 5]), import.meta.url)
    }, {
        name: "terms___de",
        path: "/de/allgemeine-nutzungsbedingungen",
        component: () => J(() => import("./CKw_bC0z.js"), __vite__mapDeps([6, 4]), import.meta.url)
    }, {
        name: "terms___en",
        path: "/en/terms-of-use",
        component: () => J(() => import("./CKw_bC0z.js"), __vite__mapDeps([6, 4]), import.meta.url)
    }, {
        name: "terms___es",
        path: "/es/condiciones-generales-de-uso",
        component: () => J(() => import("./CKw_bC0z.js"), __vite__mapDeps([6, 4]), import.meta.url)
    }, {
        name: "terms___fr",
        path: "/fr/conditions-generale-d-utilisation",
        component: () => J(() => import("./CKw_bC0z.js"), __vite__mapDeps([6, 4]), import.meta.url)
    }, {
        name: "terms___it",
        path: "/it/condizioni-generali-di-utilizzo",
        component: () => J(() => import("./CKw_bC0z.js"), __vite__mapDeps([6, 4]), import.meta.url)
    }, {
        name: "terms___pt",
        path: "/pt/termos-de-uso",
        component: () => J(() => import("./CKw_bC0z.js"), __vite__mapDeps([6, 4]), import.meta.url)
    }, {
        name: "search___de",
        path: "/de/suche",
        component: () => J(() => import("./R4RNFYJk.js"), __vite__mapDeps([7, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "search___en",
        path: "/en/search",
        component: () => J(() => import("./R4RNFYJk.js"), __vite__mapDeps([7, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "search___es",
        path: "/es/busquedas",
        component: () => J(() => import("./R4RNFYJk.js"), __vite__mapDeps([7, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "search___fr",
        path: "/fr/recherche",
        component: () => J(() => import("./R4RNFYJk.js"), __vite__mapDeps([7, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "search___it",
        path: "/it/ricerca",
        component: () => J(() => import("./R4RNFYJk.js"), __vite__mapDeps([7, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "search___pt",
        path: "/pt/busca",
        component: () => J(() => import("./R4RNFYJk.js"), __vite__mapDeps([7, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "privacy___de",
        path: "/de/privatsphare",
        component: () => J(() => import("./B6hEOYrF.js"), __vite__mapDeps([10, 4]), import.meta.url)
    }, {
        name: "privacy___en",
        path: "/en/privacy-policy",
        component: () => J(() => import("./B6hEOYrF.js"), __vite__mapDeps([10, 4]), import.meta.url)
    }, {
        name: "privacy___es",
        path: "/es/politicas-de-privacidad",
        component: () => J(() => import("./B6hEOYrF.js"), __vite__mapDeps([10, 4]), import.meta.url)
    }, {
        name: "privacy___fr",
        path: "/fr/politique-de-confidentialite",
        component: () => J(() => import("./B6hEOYrF.js"), __vite__mapDeps([10, 4]), import.meta.url)
    }, {
        name: "privacy___it",
        path: "/it/informativa-sulla-privacy",
        component: () => J(() => import("./B6hEOYrF.js"), __vite__mapDeps([10, 4]), import.meta.url)
    }, {
        name: "privacy___pt",
        path: "/pt/politica-de-privacidade",
        component: () => J(() => import("./B6hEOYrF.js"), __vite__mapDeps([10, 4]), import.meta.url)
    }, {
        name: "reviews___de",
        path: "/de/reviews",
        component: () => J(() => import("./D6RPYqob.js"), __vite__mapDeps([11, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "reviews___en",
        path: "/en/reviews",
        component: () => J(() => import("./D6RPYqob.js"), __vite__mapDeps([11, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "reviews___es",
        path: "/es/resenas",
        component: () => J(() => import("./D6RPYqob.js"), __vite__mapDeps([11, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "reviews___fr",
        path: "/fr/tests",
        component: () => J(() => import("./D6RPYqob.js"), __vite__mapDeps([11, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "reviews___it",
        path: "/it/recensioni",
        component: () => J(() => import("./D6RPYqob.js"), __vite__mapDeps([11, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "reviews___pt",
        path: "/pt/reviews",
        component: () => J(() => import("./D6RPYqob.js"), __vite__mapDeps([11, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "stories___de",
        path: "/de/chroniken",
        component: () => J(() => import("./GMSufYOc.js"), __vite__mapDeps([12, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "stories___en",
        path: "/en/stories",
        component: () => J(() => import("./GMSufYOc.js"), __vite__mapDeps([12, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "stories___es",
        path: "/es/historias",
        component: () => J(() => import("./GMSufYOc.js"), __vite__mapDeps([12, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "stories___fr",
        path: "/fr/chroniques",
        component: () => J(() => import("./GMSufYOc.js"), __vite__mapDeps([12, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "stories___it",
        path: "/it/storie",
        component: () => J(() => import("./GMSufYOc.js"), __vite__mapDeps([12, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "stories___pt",
        path: "/pt/cronicas",
        component: () => J(() => import("./GMSufYOc.js"), __vite__mapDeps([12, 8, 2, 3, 1, 9, 4]), import.meta.url)
    }, {
        name: "guidelines___de",
        path: "/de/gemeinschaftsrichtlinien",
        component: () => J(() => import("./DDw5iP-v.js"), __vite__mapDeps([13, 4]), import.meta.url)
    }, {
        name: "guidelines___en",
        path: "/en/community-guidelines",
        component: () => J(() => import("./DDw5iP-v.js"), __vite__mapDeps([13, 4]), import.meta.url)
    }, {
        name: "guidelines___es",
        path: "/es/normas-de-la-comunidad",
        component: () => J(() => import("./DDw5iP-v.js"), __vite__mapDeps([13, 4]), import.meta.url)
    }, {
        name: "guidelines___fr",
        path: "/fr/regles-de-communaute",
        component: () => J(() => import("./DDw5iP-v.js"), __vite__mapDeps([13, 4]), import.meta.url)
    }, {
        name: "guidelines___it",
        path: "/it/linee-guida-della-community",
        component: () => J(() => import("./DDw5iP-v.js"), __vite__mapDeps([13, 4]), import.meta.url)
    }, {
        name: "guidelines___pt",
        path: "/pt/diretrizes-da-comunidade",
        component: () => J(() => import("./DDw5iP-v.js"), __vite__mapDeps([13, 4]), import.meta.url)
    }, {
        name: "articles-id___de",
        path: "/de/artikel/:id()",
        component: () => J(() => import("./DT8zrtYL.js"), __vite__mapDeps([14, 15, 3, 2, 1, 5, 4]), import.meta.url)
    }, {
        name: "articles-id___en",
        path: "/en/articles/:id()",
        component: () => J(() => import("./DT8zrtYL.js"), __vite__mapDeps([14, 15, 3, 2, 1, 5, 4]), import.meta.url)
    }, {
        name: "articles-id___es",
        path: "/es/articulos/:id()",
        component: () => J(() => import("./DT8zrtYL.js"), __vite__mapDeps([14, 15, 3, 2, 1, 5, 4]), import.meta.url)
    }, {
        name: "articles-id___fr",
        path: "/fr/articles/:id()",
        component: () => J(() => import("./DT8zrtYL.js"), __vite__mapDeps([14, 15, 3, 2, 1, 5, 4]), import.meta.url)
    }, {
        name: "articles-id___it",
        path: "/it/articoli/:id()",
        component: () => J(() => import("./DT8zrtYL.js"), __vite__mapDeps([14, 15, 3, 2, 1, 5, 4]), import.meta.url)
    }, {
        name: "articles-id___pt",
        path: "/pt/artigos/:id()",
        component: () => J(() => import("./DT8zrtYL.js"), __vite__mapDeps([14, 15, 3, 2, 1, 5, 4]), import.meta.url)
    }, {
        name: "categories-slug___de",
        path: "/de/kategorien/:slug()",
        component: () => J(() => import("./CVTvQrEV.js"), __vite__mapDeps([16, 8, 2, 3, 1, 9, 4, 5]), import.meta.url)
    }, {
        name: "categories-slug___en",
        path: "/en/categories/:slug()",
        component: () => J(() => import("./CVTvQrEV.js"), __vite__mapDeps([16, 8, 2, 3, 1, 9, 4, 5]), import.meta.url)
    }, {
        name: "categories-slug___es",
        path: "/es/categorias/:slug()",
        component: () => J(() => import("./CVTvQrEV.js"), __vite__mapDeps([16, 8, 2, 3, 1, 9, 4, 5]), import.meta.url)
    }, {
        name: "categories-slug___fr",
        path: "/fr/categories/:slug()",
        component: () => J(() => import("./CVTvQrEV.js"), __vite__mapDeps([16, 8, 2, 3, 1, 9, 4, 5]), import.meta.url)
    }, {
        name: "categories-slug___it",
        path: "/it/categorie/:slug()",
        component: () => J(() => import("./CVTvQrEV.js"), __vite__mapDeps([16, 8, 2, 3, 1, 9, 4, 5]), import.meta.url)
    }, {
        name: "categories-slug___pt",
        path: "/pt/categorias/:slug()",
        component: () => J(() => import("./CVTvQrEV.js"), __vite__mapDeps([16, 8, 2, 3, 1, 9, 4, 5]), import.meta.url)
    }],
    Mf = (e, t) => ({
        default: () => e ? Te($h, e === !0 ? {} : e, t) : t.default?.()
    }),
    Ey = /(:\w+)\([^)]+\)/g,
    wy = /(:\w+)[?+*]/g,
    Cy = /:\w+/g;

function Fl(e) {
    const t = e?.meta.key ?? e.path.replace(Ey, "$1").replace(wy, "$1").replace(Cy, n => e.params[n.slice(1)]?.toString() || "");
    return typeof t == "function" ? t(e) : t
}

function Ry(e, t) {
    return e === t || t === ct ? !1 : Fl(e) !== Fl(t) ? !0 : !e.matched.every((r, s) => r.components && r.components.default === t.matched[s]?.components?.default)
}

function Ty(e, t = !1) {
    if (e) {
        if (e.nodeName === "#comment" && e.nodeValue === "[") return Df(e, [], t);
        if (t) {
            const n = e.cloneNode(!0);
            return n.querySelectorAll("[data-island-slot]").forEach(r => {
                r.innerHTML = ""
            }), [n.outerHTML]
        }
        return [e.outerHTML]
    }
}

function Df(e, t = [], n = !1) {
    if (e && e.nodeName) {
        if (Sy(e)) return t;
        if (!Ly(e)) {
            const r = e.cloneNode(!0);
            n && r.querySelectorAll?.("[data-island-slot]").forEach(s => {
                s.innerHTML = ""
            }), t.push(r.outerHTML)
        }
        Df(e.nextSibling, t, n)
    }
    return t
}

function No(e, t) {
    const n = e ? Ty(e) : [t];
    return n ? Ch(n.join(""), n.length) : Te("div")
}

function Ly(e) {
    return e.nodeName === "#comment" && e.nodeValue === "["
}

function Sy(e) {
    return e.nodeName === "#comment" && e.nodeValue === "]"
}
const Ay = {
    scrollBehavior(e, t, n) {
        const r = oe(),
            s = it().options?.scrollBehaviorType ?? "auto";
        if (e.path.replace(/\/$/, "") === t.path.replace(/\/$/, "")) return t.hash && !e.hash ? {
            left: 0,
            top: 0
        } : e.hash ? {
            el: e.hash,
            top: Ff(e.hash),
            behavior: s
        } : !1;
        if ((typeof e.meta.scrollToTop == "function" ? e.meta.scrollToTop(e, t) : e.meta.scrollToTop) === !1) return !1;
        const i = r._runningTransition ? "page:transition:finish" : "page:loading:end";
        return new Promise(a => {
            if (t === ct) {
                a($l(e, t, n, s));
                return
            }
            r.hooks.hookOnce(i, () => {
                requestAnimationFrame(() => a($l(e, t, n, s)))
            })
        })
    }
};

function Ff(e) {
    try {
        const t = document.querySelector(e);
        if (t) return (Number.parseFloat(getComputedStyle(t).scrollMarginTop) || 0) + (Number.parseFloat(getComputedStyle(document.documentElement).scrollPaddingTop) || 0)
    } catch {}
    return 0
}

function $l(e, t, n, r) {
    if (n) return n;
    const s = Ry(e, t);
    return e.hash ? {
        el: e.hash,
        top: Ff(e.hash),
        behavior: s ? r : "instant"
    } : {
        left: 0,
        top: 0
    }
}
const Py = {
        hashMode: !1,
        scrollBehaviorType: "auto"
    },
    nn = {
        ...Py,
        ...Ay
    },
    Oy = async (e, t) => {
        let n, r;
        if (!e.meta?.validate) return;
        const s = ([n, r] = pn(() => Promise.resolve(e.meta.validate(e))), n = await n, r(), n);
        if (s === !0) return;
        const o = Yn({
            fatal: !0,
            statusCode: s && s.statusCode || 404,
            statusMessage: s && s.statusMessage || `Page Not Found: ${e.fullPath}`,
            data: {
                path: e.fullPath
            }
        });
        return typeof window < "u" && window.history.pushState({}, "", t.fullPath), o
    }, Iy = (e, t) => {
        let n = "slide-left",
            r = !0;
        e.name.includes("search") && (r = !1), r && (e.name.includes("index") && (n = "slide-right"), r && (e.meta.pageTransition = {
            name: n,
            mode: "out-in"
        }))
    }, ky = [Oy, Iy], yi = {};

function Ny(e, t, n) {
    const {
        pathname: r,
        search: s,
        hash: o
    } = t, i = e.indexOf("#");
    if (i > -1) {
        const u = o.includes(e.slice(i)) ? e.slice(i).length : 1;
        let c = o.slice(u);
        return c[0] !== "/" && (c = "/" + c), il(c, "")
    }
    const a = il(r, e),
        l = !n || Um(a, n) ? a : n;
    return l + (l.includes("?") ? "" : s) + o
}
const xy = Qe({
        name: "nuxt:router",
        enforce: "pre",
        async setup(e) {
            let t, n, r = to().app.baseURL;
            const s = nn.history?.(r) ?? G_(r),
                o = nn.routes ? ([t, n] = pn(() => nn.routes(ko)), t = await t, n(), t ?? ko) : ko;
            let i;
            const a = py({
                ...nn,
                scrollBehavior: (C, y, b) => {
                    if (y === ct) {
                        i = b;
                        return
                    }
                    if (nn.scrollBehavior) {
                        if (a.options.scrollBehavior = nn.scrollBehavior, "scrollRestoration" in window.history) {
                            const h = a.beforeEach(() => {
                                h(), window.history.scrollRestoration = "manual"
                            })
                        }
                        return nn.scrollBehavior(C, ct, i || b)
                    }
                },
                history: s,
                routes: o
            });
            "scrollRestoration" in window.history && (window.history.scrollRestoration = "auto"), e.vueApp.use(a);
            const l = hn(a.currentRoute.value);
            a.afterEach((C, y) => {
                l.value = y
            }), Object.defineProperty(e.vueApp.config.globalProperties, "previousRoute", {
                get: () => l.value
            });
            const u = Ny(r, window.location, e.payload.path),
                c = hn(a.currentRoute.value),
                f = () => {
                    c.value = a.currentRoute.value
                };
            a.afterEach((C, y) => {
                C.matched.at(-1)?.components?.default === y.matched.at(-1)?.components?.default && f()
            });
            const d = {
                sync: f
            };
            for (const C in c.value) Object.defineProperty(d, C, {
                get: () => c.value[C],
                enumerable: !0
            });
            e._route = Gt(d), e._middleware ||= {
                global: [],
                named: {}
            };
            const p = no();
            a.afterEach(async (C, y, b) => {
                delete e._processingMiddleware, !e.isHydrating && p.value && await e.runWithContext(Dg), b && await e.callHook("page:loading:end")
            });
            try {
                [t, n] = pn(() => a.isReady()), await t, n()
            } catch (C) {
                [t, n] = pn(() => e.runWithContext(() => Rn(C))), await t, n()
            }
            const E = u !== a.currentRoute.value.fullPath ? a.resolve(u) : a.currentRoute.value;
            f();
            const _ = e.payload.state._layout;
            return a.beforeEach(async (C, y) => {
                await e.callHook("page:loading:start"), C.meta = ar(C.meta), e.isHydrating && _ && !Ft(C.meta.layout) && (C.meta.layout = _), e._processingMiddleware = !0;
                {
                    const b = new Set([...ky, ...e._middleware.global]);
                    for (const h of C.matched) {
                        const g = h.meta.middleware;
                        if (g)
                            for (const T of ia(g)) b.add(T)
                    }
                    for (const h of b) {
                        const g = typeof h == "string" ? e._middleware.named[h] || await yi[h]?.().then(T => T.default || T) : h;
                        if (!g) throw new Error(`Unknown route middleware: '${h}'.`);
                        try {
                            const T = await e.runWithContext(() => g(C, y));
                            if (!e.payload.serverRendered && e.isHydrating && (T === !1 || T instanceof Error)) {
                                const A = T || Yn({
                                    statusCode: 404,
                                    statusMessage: `Page Not Found: ${u}`
                                });
                                return await e.runWithContext(() => Rn(A)), !1
                            }
                            if (T === !0) continue;
                            if (T === !1) return T;
                            if (T) return _f(T) && T.fatal && await e.runWithContext(() => Rn(T)), T
                        } catch (T) {
                            const A = Yn(T);
                            return A.fatal && await e.runWithContext(() => Rn(A)), A
                        }
                    }
                }
            }), a.onError(async () => {
                delete e._processingMiddleware, await e.callHook("page:loading:end")
            }), a.afterEach(C => {
                if (C.matched.length === 0) return e.runWithContext(() => Rn(Yn({
                    statusCode: 404,
                    fatal: !1,
                    statusMessage: `Page not found: ${C.fullPath}`,
                    data: {
                        path: C.fullPath
                    }
                })))
            }), e.hooks.hookOnce("app:created", async () => {
                try {
                    "name" in E && (E.name = void 0), await a.replace({
                        ...E,
                        force: !0
                    }), a.options.scrollBehavior = nn.scrollBehavior
                } catch (C) {
                    await e.runWithContext(() => Rn(C))
                }
            }), {
                provide: {
                    router: a
                }
            }
        }
    }),
    Hl = globalThis.requestIdleCallback || (e => {
        const t = Date.now(),
            n = {
                didTimeout: !1,
                timeRemaining: () => Math.max(0, 50 - (Date.now() - t))
            };
        return setTimeout(() => {
            e(n)
        }, 1)
    }),
    r0 = globalThis.cancelIdleCallback || (e => {
        clearTimeout(e)
    }),
    My = e => {
        const t = oe();
        t.isHydrating ? t.hooks.hookOnce("app:suspense:resolve", () => {
            Hl(() => e())
        }) : Hl(() => e())
    },
    Dy = Qe(() => {
        const e = it();
        My(() => {
            e.beforeResolve(async () => {
                await new Promise(t => {
                    setTimeout(t, 100), requestAnimationFrame(() => {
                        setTimeout(t, 0)
                    })
                })
            })
        })
    });

function $f(e = {}) {
    const t = e.path || window.location.pathname;
    let n = {};
    try {
        n = Ji(sessionStorage.getItem("nuxt:reload") || "{}")
    } catch {}
    if (e.force || n?.path !== t || n?.expires < Date.now()) {
        try {
            sessionStorage.setItem("nuxt:reload", JSON.stringify({
                path: t,
                expires: Date.now() + (e.ttl ?? 1e4)
            }))
        } catch {}
        if (e.persistState) try {
            sessionStorage.setItem("nuxt:reload:state", JSON.stringify({
                state: oe().payload.state
            }))
        } catch {}
        window.location.pathname !== t ? window.location.href = t : window.location.reload()
    }
}
const Fy = Qe({
        name: "nuxt:chunk-reload",
        setup(e) {
            const t = it(),
                n = to(),
                r = new Set;
            t.beforeEach(() => {
                r.clear()
            }), e.hook("app:chunkError", ({
                error: o
            }) => {
                r.add(o)
            });

            function s(o) {
                const i = nr(n.app.baseURL, o.fullPath);
                $f({
                    path: i,
                    persistState: !0
                })
            }
            e.hook("app:manifest:update", () => {
                t.beforeResolve(s)
            }), t.onError((o, i) => {
                r.has(o) && s(i)
            })
        }
    }),
    $y = Qe({
        name: "nuxt:global-components"
    }),
    ln = {
        default: Go(() => J(() => import("./BQCcTKJD.js"), __vite__mapDeps([17, 3, 15, 1, 9, 4]), import.meta.url).then(e => e.default || e))
    };

function Hy(e) {
    if (e?.__asyncLoader && !e.__asyncResolved) return e.__asyncLoader()
}
async function Uy(e, t = it()) {
    const {
        path: n,
        matched: r
    } = t.resolve(e);
    if (!r.length || (t._routePreloaded ||= new Set, t._routePreloaded.has(n))) return;
    const s = t._preloadPromises ||= [];
    if (s.length > 4) return Promise.all(s).then(() => Uy(e, t));
    t._routePreloaded.add(n);
    for (const o of r) {
        const i = o.components?.default;
        if (typeof i != "function") continue;
        const a = Promise.resolve(i()).catch(() => {}).finally(() => s.splice(s.indexOf(a)));
        s.push(a)
    }
    await Promise.all(s)
}
const jy = Qe({
    name: "nuxt:prefetch",
    setup(e) {
        const t = it();
        e.hooks.hook("app:mounted", () => {
            t.beforeEach(async n => {
                const r = n?.meta?.layout;
                r && typeof ln[r] == "function" && await ln[r]()
            })
        }), e.hooks.hook("link:prefetch", n => {
            if (gn(n)) return;
            const r = t.resolve(n);
            if (!r) return;
            const s = r.meta.layout;
            let o = ia(r.meta.middleware);
            o = o.filter(i => typeof i == "string");
            for (const i of o) typeof yi[i] == "function" && yi[i]();
            typeof s == "string" && s in ln && Hy(ln[s])
        })
    }
});

function Vy(e, t) {
    typeof console < "u" && (console.warn("[intlify] " + e), t && console.warn(t.stack))
}
const Is = typeof window < "u",
    _n = (e, t = !1) => t ? Symbol.for(e) : Symbol(e),
    By = (e, t, n) => Wy({
        l: e,
        k: t,
        s: n
    }),
    Wy = e => JSON.stringify(e).replace(/\u2028/g, "\\u2028").replace(/\u2029/g, "\\u2029").replace(/\u0027/g, "\\u0027"),
    Me = e => typeof e == "number" && isFinite(e),
    Ky = e => oo(e) === "[object Date]",
    ks = e => oo(e) === "[object RegExp]",
    so = e => le(e) && Object.keys(e).length === 0,
    Oe = Object.assign,
    Gy = Object.create,
    me = (e = null) => Gy(e);

function Ul(e) {
    return e.replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;").replace(/"/g, "&quot;").replace(/'/g, "&apos;").replace(/\//g, "&#x2F;").replace(/=/g, "&#x3D;")
}

function jl(e) {
    return e.replace(/&(?![a-zA-Z0-9#]{2,6};)/g, "&amp;").replace(/"/g, "&quot;").replace(/'/g, "&apos;").replace(/</g, "&lt;").replace(/>/g, "&gt;")
}

function qy(e) {
    return e = e.replace(/(\w+)\s*=\s*"([^"]*)"/g, (r, s, o) => `${s}="${jl(o)}"`), e = e.replace(/(\w+)\s*=\s*'([^']*)'/g, (r, s, o) => `${s}='${jl(o)}'`), /\s*on\w+\s*=\s*["']?[^"'>]+["']?/gi.test(e) && (e = e.replace(/(\s+)(on)(\w+\s*=)/gi, "$1&#111;n$3")), [/(\s+(?:href|src|action|formaction)\s*=\s*["']?)\s*javascript:/gi, /(style\s*=\s*["'][^"']*url\s*\(\s*)javascript:/gi].forEach(r => {
        e = e.replace(r, "$1javascript&#58;")
    }), e
}
const Yy = Object.prototype.hasOwnProperty;

function yt(e, t) {
    return Yy.call(e, t)
}
const Pe = Array.isArray,
    we = e => typeof e == "function",
    G = e => typeof e == "string",
    Le = e => typeof e == "boolean",
    fe = e => e !== null && typeof e == "object",
    Xy = e => fe(e) && we(e.then) && we(e.catch),
    Hf = Object.prototype.toString,
    oo = e => Hf.call(e),
    le = e => oo(e) === "[object Object]",
    zy = e => e == null ? "" : Pe(e) || le(e) && e.toString === Hf ? JSON.stringify(e, null, 2) : String(e);

function aa(e, t = "") {
    return e.reduce((n, r, s) => s === 0 ? n + r : n + t + r, "")
}
const ss = e => !fe(e) || Pe(e);

function Xn(e, t) {
    if (ss(e) || ss(t)) throw new Error("Invalid value");
    const n = [{
        src: e,
        des: t
    }];
    for (; n.length;) {
        const {
            src: r,
            des: s
        } = n.pop();
        Object.keys(r).forEach(o => {
            o !== "__proto__" && (fe(r[o]) && !fe(s[o]) && (s[o] = Array.isArray(r[o]) ? [] : me()), ss(s[o]) || ss(r[o]) ? s[o] = r[o] : n.push({
                src: r[o],
                des: s[o]
            }))
        })
    }
}

function Jy(e, t = e.getCurrentLanguage(), n = e.getCurrentDirection()) {
    const r = {
        htmlAttrs: {},
        link: [],
        meta: []
    };
    if (e.dir && (r.htmlAttrs.dir = n), e.lang && t && (r.htmlAttrs.lang = t), e.seo) {
        const s = Zy(e);
        r.link = r.link.concat(s, tv(e)), r.meta = r.meta.concat(nv(e), rv(e), sv(e, e.locales.map(o => o.language || o.code)))
    }
    return r
}

function Qy(e) {
    const t = new Map;
    for (const n of e) {
        if (!n.language) {
            console.warn("Locale `language` ISO code is required to generate alternate link");
            continue
        }
        const [r, s] = n.language.split("-");
        r && s && (n.isCatchallLocale || !t.has(r)) && t.set(r, n), t.set(n.language, n)
    }
    return t
}

function Zy(e) {
    if (!e.hreflangLinks) return [];
    const t = [],
        n = Qy(e.locales);
    for (const [r, s] of n.entries()) {
        const o = ev(r, s, e);
        o && (t.push(o), e.defaultLocale && e.defaultLocale === s.code && t[0].hreflang !== "x-default" && t.unshift({
            [e.key]: "i18n-xd",
            rel: "alternate",
            href: o.href,
            hreflang: "x-default"
        }))
    }
    return t
}

function ev(e, t, n, r = n.strictCanonicals ? n.getRouteWithoutQuery() : void 0) {
    const s = n.getLocalizedRoute(t.code, r);
    if (!s) return;
    const o = eo(gn(s) ? s : nr(n.baseUrl, s), n.strictCanonicals ? jf(n) : {});
    return {
        [n.key]: `i18n-alt-${e}`,
        rel: "alternate",
        href: o,
        hreflang: e
    }
}

function Uf(e, t = e.getCurrentRoute()) {
    const n = e.getLocaleRoute(Object.assign({}, t, {
        path: void 0,
        name: e.getRouteBaseName(t)
    }));
    return n ? eo(nr(e.baseUrl, n.path), jf(e)) : ""
}

function tv(e, t = Uf(e)) {
    return t ? [{
        [e.key]: "i18n-can",
        rel: "canonical",
        href: t
    }] : []
}

function jf(e, t = e.getCurrentRoute()) {
    const r = e.getLocaleRoute(Object.assign({}, t, {
            path: void 0,
            name: e.getRouteBaseName(t)
        }))?.query ?? {},
        s = {};
    for (const o of e.canonicalQueries.filter(i => i in r)) {
        s[o] ??= [];
        for (const i of ov(r[o])) s[o].push(i || "")
    }
    return s
}

function nv(e, t = Uf(e)) {
    return t ? [{
        [e.key]: "i18n-og-url",
        property: "og:url",
        content: t
    }] : []
}

function rv(e, t = e.getCurrentLanguage()) {
    return t ? [{
        [e.key]: "i18n-og",
        property: "og:locale",
        content: Vf(t)
    }] : []
}

function sv(e, t, n = e.getCurrentLanguage()) {
    return t.filter(s => s && s !== n).map(s => ({
        [e.key]: `i18n-og-alt-${s}`,
        property: "og:locale:alternate",
        content: Vf(s)
    }))
}

function Vf(e = "") {
    return e.replace(/-/g, "_")
}

function ov(e) {
    return Array.isArray(e) ? e : [e]
}

function Ns(e, t, n = e.getLocale()) {
    if (G(t) && gn(t, {
            acceptRelative: !0
        })) return t;
    try {
        return Wf(e, t, n).fullPath
    } catch {
        return ""
    }
}

function Bf(e, t, n = e.getLocale()) {
    try {
        return Wf(e, t, n)
    } catch {
        return
    }
}

function iv(e) {
    if (!G(e)) return Oe({}, e);
    if (e[0] === "/") {
        const {
            pathname: t,
            search: n,
            hash: r
        } = ii(e);
        return {
            path: t,
            query: Zi(n),
            hash: r
        }
    }
    return {
        name: e
    }
}

function Wf(e, t, n) {
    const r = iv(t),
        s = e.router.resolve(e.resolveLocalizedRouteObject(r, n));
    return s.name ? s : e.router.resolve(t)
}

function la(e, t, n = e.router.currentRoute.value) {
    const r = e.getRouteBaseName(n);
    if (!r) return "";
    const s = {
            name: r,
            params: Oe({}, n.params, e.getLocalizedDynamicParams(t)),
            fullPath: n.fullPath,
            query: n.query,
            hash: n.hash,
            path: n.path,
            meta: n.meta
        },
        o = Ns(e, s, t);
    return e.afterSwitchLocalePath(o, t)
}

function Kf(e) {
    const t = e || oe();
    return t.ssrContext?.head || t.runWithContext(() => {
        if (Ys()) {
            const n = $e(na);
            if (!n) throw new Error("[nuxt] [unhead] Missing Unhead instance.");
            return n
        }
    })
}

function av(e, t = {}) {
    const n = t.head || Kf(t.nuxt);
    return s_(e, {
        head: n,
        ...t
    })
}

function lv(e, t, n = e.getLocale(), r = e.getLocales(), s = e.getBaseUrl()) {
    const o = r.find(a => a.code === n) || {},
        i = typeof t.seo == "object" && t.seo?.canonicalQueries || [];
    return s || console.warn("I18n `baseUrl` is required to generate valid SEO tag links."), {
        ...t,
        key: "id",
        locales: r,
        baseUrl: s,
        canonicalQueries: i,
        hreflangLinks: e.routingOptions.hreflangLinks,
        defaultLocale: e.routingOptions.defaultLocale,
        strictCanonicals: e.routingOptions.strictCanonicals,
        getRouteBaseName: e.getRouteBaseName,
        getCurrentRoute: () => e.router.currentRoute.value,
        getCurrentLanguage: () => o.language,
        getCurrentDirection: () => o.dir || "ltr",
        getLocaleRoute: a => Bf(e, a),
        getLocalizedRoute: (a, l) => la(e, a, l),
        getRouteWithoutQuery: () => {
            try {
                return Oe({}, e.router.resolve({
                    query: {}
                }), {
                    meta: e.router.currentRoute.value.meta
                })
            } catch {
                return
            }
        }
    }
}

function cv(e, {
    dir: t = !0,
    lang: n = !0,
    seo: r = !0
}) {
    return Jy(lv(e, {
        dir: t,
        lang: n,
        seo: r
    }))
}

function uv(e = 0) {
    return t => {
        const s = (typeof t == "string" ? t : t.pathname).split("?")[0].split("/");
        return s[0] === "" && s.shift(), s.length > e && s[e] || ""
    }
}
const io = "___",
    fv = "default",
    s0 = io + fv;

function Gf(e) {
    return typeof e == "string" ? e : e != null ? e.toString() : ""
}

function xo(e) {
    return Gf(typeof e == "object" ? e?.name : e).split(io)[0]
}

function dv(e, t, n) {
    return e + io + t
}
const pv = uv(0),
    qf = e => pv(e),
    hv = e => e.split(io).at(1) ?? "";

function mv(e) {
    return String(typeof e != "object" ? e : e?.name || e?.path || "")
}

function gv(e) {
    const t = mv(e);
    return t[0] === "/" ? qf(t) : hv(t)
}

function _v(e) {
    return (t, n) => dv(Gf(t), n)
}

function yv(e) {
    return (t, n) => {
        const r = "/" + n + (t.path === "/" ? "" : t.path),
            s = e.options.routes.find(o => o.path === r);
        return s == null ? t : e.resolve(Oe({}, t, s, {
            path: r
        }))
    }
}
const Nr = ["de", "en", "es", "fr", "it", "pt"],
    xs = {
        de: [],
        en: [],
        es: [],
        fr: [],
        it: [],
        pt: []
    },
    vv = [],
    Br = [{
        code: "de",
        language: "de-DE",
        name: "Deutsch"
    }, {
        code: "en",
        language: "en-GB",
        name: "English"
    }, {
        code: "es",
        language: "es-ES",
        name: "Español"
    }, {
        code: "fr",
        language: "fr-FR",
        name: "Français"
    }, {
        code: "it",
        language: "it-IT",
        name: "Italiano"
    }, {
        code: "pt",
        language: "pt-PT",
        name: "Português"
    }];

function Vl(e) {
    return typeof e == "string" ? `'${e}'` : new bv().serialize(e)
}
const bv = (function() {
    class e {
        #e = new Map;
        compare(n, r) {
            const s = typeof n,
                o = typeof r;
            return s === "string" && o === "string" ? n.localeCompare(r) : s === "number" && o === "number" ? n - r : String.prototype.localeCompare.call(this.serialize(n, !0), this.serialize(r, !0))
        }
        serialize(n, r) {
            if (n === null) return "null";
            switch (typeof n) {
                case "string":
                    return r ? n : `'${n}'`;
                case "bigint":
                    return `${n}n`;
                case "object":
                    return this.$object(n);
                case "function":
                    return this.$function(n)
            }
            return String(n)
        }
        serializeObject(n) {
            const r = Object.prototype.toString.call(n);
            if (r !== "[object Object]") return this.serializeBuiltInType(r.length < 10 ? `unknown:${r}` : r.slice(8, -1), n);
            const s = n.constructor,
                o = s === Object || s === void 0 ? "" : s.name;
            if (o !== "" && globalThis[o] === s) return this.serializeBuiltInType(o, n);
            if (typeof n.toJSON == "function") {
                const i = n.toJSON();
                return o + (i !== null && typeof i == "object" ? this.$object(i) : `(${this.serialize(i)})`)
            }
            return this.serializeObjectEntries(o, Object.entries(n))
        }
        serializeBuiltInType(n, r) {
            const s = this["$" + n];
            if (s) return s.call(this, r);
            if (typeof r?.entries == "function") return this.serializeObjectEntries(n, r.entries());
            throw new Error(`Cannot serialize ${n}`)
        }
        serializeObjectEntries(n, r) {
            const s = Array.from(r).sort((i, a) => this.compare(i[0], a[0]));
            let o = `${n}{`;
            for (let i = 0; i < s.length; i++) {
                const [a, l] = s[i];
                o += `${this.serialize(a,!0)}:${this.serialize(l)}`, i < s.length - 1 && (o += ",")
            }
            return o + "}"
        }
        $object(n) {
            let r = this.#e.get(n);
            return r === void 0 && (this.#e.set(n, `#${this.#e.size}`), r = this.serializeObject(n), this.#e.set(n, r)), r
        }
        $function(n) {
            const r = Function.prototype.toString.call(n);
            return r.slice(-15) === "[native code] }" ? `${n.name||""}()[native]` : `${n.name}(${n.length})${r.replace(/\s*\n\s*/g,"")}`
        }
        $Array(n) {
            let r = "[";
            for (let s = 0; s < n.length; s++) r += this.serialize(n[s]), s < n.length - 1 && (r += ",");
            return r + "]"
        }
        $Date(n) {
            try {
                return `Date(${n.toISOString()})`
            } catch {
                return "Date(null)"
            }
        }
        $ArrayBuffer(n) {
            return `ArrayBuffer[${new Uint8Array(n).join(",")}]`
        }
        $Set(n) {
            return `Set${this.$Array(Array.from(n).sort((r,s)=>this.compare(r,s)))}`
        }
        $Map(n) {
            return this.serializeObjectEntries("Map", n.entries())
        }
    }
    for (const t of ["Error", "RegExp", "URL"]) e.prototype["$" + t] = function(n) {
        return `${t}(${n})`
    };
    for (const t of ["Int8Array", "Uint8Array", "Uint8ClampedArray", "Int16Array", "Uint16Array", "Int32Array", "Uint32Array", "Float32Array", "Float64Array"]) e.prototype["$" + t] = function(n) {
        return `${t}[${n.join(",")}]`
    };
    for (const t of ["BigInt64Array", "BigUint64Array"]) e.prototype["$" + t] = function(n) {
        return `${t}[${n.join("n,")}${n.length>0?"n":""}]`
    };
    return e
})();

function Ev(e, t) {
    return e === t || Vl(e) === Vl(t)
}
const o0 = Symbol.for("nuxt:client-only"),
    os = "<div></div>",
    Mo = new WeakMap;

function wv(e) {
    if (Mo.has(e)) return Mo.get(e);
    const t = {
        ...e
    };
    return t.render ? t.render = (n, r, s, o, i, a) => {
        if (o.mounted$ ?? n.mounted$) {
            const l = e.render?.bind(n)(n, r, s, o, i, a);
            return l.children === null || typeof l.children == "string" ? dt(l) : Te(l)
        }
        return No(n._.vnode.el, os)
    } : t.template &&= `
      <template v-if="mounted$">${e.template}</template>
      <template v-else>${os}</template>
    `, t.setup = (n, r) => {
        const s = oe(),
            o = hn(s.isHydrating === !1),
            i = en();
        if (s.isHydrating) {
            const l = {
                    ...i.attrs
                },
                u = Cv(i);
            for (const c in l) delete i.attrs[c];
            Qn(() => {
                Object.assign(i.attrs, l), i.vnode.dirs = u
            })
        }
        Qn(() => {
            o.value = !0
        });
        const a = e.setup?.(n, r) || {};
        return Fs(a) ? Promise.resolve(a).then(l => typeof l != "function" ? (l ||= {}, l.mounted$ = o, l) : (...u) => {
            if (o.value || !s.isHydrating) {
                const c = l(...u);
                return c.children === null || typeof c.children == "string" ? dt(c) : Te(c)
            }
            return No(i?.vnode.el, os)
        }) : typeof a == "function" ? (...l) => {
            if (o.value) {
                const u = a(...l),
                    c = t.inheritAttrs !== !1 ? r.attrs : void 0;
                return u.children === null || typeof u.children == "string" ? dt(u, c) : Te(u, c)
            }
            return No(i?.vnode.el, os)
        } : Object.assign(a, {
            mounted$: o
        })
    }, Mo.set(e, t), t
}

function Cv(e) {
    if (!e || !e.vnode.dirs) return null;
    const t = e.vnode.dirs;
    return e.vnode.dirs = null, t
}
const Rv = "$s";

function Ie(...e) {
    const t = typeof e[e.length - 1] == "string" ? e.pop() : void 0;
    typeof e[0] != "string" && e.unshift(t);
    const [n, r] = e;
    if (!n || typeof n != "string") throw new TypeError("[nuxt] [useState] key must be a string: " + n);
    if (r !== void 0 && typeof r != "function") throw new Error("[nuxt] [useState] init must be a function: " + r);
    const s = Rv + n,
        o = oe(),
        i = Zc(o.payload.state, s);
    if (i.value === void 0 && r) {
        const a = r();
        if (Se(a)) return o.payload.state[s] = a, a;
        i.value = a
    }
    return i
}

function Tv(e, t) {
    if (typeof e != "string") throw new TypeError("argument str must be a string");
    const n = {},
        r = t || {},
        s = r.decode || Lv;
    let o = 0;
    for (; o < e.length;) {
        const i = e.indexOf("=", o);
        if (i === -1) break;
        let a = e.indexOf(";", o);
        if (a === -1) a = e.length;
        else if (a < i) {
            o = e.lastIndexOf(";", i - 1) + 1;
            continue
        }
        const l = e.slice(o, i).trim();
        if (r?.filter && !r?.filter(l)) {
            o = a + 1;
            continue
        }
        if (n[l] === void 0) {
            let u = e.slice(i + 1, a).trim();
            u.codePointAt(0) === 34 && (u = u.slice(1, -1)), n[l] = Sv(u, s)
        }
        o = a + 1
    }
    return n
}

function Lv(e) {
    return e.includes("%") ? decodeURIComponent(e) : e
}

function Sv(e, t) {
    try {
        return t(e)
    } catch {
        return e
    }
}
const is = /^[\u0009\u0020-\u007E\u0080-\u00FF]+$/;

function Bl(e, t, n) {
    const r = n || {},
        s = r.encode || encodeURIComponent;
    if (typeof s != "function") throw new TypeError("option encode is invalid");
    if (!is.test(e)) throw new TypeError("argument name is invalid");
    const o = s(t);
    if (o && !is.test(o)) throw new TypeError("argument val is invalid");
    let i = e + "=" + o;
    if (r.maxAge !== void 0 && r.maxAge !== null) {
        const a = r.maxAge - 0;
        if (Number.isNaN(a) || !Number.isFinite(a)) throw new TypeError("option maxAge is invalid");
        i += "; Max-Age=" + Math.floor(a)
    }
    if (r.domain) {
        if (!is.test(r.domain)) throw new TypeError("option domain is invalid");
        i += "; Domain=" + r.domain
    }
    if (r.path) {
        if (!is.test(r.path)) throw new TypeError("option path is invalid");
        i += "; Path=" + r.path
    }
    if (r.expires) {
        if (!Av(r.expires) || Number.isNaN(r.expires.valueOf())) throw new TypeError("option expires is invalid");
        i += "; Expires=" + r.expires.toUTCString()
    }
    if (r.httpOnly && (i += "; HttpOnly"), r.secure && (i += "; Secure"), r.priority) switch (typeof r.priority == "string" ? r.priority.toLowerCase() : r.priority) {
        case "low": {
            i += "; Priority=Low";
            break
        }
        case "medium": {
            i += "; Priority=Medium";
            break
        }
        case "high": {
            i += "; Priority=High";
            break
        }
        default:
            throw new TypeError("option priority is invalid")
    }
    if (r.sameSite) switch (typeof r.sameSite == "string" ? r.sameSite.toLowerCase() : r.sameSite) {
        case !0: {
            i += "; SameSite=Strict";
            break
        }
        case "lax": {
            i += "; SameSite=Lax";
            break
        }
        case "strict": {
            i += "; SameSite=Strict";
            break
        }
        case "none": {
            i += "; SameSite=None";
            break
        }
        default:
            throw new TypeError("option sameSite is invalid")
    }
    return r.partitioned && (i += "; Partitioned"), i
}

function Av(e) {
    return Object.prototype.toString.call(e) === "[object Date]" || e instanceof Date
}

function gt(e) {
    if (typeof e != "object") return e;
    var t, n, r = Object.prototype.toString.call(e);
    if (r === "[object Object]") {
        if (e.constructor !== Object && typeof e.constructor == "function") {
            n = new e.constructor;
            for (t in e) e.hasOwnProperty(t) && n[t] !== e[t] && (n[t] = gt(e[t]))
        } else {
            n = {};
            for (t in e) t === "__proto__" ? Object.defineProperty(n, t, {
                value: gt(e[t]),
                configurable: !0,
                enumerable: !0,
                writable: !0
            }) : n[t] = gt(e[t])
        }
        return n
    }
    if (r === "[object Array]") {
        for (t = e.length, n = Array(t); t--;) n[t] = gt(e[t]);
        return n
    }
    return r === "[object Set]" ? (n = new Set, e.forEach(function(s) {
        n.add(gt(s))
    }), n) : r === "[object Map]" ? (n = new Map, e.forEach(function(s, o) {
        n.set(gt(o), gt(s))
    }), n) : r === "[object Date]" ? new Date(+e) : r === "[object RegExp]" ? (n = new RegExp(e.source, e.flags), n.lastIndex = e.lastIndex, n) : r === "[object DataView]" ? new e.constructor(gt(e.buffer)) : r === "[object ArrayBuffer]" ? e.slice(0) : r.slice(-6) === "Array]" ? new e.constructor(e) : e
}
const Pv = {
        path: "/",
        watch: !0,
        decode: e => Ji(decodeURIComponent(e)),
        encode: e => encodeURIComponent(typeof e == "string" ? e : JSON.stringify(e))
    },
    as = globalThis.cookieStore;

function Yf(e, t) {
    const n = {
        ...Pv,
        ...t
    };
    n.filter ??= u => u === e;
    const r = Wl(n) || {};
    let s;
    n.maxAge !== void 0 ? s = n.maxAge * 1e3 : n.expires && (s = n.expires.getTime() - Date.now());
    const o = s !== void 0 && s <= 0,
        i = o || r[e] === void 0 || r[e] === null,
        a = gt(o ? void 0 : r[e] ?? n.default?.()),
        l = s && !o ? kv(a, s, n.watch && n.watch !== "shallow") : bt(a);
    {
        let u = null;
        try {
            !as && typeof BroadcastChannel < "u" && (u = new BroadcastChannel(`nuxt:cookies:${e}`))
        } catch {}
        const c = (E = !1) => {
                !E && (n.readonly || Ev(l.value, r[e])) || (Iv(e, l.value, n), r[e] = gt(l.value), u?.postMessage({
                    value: n.encode(l.value)
                }))
            },
            f = E => {
                const _ = E.refresh ? Wl(n)?.[e] : n.decode(E.value);
                d = !0, l.value = _, r[e] = gt(_), On(() => {
                    d = !1
                })
            };
        let d = !1;
        const p = !!$r();
        if (p && hs(() => {
                d = !0, c(), u?.close()
            }), as) {
            const E = _ => {
                const C = _.changed.find(b => b.name === e),
                    y = _.deleted.find(b => b.name === e);
                C && f({
                    value: C.value
                }), y && f({
                    value: null
                })
            };
            as.addEventListener("change", E), p && hs(() => as.removeEventListener("change", E))
        } else u && (u.onmessage = ({
            data: E
        }) => f(E));
        n.watch && ft(l, () => {
            d || c()
        }, {
            deep: n.watch !== "shallow"
        }), i && c(i)
    }
    return l
}

function Wl(e = {}) {
    return Tv(document.cookie, e)
}

function Ov(e, t, n = {}) {
    return t == null ? Bl(e, t, {
        ...n,
        maxAge: -1
    }) : Bl(e, t, n)
}

function Iv(e, t, n = {}) {
    document.cookie = Ov(e, t, n)
}
const Kl = 2147483647;

function kv(e, t, n) {
    let r, s, o = 0;
    const i = n ? bt(e) : {
        value: e
    };
    return $r() && hs(() => {
        s?.(), clearTimeout(r)
    }), hp((a, l) => {
        n && (s = ft(i, l));

        function u() {
            o = 0, clearTimeout(r);
            const c = t - o,
                f = c < Kl ? c : Kl;
            r = setTimeout(() => {
                if (o += f, o < t) return u();
                i.value = void 0, l()
            }, f)
        }
        return {
            get() {
                return a(), i.value
            },
            set(c) {
                u(), i.value = c, l()
            }
        }
    })
}

function Xf(e) {
    return new URL(globalThis.location.href)
}

function Nv(e = {}) {
    const t = hn(""),
        n = hn(e.politeness || "polite"),
        r = Kf();

    function s(u = "", c = "polite") {
        t.value = u, n.value = c
    }

    function o(u) {
        return s(u, "polite")
    }

    function i(u) {
        return s(u, "assertive")
    }

    function a() {
        s(document?.title?.trim(), n.value)
    }

    function l() {
        r?.hooks?.removeHook("dom:rendered", a)
    }
    return a(), r?.hooks?.hook("dom:rendered", () => {
        a()
    }), {
        _cleanup: l,
        message: t,
        politeness: n,
        set: s,
        polite: o,
        assertive: i
    }
}

function xv(e = {}) {
    const t = oe(),
        n = t._routeAnnouncer ||= Nv(e);
    return e.politeness !== n.politeness.value && (n.politeness.value = e.politeness || "polite"), $r() && (t._routeAnnouncerDeps ||= 0, t._routeAnnouncerDeps++, hs(() => {
        t._routeAnnouncerDeps--, t._routeAnnouncerDeps === 0 && (n._cleanup(), delete t._routeAnnouncer)
    })), n
}
const zf = new Map,
    Mv = pf((e, t, n) => {
        if (t === "messages" || t === "datetimeFormats" || t === "numberFormats") return e[t] ??= me(null), Xn(n, e[t]), !0
    });
async function Dv(e) {
    const t = oe();
    let n = {
        messages: me(null)
    };
    for (const r of e) {
        const s = await r().then(i => i.default),
            o = we(s) ? await t.runWithContext(() => s()) : s;
        n = Mv(me(null), o, n)
    }
    return n.fallbackLocale ??= !1, n
}
const Fv = e => oo(e) === "[object Module]",
    $v = e => Fv(e) || !1;
async function Hv(e, t) {
    const n = oe();
    try {
        const r = await n.runWithContext(t.load).then(s => $v(s) ? s.default : s);
        return we(r) ? await n.runWithContext(() => r(e)) : r
    } catch (r) {
        throw new Error(`Failed loading locale (${e}): ` + r.message)
    }
}
async function Uv(e, t = []) {
    const n = oe(),
        r = await Promise.all(t.map(async o => {
            const i = jv(o),
                a = i || await n.runWithContext(() => Hv(e, o));
            return !i && o.cache !== !1 && zf.set(o.key, {
                ttl: Date.now() + 86400 * 1e3,
                value: a
            }), a
        })),
        s = {};
    for (const o of r) Xn(o, s);
    return s
}

function jv(e) {
    if (e.cache === !1) return;
    const t = zf.get(e.key);
    if (t != null) return t.ttl > Date.now() ? t.value : void 0
}

function ca(e) {
    return e != null && "global" in e && "mode" in e ? e.global : e
}

function ls(e) {
    const t = ca(e);
    return "__composer" in t ? t.__composer : t
}

function ao(e, t) {
    return e ? e.$config.public.i18n : to().public.i18n
}

function Wr(e) {
    const t = ao(e).detectBrowserLanguage,
        n = t || {};
    return {
        ...n,
        enabled: !!t,
        cookieKey: n.cookieKey || "i18n_redirected"
    }
}

function Vv(e) {
    if (e) return {
        path: "/" + (G(e) ? e : e.path).replace(/^\//, ""),
        code: !G(e) && e.statusCode || 302
    }
}

function Bv(e) {
    return Array.isArray(e) ? e : [e]
}

function Wv(e, t, n) {
    const r = (o = "") => o.replace(/https?:\/\//, ""),
        s = e.filter(o => r(o.domain) === t || Bv(o.domains).includes(t));
    return s.length <= 1 ? s[0]?.code : s.find(o => o.code === n)?.code || s.find(o => o.defaultForDomains?.includes(t) ?? o.domainDefault)?.code
}

function Kv(e, t, n) {
    const r = Br.find(o => o.code === n),
        s = e?.[n]?.domain || r?.domain || r?.domains?.find(o => o === t.host);
    if (s) return gn(s, {
        strict: !0
    }) ? s : t.protocol + "//" + s
}

function Gv(e) {
    const t = {};
    for (const n of Nr) {
        const r = qv(e, [n]),
            s = Yv(n, r);
        t[n] = {
            fallbacks: r,
            cacheable: s
        }
    }
    return t
}

function qv(e, t) {
    if (e === !1) return [];
    if (Pe(e)) return e;
    let n = [];
    if (G(e)) return t.every(s => s !== e) && n.push(e), n;
    const r = [...t, "default"];
    for (const s of r) s in e && (n = [...n, ...e[s].filter(Boolean)]);
    return n
}

function Gl(e) {
    return xs[e] != null && xs[e].every(t => t.cache !== !1)
}

function Yv(e, t) {
    return Gl(e) && t.every(n => Gl(n))
}

function Xv(e) {
    return Br.find(t => !!t.defaultForDomains?.includes(e))?.code
}
const Pn = e => Nr.includes(e || ""),
    ql = e => Pn(e) ? e : void 0,
    Jf = () => Ie("i18n:cached-locale-configs", () => {}),
    Qf = () => Ie("i18n:resolved-locale", () => "");

function zv({
    cookieCrossOrigin: e,
    cookieDomain: t,
    cookieSecure: n,
    cookieKey: r
}) {
    const s = new Date;
    return Yf(r || "i18n_redirected", {
        path: "/",
        readonly: !1,
        expires: new Date(s.setDate(s.getDate() + 365)),
        sameSite: e ? "none" : "lax",
        domain: t || void 0,
        secure: e || n
    })
}

function Jv(e, t, n) {
    const r = ca(t),
        s = ao(e),
        o = Wr(e),
        i = Jf(),
        a = zv(o),
        l = new Set,
        u = C => i.value[C],
        c = C => Kv(s.domainLocales, Xf(), C),
        f = ub(e, s.baseUrl),
        d = Qf(),
        p = async C => {
            const y = u(C)?.fallbacks ?? [];
            y.includes(C) || y.push(C);
            for (const b of y) {
                const h = await e.runWithContext(() => Uv(b, xs[b]));
                r.mergeLocaleMessage(b, h)
            }
        }, E = async C => {
            if (!(C in xs)) return;
            const y = u(C)?.cacheable ? {} : {
                    "Cache-Control": "no-cache"
                },
                b = await $fetch(`/_i18n/tv34XEqE/${C}/messages.json`, {
                    headers: y
                });
            for (const h of Object.keys(b)) r.mergeLocaleMessage(h, b[h])
        }, _ = {
            vueI18n: t,
            initial: !0,
            preloaded: !1,
            config: s,
            rootRedirect: Vv(s.rootRedirect),
            redirectStatusCode: s.redirectStatusCode ?? 302,
            dynamicResourcesSSG: !0,
            getDefaultLocale: () => n,
            getLocale: () => ye(r.locale),
            setLocale: async C => {
                const y = _.getLocale();
                C === y || !Pn(C) || (Se(r.locale) ? r.locale.value = C : r.locale = C, await e.callHook("i18n:localeSwitched", {
                    newLocale: C,
                    oldLocale: y
                }), d.value = C)
            },
            setLocaleSuspend: async C => {
                Pn(C) && (_.vueI18n.__pendingLocale = C, _.vueI18n.__pendingLocalePromise = new Promise(y => {
                    _.vueI18n.__resolvePendingLocalePromise = async () => {
                        _.setCookieLocale(C), await _.setLocale(C), _.vueI18n.__pendingLocale = void 0, y()
                    }
                }), (e.isHydrating || !_.config.skipSettingLocaleOnNavigate) && await _.vueI18n.__resolvePendingLocalePromise?.())
            },
            getLocales: () => ye(r.locales).map(C => G(C) ? {
                code: C
            } : C),
            setCookieLocale: C => {
                o.useCookie && Pn(C) && (a.value = C)
            },
            getBaseUrl: C => nr(C && c(C) || f(), e.$config.app.baseURL),
            loadMessages: async C => {
                if (!(e.isHydrating && l.has(C))) try {
                    return _.dynamicResourcesSSG ? await p(C) : await E(C)
                } catch (y) {
                    console.warn(`Failed to load messages for locale "${C}"`, y)
                } finally {
                    l.add(C)
                }
            },
            composableCtx: void 0
        };
    return _.composableCtx = ab(_, e), _
}

function Kr(e) {
    if (e._nuxtI18n == null) throw new Error("Nuxt I18n context has not been set up yet.");
    return e._nuxtI18n
}

function Qv(e, t) {
    const n = [];
    for (const [r, s] of t.entries()) {
        const o = e.find(i => i.language?.toLowerCase() === s.toLowerCase());
        if (o) {
            n.push({
                code: o.code,
                score: 1 - r / t.length
            });
            break
        }
    }
    for (const [r, s] of t.entries()) {
        const o = s.split("-")[0].toLowerCase(),
            i = e.find(a => a.language?.split("-")[0].toLowerCase() === o);
        if (i) {
            n.push({
                code: i.code,
                score: .999 - r / t.length
            });
            break
        }
    }
    return n
}

function Zv(e, t) {
    return e.score === t.score ? t.code.length - e.code.length : t.score - e.score
}

function eb(e, t) {
    return Qv(e.map(r => ({
        code: r.code,
        language: r.language || r.code
    })), t).sort(Zv).at(0)?.code ?? ""
}
const tb = (e, t) => Yf(t).value || void 0,
    nb = (e, t) => gv(t),
    rb = e => eb(Br, navigator.languages),
    sb = (e, t, n) => {
        const r = new URL(window.location.href).host,
            s = Br.map(o => ({
                ...o,
                domain: n[o.code]?.domain ?? o.domain
            }));
        return Wv(s, r, qf(t))
    },
    lo = (e, t, n) => {
        const r = ao(n);
        return {
            cookie: () => tb(e, t.cookieKey),
            header: () => {},
            navigator: () => rb(),
            host: s => sb(e, s, r.domainLocales),
            route: s => nb(e, s)
        }
    },
    ob = e => !!e.path && !e.name;

function Gr(e) {
    const t = e?._nuxtI18n?.composableCtx;
    if (!t) throw new Error("i18n context is not initialized. Ensure the i18n plugin is installed and the composable is used within a Vue component or setup function.");
    return t
}
const ib = Ir;

function ab(e, t = oe()) {
    const n = it();
    lo(void 0, Wr(t), t);
    const r = e.getDefaultLocale(),
        s = _v();

    function o(u, c) {
        u.name = xo(u.name || n.currentRoute.value);
        const f = s(u.name, c);
        return n.hasRoute(f) && (u.name = f), u
    }
    const i = yv(n);

    function a(u, c) {
        const f = i(u, c),
            d = xo(f);
        return d ? (f.name = s(d, c), f) : (f.path = "/" + c + f.path, f.path = ib(f.path, !0), f)
    }
    const l = {
        router: n,
        _head: void 0,
        get head() {
            return this._head ??= av({}), this._head
        },
        metaState: {
            htmlAttrs: {},
            meta: [],
            link: []
        },
        seoSettings: {
            dir: !1,
            lang: !1,
            seo: !1
        },
        localePathPayload: lb(),
        routingOptions: {
            defaultLocale: r,
            strictCanonicals: e.config.experimental.alternateLinkCanonicalQueries ?? !0,
            hreflangLinks: !0
        },
        getLocale: e.getLocale,
        getLocales: e.getLocales,
        getBaseUrl: e.getBaseUrl,
        getRouteBaseName: xo,
        getRouteLocalizedParams: () => n.currentRoute.value.meta.nuxtI18nInternal ?? {},
        getLocalizedDynamicParams: u => l.getRouteLocalizedParams()?.[u],
        afterSwitchLocalePath: (u, c) => (l.getRouteLocalizedParams(), u),
        resolveLocalizedRouteObject: (u, c) => ob(u) ? a(u, c) : o(u, c)
    };
    return l
}

function lb(e = oe()) {
    const t = document.querySelector(`[data-nuxt-i18n-slp="${e._id}"]`)?.textContent;
    return JSON.parse(t || "{}")
}
async function vi(e, t) {
    const n = Kr(e),
        r = n.getLocale();
    if (t === r && !n.initial) return t;
    const s = {
        oldLocale: r,
        newLocale: t,
        initialSetup: n.initial,
        context: e
    };
    let o = await e.callHook("i18n:beforeLocaleSwitch", s);
    return o != null, o ??= s.newLocale, Pn(o) && (t = o), await n.loadMessages(t), await n.setLocaleSuspend(t), t
}

function cb(e, t, n) {
    return !!(e.redirectOn === "root" && t !== "/" || e.redirectOn === "no prefix" && !e.alwaysRedirect && Pn(n))
}

function bi(e, t) {
    const n = Wr(e),
        r = lo(void 0, n, e),
        s = Kr(e),
        o = G(t) ? t : t.path;

    function* i() {
        s.initial && n.enabled && !cb(n, o, r.route(o)) && (yield r.cookie(), yield r.header(), yield r.navigator(), yield n.fallbackLocale), yield r.route(t)
    }
    for (const a of i())
        if (a && Pn(a)) return a;
    return s.getLocale() || s.getDefaultLocale() || ""
}

function Zf(e, t, n) {
    const r = Kr(e),
        s = Gr(e);
    if (t.path === "/" && r.rootRedirect) return fi(Ns(s, r.rootRedirect.path, n), {
        redirectCode: r.rootRedirect.code
    });
    if (r.vueI18n.__pendingLocale && oe()._processingMiddleware || lo(void 0, Wr(e), e).route(t) === n) return;
    const i = la(s, n, t) || Ns(s, t.fullPath, n);
    if (!jm(i, t.fullPath)) return fi(i, {
        redirectCode: r.redirectStatusCode
    })
}

function ub(e, t, n, r) {
    return we(t) ? () => t(e) : () => t ?? ""
}

function fb(e, t, n) {
    return {
        line: e,
        column: t,
        offset: n
    }
}

function Ei(e, t, n) {
    return {
        start: e,
        end: t
    }
}
const pe = {
        EXPECTED_TOKEN: 1,
        INVALID_TOKEN_IN_PLACEHOLDER: 2,
        UNTERMINATED_SINGLE_QUOTE_IN_PLACEHOLDER: 3,
        UNKNOWN_ESCAPE_SEQUENCE: 4,
        INVALID_UNICODE_ESCAPE_SEQUENCE: 5,
        UNBALANCED_CLOSING_BRACE: 6,
        UNTERMINATED_CLOSING_BRACE: 7,
        EMPTY_PLACEHOLDER: 8,
        NOT_ALLOW_NEST_PLACEHOLDER: 9,
        INVALID_LINKED_FORMAT: 10,
        MUST_HAVE_MESSAGES_IN_PLURAL: 11,
        UNEXPECTED_EMPTY_LINKED_MODIFIER: 12,
        UNEXPECTED_EMPTY_LINKED_KEY: 13,
        UNEXPECTED_LEXICAL_ANALYSIS: 14
    },
    db = 17;

function co(e, t, n = {}) {
    const {
        domain: r,
        messages: s,
        args: o
    } = n, i = e, a = new SyntaxError(String(i));
    return a.code = e, t && (a.location = t), a.domain = r, a
}

function pb(e) {
    throw e
}
const Ot = " ",
    hb = "\r",
    Ke = `
`,
    mb = "\u2028",
    gb = "\u2029";

function _b(e) {
    const t = e;
    let n = 0,
        r = 1,
        s = 1,
        o = 0;
    const i = P => t[P] === hb && t[P + 1] === Ke,
        a = P => t[P] === Ke,
        l = P => t[P] === gb,
        u = P => t[P] === mb,
        c = P => i(P) || a(P) || l(P) || u(P),
        f = () => n,
        d = () => r,
        p = () => s,
        E = () => o,
        _ = P => i(P) || l(P) || u(P) ? Ke : t[P],
        C = () => _(n),
        y = () => _(n + o);

    function b() {
        return o = 0, c(n) && (r++, s = 0), i(n) && n++, n++, s++, t[n]
    }

    function h() {
        return i(n + o) && o++, o++, t[n + o]
    }

    function g() {
        n = 0, r = 1, s = 1, o = 0
    }

    function T(P = 0) {
        o = P
    }

    function A() {
        const P = n + o;
        for (; P !== n;) b();
        o = 0
    }
    return {
        index: f,
        line: d,
        column: p,
        peekOffset: E,
        charAt: _,
        currentChar: C,
        currentPeek: y,
        next: b,
        peek: h,
        reset: g,
        resetPeek: T,
        skipToPeek: A
    }
}
const jt = void 0,
    yb = ".",
    Yl = "'",
    vb = "tokenizer";

function bb(e, t = {}) {
    const n = t.location !== !1,
        r = _b(e),
        s = () => r.index(),
        o = () => fb(r.line(), r.column(), r.index()),
        i = o(),
        a = s(),
        l = {
            currentType: 13,
            offset: a,
            startLoc: i,
            endLoc: i,
            lastType: 13,
            lastOffset: a,
            lastStartLoc: i,
            lastEndLoc: i,
            braceNest: 0,
            inLinked: !1,
            text: ""
        },
        u = () => l,
        {
            onError: c
        } = t;

    function f(m, w, S, ...k) {
        const M = u();
        if (w.column += S, w.offset += S, c) {
            const V = n ? Ei(M.startLoc, w) : null,
                L = co(m, V, {
                    domain: vb,
                    args: k
                });
            c(L)
        }
    }

    function d(m, w, S) {
        m.endLoc = o(), m.currentType = w;
        const k = {
            type: w
        };
        return n && (k.loc = Ei(m.startLoc, m.endLoc)), S != null && (k.value = S), k
    }
    const p = m => d(m, 13);

    function E(m, w) {
        return m.currentChar() === w ? (m.next(), w) : (f(pe.EXPECTED_TOKEN, o(), 0, w), "")
    }

    function _(m) {
        let w = "";
        for (; m.currentPeek() === Ot || m.currentPeek() === Ke;) w += m.currentPeek(), m.peek();
        return w
    }

    function C(m) {
        const w = _(m);
        return m.skipToPeek(), w
    }

    function y(m) {
        if (m === jt) return !1;
        const w = m.charCodeAt(0);
        return w >= 97 && w <= 122 || w >= 65 && w <= 90 || w === 95
    }

    function b(m) {
        if (m === jt) return !1;
        const w = m.charCodeAt(0);
        return w >= 48 && w <= 57
    }

    function h(m, w) {
        const {
            currentType: S
        } = w;
        if (S !== 2) return !1;
        _(m);
        const k = y(m.currentPeek());
        return m.resetPeek(), k
    }

    function g(m, w) {
        const {
            currentType: S
        } = w;
        if (S !== 2) return !1;
        _(m);
        const k = m.currentPeek() === "-" ? m.peek() : m.currentPeek(),
            M = b(k);
        return m.resetPeek(), M
    }

    function T(m, w) {
        const {
            currentType: S
        } = w;
        if (S !== 2) return !1;
        _(m);
        const k = m.currentPeek() === Yl;
        return m.resetPeek(), k
    }

    function A(m, w) {
        const {
            currentType: S
        } = w;
        if (S !== 7) return !1;
        _(m);
        const k = m.currentPeek() === ".";
        return m.resetPeek(), k
    }

    function P(m, w) {
        const {
            currentType: S
        } = w;
        if (S !== 8) return !1;
        _(m);
        const k = y(m.currentPeek());
        return m.resetPeek(), k
    }

    function H(m, w) {
        const {
            currentType: S
        } = w;
        if (!(S === 7 || S === 11)) return !1;
        _(m);
        const k = m.currentPeek() === ":";
        return m.resetPeek(), k
    }

    function F(m, w) {
        const {
            currentType: S
        } = w;
        if (S !== 9) return !1;
        const k = () => {
                const V = m.currentPeek();
                return V === "{" ? y(m.peek()) : V === "@" || V === "|" || V === ":" || V === "." || V === Ot || !V ? !1 : V === Ke ? (m.peek(), k()) : j(m, !1)
            },
            M = k();
        return m.resetPeek(), M
    }

    function N(m) {
        _(m);
        const w = m.currentPeek() === "|";
        return m.resetPeek(), w
    }

    function j(m, w = !0) {
        const S = (M = !1, V = "") => {
                const L = m.currentPeek();
                return L === "{" || L === "@" || !L ? M : L === "|" ? !(V === Ot || V === Ke) : L === Ot ? (m.peek(), S(!0, Ot)) : L === Ke ? (m.peek(), S(!0, Ke)) : !0
            },
            k = S();
        return w && m.resetPeek(), k
    }

    function x(m, w) {
        const S = m.currentChar();
        return S === jt ? jt : w(S) ? (m.next(), S) : null
    }

    function K(m) {
        const w = m.charCodeAt(0);
        return w >= 97 && w <= 122 || w >= 65 && w <= 90 || w >= 48 && w <= 57 || w === 95 || w === 36
    }

    function ne(m) {
        return x(m, K)
    }

    function ce(m) {
        const w = m.charCodeAt(0);
        return w >= 97 && w <= 122 || w >= 65 && w <= 90 || w >= 48 && w <= 57 || w === 95 || w === 36 || w === 45
    }

    function X(m) {
        return x(m, ce)
    }

    function ee(m) {
        const w = m.charCodeAt(0);
        return w >= 48 && w <= 57
    }

    function Y(m) {
        return x(m, ee)
    }

    function se(m) {
        const w = m.charCodeAt(0);
        return w >= 48 && w <= 57 || w >= 65 && w <= 70 || w >= 97 && w <= 102
    }

    function tt(m) {
        return x(m, se)
    }

    function Ye(m) {
        let w = "",
            S = "";
        for (; w = Y(m);) S += w;
        return S
    }

    function He(m) {
        let w = "";
        for (;;) {
            const S = m.currentChar();
            if (S === "{" || S === "}" || S === "@" || S === "|" || !S) break;
            if (S === Ot || S === Ke)
                if (j(m)) w += S, m.next();
                else {
                    if (N(m)) break;
                    w += S, m.next()
                }
            else w += S, m.next()
        }
        return w
    }

    function Lt(m) {
        C(m);
        let w = "",
            S = "";
        for (; w = X(m);) S += w;
        const k = m.currentChar();
        if (k && k !== "}" && k !== jt && k !== Ot && k !== Ke && k !== "　") {
            const M = z(m);
            return f(pe.INVALID_TOKEN_IN_PLACEHOLDER, o(), 0, S + M), S + M
        }
        return m.currentChar() === jt && f(pe.UNTERMINATED_CLOSING_BRACE, o(), 0), S
    }

    function St(m) {
        C(m);
        let w = "";
        return m.currentChar() === "-" ? (m.next(), w += `-${Ye(m)}`) : w += Ye(m), m.currentChar() === jt && f(pe.UNTERMINATED_CLOSING_BRACE, o(), 0), w
    }

    function At(m) {
        return m !== Yl && m !== Ke
    }

    function We(m) {
        C(m), E(m, "'");
        let w = "",
            S = "";
        for (; w = x(m, At);) w === "\\" ? S += $(m) : S += w;
        const k = m.currentChar();
        return k === Ke || k === jt ? (f(pe.UNTERMINATED_SINGLE_QUOTE_IN_PLACEHOLDER, o(), 0), k === Ke && (m.next(), E(m, "'")), S) : (E(m, "'"), S)
    }

    function $(m) {
        const w = m.currentChar();
        switch (w) {
            case "\\":
            case "'":
                return m.next(), `\\${w}`;
            case "u":
                return q(m, w, 4);
            case "U":
                return q(m, w, 6);
            default:
                return f(pe.UNKNOWN_ESCAPE_SEQUENCE, o(), 0, w), ""
        }
    }

    function q(m, w, S) {
        E(m, w);
        let k = "";
        for (let M = 0; M < S; M++) {
            const V = tt(m);
            if (!V) {
                f(pe.INVALID_UNICODE_ESCAPE_SEQUENCE, o(), 0, `\\${w}${k}${m.currentChar()}`);
                break
            }
            k += V
        }
        return `\\${w}${k}`
    }

    function B(m) {
        return m !== "{" && m !== "}" && m !== Ot && m !== Ke
    }

    function z(m) {
        C(m);
        let w = "",
            S = "";
        for (; w = x(m, B);) S += w;
        return S
    }

    function re(m) {
        let w = "",
            S = "";
        for (; w = ne(m);) S += w;
        return S
    }

    function _e(m) {
        const w = S => {
            const k = m.currentChar();
            return k === "{" || k === "@" || k === "|" || k === "(" || k === ")" || !k || k === Ot ? S : (S += k, m.next(), w(S))
        };
        return w("")
    }

    function v(m) {
        C(m);
        const w = E(m, "|");
        return C(m), w
    }

    function R(m, w) {
        let S = null;
        switch (m.currentChar()) {
            case "{":
                return w.braceNest >= 1 && f(pe.NOT_ALLOW_NEST_PLACEHOLDER, o(), 0), m.next(), S = d(w, 2, "{"), C(m), w.braceNest++, S;
            case "}":
                return w.braceNest > 0 && w.currentType === 2 && f(pe.EMPTY_PLACEHOLDER, o(), 0), m.next(), S = d(w, 3, "}"), w.braceNest--, w.braceNest > 0 && C(m), w.inLinked && w.braceNest === 0 && (w.inLinked = !1), S;
            case "@":
                return w.braceNest > 0 && f(pe.UNTERMINATED_CLOSING_BRACE, o(), 0), S = O(m, w) || p(w), w.braceNest = 0, S;
            default: {
                let M = !0,
                    V = !0,
                    L = !0;
                if (N(m)) return w.braceNest > 0 && f(pe.UNTERMINATED_CLOSING_BRACE, o(), 0), S = d(w, 1, v(m)), w.braceNest = 0, w.inLinked = !1, S;
                if (w.braceNest > 0 && (w.currentType === 4 || w.currentType === 5 || w.currentType === 6)) return f(pe.UNTERMINATED_CLOSING_BRACE, o(), 0), w.braceNest = 0, U(m, w);
                if (M = h(m, w)) return S = d(w, 4, Lt(m)), C(m), S;
                if (V = g(m, w)) return S = d(w, 5, St(m)), C(m), S;
                if (L = T(m, w)) return S = d(w, 6, We(m)), C(m), S;
                if (!M && !V && !L) return S = d(w, 12, z(m)), f(pe.INVALID_TOKEN_IN_PLACEHOLDER, o(), 0, S.value), C(m), S;
                break
            }
        }
        return S
    }

    function O(m, w) {
        const {
            currentType: S
        } = w;
        let k = null;
        const M = m.currentChar();
        switch ((S === 7 || S === 8 || S === 11 || S === 9) && (M === Ke || M === Ot) && f(pe.INVALID_LINKED_FORMAT, o(), 0), M) {
            case "@":
                return m.next(), k = d(w, 7, "@"), w.inLinked = !0, k;
            case ".":
                return C(m), m.next(), d(w, 8, ".");
            case ":":
                return C(m), m.next(), d(w, 9, ":");
            default:
                return N(m) ? (k = d(w, 1, v(m)), w.braceNest = 0, w.inLinked = !1, k) : A(m, w) || H(m, w) ? (C(m), O(m, w)) : P(m, w) ? (C(m), d(w, 11, re(m))) : F(m, w) ? (C(m), M === "{" ? R(m, w) || k : d(w, 10, _e(m))) : (S === 7 && f(pe.INVALID_LINKED_FORMAT, o(), 0), w.braceNest = 0, w.inLinked = !1, U(m, w))
        }
    }

    function U(m, w) {
        let S = {
            type: 13
        };
        if (w.braceNest > 0) return R(m, w) || p(w);
        if (w.inLinked) return O(m, w) || p(w);
        switch (m.currentChar()) {
            case "{":
                return R(m, w) || p(w);
            case "}":
                return f(pe.UNBALANCED_CLOSING_BRACE, o(), 0), m.next(), d(w, 3, "}");
            case "@":
                return O(m, w) || p(w);
            default: {
                if (N(m)) return S = d(w, 1, v(m)), w.braceNest = 0, w.inLinked = !1, S;
                if (j(m)) return d(w, 0, He(m));
                break
            }
        }
        return S
    }

    function D() {
        const {
            currentType: m,
            offset: w,
            startLoc: S,
            endLoc: k
        } = l;
        return l.lastType = m, l.lastOffset = w, l.lastStartLoc = S, l.lastEndLoc = k, l.offset = s(), l.startLoc = o(), r.currentChar() === jt ? d(l, 13) : U(r, l)
    }
    return {
        nextToken: D,
        currentOffset: s,
        currentPosition: o,
        context: u
    }
}
const Eb = "parser",
    wb = /(?:\\\\|\\'|\\u([0-9a-fA-F]{4})|\\U([0-9a-fA-F]{6}))/g;

function Cb(e, t, n) {
    switch (e) {
        case "\\\\":
            return "\\";
        case "\\'":
            return "'";
        default: {
            const r = parseInt(t || n, 16);
            return r <= 55295 || r >= 57344 ? String.fromCodePoint(r) : "�"
        }
    }
}

function Rb(e = {}) {
    const t = e.location !== !1,
        {
            onError: n
        } = e;

    function r(y, b, h, g, ...T) {
        const A = y.currentPosition();
        if (A.offset += g, A.column += g, n) {
            const P = t ? Ei(h, A) : null,
                H = co(b, P, {
                    domain: Eb,
                    args: T
                });
            n(H)
        }
    }

    function s(y, b, h) {
        const g = {
            type: y
        };
        return t && (g.start = b, g.end = b, g.loc = {
            start: h,
            end: h
        }), g
    }

    function o(y, b, h, g) {
        t && (y.end = b, y.loc && (y.loc.end = h))
    }

    function i(y, b) {
        const h = y.context(),
            g = s(3, h.offset, h.startLoc);
        return g.value = b, o(g, y.currentOffset(), y.currentPosition()), g
    }

    function a(y, b) {
        const h = y.context(),
            {
                lastOffset: g,
                lastStartLoc: T
            } = h,
            A = s(5, g, T);
        return A.index = parseInt(b, 10), y.nextToken(), o(A, y.currentOffset(), y.currentPosition()), A
    }

    function l(y, b) {
        const h = y.context(),
            {
                lastOffset: g,
                lastStartLoc: T
            } = h,
            A = s(4, g, T);
        return A.key = b, y.nextToken(), o(A, y.currentOffset(), y.currentPosition()), A
    }

    function u(y, b) {
        const h = y.context(),
            {
                lastOffset: g,
                lastStartLoc: T
            } = h,
            A = s(9, g, T);
        return A.value = b.replace(wb, Cb), y.nextToken(), o(A, y.currentOffset(), y.currentPosition()), A
    }

    function c(y) {
        const b = y.nextToken(),
            h = y.context(),
            {
                lastOffset: g,
                lastStartLoc: T
            } = h,
            A = s(8, g, T);
        return b.type !== 11 ? (r(y, pe.UNEXPECTED_EMPTY_LINKED_MODIFIER, h.lastStartLoc, 0), A.value = "", o(A, g, T), {
            nextConsumeToken: b,
            node: A
        }) : (b.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, h.lastStartLoc, 0, It(b)), A.value = b.value || "", o(A, y.currentOffset(), y.currentPosition()), {
            node: A
        })
    }

    function f(y, b) {
        const h = y.context(),
            g = s(7, h.offset, h.startLoc);
        return g.value = b, o(g, y.currentOffset(), y.currentPosition()), g
    }

    function d(y) {
        const b = y.context(),
            h = s(6, b.offset, b.startLoc);
        let g = y.nextToken();
        if (g.type === 8) {
            const T = c(y);
            h.modifier = T.node, g = T.nextConsumeToken || y.nextToken()
        }
        switch (g.type !== 9 && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(g)), g = y.nextToken(), g.type === 2 && (g = y.nextToken()), g.type) {
            case 10:
                g.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(g)), h.key = f(y, g.value || "");
                break;
            case 4:
                g.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(g)), h.key = l(y, g.value || "");
                break;
            case 5:
                g.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(g)), h.key = a(y, g.value || "");
                break;
            case 6:
                g.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(g)), h.key = u(y, g.value || "");
                break;
            default: {
                r(y, pe.UNEXPECTED_EMPTY_LINKED_KEY, b.lastStartLoc, 0);
                const T = y.context(),
                    A = s(7, T.offset, T.startLoc);
                return A.value = "", o(A, T.offset, T.startLoc), h.key = A, o(h, T.offset, T.startLoc), {
                    nextConsumeToken: g,
                    node: h
                }
            }
        }
        return o(h, y.currentOffset(), y.currentPosition()), {
            node: h
        }
    }

    function p(y) {
        const b = y.context(),
            h = b.currentType === 1 ? y.currentOffset() : b.offset,
            g = b.currentType === 1 ? b.endLoc : b.startLoc,
            T = s(2, h, g);
        T.items = [];
        let A = null;
        do {
            const F = A || y.nextToken();
            switch (A = null, F.type) {
                case 0:
                    F.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(F)), T.items.push(i(y, F.value || ""));
                    break;
                case 5:
                    F.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(F)), T.items.push(a(y, F.value || ""));
                    break;
                case 4:
                    F.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(F)), T.items.push(l(y, F.value || ""));
                    break;
                case 6:
                    F.value == null && r(y, pe.UNEXPECTED_LEXICAL_ANALYSIS, b.lastStartLoc, 0, It(F)), T.items.push(u(y, F.value || ""));
                    break;
                case 7: {
                    const N = d(y);
                    T.items.push(N.node), A = N.nextConsumeToken || null;
                    break
                }
            }
        } while (b.currentType !== 13 && b.currentType !== 1);
        const P = b.currentType === 1 ? b.lastOffset : y.currentOffset(),
            H = b.currentType === 1 ? b.lastEndLoc : y.currentPosition();
        return o(T, P, H), T
    }

    function E(y, b, h, g) {
        const T = y.context();
        let A = g.items.length === 0;
        const P = s(1, b, h);
        P.cases = [], P.cases.push(g);
        do {
            const H = p(y);
            A || (A = H.items.length === 0), P.cases.push(H)
        } while (T.currentType !== 13);
        return A && r(y, pe.MUST_HAVE_MESSAGES_IN_PLURAL, h, 0), o(P, y.currentOffset(), y.currentPosition()), P
    }

    function _(y) {
        const b = y.context(),
            {
                offset: h,
                startLoc: g
            } = b,
            T = p(y);
        return b.currentType === 13 ? T : E(y, h, g, T)
    }

    function C(y) {
        const b = bb(y, Oe({}, e)),
            h = b.context(),
            g = s(0, h.offset, h.startLoc);
        return t && g.loc && (g.loc.source = y), g.body = _(b), e.onCacheKey && (g.cacheKey = e.onCacheKey(y)), h.currentType !== 13 && r(b, pe.UNEXPECTED_LEXICAL_ANALYSIS, h.lastStartLoc, 0, y[h.offset] || ""), o(g, b.currentOffset(), b.currentPosition()), g
    }
    return {
        parse: C
    }
}

function It(e) {
    if (e.type === 13) return "EOF";
    const t = (e.value || "").replace(/\r?\n/gu, "\\n");
    return t.length > 10 ? t.slice(0, 9) + "…" : t
}

function Tb(e, t = {}) {
    const n = {
        ast: e,
        helpers: new Set
    };
    return {
        context: () => n,
        helper: o => (n.helpers.add(o), o)
    }
}

function Xl(e, t) {
    for (let n = 0; n < e.length; n++) ua(e[n], t)
}

function ua(e, t) {
    switch (e.type) {
        case 1:
            Xl(e.cases, t), t.helper("plural");
            break;
        case 2:
            Xl(e.items, t);
            break;
        case 6: {
            ua(e.key, t), t.helper("linked"), t.helper("type");
            break
        }
        case 5:
            t.helper("interpolate"), t.helper("list");
            break;
        case 4:
            t.helper("interpolate"), t.helper("named");
            break
    }
}

function Lb(e, t = {}) {
    const n = Tb(e);
    n.helper("normalize"), e.body && ua(e.body, n);
    const r = n.context();
    e.helpers = Array.from(r.helpers)
}

function Sb(e) {
    const t = e.body;
    return t.type === 2 ? zl(t) : t.cases.forEach(n => zl(n)), e
}

function zl(e) {
    if (e.items.length === 1) {
        const t = e.items[0];
        (t.type === 3 || t.type === 9) && (e.static = t.value, delete t.value)
    } else {
        const t = [];
        for (let n = 0; n < e.items.length; n++) {
            const r = e.items[n];
            if (!(r.type === 3 || r.type === 9) || r.value == null) break;
            t.push(r.value)
        }
        if (t.length === e.items.length) {
            e.static = aa(t);
            for (let n = 0; n < e.items.length; n++) {
                const r = e.items[n];
                (r.type === 3 || r.type === 9) && delete r.value
            }
        }
    }
}

function $n(e) {
    switch (e.t = e.type, e.type) {
        case 0: {
            const t = e;
            $n(t.body), t.b = t.body, delete t.body;
            break
        }
        case 1: {
            const t = e,
                n = t.cases;
            for (let r = 0; r < n.length; r++) $n(n[r]);
            t.c = n, delete t.cases;
            break
        }
        case 2: {
            const t = e,
                n = t.items;
            for (let r = 0; r < n.length; r++) $n(n[r]);
            t.i = n, delete t.items, t.static && (t.s = t.static, delete t.static);
            break
        }
        case 3:
        case 9:
        case 8:
        case 7: {
            const t = e;
            t.value && (t.v = t.value, delete t.value);
            break
        }
        case 6: {
            const t = e;
            $n(t.key), t.k = t.key, delete t.key, t.modifier && ($n(t.modifier), t.m = t.modifier, delete t.modifier);
            break
        }
        case 5: {
            const t = e;
            t.i = t.index, delete t.index;
            break
        }
        case 4: {
            const t = e;
            t.k = t.key, delete t.key;
            break
        }
    }
    delete e.type
}

function Ab(e, t) {
    const {
        filename: n,
        breakLineCode: r,
        needIndent: s
    } = t, o = t.location !== !1, i = {
        filename: n,
        code: "",
        column: 1,
        line: 1,
        offset: 0,
        map: void 0,
        breakLineCode: r,
        needIndent: s,
        indentLevel: 0
    };
    o && e.loc && (i.source = e.loc.source);
    const a = () => i;

    function l(_, C) {
        i.code += _
    }

    function u(_, C = !0) {
        const y = C ? r : "";
        l(s ? y + "  ".repeat(_) : y)
    }

    function c(_ = !0) {
        const C = ++i.indentLevel;
        _ && u(C)
    }

    function f(_ = !0) {
        const C = --i.indentLevel;
        _ && u(C)
    }

    function d() {
        u(i.indentLevel)
    }
    return {
        context: a,
        push: l,
        indent: c,
        deindent: f,
        newline: d,
        helper: _ => `_${_}`,
        needIndent: () => i.needIndent
    }
}

function Pb(e, t) {
    const {
        helper: n
    } = e;
    e.push(`${n("linked")}(`), or(e, t.key), t.modifier ? (e.push(", "), or(e, t.modifier), e.push(", _type")) : e.push(", undefined, _type"), e.push(")")
}

function Ob(e, t) {
    const {
        helper: n,
        needIndent: r
    } = e;
    e.push(`${n("normalize")}([`), e.indent(r());
    const s = t.items.length;
    for (let o = 0; o < s && (or(e, t.items[o]), o !== s - 1); o++) e.push(", ");
    e.deindent(r()), e.push("])")
}

function Ib(e, t) {
    const {
        helper: n,
        needIndent: r
    } = e;
    if (t.cases.length > 1) {
        e.push(`${n("plural")}([`), e.indent(r());
        const s = t.cases.length;
        for (let o = 0; o < s && (or(e, t.cases[o]), o !== s - 1); o++) e.push(", ");
        e.deindent(r()), e.push("])")
    }
}

function kb(e, t) {
    t.body ? or(e, t.body) : e.push("null")
}

function or(e, t) {
    const {
        helper: n
    } = e;
    switch (t.type) {
        case 0:
            kb(e, t);
            break;
        case 1:
            Ib(e, t);
            break;
        case 2:
            Ob(e, t);
            break;
        case 6:
            Pb(e, t);
            break;
        case 8:
            e.push(JSON.stringify(t.value), t);
            break;
        case 7:
            e.push(JSON.stringify(t.value), t);
            break;
        case 5:
            e.push(`${n("interpolate")}(${n("list")}(${t.index}))`, t);
            break;
        case 4:
            e.push(`${n("interpolate")}(${n("named")}(${JSON.stringify(t.key)}))`, t);
            break;
        case 9:
            e.push(JSON.stringify(t.value), t);
            break;
        case 3:
            e.push(JSON.stringify(t.value), t);
            break
    }
}
const Nb = (e, t = {}) => {
    const n = G(t.mode) ? t.mode : "normal",
        r = G(t.filename) ? t.filename : "message.intl";
    t.sourceMap;
    const s = t.breakLineCode != null ? t.breakLineCode : n === "arrow" ? ";" : `
`,
        o = t.needIndent ? t.needIndent : n !== "arrow",
        i = e.helpers || [],
        a = Ab(e, {
            filename: r,
            breakLineCode: s,
            needIndent: o
        });
    a.push(n === "normal" ? "function __msg__ (ctx) {" : "(ctx) => {"), a.indent(o), i.length > 0 && (a.push(`const { ${aa(i.map(c=>`${c}: _${c}`),", ")} } = ctx`), a.newline()), a.push("return "), or(a, e), a.deindent(o), a.push("}"), delete e.helpers;
    const {
        code: l,
        map: u
    } = a.context();
    return {
        ast: e,
        code: l,
        map: u ? u.toJSON() : void 0
    }
};

function xb(e, t = {}) {
    const n = Oe({}, t),
        r = !!n.jit,
        s = !!n.minify,
        o = n.optimize == null ? !0 : n.optimize,
        a = Rb(n).parse(e);
    return r ? (o && Sb(a), s && $n(a), {
        ast: a,
        code: ""
    }) : (Lb(a, n), Nb(a, n))
}

function Dt(e) {
    return fe(e) && fa(e) === 0 && (yt(e, "b") || yt(e, "body"))
}
const ed = ["b", "body"];

function Mb(e) {
    return yn(e, ed)
}
const td = ["c", "cases"];

function Db(e) {
    return yn(e, td, [])
}
const nd = ["s", "static"];

function Fb(e) {
    return yn(e, nd)
}
const rd = ["i", "items"];

function $b(e) {
    return yn(e, rd, [])
}
const sd = ["t", "type"];

function fa(e) {
    return yn(e, sd)
}
const od = ["v", "value"];

function cs(e, t) {
    const n = yn(e, od);
    if (n != null) return n;
    throw xr(t)
}
const id = ["m", "modifier"];

function Hb(e) {
    return yn(e, id)
}
const ad = ["k", "key"];

function Ub(e) {
    const t = yn(e, ad);
    if (t) return t;
    throw xr(6)
}

function yn(e, t, n) {
    for (let r = 0; r < t.length; r++) {
        const s = t[r];
        if (yt(e, s) && e[s] != null) return e[s]
    }
    return n
}
const ld = [...ed, ...td, ...nd, ...rd, ...ad, ...id, ...od, ...sd];

function xr(e) {
    return new Error(`unhandled node type: ${e}`)
}

function Do(e) {
    return n => jb(n, e)
}

function jb(e, t) {
    const n = Mb(t);
    if (n == null) throw xr(0);
    if (fa(n) === 1) {
        const o = Db(n);
        return e.plural(o.reduce((i, a) => [...i, Jl(e, a)], []))
    } else return Jl(e, n)
}

function Jl(e, t) {
    const n = Fb(t);
    if (n != null) return e.type === "text" ? n : e.normalize([n]);
    {
        const r = $b(t).reduce((s, o) => [...s, wi(e, o)], []);
        return e.normalize(r)
    }
}

function wi(e, t) {
    const n = fa(t);
    switch (n) {
        case 3:
            return cs(t, n);
        case 9:
            return cs(t, n);
        case 4: {
            const r = t;
            if (yt(r, "k") && r.k) return e.interpolate(e.named(r.k));
            if (yt(r, "key") && r.key) return e.interpolate(e.named(r.key));
            throw xr(n)
        }
        case 5: {
            const r = t;
            if (yt(r, "i") && Me(r.i)) return e.interpolate(e.list(r.i));
            if (yt(r, "index") && Me(r.index)) return e.interpolate(e.list(r.index));
            throw xr(n)
        }
        case 6: {
            const r = t,
                s = Hb(r),
                o = Ub(r);
            return e.linked(wi(e, o), s ? wi(e, s) : void 0, e.type)
        }
        case 7:
            return cs(t, n);
        case 8:
            return cs(t, n);
        default:
            throw new Error(`unhandled node on format message part: ${n}`)
    }
}
const Vb = e => e;
let us = me();

function Bb(e, t = {}) {
    let n = !1;
    const r = t.onError || pb;
    return t.onError = s => {
        n = !0, r(s)
    }, {
        ...xb(e, t),
        detectError: n
    }
}

function Wb(e, t) {
    if (G(e)) {
        Le(t.warnHtmlMessage) && t.warnHtmlMessage;
        const r = (t.onCacheKey || Vb)(e),
            s = us[r];
        if (s) return s;
        const {
            ast: o,
            detectError: i
        } = Bb(e, {
            ...t,
            location: !1,
            jit: !0
        }), a = Do(o);
        return i ? a : us[r] = a
    } else {
        const n = e.cacheKey;
        if (n) {
            const r = us[n];
            return r || (us[n] = Do(e))
        } else return Do(e)
    }
}
const qt = {
        INVALID_ARGUMENT: db,
        INVALID_DATE_ARGUMENT: 18,
        INVALID_ISO_DATE_ARGUMENT: 19,
        NOT_SUPPORT_LOCALE_PROMISE_VALUE: 21,
        NOT_SUPPORT_LOCALE_ASYNC_FUNCTION: 22,
        NOT_SUPPORT_LOCALE_TYPE: 23
    },
    Kb = 24;

function Yt(e) {
    return co(e, null, void 0)
}

function da(e, t) {
    return t.locale != null ? Ql(t.locale) : Ql(e.locale)
}
let Fo;

function Ql(e) {
    if (G(e)) return e;
    if (we(e)) {
        if (e.resolvedOnce && Fo != null) return Fo;
        if (e.constructor.name === "Function") {
            const t = e();
            if (Xy(t)) throw Yt(qt.NOT_SUPPORT_LOCALE_PROMISE_VALUE);
            return Fo = t
        } else throw Yt(qt.NOT_SUPPORT_LOCALE_ASYNC_FUNCTION)
    } else throw Yt(qt.NOT_SUPPORT_LOCALE_TYPE)
}

function Gb(e, t, n) {
    return [...new Set([n, ...Pe(t) ? t : fe(t) ? Object.keys(t) : G(t) ? [t] : [n]])]
}

function cd(e, t, n) {
    const r = G(n) ? n : Ms,
        s = e;
    s.__localeChainCache || (s.__localeChainCache = new Map);
    let o = s.__localeChainCache.get(r);
    if (!o) {
        o = [];
        let i = [n];
        for (; Pe(i);) i = Zl(o, i, t);
        const a = Pe(t) || !le(t) ? t : t.default ? t.default : null;
        i = G(a) ? [a] : a, Pe(i) && Zl(o, i, !1), s.__localeChainCache.set(r, o)
    }
    return o
}

function Zl(e, t, n) {
    let r = !0;
    for (let s = 0; s < t.length && Le(r); s++) {
        const o = t[s];
        G(o) && (r = qb(e, t[s], n))
    }
    return r
}

function qb(e, t, n) {
    let r;
    const s = t.split("-");
    do {
        const o = s.join("-");
        r = Yb(e, o, n), s.splice(-1, 1)
    } while (s.length && r === !0);
    return r
}

function Yb(e, t, n) {
    let r = !1;
    if (!e.includes(t) && (r = !0, t)) {
        r = t[t.length - 1] !== "!";
        const s = t.replace(/!/g, "");
        e.push(s), (Pe(n) || le(n)) && n[s] && (r = n[s])
    }
    return r
}
const vn = [];
vn[0] = {
    w: [0],
    i: [3, 0],
    "[": [4],
    o: [7]
};
vn[1] = {
    w: [1],
    ".": [2],
    "[": [4],
    o: [7]
};
vn[2] = {
    w: [2],
    i: [3, 0],
    0: [3, 0]
};
vn[3] = {
    i: [3, 0],
    0: [3, 0],
    w: [1, 1],
    ".": [2, 1],
    "[": [4, 1],
    o: [7, 1]
};
vn[4] = {
    "'": [5, 0],
    '"': [6, 0],
    "[": [4, 2],
    "]": [1, 3],
    o: 8,
    l: [4, 0]
};
vn[5] = {
    "'": [4, 0],
    o: 8,
    l: [5, 0]
};
vn[6] = {
    '"': [4, 0],
    o: 8,
    l: [6, 0]
};
const Xb = /^\s?(?:true|false|-?[\d.]+|'[^']*'|"[^"]*")\s?$/;

function zb(e) {
    return Xb.test(e)
}

function Jb(e) {
    const t = e.charCodeAt(0),
        n = e.charCodeAt(e.length - 1);
    return t === n && (t === 34 || t === 39) ? e.slice(1, -1) : e
}

function Qb(e) {
    if (e == null) return "o";
    switch (e.charCodeAt(0)) {
        case 91:
        case 93:
        case 46:
        case 34:
        case 39:
            return e;
        case 95:
        case 36:
        case 45:
            return "i";
        case 9:
        case 10:
        case 13:
        case 160:
        case 65279:
        case 8232:
        case 8233:
            return "w"
    }
    return "i"
}

function Zb(e) {
    const t = e.trim();
    return e.charAt(0) === "0" && isNaN(parseInt(e)) ? !1 : zb(t) ? Jb(t) : "*" + t
}

function eE(e) {
    const t = [];
    let n = -1,
        r = 0,
        s = 0,
        o, i, a, l, u, c, f;
    const d = [];
    d[0] = () => {
        i === void 0 ? i = a : i += a
    }, d[1] = () => {
        i !== void 0 && (t.push(i), i = void 0)
    }, d[2] = () => {
        d[0](), s++
    }, d[3] = () => {
        if (s > 0) s--, r = 4, d[0]();
        else {
            if (s = 0, i === void 0 || (i = Zb(i), i === !1)) return !1;
            d[1]()
        }
    };

    function p() {
        const E = e[n + 1];
        if (r === 5 && E === "'" || r === 6 && E === '"') return n++, a = "\\" + E, d[0](), !0
    }
    for (; r !== null;)
        if (n++, o = e[n], !(o === "\\" && p())) {
            if (l = Qb(o), f = vn[r], u = f[l] || f.l || 8, u === 8 || (r = u[0], u[1] !== void 0 && (c = d[u[1]], c && (a = o, c() === !1)))) return;
            if (r === 7) return t
        }
}
const ec = new Map;

function tE(e, t) {
    return fe(e) ? e[t] : null
}

function nE(e, t) {
    if (!fe(e)) return null;
    let n = ec.get(t);
    if (n || (n = eE(t), n && ec.set(t, n)), !n) return null;
    const r = n.length;
    let s = e,
        o = 0;
    for (; o < r;) {
        const i = n[o];
        if (ld.includes(i) && Dt(s)) return null;
        const a = s[i];
        if (a === void 0 || we(s)) return null;
        s = a, o++
    }
    return s
}
const rE = "11.2.8",
    uo = -1,
    Ms = "en-US",
    tc = "",
    nc = e => `${e.charAt(0).toLocaleUpperCase()}${e.substr(1)}`;

function sE() {
    return {
        upper: (e, t) => t === "text" && G(e) ? e.toUpperCase() : t === "vnode" && fe(e) && "__v_isVNode" in e ? e.children.toUpperCase() : e,
        lower: (e, t) => t === "text" && G(e) ? e.toLowerCase() : t === "vnode" && fe(e) && "__v_isVNode" in e ? e.children.toLowerCase() : e,
        capitalize: (e, t) => t === "text" && G(e) ? nc(e) : t === "vnode" && fe(e) && "__v_isVNode" in e ? nc(e.children) : e
    }
}
let ud;

function oE(e) {
    ud = e
}
let fd;

function iE(e) {
    fd = e
}
let dd;

function aE(e) {
    dd = e
}
let pd = null;
const rc = e => {
        pd = e
    },
    lE = () => pd;
let sc = 0;

function cE(e = {}) {
    const t = we(e.onWarn) ? e.onWarn : Vy,
        n = G(e.version) ? e.version : rE,
        r = G(e.locale) || we(e.locale) ? e.locale : Ms,
        s = we(r) ? Ms : r,
        o = Pe(e.fallbackLocale) || le(e.fallbackLocale) || G(e.fallbackLocale) || e.fallbackLocale === !1 ? e.fallbackLocale : s,
        i = le(e.messages) ? e.messages : $o(s),
        a = le(e.datetimeFormats) ? e.datetimeFormats : $o(s),
        l = le(e.numberFormats) ? e.numberFormats : $o(s),
        u = Oe(me(), e.modifiers, sE()),
        c = e.pluralRules || me(),
        f = we(e.missing) ? e.missing : null,
        d = Le(e.missingWarn) || ks(e.missingWarn) ? e.missingWarn : !0,
        p = Le(e.fallbackWarn) || ks(e.fallbackWarn) ? e.fallbackWarn : !0,
        E = !!e.fallbackFormat,
        _ = !!e.unresolving,
        C = we(e.postTranslation) ? e.postTranslation : null,
        y = le(e.processor) ? e.processor : null,
        b = Le(e.warnHtmlMessage) ? e.warnHtmlMessage : !0,
        h = !!e.escapeParameter,
        g = we(e.messageCompiler) ? e.messageCompiler : ud,
        T = we(e.messageResolver) ? e.messageResolver : fd || tE,
        A = we(e.localeFallbacker) ? e.localeFallbacker : dd || Gb,
        P = fe(e.fallbackContext) ? e.fallbackContext : void 0,
        H = e,
        F = fe(H.__datetimeFormatters) ? H.__datetimeFormatters : new Map,
        N = fe(H.__numberFormatters) ? H.__numberFormatters : new Map,
        j = fe(H.__meta) ? H.__meta : {};
    sc++;
    const x = {
        version: n,
        cid: sc,
        locale: r,
        fallbackLocale: o,
        messages: i,
        modifiers: u,
        pluralRules: c,
        missing: f,
        missingWarn: d,
        fallbackWarn: p,
        fallbackFormat: E,
        unresolving: _,
        postTranslation: C,
        processor: y,
        warnHtmlMessage: b,
        escapeParameter: h,
        messageCompiler: g,
        messageResolver: T,
        localeFallbacker: A,
        fallbackContext: P,
        onWarn: t,
        __meta: j
    };
    return x.datetimeFormats = a, x.numberFormats = l, x.__datetimeFormatters = F, x.__numberFormatters = N, x
}
const $o = e => ({
    [e]: me()
});

function pa(e, t, n, r, s) {
    const {
        missing: o,
        onWarn: i
    } = e;
    if (o !== null) {
        const a = o(e, n, t, s);
        return G(a) ? a : t
    } else return t
}

function mr(e, t, n) {
    const r = e;
    r.__localeChainCache = new Map, e.localeFallbacker(e, n, t)
}

function uE(e, t) {
    return e === t ? !1 : e.split("-")[0] === t.split("-")[0]
}

function fE(e, t) {
    const n = t.indexOf(e);
    if (n === -1) return !1;
    for (let r = n + 1; r < t.length; r++)
        if (uE(e, t[r])) return !0;
    return !1
}

function oc(e, ...t) {
    const {
        datetimeFormats: n,
        unresolving: r,
        fallbackLocale: s,
        onWarn: o,
        localeFallbacker: i
    } = e, {
        __datetimeFormatters: a
    } = e, [l, u, c, f] = Ci(...t), d = Le(c.missingWarn) ? c.missingWarn : e.missingWarn;
    Le(c.fallbackWarn) ? c.fallbackWarn : e.fallbackWarn;
    const p = !!c.part,
        E = da(e, c),
        _ = i(e, s, E);
    if (!G(l) || l === "") return new Intl.DateTimeFormat(E, f).format(u);
    let C = {},
        y, b = null;
    const h = "datetime format";
    for (let A = 0; A < _.length && (y = _[A], C = n[y] || {}, b = C[l], !le(b)); A++) pa(e, l, y, d, h);
    if (!le(b) || !G(y)) return r ? uo : l;
    let g = `${y}__${l}`;
    so(f) || (g = `${g}__${JSON.stringify(f)}`);
    let T = a.get(g);
    return T || (T = new Intl.DateTimeFormat(y, Oe({}, b, f)), a.set(g, T)), p ? T.formatToParts(u) : T.format(u)
}
const hd = ["localeMatcher", "weekday", "era", "year", "month", "day", "hour", "minute", "second", "timeZoneName", "formatMatcher", "hour12", "timeZone", "dateStyle", "timeStyle", "calendar", "dayPeriod", "numberingSystem", "hourCycle", "fractionalSecondDigits"];

function Ci(...e) {
    const [t, n, r, s] = e, o = me();
    let i = me(),
        a;
    if (G(t)) {
        const l = t.match(/(\d{4}-\d{2}-\d{2})(T|\s)?(.*)/);
        if (!l) throw Yt(qt.INVALID_ISO_DATE_ARGUMENT);
        const u = l[3] ? l[3].trim().startsWith("T") ? `${l[1].trim()}${l[3].trim()}` : `${l[1].trim()}T${l[3].trim()}` : l[1].trim();
        a = new Date(u);
        try {
            a.toISOString()
        } catch {
            throw Yt(qt.INVALID_ISO_DATE_ARGUMENT)
        }
    } else if (Ky(t)) {
        if (isNaN(t.getTime())) throw Yt(qt.INVALID_DATE_ARGUMENT);
        a = t
    } else if (Me(t)) a = t;
    else throw Yt(qt.INVALID_ARGUMENT);
    return G(n) ? o.key = n : le(n) && Object.keys(n).forEach(l => {
        hd.includes(l) ? i[l] = n[l] : o[l] = n[l]
    }), G(r) ? o.locale = r : le(r) && (i = r), le(s) && (i = s), [o.key || "", a, o, i]
}

function ic(e, t, n) {
    const r = e;
    for (const s in n) {
        const o = `${t}__${s}`;
        r.__datetimeFormatters.has(o) && r.__datetimeFormatters.delete(o)
    }
}

function ac(e, ...t) {
    const {
        numberFormats: n,
        unresolving: r,
        fallbackLocale: s,
        onWarn: o,
        localeFallbacker: i
    } = e, {
        __numberFormatters: a
    } = e, [l, u, c, f] = Ri(...t), d = Le(c.missingWarn) ? c.missingWarn : e.missingWarn;
    Le(c.fallbackWarn) ? c.fallbackWarn : e.fallbackWarn;
    const p = !!c.part,
        E = da(e, c),
        _ = i(e, s, E);
    if (!G(l) || l === "") return new Intl.NumberFormat(E, f).format(u);
    let C = {},
        y, b = null;
    const h = "number format";
    for (let A = 0; A < _.length && (y = _[A], C = n[y] || {}, b = C[l], !le(b)); A++) pa(e, l, y, d, h);
    if (!le(b) || !G(y)) return r ? uo : l;
    let g = `${y}__${l}`;
    so(f) || (g = `${g}__${JSON.stringify(f)}`);
    let T = a.get(g);
    return T || (T = new Intl.NumberFormat(y, Oe({}, b, f)), a.set(g, T)), p ? T.formatToParts(u) : T.format(u)
}
const md = ["localeMatcher", "style", "currency", "currencyDisplay", "currencySign", "useGrouping", "minimumIntegerDigits", "minimumFractionDigits", "maximumFractionDigits", "minimumSignificantDigits", "maximumSignificantDigits", "compactDisplay", "notation", "signDisplay", "unit", "unitDisplay", "roundingMode", "roundingPriority", "roundingIncrement", "trailingZeroDisplay"];

function Ri(...e) {
    const [t, n, r, s] = e, o = me();
    let i = me();
    if (!Me(t)) throw Yt(qt.INVALID_ARGUMENT);
    const a = t;
    return G(n) ? o.key = n : le(n) && Object.keys(n).forEach(l => {
        md.includes(l) ? i[l] = n[l] : o[l] = n[l]
    }), G(r) ? o.locale = r : le(r) && (i = r), le(s) && (i = s), [o.key || "", a, o, i]
}

function lc(e, t, n) {
    const r = e;
    for (const s in n) {
        const o = `${t}__${s}`;
        r.__numberFormatters.has(o) && r.__numberFormatters.delete(o)
    }
}
const dE = e => e,
    pE = e => "",
    hE = "text",
    mE = e => e.length === 0 ? "" : aa(e),
    gE = zy;

function cc(e, t) {
    return e = Math.abs(e), t === 2 ? e ? e > 1 ? 1 : 0 : 1 : e ? Math.min(e, 2) : 0
}

function _E(e) {
    const t = Me(e.pluralIndex) ? e.pluralIndex : -1;
    return e.named && (Me(e.named.count) || Me(e.named.n)) ? Me(e.named.count) ? e.named.count : Me(e.named.n) ? e.named.n : t : t
}

function yE(e, t) {
    t.count || (t.count = e), t.n || (t.n = e)
}

function vE(e = {}) {
    const t = e.locale,
        n = _E(e),
        r = fe(e.pluralRules) && G(t) && we(e.pluralRules[t]) ? e.pluralRules[t] : cc,
        s = fe(e.pluralRules) && G(t) && we(e.pluralRules[t]) ? cc : void 0,
        o = y => y[r(n, y.length, s)],
        i = e.list || [],
        a = y => i[y],
        l = e.named || me();
    Me(e.pluralIndex) && yE(n, l);
    const u = y => l[y];

    function c(y, b) {
        const h = we(e.messages) ? e.messages(y, !!b) : fe(e.messages) ? e.messages[y] : !1;
        return h || (e.parent ? e.parent.message(y) : pE)
    }
    const f = y => e.modifiers ? e.modifiers[y] : dE,
        d = le(e.processor) && we(e.processor.normalize) ? e.processor.normalize : mE,
        p = le(e.processor) && we(e.processor.interpolate) ? e.processor.interpolate : gE,
        E = le(e.processor) && G(e.processor.type) ? e.processor.type : hE,
        C = {
            list: a,
            named: u,
            plural: o,
            linked: (y, ...b) => {
                const [h, g] = b;
                let T = "text",
                    A = "";
                b.length === 1 ? fe(h) ? (A = h.modifier || A, T = h.type || T) : G(h) && (A = h || A) : b.length === 2 && (G(h) && (A = h || A), G(g) && (T = g || T));
                const P = c(y, !0)(C),
                    H = T === "vnode" && Pe(P) && A ? P[0] : P;
                return A ? f(A)(H, T) : H
            },
            message: c,
            type: E,
            interpolate: p,
            normalize: d,
            values: Oe(me(), i, l)
        };
    return C
}
const uc = () => "",
    zt = e => we(e);

function fc(e, ...t) {
    const {
        fallbackFormat: n,
        postTranslation: r,
        unresolving: s,
        messageCompiler: o,
        fallbackLocale: i,
        messages: a
    } = e, [l, u] = Ti(...t), c = Le(u.missingWarn) ? u.missingWarn : e.missingWarn, f = Le(u.fallbackWarn) ? u.fallbackWarn : e.fallbackWarn, d = Le(u.escapeParameter) ? u.escapeParameter : e.escapeParameter, p = !!u.resolvedMessage, E = G(u.default) || Le(u.default) ? Le(u.default) ? o ? l : () => l : u.default : n ? o ? l : () => l : null, _ = n || E != null && (G(E) || we(E)), C = da(e, u);
    d && bE(u);
    let [y, b, h] = p ? [l, C, a[C] || me()] : gd(e, l, C, i, f, c), g = y, T = l;
    if (!p && !(G(g) || Dt(g) || zt(g)) && _ && (g = E, T = g), !p && (!(G(g) || Dt(g) || zt(g)) || !G(b))) return s ? uo : l;
    let A = !1;
    const P = () => {
            A = !0
        },
        H = zt(g) ? g : _d(e, l, b, g, T, P);
    if (A) return g;
    const F = CE(e, b, h, u),
        N = vE(F),
        j = EE(e, H, N);
    let x = r ? r(j, l) : j;
    return d && G(x) && (x = qy(x)), x
}

function bE(e) {
    Pe(e.list) ? e.list = e.list.map(t => G(t) ? Ul(t) : t) : fe(e.named) && Object.keys(e.named).forEach(t => {
        G(e.named[t]) && (e.named[t] = Ul(e.named[t]))
    })
}

function gd(e, t, n, r, s, o) {
    const {
        messages: i,
        onWarn: a,
        messageResolver: l,
        localeFallbacker: u
    } = e, c = u(e, r, n);
    let f = me(),
        d, p = null;
    const E = "translate";
    for (let _ = 0; _ < c.length && (d = c[_], f = i[d] || me(), (p = l(f, t)) === null && (p = f[t]), !(G(p) || Dt(p) || zt(p))); _++)
        if (!fE(d, c)) {
            const C = pa(e, t, d, o, E);
            C !== t && (p = C)
        } return [p, d, f]
}

function _d(e, t, n, r, s, o) {
    const {
        messageCompiler: i,
        warnHtmlMessage: a
    } = e;
    if (zt(r)) {
        const u = r;
        return u.locale = u.locale || n, u.key = u.key || t, u
    }
    if (i == null) {
        const u = (() => r);
        return u.locale = n, u.key = t, u
    }
    const l = i(r, wE(e, n, s, r, a, o));
    return l.locale = n, l.key = t, l.source = r, l
}

function EE(e, t, n) {
    return t(n)
}

function Ti(...e) {
    const [t, n, r] = e, s = me();
    if (!G(t) && !Me(t) && !zt(t) && !Dt(t)) throw Yt(qt.INVALID_ARGUMENT);
    const o = Me(t) ? String(t) : (zt(t), t);
    return Me(n) ? s.plural = n : G(n) ? s.default = n : le(n) && !so(n) ? s.named = n : Pe(n) && (s.list = n), Me(r) ? s.plural = r : G(r) ? s.default = r : le(r) && Oe(s, r), [o, s]
}

function wE(e, t, n, r, s, o) {
    return {
        locale: t,
        key: n,
        warnHtmlMessage: s,
        onError: i => {
            throw o && o(i), i
        },
        onCacheKey: i => By(t, n, i)
    }
}

function CE(e, t, n, r) {
    const {
        modifiers: s,
        pluralRules: o,
        messageResolver: i,
        fallbackLocale: a,
        fallbackWarn: l,
        missingWarn: u,
        fallbackContext: c
    } = e, d = {
        locale: t,
        modifiers: s,
        pluralRules: o,
        messages: (p, E) => {
            let _ = i(n, p);
            if (_ == null && (c || E)) {
                const [, , C] = gd(c || e, p, t, a, l, u);
                _ = i(C, p)
            }
            if (G(_) || Dt(_)) {
                let C = !1;
                const b = _d(e, p, t, _, p, () => {
                    C = !0
                });
                return C ? uc : b
            } else return zt(_) ? _ : uc
        }
    };
    return e.processor && (d.processor = e.processor), r.list && (d.list = r.list), r.named && (d.named = r.named), Me(r.plural) && (d.pluralIndex = r.plural), d
}
const RE = "11.2.8",
    ht = {
        UNEXPECTED_RETURN_TYPE: Kb,
        INVALID_ARGUMENT: 25,
        MUST_BE_CALL_SETUP_TOP: 26,
        NOT_INSTALLED: 27,
        REQUIRED_VALUE: 28,
        INVALID_VALUE: 29,
        NOT_INSTALLED_WITH_PROVIDE: 31,
        UNEXPECTED_ERROR: 32
    };

function Tt(e, ...t) {
    return co(e, null, void 0)
}
const Li = _n("__translateVNode"),
    Si = _n("__datetimeParts"),
    Ai = _n("__numberParts"),
    TE = _n("__setPluralRules"),
    LE = _n("__injectWithOption"),
    Pi = _n("__dispose");

function Mr(e) {
    if (!fe(e) || Dt(e)) return e;
    for (const t in e)
        if (yt(e, t))
            if (!t.includes(".")) fe(e[t]) && Mr(e[t]);
            else {
                const n = t.split("."),
                    r = n.length - 1;
                let s = e,
                    o = !1;
                for (let i = 0; i < r; i++) {
                    if (n[i] === "__proto__") throw new Error(`unsafe key: ${n[i]}`);
                    if (n[i] in s || (s[n[i]] = me()), !fe(s[n[i]])) {
                        o = !0;
                        break
                    }
                    s = s[n[i]]
                }
                if (o || (Dt(s) ? ld.includes(n[r]) || delete e[t] : (s[n[r]] = e[t], delete e[t])), !Dt(s)) {
                    const i = s[n[r]];
                    fe(i) && Mr(i)
                }
            } return e
}

function yd(e, t) {
    const {
        messages: n,
        __i18n: r,
        messageResolver: s,
        flatJson: o
    } = t, i = le(n) ? n : Pe(r) ? me() : {
        [e]: me()
    };
    if (Pe(r) && r.forEach(a => {
            if ("locale" in a && "resource" in a) {
                const {
                    locale: l,
                    resource: u
                } = a;
                l ? (i[l] = i[l] || me(), Xn(u, i[l])) : Xn(u, i)
            } else G(a) && Xn(JSON.parse(a), i)
        }), s == null && o)
        for (const a in i) yt(i, a) && Mr(i[a]);
    return i
}

function SE(e) {
    return e.type
}

function AE(e, t, n) {
    let r = fe(t.messages) ? t.messages : me();
    "__i18nGlobal" in n && (r = yd(e.locale.value, {
        messages: r,
        __i18n: n.__i18nGlobal
    }));
    const s = Object.keys(r);
    s.length && s.forEach(o => {
        e.mergeLocaleMessage(o, r[o])
    });
    {
        if (fe(t.datetimeFormats)) {
            const o = Object.keys(t.datetimeFormats);
            o.length && o.forEach(i => {
                e.mergeDateTimeFormat(i, t.datetimeFormats[i])
            })
        }
        if (fe(t.numberFormats)) {
            const o = Object.keys(t.numberFormats);
            o.length && o.forEach(i => {
                e.mergeNumberFormat(i, t.numberFormats[i])
            })
        }
    }
}

function dc(e) {
    return Re(dn, null, e, 0)
}

function vd() {
    return en()
}
const pc = () => [],
    PE = () => !1;
let hc = 0;

function mc(e) {
    return ((t, n, r, s) => e(n, r, vd() || void 0, s))
}

function bd(e = {}) {
    const {
        __root: t,
        __injectWithOption: n
    } = e, r = t === void 0, s = e.flatJson, o = Is ? bt : hn;
    let i = Le(e.inheritLocale) ? e.inheritLocale : !0;
    const a = o(t && i ? t.locale.value : G(e.locale) ? e.locale : Ms),
        l = o(t && i ? t.fallbackLocale.value : G(e.fallbackLocale) || Pe(e.fallbackLocale) || le(e.fallbackLocale) || e.fallbackLocale === !1 ? e.fallbackLocale : a.value),
        u = o(yd(a.value, e)),
        c = o(le(e.datetimeFormats) ? e.datetimeFormats : {
            [a.value]: {}
        }),
        f = o(le(e.numberFormats) ? e.numberFormats : {
            [a.value]: {}
        });
    let d = t ? t.missingWarn : Le(e.missingWarn) || ks(e.missingWarn) ? e.missingWarn : !0,
        p = t ? t.fallbackWarn : Le(e.fallbackWarn) || ks(e.fallbackWarn) ? e.fallbackWarn : !0,
        E = t ? t.fallbackRoot : Le(e.fallbackRoot) ? e.fallbackRoot : !0,
        _ = !!e.fallbackFormat,
        C = we(e.missing) ? e.missing : null,
        y = we(e.missing) ? mc(e.missing) : null,
        b = we(e.postTranslation) ? e.postTranslation : null,
        h = t ? t.warnHtmlMessage : Le(e.warnHtmlMessage) ? e.warnHtmlMessage : !0,
        g = !!e.escapeParameter;
    const T = t ? t.modifiers : le(e.modifiers) ? e.modifiers : {};
    let A = e.pluralRules || t && t.pluralRules,
        P;
    P = (() => {
        r && rc(null);
        const L = {
            version: RE,
            locale: a.value,
            fallbackLocale: l.value,
            messages: u.value,
            modifiers: T,
            pluralRules: A,
            missing: y === null ? void 0 : y,
            missingWarn: d,
            fallbackWarn: p,
            fallbackFormat: _,
            unresolving: !0,
            postTranslation: b === null ? void 0 : b,
            warnHtmlMessage: h,
            escapeParameter: g,
            messageResolver: e.messageResolver,
            messageCompiler: e.messageCompiler,
            __meta: {
                framework: "vue"
            }
        };
        L.datetimeFormats = c.value, L.numberFormats = f.value, L.__datetimeFormatters = le(P) ? P.__datetimeFormatters : void 0, L.__numberFormatters = le(P) ? P.__numberFormatters : void 0;
        const I = cE(L);
        return r && rc(I), I
    })(), mr(P, a.value, l.value);

    function F() {
        return [a.value, l.value, u.value, c.value, f.value]
    }
    const N = be({
            get: () => a.value,
            set: L => {
                P.locale = L, a.value = L
            }
        }),
        j = be({
            get: () => l.value,
            set: L => {
                P.fallbackLocale = L, l.value = L, mr(P, a.value, L)
            }
        }),
        x = be(() => u.value),
        K = be(() => c.value),
        ne = be(() => f.value);

    function ce() {
        return we(b) ? b : null
    }

    function X(L) {
        b = L, P.postTranslation = L
    }

    function ee() {
        return C
    }

    function Y(L) {
        L !== null && (y = mc(L)), C = L, P.missing = y
    }
    const se = (L, I, W, Q, ie, ae) => {
        F();
        let ke;
        try {
            r || (P.fallbackContext = t ? lE() : void 0), ke = L(P)
        } finally {
            r || (P.fallbackContext = void 0)
        }
        if (W !== "translate exists" && Me(ke) && ke === uo || W === "translate exists" && !ke) {
            const [Ue, at] = I();
            return t && E ? Q(t) : ie(Ue)
        } else {
            if (ae(ke)) return ke;
            throw Tt(ht.UNEXPECTED_RETURN_TYPE)
        }
    };

    function tt(...L) {
        return se(I => Reflect.apply(fc, null, [I, ...L]), () => Ti(...L), "translate", I => Reflect.apply(I.t, I, [...L]), I => I, I => G(I))
    }

    function Ye(...L) {
        const [I, W, Q] = L;
        if (Q && !fe(Q)) throw Tt(ht.INVALID_ARGUMENT);
        return tt(I, W, Oe({
            resolvedMessage: !0
        }, Q || {}))
    }

    function He(...L) {
        return se(I => Reflect.apply(oc, null, [I, ...L]), () => Ci(...L), "datetime format", I => Reflect.apply(I.d, I, [...L]), () => tc, I => G(I) || Pe(I))
    }

    function Lt(...L) {
        return se(I => Reflect.apply(ac, null, [I, ...L]), () => Ri(...L), "number format", I => Reflect.apply(I.n, I, [...L]), () => tc, I => G(I) || Pe(I))
    }

    function St(L) {
        return L.map(I => G(I) || Me(I) || Le(I) ? dc(String(I)) : I)
    }
    const We = {
        normalize: St,
        interpolate: L => L,
        type: "vnode"
    };

    function $(...L) {
        return se(I => {
            let W;
            const Q = I;
            try {
                Q.processor = We, W = Reflect.apply(fc, null, [Q, ...L])
            } finally {
                Q.processor = null
            }
            return W
        }, () => Ti(...L), "translate", I => I[Li](...L), I => [dc(I)], I => Pe(I))
    }

    function q(...L) {
        return se(I => Reflect.apply(ac, null, [I, ...L]), () => Ri(...L), "number format", I => I[Ai](...L), pc, I => G(I) || Pe(I))
    }

    function B(...L) {
        return se(I => Reflect.apply(oc, null, [I, ...L]), () => Ci(...L), "datetime format", I => I[Si](...L), pc, I => G(I) || Pe(I))
    }

    function z(L) {
        A = L, P.pluralRules = A
    }

    function re(L, I) {
        return se(() => {
            if (!L) return !1;
            const W = G(I) ? I : a.value,
                Q = R(W),
                ie = P.messageResolver(Q, L);
            return Dt(ie) || zt(ie) || G(ie)
        }, () => [L], "translate exists", W => Reflect.apply(W.te, W, [L, I]), PE, W => Le(W))
    }

    function _e(L) {
        let I = null;
        const W = cd(P, l.value, a.value);
        for (let Q = 0; Q < W.length; Q++) {
            const ie = u.value[W[Q]] || {},
                ae = P.messageResolver(ie, L);
            if (ae != null) {
                I = ae;
                break
            }
        }
        return I
    }

    function v(L) {
        const I = _e(L);
        return I ?? (t ? t.tm(L) || {} : {})
    }

    function R(L) {
        return u.value[L] || {}
    }

    function O(L, I) {
        if (s) {
            const W = {
                [L]: I
            };
            for (const Q in W) yt(W, Q) && Mr(W[Q]);
            I = W[L]
        }
        u.value[L] = I, P.messages = u.value
    }

    function U(L, I) {
        u.value[L] = u.value[L] || {};
        const W = {
            [L]: I
        };
        if (s)
            for (const Q in W) yt(W, Q) && Mr(W[Q]);
        I = W[L], Xn(I, u.value[L]), P.messages = u.value
    }

    function D(L) {
        return c.value[L] || {}
    }

    function m(L, I) {
        c.value[L] = I, P.datetimeFormats = c.value, ic(P, L, I)
    }

    function w(L, I) {
        c.value[L] = Oe(c.value[L] || {}, I), P.datetimeFormats = c.value, ic(P, L, I)
    }

    function S(L) {
        return f.value[L] || {}
    }

    function k(L, I) {
        f.value[L] = I, P.numberFormats = f.value, lc(P, L, I)
    }

    function M(L, I) {
        f.value[L] = Oe(f.value[L] || {}, I), P.numberFormats = f.value, lc(P, L, I)
    }
    hc++, t && Is && (ft(t.locale, L => {
        i && (a.value = L, P.locale = L, mr(P, a.value, l.value))
    }), ft(t.fallbackLocale, L => {
        i && (l.value = L, P.fallbackLocale = L, mr(P, a.value, l.value))
    }));
    const V = {
        id: hc,
        locale: N,
        fallbackLocale: j,
        get inheritLocale() {
            return i
        },
        set inheritLocale(L) {
            i = L, L && t && (a.value = t.locale.value, l.value = t.fallbackLocale.value, mr(P, a.value, l.value))
        },
        get availableLocales() {
            return Object.keys(u.value).sort()
        },
        messages: x,
        get modifiers() {
            return T
        },
        get pluralRules() {
            return A || {}
        },
        get isGlobal() {
            return r
        },
        get missingWarn() {
            return d
        },
        set missingWarn(L) {
            d = L, P.missingWarn = d
        },
        get fallbackWarn() {
            return p
        },
        set fallbackWarn(L) {
            p = L, P.fallbackWarn = p
        },
        get fallbackRoot() {
            return E
        },
        set fallbackRoot(L) {
            E = L
        },
        get fallbackFormat() {
            return _
        },
        set fallbackFormat(L) {
            _ = L, P.fallbackFormat = _
        },
        get warnHtmlMessage() {
            return h
        },
        set warnHtmlMessage(L) {
            h = L, P.warnHtmlMessage = L
        },
        get escapeParameter() {
            return g
        },
        set escapeParameter(L) {
            g = L, P.escapeParameter = L
        },
        t: tt,
        getLocaleMessage: R,
        setLocaleMessage: O,
        mergeLocaleMessage: U,
        getPostTranslationHandler: ce,
        setPostTranslationHandler: X,
        getMissingHandler: ee,
        setMissingHandler: Y,
        [TE]: z
    };
    return V.datetimeFormats = K, V.numberFormats = ne, V.rt = Ye, V.te = re, V.tm = v, V.d = He, V.n = Lt, V.getDateTimeFormat = D, V.setDateTimeFormat = m, V.mergeDateTimeFormat = w, V.getNumberFormat = S, V.setNumberFormat = k, V.mergeNumberFormat = M, V[LE] = n, V[Li] = $, V[Si] = B, V[Ai] = q, V
}
const ha = {
    tag: {
        type: [String, Object]
    },
    locale: {
        type: String
    },
    scope: {
        type: String,
        validator: e => e === "parent" || e === "global",
        default: "parent"
    },
    i18n: {
        type: Object
    }
};

function OE({
    slots: e
}, t) {
    return t.length === 1 && t[0] === "default" ? (e.default ? e.default() : []).reduce((r, s) => [...r, ...s.type === Fe ? s.children : [s]], []) : t.reduce((n, r) => {
        const s = e[r];
        return s && (n[r] = s()), n
    }, me())
}

function Ed() {
    return Fe
}
const IE = mt({
        name: "i18n-t",
        props: Oe({
            keypath: {
                type: String,
                required: !0
            },
            plural: {
                type: [Number, String],
                validator: e => Me(e) || !isNaN(e)
            }
        }, ha),
        setup(e, t) {
            const {
                slots: n,
                attrs: r
            } = t, s = e.i18n || ma({
                useScope: e.scope,
                __useComponent: !0
            });
            return () => {
                const o = Object.keys(n).filter(f => f[0] !== "_"),
                    i = me();
                e.locale && (i.locale = e.locale), e.plural !== void 0 && (i.plural = G(e.plural) ? +e.plural : e.plural);
                const a = OE(t, o),
                    l = s[Li](e.keypath, a, i),
                    u = Oe(me(), r),
                    c = G(e.tag) || fe(e.tag) ? e.tag : Ed();
                return Te(c, u, l)
            }
        }
    }),
    gc = IE;

function kE(e) {
    return Pe(e) && !G(e[0])
}

function wd(e, t, n, r) {
    const {
        slots: s,
        attrs: o
    } = t;
    return () => {
        const i = {
            part: !0
        };
        let a = me();
        e.locale && (i.locale = e.locale), G(e.format) ? i.key = e.format : fe(e.format) && (G(e.format.key) && (i.key = e.format.key), a = Object.keys(e.format).reduce((d, p) => n.includes(p) ? Oe(me(), d, {
            [p]: e.format[p]
        }) : d, me()));
        const l = r(e.value, i, a);
        let u = [i.key];
        Pe(l) ? u = l.map((d, p) => {
            const E = s[d.type],
                _ = E ? E({
                    [d.type]: d.value,
                    index: p,
                    parts: l
                }) : [d.value];
            return kE(_) && (_[0].key = `${d.type}-${p}`), _
        }) : G(l) && (u = [l]);
        const c = Oe(me(), o),
            f = G(e.tag) || fe(e.tag) ? e.tag : Ed();
        return Te(f, c, u)
    }
}
const NE = mt({
        name: "i18n-n",
        props: Oe({
            value: {
                type: Number,
                required: !0
            },
            format: {
                type: [String, Object]
            }
        }, ha),
        setup(e, t) {
            const n = e.i18n || ma({
                useScope: e.scope,
                __useComponent: !0
            });
            return wd(e, t, md, (...r) => n[Ai](...r))
        }
    }),
    _c = NE;

function xE(e, t) {
    const n = e;
    if (e.mode === "composition") return n.__getInstance(t) || e.global;
    {
        const r = n.__getInstance(t);
        return r != null ? r.__composer : e.global.__composer
    }
}

function ME(e) {
    const t = i => {
        const {
            instance: a,
            value: l
        } = i;
        if (!a || !a.$) throw Tt(ht.UNEXPECTED_ERROR);
        const u = xE(e, a.$),
            c = yc(l);
        return [Reflect.apply(u.t, u, [...vc(c)]), u]
    };
    return {
        created: (i, a) => {
            const [l, u] = t(a);
            Is && e.global === u && (i.__i18nWatcher = ft(u.locale, () => {
                a.instance && a.instance.$forceUpdate()
            })), i.__composer = u, i.textContent = l
        },
        unmounted: i => {
            Is && i.__i18nWatcher && (i.__i18nWatcher(), i.__i18nWatcher = void 0, delete i.__i18nWatcher), i.__composer && (i.__composer = void 0, delete i.__composer)
        },
        beforeUpdate: (i, {
            value: a
        }) => {
            if (i.__composer) {
                const l = i.__composer,
                    u = yc(a);
                i.textContent = Reflect.apply(l.t, l, [...vc(u)])
            }
        },
        getSSRProps: i => {
            const [a] = t(i);
            return {
                textContent: a
            }
        }
    }
}

function yc(e) {
    if (G(e)) return {
        path: e
    };
    if (le(e)) {
        if (!("path" in e)) throw Tt(ht.REQUIRED_VALUE, "path");
        return e
    } else throw Tt(ht.INVALID_VALUE)
}

function vc(e) {
    const {
        path: t,
        locale: n,
        args: r,
        choice: s,
        plural: o
    } = e, i = {}, a = r || {};
    return G(n) && (i.locale = n), Me(s) && (i.plural = s), Me(o) && (i.plural = o), [t, a, i]
}

function DE(e, t, ...n) {
    const r = le(n[0]) ? n[0] : {};
    (!Le(r.globalInstall) || r.globalInstall) && ([gc.name, "I18nT"].forEach(o => e.component(o, gc)), [_c.name, "I18nN"].forEach(o => e.component(o, _c)), [Ec.name, "I18nD"].forEach(o => e.component(o, Ec))), e.directive("t", ME(t))
}
const FE = _n("global-vue-i18n");

function $E(e = {}) {
    const t = Le(e.globalInjection) ? e.globalInjection : !0,
        n = new Map,
        [r, s] = HE(e),
        o = _n("");

    function i(c) {
        return n.get(c) || null
    }

    function a(c, f) {
        n.set(c, f)
    }

    function l(c) {
        n.delete(c)
    }
    const u = {
        get mode() {
            return "composition"
        },
        async install(c, ...f) {
            if (c.__VUE_I18N_SYMBOL__ = o, c.provide(c.__VUE_I18N_SYMBOL__, u), le(f[0])) {
                const E = f[0];
                u.__composerExtend = E.__composerExtend, u.__vueI18nExtend = E.__vueI18nExtend
            }
            let d = null;
            t && (d = qE(c, u.global)), DE(c, u, ...f);
            const p = c.unmount;
            c.unmount = () => {
                d && d(), u.dispose(), p()
            }
        },
        get global() {
            return s
        },
        dispose() {
            r.stop()
        },
        __instances: n,
        __getInstance: i,
        __setInstance: a,
        __deleteInstance: l
    };
    return u
}

function ma(e = {}) {
    const t = vd();
    if (t == null) throw Tt(ht.MUST_BE_CALL_SETUP_TOP);
    if (!t.isCE && t.appContext.app != null && !t.appContext.app.__VUE_I18N_SYMBOL__) throw Tt(ht.NOT_INSTALLED);
    const n = UE(t),
        r = VE(n),
        s = SE(t),
        o = jE(e, s);
    if (o === "global") return AE(r, e, s), r;
    if (o === "parent") {
        let l = BE(n, t, e.__useComponent);
        return l == null && (l = r), l
    }
    const i = n;
    let a = i.__getInstance(t);
    if (a == null) {
        const l = Oe({}, e);
        "__i18n" in s && (l.__i18n = s.__i18n), r && (l.__root = r), a = bd(l), i.__composerExtend && (a[Pi] = i.__composerExtend(a)), KE(i, t, a), i.__setInstance(t, a)
    }
    return a
}

function HE(e, t) {
    const n = xi(),
        r = n.run(() => bd(e));
    if (r == null) throw Tt(ht.UNEXPECTED_ERROR);
    return [n, r]
}

function UE(e) {
    const t = $e(e.isCE ? FE : e.appContext.app.__VUE_I18N_SYMBOL__);
    if (!t) throw Tt(e.isCE ? ht.NOT_INSTALLED_WITH_PROVIDE : ht.UNEXPECTED_ERROR);
    return t
}

function jE(e, t) {
    return so(e) ? "__i18n" in t ? "local" : "global" : e.useScope ? e.useScope : "local"
}

function VE(e) {
    return e.mode === "composition" ? e.global : e.global.__composer
}

function BE(e, t, n = !1) {
    let r = null;
    const s = t.root;
    let o = WE(t, n);
    for (; o != null;) {
        const i = e;
        if (e.mode === "composition" && (r = i.__getInstance(o)), r != null || s === o) break;
        o = o.parent
    }
    return r
}

function WE(e, t = !1) {
    return e == null ? null : t && e.vnode.ctx || e.parent
}

function KE(e, t, n) {
    Qn(() => {}, t), zs(() => {
        const r = n;
        e.__deleteInstance(t);
        const s = r[Pi];
        s && (s(), delete r[Pi])
    }, t)
}
const GE = ["locale", "fallbackLocale", "availableLocales"],
    bc = ["t", "rt", "d", "n", "tm", "te"];

function qE(e, t) {
    const n = Object.create(null);
    return GE.forEach(s => {
        const o = Object.getOwnPropertyDescriptor(t, s);
        if (!o) throw Tt(ht.UNEXPECTED_ERROR);
        const i = Se(o.value) ? {
            get() {
                return o.value.value
            },
            set(a) {
                o.value.value = a
            }
        } : {
            get() {
                return o.get && o.get()
            }
        };
        Object.defineProperty(n, s, i)
    }), e.config.globalProperties.$i18n = n, bc.forEach(s => {
        const o = Object.getOwnPropertyDescriptor(t, s);
        if (!o || !o.value) throw Tt(ht.UNEXPECTED_ERROR);
        Object.defineProperty(e.config.globalProperties, `$${s}`, o)
    }), () => {
        delete e.config.globalProperties.$i18n, bc.forEach(s => {
            delete e.config.globalProperties[`$${s}`]
        })
    }
}
const YE = mt({
        name: "i18n-d",
        props: Oe({
            value: {
                type: [Number, Date],
                required: !0
            },
            format: {
                type: [String, Object]
            }
        }, ha),
        setup(e, t) {
            const n = e.i18n || ma({
                useScope: e.scope,
                __useComponent: !0
            });
            return wd(e, t, hd, (...r) => n[Si](...r))
        }
    }),
    Ec = YE;
oE(Wb);
iE(nE);
aE(cd);

function wc(e = oe()) {
    const t = Gr(e);
    return n => {
        if (n != null) return t.getRouteBaseName(n) || void 0
    }
}

function Cd(e = oe()) {
    const t = Gr(e);
    return (n, r) => Ns(t, n, r)
}

function XE(e = oe()) {
    const t = Gr(e);
    return (n, r) => Bf(t, n, r)
}

function Rd(e = oe()) {
    const t = Gr(e);
    return n => la(t, n)
}
const Cc = "nuxt-i18n-slp",
    zE = new RegExp([`<!--${Cc}-\\[(\\w+)\\]-->`, ".+?", `<!--/${Cc}-->`].join(""), "g"),
    JE = Qe({
        name: "i18n:plugin:switch-locale-path-ssr",
        dependsOn: ["i18n:plugin"],
        setup(e) {
            const t = oe(e._id),
                n = Rd(t);
            t.hook("app:rendered", r => {
                r.renderResult?.html != null && (r.renderResult.html = r.renderResult.html.replaceAll(zE, (s, o) => {
                    const i = encodeURI(n(o ?? ""));
                    return s.replace(/href="([^"]+)"/, `href="${i||"#"}" `)
                }))
            })
        }
    }),
    QE = Qe({
        name: "i18n:plugin:route-locale-detect",
        dependsOn: ["i18n:plugin"],
        async setup(e) {
            let t, n;
            const r = oe(e._id),
                s = Kr(r),
                o = Qf();
            [t, n] = pn(() => r.runWithContext(() => vi(r, s.initial && o.value || bi(r, r.$router.currentRoute.value)))), await t, n(), Ng("locale-changing", async i => {
                let a, l;
                const u = ([a, l] = pn(() => r.runWithContext(() => vi(r, bi(r, i)))), a = await a, l(), a);
                return s.initial = !1, r.runWithContext(() => Zf(r, i, u))
            }, {
                global: !0
            })
        }
    }),
    ZE = Qe({
        name: "i18n:plugin:preload",
        dependsOn: ["i18n:plugin"],
        async setup(e) {}
    });

function ew(e, {
    extendComposer: t,
    extendComposerInstance: n
}) {
    const r = xi(),
        s = e.install.bind(e);
    e.install = (o, ...i) => {
        const a = Oe({}, i[0]);
        a.__composerExtend = u => (n(u, ls(e)), () => {}), e.mode === "legacy" && (a.__vueI18nExtend = u => (n(u, ls(u)), () => {})), Reflect.apply(s, e, [o, a]);
        const l = ls(e);
        if (r.run(() => {
                t(l), e.mode === "legacy" && "__composer" in e.global && n(e.global, ls(e.global))
            }), e.mode === "composition" && o.config.globalProperties.$i18n != null && n(o.config.globalProperties.$i18n, l), o.unmount) {
            const u = o.unmount.bind(o);
            o.unmount = () => {
                r.stop(), u()
            }
        }
    }
}
const tw = async e => {
    const t = await Dv(vv);
    t.locale = e || t.locale || "en-US", t.defaultLocale = e, t.fallbackLocale ??= !1, t.messages ??= {};
    for (const n of Nr) t.messages[n] ??= {};
    return t
}, nw = Qe({
    name: "i18n:plugin",
    parallel: !1,
    async setup(e) {
        let t, n;
        Object.defineProperty(e.versions, "nuxtI18n", {
            get: () => "10.2.1"
        });
        const r = oe(e._id),
            s = ao(r),
            o = r.ssrContext?.event?.context?.nuxtI18n?.vueI18nOptions,
            i = Xv(Xf().host) || s.defaultLocale || "",
            a = o || ([t, n] = pn(() => tw(i)), t = await t, n(), t),
            l = Jf();
        l.value ??= Gv(a.fallbackLocale), Nr.map(d => `/_i18n/tv34XEqE/${d}/messages.json`);
        const u = $E(a),
            c = lo(void 0, Wr(r), r),
            f = Jv(r, u, a.defaultLocale);
        r._nuxtI18n = f, ew(u, {
            extendComposer(d) {
                d.locales = be(() => s.locales), d.localeCodes = be(() => Nr);
                const p = bt(f.getBaseUrl());
                d.baseUrl = be(() => p.value), ft(d.locale, () => p.value = f.getBaseUrl()), d.strategy = "prefix", d.localeProperties = be(() => Br.find(E => E.code === d.locale.value) || {
                    code: d.locale.value
                }), d.setLocale = async E => {
                    await vi(r, E), await r.runWithContext(() => Zf(r, r.$router.currentRoute.value, E))
                }, d.loadLocaleMessages = f.loadMessages, d.differentDomains = !1, d.defaultLocale = a.defaultLocale, d.getBrowserLocale = () => ql(c.navigator()), d.getLocaleCookie = () => ql(c.cookie()), d.setLocaleCookie = f.setCookieLocale, d.finalizePendingLocaleChange = async () => {
                    u.__pendingLocale && await u.__resolvePendingLocalePromise?.()
                }, d.waitForPendingLocaleChange = async () => {
                    await u?.__pendingLocalePromise
                }
            },
            extendComposerInstance(d, p) {
                const E = [
                    ["locales", () => p.locales],
                    ["localeCodes", () => p.localeCodes],
                    ["baseUrl", () => p.baseUrl],
                    ["strategy", () => "prefix"],
                    ["localeProperties", () => p.localeProperties],
                    ["setLocale", () => _ => Reflect.apply(p.setLocale, p, [_])],
                    ["loadLocaleMessages", () => _ => Reflect.apply(p.loadLocaleMessages, p, [_])],
                    ["differentDomains", () => !1],
                    ["defaultLocale", () => p.defaultLocale],
                    ["getBrowserLocale", () => () => Reflect.apply(p.getBrowserLocale, p, [])],
                    ["getLocaleCookie", () => () => Reflect.apply(p.getLocaleCookie, p, [])],
                    ["setLocaleCookie", () => _ => Reflect.apply(p.setLocaleCookie, p, [_])],
                    ["finalizePendingLocaleChange", () => () => Reflect.apply(p.finalizePendingLocaleChange, p, [])],
                    ["waitForPendingLocaleChange", () => () => Reflect.apply(p.waitForPendingLocaleChange, p, [])]
                ];
                for (const [_, C] of E) Object.defineProperty(d, _, {
                    get: C
                })
            }
        }), r.vueApp.use(u), Object.defineProperty(r, "$i18n", {
            get: () => ca(u)
        }), r.provide("localeHead", d => cv(r._nuxtI18n.composableCtx, d)), r.provide("localePath", Cd(r)), r.provide("localeRoute", XE(r)), r.provide("routeBaseName", wc(r)), r.provide("getRouteBaseName", wc(r)), r.provide("switchLocalePath", Rd(r))
    }
}), rw = Qe(() => {
    const e = t => {
        if (t.button !== 1) return;
        const n = t.target,
            r = n && n.closest ? n.closest("a.mimic") : null;
        r && (t.preventDefault(), t.stopPropagation(), r.click())
    };
    document.body.addEventListener("auxclick", e, !0), document.body.addEventListener("mousedown", e, !0)
}), sw = Qe(() => {
    const e = document;
    if (e.documentElement.dataset.youtubeLazyBound === "1") return;
    e.documentElement.dataset.youtubeLazyBound = "1", e.addEventListener("click", function(r) {
        const s = r.target.closest(".youtube.lazy");
        if (!s) return;
        r.preventDefault(), r.stopPropagation();
        const o = s.closest(".listing-news") !== null;
        let i = !1;
        e.querySelectorAll(".youtube.playing").forEach(function(f) {
            if (f === s) return;
            const d = f.querySelector(".youtube-close")?.dataset.youtubeId;
            d && (o ? t(f, d) : n(f), i = !0)
        });
        const a = s.dataset.youtubeId;
        if (!a) return;
        const l = document.createElement("iframe");
        l.src = "https://www.youtube-nocookie.com/embed/" + a + "?autoplay=1&enablejsapi=1", l.setAttribute("frameborder", "0"), l.setAttribute("allowfullscreen", "true"), l.setAttribute("allow", "accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"), l.setAttribute("loading", "lazy");
        const u = document.createElement("div");
        u.className = "youtube-close", u.dataset.youtubeId = a, s.classList.remove("lazy"), s.classList.add("playing"), s.innerHTML = "", s.append(u), s.append(l);
        const c = s.closest(".item");
        if (c && c.classList.add("video-ready"), document.body.classList.add("video-opened"), o && i) {
            const f = s,
                d = window.scrollY || document.documentElement.scrollTop;
            f && window.scrollTo({
                top: f.getBoundingClientRect().top + d - 200,
                behavior: "smooth"
            })
        }
    }, !0), e.addEventListener("click", function(r) {
        const s = r.target.closest(".youtube-close");
        if (!s) return;
        r.preventDefault(), r.stopPropagation();
        const o = s.closest(".youtube.playing");
        if (!o) return;
        const i = s.dataset.youtubeId;
        i && t(o, i)
    }, !0);

    function t(r, s) {
        const o = document.createElement("button");
        o.type = "button", o.className = "lazy-youtube-button";
        const i = document.createElement("img"),
            a = "https://img.youtube.com/vi/" + s + "/maxresdefault.jpg",
            l = "https://img.youtube.com/vi/" + s + "/hqdefault.jpg";
        i.src = a, i.alt = "Youtube video", i.loading = "lazy", i.addEventListener("load", function f() {
            i.naturalWidth <= 120 && (i.src = l), i.removeEventListener("load", f)
        });
        const u = document.createElement("span");
        u.className = "lazy-youtube-play", o.append(i, u), r.innerHTML = "", r.classList.remove("playing"), r.classList.add("lazy"), r.append(o);
        const c = r.closest(".item");
        c && c.classList.remove("video-ready"), e.querySelectorAll(".youtube.playing").length === 0 && document.body.classList.remove("video-opened")
    }

    function n(r) {
        const s = r.querySelector("iframe");
        !s || !s.contentWindow || s.contentWindow.postMessage(JSON.stringify({
            event: "command",
            func: "pauseVideo",
            args: []
        }), "*")
    }
});

function ow() {
    const e = Ie("mostAwaited", () => []);

    function t(n) {
        e.value = n
    }
    return {
        mostAwaited: e,
        setMostAwaited: t
    }
}

function iw() {
    const e = Ie("trending", () => []);

    function t(n) {
        e.value = n
    }
    return {
        trending: e,
        setTrending: t
    }
}

function aw() {
    const e = Ie("bestSellers", () => []);

    function t(n) {
        e.value = n
    }
    return {
        bestSellers: e,
        setBestSellers: t
    }
}

function Dr() {
    const e = Ie("lang", () => window.location.pathname.substring(1, 3)),
        t = Ie("availableLangs", () => []);

    function n(r) {
        t.value.length > 0 && !t.value.includes(r) && (r = "en"), e.value = r
    }
    return {
        availableLangs: t,
        lang: e,
        setLang: n
    }
}

function Td() {
    const e = Ie("env", () => null),
        t = {
            DEV: "dev",
            STAGING: "staging",
            PRODUCTION: "prod"
        };

    function n(i) {
        e.value = i
    }
    const r = be(() => e.value === t.DEV),
        s = be(() => e.value === t.STAGING),
        o = be(() => e.value === t.PRODUCTION);
    return {
        setEnv: n,
        isDev: r,
        isStaging: s,
        isProduction: o
    }
}

function lw() {
    const {
        lang: e
    } = Dr(), {
        isDev: t,
        isStaging: n
    } = Td();

    function r(a = !1) {
        let l = `https://${window.location.host}`;
        return a && (l += `/${e.value}`), l
    }

    function s() {
        return `https://${t.value?"local":n.value?"staging":"www"}.instant-gaming.com`
    }

    function o() {
        return t.value ? "https://s1.local.gaming-cdn.com" : "https://gaming-cdn.com"
    }

    function i() {
        return `https://auth.${t.value?"local.":n.value?"staging.":""}instant-gaming.com`
    }
    return {
        getCDNDomain: o,
        getInstantGamingDomain: s,
        getNewsDomain: r,
        getAuthDomain: i
    }
}

function Ld() {
    const e = Ie("defines", () => {});

    function t(r) {
        e.value = r
    }

    function n(r) {
        return e.value[r] ? e.value[r] : ""
    }
    return {
        setDefines: t,
        defines: e,
        t: n
    }
}

function Sd() {
    const e = Ie("mediaRules", () => ({})),
        t = Object.freeze({
            COVER: "cover",
            IMAGE: "image"
        }),
        n = Object.freeze({
            ARTICLE: "article",
            LISTING: "listing",
            HIGHLIGHT: "highlight",
            SCREENSHOT: "screenshot"
        }),
        r = Object.freeze({
            "96_55": "96x55",
            "150_86": "150x86",
            "250_143": "250x143",
            "380_218": "380x218",
            "450_258": "450x258",
            "616_353": "616x353"
        });

    function s(l, u) {
        return !(l in e.value) || !(u in e.value[l]) ? !1 : Object.keys(e.value[l][u]).filter(c => c !== "default").map(c => ({
            maxWidth: c,
            size: e.value[l][u][c]
        }))
    }

    function o(l, u) {
        return !(l in e.value) || !(u in e.value[l]) ? !1 : e.value[l][u].default
    }

    function i() {
        return Object.values(t)
    }

    function a(l) {
        e.value = l
    }
    return {
        Medias: t,
        MediasType: n,
        getMediasAsArray: i,
        getMediaSrcset: s,
        getMediaOriginalSize: o,
        setMediaRules: a,
        ProductCoverSize: r
    }
}

function cw() {
    const e = Ie("routes", () => {}),
        t = Cd(),
        {
            getInstantGamingDomain: n,
            getNewsDomain: r,
            getCDNDomain: s,
            getAuthDomain: o
        } = lw(),
        {
            lang: i
        } = Dr(),
        {
            t: a
        } = Ld(),
        {
            getMediasAsArray: l,
            ProductCoverSize: u
        } = Sd(),
        c = to();

    function f(N) {
        e.value = N
    }

    function d(N) {
        return t({
            name: "articles-id",
            params: {
                id: `${N.id}-${N.seo_name}`
            }
        })
    }

    function p(N) {
        return t({
            name: "categories-slug",
            params: {
                slug: N
            }
        })
    }

    function E(N) {
        return `${r()}${d(N)}`
    }

    function _(N, j, x, K, ne = null) {
        if (l().includes(K)) return ne === "original" ? `${s()}/images/news/articles/${N}/${K}/${j}-${x}.jpg` : `${s()}/images/news/articles/${N}/${K}/${ne}/${j}-${x}.jpg`
    }

    function C(N) {
        return `${r()}${P()}/${c.public.apiBase}/${N}`
    }

    function y(N) {
        let j = n();
        return N.startsWith("authentication") && (j = o()), `${j+P()}/${N}`
    }

    function b() {
        return `${n()}${P(!0)}`
    }

    function h() {
        return `${n()}${P(!0)}${a("_URL_UPCOMING_GAMES_")}/`
    }

    function g(N) {
        return `${n()}${P()}/${N.prod_id}-${a("_URL_BUY_")}-${N.seo_name}/`
    }

    function T(N) {
        return `${n()}${P()}/${N}/`
    }

    function A(N, j = u["380_218"]) {
        return `${s()}/images/products/${N.prod_id}/${j}/${N.seo_name}-cover.jpg?v=${Math.ceil(Date.now()/1e3)}`
    }

    function P(N = !1) {
        return N ? `/${i.value}/` : `/${i.value}`
    }

    function H(N, j = {}) {
        const x = new URL(N);
        return j.source || (j.source = "ign"), x.searchParams.keys().filter(K => K.startsWith("utm_")).forEach(K => x.searchParams.delete(K)), x.searchParams.set("utm_source", j.source), j.medium && x.searchParams.set("utm_medium", j.medium), j.campaign && x.searchParams.set("utm_campaign", j.campaign), x.toString()
    }

    function F(N, j = 60, x = 15) {
        if (N.length <= j) return N;
        const K = j - x - 5;
        return `${N.slice(0,K)}[...]${N.slice(-x)}`
    }
    return {
        setRoutes: f,
        routes: e,
        buildArticleRoute: d,
        buildCategoryRoute: p,
        buildMediaUrl: _,
        buildCanonicalUrl: E,
        buildUrlWithUtm: H,
        getAPIUrl: C,
        getInstantGamingUrl: T,
        getInstantGamingAPIUrl: y,
        getInstantGamingProductUrl: g,
        getInstantGamingProductCoverUrl: A,
        getInstantGamingHomeUrl: b,
        getInstantGamingUpcomingGamesUrl: h,
        cropUrl: F
    }
}

function uw() {
    const e = Object.freeze({
            NEWS_DISABLE_COMMENTS: "news_disable_comments",
            NEWS_USER_COMMENT_BAN: "news_user_comment_ban",
            NEWS_ADMIN: "news_admin",
            NEWS_TRANSLATIONS: "news_translations"
        }),
        t = Ie("permissions", () => []);

    function n(s) {
        t.value = s
    }

    function r(s) {
        return t.value ? [s, "*"].some(o => t.value.includes(o)) : !1
    }
    return {
        Permissions: e,
        userPermissions: t,
        setPermissions: n,
        hasPermission: r
    }
}

function fw() {
    const e = Ie("emojis", () => []);

    function t(n) {
        e.value = n
    }
    return {
        emojis: e,
        setEmojis: t
    }
}

function dw() {
    const e = Ie("client", () => {});

    function t(n) {
        e.value = {
            last_visit: n
        }
    }
    return {
        client: e,
        setClientLastVisit: t
    }
}

function pw() {
    const e = Ie("user", () => {});

    function t(o) {
        e.value = o
    }

    function n() {
        e.value = {}
    }
    const r = be(() => !!e.value),
        s = be(() => r.value && e.value.feedback);
    return {
        user: e,
        setUser: t,
        isUserLogged: r,
        isUserAllowedToComment: s,
        clearUser: n
    }
}

function hw() {
    function e(t) {
        window.webkit && window.webkit.messageHandlers && window.webkit.messageHandlers.IGABridge ? window.webkit.messageHandlers.IGABridge.postMessage(t) : window.IGABridge !== void 0 && window.IGABridge.sendMessage(JSON.stringify(t))
    }
    return {
        postMessageToAppHandler: e
    }
}

function Ad() {
    const e = Ie("categories", () => []),
        t = Ie("selectedCategorySlug", () => ""),
        n = Ie("canShowCategories", () => !1);

    function r(l) {
        e.value = l
    }

    function s(l) {
        t.value = l
    }

    function o() {
        t.value = ""
    }

    function i() {
        n.value = !n.value
    }

    function a() {
        n.value = !0
    }
    return {
        categories: e,
        selectedCategorySlug: t,
        setSelectedCategorySlug: s,
        resetSelectedCategorySlug: o,
        setCategories: r,
        toggleShowCategoriesPanel: i,
        showCategoriesPanel: a,
        canShowCategoriesPanel: n
    }
}

function mw() {
    const e = Ie("ssid", () => null);

    function t(r) {
        e.value = r
    }

    function n() {
        return e.value
    }
    return {
        setSsid: t,
        getSsid: n,
        ssid: e
    }
}

function gw() {
    const e = Ie("youtubeVideos", () => []),
        t = Ie("youtubeChannel", () => "");

    function n(s) {
        e.value = s
    }

    function r(s) {
        t.value = s
    }
    return {
        youtubeVideos: e,
        youtubeChannel: t,
        setYoutubeVideos: n,
        setYoutubeChannel: r
    }
}
const _w = Qe(async e => {
    let t, n;
    const {
        setMostAwaited: r
    } = ow(), {
        setTrending: s
    } = iw(), {
        setBestSellers: o
    } = aw(), {
        setRoutes: i,
        getAPIUrl: a
    } = cw(), {
        setPermissions: l
    } = uw(), {
        setLang: u
    } = Dr(), {
        setDefines: c
    } = Ld(), {
        setEmojis: f
    } = fw(), {
        setClientLastVisit: d
    } = dw(), {
        setEnv: p
    } = Td(), {
        user: E,
        isUserLogged: _,
        setUser: C
    } = pw(), {
        postMessageToAppHandler: y
    } = hw(), {
        setMediaRules: b
    } = Sd(), {
        setCategories: h
    } = Ad(), {
        setSsid: g,
        getSsid: T
    } = mw(), {
        setYoutubeVideos: A,
        setYoutubeChannel: P
    } = gw(), H = window.appData ? window.appData : ([t, n] = pn(() => $fetch(a("init"))), t = await t, n(), t);
    p(H.content.env), i(H.content.urls), r(H.content.mostAwaitedProducts), s(H.content.trendingProducts), o(H.content.bestSellingProducts), u(H.content.user.lang), l(H.content.user_permissions), c(H.content.defines), f(H.content.emojis), d(H.content.clientLastVisit), b(H.content.mediasRules), h(H.content.categories), g(H.content.ssid), A(H.content.youtubeVideos), P(H.content.youtubeChannel), H.content.user.user_id && C(H.content.user), y({
        type: "user_data",
        data: {
            usid: T(),
            user_id: _.value && "user_id" in E.value ? E.value.user_id : "",
            lang: H.content.user.lang
        }
    })
});

function yw() {
    const e = Vr(),
        t = be(() => e.name.includes("index")),
        n = Ie("pageTransitionState", () => {}),
        {
            resetSelectedCategorySlug: r
        } = Ad();

    function s() {
        r(), fi(`/${Dr().lang.value}`)
    }

    function o() {
        $f({
            path: `/${Dr().lang.value}`,
            ttl: 1e3
        })
    }

    function i() {
        n.value = {
            search: !1,
            index: !1,
            articles: !1
        }
    }

    function a(l) {
        n.value[l] = !0
    }
    return {
        navigateToHome: s,
        refreshHome: o,
        isHome: t,
        setIsFinishedTransition: a,
        resetPageTransitionState: i,
        pageTransitionState: n
    }
}
const vw = Qe(e => {
        const {
            setIsFinishedTransition: t,
            resetPageTransitionState: n
        } = yw(), r = Vr();
        e.hook("page:start", () => {
            n()
        }), e.hook("page:transition:finish", () => {
            r.name.match(/index|articles|search/) && t(r.name.match(/index|articles|search/)[0])
        })
    }),
    bw = Qe({
        name: "i18n:plugin:ssg-detect",
        dependsOn: ["i18n:plugin", "i18n:plugin:route-locale-detect"],
        enforce: "post",
        setup(e) {
            const t = oe(e._id),
                n = Kr(t);
            t.hook("app:mounted", async () => {
                const r = bi(t, t.$router.currentRoute.value);
                await t.runWithContext(() => t.$i18n.setLocale(r)), n.initial = !1
            })
        }
    }),
    Ew = [l_, xy, Dy, Fy, $y, jy, JE, QE, ZE, nw, rw, sw, _w, vw, bw],
    ww = mt({
        name: "NuxtRouteAnnouncer",
        props: {
            atomic: {
                type: Boolean,
                default: !1
            },
            politeness: {
                type: String,
                default: "polite"
            }
        },
        setup(e, {
            slots: t,
            expose: n
        }) {
            const {
                set: r,
                polite: s,
                assertive: o,
                message: i,
                politeness: a
            } = xv({
                politeness: e.politeness
            });
            return n({
                set: r,
                polite: s,
                assertive: o,
                message: i,
                politeness: a
            }), () => Te("span", {
                class: "nuxt-route-announcer",
                style: {
                    position: "absolute"
                }
            }, Te("span", {
                role: "alert",
                "aria-live": a.value,
                "aria-atomic": e.atomic,
                style: {
                    border: "0",
                    clip: "rect(0 0 0 0)",
                    "clip-path": "inset(50%)",
                    height: "1px",
                    width: "1px",
                    overflow: "hidden",
                    position: "absolute",
                    "white-space": "nowrap",
                    "word-wrap": "normal",
                    margin: "-1px",
                    padding: "0"
                }
            }, t.default ? t.default({
                message: i.value
            }) : i.value))
        }
    }),
    Pd = (e = "RouteProvider") => mt({
        name: e,
        props: {
            route: {
                type: Object,
                required: !0
            },
            vnode: Object,
            vnodeRef: Object,
            renderKey: String,
            trackRootNodes: Boolean
        },
        setup(t) {
            const n = t.renderKey,
                r = t.route,
                s = {};
            for (const o in t.route) Object.defineProperty(s, o, {
                get: () => n === t.renderKey ? t.route[o] : r[o],
                enumerable: !0
            });
            return fn(Nn, Gt(s)), () => t.vnode ? Te(t.vnode, {
                ref: t.vnodeRef
            }) : t.vnode
        }
    }),
    Cw = Pd(),
    Rc = new WeakMap,
    Rw = mt({
        name: "NuxtPage",
        inheritAttrs: !1,
        props: {
            name: {
                type: String
            },
            transition: {
                type: [Boolean, Object],
                default: void 0
            },
            keepalive: {
                type: [Boolean, Object],
                default: void 0
            },
            route: {
                type: Object
            },
            pageKey: {
                type: [Function, String],
                default: null
            }
        },
        setup(e, {
            attrs: t,
            slots: n,
            expose: r
        }) {
            const s = oe(),
                o = bt(),
                i = $e(Nn, null);
            let a;
            r({
                pageRef: o
            });
            const l = $e(mf, null);
            let u;
            const c = s.deferHydration();
            if (s.isHydrating) {
                const d = s.hooks.hookOnce("app:error", c);
                it().beforeEach(d)
            }
            e.pageKey && ft(() => e.pageKey, (d, p) => {
                d !== p && s.callHook("page:loading:start")
            });
            let f = !1;
            {
                const d = it().beforeResolve(() => {
                    f = !1
                });
                jr(() => {
                    d()
                })
            }
            return () => Te(Nf, {
                name: e.name,
                route: e.route,
                ...t
            }, {
                default: d => {
                    const p = Lw(i, d.route, d.Component),
                        E = i && i.matched.length === d.route.matched.length;
                    if (!d.Component) {
                        if (u && !E) return u;
                        c();
                        return
                    }
                    if (u && l && !l.isCurrent(d.route)) return u;
                    if (p && i && (!l || l?.isCurrent(i))) return E ? u : null;
                    const _ = _i(d, e.pageKey),
                        C = Sw(i, d.route, d.Component);
                    !s.isHydrating && a === _ && !C && On(() => {
                        f = !0, s.callHook("page:loading:end")
                    }), a = _;
                    const y = !!(e.transition ?? d.route.meta.pageTransition ?? ul),
                        b = y && Tw([e.transition, d.route.meta.pageTransition, ul, {
                            onAfterLeave() {
                                delete s._runningTransition, s.callHook("page:transition:finish", d.Component)
                            }
                        }]),
                        h = e.keepalive ?? d.route.meta.keepalive ?? yg;
                    return u = Mf(y && b, yy(h, Te(Xi, {
                        suspensible: !0,
                        onPending: () => {
                            y && (s._runningTransition = !0), s.callHook("page:start", d.Component)
                        },
                        onResolve: async () => {
                            await On();
                            try {
                                s._route.sync?.(), await s.callHook("page:finish", d.Component), delete s._runningTransition, !f && !C && (f = !0, await s.callHook("page:loading:end"))
                            } finally {
                                c()
                            }
                        }
                    }, {
                        default: () => {
                            const g = {
                                key: _ || void 0,
                                vnode: n.default ? Aw(n.default, d) : d.Component,
                                route: d.route,
                                renderKey: _ || void 0,
                                trackRootNodes: y,
                                vnodeRef: o
                            };
                            if (!h) return Te(Cw, g);
                            const T = d.Component.type,
                                A = T;
                            let P = Rc.get(A);
                            return P || (P = Pd(T.name || T.__name), Rc.set(A, P)), Te(P, g)
                        }
                    }))).default(), u
                }
            })
        }
    });

function Tw(e) {
    const t = [];
    for (const n of e) n && t.push({
        ...n,
        onAfterLeave: n.onAfterLeave ? ia(n.onAfterLeave) : void 0
    });
    return Ag(...t)
}

function Lw(e, t, n) {
    if (!e) return !1;
    const r = t.matched.findIndex(s => s.components?.default === n?.type);
    return !r || r === -1 ? !1 : t.matched.slice(0, r).some((s, o) => s.components?.default !== e.matched[o]?.components?.default) || n && _i({
        route: t,
        Component: n
    }) !== _i({
        route: e,
        Component: n
    })
}

function Sw(e, t, n) {
    return e ? t.matched.findIndex(s => s.components?.default === n?.type) < t.matched.length - 1 : !1
}

function Aw(e, t) {
    const n = e(t);
    return n.length === 1 ? Te(n[0]) : Te(Fe, void 0, n)
}
const Pw = mt({
        name: "LayoutLoader",
        inheritAttrs: !1,
        props: {
            name: String,
            layoutProps: Object
        },
        setup(e, t) {
            return () => Te(ln[e.name], e.layoutProps, t.slots)
        }
    }),
    Ow = {
        name: {
            type: [String, Boolean, Object],
            default: null
        },
        fallback: {
            type: [String, Object],
            default: null
        }
    },
    Iw = mt({
        name: "NuxtLayout",
        inheritAttrs: !1,
        props: Ow,
        setup(e, t) {
            const n = oe(),
                r = $e(Nn),
                o = !r || r === Vr() ? xf() : r,
                i = be(() => {
                    let c = ye(e.name) ?? o?.meta.layout ?? "default";
                    return c && !(c in ln) && e.fallback && (c = ye(e.fallback)), c
                }),
                a = hn();
            t.expose({
                layoutRef: a
            });
            const l = n.deferHydration();
            if (n.isHydrating) {
                const c = n.hooks.hookOnce("app:error", l);
                it().beforeEach(c)
            }
            let u;
            return () => {
                const c = i.value && i.value in ln,
                    f = o?.meta.layoutTransition ?? vg,
                    d = u;
                return u = i.value, Mf(c && f, {
                    default: () => Te(Xi, {
                        suspensible: !0,
                        onResolve: () => {
                            On(l)
                        }
                    }, {
                        default: () => Te(kw, {
                            layoutProps: Gu(t.attrs, {
                                ref: a
                            }),
                            key: i.value || void 0,
                            name: i.value,
                            shouldProvide: !e.name,
                            isRenderingNewLayout: p => p !== d && p === i.value,
                            hasTransition: !!f
                        }, t.slots)
                    })
                }).default()
            }
        }
    }),
    kw = mt({
        name: "NuxtLayoutProvider",
        inheritAttrs: !1,
        props: {
            name: {
                type: [String, Boolean]
            },
            layoutProps: {
                type: Object
            },
            hasTransition: {
                type: Boolean
            },
            shouldProvide: {
                type: Boolean
            },
            isRenderingNewLayout: {
                type: Function,
                required: !0
            }
        },
        setup(e, t) {
            const n = e.name;
            e.shouldProvide && fn(mf, {
                isCurrent: o => n === (o.meta.layout ?? "default")
            });
            const r = $e(Nn);
            if (r && r === Vr()) {
                const o = xf(),
                    i = {};
                for (const a in o) {
                    const l = a;
                    Object.defineProperty(i, l, {
                        enumerable: !0,
                        get: () => e.isRenderingNewLayout(e.name) ? o[l] : r[l]
                    })
                }
                fn(Nn, Gt(i))
            }
            return () => !n || typeof n == "string" && !(n in ln) ? t.slots.default?.() : Te(Pw, {
                key: n,
                layoutProps: e.layoutProps,
                name: n
            }, t.slots)
        }
    }),
    Nw = (e, t) => {
        const n = e.__vccOpts || e;
        for (const [r, s] of t) n[r] = s;
        return n
    },
    xw = wv(ww),
    Mw = {};

function Dw(e, t) {
    const n = xw,
        r = Rw,
        s = Iw;
    return ut(), xt(s, null, {
        default: ji(() => [Re(n), Re(r)]),
        _: 1
    })
}
const Fw = Nw(Mw, [
        ["render", Dw]
    ]),
    $w = {
        __name: "nuxt-error-page",
        props: {
            error: Object
        },
        setup(e) {
            const n = e.error,
                r = Number(n.statusCode || 500),
                s = r === 404,
                o = n.statusMessage ?? (s ? "Page Not Found" : "Internal Server Error"),
                i = n.message || n.toString(),
                a = void 0,
                c = s ? Go(() => J(() => import("./CytCVodW.js"), __vite__mapDeps([18, 3, 19]), import.meta.url)) : Go(() => J(() => import("./Bt4aPmit.js"), __vite__mapDeps([20, 21]), import.meta.url));
            return (f, d) => (ut(), xt(ye(c), Hd(Wu({
                statusCode: ye(r),
                statusMessage: ye(o),
                description: ye(i),
                stack: ye(a)
            })), null, 16))
        }
    },
    Hw = {
        key: 0
    },
    Tc = {
        __name: "nuxt-root",
        setup(e) {
            const t = () => null,
                n = oe(),
                r = n.deferHydration();
            if (n.isHydrating) {
                const u = n.hooks.hookOnce("app:error", r);
                it().beforeEach(u)
            }
            const s = !1;
            fn(Nn, Vr()), n.hooks.callHookWith(u => u.map(c => c()), "vue:setup");
            const o = no(),
                i = !1,
                a = /bot\b|chrome-lighthouse|facebookexternalhit|google\b/i;
            _u((u, c, f) => {
                if (n.hooks.callHook("vue:error", u, c, f).catch(d => console.error("[nuxt] Error in `vue:error` hook", d)), a.test(navigator.userAgent)) return n.hooks.callHook("app:error", u), console.error(`[nuxt] Not rendering error page for bot with user agent \`${navigator.userAgent}\`:`, u), !1;
                if (_f(u) && (u.fatal || u.unhandled)) return n.runWithContext(() => Rn(u)), !1
            });
            const l = !1;
            return (u, c) => (ut(), xt(Xi, {
                onResolve: ye(r)
            }, {
                default: ji(() => [ye(i) ? (ut(), Eh("div", Hw)) : ye(o) ? (ut(), xt(ye($w), {
                    key: 1,
                    error: ye(o)
                }, null, 8, ["error"])) : ye(l) ? (ut(), xt(ye(t), {
                    key: 2,
                    context: ye(l)
                }, null, 8, ["context"])) : ye(s) ? (ut(), xt(Wp(ye(s)), {
                    key: 3
                })) : (ut(), xt(ye(Fw), {
                    key: 4
                }))]),
                _: 1
            }, 8, ["onResolve"]))
        }
    };
let Lc;
{
    let e;
    Lc = async function() {
        if (e) return e;
        const n = !!(window.__NUXT__?.serverRendered ?? document.getElementById("__NUXT_DATA__")?.dataset.ssr === "true"),
            r = n ? fm(Tc) : um(Tc),
            s = Cg({
                vueApp: r
            });
        async function o(i) {
            await s.callHook("app:error", i), s.payload.error ||= Yn(i)
        }
        r.config.errorHandler = o, s.hook("app:suspense:resolve", () => {
            r.config.errorHandler === o && (r.config.errorHandler = void 0)
        }), !n && fl.id && s.hook("app:suspense:resolve", () => {
            document.getElementById(fl.id)?.remove()
        });
        try {
            await Lg(s, Ew)
        } catch (i) {
            o(i)
        }
        try {
            await s.hooks.callHook("app:created", r), await s.hooks.callHook("app:beforeMount", r), r.mount(bg), await s.hooks.callHook("app:mounted", r), await On()
        } catch (i) {
            o(i)
        }
        return r
    }, e = Lc().catch(t => {
        throw console.error("Error while mounting app:", t), t
    })
}
export {
    Qw as $, On as A, Ww as B, Bs as C, Uw as D, dw as E, Fe as F, Wi as G, n0 as H, Cd as I, lw as J, Dr as K, Sd as L, Vr as M, yw as N, Gw as O, Ki as P, jw as Q, Yw as R, mt as S, Vw as T, $h as U, In as V, Se as W, zs as X, My as Y, Xw as Z, Nw as _, Bu as a, uw as a0, Yn as a1, Ad as a2, Td as a3, ma as a4, oe as a5, $r as a6, hs as a7, Te as a8, zw as a9, hw as aa, Kw as ab, it as ac, fi as ad, Hl as ae, r0 as af, Bw as ag, Zi as ah, Mg as ai, Uy as aj, gn as ak, nr as al, to as am, oi as an, Ir as ao, Zw as ap, Vl as aq, e0 as ar, Zc as as, en as at, Hp as au, $e as av, o0 as aw, Bo as ax, t0 as ay, Pc as az, Re as b, Eh as c, Ku as d, ft as e, be as f, fp as g, ye as h, gw as i, cw as j, mw as k, pw as l, Ie as m, Ld as n, ut as o, bt as p, Qn as q, ar as r, hn as s, Bd as t, av as u, jr as v, ji as w, xt as x, qw as y, Jw as z
};