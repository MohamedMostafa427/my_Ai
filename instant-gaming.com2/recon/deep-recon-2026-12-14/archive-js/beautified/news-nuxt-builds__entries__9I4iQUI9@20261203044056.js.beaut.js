const __vite__mapDeps = (i, m = __vite__mapDeps, d = (m.f || (m.f = ["./zBo8f7oZ.js", "./B0BJBb9y.js", "./Bz8yU5al.js", "./DXb2zgSG.js", "./DSxfzGzR.js", "./D09TRy2m.js", "./DKXZ0Tmo.js", "./DeRZWLsq.js", "./Bodlgl2W.js", "./BhuynIs2.js", "./CUxUMl8_.js", "./qCiR3Eb8.js", "./jQmijgDn.js", "./BlixWHoj.js", "./D0vM_ARq.js", "./BHGGKQUh.js", "./DV49py_o.js", "./C828Nsyb.js", "./Blcw7un4.js", "./1d95YD_Z.js", "./DyuMXHGB.js", "./error-404.Bb87HomL.css", "./01Oi3RZd.js", "./error-500.Bwd7zAaE.css"]))) => i.map(i => d[i]);
import {
    $ as e,
    A as t,
    At as n,
    B as r,
    Ct as i,
    Dt as a,
    E as o,
    Et as s,
    G as c,
    I as l,
    J as u,
    K as d,
    N as f,
    Ot as p,
    Pt as m,
    Q as h,
    R as g,
    St as _,
    T as v,
    Tt as y,
    X as b,
    Y as x,
    _ as S,
    a as C,
    an as w,
    b as T,
    c as E,
    cn as D,
    ct as O,
    d as ee,
    et as te,
    f as ne,
    g as k,
    gt as re,
    h as A,
    ht as ie,
    i as ae,
    it as oe,
    j,
    k as se,
    l as ce,
    lt as M,
    m as le,
    mt as ue,
    nn as de,
    o as fe,
    on as pe,
    ot as me,
    p as he,
    q as N,
    r as ge,
    s as _e,
    sn as ve,
    st as ye,
    t as be,
    tt as xe,
    u as Se,
    ut as Ce,
    v as we,
    vt as Te,
    w as Ee,
    wt as P,
    x as De,
    xt as Oe,
    z as ke
} from "./Bz8yU5al.js";
import {
    $ as Ae,
    A as je,
    At as Me,
    B as Ne,
    C as Pe,
    Ct as Fe,
    Dt as Ie,
    E as Le,
    Et as Re,
    F as ze,
    G as Be,
    H as Ve,
    I as He,
    J as Ue,
    K as We,
    L as F,
    M as Ge,
    Mt as Ke,
    N as qe,
    Nt as Je,
    O as Ye,
    Ot as Xe,
    P as Ze,
    Q as Qe,
    R as $e,
    S as et,
    T as tt,
    Tt as nt,
    U as rt,
    V as it,
    W as at,
    X as ot,
    Y as st,
    Z as ct,
    _ as lt,
    _t as ut,
    a as dt,
    at as ft,
    b as pt,
    bt as mt,
    ct as ht,
    d as gt,
    dt as _t,
    et as vt,
    f as yt,
    ft as bt,
    g as xt,
    h as St,
    ht as Ct,
    i as wt,
    it as Tt,
    j as Et,
    k as Dt,
    kt as Ot,
    l as I,
    lt as L,
    m as kt,
    mt as At,
    n as jt,
    nt as Mt,
    ot as Nt,
    p as Pt,
    pt as Ft,
    q as It,
    r as Lt,
    rt as Rt,
    s as zt,
    st as Bt,
    t as Vt,
    tt as Ht,
    u as Ut,
    ut as Wt,
    v as Gt,
    vt as Kt,
    w as qt,
    wt as Jt,
    x as Yt,
    y as Xt,
    yt as Zt,
    z as Qt
} from "./DSxfzGzR.js";
import {
    $ as $t,
    A as en,
    B as R,
    C as tn,
    D as nn,
    E as rn,
    F as an,
    G as on,
    H as z,
    I as sn,
    J as B,
    K as V,
    L as cn,
    M as ln,
    N as H,
    O as un,
    P as U,
    Q as W,
    R as dn,
    S as fn,
    T as pn,
    U as G,
    V as mn,
    W as hn,
    X as gn,
    Y as K,
    Z as _n,
    _ as vn,
    a as yn,
    at as bn,
    b as xn,
    c as Sn,
    ct as Cn,
    d as wn,
    dt as Tn,
    et as En,
    f as Dn,
    ft as On,
    g as kn,
    h as An,
    it as jn,
    k as Mn,
    l as Nn,
    lt as Pn,
    m as Fn,
    mt as In,
    n as Ln,
    nt as Rn,
    o as zn,
    ot as Bn,
    p as Vn,
    pt as Hn,
    q,
    r as Un,
    rt as Wn,
    s as Gn,
    st as Kn,
    t as qn,
    tt as Jn,
    u as Yn,
    ut as Xn,
    v as Zn,
    w as Qn,
    x as $n,
    y as er,
    z as tr
} from "./DXb2zgSG.js";
(function() {
    let e = document.createElement(`link`).relList;
    if (e && e.supports && e.supports(`modulepreload`)) return;
    for (let e of document.querySelectorAll(`link[rel="modulepreload"]`)) n(e);
    new MutationObserver(e => {
        for (let t of e)
            if (t.type === `childList`)
                for (let e of t.addedNodes) e.tagName === `LINK` && e.rel === `modulepreload` && n(e)
    }).observe(document, {
        childList: !0,
        subtree: !0
    });

    function t(e) {
        let t = {};
        return e.integrity && (t.integrity = e.integrity), e.referrerPolicy && (t.referrerPolicy = e.referrerPolicy), t.credentials = e.crossOrigin === `use-credentials` ? `include` : e.crossOrigin === `anonymous` ? `omit` : `same-origin`, t
    }

    function n(e) {
        if (e.ep) return;
        e.ep = !0;
        let n = t(e);
        fetch(e.href, n)
    }
})(), `global` in globalThis || (globalThis.global = globalThis);

function nr(e, t) {
    t.push(we), e.vueApp.use(t);
    let n = !0,
        r = () => {
            n = !1, t.render()
        };
    t.hooks?.hook(`dom:beforeRender`, e => {
        e.shouldRender = !n
    }), e.hooks.hook(`page:start`, () => {
        n = !0
    }), e.hooks.hook(`page:finish`, () => {
        e.isHydrating || r()
    }), e.hooks.hook(`app:error`, r), e.hooks.hook(`app:suspense:resolve`, r);
    let i = t.push.bind(t);
    t.push = ((t, n) => {
        let r = i(t, n),
            a = r.dispose.bind(r);
        return r.dispose = () => {
            let t = e[`~transitionPromise`];
            t ? t.finally(a) : a()
        }, r
    })
}

function rr(e, t) {
    if (typeof t == `function` && t.key && e.plugins.has(t.key)) return;
    let n = typeof t == `function` ? t(e) : t,
        r = n.key || String(e.plugins.size + 1);
    if (!e.plugins.get(r)) {
        e.plugins.set(r, n);
        for (let t in n.hooks || {}) e.hooks?.hook(t, n.hooks[t])
    }
}

function ir(e, t = {}) {
    let n = !t.document,
        r = new Map,
        i = {
            _entryCount: 1,
            _h: 0,
            plugins: new Map,
            resolvedOptions: t,
            ssr: n,
            entries: r,
            hooks: void 0,
            render: () => e(i),
            use: e => rr(i, e),
            push(e, t) {
                let a = t?._index ?? i._entryCount++,
                    o = t ? {
                        ...t
                    } : {};
                delete o.head, delete o.onRendered, delete o._index;
                let s = {
                    _i: a,
                    input: e,
                    options: o
                };
                return r.set(a, s), {
                    _i: a,
                    dispose() {
                        r.delete(a)
                    },
                    patch(e) {
                        n ? (s.input = e, delete s._tags) : s._pending = e, r.has(a) || r.set(a, s)
                    }
                }
            }
        };
    return t.init?.forEach(e => e && i.push(e)), i
}

function ar(e, t, n) {
    let r = e.push,
        i = e;
    i.ssr = !1, i.hooks = t, i.dirty = !!i.dirty, i.use = e => rr(i, e), i.render = () => n(i);

    function a() {
        t.callHook(`entries:updated`, i), i._b || i.render()
    }
    return i.invalidate = () => {
        for (let e of i.entries.values()) delete e._tags;
        i.dirty = !0, a()
    }, i.push = (n, o) => {
        let s = o?.onRendered ? t.hook(`dom:rendered`, o.onRendered) : void 0,
            c = r(n, o),
            l = e.entries.get(c._i);
        return l && (l._o = n), i.dirty = !0, a(), {
            _i: c._i,
            patch(e) {
                c.patch(e), i.dirty = !0, a()
            },
            dispose() {
                s?.(), e.entries.has(c._i) && (c.dispose(), i.invalidate())
            }
        }
    }, i
}
var or = /\s+/;

function sr(e = {}) {
    return t => ur(t, e)
}

function cr(e) {
    for (let t of e.entries.values())
        if (t._pending !== void 0) return !0;
    return !1
}

function lr(e, t) {
    let n = {
        _d: t,
        _t: t.title,
        _e: new Map([
            [`htmlAttrs`, t.documentElement],
            [`bodyAttrs`, t.body]
        ]),
        _p: {},
        _s: {},
        _l: new Map
    };
    for (let t of e.entries.values())
        if (t._o !== void 0) {
            let e = t._o;
            for (let t of [`bodyAttrs`, `htmlAttrs`]) {
                let r = e[t]?.class;
                if (typeof r == `string`) {
                    let e = n._e.get(t);
                    for (let i of r.split(or)) i && (n._p[`${t}:attr:class:${i}`] = () => e.classList.remove(i))
                }
            }
        } return n
}

function ur(e, t = {}) {
    let n = t.document || e.resolvedOptions.document,
        r = e._dom;
    if (!n || e._du || r && r._d === n && !e.dirty && !cr(e)) return !1;
    let i = n.defaultView;
    e._du = !0;
    let a = !1;
    try {
        let o = function(e, t, n) {
                d._s[e] = !n && f[e] || t, delete f[e]
            },
            s = function(e, t, n, r, i, a) {
                let s = `${e}:event:${t}`,
                    c = d._l.get(s);
                if (c && c[0] === a && c[1] === n && c[2] === r) {
                    o(s, c[4]);
                    return
                }
                c?.[4]();
                let l = `data-${t}`,
                    u = (e => r.call(i, e)),
                    f = () => {
                        a.removeEventListener(n, u), i.getAttribute(l) === `` && i.removeAttribute(l), d._l.get(s)?.[3] === u && d._l.delete(s)
                    };
                a.addEventListener(n, u), d._l.set(s, [a, n, r, u, f]), i.setAttribute(l, ``), o(s, f, !0)
            },
            c = function({
                id: e,
                $el: t,
                tag: n
            }) {
                if (d._e.set(e, t), !n.tag.endsWith(`Attrs`)) {
                    let r = n.textContent;
                    r != null && r !== `` && (r !== t.textContent && (t.textContent = r), o(`${e}:text`, () => {
                        t.textContent === r && (t.textContent = ``)
                    }, !0));
                    let i = n.innerHTML;
                    i != null && i !== `` && (i !== t.innerHTML && (t.innerHTML = i), o(`${e}:html`, () => {
                        t.innerHTML === i && (t.innerHTML = ``)
                    }, !0));
                    let a = `${e}:el`;
                    o(a, f[a] || (() => {
                        t?.remove(), d._e.delete(e)
                    }))
                }
                for (let r in n.props) {
                    let a = n.props[r];
                    if (r[0] === `o` && r[1] === `n` && typeof a == `function`) {
                        let o = r.slice(2);
                        t?.dataset?.[`${r}fired`] && a.call(t, new((i?.Event) || Event)(o)), s(e, r, o, a, t, n.tag === `bodyAttrs` && i ? i : t);
                        continue
                    }
                    let c = `${e}:attr:${r}`;
                    if (r === `class` && a)
                        for (let e of a) {
                            let n = `${c}:${e}`;
                            o(n, f[n] || (() => t.classList.remove(e))), t.classList.contains(e) || t.classList.add(e)
                        } else if (r === `style` && a)
                            for (let [e, n] of a) {
                                let r = `${c}:${e}`;
                                o(r, f[r] || (() => t.style.removeProperty(e))), t.style.setProperty(e, n)
                            } else a !== !1 && a !== null && (t.getAttribute(r) !== a && t.setAttribute(r, a === !0 ? `` : String(a)), o(c, f[c] || (() => t.removeAttribute(r))))
                }
            },
            l = {
                shouldRender: !0,
                tags: []
            };
        if (ce(e, `dom:beforeRender`, l), !l.shouldRender) return !1;
        let u = r;
        if (u?._d !== n) {
            if (u) {
                for (let e in u._s) u._s[e]();
                for (let e in u._p) u._p[e]();
                u._s = u._p = {}, u._e.clear(), u._l.clear()
            }
            u = void 0
        }
        u ? u._p = u._s : u = lr(e, n), u._s = {};
        let d = u,
            f = d._p,
            p = [],
            m = {};
        e.dirty = !1;
        let h = E(e, t.tagWeight ? {
                tagWeight: t.tagWeight
            } : void 0),
            g = [],
            _ = {};
        for (let e of h) {
            let t = _[e._d] || 0,
                r = (t ? `${e._d}:${t}` : e._d) || e._h,
                i = {
                    tag: e,
                    id: r,
                    shouldRender: !0
                };
            if (e.tag === `meta` && e._d && fe(e._d) && (_[e._d] = t + 1), g.push(i), e.tag === `title`) {
                n.title = e.textContent, o(`title:`, () => n.title = d._t);
                continue
            }
            i.$el = d._e.get(r), i.$el ? c(i) : ee.has(e.tag) && p.push(i)
        }
        if (p.length) {
            let e = new Set(d._e.values());
            for (let t of [...n.body.children, ...n.head.children]) {
                let n = t.tagName.toLowerCase();
                if (!ee.has(n) || e.has(t)) continue;
                let r = {
                    innerHTML: t.innerHTML
                };
                for (let e of t.getAttributeNames()) r[e] = t.getAttribute(e);
                let i = _e({
                    tag: n,
                    props: {}
                }, r);
                i.key = t.getAttribute(`data-hid`) || void 0;
                let a = ae(i) || C(i),
                    o = a,
                    s = 1;
                for (; d._e.has(o);) o = `${a}:${s++}`;
                d._e.set(o, t)
            }
        }
        for (let e of p) {
            let t = d._e.get(e.id);
            e.$el = t || n.createElement(e.tag.tag), c(e), t || (m[e.tag.tagPosition || `head`] ??= n.createDocumentFragment()).appendChild(e.$el)
        }
        m.head && n.head.appendChild(m.head), m.bodyOpen && n.body.insertBefore(m.bodyOpen, n.body.firstChild), m.bodyClose && n.body.appendChild(m.bodyClose);
        for (let e in f) f[e]();
        e._dom = d, a = !0, ce(e, `dom:rendered`, {
            renders: g
        })
    } catch (t) {
        throw e.dirty = !0, t
    } finally {
        e._du = !1
    }
    return a && (e.dirty || cr(e)) && ur(e, t), a
}
var dr = e => typeof e.tagPriority == `number` ? e.tagPriority : 100 + (ne[e.tagPriority] || 0);

function fr(e = {}) {
    e.document = e.document || (typeof window < `u` ? document : void 0);
    let t = e.render || sr({
            document: e.document
        }),
        n = ar(ir(t, {
            document: e.document,
            propResolvers: e.propResolvers,
            _tagWeight: dr,
            init: []
        }), Se(e.hooks), t);
    return e.plugins?.forEach(e => n.use(e)), e.init?.forEach(e => e && n.push(e)), n
}

function pr(e, t) {
    return t && typeof e == `function` && (e.key = t), e
}
var mr = /\\/g,
    hr = /</g,
    gr = /"/g,
    _r = /%\w+(?:\.\w+)?/g,
    vr = `%separator`;

function yr(e, t, n = !1) {
    let r;
    if (t === `s` || t === `pageTitle`) r = e.pageTitle;
    else if (t.includes(`.`)) {
        let n = t.indexOf(`.`);
        r = e[t.substring(0, n)]?.[t.substring(n + 1)]
    } else r = e[t];
    if (r !== void 0) return n ? (r || ``).replace(mr, `\\\\`).replace(hr, `\\u003C`).replace(gr, `\\"`) : r || ``
}

function br(e, t, n, r = !1) {
    if (typeof e != `string` || !e.includes(`%`)) return e;
    let i = e;
    try {
        i = decodeURI(e)
    } catch {}
    let a = i.match(_r);
    if (!a) return e;
    let o = e.includes(vr);
    return e = e.replace(_r, e => {
        if (e === vr || !a.includes(e)) return e;
        let n = yr(t, e.slice(1), r);
        return n === void 0 ? e : n
    }).trim(), o && (e = e.split(vr).map(e => e.trim()).filter(e => e !== ``).join(n ? ` ${n} ` : ` `)), e
}
var xr = (e, t) => e._w === t._w ? e._p - t._p : e._w - t._w,
    Sr = e => e.includes(`:key`) ? e : e.split(`:`).join(`:key:`),
    Cr = pr({
        key: `aliasSorting`,
        hooks: {
            "tags:resolve": e => {
                let t = !1;
                for (let n of e.tags) {
                    let r = n.tagPriority;
                    if (!r) continue;
                    let i = String(r);
                    if (i.startsWith(`before:`)) {
                        let r = Sr(i.slice(7)),
                            a = e.tagMap.get(r);
                        a && (typeof a.tagPriority == `number` && (n.tagPriority = a.tagPriority), n._p = a._p - 1, t = !0)
                    } else if (i.startsWith(`after:`)) {
                        let r = Sr(i.slice(6)),
                            a = e.tagMap.get(r);
                        a && (typeof a.tagPriority == `number` && (n.tagPriority = a.tagPriority), n._p = a._p + 1, t = !0)
                    }
                }
                t && (e.tags = e.tags.sort(xr))
            }
        }
    }),
    wr = pr({
        key: `deprecations`,
        hooks: {
            "entries:normalize": ({
                tags: e
            }) => {
                for (let t of e) t.props.children && (t.innerHTML = t.props.children, delete t.props.children), t.props.hid && (t.key = t.props.hid, delete t.props.hid), t.props.vmid && (t.key = t.props.vmid, delete t.props.vmid), `body` in t.props && (t.props.body && (t.tagPosition = `bodyClose`), delete t.props.body), t.props.renderPriority != null && (t.tagPriority = t.props.renderPriority, delete t.props.renderPriority)
            }
        }
    });

function Tr(e) {
    return typeof e?.then == `function`
}
var Er = 256;

function Dr(e, t) {
    if (t === e.length) return;
    if (t === Er) {
        let n = Array(e.length),
            r = !1;
        for (; t < e.length; t++) {
            let i = kr(e[t]);
            n[t] = i, r ||= Tr(i)
        }
        return r ? n : void 0
    }
    let n = kr(e[t]);
    if (Tr(n)) {
        let r = Array(e.length);
        r[t] = n;
        for (let n = t + 1; n < e.length; n++) r[n] = kr(e[n]);
        return r
    }
    let r = Dr(e, t + 1);
    return r && (r[t] = n), r
}

function Or(e, t, n) {
    if (n === t.length) return;
    if (n === Er) {
        let r = Array(t.length),
            i = !1;
        for (; n < t.length; n++) {
            let a = kr(e[t[n]]);
            r[n] = a, i ||= Tr(a)
        }
        return i ? r : void 0
    }
    let r = kr(e[t[n]]);
    if (Tr(r)) {
        let i = Array(t.length);
        i[n] = r;
        for (let r = n + 1; r < t.length; r++) i[r] = kr(e[t[r]]);
        return i
    }
    let i = Or(e, t, n + 1);
    return i && (i[n] = r), i
}

function kr(e) {
    if (typeof e == `function`) return e;
    if (Tr(e)) return Promise.resolve(e).then(kr);
    if (Array.isArray(e)) {
        let t = Dr(e, 0);
        return t ? Promise.all(t) : e
    }
    if (e?.constructor === Object) {
        let t = Object.keys(e),
            n = Or(e, t, 0);
        if (n) return Promise.all(n).then(e => Object.fromEntries(t.map((t, n) => [t, e[n]])))
    }
    return e
}
var Ar = pr(e => {
        let t = new WeakMap;
        return {
            key: `promises`,
            hooks: {
                "entries:resolve": n => {
                    for (let r = n.entries.length - 1; r >= 0; r--) {
                        let i = n.entries[r],
                            a = i.input;
                        if (t.get(i) === a) {
                            n.entries.splice(r, 1);
                            continue
                        }
                        let o = kr(a);
                        if (!Tr(o)) {
                            t.delete(i);
                            continue
                        }
                        t.set(i, a), n.entries.splice(r, 1), Promise.resolve(o).then(n => {
                            t.get(i) === a && (t.delete(i), i.input = n, delete i._tags, e.invalidate?.())
                        }, () => {
                            t.get(i) === a && t.delete(i)
                        })
                    }
                }
            }
        }
    }, `promises`),
    jr = {
        meta: `content`,
        link: `href`,
        htmlAttrs: `lang`
    },
    Mr = [`innerHTML`, `textContent`];

function Nr(e, t, n, r = !1) {
    return typeof e == `string` && e.includes(`%`) ? br(e, t, n, r) : e
}
var Pr = pr(e => ({
    key: `template-params`,
    hooks: {
        "tags:resolve": ({
            tagMap: t,
            tags: n
        }) => {
            let r = t.get(`templateParams`)?.props || {},
                i = r.separator || `|`;
            delete r.separator, r.pageTitle = Nr(r.pageTitle || e._title || ``, r, i);
            for (let e of n) {
                if (e.processTemplateParams === !1) continue;
                let t = jr[e.tag];
                if (t && typeof e.props[t] == `string`) e.props[t] = Nr(e.props[t], r, i);
                else if (e.processTemplateParams || e.tag === `titleTemplate` || e.tag === `title`)
                    for (let t of Mr) typeof e[t] == `string` && (e[t] = Nr(e[t], r, i, e.tag === `script` && typeof e.props.type == `string` && e.props.type.endsWith(`json`)))
            }
            e._templateParams = r, e._separator = i
        },
        "tags:afterResolve": ({
            tagMap: t
        }) => {
            let n = t.get(`title`);
            n?.textContent && n.processTemplateParams !== !1 && (n.textContent = Nr(n.textContent, e._templateParams, e._separator))
        }
    }
}), `template-params`);

function Fr(e = {}) {
    let t = sr(),
        n, r = 0;
    return n = fr({
        render: () => {
            let e = ++r;
            setTimeout(() => {
                e === r && t(n)
            }, 0)
        },
        ...e
    }), n.install = ge(n), n
}
var Ir = {
        disableDefaults: !0,
        plugins: [wr, Ar, Pr, Cr]
    },
    Lr = A({
        name: `nuxt:head`,
        enforce: `pre`,
        setup(e) {
            nr(e, Fr(Ir))
        }
    }),
    Rr = /(:\w+)\([^)]+\)/g,
    zr = /(:\w+)[?+*]/g,
    Br = /:\w+/g,
    Vr = (e, t) => t.path.replace(Rr, `$1`).replace(zr, `$1`).replace(Br, t => e.params[t.slice(1)]?.toString() || ``),
    Hr = (e, t) => {
        let n = e.route.matched.find(t => t.components?.default === e.Component.type),
            r = t ?? n?.meta.key ?? (n && Vr(e.route, n));
        return typeof r == `function` ? r(e.route) : r
    },
    Ur = (e, n) => ({
        default: () => e ? b(t, e === !0 ? {} : e, n) : n
    });

function Wr(e) {
    return Array.isArray(e) ? e : [e]
}
var Gr = () => location.protocol + `//` + location.host;

function Kr(e, t) {
    let {
        pathname: n,
        search: r,
        hash: i
    } = t, a = e.indexOf(`#`);
    if (a > -1) {
        let t = i.includes(e.slice(a)) ? e.slice(a).length : 1,
            n = i.slice(t);
        return n[0] !== `/` && (n = `/` + n), Ze(n, ``)
    }
    return Ze(n, e) + r + i
}

function qr(e, t, n, r) {
    let i = [],
        a = [],
        o = null,
        s = ({
            state: a
        }) => {
            let s = Kr(e, location),
                c = n.value,
                l = t.value,
                u = 0;
            if (a) {
                if (n.value = s, t.value = a, o && o === c) {
                    o = null;
                    return
                }
                u = l ? a.position - l.position : 0
            } else r(s);
            i.forEach(e => {
                e(n.value, c, {
                    delta: u,
                    type: `pop`,
                    direction: u ? u > 0 ? `forward` : `back` : ``
                })
            })
        };

    function c() {
        o = n.value
    }

    function l(e) {
        i.push(e);
        let t = () => {
            let t = i.indexOf(e);
            t > -1 && i.splice(t, 1)
        };
        return a.push(t), t
    }

    function u() {
        let {
            history: e
        } = window;
        e.state && e.replaceState(F({}, e.state, {
            scroll: Ut()
        }), ``)
    }

    function d() {
        for (let e of a) e();
        a = [], window.removeEventListener(`popstate`, s), window.removeEventListener(`pagehide`, u)
    }
    return window.addEventListener(`popstate`, s), window.addEventListener(`pagehide`, u), {
        pauseListeners: c,
        listen: l,
        destroy: d
    }
}

function Jr(e, t, n, r = !1) {
    return {
        back: e,
        current: t,
        forward: n,
        replaced: r,
        position: window.history.length,
        scroll: null
    }
}

function Yr(e) {
    let {
        history: t,
        location: n
    } = window, r = {
        value: Kr(e, n)
    }, i = {
        value: t.state
    };
    i.value || a(r.value, {
        back: null,
        current: r.value,
        forward: null,
        position: t.length - 1,
        replaced: !0,
        scroll: null
    }, !0);

    function a(r, a, o) {
        let s = e.indexOf(`#`),
            c = s > -1 ? (n.host && document.querySelector(`base`) ? e : e.slice(s)) + r : Gr() + e + r;
        try {
            t[o ? `replaceState` : `pushState`](a, ``, c), i.value = a
        } catch (e) {
            console.error(e), n[o ? `replace` : `assign`](c)
        }
    }

    function o(e, n) {
        a(e, F({}, t.state, Jr(i.value.back, e, i.value.forward, !0), n, {
            position: i.value.position
        }), !0), r.value = e
    }

    function s(e, n) {
        let o = F({}, i.value, t.state, {
            forward: e,
            scroll: Ut()
        });
        a(o.current, o, !0), a(e, F({}, Jr(r.value, e, null), {
            position: o.position + 1
        }, n), !1), r.value = e
    }
    return {
        location: r,
        state: i,
        push: s,
        replace: o
    }
}

function Xr(e) {
    e = tt(e);
    let t = Yr(e),
        n = qr(e, t.state, t.location, t.replace);

    function r(e, t = !0) {
        t || n.pauseListeners(), history.go(e)
    }
    let i = F({
        location: ``,
        base: e,
        go: r,
        createHref: gt.bind(null, e)
    }, t, n);
    return Object.defineProperty(i, "location", {
        enumerable: !0,
        get: () => t.location.value
    }), Object.defineProperty(i, "state", {
        enumerable: !0,
        get: () => t.state.value
    }), i
}
var Zr = {
        type: 0,
        value: ``
    },
    Qr = /[a-zA-Z0-9_]/;

function $r(e) {
    if (!e) return [
        []
    ];
    if (e === `/`) return [
        [Zr]
    ];
    if (!Qt(e)) throw Error(`Invalid path "${e}"`);

    function t(e) {
        throw Error(`ERR (${n})/"${l}": ${e}`)
    }
    let n = 0,
        r = n,
        i = [],
        a;

    function o() {
        a && i.push(a), a = []
    }
    let s = 0,
        c, l = ``,
        u = ``;

    function d() {
        l &&= (n === 0 ? a.push({
            type: 0,
            value: l
        }) : n === 1 || n === 2 || n === 3 ? (a.length > 1 && (c === `*` || c === `+`) && t(`A repeatable param (${l}) must be alone in its segment. eg: '/:ids+.`), a.push({
            type: 1,
            value: l,
            regexp: u,
            repeatable: c === `*` || c === `+`,
            optional: c === `*` || c === `?`
        })) : t(`Invalid state to consume buffer`), ``)
    }

    function f() {
        l += c
    }
    for (; s < e.length;) switch (c = e[s++], n) {
        case 0:
            c === `\\` ? (r = n, n = 4) : c === `/` ? (l && d(), o()) : c === `:` ? (d(), n = 1) : f();
            break;
        case 4:
            f(), n = r;
            break;
        case 1:
            c === `(` ? n = 2 : Qr.test(c) ? f() : (d(), n = 0, c !== `*` && c !== `?` && c !== `+` && s--);
            break;
        case 2:
            c === `)` ? u[u.length - 1] == `\\` ? u = u.slice(0, -1) + c : n = 3 : u += c;
            break;
        case 3:
            d(), n = 0, c !== `*` && c !== `?` && c !== `+` && s--, u = ``;
            break;
        default:
            t(`Unknown state`)
    }
    return n === 2 && t(`Unfinished custom RegExp for param "${l}"`), d(), o(), i
}
var ei = `[^/]+?`,
    ti = {
        sensitive: !1,
        strict: !1,
        start: !0,
        end: !0
    },
    ni = /[.+*?^${}()[\]/\\]/g;

function ri(e, t) {
    let n = F({}, ti, t),
        r = [],
        i = n.start ? `^` : ``,
        a = [];
    for (let t of e) {
        let e = t.length ? [] : [90];
        n.strict && !t.length && (i += `/`);
        for (let r = 0; r < t.length; r++) {
            let o = t[r],
                s = 40 + (n.sensitive ? .25 : 0);
            if (o.type === 0) r || (i += `/`), i += o.value.replace(ni, `\\$&`), s += 40;
            else if (o.type === 1) {
                let {
                    value: e,
                    repeatable: n,
                    optional: c,
                    regexp: l
                } = o;
                a.push({
                    name: e,
                    repeatable: n,
                    optional: c
                });
                let u = l || ei;
                if (u !== ei) {
                    s += 10;
                    try {
                        RegExp(`(${u})`)
                    } catch (t) {
                        throw Error(`Invalid custom RegExp for param "${e}" (${u}): ` + t.message)
                    }
                }
                let d = n ? `((?:${u})(?:/(?:${u}))*)` : `(${u})`;
                r || (d = c && t.length < 2 ? `(?:/${d})` : `/` + d), c && (d += `?`), i += d, s += 20, c && (s += -8), n && (s += -20), u === `.*` && (s += -50)
            }
            e.push(s)
        }
        r.push(e)
    }
    if (n.strict && n.end) {
        let e = r.length - 1;
        r[e][r[e].length - 1] += .7000000000000001
    }
    n.strict || (i += `/?`), n.end ? i += `$` : n.strict && !i.endsWith(`/`) && (i += `(?:/|$)`);
    let o = new RegExp(i, n.sensitive ? `` : `i`);

    function s(e) {
        let t = e.match(o),
            n = {};
        if (!t) return null;
        for (let e = 1; e < t.length; e++) {
            let r = t[e] || ``,
                i = a[e - 1];
            n[i.name] = r && i.repeatable ? r.split(`/`) : r
        }
        return n
    }

    function c(t) {
        let n = ``,
            r = !1;
        for (let i of e) {
            (!r || !n.endsWith(`/`)) && (n += `/`), r = !1;
            for (let e of i)
                if (e.type === 0) n += e.value;
                else if (e.type === 1) {
                let {
                    value: a,
                    repeatable: o,
                    optional: s
                } = e, c = a in t ? t[a] : ``;
                if (Ne(c) && !o) throw Error(`Provided param "${a}" is an array but it is not repeatable (* or + modifiers)`);
                let l = Ne(c) ? c.join(`/`) : c;
                if (!l) {
                    if (s) i.length < 2 && (n.endsWith(`/`) ? n = n.slice(0, -1) : r = !0);
                    else throw Error(`Missing required param "${a}"`)
                }
                n += l
            }
        }
        return n || `/`
    }
    return {
        re: o,
        score: r,
        keys: a,
        parse: s,
        stringify: c
    }
}

function ii(e, t) {
    let n = 0;
    for (; n < e.length && n < t.length;) {
        let r = t[n] - e[n];
        if (r) return r;
        n++
    }
    return e.length < t.length ? e.length === 1 && e[0] === 80 ? -1 : 1 : e.length > t.length ? t.length === 1 && t[0] === 80 ? 1 : -1 : 0
}

function ai(e, t) {
    let n = 0,
        r = e.score,
        i = t.score;
    for (; n < r.length && n < i.length;) {
        let e = ii(r[n], i[n]);
        if (e) return e;
        n++
    }
    if (Math.abs(i.length - r.length) === 1) {
        if (oi(r)) return 1;
        if (oi(i)) return -1
    }
    return i.length - r.length
}

function oi(e) {
    let t = e[e.length - 1];
    return e.length > 0 && t[t.length - 1] < 0
}
var si = {
    strict: !1,
    end: !0,
    sensitive: !1
};

function ci(e, t, n) {
    let r = ri($r(e.path), n),
        i = F(r, {
            record: e,
            parent: t,
            children: [],
            alias: []
        });
    return t && !i.record.aliasOf == !t.record.aliasOf && t.children.push(i), i
}

function li(e, t) {
    let n = [],
        r = new Map;
    t = rt(si, t);

    function i(e) {
        return r.get(e)
    }

    function a(e, n, r) {
        let i = !r,
            s = di(e);
        s.aliasOf = r && r.record;
        let l = rt(t, e),
            u = [s];
        if (`alias` in e) {
            let t = typeof e.alias == `string` ? [e.alias] : e.alias;
            for (let e of t) u.push(di(F({}, s, {
                components: r ? r.record.components : s.components,
                path: e,
                aliasOf: r ? r.record : s
            })))
        }
        let d, f;
        for (let t of u) {
            let {
                path: u
            } = t;
            if (n && !Qt(u)) {
                let e = n.record.path,
                    r = e[e.length - 1] === `/` ? `` : `/`;
                t.path = n.record.path + (u && r + u)
            }
            if (d = ci(t, n, l), r ? r.alias.push(d) : (f ||= d, f !== d && f.alias.push(d), i && e.name && !pi(d) && o(e.name)), _i(d) && c(d), s.children) {
                let e = s.children;
                for (let t = 0; t < e.length; t++) a(e[t], d, r && r.children[t])
            }
            r ||= d
        }
        return f ? () => {
            o(f)
        } : at
    }

    function o(e) {
        if (Yt(e)) {
            let t = r.get(e);
            t && (r.delete(e), n.splice(n.indexOf(t), 1), t.children.forEach(o), t.alias.forEach(o))
        } else {
            let t = n.indexOf(e);
            t > -1 && (n.splice(t, 1), e.record.name && r.delete(e.record.name), e.children.forEach(o), e.alias.forEach(o))
        }
    }

    function s() {
        return n
    }

    function c(e) {
        let t = hi(e, n);
        n.splice(t, 0, e), e.record.name && !pi(e) && r.set(e.record.name, e)
    }

    function l(e, t) {
        let i, a = {},
            o, s;
        if (`name` in e && e.name) {
            if (i = r.get(e.name), !i) throw $e(1, {
                location: e
            });
            s = i.record.name, a = F(ui(t.params, i.keys.filter(e => !e.optional).concat(i.parent ? i.parent.keys.filter(e => e.optional) : []).map(e => e.name)), e.params && ui(e.params, i.keys.map(e => e.name))), o = i.stringify(a)
        } else if (e.path != null) o = e.path, i = n.find(e => e.re.test(o)), i && (a = i.parse(o), s = i.record.name, i.keys.forEach(e => {
            e.optional && !a[e.name] && delete a[e.name]
        }));
        else {
            if (i = t.name ? r.get(t.name) : n.find(e => e.re.test(t.path)), !i) throw $e(1, {
                location: e,
                currentLocation: t
            });
            s = i.record.name, a = F({}, t.params, e.params), o = i.stringify(a)
        }
        let c = [],
            l = i;
        for (; l;) c.unshift(l.record), l = l.parent;
        return {
            name: s,
            path: o,
            params: a,
            matched: c,
            meta: mi(c)
        }
    }
    e.forEach(e => a(e));

    function u() {
        n.length = 0, r.clear()
    }
    return {
        addRoute: a,
        resolve: l,
        removeRoute: o,
        clearRoutes: u,
        getRoutes: s,
        getRecordMatcher: i
    }
}

function ui(e, t) {
    let n = {};
    for (let r of t) r in e && (n[r] = e[r]);
    return n
}

function di(e) {
    let t = {
        path: e.path,
        redirect: e.redirect,
        name: e.name,
        meta: e.meta || {},
        aliasOf: e.aliasOf,
        beforeEnter: e.beforeEnter,
        props: fi(e),
        children: e.children || [],
        instances: {},
        leaveGuards: new Set,
        updateGuards: new Set,
        enterCallbacks: {},
        components: `components` in e ? e.components || null : e.component && {
            default: e.component
        }
    };
    return Object.defineProperty(t, "mods", {
        value: {}
    }), t
}

function fi(e) {
    let t = {},
        n = e.props || !1;
    if (`component` in e) t.default = n;
    else
        for (let r in e.components) t[r] = typeof n == `object` ? n[r] : n;
    return t
}

function pi(e) {
    for (; e;) {
        if (e.record.aliasOf) return !0;
        e = e.parent
    }
    return !1
}

function mi(e) {
    return e.reduce((e, t) => F(e, t.meta), {})
}

function hi(e, t) {
    let n = 0,
        r = t.length;
    for (; n !== r;) {
        let i = n + r >> 1;
        ai(e, t[i]) < 0 ? r = i : n = i + 1
    }
    let i = gi(e);
    return i && (r = t.lastIndexOf(i, r - 1)), r
}

function gi(e) {
    let t = e;
    for (; t = t.parent;)
        if (_i(t) && ai(e, t) === 0) return t
}

function _i({
    record: e
}) {
    return !!(e.name || e.components && Object.keys(e.components).length || e.redirect)
}

function vi(e) {
    let t = h(We),
        n = h(Be),
        r = l(() => {
            let n = m(e.to);
            return t.resolve(n)
        }),
        i = l(() => {
            let {
                matched: e
            } = r.value, {
                length: t
            } = e, i = e[t - 1], a = n.matched;
            if (!i || !a.length) return -1;
            let o = a.findIndex(qt.bind(null, i));
            if (o > -1) return o;
            let s = Ci(e[t - 2]);
            return t > 1 && Ci(i) === s && a[a.length - 1].path !== s ? a.findIndex(qt.bind(null, e[t - 2])) : o
        }),
        a = l(() => i.value > -1 && Si(n.params, r.value.params)),
        o = l(() => i.value > -1 && i.value === n.matched.length - 1 && Pe(n.params, r.value.params));

    function s(n = {}) {
        if (xi(n)) {
            let n = t[m(e.replace) ? `replace` : `push`](m(e.to)).catch(at);
            return e.viewTransition && typeof document < `u` && `startViewTransition` in document && document.startViewTransition(() => n), n
        }
        return Promise.resolve()
    }
    return {
        route: r,
        href: l(() => r.value.href),
        isActive: a,
        isExactActive: o,
        navigate: s
    }
}

function yi(e) {
    return e.length === 1 ? e[0] : e
}
var bi = N({
    name: `RouterLink`,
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
            default: `page`
        },
        viewTransition: Boolean
    },
    useLink: vi,
    setup(e, {
        slots: t
    }) {
        let n = s(vi(e)),
            {
                options: r
            } = h(We),
            i = l(() => ({
                [wi(e.activeClass, r.linkActiveClass, `router-link-active`)]: n.isActive,
                [wi(e.exactActiveClass, r.linkExactActiveClass, `router-link-exact-active`)]: n.isExactActive
            }));
        return () => {
            let r = t.default && yi(t.default(n));
            return e.custom ? r : b(`a`, {
                "aria-current": n.isExactActive ? e.ariaCurrentValue : null,
                href: n.href,
                onClick: n.navigate,
                class: i.value
            }, r)
        }
    }
});

function xi(e) {
    if (!(e.metaKey || e.altKey || e.ctrlKey || e.shiftKey) && !e.defaultPrevented && (e.button === void 0 || e.button === 0)) {
        if (e.currentTarget && e.currentTarget.getAttribute) {
            let t = e.currentTarget.getAttribute(`target`);
            if (/\b_blank\b/i.test(t)) return
        }
        return e.preventDefault && e.preventDefault(), !0
    }
}

function Si(e, t) {
    for (let n in t) {
        let r = t[n],
            i = e[n];
        if (Ne(r)) {
            if (!Ne(i) || i.length !== r.length || r.some((e, t) => e.valueOf() !== i[t].valueOf())) return !1
        } else if (r !== i) return !1
    }
    return !0
}

function Ci(e) {
    return e ? e.aliasOf ? e.aliasOf.path : e.path : ``
}
var wi = (e, t, n) => e ?? t ?? n,
    Ti = N({
        name: `RouterView`,
        inheritAttrs: !1,
        props: {
            name: {
                type: String,
                default: `default`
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
            let r = h(It),
                i = l(() => e.route || r.value),
                o = h(st, 0),
                s = l(() => {
                    let e = m(o),
                        {
                            matched: t
                        } = i.value,
                        n;
                    for (;
                        (n = t[e]) && !n.components;) e++;
                    return e
                }),
                c = l(() => i.value.matched[s.value]);
            Ce(st, l(() => s.value + 1)), Ce(Ve, c), Ce(It, i);
            let u = a();
            return re(() => [u.value, c.value, e.name], ([e, t, n], [r, i, a]) => {
                t && (t.instances[n] = e, i && i !== t && e && e === r && (t.leaveGuards.size || (t.leaveGuards = i.leaveGuards), t.updateGuards.size || (t.updateGuards = i.updateGuards))), e && t && (!i || !qt(t, i) || !r) && (t.enterCallbacks[n] || []).forEach(t => t(e))
            }, {
                flush: `post`
            }), () => {
                let r = i.value,
                    a = e.name,
                    o = c.value,
                    s = o && o.components[a];
                if (!s) return Ei(n.default, {
                    Component: s,
                    route: r
                });
                let l = o.props[a],
                    d = l ? l === !0 ? r.params : typeof l == `function` ? l(r) : l : null,
                    f = b(s, F({}, d, t, {
                        onVnodeUnmounted: e => {
                            e.component.isUnmounted && (o.instances[a] = null)
                        },
                        ref: u
                    }));
                return Ei(n.default, {
                    Component: f,
                    route: r
                }) || f
            }
        }
    });

function Ei(e, t) {
    if (!e) return null;
    let n = e(t);
    return n.length === 1 ? n[0] : n
}
var Di = Ti;

function Oi(e) {
    let t = li(e.routes, e),
        r = e.parseQuery || Ye,
        i = e.stringifyQuery || Ge,
        a = e.history,
        o = ze(),
        s = ze(),
        c = ze(),
        l = n(I),
        u = n(0),
        d = I;
    pt && e.scrollBehavior && `scrollRestoration` in history && (history.scrollRestoration = `manual`);
    let f = He.bind(null, e => `` + e),
        h = He.bind(null, kt),
        g = He.bind(null, yt);

    function _(e, n) {
        let r, i;
        Yt(e) ? (r = t.getRecordMatcher(e), i = n) : i = e;
        let a = t.addRoute(i, r);
        return u.value++, () => {
            a(), u.value++
        }
    }

    function v(e) {
        let n = t.getRecordMatcher(e);
        n && (t.removeRoute(n), u.value++)
    }

    function y() {
        t.clearRoutes(), u.value++
    }

    function b() {
        return t.getRoutes().map(e => e.record)
    }

    function x(e) {
        return !!t.getRecordMatcher(e)
    }

    function S(e, n) {
        if (u.value, typeof e == `string`) {
            n ||= e.startsWith(`/`) ? I : l.value;
            let i = Dt(r, e, n.path),
                o = t.resolve({
                    path: i.path
                }, n),
                s = a.createHref(i.fullPath);
            return F(i, o, {
                params: g(o.params),
                redirectedFrom: void 0,
                href: s
            })
        }
        n = F({}, n || (e.path != null && e.path.startsWith(`/`) && !(`name` in e && e.name) ? I : l.value));
        let o;
        if (e.path != null) o = F({}, e, {
            path: Dt(r, e.path, n.path).path
        });
        else {
            let t = F({}, e.params);
            for (let e in t) t[e] ?? delete t[e];
            o = F({}, e, {
                params: h(t)
            }), n.params = h(n.params)
        }
        let s = t.resolve(o, n),
            c = e.hash || ``;
        s.params = f(g(s.params));
        let d = qe(i, F({}, e, {
                hash: Pt(c),
                path: s.path
            })),
            p = a.createHref(d);
        return F({
            fullPath: d,
            hash: c,
            query: i === Ge ? Le(e.query) : e.query || {}
        }, s, {
            redirectedFrom: void 0,
            href: p
        })
    }

    function C(e) {
        return typeof e == `string` ? Dt(r, e, l.value.path) : F({}, e)
    }

    function w(e, t) {
        if (d !== e) return $e(8, {
            from: t,
            to: e
        })
    }

    function T(e) {
        return O(e)
    }

    function E(e) {
        return T(F(C(e), {
            replace: !0
        }))
    }

    function D(e, t) {
        let n = e.matched[e.matched.length - 1];
        if (n && n.redirect) {
            let {
                redirect: r
            } = n, i = typeof r == `function` ? r(e, t) : r;
            return typeof i == `string` && (i = i.includes(`?`) || i.includes(`#`) ? i = C(i) : {
                path: i
            }, i.params = {}), F({
                query: e.query,
                hash: e.hash,
                params: i.path == null ? e.params : {}
            }, i)
        }
    }

    function O(e, t) {
        let n = d = S(e),
            r = l.value,
            a = e.state,
            o = e.force,
            s = e.replace === !0,
            c = D(n, r);
        if (c) return O(F(C(c), {
            state: typeof c == `object` ? F({}, a, c.state) : a,
            force: o,
            replace: s
        }), t || n);
        let u = n;
        u.redirectedFrom = t;
        let f;
        return !o && et(i, r, n) && (f = $e(16, {
            to: u,
            from: r
        }), le(r, r, !0, !1)), (f ? Promise.resolve(f) : ne(u, r)).catch(e => it(e) ? it(e, 2) ? e : M(e) : se(e, u, r)).then(e => {
            if (e) {
                if (it(e, 2)) return O(F({
                    replace: s
                }, C(e.to), {
                    state: typeof e.to == `object` ? F({}, a, e.to.state) : a,
                    force: o
                }), t || u)
            } else e = re(u, r, !0, s, a);
            return k(u, r, e), e
        })
    }

    function ee(e, t) {
        let n = w(e, t);
        return n ? Promise.reject(n) : Promise.resolve()
    }

    function te(e) {
        let t = fe.values().next().value;
        return t && typeof t.runWithContext == `function` ? t.runWithContext(e) : e()
    }

    function ne(e, t) {
        let n, [r, i, a] = St(e, t);
        n = xt(r.reverse(), `beforeRouteLeave`, e, t);
        for (let i of r) i.leaveGuards.forEach(r => {
            n.push(Xt(r, e, t))
        });
        let c = ee.bind(null, e, t);
        return n.push(c), me(n).then(() => {
            n = [];
            for (let r of o.list()) n.push(Xt(r, e, t));
            return n.push(c), me(n)
        }).then(() => {
            n = xt(i, `beforeRouteUpdate`, e, t);
            for (let r of i) r.updateGuards.forEach(r => {
                n.push(Xt(r, e, t))
            });
            return n.push(c), me(n)
        }).then(() => {
            n = [];
            for (let r of a)
                if (r.beforeEnter) {
                    if (Ne(r.beforeEnter))
                        for (let i of r.beforeEnter) n.push(Xt(i, e, t));
                    else n.push(Xt(r.beforeEnter, e, t))
                } return n.push(c), me(n)
        }).then(() => (e.matched.forEach(e => e.enterCallbacks = {}), n = xt(a, `beforeRouteEnter`, e, t, te), n.push(c), me(n))).then(() => {
            n = [];
            for (let r of s.list()) n.push(Xt(r, e, t));
            return n.push(c), me(n)
        }).catch(e => it(e, 8) ? e : Promise.reject(e))
    }

    function k(e, t, n) {
        c.list().forEach(r => te(() => r(e, t, n)))
    }

    function re(e, t, n, r, i) {
        let o = w(e, t);
        if (o) return o;
        let s = t === I,
            c = pt ? history.state : {};
        n && (r || s ? a.replace(e.fullPath, F({
            scroll: s && c && c.scroll
        }, i)) : a.push(e.fullPath, i)), l.value = e, le(e, t, n, s), M()
    }
    let A;

    function ie() {
        A ||= a.listen((e, t, n) => {
            if (!pe.listening) return;
            let r = S(e),
                i = D(r, pe.currentRoute.value);
            if (i) {
                O(F(i, {
                    replace: !0,
                    force: !0
                }), r).catch(at);
                return
            }
            d = r;
            let o = l.value;
            pt && n.delta && je(Gt(o.fullPath, n.delta)), ne(r, o).catch(e => it(e, 12) ? e : it(e, 2) ? (O(F(C(e.to), {
                force: !0
            }), r).then(e => {
                it(e, 20) && !n.delta && n.type === `pop` && a.go(-1, !1)
            }).catch(at), Promise.reject()) : (n.delta && a.go(-n.delta, !1), se(e, r, o))).then(e => {
                e ||= re(r, o, !1), e && (n.delta && !it(e, 8) ? a.go(-n.delta, !1) : n.type === `pop` && it(e, 20) && a.go(-1, !1)), k(r, o, e)
            }).catch(at)
        })
    }
    let ae = ze(),
        oe = ze(),
        j;

    function se(e, t, n) {
        M(e);
        let r = oe.list();
        return r.length ? r.forEach(r => r(e, t, n)) : console.error(e), Promise.reject(e)
    }

    function ce() {
        return j && l.value !== I ? Promise.resolve() : new Promise((e, t) => {
            ae.add([e, t])
        })
    }

    function M(e) {
        return j || (j = !e, ie(), ae.list().forEach(([t, n]) => e ? n(e) : t()), ae.reset()), e
    }

    function le(t, n, r, i) {
        let {
            scrollBehavior: a
        } = e;
        if (!pt || !a) return Promise.resolve();
        let o = !r && lt(Gt(t.fullPath, 0)) || (i || !r) && history.state && history.state.scroll || null;
        return xe().then(() => a(t, n, o)).then(e => t === l.value && e && Et(e)).catch(e => t === l.value && se(e, t, n))
    }
    let ue = e => a.go(e),
        de, fe = new Set,
        pe = {
            currentRoute: l,
            listening: !0,
            addRoute: _,
            removeRoute: v,
            clearRoutes: y,
            hasRoute: x,
            getRoutes: b,
            resolve: S,
            options: e,
            push: T,
            replace: E,
            go: ue,
            back: () => ue(-1),
            forward: () => ue(1),
            beforeEach: o.add,
            beforeResolve: s.add,
            afterEach: c.add,
            onError: oe.add,
            isReady: ce,
            install(e) {
                e.component(`RouterLink`, bi), e.component(`RouterView`, Di), e.config.globalProperties.$router = pe, Object.defineProperty(e.config.globalProperties, "$route", {
                    enumerable: !0,
                    get: () => m(l)
                }), pt && !de && l.value === I && (de = !0, T(a.location).catch(e => {}));
                let t = {};
                for (let e in I) Object.defineProperty(t, e, {
                    get: () => l.value[e],
                    enumerable: !0
                });
                e.provide(We, pe), e.provide(Be, p(t)), e.provide(It, l);
                let n = e.unmount;
                fe.add(e), e.unmount = function() {
                    fe.delete(e), fe.size < 1 && (d = I, A && A(), A = null, l.value = I, de = !1, j = !1), n()
                }
            }
        };

    function me(e) {
        return e.reduce((e, t) => e.then(() => te(t)), Promise.resolve())
    }
    return pe
}
var ki = {
    scrollBehavior(e, t, n) {
        let r = k(),
            i = L(),
            a = i.options?.scrollBehaviorType ?? `auto`;
        return e.path.replace(/\/$/, ``) === t.path.replace(/\/$/, ``) ? t.hash && !e.hash ? n ?? {
            left: 0,
            top: 0
        } : e.hash ? {
            el: e.hash,
            top: Ai(e.hash),
            behavior: a
        } : !1 : (typeof e.meta.scrollToTop == `function` ? e.meta.scrollToTop(e, t) : e.meta.scrollToTop) === !1 ? !1 : t === I ? ji(e, t, n, a) : new Promise(o => {
            let s = () => {
                requestAnimationFrame(() => {
                    if (i.currentRoute.value.fullPath !== e.fullPath) {
                        o(!1);
                        return
                    }
                    o(ji(e, t, n, a))
                })
            };
            r.hooks.hookOnce(`page:loading:end`, () => {
                let e = r[`~transitionPromise`];
                e ? e.then(s) : s()
            })
        })
    }
};

function Ai(e) {
    try {
        let t = document.querySelector(e);
        if (t) return (Number.parseFloat(getComputedStyle(t).scrollMarginTop) || 0) + (Number.parseFloat(getComputedStyle(document.documentElement).scrollPaddingTop) || 0)
    } catch {}
    return 0
}

function ji(e, t, n, r) {
    return n || (e.hash ? {
        el: e.hash,
        top: Ai(e.hash),
        behavior: zt(e, t) ? r : `instant`
    } : {
        left: 0,
        top: 0
    })
}
var Mi = {
        hashMode: !1,
        scrollBehaviorType: `auto`,
        ...ki
    },
    Ni = Tt(async e => {
        let t, n;
        if (!e.meta?.validate) return;
        let r = ([t, n] = o(() => Promise.resolve(e.meta.validate(e))), t = await t, n(), t);
        if (r !== !0) return Ae({
            fatal: !0,
            status: r && (r.status || r.statusCode) || 404,
            statusText: r && (r.statusText || r.statusMessage) || `Page Not Found: ${e.fullPath}`,
            data: {
                path: e.fullPath
            }
        })
    }, 1),
    Pi = Tt((e, t) => {
        let n = `slide-left`,
            r = !0;
        e.name.includes(`search`) && (r = !1), r && (e.name.includes(`index`) && (n = `slide-right`), r && (e.meta.pageTransition = {
            name: n,
            mode: `out-in`
        }))
    }),
    Fi = D({
        docsBase: pe,
        reporters: ve
    }),
    Ii = (e, t) => [],
    Li = Ii,
    Ri = function(e) {
        if (!e.includes(`%`)) return e;
        let t = e.indexOf(`?`),
            n = t === -1 ? e : e.slice(0, t);
        try {
            return t === -1 ? decodeURI(n) : decodeURI(n) + e.slice(t)
        } catch {
            return e
        }
    },
    zi = (e, t) => {
        if (typeof e != `string`) return e;
        let n = Ri(e);
        return t ? n.toLowerCase() : n
    },
    Bi = e => Mi.sensitive ? _t({}, ...Ii(``, zi(e, !1)).map(e => e.data).reverse()) : _t({}, ...Li(``, zi(e, !0)).map(e => e.data).reverse()),
    Vi = `modulepreload`,
    Hi = function(e, t) {
        return new URL(e, t).href
    },
    Ui = {},
    J = function(e, t, n) {
        let r = Promise.resolve();
        if (t && t.length > 0) {
            let e = document.getElementsByTagName(`link`),
                i = document.querySelector(`meta[property=csp-nonce]`),
                a = i?.nonce || i?.getAttribute(`nonce`);

            function o(e) {
                return Promise.all(e.map(e => Promise.resolve(e).then(e => ({
                    status: `fulfilled`,
                    value: e
                }), e => ({
                    status: `rejected`,
                    reason: e
                }))))
            }

            function s(e) {
                return import.meta.resolve ? import.meta.resolve(e) : new URL(e, import.meta.url).href
            }
            r = o(t.map(t => {
                if (t = Hi(t, n), t = s(t), t in Ui) return;
                Ui[t] = !0;
                let r = t.endsWith(`.css`);
                for (let n = e.length - 1; n >= 0; n--) {
                    let i = e[n];
                    if (i.href === t && (!r || i.rel === `stylesheet`)) return
                }
                let i = document.createElement(`link`);
                if (i.rel = r ? `stylesheet` : Vi, r || (i.as = `script`), i.crossOrigin = ``, i.href = t, a && i.setAttribute(`nonce`, a), document.head.appendChild(i), r) return new Promise((e, n) => {
                    i.addEventListener(`load`, e), i.addEventListener(`error`, () => n(Error(`Unable to preload CSS for ${t}`)))
                })
            }))
        }

        function i(e) {
            let t = new Event(`vite:preloadError`, {
                cancelable: !0
            });
            if (t.payload = e, window.dispatchEvent(t), !t.defaultPrevented) throw e
        }
        return r.then(t => {
            for (let e of t || []) e.status === `rejected` && i(e.reason);
            return e().catch(i)
        })
    },
    Wi = Bi;

function Gi(e) {
    let t = typeof e == `string` ? e : e.path;
    try {
        return Wi(t)
    } catch (e) {
        return Fi.NUXT_E5003({
            path: t,
            cause: e
        }), {}
    }
}
var Ki = [Ni, Pi, Tt(e => {
        let t = Gi({
            path: e.path
        });
        if (t.redirect) {
            let n = t.redirect.includes(`#`) ? t.redirect : t.redirect + e.hash;
            return bt(n, {
                acceptRelative: !0
            }) ? (window.location.href = n, !1) : n
        }
    })],
    qi = {},
    Ji = [{
        name: `index`,
        path: `/`,
        component: () => J(() => import(`./zBo8f7oZ.js`), __vite__mapDeps([0, 1, 2, 3, 4, 5, 6]), import.meta.url)
    }, {
        name: `articles-id___de`,
        path: `/de/artikel/:id()`,
        component: () => J(() => import(`./DeRZWLsq.js`), __vite__mapDeps([7, 1, 2, 3, 4, 5, 8, 9, 6]), import.meta.url)
    }, {
        name: `articles-id___en`,
        path: `/en/articles/:id()`,
        component: () => J(() => import(`./DeRZWLsq.js`), __vite__mapDeps([7, 1, 2, 3, 4, 5, 8, 9, 6]), import.meta.url)
    }, {
        name: `articles-id___es`,
        path: `/es/articulos/:id()`,
        component: () => J(() => import(`./DeRZWLsq.js`), __vite__mapDeps([7, 1, 2, 3, 4, 5, 8, 9, 6]), import.meta.url)
    }, {
        name: `articles-id___fr`,
        path: `/fr/articles/:id()`,
        component: () => J(() => import(`./DeRZWLsq.js`), __vite__mapDeps([7, 1, 2, 3, 4, 5, 8, 9, 6]), import.meta.url)
    }, {
        name: `articles-id___it`,
        path: `/it/articoli/:id()`,
        component: () => J(() => import(`./DeRZWLsq.js`), __vite__mapDeps([7, 1, 2, 3, 4, 5, 8, 9, 6]), import.meta.url)
    }, {
        name: `articles-id___pt`,
        path: `/pt/artigos/:id()`,
        component: () => J(() => import(`./DeRZWLsq.js`), __vite__mapDeps([7, 1, 2, 3, 4, 5, 8, 9, 6]), import.meta.url)
    }, {
        name: `categories-slug___de`,
        path: `/de/kategorien/:slug()`,
        component: () => J(() => import(`./CUxUMl8_.js`), __vite__mapDeps([10, 2, 4, 3, 9, 6, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `categories-slug___en`,
        path: `/en/categories/:slug()`,
        component: () => J(() => import(`./CUxUMl8_.js`), __vite__mapDeps([10, 2, 4, 3, 9, 6, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `categories-slug___es`,
        path: `/es/categorias/:slug()`,
        component: () => J(() => import(`./CUxUMl8_.js`), __vite__mapDeps([10, 2, 4, 3, 9, 6, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `categories-slug___fr`,
        path: `/fr/categories/:slug()`,
        component: () => J(() => import(`./CUxUMl8_.js`), __vite__mapDeps([10, 2, 4, 3, 9, 6, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `categories-slug___it`,
        path: `/it/categorie/:slug()`,
        component: () => J(() => import(`./CUxUMl8_.js`), __vite__mapDeps([10, 2, 4, 3, 9, 6, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `categories-slug___pt`,
        path: `/pt/categorias/:slug()`,
        component: () => J(() => import(`./CUxUMl8_.js`), __vite__mapDeps([10, 2, 4, 3, 9, 6, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `guidelines___de`,
        path: `/de/gemeinschaftsrichtlinien`,
        component: () => J(() => import(`./BlixWHoj.js`), __vite__mapDeps([13, 2, 3, 4]), import.meta.url)
    }, {
        name: `guidelines___en`,
        path: `/en/community-guidelines`,
        component: () => J(() => import(`./BlixWHoj.js`), __vite__mapDeps([13, 2, 3, 4]), import.meta.url)
    }, {
        name: `guidelines___es`,
        path: `/es/normas-de-la-comunidad`,
        component: () => J(() => import(`./BlixWHoj.js`), __vite__mapDeps([13, 2, 3, 4]), import.meta.url)
    }, {
        name: `guidelines___fr`,
        path: `/fr/regles-de-communaute`,
        component: () => J(() => import(`./BlixWHoj.js`), __vite__mapDeps([13, 2, 3, 4]), import.meta.url)
    }, {
        name: `guidelines___it`,
        path: `/it/linee-guida-della-community`,
        component: () => J(() => import(`./BlixWHoj.js`), __vite__mapDeps([13, 2, 3, 4]), import.meta.url)
    }, {
        name: `guidelines___pt`,
        path: `/pt/diretrizes-da-comunidade`,
        component: () => J(() => import(`./BlixWHoj.js`), __vite__mapDeps([13, 2, 3, 4]), import.meta.url)
    }, {
        name: `privacy___de`,
        path: `/de/privatsphare`,
        component: () => J(() => import(`./D0vM_ARq.js`), __vite__mapDeps([14, 2, 3, 4]), import.meta.url)
    }, {
        name: `privacy___en`,
        path: `/en/privacy-policy`,
        component: () => J(() => import(`./D0vM_ARq.js`), __vite__mapDeps([14, 2, 3, 4]), import.meta.url)
    }, {
        name: `privacy___es`,
        path: `/es/politicas-de-privacidad`,
        component: () => J(() => import(`./D0vM_ARq.js`), __vite__mapDeps([14, 2, 3, 4]), import.meta.url)
    }, {
        name: `privacy___fr`,
        path: `/fr/politique-de-confidentialite`,
        component: () => J(() => import(`./D0vM_ARq.js`), __vite__mapDeps([14, 2, 3, 4]), import.meta.url)
    }, {
        name: `privacy___it`,
        path: `/it/informativa-sulla-privacy`,
        component: () => J(() => import(`./D0vM_ARq.js`), __vite__mapDeps([14, 2, 3, 4]), import.meta.url)
    }, {
        name: `privacy___pt`,
        path: `/pt/politica-de-privacidade`,
        component: () => J(() => import(`./D0vM_ARq.js`), __vite__mapDeps([14, 2, 3, 4]), import.meta.url)
    }, {
        name: `reviews___de`,
        path: `/de/reviews`,
        component: () => J(() => import(`./BHGGKQUh.js`), __vite__mapDeps([15, 2, 4, 3, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `reviews___en`,
        path: `/en/reviews`,
        component: () => J(() => import(`./BHGGKQUh.js`), __vite__mapDeps([15, 2, 4, 3, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `reviews___es`,
        path: `/es/resenas`,
        component: () => J(() => import(`./BHGGKQUh.js`), __vite__mapDeps([15, 2, 4, 3, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `reviews___fr`,
        path: `/fr/tests`,
        component: () => J(() => import(`./BHGGKQUh.js`), __vite__mapDeps([15, 2, 4, 3, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `reviews___it`,
        path: `/it/recensioni`,
        component: () => J(() => import(`./BHGGKQUh.js`), __vite__mapDeps([15, 2, 4, 3, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `reviews___pt`,
        path: `/pt/reviews`,
        component: () => J(() => import(`./BHGGKQUh.js`), __vite__mapDeps([15, 2, 4, 3, 11, 1, 5, 12]), import.meta.url)
    }, {
        name: `search___de`,
        path: `/de/suche`,
        component: () => J(() => import(`./DV49py_o.js`), __vite__mapDeps([16, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `search___en`,
        path: `/en/search`,
        component: () => J(() => import(`./DV49py_o.js`), __vite__mapDeps([16, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `search___es`,
        path: `/es/busquedas`,
        component: () => J(() => import(`./DV49py_o.js`), __vite__mapDeps([16, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `search___fr`,
        path: `/fr/recherche`,
        component: () => J(() => import(`./DV49py_o.js`), __vite__mapDeps([16, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `search___it`,
        path: `/it/ricerca`,
        component: () => J(() => import(`./DV49py_o.js`), __vite__mapDeps([16, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `search___pt`,
        path: `/pt/busca`,
        component: () => J(() => import(`./DV49py_o.js`), __vite__mapDeps([16, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `stories___de`,
        path: `/de/chroniken`,
        component: () => J(() => import(`./C828Nsyb.js`), __vite__mapDeps([17, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `stories___en`,
        path: `/en/stories`,
        component: () => J(() => import(`./C828Nsyb.js`), __vite__mapDeps([17, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `stories___es`,
        path: `/es/historias`,
        component: () => J(() => import(`./C828Nsyb.js`), __vite__mapDeps([17, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `stories___fr`,
        path: `/fr/chroniques`,
        component: () => J(() => import(`./C828Nsyb.js`), __vite__mapDeps([17, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `stories___it`,
        path: `/it/storie`,
        component: () => J(() => import(`./C828Nsyb.js`), __vite__mapDeps([17, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `stories___pt`,
        path: `/pt/cronicas`,
        component: () => J(() => import(`./C828Nsyb.js`), __vite__mapDeps([17, 2, 4, 3, 12, 11, 1, 5]), import.meta.url)
    }, {
        name: `terms___de`,
        path: `/de/allgemeine-nutzungsbedingungen`,
        component: () => J(() => import(`./Blcw7un4.js`), __vite__mapDeps([18, 2, 3, 4]), import.meta.url)
    }, {
        name: `terms___en`,
        path: `/en/terms-of-use`,
        component: () => J(() => import(`./Blcw7un4.js`), __vite__mapDeps([18, 2, 3, 4]), import.meta.url)
    }, {
        name: `terms___es`,
        path: `/es/condiciones-generales-de-uso`,
        component: () => J(() => import(`./Blcw7un4.js`), __vite__mapDeps([18, 2, 3, 4]), import.meta.url)
    }, {
        name: `terms___fr`,
        path: `/fr/conditions-generale-d-utilisation`,
        component: () => J(() => import(`./Blcw7un4.js`), __vite__mapDeps([18, 2, 3, 4]), import.meta.url)
    }, {
        name: `terms___it`,
        path: `/it/condizioni-generali-di-utilizzo`,
        component: () => J(() => import(`./Blcw7un4.js`), __vite__mapDeps([18, 2, 3, 4]), import.meta.url)
    }, {
        name: `terms___pt`,
        path: `/pt/termos-de-uso`,
        component: () => J(() => import(`./Blcw7un4.js`), __vite__mapDeps([18, 2, 3, 4]), import.meta.url)
    }, {
        name: `index___de`,
        path: `/de`,
        component: () => J(() => import(`./zBo8f7oZ.js`), __vite__mapDeps([0, 1, 2, 3, 4, 5, 6]), import.meta.url)
    }, {
        name: `index___en`,
        path: `/en`,
        component: () => J(() => import(`./zBo8f7oZ.js`), __vite__mapDeps([0, 1, 2, 3, 4, 5, 6]), import.meta.url)
    }, {
        name: `index___es`,
        path: `/es`,
        component: () => J(() => import(`./zBo8f7oZ.js`), __vite__mapDeps([0, 1, 2, 3, 4, 5, 6]), import.meta.url)
    }, {
        name: `index___fr`,
        path: `/fr`,
        component: () => J(() => import(`./zBo8f7oZ.js`), __vite__mapDeps([0, 1, 2, 3, 4, 5, 6]), import.meta.url)
    }, {
        name: `index___it`,
        path: `/it`,
        component: () => J(() => import(`./zBo8f7oZ.js`), __vite__mapDeps([0, 1, 2, 3, 4, 5, 6]), import.meta.url)
    }, {
        name: `index___pt`,
        path: `/pt`,
        component: () => J(() => import(`./zBo8f7oZ.js`), __vite__mapDeps([0, 1, 2, 3, 4, 5, 6]), import.meta.url)
    }];

function Yi(e, t, n) {
    let {
        pathname: r,
        search: i,
        hash: a
    } = t, o = e.indexOf(`#`);
    if (o > -1) {
        let t = a.includes(e.slice(o)) ? e.slice(o).length : 1,
            n = a.slice(t);
        return n[0] !== `/` && (n = `/` + n), Jt(n, ``)
    }
    let s = Jt(r, e),
        c = !n || At(s, n) ? s : n;
    return c + (c.includes(`?`) ? `` : i) + a
}
var Xi = A({
        name: `nuxt:router`,
        enforce: `pre`,
        async setup(e) {
            let t, r, a = S().app.baseURL,
                c = Mi.history?.(a) ?? Xr(a),
                l = Mi.routes ? ([t, r] = o(() => Mi.routes(Ji)), t = await t, r(), t ?? Ji) : Ji,
                u, d = Oi({
                    ...Mi,
                    scrollBehavior: (e, t, n) => {
                        if (t === I) {
                            u = n;
                            return
                        }
                        if (Mi.scrollBehavior) {
                            if (d.options.scrollBehavior = Mi.scrollBehavior, `scrollRestoration` in window.history) {
                                let e = d.beforeEach(() => {
                                    e(), window.history.scrollRestoration = `manual`
                                })
                            }
                            return Mi.scrollBehavior(e, I, u || n)
                        }
                    },
                    history: c,
                    routes: l
                });
            `scrollRestoration` in window.history && (window.history.scrollRestoration = `auto`), e.vueApp.use(d);
            let f = n(d.currentRoute.value);
            d.afterEach((e, t) => {
                f.value = t
            }), Object.defineProperty(e.vueApp.config.globalProperties, "previousRoute", {
                get: () => f.value
            });
            let m = Yi(a, window.location, e.payload.path),
                h = n(d.currentRoute.value),
                g = () => {
                    h.value = d.currentRoute.value
                };
            d.afterEach((e, t) => {
                let n = e.matched.at(-1)?.components?.default,
                    r = t.matched.at(-1)?.components?.default;
                if (n === r) {
                    Hr({
                        route: e,
                        Component: {
                            type: n
                        }
                    }) === Hr({
                        route: t,
                        Component: {
                            type: r
                        }
                    }) && g();
                    return
                }
                e.matched.length < t.matched.length && e.matched.every((e, n) => e.components?.default === t.matched[n]?.components?.default) && g()
            });
            let _ = {
                sync: g
            };
            for (let e in h.value) Object.defineProperty(_, e, {
                get: () => h.value[e],
                enumerable: !0
            });
            e._route = p(_), e._middleware ||= {
                global: [],
                named: {}
            };
            let v = Mt();
            d.afterEach(async (t, n, r) => {
                delete e._processingMiddleware, !e.isHydrating && v.value && await e.runWithContext(Qe), r && await e.callHook(`page:loading:end`)
            });
            try {
                [t, r] = o(() => d.isReady()), await t, r()
            } catch (n) {
                [t, r] = o(() => ct(e, n)), await t, r()
            }
            let y = m === d.currentRoute.value.fullPath ? d.currentRoute.value : d.resolve(m),
                b = d.currentRoute.value.fullPath,
                x = e.isHydrating && e.payload.prerenderedAt && e.payload.path && m !== e.payload.path && At(d.currentRoute.value.path, e.payload.path);
            g();

            function C(t) {
                !e.isHydrating && t.fullPath !== Yi(a, window.location) && c.push(t.fullPath)
            }
            let w = e.payload.state._layout;
            return d.beforeEach(async (t, n) => {
                await e.callHook(`page:loading:start`), t.meta = s(t.meta), e.isHydrating && w && !i(t.meta.layout) && (t.meta.layout = w), e._processingMiddleware = !0;
                {
                    let r = new Set([...Ki, ...e._middleware.global]);
                    for (let e of t.matched) {
                        let t = e.meta.middleware;
                        if (t)
                            for (let e of Wr(t)) r.add(e)
                    }
                    let i = Gi({
                        path: t.path
                    });
                    if (i.appMiddleware)
                        for (let e in i.appMiddleware) i.appMiddleware[e] ? r.add(e) : r.delete(e);
                    for (let i of r) {
                        let r = typeof i == `string` ? e._middleware.named[i] || await qi[i]?.().then(e => e.default || e) : i;
                        if (!r) throw Re.NUXT_E2004({
                            entry: String(i),
                            validMiddleware: void 0
                        });
                        try {
                            let i = await e.runWithContext(() => r(t, n));
                            if (!e.payload.serverRendered && e.isHydrating && (i === !1 || i instanceof Error)) {
                                let t = i || Ae({
                                    status: 404,
                                    statusText: `Page Not Found: ${m}`
                                });
                                return await e.runWithContext(() => Ht(t)), !1
                            }
                            if (i === !0) continue;
                            if (i === !1) return i;
                            if (i) return vt(i) && i.fatal && (await e.runWithContext(() => Ht(i)), C(t)), i
                        } catch (n) {
                            let r = Ae(n);
                            return r.fatal && (await e.runWithContext(() => Ht(r)), C(t)), r
                        }
                    }
                }
            }), d.onError(async () => {
                delete e._processingMiddleware, await e.callHook(`page:loading:end`)
            }), d.afterEach(t => {
                if (t.matched.length === 0 && !v.value) return e.runWithContext(() => Ht(Ae({
                    status: 404,
                    fatal: !1,
                    statusText: `Page not found: ${t.fullPath}`,
                    data: {
                        path: t.fullPath
                    }
                })))
            }), e.hooks.hookOnce(`app:created`, async () => {
                try {
                    if (`name` in y && (y.name = void 0), d.currentRoute.value.fullPath === b) {
                        if (x) {
                            let t = d.resolve(e.payload.path);
                            `name` in t && (t.name = void 0), await d.replace({
                                ...t,
                                force: !0
                            });
                            let n = () => {
                                e[`~restoreDeferredRoute`] && (e[`~restoreDeferredRoute`] = void 0, d.currentRoute.value = d.resolve(m), g(), d.replace({
                                    ...y,
                                    force: !0
                                }).catch(() => {}))
                            };
                            e[`~restoreDeferredRoute`] = n, e.hooks.hookOnce(`app:suspense:resolve`, n)
                        } else await d.replace({
                            ...y,
                            force: !0
                        })
                    }
                    d.options.scrollBehavior = Mi.scrollBehavior
                } catch (t) {
                    await ct(e, t)
                }
            }), {
                provide: {
                    router: d
                }
            }
        }
    }, 1),
    Zi = A(() => {
        let e = L();
        Vt(() => {
            e.beforeResolve(async () => {
                await new Promise(e => {
                    setTimeout(e, 100), requestAnimationFrame(() => {
                        setTimeout(e, 0)
                    })
                })
            })
        })
    });

function Qi(e = {}) {
    let t = e.path || window.location.pathname,
        n = new URL(t, window.location.href);
    if (n.host !== window.location.host) throw Re.NUXT_E2010({
        path: t
    });
    if (n.protocol && Ct(n.protocol)) throw Re.NUXT_E2002({
        toPath: t,
        protocol: n.protocol
    });
    let r = {};
    try {
        r = JSON.parse(sessionStorage.getItem(`nuxt:reload`) || `{}`)
    } catch {}
    if (e.force || r?.path !== t || r?.expires < Date.now()) {
        try {
            sessionStorage.setItem(`nuxt:reload`, JSON.stringify({
                path: t,
                expires: Date.now() + (e.ttl ?? 1e4)
            }))
        } catch {}
        if (e.persistState) try {
            sessionStorage.setItem(`nuxt:reload:state`, JSON.stringify({
                state: k().payload.state
            }))
        } catch {}
        window.location.pathname === t ? window.location.reload() : window.location.href = t
    }
}
var $i = A({
        name: `nuxt:chunk-reload-crawler`,
        setup(e) {
            let t = !0;
            e.hooks.hookOnce(`app:suspense:resolve`, () => {
                t = !1
            }), e.hook(`app:chunkError`, () => {
                t && Me(navigator.userAgent) && Qi()
            })
        }
    }),
    ea = A({
        name: `nuxt:chunk-reload`,
        setup(e) {
            let t = L(),
                n = S(),
                r = new Set;
            t.beforeEach(() => {
                r.clear()
            }), e.hook(`app:chunkError`, ({
                error: e
            }) => {
                r.add(e)
            });

            function i(e) {
                Qi({
                    path: ut(n.app.baseURL, e.fullPath),
                    persistState: !0
                })
            }
            e.hook(`app:manifest:update`, () => {
                t.beforeResolve(i)
            }), t.onError((e, t) => {
                r.has(e) && i(t)
            })
        }
    });

function ta(e) {
    if (e?.__asyncLoader && !e.__asyncResolved) return e.__asyncLoader()
}
async function na(e, t = L()) {
    let {
        path: n,
        matched: r
    } = t.resolve(e);
    if (!r.length || (t._routePreloaded ||= new Set, t._routePreloaded.has(n))) return;
    let i = t._preloadPromises ||= [];
    if (i.length > 4) return Promise.all(i).then(() => na(e, t));
    t._routePreloaded.add(n);
    for (let e of r) {
        let t = e.components?.default;
        if (typeof t != `function`) continue;
        let n = Promise.resolve(t()).catch(() => {}).finally(() => i.splice(i.indexOf(n), 1));
        i.push(n)
    }
    await Promise.all(i)
}
var ra = (...e) => e.find(e => e !== void 0);

function ia(e) {
    let t = e.replace(/[\u0000-\u001F\s]+/g, ``);
    for (; t.toLowerCase().startsWith(`view-source:`);) t = t.slice(12);
    let n = t.indexOf(`:`);
    return n > 0 && Ct(t.slice(0, n + 1)) ? null : e
}

function aa(e) {
    let t = e.componentName || `NuxtLink`;

    function r(e) {
        return typeof e == `string` && e.startsWith(`#`)
    }

    function i(t, n, r) {
        let i = r ?? e.trailingSlash;
        if (!t || i !== `append` && i !== `remove`) return t;
        if (typeof t == `string`) return sa(t, i);
        let a = `path` in t && t.path !== void 0 ? t.path : n(t).path;
        return {
            ...t,
            name: void 0,
            path: sa(a, i)
        }
    }

    function o(t) {
        let n = L(),
            a = S(),
            o = l(() => !!m(t.target) && m(t.target) !== `_self`),
            s = l(() => {
                let e = m(t.to) || m(t.href) || ``;
                return typeof e == `string` && bt(e, {
                    acceptRelative: !0
                })
            }),
            c = ue(`RouterLink`),
            u = c && typeof c != `string` ? c.useLink : void 0,
            d = l(() => {
                if (m(t.external)) return !0;
                let e = m(t.to) || m(t.href) || ``;
                return typeof e == `object` ? !1 : e === `` || s.value
            }),
            f = l(() => {
                let e = m(t.to) || m(t.href) || ``;
                return d.value ? e : i(e, n.resolve, m(t.trailingSlash))
            }),
            p = d.value ? void 0 : u?.({
                ...t,
                to: f,
                viewTransition: m(t.viewTransition)
            }),
            h = l(() => {
                let i = m(t.trailingSlash) ?? e.trailingSlash;
                if (!f.value || s.value || r(f.value)) {
                    let e = f.value;
                    return typeof e == `string` ? ia(e) : e
                }
                if (d.value) {
                    let e = typeof f.value == `object` && `path` in f.value ? Bt(f.value) : f.value,
                        t = typeof e == `object` ? n.resolve(e).href : e,
                        r = typeof t == `string` ? ia(t) : t;
                    return r === null ? null : sa(r, i)
                }
                return typeof f.value == `object` ? n.resolve(f.value)?.href ?? null : sa(ut(a.app.baseURL, f.value), i)
            });
        return {
            to: f,
            hasTarget: o,
            isAbsoluteUrl: s,
            isExternal: d,
            href: h,
            isActive: p?.isActive ?? l(() => f.value === n.currentRoute.value.path),
            isExactActive: p?.isExactActive ?? l(() => f.value === n.currentRoute.value.path),
            route: p?.route ?? l(() => n.resolve(f.value)),
            async navigate(e) {
                h.value !== null && await Nt(h.value, {
                    replace: m(t.replace),
                    external: d.value || o.value
                })
            }
        }
    }
    return N({
        name: t,
        props: {
            to: {
                type: [String, Object],
                default: void 0,
                required: !1
            },
            href: {
                type: [String, Object],
                default: void 0,
                required: !1
            },
            target: {
                type: String,
                default: void 0,
                required: !1
            },
            rel: {
                type: String,
                default: void 0,
                required: !1
            },
            noRel: {
                type: Boolean,
                default: void 0,
                required: !1
            },
            prefetch: {
                type: Boolean,
                default: void 0,
                required: !1
            },
            prefetchOn: {
                type: [String, Object],
                default: void 0,
                required: !1
            },
            noPrefetch: {
                type: Boolean,
                default: void 0,
                required: !1
            },
            activeClass: {
                type: String,
                default: void 0,
                required: !1
            },
            exactActiveClass: {
                type: String,
                default: void 0,
                required: !1
            },
            prefetchedClass: {
                type: String,
                default: void 0,
                required: !1
            },
            replace: {
                type: Boolean,
                default: void 0,
                required: !1
            },
            ariaCurrentValue: {
                type: String,
                default: void 0,
                required: !1
            },
            external: {
                type: Boolean,
                default: void 0,
                required: !1
            },
            custom: {
                type: Boolean,
                default: void 0,
                required: !1
            },
            trailingSlash: {
                type: String,
                default: void 0,
                required: !1
            }
        },
        useLink: o,
        setup(t, {
            slots: i
        }) {
            let s = L(),
                {
                    to: c,
                    href: l,
                    navigate: u,
                    isExternal: d,
                    hasTarget: f,
                    isAbsoluteUrl: p
                } = o(t),
                m = n(!1),
                h = a(null),
                g = e => {
                    h.value = t.custom ? e?.$el?.nextElementSibling : e?.$el
                };

            function _(n) {
                return !!(!m.value && (typeof t.prefetchOn == `string` ? t.prefetchOn === n : t.prefetchOn?.[n] ?? e.prefetchOn?.[n]) && (t.prefetch ?? e.prefetch) !== !1 && t.noPrefetch !== !0 && t.target !== `_blank` && !ua())
            }
            async function v(e = k()) {
                if (m.value || l.value === null) return;
                m.value = !0;
                let t = typeof c.value == `string` ? c.value : d.value ? Bt(c.value) : s.resolve(c.value).fullPath,
                    n = d.value ? new URL(t, window.location.href).href : t;
                await Promise.all([e.hooks.callHook(`link:prefetch`, n)?.catch(() => {}), !d.value && !f.value && na(c.value, s).catch(() => {})])
            }
            if (!t.custom && _(`visibility`)) {
                let e = k(),
                    t, n = null;
                ye(() => {
                    let r = ca();
                    Vt(() => {
                        t = Lt(() => {
                            h?.value?.tagName && (n = r.observe(h.value, async () => {
                                n?.(), n = null, await v(e)
                            }))
                        })
                    })
                }), oe(() => {
                    t && jt(t), n?.(), n = null
                })
            }
            return () => {
                let n = t.target || null,
                    a = ra(t.noRel ? `` : t.rel, e.externalRelAttribute, p.value || f.value ? `noopener noreferrer` : ``) || null,
                    o = e => ({
                        href: l.value,
                        navigate: u,
                        get route() {
                            if (!l.value) return;
                            let e = new URL(l.value, window.location.href);
                            return {
                                path: e.pathname,
                                fullPath: e.pathname,
                                get query() {
                                    return Zt(e.search)
                                },
                                hash: e.hash,
                                params: {},
                                name: void 0,
                                matched: [],
                                redirectedFrom: void 0,
                                meta: {},
                                href: l.value
                            }
                        },
                        rel: a,
                        target: n,
                        isExternal: d.value || f.value,
                        isActive: !1,
                        isExactActive: !1,
                        ...e,
                        prefetch: v,
                        prefetched: m.value,
                        shouldPrefetch: _
                    });
                if (!d.value && !f.value && !r(c.value)) {
                    let n = {
                        ref: g,
                        to: c.value,
                        activeClass: t.activeClass || e.activeClass,
                        exactActiveClass: t.exactActiveClass || e.exactActiveClass,
                        replace: t.replace,
                        ariaCurrentValue: t.ariaCurrentValue,
                        custom: t.custom
                    };
                    return t.custom || (_(`interaction`) && (n.onPointerenter = v.bind(null, void 0), n.onFocus = v.bind(null, void 0)), m.value && (n.class = t.prefetchedClass || e.prefetchedClass), n.rel = t.rel || void 0), b(ue(`RouterLink`), n, t.custom && i.default ? {
                        default: e => i.default(o(e))
                    } : i.default)
                }
                return t.custom ? i.default ? i.default(o()) : null : b(`a`, {
                    ref: h,
                    href: l.value || null,
                    rel: a,
                    target: n,
                    onClick: async e => {
                        if (!(d.value || f.value)) {
                            e.preventDefault();
                            try {
                                let e = ft(l.value ?? ``);
                                return await (t.replace ? s.replace(e) : s.push(e))
                            } finally {
                                if (r(c.value)) {
                                    let e = c.value.slice(1),
                                        t = e;
                                    try {
                                        t = decodeURIComponent(e)
                                    } catch {}
                                    document.getElementById(t)?.focus()
                                }
                            }
                        }
                    }
                }, i.default?.())
            }
        }
    })
}
var oa = aa(Ee);

function sa(e, t) {
    if (t !== `append` && t !== `remove`) return e;
    let n = t === `append` ? Fe : nt;
    return bt(e) && !e.startsWith(`http`) ? e : n(e, !0)
}

function ca() {
    let e = k();
    if (e._observer) return e._observer;
    let t = null,
        n = new Map;
    return e._observer = {
        observe: (e, r) => (t ||= new IntersectionObserver(e => {
            for (let t of e) {
                let e = n.get(t.target);
                (t.isIntersecting || t.intersectionRatio > 0) && e && e()
            }
        }), n.set(e, r), t.observe(e), () => {
            n.delete(e), t?.unobserve(e), n.size === 0 && (t?.disconnect(), t = null)
        })
    }
}
var la = /2g/;

function ua() {
    let e = navigator.connection;
    return !!(e && (e.saveData || la.test(e.effectiveType)))
}
var da = A({
        name: `nuxt:island-link-navigation`,
        setup(e) {}
    }),
    fa = A({
        name: `nuxt:global-components`
    }),
    pa = {
        default: d(() => J(() => import(`./1d95YD_Z.js`).then(e => e.default || e), __vite__mapDeps([19, 2, 4, 3, 8, 5, 12]), import.meta.url))
    },
    ma = A({
        name: `nuxt:prefetch`,
        setup(e) {
            let t = L();
            e.hooks.hook(`app:mounted`, () => {
                t.beforeEach(async e => {
                    let t = e?.meta?.layout;
                    t && typeof pa[t] == `function` && await pa[t]()
                })
            }), e.hooks.hook(`link:prefetch`, e => {
                if (bt(e)) return;
                let n = t.resolve(e);
                if (!n) return;
                let r = n.meta.layout,
                    i = Wr(n.meta.middleware).filter(e => typeof e == `string`);
                for (let e of i) {
                    let t = qi[e];
                    typeof t == `function` && t()
                }
                typeof r == `string` && r in pa && ta(pa[r])
            })
        }
    });

function ha(e = {}) {
    let t = n(``),
        r = n(e.politeness || `polite`),
        i = be();

    function a(e = ``, n = `polite`) {
        t.value = e, r.value = n
    }

    function o(e) {
        a(e, `polite`)
    }

    function s(e) {
        a(e, `assertive`)
    }

    function c() {
        a(document?.title?.trim(), r.value)
    }

    function l() {
        i?.hooks?.removeHook(`dom:rendered`, c)
    }
    return c(), i?.hooks?.hook(`dom:rendered`, c), {
        _cleanup: l,
        message: t,
        politeness: r,
        set: a,
        polite: o,
        assertive: s
    }
}

function ga(e = {}) {
    let t = k(),
        n = t._routeAnnouncer ||= ha(e);
    return e.politeness && e.politeness !== n.politeness.value && (n.politeness.value = e.politeness), _() && (t._routeAnnouncerDeps ||= 0, t._routeAnnouncerDeps++, y(() => {
        t._routeAnnouncerDeps--, t._routeAnnouncerDeps === 0 && (n._cleanup(), delete t._routeAnnouncer)
    })), n
}
var _a = Bi;

function va(e, t) {
    return m(t) ?? e?.meta.layout ?? _a(e?.path ?? `/`).appLayout ?? `default`
}
var ya = new Map;

function ba(e) {
    if (typeof e != `object` || !e) return e;
    if (Array.isArray(e)) return e.map(ba);
    let t = U(null);
    for (let n of Object.keys(e)) t[n] = ba(e[n]);
    return t
}
var xa = Wt((e, t, n) => {
    if (t === `messages` || t === `datetimeFormats` || t === `numberFormats`) return e[t] ??= U(null), an(n, e[t]), !0
});
async function Sa(e) {
    let t = k(),
        n = {
            messages: U(null)
        };
    for (let r of e) {
        let e = await r().then(e => Ca(e) ? e.default : e),
            i = V(e) ? await t.runWithContext(() => e()) : e;
        n = xa(U(null), i, n)
    }
    return n.fallbackLocale ??= !1, n
}
var Ca = e => Wn(e) === `[object Module]`;
async function wa(e, t) {
    let n = k();
    try {
        let r = await n.runWithContext(t.load).then(e => Ca(e) ? e.default : e);
        return V(r) ? await n.runWithContext(() => r(e)) : r
    } catch (t) {
        throw Error(`Failed loading locale (${e}): ` + t.message, {
            cause: t
        })
    }
}
async function Ta(e, t = []) {
    let n = k(),
        r = await Promise.all(t.map(async t => {
            let r = await n.runWithContext(() => wa(e, t));
            return t.cache !== !1 && ya.set(t.key, {
                ttl: Date.now() + -1e3,
                value: r
            }), r
        })),
        i = {};
    for (let e of r) an(e, i);
    return i
}

function Ea(e) {
    return t => !e.dynamic.includes(t) && !e.undeliverable.includes(t)
}

function Da(e) {
    return t => !e.ssr || e.undeliverable.includes(t) || e.dynamic.includes(t) && (e.prerender || e.ssg)
}

function Oa(e) {
    return e != null && `global` in e && `mode` in e ? e.global : e
}

function ka(e) {
    let t = Oa(e);
    return `__composer` in t ? t.__composer : t
}

function Aa(e, t) {
    return e ? e.$config.public.i18n : S(t).public.i18n
}

function ja(e) {
    let t = Aa(e).detectBrowserLanguage,
        n = t || {};
    return {
        ...n,
        enabled: !!t,
        cookieKey: n.cookieKey || `i18n_redirected`
    }
}

function Ma(e) {
    if (e) return {
        path: `/` + (W(e) ? e : e.path).replace(/^\//, ``),
        code: !W(e) && e.statusCode || 302
    }
}
var Na = {
    "&": `&amp;`,
    '"': `&quot;`,
    "'": `&#39;`,
    "<": `&lt;`,
    ">": `&gt;`
};

function Pa(e) {
    return e.replace(/["'&<>]/g, e => Na[e])
}
var Fa = () => Pn(`i18n:cached-locale-configs`, () => void 0),
    Ia = () => Pn(`i18n:resolved-locale`, () => ``);

function La(e, t) {
    let n = !V(t) && mt(t).protocol;
    return n ? {
        host: e.host,
        protocol: n
    } : e
}

function Ra(e) {
    let {
        baseUrl: t,
        appBase: n,
        domains: r,
        getDomainForHost: i,
        getDomainFromLocale: a
    } = e, o = V(t) ? t : () => r && i() || t || ``;
    return e => ut(e && a(e) || o(), n)
}

function za({
    cookieCrossOrigin: e,
    cookieDomain: t,
    cookieSecure: n,
    cookieKey: r
}) {
    let i = new Date;
    return Tn(r || `i18n_redirected`, {
        path: `/`,
        readonly: !1,
        expires: new Date(i.setDate(i.getDate() + 365)),
        sameSite: e ? `none` : `lax`,
        domain: t || void 0,
        secure: e || n
    })
}
var Ba = Ea({
    dynamic: [],
    undeliverable: []
});

function Va(e, t, n, r = !1) {
    let i = Oa(t),
        a = Aa(e),
        o = ja(e),
        s = Fa(),
        c = za(o),
        l = new Set,
        u = e => s.value[e],
        d, f = () => d ??= La(Xn({
            xForwardedHost: !0
        }), a.baseUrl),
        p = Ra({
            baseUrl: V(a.baseUrl) ? () => a.baseUrl(e) : a.baseUrl,
            appBase: e.$config.app.baseURL,
            domains: !1,
            getDomainForHost: () => $n(a.domainLocales, f()),
            getDomainFromLocale: e => fn(a.domainLocales, f(), e)
        }),
        h = p,
        g = Ia(),
        _ = Da({
            ssr: !1,
            ssg: !0,
            prerender: !1,
            dynamic: [],
            undeliverable: []
        }),
        v = e => ``,
        y = async t => {
            if (!(t in Bn)) return;
            let n = await e.runWithContext(() => Ta(t, Bn[t])),
                a = r ? ba(n) : n;
            i.mergeLocaleMessage(t, a)
        }, b = async e => {
            if (!(e in Bn)) return;
            let t = e => Object.keys(e).filter(e => !x.usesRuntimeLoaders(e)),
                n = u(e)?.cacheable ? {} : {
                    "Cache-Control": `no-cache`
                },
                r = ut(v(e), `/_i18n`, {
                    de: `e3b0c442`,
                    en: `e3b0c442`,
                    es: `e3b0c442`,
                    fr: `e3b0c442`,
                    it: `e3b0c442`,
                    pt: `e3b0c442`
                } [e], e, `messages.json`),
                a = await $fetch(r, {
                    headers: n
                });
            for (let e of t(a)) i.mergeLocaleMessage(e, a[e])
        }, x = {
            vueI18n: t,
            initial: !0,
            preloaded: !1,
            config: a,
            rootRedirect: Ma(a.rootRedirect),
            redirectStatusCode: a.redirectStatusCode ?? 302,
            usesRuntimeLoaders: e => _(e),
            getDefaultLocale: () => n,
            getLocale: () => m(i.locale),
            setLocale: async t => {
                let n = x.getLocale();
                t !== n && vn(t) && (P(i.locale) ? i.locale.value = t : i.locale = t, await e.callHook(`i18n:localeSwitched`, {
                    newLocale: t,
                    oldLocale: n
                }), g.value = t)
            },
            setLocaleSuspend: async t => {
                vn(t) && (x.vueI18n.__pendingLocale = t, x.vueI18n.__pendingLocalePromise = new Promise(e => {
                    x.vueI18n.__resolvePendingLocalePromise = async () => {
                        x.setCookieLocale(t), await x.setLocale(t), x.vueI18n.__pendingLocale = void 0, e()
                    }
                }), (e.isHydrating || !x.config.skipSettingLocaleOnNavigate) && await x.vueI18n.__resolvePendingLocalePromise?.())
            },
            getLocales: () => m(i.locales).map(e => W(e) ? {
                code: e,
                domains: [],
                defaultForDomains: []
            } : e),
            setCookieLocale: e => {
                o.useCookie && vn(e) && (c.value = e)
            },
            getBaseUrl: p,
            getCanonicalBaseUrl: h,
            loadMessages: async t => {
                if (!(e.isHydrating && l.has(t))) try {
                    let e = u(t)?.fallbacks ?? [],
                        n = e.includes(t) ? e : [...e, t];
                    if (!n.some(e => x.usesRuntimeLoaders(e))) return await b(t);
                    for (let e of n) try {
                        await (x.usesRuntimeLoaders(e) ? y(e) : b(e))
                    } catch (t) {
                        console.warn(`Failed to load messages for locale "${e}"`, t)
                    }
                } catch (e) {
                    console.warn(`Failed to load messages for locale "${t}"`, e)
                } finally {
                    l.add(t)
                }
            },
            composableCtx: void 0
        };
    return x.composableCtx = Fn(x, e), x
}

function Ha(e) {
    if (e._nuxtI18n == null) throw Error(`Nuxt I18n context has not been set up yet.`);
    return e._nuxtI18n
}

function Ua(e) {
    let {
        strategy: t,
        compactRoutes: n
    } = e;

    function r(r) {
        if (t === `no_prefix` || r.name == null) return !1;
        let i = String(r.name);
        return en(i) !== i || n && r.matched.some(e => e.meta.__i18nCompact) ? !1 : !e.getLocaleCodes().some(t => e.hasRoute(Mn(i, t, !1)))
    }
    return function(t, n, i = !1) {
        let a = e.localeReach?.(n);
        if (a === `off-host`) return;
        if (a === `other-domain`) {
            if (r(t) || i) return;
            let a = e.switchLocalePath(n, t);
            return !a || !bt(a, {
                strict: !0
            }) ? void 0 : {
                path: a,
                code: e.redirectStatusCode,
                external: !0
            }
        }
        if (t.path === `/` && e.rootRedirect) return {
            path: e.localePath(e.rootRedirect.path, n),
            code: e.rootRedirect.code
        };
        if (r(t) || i || e.routeLocale(t) === n) return;
        let o = e.switchLocalePath(n, t) || e.localePath(t.fullPath, n);
        if (!Ft(o, t.fullPath)) return {
            path: o,
            code: e.redirectStatusCode
        }
    }
}

function Wa(e, t) {
    let n = [];
    for (let [r, i] of t.entries()) {
        let a = e.find(e => e.language?.toLowerCase() === i.toLowerCase());
        if (a) {
            n.push({
                code: a.code,
                score: 1 - r / t.length
            });
            break
        }
    }
    for (let [r, i] of t.entries()) {
        let a = i.split(`-`)[0].toLowerCase(),
            o = e.find(e => e.language?.split(`-`)[0].toLowerCase() === a);
        if (o) {
            n.push({
                code: o.code,
                score: .999 - r / t.length
            });
            break
        }
    }
    return n
}

function Ga(e, t) {
    return e.score === t.score ? t.code.length - e.code.length : t.score - e.score
}

function Ka(e, t) {
    return Wa(e.map(e => ({
        code: e.code,
        language: e.language || e.code
    })), t).sort(Ga).at(0)?.code ?? ``
}
var qa = (e, t) => Tn(t).value || void 0,
    Ja = (e, t) => nn(t),
    Ya = e => Ka(Kn, navigator.languages),
    Xa = e => new URL(window.location.href).host,
    Za = e => {
        let t = document.referrer;
        try {
            return t && new URL(t).host || void 0
        } catch {
            return
        }
    },
    Qa = e => Kn.map(t => rn(t, e)),
    $a = (e, t, n) => {
        let r = Aa(n),
            i, a, o = () => i ??= Xa(e),
            s = () => a ??= Qa(r.domainLocales);
        return {
            cookie: () => qa(e, t.cookieKey),
            header: () => void 0,
            navigator: () => Ya(e),
            host: e => pn(s(), o(), un(e)),
            route: t => Ja(e, t),
            onHost: e => !e || Qn(s(), o(), e) ? e : void 0,
            fromOwnDomain: () => {
                let t = Za(e);
                return !!t && s().some(e => tn(e, t))
            },
            cookieSpans: () => !!t.cookieDomain && xn(s(), t.cookieDomain)
        }
    };

function eo(e) {
    let {
        detection: t,
        routing: n,
        domains: r
    } = e, i = e.isSupportedLocale ?? vn;

    function a(e, r) {
        return n ? !!(t.redirectOn === `root` && e !== `/` || t.redirectOn === `no prefix` && !t.alwaysRedirect && i(r)) : !1
    }
    return function(e, o, s) {
        let c = W(o) ? Kt(o).pathname : o.path,
            l = e => e,
            u = r ? e.onHost : l;

        function* d() {
            let i = s && t.enabled && !a(c, e.route(c));
            if (i) {
                let t = r && !e.fromOwnDomain(),
                    n = t && e.cookieSpans() ? l : u,
                    i = t ? l : u;
                yield n(e.cookie()), yield i(e.header()), yield i(e.navigator())
            }
            r && (yield e.host(c)), n && (yield e.route(o)), i && (yield u(t.fallbackLocale))
        }
        for (let e of d())
            if (e && i(e)) return e;
        return ``
    }
}
async function to(e, t) {
    let n = Ha(e),
        r = n.getLocale();
    if (t === r && !n.initial && (!n.vueI18n.__pendingLocale || n.vueI18n.__pendingLocale === t)) return t;
    let i = {
            oldLocale: r,
            newLocale: t,
            initialSetup: n.initial,
            context: e
        },
        a = await e.callHook(`i18n:beforeLocaleSwitch`, i);
    return a ??= i.newLocale, vn(a) && (t = a), await n.loadMessages(t), await n.setLocaleSuspend(t), t
}

function no(e, t) {
    let n = ja(e),
        r = $a(Hn(e), n, e),
        i = Ha(e);
    return eo({
        detection: n,
        routing: !0,
        domains: !1
    })(r, t, i.initial) || i.getLocale() || i.getDefaultLocale() || ``
}

function ro(e, t, n) {
    let r = Ha(e),
        i = An(e),
        a = $a(Hn(), ja(e), e),
        o = Ua({
            localeReach: void 0,
            rootRedirect: r.rootRedirect,
            redirectStatusCode: r.redirectStatusCode,
            localePath: (e, t) => Dn(i, e, t),
            switchLocalePath: (e, t) => Vn(i, e, t),
            routeLocale: e => a.route(e),
            hasRoute: e => i.router.hasRoute(e),
            getLocaleCodes: () => i.getLocales().map(e => e.code),
            strategy: `prefix`,
            compactRoutes: !1
        })(t, n, !!r.vueI18n.__pendingLocale && !!k()._processingMiddleware);
    if (o) return Nt(o.path, {
        redirectCode: o.code,
        external: o.external
    })
}
var io = A({
    name: `i18n:plugin:route-locale-detect`,
    dependsOn: [`i18n:plugin`],
    async setup(e) {
        let t, n, r = k(e._id),
            i = Ha(r),
            a = Ia();
        [t, n] = o(() => r.runWithContext(() => to(r, i.initial && a.value || no(r, r.$router.currentRoute.value)))), await t, n(), Rt(`locale-changing`, Tt(async e => {
            let t, n, a = ([t, n] = o(() => r.runWithContext(() => to(r, no(r, e)))), t = await t, n(), t);
            return i.initial = !1, r.runWithContext(() => ro(r, e, a))
        }, 1), {
            global: !0
        })
    }
}, 1);

function ao(e, t, n) {
    return {
        line: e,
        column: t,
        offset: n
    }
}

function oo(e, t, n) {
    let r = {
        start: e,
        end: t
    };
    return n != null && (r.source = n), r
}
var Y = {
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
    UNEXPECTED_LEXICAL_ANALYSIS: 14,
    UNHANDLED_CODEGEN_NODE_TYPE: 15,
    UNHANDLED_MINIFIER_NODE_TYPE: 16
};
Y.EXPECTED_TOKEN, Y.INVALID_TOKEN_IN_PLACEHOLDER, Y.UNTERMINATED_SINGLE_QUOTE_IN_PLACEHOLDER, Y.UNKNOWN_ESCAPE_SEQUENCE, Y.INVALID_UNICODE_ESCAPE_SEQUENCE, Y.UNBALANCED_CLOSING_BRACE, Y.UNTERMINATED_CLOSING_BRACE, Y.EMPTY_PLACEHOLDER, Y.NOT_ALLOW_NEST_PLACEHOLDER, Y.INVALID_LINKED_FORMAT, Y.MUST_HAVE_MESSAGES_IN_PLURAL, Y.UNEXPECTED_EMPTY_LINKED_MODIFIER, Y.UNEXPECTED_EMPTY_LINKED_KEY, Y.UNEXPECTED_LEXICAL_ANALYSIS, Y.UNHANDLED_CODEGEN_NODE_TYPE, Y.UNHANDLED_MINIFIER_NODE_TYPE;

function so(e, t, n = {}) {
    let {
        domain: r,
        messages: i,
        args: a
    } = n, o = SyntaxError(String(e));
    return o.code = e, t && (o.location = t), o.domain = r, o
}

function co(e) {
    throw e
}
var lo = ` `,
    uo = `\r`,
    X = `
`,
    fo = `\u2028`,
    po = `\u2029`;

function mo(e) {
    let t = e,
        n = 0,
        r = 1,
        i = 1,
        a = 0,
        o = e => t[e] === uo && t[e + 1] === X,
        s = e => t[e] === X,
        c = e => t[e] === po,
        l = e => t[e] === fo,
        u = e => o(e) || s(e) || c(e) || l(e),
        d = () => n,
        f = () => r,
        p = () => i,
        m = () => a,
        h = e => o(e) || c(e) || l(e) ? X : t[e],
        g = () => h(n),
        _ = () => h(n + a);

    function v() {
        return a = 0, u(n) && (r++, i = 0), o(n) && n++, n++, i++, t[n]
    }

    function y() {
        return o(n + a) && a++, a++, t[n + a]
    }

    function b() {
        n = 0, r = 1, i = 1, a = 0
    }

    function x(e = 0) {
        a = e
    }

    function S() {
        let e = n + a;
        for (; e !== n;) v();
        a = 0
    }
    return {
        index: d,
        line: f,
        column: p,
        peekOffset: m,
        charAt: h,
        currentChar: g,
        currentPeek: _,
        next: v,
        peek: y,
        reset: b,
        resetPeek: x,
        skipToPeek: S
    }
}
var ho = void 0,
    go = `'`,
    _o = `tokenizer`;

function vo(e, t = {}) {
    let n = t.location !== !1,
        r = mo(e),
        i = () => r.index(),
        a = () => ao(r.line(), r.column(), r.index()),
        o = a(),
        s = i(),
        c = {
            currentType: 13,
            offset: s,
            startLoc: o,
            endLoc: o,
            lastType: 13,
            lastOffset: s,
            lastStartLoc: o,
            lastEndLoc: o,
            braceNest: 0,
            inLinked: !1,
            text: ``
        },
        l = () => c,
        {
            onError: u
        } = t;

    function d(e, t, r, ...i) {
        let a = l();
        if (t.column += r, t.offset += r, u) {
            let r = so(e, n ? oo(a.startLoc, t) : null, {
                domain: _o,
                args: i
            });
            u(r)
        }
    }

    function f(e, t, r) {
        e.endLoc = a(), e.currentType = t;
        let i = {
            type: t
        };
        return n && (i.loc = oo(e.startLoc, e.endLoc)), r != null && (i.value = r), i
    }
    let p = e => f(e, 13);

    function m(e, t) {
        return e.currentChar() === t ? (e.next(), t) : (d(Y.EXPECTED_TOKEN, a(), 0, t), ``)
    }

    function h(e) {
        let t = ``;
        for (; e.currentPeek() === lo || e.currentPeek() === X;) t += e.currentPeek(), e.peek();
        return t
    }

    function g(e) {
        let t = h(e);
        return e.skipToPeek(), t
    }

    function _(e) {
        if (e === ho) return !1;
        let t = e.charCodeAt(0);
        return t >= 97 && t <= 122 || t >= 65 && t <= 90 || t === 95
    }

    function v(e) {
        if (e === ho) return !1;
        let t = e.charCodeAt(0);
        return t >= 48 && t <= 57
    }

    function y(e, t) {
        let {
            currentType: n
        } = t;
        if (n !== 2) return !1;
        h(e);
        let r = _(e.currentPeek());
        return e.resetPeek(), r
    }

    function b(e, t) {
        let {
            currentType: n
        } = t;
        if (n !== 2) return !1;
        h(e);
        let r = v(e.currentPeek() === `-` ? e.peek() : e.currentPeek());
        return e.resetPeek(), r
    }

    function x(e, t) {
        let {
            currentType: n
        } = t;
        if (n !== 2) return !1;
        h(e);
        let r = e.currentPeek() === go;
        return e.resetPeek(), r
    }

    function S(e, t) {
        let {
            currentType: n
        } = t;
        if (n !== 7) return !1;
        h(e);
        let r = e.currentPeek() === `.`;
        return e.resetPeek(), r
    }

    function C(e, t) {
        let {
            currentType: n
        } = t;
        if (n !== 8) return !1;
        h(e);
        let r = _(e.currentPeek());
        return e.resetPeek(), r
    }

    function w(e, t) {
        let {
            currentType: n
        } = t;
        if (n !== 7 && n !== 11) return !1;
        h(e);
        let r = e.currentPeek() === `:`;
        return e.resetPeek(), r
    }

    function T(e, t) {
        let {
            currentType: n
        } = t;
        if (n !== 9) return !1;
        let r = () => {
                let t = e.currentPeek();
                return t === `{` ? _(e.peek()) : t === `@` || t === `|` || t === `:` || t === `.` || t === lo || !t ? !1 : t === X ? (e.peek(), r()) : D(e, !1)
            },
            i = r();
        return e.resetPeek(), i
    }

    function E(e) {
        h(e);
        let t = e.currentPeek() === `|`;
        return e.resetPeek(), t
    }

    function D(e, t = !0) {
        let n = (t = !1, r = ``) => {
                let i = e.currentPeek();
                return i === `{` || i === `@` || !i ? t : i === `|` ? r !== lo && r !== X : i === lo ? (e.peek(), n(!0, lo)) : i !== X || (e.peek(), n(!0, X))
            },
            r = n();
        return t && e.resetPeek(), r
    }

    function O(e, t) {
        let n = e.currentChar();
        if (n !== ho) return t(n) ? (e.next(), n) : null
    }

    function ee(e) {
        let t = e.charCodeAt(0);
        return t >= 97 && t <= 122 || t >= 65 && t <= 90 || t >= 48 && t <= 57 || t === 95 || t === 36
    }

    function te(e) {
        return O(e, ee)
    }

    function ne(e) {
        let t = e.charCodeAt(0);
        return t >= 97 && t <= 122 || t >= 65 && t <= 90 || t >= 48 && t <= 57 || t === 95 || t === 36 || t === 45
    }

    function k(e) {
        return O(e, ne)
    }

    function re(e) {
        let t = e.charCodeAt(0);
        return t >= 48 && t <= 57
    }

    function A(e) {
        return O(e, re)
    }

    function ie(e) {
        let t = e.charCodeAt(0);
        return t >= 48 && t <= 57 || t >= 65 && t <= 70 || t >= 97 && t <= 102
    }

    function ae(e) {
        return O(e, ie)
    }

    function oe(e) {
        let t = ``,
            n = ``;
        for (; t = A(e);) n += t;
        return n
    }

    function j(e) {
        let t = ``;
        for (;;) {
            let n = e.currentChar();
            if (n === `\\`) {
                let r = e.peek();
                r === `{` || r === `}` || r === `@` || r === `|` || r === `\\` ? (t += n + r, e.next(), e.next()) : (e.resetPeek(), t += n, e.next())
            } else if (n === `{` || n === `}` || n === `@` || n === `|` || !n) break;
            else if (n === lo || n === X) {
                if (D(e)) t += n, e.next();
                else if (E(e)) break;
                else t += n, e.next()
            } else t += n, e.next()
        }
        return t
    }

    function se(e) {
        g(e);
        let t = ``,
            n = ``;
        for (; t = k(e);) n += t;
        let r = e.currentChar();
        if (r && r !== `}` && r !== ho && r !== lo && r !== X && r !== `　`) {
            let t = pe(e);
            return d(Y.INVALID_TOKEN_IN_PLACEHOLDER, a(), 0, n + t), n + t
        }
        return e.currentChar() === ho && d(Y.UNTERMINATED_CLOSING_BRACE, a(), 0), n
    }

    function ce(e) {
        g(e);
        let t = ``;
        return e.currentChar() === `-` ? (e.next(), t += `-${oe(e)}`) : t += oe(e), e.currentChar() === ho && d(Y.UNTERMINATED_CLOSING_BRACE, a(), 0), t
    }

    function M(e) {
        return e !== go && e !== X
    }

    function le(e) {
        g(e), m(e, `'`);
        let t = ``,
            n = ``;
        for (; t = O(e, M);) n += t === `\\` ? ue(e) : t;
        let r = e.currentChar();
        return r === X || r === ho ? (d(Y.UNTERMINATED_SINGLE_QUOTE_IN_PLACEHOLDER, a(), 0), r === X && (e.next(), m(e, `'`)), n) : (m(e, `'`), n)
    }

    function ue(e) {
        let t = e.currentChar();
        switch (t) {
            case `\\`:
            case `'`:
                return e.next(), `\\${t}`;
            case `u`:
                return de(e, t, 4);
            case `U`:
                return de(e, t, 6);
            default:
                return d(Y.UNKNOWN_ESCAPE_SEQUENCE, a(), 0, t), ``
        }
    }

    function de(e, t, n) {
        m(e, t);
        let r = ``;
        for (let i = 0; i < n; i++) {
            let n = ae(e);
            if (!n) {
                d(Y.INVALID_UNICODE_ESCAPE_SEQUENCE, a(), 0, `\\${t}${r}${e.currentChar()}`);
                break
            }
            r += n
        }
        return `\\${t}${r}`
    }

    function fe(e) {
        return e !== `{` && e !== `}` && e !== lo && e !== X
    }

    function pe(e) {
        g(e);
        let t = ``,
            n = ``;
        for (; t = O(e, fe);) n += t;
        return n
    }

    function me(e) {
        let t = ``,
            n = ``;
        for (; t = te(e);) n += t;
        return n
    }

    function he(e) {
        let t = n => {
            let r = e.currentChar();
            return r === `{` || r === `@` || r === `|` || r === `(` || r === `)` || !r || r === lo ? n : (n += r, e.next(), t(n))
        };
        return t(``)
    }

    function N(e) {
        g(e);
        let t = m(e, `|`);
        return g(e), t
    }

    function ge(e, t) {
        let n = null;
        switch (e.currentChar()) {
            case `{`:
                return t.braceNest >= 1 && d(Y.NOT_ALLOW_NEST_PLACEHOLDER, a(), 0), e.next(), n = f(t, 2, `{`), g(e), t.braceNest++, n;
            case `}`:
                return t.braceNest > 0 && t.currentType === 2 && d(Y.EMPTY_PLACEHOLDER, a(), 0), e.next(), n = f(t, 3, `}`), t.braceNest--, t.braceNest > 0 && g(e), t.inLinked && t.braceNest === 0 && (t.inLinked = !1), n;
            case `@`:
                return t.braceNest > 0 && d(Y.UNTERMINATED_CLOSING_BRACE, a(), 0), n = _e(e, t) || p(t), t.braceNest = 0, n;
            default: {
                let r = !0,
                    i = !0,
                    o = !0;
                if (E(e)) return t.braceNest > 0 && d(Y.UNTERMINATED_CLOSING_BRACE, a(), 0), n = f(t, 1, N(e)), t.braceNest = 0, t.inLinked = !1, n;
                if (t.braceNest > 0 && (t.currentType === 4 || t.currentType === 5 || t.currentType === 6)) return d(Y.UNTERMINATED_CLOSING_BRACE, a(), 0), t.braceNest = 0, ve(e, t);
                if (r = y(e, t)) return n = f(t, 4, se(e)), g(e), n;
                if (i = b(e, t)) return n = f(t, 5, ce(e)), g(e), n;
                if (o = x(e, t)) return n = f(t, 6, le(e)), g(e), n;
                if (!r && !i && !o) return n = f(t, 12, pe(e)), d(Y.INVALID_TOKEN_IN_PLACEHOLDER, a(), 0, n.value), g(e), n;
                break
            }
        }
        return n
    }

    function _e(e, t) {
        let {
            currentType: n
        } = t, r = null, i = e.currentChar();
        switch ((n === 7 || n === 8 || n === 11 || n === 9) && (i === X || i === lo) && d(Y.INVALID_LINKED_FORMAT, a(), 0), i) {
            case `@`:
                return e.next(), r = f(t, 7, `@`), t.inLinked = !0, r;
            case `.`:
                return g(e), e.next(), f(t, 8, `.`);
            case `:`:
                return g(e), e.next(), f(t, 9, `:`);
            default:
                return E(e) ? (r = f(t, 1, N(e)), t.braceNest = 0, t.inLinked = !1, r) : S(e, t) || w(e, t) ? (g(e), _e(e, t)) : C(e, t) ? (g(e), f(t, 11, me(e))) : T(e, t) ? (g(e), i === `{` ? ge(e, t) || r : f(t, 10, he(e))) : (n === 7 && d(Y.INVALID_LINKED_FORMAT, a(), 0), t.braceNest = 0, t.inLinked = !1, ve(e, t))
        }
    }

    function ve(e, t) {
        let n = {
            type: 13
        };
        if (t.braceNest > 0) return ge(e, t) || p(t);
        if (t.inLinked) return _e(e, t) || p(t);
        switch (e.currentChar()) {
            case `{`:
                return ge(e, t) || p(t);
            case `}`:
                return d(Y.UNBALANCED_CLOSING_BRACE, a(), 0), e.next(), f(t, 3, `}`);
            case `@`:
                return _e(e, t) || p(t);
            default:
                if (E(e)) return n = f(t, 1, N(e)), t.braceNest = 0, t.inLinked = !1, n;
                if (D(e)) return f(t, 0, j(e))
        }
        return n
    }

    function ye() {
        let {
            currentType: e,
            offset: t,
            startLoc: n,
            endLoc: o
        } = c;
        return c.lastType = e, c.lastOffset = t, c.lastStartLoc = n, c.lastEndLoc = o, c.offset = i(), c.startLoc = a(), r.currentChar() === ho ? f(c, 13) : ve(r, c)
    }
    return {
        nextToken: ye,
        currentOffset: i,
        currentPosition: a,
        context: l
    }
}
var yo = `parser`,
    bo = /(?:\\\\|\\'|\\u([0-9a-fA-F]{4})|\\U([0-9a-fA-F]{6}))/g,
    xo = /\\([\\@{}|])/g;

function So(e, t) {
    return t
}

function Co(e, t, n) {
    switch (e) {
        case `\\\\`:
            return `\\`;
        case `\\'`:
            return `'`;
        default: {
            let e = parseInt(t || n, 16);
            return e <= 55295 || e >= 57344 ? String.fromCodePoint(e) : `�`
        }
    }
}

function wo(e = {}) {
    let t = e.location !== !1,
        {
            onError: n
        } = e;

    function r(e, r, i, a, ...o) {
        let s = e.currentPosition();
        if (s.offset += a, s.column += a, n) {
            let e = so(r, t ? oo(i, s) : null, {
                domain: yo,
                args: o
            });
            n(e)
        }
    }

    function i(e, n, r) {
        let i = {
            type: e
        };
        return t && (i.start = n, i.end = n, i.loc = {
            start: r,
            end: r
        }), i
    }

    function a(e, n, r, i) {
        t && (e.end = n, e.loc && (e.loc.end = r))
    }

    function o(e, t) {
        let n = e.context(),
            r = i(3, n.offset, n.startLoc);
        return r.value = t.replace(xo, So), a(r, e.currentOffset(), e.currentPosition()), r
    }

    function s(e, t) {
        let {
            lastOffset: n,
            lastStartLoc: r
        } = e.context(), o = i(5, n, r);
        return o.index = parseInt(t, 10), e.nextToken(), a(o, e.currentOffset(), e.currentPosition()), o
    }

    function c(e, t) {
        let {
            lastOffset: n,
            lastStartLoc: r
        } = e.context(), o = i(4, n, r);
        return o.key = t, e.nextToken(), a(o, e.currentOffset(), e.currentPosition()), o
    }

    function l(e, t) {
        let {
            lastOffset: n,
            lastStartLoc: r
        } = e.context(), o = i(9, n, r);
        return o.value = t.replace(bo, Co), e.nextToken(), a(o, e.currentOffset(), e.currentPosition()), o
    }

    function u(e) {
        let t = e.nextToken(),
            n = e.context(),
            {
                lastOffset: o,
                lastStartLoc: s
            } = n,
            c = i(8, o, s);
        return t.type === 11 ? (t.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, n.lastStartLoc, 0, To(t)), c.value = t.value || ``, a(c, e.currentOffset(), e.currentPosition()), {
            node: c
        }) : (r(e, Y.UNEXPECTED_EMPTY_LINKED_MODIFIER, n.lastStartLoc, 0), c.value = ``, a(c, o, s), {
            nextConsumeToken: t,
            node: c
        })
    }

    function d(e, t) {
        let n = e.context(),
            r = i(7, n.offset, n.startLoc);
        return r.value = t, a(r, e.currentOffset(), e.currentPosition()), r
    }

    function f(e) {
        let t = e.context(),
            n = i(6, t.offset, t.startLoc),
            o = e.nextToken();
        if (o.type === 8) {
            let t = u(e);
            n.modifier = t.node, o = t.nextConsumeToken || e.nextToken()
        }
        switch (o.type !== 9 && r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(o)), o = e.nextToken(), o.type === 2 && (o = e.nextToken()), o.type) {
            case 10:
                o.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(o)), n.key = d(e, o.value || ``);
                break;
            case 4:
                o.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(o)), n.key = c(e, o.value || ``);
                break;
            case 5:
                o.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(o)), n.key = s(e, o.value || ``);
                break;
            case 6:
                o.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(o)), n.key = l(e, o.value || ``);
                break;
            default: {
                r(e, Y.UNEXPECTED_EMPTY_LINKED_KEY, t.lastStartLoc, 0);
                let s = e.context(),
                    c = i(7, s.offset, s.startLoc);
                return c.value = ``, a(c, s.offset, s.startLoc), n.key = c, a(n, s.offset, s.startLoc), {
                    nextConsumeToken: o,
                    node: n
                }
            }
        }
        return a(n, e.currentOffset(), e.currentPosition()), {
            node: n
        }
    }

    function p(e) {
        let t = e.context(),
            n = i(2, t.currentType === 1 ? e.currentOffset() : t.offset, t.currentType === 1 ? t.endLoc : t.startLoc);
        n.items = [];
        let u = null;
        do {
            let i = u || e.nextToken();
            switch (u = null, i.type) {
                case 0:
                    i.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(i)), n.items.push(o(e, i.value || ``));
                    break;
                case 5:
                    i.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(i)), n.items.push(s(e, i.value || ``));
                    break;
                case 4:
                    i.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(i)), n.items.push(c(e, i.value || ``));
                    break;
                case 6:
                    i.value ?? r(e, Y.UNEXPECTED_LEXICAL_ANALYSIS, t.lastStartLoc, 0, To(i)), n.items.push(l(e, i.value || ``));
                    break;
                case 7: {
                    let t = f(e);
                    n.items.push(t.node), u = t.nextConsumeToken || null;
                    break
                }
            }
        } while (t.currentType !== 13 && t.currentType !== 1);
        return a(n, t.currentType === 1 ? t.lastOffset : e.currentOffset(), t.currentType === 1 ? t.lastEndLoc : e.currentPosition()), n
    }

    function m(e, t, n, o) {
        let s = e.context(),
            c = o.items.length === 0,
            l = i(1, t, n);
        l.cases = [], l.cases.push(o);
        do {
            let t = p(e);
            c ||= t.items.length === 0, l.cases.push(t)
        } while (s.currentType !== 13);
        return c && r(e, Y.MUST_HAVE_MESSAGES_IN_PLURAL, n, 0), a(l, e.currentOffset(), e.currentPosition()), l
    }

    function h(e) {
        let t = e.context(),
            {
                offset: n,
                startLoc: r
            } = t,
            i = p(e);
        return t.currentType === 13 ? i : m(e, n, r, i)
    }

    function g(n) {
        let o = vo(n, H({}, e)),
            s = o.context(),
            c = i(0, s.offset, s.startLoc);
        return t && c.loc && (c.loc.source = n), c.body = h(o), e.onCacheKey && (c.cacheKey = e.onCacheKey(n)), s.currentType !== 13 && r(o, Y.UNEXPECTED_LEXICAL_ANALYSIS, s.lastStartLoc, 0, n[s.offset] || ``), a(c, o.currentOffset(), o.currentPosition()), c
    }
    return {
        parse: g
    }
}

function To(e) {
    if (e.type === 13) return `EOF`;
    let t = (e.value || ``).replace(/\r?\n/gu, `\\n`);
    return t.length > 10 ? t.slice(0, 9) + `…` : t
}

function Eo(e, t = {}) {
    let n = {
        ast: e,
        helpers: new Set
    };
    return {
        context: () => n,
        helper: e => (n.helpers.add(e), e)
    }
}

function Do(e, t) {
    for (let n = 0; n < e.length; n++) Oo(e[n], t)
}

function Oo(e, t) {
    switch (e.type) {
        case 1:
            Do(e.cases, t), t.helper(`plural`);
            break;
        case 2:
            Do(e.items, t);
            break;
        case 6:
            Oo(e.key, t), t.helper(`linked`), t.helper(`type`);
            break;
        case 5:
            t.helper(`interpolate`), t.helper(`list`);
            break;
        case 4:
            t.helper(`interpolate`), t.helper(`named`)
    }
}

function ko(e, t = {}) {
    let n = Eo(e);
    n.helper(`normalize`), e.body && Oo(e.body, n);
    let r = n.context();
    e.helpers = Array.from(r.helpers)
}

function Ao(e) {
    let t = e.body;
    return t.type === 2 ? jo(t) : t.cases.forEach(e => jo(e)), e
}

function jo(e) {
    if (e.items.length === 1) {
        let t = e.items[0];
        (t.type === 3 || t.type === 9) && (e.static = t.value, delete t.value)
    } else {
        let t = [];
        for (let n = 0; n < e.items.length; n++) {
            let r = e.items[n];
            if (r.type !== 3 && r.type !== 9 || r.value == null) break;
            t.push(r.value)
        }
        if (t.length === e.items.length) {
            e.static = $t(t);
            for (let t = 0; t < e.items.length; t++) {
                let n = e.items[t];
                (n.type === 3 || n.type === 9) && delete n.value
            }
        }
    }
}

function Mo(e) {
    switch (e.t = e.type, e.type) {
        case 0: {
            let t = e;
            Mo(t.body), t.b = t.body, delete t.body;
            break
        }
        case 1: {
            let t = e,
                n = t.cases;
            for (let e = 0; e < n.length; e++) Mo(n[e]);
            t.c = n, delete t.cases;
            break
        }
        case 2: {
            let t = e,
                n = t.items;
            for (let e = 0; e < n.length; e++) Mo(n[e]);
            t.i = n, delete t.items, t.static && (t.s = t.static, delete t.static);
            break
        }
        case 3:
        case 9:
        case 8:
        case 7: {
            let t = e;
            t.value && (t.v = t.value, delete t.value);
            break
        }
        case 6: {
            let t = e;
            Mo(t.key), t.k = t.key, delete t.key, t.modifier && (Mo(t.modifier), t.m = t.modifier, delete t.modifier);
            break
        }
        case 5: {
            let t = e;
            t.i = t.index, delete t.index;
            break
        }
        case 4: {
            let t = e;
            t.k = t.key, delete t.key;
            break
        }
    }
    delete e.type
}

function No(e, t) {
    let {
        filename: n,
        breakLineCode: r,
        needIndent: i
    } = t, a = t.location !== !1, o = {
        filename: n,
        code: ``,
        column: 1,
        line: 1,
        offset: 0,
        map: void 0,
        breakLineCode: r,
        needIndent: i,
        indentLevel: 0
    };
    a && e.loc && (o.source = e.loc.source);
    let s = () => o;

    function c(e, t) {
        o.code += e
    }

    function l(e, t = !0) {
        let n = t ? r : ``;
        c(i ? n + `  `.repeat(e) : n)
    }

    function u(e = !0) {
        let t = ++o.indentLevel;
        e && l(t)
    }

    function d(e = !0) {
        let t = --o.indentLevel;
        e && l(t)
    }

    function f() {
        l(o.indentLevel)
    }
    return {
        context: s,
        push: c,
        indent: u,
        deindent: d,
        newline: f,
        helper: e => `_${e}`,
        needIndent: () => o.needIndent
    }
}

function Po(e, t) {
    let {
        helper: n
    } = e;
    e.push(`${n(`linked`)}(`), Ro(e, t.key), t.modifier ? (e.push(`, `), Ro(e, t.modifier), e.push(`, _type`)) : e.push(`, undefined, _type`), e.push(`)`)
}

function Fo(e, t) {
    let {
        helper: n,
        needIndent: r
    } = e;
    e.push(`${n(`normalize`)}([`), e.indent(r());
    let i = t.items.length;
    for (let n = 0; n < i && (Ro(e, t.items[n]), n !== i - 1); n++) e.push(`, `);
    e.deindent(r()), e.push(`])`)
}

function Io(e, t) {
    let {
        helper: n,
        needIndent: r
    } = e;
    if (t.cases.length > 1) {
        e.push(`${n(`plural`)}([`), e.indent(r());
        let i = t.cases.length;
        for (let n = 0; n < i && (Ro(e, t.cases[n]), n !== i - 1); n++) e.push(`, `);
        e.deindent(r()), e.push(`])`)
    }
}

function Lo(e, t) {
    t.body ? Ro(e, t.body) : e.push(`null`)
}

function Ro(e, t) {
    let {
        helper: n
    } = e;
    switch (t.type) {
        case 0:
            Lo(e, t);
            break;
        case 1:
            Io(e, t);
            break;
        case 2:
            Fo(e, t);
            break;
        case 6:
            Po(e, t);
            break;
        case 8:
            e.push(JSON.stringify(t.value), t);
            break;
        case 7:
            e.push(JSON.stringify(t.value), t);
            break;
        case 5:
            e.push(`${n(`interpolate`)}(${n(`list`)}(${t.index}))`, t);
            break;
        case 4:
            e.push(`${n(`interpolate`)}(${n(`named`)}(${JSON.stringify(t.key)}))`, t);
            break;
        case 9:
            e.push(JSON.stringify(t.value), t);
            break;
        case 3:
            e.push(JSON.stringify(t.value), t)
    }
}
var zo = (e, t = {}) => {
    let n = W(t.mode) ? t.mode : `normal`,
        r = W(t.filename) ? t.filename : `message.intl`;
    t.sourceMap;
    let i = t.breakLineCode == null ? n === `arrow` ? `;` : `
` : t.breakLineCode,
        a = t.needIndent ? t.needIndent : n !== `arrow`,
        o = e.helpers || [],
        s = No(e, {
            filename: r,
            breakLineCode: i,
            needIndent: a
        });
    s.push(n === `normal` ? `function __msg__ (ctx) {` : `(ctx) => {`), s.indent(a), o.length > 0 && (s.push(`const { ${$t(o.map(e=>`${e}: _${e}`),`, `)} } = ctx`), s.newline()), s.push(`return `), Ro(s, e), s.deindent(a), s.push(`}`), delete e.helpers;
    let {
        code: c,
        map: l
    } = s.context();
    return {
        ast: e,
        code: c,
        map: l ? l.toJSON() : void 0
    }
};

function Bo(e, t = {}) {
    let n = H({}, t),
        r = !!n.jit,
        i = !!n.minify,
        a = n.optimize == null || n.optimize,
        o = wo(n).parse(e);
    return r ? (a && Ao(o), i && Mo(o), {
        ast: o,
        code: ``
    }) : (ko(o, n), zo(o, n))
}

function Vo(e) {
    return B(e) && Zo(e) === 0 && (R(e, `b`) || R(e, `body`))
}
var Ho = [`b`, `body`];

function Uo(e) {
    return is(e, Ho)
}
var Wo = [`c`, `cases`];

function Go(e) {
    return is(e, Wo, [])
}
var Ko = [`s`, `static`];

function qo(e) {
    return is(e, Ko)
}
var Jo = [`i`, `items`];

function Yo(e) {
    return is(e, Jo, [])
}
var Xo = [`t`, `type`];

function Zo(e) {
    return is(e, Xo)
}
var Qo = [`v`, `value`];

function $o(e, t) {
    let n = is(e, Qo);
    if (n != null) return n;
    throw os(t)
}
var es = [`m`, `modifier`];

function ts(e) {
    return is(e, es)
}
var ns = [`k`, `key`];

function rs(e) {
    let t = is(e, ns);
    if (t) return t;
    throw os(6)
}

function is(e, t, n) {
    for (let n = 0; n < t.length; n++) {
        let r = t[n];
        if (R(e, r) && e[r] != null) return e[r]
    }
    return n
}
var as = [...Ho, ...Wo, ...Ko, ...Jo, ...ns, ...es, ...Qo, ...Xo];

function os(e) {
    return Error(`unhandled node type: ${e}`)
}

function ss(e) {
    return t => cs(t, e)
}

function cs(e, t) {
    let n = Uo(t);
    if (n == null) throw os(0);
    if (Zo(n) === 1) {
        let t = Go(n);
        return e.plural(t.reduce((t, n) => [...t, ls(e, n)], []))
    }
    return ls(e, n)
}

function ls(e, t) {
    let n = qo(t);
    if (n != null) return e.type === `text` ? n : e.normalize([n]);
    {
        let n = Yo(t).reduce((t, n) => [...t, us(e, n)], []);
        return e.normalize(n)
    }
}

function us(e, t) {
    let n = Zo(t);
    switch (n) {
        case 3:
            return $o(t, n);
        case 9:
            return $o(t, n);
        case 4: {
            let r = t;
            if (R(r, `k`) && r.k) return e.interpolate(e.named(r.k));
            if (R(r, `key`) && r.key) return e.interpolate(e.named(r.key));
            throw os(n)
        }
        case 5: {
            let r = t;
            if (R(r, `i`) && q(r.i)) return e.interpolate(e.list(r.i));
            if (R(r, `index`) && q(r.index)) return e.interpolate(e.list(r.index));
            throw os(n)
        }
        case 6: {
            let n = t,
                r = ts(n),
                i = rs(n);
            return e.linked(us(e, i), r ? us(e, r) : void 0, e.type)
        }
        case 7:
            return $o(t, n);
        case 8:
            return $o(t, n);
        default:
            throw Error(`unhandled node on format message part: ${n}`)
    }
}
var ds = e => e,
    fs = U();

function ps(e, t = {}) {
    let n = !1,
        r = t.onError || co;
    return t.onError = e => {
        n = !0, r(e)
    }, {
        ...Bo(e, t),
        detectError: n
    }
}

function ms(e, t) {
    if (W(e)) {
        G(t.warnHtmlMessage) && t.warnHtmlMessage;
        let n = (t.onCacheKey || ds)(e),
            r = fs[n];
        if (r) return r;
        let {
            ast: i,
            detectError: a
        } = ps(e, {
            ...t,
            location: !1,
            jit: !0
        }), o = ss(i);
        return a ? o : fs[n] = o
    } {
        let t = e.cacheKey;
        return t ? fs[t] || (fs[t] = ss(e)) : ss(e)
    }
}
var Z = {
    INVALID_ARGUMENT: 17,
    INVALID_DATE_ARGUMENT: 18,
    INVALID_ISO_DATE_ARGUMENT: 19,
    NOT_SUPPORT_NON_STRING_MESSAGE: 20,
    NOT_SUPPORT_LOCALE_PROMISE_VALUE: 21,
    NOT_SUPPORT_LOCALE_ASYNC_FUNCTION: 22,
    NOT_SUPPORT_LOCALE_TYPE: 23
};

function hs(e) {
    return so(e, null, void 0)
}
Z.INVALID_ARGUMENT, Z.INVALID_DATE_ARGUMENT, Z.INVALID_ISO_DATE_ARGUMENT, Z.NOT_SUPPORT_NON_STRING_MESSAGE, Z.NOT_SUPPORT_LOCALE_PROMISE_VALUE, Z.NOT_SUPPORT_LOCALE_ASYNC_FUNCTION, Z.NOT_SUPPORT_LOCALE_TYPE;

function gs(e, t) {
    return t.locale == null ? vs(e.locale) : vs(t.locale)
}
var _s;

function vs(e) {
    if (W(e)) return e;
    if (V(e)) {
        if (e.resolvedOnce && _s != null) return _s;
        if (e.constructor.name === `Function`) {
            let t = e();
            if (gn(t)) throw hs(Z.NOT_SUPPORT_LOCALE_PROMISE_VALUE);
            return _s = t
        }
        throw hs(Z.NOT_SUPPORT_LOCALE_ASYNC_FUNCTION)
    }
    throw hs(Z.NOT_SUPPORT_LOCALE_TYPE)
}

function ys(e, t, n) {
    return [...new Set([n, ...z(t) ? t : B(t) ? Object.keys(t).filter(e => e !== "default") : W(t) ? [t] : [n]])]
}

function bs(e, t, n) {
    let r = W(n) ? n : Is,
        i = e;
    i.__localeChainCache ||= new Map;
    let a = cn(t),
        o = i.__localeChainCache.get(r);
    o || (o = new Map, i.__localeChainCache.set(r, o));
    let s = o.get(a);
    if (s) return s;
    let c = [],
        l = [n];
    for (; z(l);) l = xs(c, l, t);
    let u = z(t) || !K(t) ? t : t.default ? t.default : null;
    return l = W(u) ? [u] : u, z(l) && xs(c, l, !1), o.set(a, c), c
}

function xs(e, t, n) {
    let r = !0;
    for (let i = 0; i < t.length && G(r); i++) {
        let a = t[i];
        W(a) && (r = Ss(e, t[i], n))
    }
    return r
}

function Ss(e, t, n) {
    let r, i = t.split(`-`);
    do r = Cs(e, i.join(`-`), n), i.splice(-1, 1); while (i.length && r === !0);
    return r
}

function Cs(e, t, n) {
    let r = !1;
    if (!e.includes(t) && (r = !0, t)) {
        r = t[t.length - 1] !== `!`;
        let i = t.replace(/!/g, ``);
        e.push(i), (z(n) || K(n)) && n[i] && (r = n[i])
    }
    return r
}
var ws = [];
ws[0] = {
    w: [0],
    i: [3, 0],
    "[": [4],
    o: [7]
}, ws[1] = {
    w: [1],
    ".": [2],
    "[": [4],
    o: [7]
}, ws[2] = {
    w: [2],
    i: [3, 0],
    0: [3, 0]
}, ws[3] = {
    i: [3, 0],
    0: [3, 0],
    w: [1, 1],
    ".": [2, 1],
    "[": [4, 1],
    o: [7, 1]
}, ws[4] = {
    "'": [5, 0],
    '"': [6, 0],
    "[": [4, 2],
    "]": [1, 3],
    o: 8,
    l: [4, 0]
}, ws[5] = {
    "'": [4, 0],
    o: 8,
    l: [5, 0]
}, ws[6] = {
    '"': [4, 0],
    o: 8,
    l: [6, 0]
};
var Ts = /^\s?(?:true|false|-?[\d.]+|'[^']*'|"[^"]*")\s?$/;

function Es(e) {
    return Ts.test(e)
}

function Ds(e) {
    let t = e.charCodeAt(0);
    return t === e.charCodeAt(e.length - 1) && (t === 34 || t === 39) ? e.slice(1, -1) : e
}

function Os(e) {
    if (e == null) return `o`;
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
            return `i`;
        case 9:
        case 10:
        case 13:
        case 160:
        case 65279:
        case 8232:
        case 8233:
            return `w`
    }
    return `i`
}

function ks(e) {
    let t = e.trim();
    return e.charAt(0) === `0` && isNaN(parseInt(e)) ? !1 : Es(t) ? Ds(t) : `*` + t
}

function As(e) {
    let t = [],
        n = -1,
        r = 0,
        i = 0,
        a, o, s, c, l, u, d, f = [];
    f[0] = () => {
        o === void 0 ? o = s : o += s
    }, f[1] = () => {
        o !== void 0 && (t.push(o), o = void 0)
    }, f[2] = () => {
        f[0](), i++
    }, f[3] = () => {
        if (i > 0) i--, r = 4, f[0]();
        else {
            if (i = 0, o === void 0 || (o = ks(o), o === !1)) return !1;
            f[1]()
        }
    };

    function p() {
        let t = e[n + 1];
        if (r === 5 && t === `'` || r === 6 && t === `"`) return n++, s = `\\` + t, f[0](), !0
    }
    for (; r !== null;)
        if (n++, a = e[n], !(a === `\\` && p())) {
            if (c = Os(a), d = ws[r], l = d[c] || d.l || 8, l === 8 || (r = l[0], l[1] !== void 0 && (u = f[l[1]], u && (s = a, u() === !1)))) return;
            if (r === 7) return t
        }
}
var js = new Map;

function Ms(e, t) {
    return B(e) ? e[t] : null
}

function Ns(e, t) {
    if (!B(e)) return null;
    let n = js.get(t);
    if (n || (n = As(t), n && js.set(t, n)), !n) return null;
    let r = n.length,
        i = e,
        a = 0;
    for (; a < r;) {
        let e = n[a];
        if (as.includes(e) && Vo(i) || !B(i) || !R(i, e)) return null;
        let t = i[e];
        if (t === void 0 || V(i)) return null;
        i = t, a++
    }
    return i
}
var Ps = {
    NOT_FOUND_KEY: 1,
    FALLBACK_TO_TRANSLATE: 2,
    CANNOT_FORMAT_NUMBER: 3,
    FALLBACK_TO_NUMBER_FORMAT: 4,
    CANNOT_FORMAT_DATE: 5,
    FALLBACK_TO_DATE_FORMAT: 6,
    EXPERIMENTAL_CUSTOM_MESSAGE_COMPILER: 7,
    INVALID_NUMBER_ARGUMENT: 8,
    INVALID_DATE_ARGUMENT: 9
};
Ps.NOT_FOUND_KEY, Ps.FALLBACK_TO_TRANSLATE, Ps.CANNOT_FORMAT_NUMBER, Ps.FALLBACK_TO_NUMBER_FORMAT, Ps.CANNOT_FORMAT_DATE, Ps.FALLBACK_TO_DATE_FORMAT, Ps.EXPERIMENTAL_CUSTOM_MESSAGE_COMPILER, Ps.INVALID_NUMBER_ARGUMENT, Ps.INVALID_DATE_ARGUMENT;
var Fs = `11.4.10`,
    Is = `en-US`,
    Ls = e => `${e.charAt(0).toLocaleUpperCase()}${e.substr(1)}`;

function Rs() {
    return {
        upper: (e, t) => t === `text` && W(e) ? e.toUpperCase() : t === `vnode` && B(e) && `__v_isVNode` in e ? e.children.toUpperCase() : e,
        lower: (e, t) => t === `text` && W(e) ? e.toLowerCase() : t === `vnode` && B(e) && `__v_isVNode` in e ? e.children.toLowerCase() : e,
        capitalize: (e, t) => t === `text` && W(e) ? Ls(e) : t === `vnode` && B(e) && `__v_isVNode` in e ? Ls(e.children) : e
    }
}
var zs;

function Bs(e) {
    zs = e
}
var Vs;

function Hs(e) {
    Vs = e
}
var Us;

function Ws(e) {
    Us = e
}
var Gs = null,
    Ks = e => {
        Gs = e
    },
    qs = () => Gs,
    Js = 0;

function Ys(e = {}) {
    let t = V(e.onWarn) ? e.onWarn : jn,
        n = W(e.version) ? e.version : Fs,
        r = W(e.locale) || V(e.locale) ? e.locale : Is,
        i = V(r) ? Is : r,
        a = z(e.fallbackLocale) || K(e.fallbackLocale) || W(e.fallbackLocale) || e.fallbackLocale === !1 ? e.fallbackLocale : i,
        o = K(e.messages) ? e.messages : Xs(i),
        s = K(e.datetimeFormats) ? e.datetimeFormats : Xs(i),
        c = K(e.numberFormats) ? e.numberFormats : Xs(i),
        l = H(U(), e.modifiers, Rs()),
        u = e.pluralRules || U(),
        d = V(e.missing) ? e.missing : null,
        f = G(e.missingWarn) || _n(e.missingWarn) ? e.missingWarn : !0,
        p = G(e.fallbackWarn) || _n(e.fallbackWarn) ? e.fallbackWarn : !0,
        m = !!e.fallbackFormat,
        h = !!e.unresolving,
        g = V(e.postTranslation) ? e.postTranslation : null,
        _ = K(e.processor) ? e.processor : null,
        v = !G(e.warnHtmlMessage) || e.warnHtmlMessage,
        y = !!e.escapeParameter,
        b = V(e.messageCompiler) ? e.messageCompiler : zs,
        x = V(e.messageResolver) ? e.messageResolver : Vs || Ms,
        S = V(e.localeFallbacker) ? e.localeFallbacker : Us || ys,
        C = B(e.fallbackContext) ? e.fallbackContext : void 0,
        w = e,
        T = B(w.__datetimeFormatters) ? w.__datetimeFormatters : new Map,
        E = B(w.__numberFormatters) ? w.__numberFormatters : new Map,
        D = B(w.__meta) ? w.__meta : {};
    Js++;
    let O = {
        version: n,
        cid: Js,
        locale: r,
        fallbackLocale: a,
        messages: o,
        modifiers: l,
        pluralRules: u,
        missing: d,
        missingWarn: f,
        fallbackWarn: p,
        fallbackFormat: m,
        unresolving: h,
        postTranslation: g,
        processor: _,
        warnHtmlMessage: v,
        escapeParameter: y,
        messageCompiler: b,
        messageResolver: x,
        localeFallbacker: S,
        fallbackContext: C,
        onWarn: t,
        __meta: D
    };
    return O.datetimeFormats = s, O.numberFormats = c, O.__datetimeFormatters = T, O.__numberFormatters = E, O
}
var Xs = e => ({
    [e]: U()
});

function Zs(e, t, n, r, i) {
    let {
        missing: a,
        onWarn: o
    } = e;
    if (a !== null) {
        let r = a(e, n, t, i);
        return W(r) ? r : t
    }
    return t
}

function Qs(e, t, n) {
    let r = e;
    r.__localeChainCache = new Map, e.localeFallbacker(e, n, t)
}

function $s(e, t) {
    return e !== t && e.split(`-`)[0] === t.split(`-`)[0]
}

function ec(e, t) {
    let n = t.indexOf(e);
    if (n === -1) return !1;
    for (let r = n + 1; r < t.length; r++)
        if ($s(e, t[r])) return !0;
    return !1
}

function tc(e, t, n, r, i, a, o) {
    let {
        fallbackLocale: s,
        localeFallbacker: c,
        onWarn: l
    } = e, u = c(e, s, n);
    for (let n = 0; n < u.length; n++) {
        let a = u[n],
            s = (r[a] || {})[t];
        if (K(s) && W(a)) return a;
        Zs(e, t, a, i, o)
    }
    return null
}

function nc(e, t, n) {
    let r = `${e}__${t}`;
    return K(n) && !on(n) && (r = `${r}__${JSON.stringify(n)}`), r
}

function rc(e, t, n) {
    for (let r in n) {
        let n = `${t}__${r}`;
        for (let t of e.keys())(t === n || t.startsWith(`${n}__`)) && e.delete(t)
    }
}

function ic(e, t, n, r) {
    let [, i, a, o] = e, s = n;
    return W(i) ? t.key = i : K(i) && Object.keys(i).forEach(e => {
        r.includes(e) ? s[e] = i[e] : t[e] = i[e]
    }), W(a) ? t.locale = a : K(a) && (s = a), K(o) && (s = o), s
}
var ac = typeof Intl < `u`;
ac && Intl.DateTimeFormat, ac && Intl.NumberFormat;

function oc(e, ...t) {
    let {
        datetimeFormats: n,
        unresolving: r,
        onWarn: i
    } = e, {
        __datetimeFormatters: a
    } = e;
    if (!W(t[0]) && !hn(t[0]) && !q(t[0])) return ``;
    let [o, s, c, l] = cc(...t), u = G(c.missingWarn) ? c.missingWarn : e.missingWarn, d = G(c.fallbackWarn) ? c.fallbackWarn : e.fallbackWarn, f = !!c.part, p = gs(e, c);
    if (!W(o) || o === ``) {
        let e = new Intl.DateTimeFormat(p.replace(/!/g, ``), l);
        return f ? e.formatToParts(s) : e.format(s)
    }
    let m = tc(e, o, p, n, u, d, `datetime format`);
    if (!W(m)) return r ? -1 : o;
    let h = n[m][o],
        g = nc(m, o, l),
        _ = a.get(g);
    return _ || (_ = new Intl.DateTimeFormat(m, H({}, h, l)), a.set(g, _)), f ? _.formatToParts(s) : _.format(s)
}
var sc = [`localeMatcher`, `weekday`, `era`, `year`, `month`, `day`, `hour`, `minute`, `second`, `timeZoneName`, `formatMatcher`, `hour12`, `timeZone`, `dateStyle`, `timeStyle`, `calendar`, `dayPeriod`, `numberingSystem`, `hourCycle`, `fractionalSecondDigits`];

function cc(...e) {
    let [t] = e, n = U(), r = U(), i;
    if (W(t)) {
        let e = t.match(/(\d{4}-\d{2}-\d{2})(T|\s)?(.*)/);
        if (!e) throw hs(Z.INVALID_ISO_DATE_ARGUMENT);
        let n = e[3] ? e[3].trim().startsWith(`T`) ? `${e[1].trim()}${e[3].trim()}` : `${e[1].trim()}T${e[3].trim()}` : e[1].trim();
        i = new Date(n);
        try {
            i.toISOString()
        } catch {
            throw hs(Z.INVALID_ISO_DATE_ARGUMENT)
        }
    } else if (hn(t)) {
        if (isNaN(t.getTime())) throw hs(Z.INVALID_DATE_ARGUMENT);
        i = t
    } else if (q(t)) i = t;
    else throw hs(Z.INVALID_ARGUMENT);
    let a = ic(e, n, r, sc);
    return [n.key || ``, i, n, a]
}

function lc(e, t, n) {
    rc(e.__datetimeFormatters, t, n)
}

function uc(e, ...t) {
    let {
        numberFormats: n,
        unresolving: r,
        onWarn: i
    } = e, {
        __numberFormatters: a
    } = e;
    if (!q(t[0])) return ``;
    let [o, s, c, l] = fc(...t), u = G(c.missingWarn) ? c.missingWarn : e.missingWarn, d = G(c.fallbackWarn) ? c.fallbackWarn : e.fallbackWarn, f = !!c.part, p = gs(e, c);
    if (!W(o) || o === ``) {
        let e = new Intl.NumberFormat(p.replace(/!/g, ``), l);
        return f ? e.formatToParts(s) : e.format(s)
    }
    let m = tc(e, o, p, n, u, d, `number format`);
    if (!W(m)) return r ? -1 : o;
    let h = n[m][o],
        g = nc(m, o, l),
        _ = a.get(g);
    return _ || (_ = new Intl.NumberFormat(m, H({}, h, l)), a.set(g, _)), f ? _.formatToParts(s) : _.format(s)
}
var dc = [`localeMatcher`, `style`, `currency`, `currencyDisplay`, `currencySign`, `useGrouping`, `minimumIntegerDigits`, `minimumFractionDigits`, `maximumFractionDigits`, `minimumSignificantDigits`, `maximumSignificantDigits`, `compactDisplay`, `notation`, `signDisplay`, `unit`, `unitDisplay`, `roundingMode`, `roundingPriority`, `roundingIncrement`, `trailingZeroDisplay`];

function fc(...e) {
    let [t] = e, n = U(), r = U();
    if (!q(t)) throw hs(Z.INVALID_ARGUMENT);
    let i = t,
        a = ic(e, n, r, dc);
    return [n.key || ``, i, n, a]
}

function pc(e, t, n) {
    rc(e.__numberFormatters, t, n)
}
var mc = e => e,
    hc = e => ``,
    gc = `text`,
    _c = e => e.length === 0 ? `` : $t(e),
    vc = Rn;

function yc(e, t) {
    return e = Math.abs(e), t === 2 ? e === 1 ? 0 : 1 : Math.min(e, 2)
}

function bc(e) {
    let t = q(e.pluralIndex) ? e.pluralIndex : -1;
    return q(e.named?.count) ? e.named.count : q(e.named?.n) ? e.named.n : t
}

function xc(e = {}) {
    let t = e.locale,
        n = bc(e),
        r = W(t) && V(e.pluralRules?.[t]) ? e.pluralRules[t] : yc,
        i = r === yc ? void 0 : yc,
        a = e => e[r(n, e.length, i)],
        o = e.list || [],
        s = e => o[e],
        c = e.named || U();
    q(e.pluralIndex) && (c.count ||= e.pluralIndex, c.n ||= e.pluralIndex);
    let l = e => c[e];

    function u(t, n) {
        return (V(e.messages) ? e.messages(t, !!n) : B(e.messages) ? e.messages[t] : !1) || (e.parent ? e.parent.message(t) : hc)
    }
    let d = t => e.modifiers ? e.modifiers[t] : mc,
        f = V(e.processor?.normalize) ? e.processor.normalize : _c,
        p = V(e.processor?.interpolate) ? e.processor.interpolate : vc,
        m = {
            list: s,
            named: l,
            plural: a,
            linked: (e, ...t) => {
                let [n, r] = t, i = `text`, a = ``;
                t.length === 1 ? B(n) ? (a = n.modifier || a, i = n.type || i) : W(n) && (a = n || a) : t.length === 2 && (W(n) && (a = n || a), W(r) && (i = r || i));
                let o = u(e, !0)(m),
                    s = o === `` || o === void 0 ? e : o,
                    c = i === `vnode` && z(s) && a ? s[0] : s;
                return a ? d(a)(c, i) : c
            },
            message: u,
            type: W(e.processor?.type) ? e.processor.type : gc,
            interpolate: p,
            normalize: f,
            values: H(U(), o, c)
        };
    return m
}
var Sc = () => ``,
    Cc = e => V(e);

function wc(e, ...t) {
    let {
        fallbackFormat: n,
        postTranslation: r,
        unresolving: i,
        messageCompiler: a,
        fallbackLocale: o,
        messages: s
    } = e, [c, l] = kc(...t), u = G(l.missingWarn) ? l.missingWarn : e.missingWarn, d = G(l.fallbackWarn) ? l.fallbackWarn : e.fallbackWarn, f = G(l.escapeParameter) ? l.escapeParameter : e.escapeParameter, p = !!l.resolvedMessage, m = W(l.default) || G(l.default) ? G(l.default) ? a ? c : () => c : l.default : n ? a ? c : () => c : null, h = n || m != null && (W(m) || V(m)), g = gs(e, l);
    f && Tc(l);
    let [_, v, y] = p ? [c, g, s[g] || U()] : Ec(e, c, g, o, d, u), b = _, x = c;
    if (!p && !(W(b) || Vo(b) || Cc(b)) && h && (b = m, x = b), !p && (!(W(b) || Vo(b) || Cc(b)) || !W(v))) return i ? -1 : c;
    let S = !1,
        C = Cc(b) ? b : Dc(e, c, v, b, x, () => {
            S = !0
        });
    if (S) return b;
    let w = Oc(e, C, xc(jc(e, v, y, l))),
        T = r ? r(w, c) : w;
    return f && W(T) && (T = Jn(T)), T
}

function Tc(e) {
    z(e.list) ? e.list = e.list.map(e => W(e) ? sn(e) : e) : B(e.named) && Object.keys(e.named).forEach(t => {
        W(e.named[t]) && (e.named[t] = sn(e.named[t]))
    })
}

function Ec(e, t, n, r, i, a) {
    let {
        messages: o,
        onWarn: s,
        messageResolver: c,
        localeFallbacker: l
    } = e, u = l(e, r, n), d = U(), f, p = null;
    for (let n = 0; n < u.length && (f = u[n], d = o[f] || U(), (p = c(d, t)) === null && (p = d[t]), !(W(p) || Vo(p) || Cc(p))); n++)
        if (!ec(f, u)) {
            let n = Zs(e, t, f, a, `translate`);
            n !== t && (p = n)
        } return [p, f, d]
}

function Dc(e, t, n, r, i, a) {
    let {
        messageCompiler: o,
        warnHtmlMessage: s
    } = e;
    if (Cc(r)) {
        let e = r;
        return e.locale = e.locale || n, e.key = e.key || t, e
    }
    if (o == null) {
        let e = (() => r);
        return e.locale = n, e.key = t, e
    }
    let c = o(r, Ac(e, n, i, r, s, a));
    return c.locale = n, c.key = t, c.source = r, c
}

function Oc(e, t, n) {
    return t(n)
}

function kc(...e) {
    let [t, n, r] = e, i = U();
    if (!W(t) && !q(t) && !Cc(t) && !Vo(t)) throw hs(Z.INVALID_ARGUMENT);
    let a = q(t) ? String(t) : (Cc(t), t);
    return q(n) ? i.plural = n : W(n) ? i.default = n : K(n) && !on(n) ? i.named = n : z(n) && (i.list = n), q(r) ? i.plural = r : W(r) ? i.default = r : K(r) && H(i, r), [a, i]
}

function Ac(e, t, n, r, i, a) {
    return {
        locale: t,
        key: n,
        warnHtmlMessage: i,
        onError: e => {
            throw a && a(e), e
        },
        onCacheKey: e => dn(t, n, e)
    }
}

function jc(e, t, n, r) {
    let {
        modifiers: i,
        pluralRules: a,
        messageResolver: o,
        fallbackLocale: s,
        fallbackWarn: c,
        missingWarn: l,
        fallbackContext: u
    } = e, d = {
        locale: t,
        modifiers: i,
        pluralRules: a,
        messages: (r, i) => {
            let a = o(n, r);
            if (a == null && (u || i)) {
                let [n, , i] = Ec(u || e, r, t, s, c, l);
                a = n ?? o(i, r)
            }
            if (W(a) || Vo(a)) {
                let n = !1,
                    i = Dc(e, r, t, a, r, () => {
                        n = !0
                    });
                return n ? Sc : i
            }
            return Cc(a) ? a : Sc
        }
    };
    return e.processor && (d.processor = e.processor), r.list && (d.list = r.list), r.named && (d.named = r.named), q(r.plural) && (d.pluralIndex = r.plural), d
}
var Mc = `11.4.10`,
    Q = {
        UNEXPECTED_RETURN_TYPE: 24,
        INVALID_ARGUMENT: 25,
        MUST_BE_CALL_SETUP_TOP: 26,
        NOT_INSTALLED: 27,
        REQUIRED_VALUE: 28,
        INVALID_VALUE: 29,
        CANNOT_SETUP_VUE_DEVTOOLS_PLUGIN: 30,
        NOT_INSTALLED_WITH_PROVIDE: 31,
        UNEXPECTED_ERROR: 32,
        NOT_COMPATIBLE_LEGACY_VUE_I18N: 33,
        NOT_AVAILABLE_COMPOSITION_IN_LEGACY: 34
    };

function $(e, ...t) {
    return so(e, null, void 0)
}
Q.UNEXPECTED_RETURN_TYPE, Q.INVALID_ARGUMENT, Q.MUST_BE_CALL_SETUP_TOP, Q.NOT_INSTALLED, Q.UNEXPECTED_ERROR, Q.REQUIRED_VALUE, Q.INVALID_VALUE, Q.CANNOT_SETUP_VUE_DEVTOOLS_PLUGIN, Q.NOT_INSTALLED_WITH_PROVIDE, Q.NOT_COMPATIBLE_LEGACY_VUE_I18N, Q.NOT_AVAILABLE_COMPOSITION_IN_LEGACY;
var Nc = En(`__translateVNode`),
    Pc = En(`__datetimeParts`),
    Fc = En(`__numberParts`),
    Ic = En(`__setPluralRules`);
En(`__intlifyMeta`);
var Lc = En(`__injectWithOption`),
    Rc = En(`__dispose`),
    zc = {
        FALLBACK_TO_ROOT: 10,
        NOT_FOUND_PARENT_SCOPE: 11,
        IGNORE_OBJ_FLATTEN: 12,
        DEPRECATE_LEGACY_MODE: 13,
        DEPRECATE_TRANSLATE_CUSTOME_DIRECTIVE: 14,
        DUPLICATE_USE_I18N_CALLING: 15
    };
zc.FALLBACK_TO_ROOT, zc.NOT_FOUND_PARENT_SCOPE, zc.IGNORE_OBJ_FLATTEN, zc.DEPRECATE_LEGACY_MODE, zc.DEPRECATE_TRANSLATE_CUSTOME_DIRECTIVE, zc.DUPLICATE_USE_I18N_CALLING;
var Bc = null;
{
    let e = tr().__VUE_INSTANCE_SETTERS__;
    z(e) && e.push(e => {
        Bc = e
    })
}

function Vc(e) {
    if (!B(e) || Vo(e)) return e;
    for (let t in e)
        if (R(e, t)) {
            if (!t.includes(`.`)) B(e[t]) && Vc(e[t]);
            else {
                let n = t.split(`.`),
                    r = n.length - 1,
                    i = e,
                    a = !1;
                for (let e = 0; e < r; e++) {
                    if (n[e] === `__proto__`) throw Error(`unsafe key: ${n[e]}`);
                    if (n[e] in i || (i[n[e]] = U()), !B(i[n[e]])) {
                        a = !0;
                        break
                    }
                    i = i[n[e]]
                }
                if (a || (Vo(i) ? as.includes(n[r]) || delete e[t] : (i[n[r]] = e[t], delete e[t])), !Vo(i)) {
                    let e = i[n[r]];
                    B(e) && Vc(e)
                }
            }
        } return e
}

function Hc(e, t) {
    let {
        messages: n,
        __i18n: r,
        messageResolver: i,
        flatJson: a
    } = t, o = K(n) ? n : z(r) ? U() : {
        [e]: U()
    };
    if (z(r) && r.forEach(e => {
            if (`locale` in e && `resource` in e) {
                let {
                    locale: t,
                    resource: n
                } = e;
                t ? (o[t] = o[t] || U(), an(n, o[t])) : an(n, o)
            } else W(e) && an(JSON.parse(e), o)
        }), i == null && a)
        for (let e in o) R(o, e) && Vc(o[e]);
    return o
}

function Uc(e) {
    return e.type
}

function Wc(e, t, n) {
    let r = B(t.messages) ? t.messages : U();
    `__i18nGlobal` in n && (r = Hc(e.locale.value, {
        messages: r,
        __i18n: n.__i18nGlobal
    }));
    let i = Object.keys(r);
    if (i.length && i.forEach(t => {
            e.mergeLocaleMessage(t, r[t])
        }), B(t.datetimeFormats)) {
        let n = Object.keys(t.datetimeFormats);
        n.length && n.forEach(n => {
            e.mergeDateTimeFormat(n, t.datetimeFormats[n])
        })
    }
    if (B(t.numberFormats)) {
        let n = Object.keys(t.numberFormats);
        n.length && n.forEach(n => {
            e.mergeNumberFormat(n, t.numberFormats[n])
        })
    }
}

function Gc(e) {
    return c(f, null, e, 0)
}

function Kc() {
    return Bc ?? u()
}
var qc = () => [],
    Jc = () => !1,
    Yc = 0;

function Xc(e) {
    return ((t, n, r, i) => e(n, r, Kc() || void 0, i))
}

function Zc(e = {}) {
    let {
        __root: t,
        __injectWithOption: r
    } = e, i = t === void 0, o = e.flatJson, s = mn ? a : n, c = !G(e.inheritLocale) || e.inheritLocale, u = s(t && c ? t.locale.value : W(e.locale) ? e.locale : Is), d = s(t && c ? t.fallbackLocale.value : W(e.fallbackLocale) || z(e.fallbackLocale) || K(e.fallbackLocale) || e.fallbackLocale === !1 ? e.fallbackLocale : u.value), f = s(Hc(u.value, e)), p = s(K(e.datetimeFormats) ? e.datetimeFormats : {
        [u.value]: {}
    }), m = s(K(e.numberFormats) ? e.numberFormats : {
        [u.value]: {}
    }), h = t ? t.missingWarn : G(e.missingWarn) || _n(e.missingWarn) ? e.missingWarn : !0, g = t ? t.fallbackWarn : G(e.fallbackWarn) || _n(e.fallbackWarn) ? e.fallbackWarn : !0, _ = t ? t.fallbackRoot : !G(e.fallbackRoot) || e.fallbackRoot, v = !!e.fallbackFormat, y = V(e.missing) ? e.missing : null, b = V(e.missing) ? Xc(e.missing) : null, x = V(e.postTranslation) ? e.postTranslation : null, S = t ? t.warnHtmlMessage : !G(e.warnHtmlMessage) || e.warnHtmlMessage, C = !!e.escapeParameter, w = t ? t.modifiers : K(e.modifiers) ? e.modifiers : {}, T = e.pluralRules || t && t.pluralRules, E;
    E = (() => {
        i && Ks(null);
        let t = {
            version: Mc,
            locale: u.value,
            fallbackLocale: d.value,
            messages: f.value,
            modifiers: w,
            pluralRules: T,
            missing: b === null ? void 0 : b,
            missingWarn: h,
            fallbackWarn: g,
            fallbackFormat: v,
            unresolving: !0,
            postTranslation: x === null ? void 0 : x,
            warnHtmlMessage: S,
            escapeParameter: C,
            messageResolver: e.messageResolver,
            messageCompiler: e.messageCompiler,
            __meta: {
                framework: `vue`
            }
        };
        t.datetimeFormats = p.value, t.numberFormats = m.value, t.__datetimeFormatters = K(E) ? E.__datetimeFormatters : void 0, t.__numberFormatters = K(E) ? E.__numberFormatters : void 0;
        let n = Ys(t);
        return i && Ks(n), n
    })(), Qs(E, u.value, d.value);

    function D() {
        return [u.value, d.value, f.value, p.value, m.value]
    }
    let O = l({
            get: () => u.value,
            set: e => {
                E.locale = e, u.value = e
            }
        }),
        ee = l({
            get: () => d.value,
            set: e => {
                E.fallbackLocale = e, d.value = e, Qs(E, u.value, e)
            }
        }),
        te = l(() => f.value),
        ne = l(() => p.value),
        k = l(() => m.value);

    function A() {
        return V(x) ? x : null
    }

    function ie(e) {
        x = e, E.postTranslation = e
    }

    function ae() {
        return y
    }

    function oe(e) {
        e !== null && (b = Xc(e)), y = e, E.missing = b
    }
    let j = (e, n, r, a, o, s) => {
        D();
        let c;
        try {
            i || (E.fallbackContext = t ? qs() : void 0), c = e(E)
        } finally {
            i || (E.fallbackContext = void 0)
        }
        if (r !== `translate exists` && q(c) && c === -1 || r === `translate exists` && !c) {
            let [e, r] = n();
            return t && _ ? a(t) : o(e)
        }
        if (s(c)) return c;
        throw $(Q.UNEXPECTED_RETURN_TYPE)
    };

    function se(...e) {
        return j(t => Reflect.apply(wc, null, [t, ...e]), () => kc(...e), `translate`, t => Reflect.apply(t.t, t, [...e]), e => e, e => W(e))
    }

    function ce(...e) {
        let [t, n, r] = e;
        if (r && !B(r)) throw $(Q.INVALID_ARGUMENT);
        return se(t, n, H({
            resolvedMessage: !0
        }, r || {}))
    }

    function M(...e) {
        return j(t => Reflect.apply(oc, null, [t, ...e]), () => cc(...e), `datetime format`, t => Reflect.apply(t.d, t, [...e]), () => ``, e => W(e) || z(e))
    }

    function le(...e) {
        return j(t => Reflect.apply(uc, null, [t, ...e]), () => fc(...e), `number format`, t => Reflect.apply(t.n, t, [...e]), () => ``, e => W(e) || z(e))
    }

    function ue(e) {
        return e.map(e => W(e) || q(e) || G(e) ? Gc(String(e)) : e)
    }
    let de = {
        normalize: ue,
        interpolate: e => e,
        type: `vnode`
    };

    function fe(...e) {
        return j(t => {
            let n, r = t;
            try {
                r.processor = de, n = Reflect.apply(wc, null, [r, ...e])
            } finally {
                r.processor = null
            }
            return n
        }, () => kc(...e), `translate`, t => t[Nc](...e), e => [Gc(e)], e => z(e))
    }

    function pe(...e) {
        return j(t => Reflect.apply(uc, null, [t, ...e]), () => fc(...e), `number format`, t => t[Fc](...e), qc, e => W(e) || z(e))
    }

    function me(...e) {
        return j(t => Reflect.apply(oc, null, [t, ...e]), () => cc(...e), `datetime format`, t => t[Pc](...e), qc, e => W(e) || z(e))
    }

    function he(e) {
        T = e, E.pluralRules = T
    }

    function N(e, t) {
        return j(() => {
            if (!e) return !1;
            let n = W(t) ? t : u.value,
                r = W(t) ? [n] : bs(E, d.value, n);
            for (let t = 0; t < r.length; t++) {
                let n = ve(r[t]),
                    i = E.messageResolver(n, e);
                if (i === null && (i = n[e]), Vo(i) || Cc(i) || W(i)) return !0
            }
            return !1
        }, () => [e], `translate exists`, n => Reflect.apply(n.te, n, [e, t]), Jc, e => G(e))
    }

    function ge(e) {
        let t = null,
            n = bs(E, d.value, u.value);
        for (let r = 0; r < n.length; r++) {
            let i = f.value[n[r]] || {},
                a = E.messageResolver(i, e);
            if (a != null) {
                t = a;
                break
            }
        }
        return t
    }

    function _e(e) {
        return ge(e) ?? (t && t.tm(e) || {})
    }

    function ve(e) {
        return f.value[e] || {}
    }

    function ye(e, t) {
        if (o) {
            let n = {
                [e]: t
            };
            for (let e in n) R(n, e) && Vc(n[e]);
            t = n[e]
        }
        f.value[e] = t, E.messages = f.value
    }

    function be(e, t) {
        f.value[e] = f.value[e] || {};
        let n = {
            [e]: t
        };
        if (o)
            for (let e in n) R(n, e) && Vc(n[e]);
        t = n[e], an(t, f.value[e]), E.messages = f.value
    }

    function xe(e) {
        return p.value[e] || {}
    }

    function Se(e, t) {
        p.value[e] = t, E.datetimeFormats = p.value, lc(E, e, t)
    }

    function Ce(e, t) {
        p.value[e] = H(p.value[e] || {}, t), E.datetimeFormats = p.value, lc(E, e, t)
    }

    function we(e) {
        return m.value[e] || {}
    }

    function Te(e, t) {
        m.value[e] = t, E.numberFormats = m.value, pc(E, e, t)
    }

    function Ee(e, t) {
        m.value[e] = H(m.value[e] || {}, t), E.numberFormats = m.value, pc(E, e, t)
    }
    Yc++, t && mn && (re(t.locale, e => {
        c && (u.value = e, E.locale = e, Qs(E, u.value, d.value))
    }), re(t.fallbackLocale, e => {
        c && (d.value = e, E.fallbackLocale = e, Qs(E, u.value, d.value))
    }));
    let P = {
        id: Yc,
        locale: O,
        fallbackLocale: ee,
        get inheritLocale() {
            return c
        },
        set inheritLocale(e) {
            c = e, e && t && (u.value = t.locale.value, d.value = t.fallbackLocale.value, Qs(E, u.value, d.value))
        },
        get availableLocales() {
            return Object.keys(f.value).sort()
        },
        messages: te,
        get modifiers() {
            return w
        },
        get pluralRules() {
            return T || {}
        },
        get isGlobal() {
            return i
        },
        get missingWarn() {
            return h
        },
        set missingWarn(e) {
            h = e, E.missingWarn = h
        },
        get fallbackWarn() {
            return g
        },
        set fallbackWarn(e) {
            g = e, E.fallbackWarn = g
        },
        get fallbackRoot() {
            return _
        },
        set fallbackRoot(e) {
            _ = e
        },
        get fallbackFormat() {
            return v
        },
        set fallbackFormat(e) {
            v = e, E.fallbackFormat = v
        },
        get warnHtmlMessage() {
            return S
        },
        set warnHtmlMessage(e) {
            S = e, E.warnHtmlMessage = e
        },
        get escapeParameter() {
            return C
        },
        set escapeParameter(e) {
            C = e, E.escapeParameter = e
        },
        t: se,
        getLocaleMessage: ve,
        setLocaleMessage: ye,
        mergeLocaleMessage: be,
        getPostTranslationHandler: A,
        setPostTranslationHandler: ie,
        getMissingHandler: ae,
        setMissingHandler: oe,
        [Ic]: he
    };
    return P.datetimeFormats = ne, P.numberFormats = k, P.rt = ce, P.te = N, P.tm = _e, P.d = M, P.n = le, P.getDateTimeFormat = xe, P.setDateTimeFormat = Se, P.mergeDateTimeFormat = Ce, P.getNumberFormat = we, P.setNumberFormat = Te, P.mergeNumberFormat = Ee, P[Lc] = r, P[Nc] = fe, P[Pc] = me, P[Fc] = pe, P
}
var Qc = {
    tag: {
        type: [String, Object]
    },
    locale: {
        type: String
    },
    scope: {
        type: String,
        validator: e => e === `parent` || e === `global`,
        default: `parent`
    },
    i18n: {
        type: Object
    }
};

function $c({
    slots: e
}, t) {
    return t.length === 1 && t[0] === "default" ? (e.default ? e.default() : []).reduce((e, t) => [...e, ...t.type === se ? t.children : [t]], []) : t.reduce((t, n) => {
        let r = e[n];
        return r && (t[n] = r()), t
    }, U())
}

function el() {
    return se
}
var tl = N({
    name: `i18n-t`,
    props: H({
        keypath: {
            type: String,
            required: !0
        },
        plural: {
            type: [Number, String],
            validator: e => q(e) || !isNaN(e)
        }
    }, Qc),
    setup(e, t) {
        let {
            slots: n,
            attrs: r
        } = t, i = e.i18n || fl({
            useScope: e.scope,
            __useComponent: !0
        });
        return () => {
            let a = () => {
                    let r = Object.keys(n).filter(e => e[0] !== `_`),
                        a = U();
                    e.locale && (a.locale = e.locale), e.plural !== void 0 && (a.plural = W(e.plural) ? +e.plural : e.plural);
                    let o = $c(t, r);
                    return i[Nc](e.keypath, o, a)
                },
                o = H(U(), r),
                s = W(e.tag) || B(e.tag) ? e.tag : el();
            return B(s) ? b(s, o, {
                default: a
            }) : b(s, o, a())
        }
    }
});

function nl(e) {
    return z(e) && !W(e[0])
}

function rl(e, t, n, r) {
    let {
        slots: i,
        attrs: a
    } = t;
    return () => {
        let t = () => {
                let t = {
                        part: !0
                    },
                    a = U();
                e.locale && (t.locale = e.locale), W(e.format) ? t.key = e.format : B(e.format) && (W(e.format.key) && (t.key = e.format.key), a = Object.keys(e.format).reduce((t, r) => n.includes(r) ? H(U(), t, {
                    [r]: e.format[r]
                }) : t, U()));
                let o = r(e.value, t, a),
                    s = [t.key];
                return z(o) ? s = o.map((e, t) => {
                    let n = i[e.type],
                        r = n ? n({
                            [e.type]: e.value,
                            index: t,
                            parts: o
                        }) : [e.value];
                    return nl(r) && (r[0].key = `${e.type}-${t}`), r
                }) : W(o) && (s = [o]), s
            },
            o = H(U(), a),
            s = W(e.tag) || B(e.tag) ? e.tag : el();
        return B(s) ? b(s, o, {
            default: t
        }) : b(s, o, t())
    }
}
var il = N({
    name: `i18n-n`,
    props: H({
        value: {
            type: Number,
            required: !0
        },
        format: {
            type: [String, Object]
        }
    }, Qc),
    setup(e, t) {
        let n = e.i18n || fl({
            useScope: e.scope,
            __useComponent: !0
        });
        return rl(e, t, dc, (...e) => n[Fc](...e))
    }
});

function al(e, t) {
    let n = e;
    if (e.mode === `composition`) return n.__getInstance(t) || e.global;
    {
        let r = n.__getInstance(t);
        return r == null ? e.global.__composer : r.__composer
    }
}

function ol(e) {
    let t = t => {
        let {
            instance: n,
            value: r
        } = t;
        if (!n || !n.$) throw $(Q.UNEXPECTED_ERROR);
        let i = al(e, n.$),
            a = sl(r);
        return [Reflect.apply(i.t, i, [...cl(a)]), i]
    };
    return {
        created: (e, n) => {
            let [r, i] = t(n);
            mn && (e.__i18nWatcher = re(i.locale, () => {
                n.instance && n.instance.$forceUpdate()
            })), e.__composer = i, e.textContent = r
        },
        unmounted: e => {
            mn && e.__i18nWatcher && (e.__i18nWatcher(), e.__i18nWatcher = void 0, delete e.__i18nWatcher), e.__composer && (e.__composer = void 0, delete e.__composer)
        },
        beforeUpdate: (e, {
            value: t
        }) => {
            if (e.__composer) {
                let n = e.__composer,
                    r = sl(t);
                e.textContent = Reflect.apply(n.t, n, [...cl(r)])
            }
        },
        getSSRProps: e => {
            let [n] = t(e);
            return {
                textContent: n
            }
        }
    }
}

function sl(e) {
    if (W(e)) return {
        path: e
    };
    if (K(e)) {
        if (!(`path` in e)) throw $(Q.REQUIRED_VALUE, `path`);
        return e
    }
    throw $(Q.INVALID_VALUE)
}

function cl(e) {
    let {
        path: t,
        locale: n,
        args: r,
        choice: i,
        plural: a
    } = e, o = {}, s = r || {};
    return W(n) && (o.locale = n), q(i) && (o.plural = i), q(a) && (o.plural = a), [t, s, o]
}

function ll(e, t, ...n) {
    let r = K(n[0]) ? n[0] : {};
    (!G(r.globalInstall) || r.globalInstall) && ([tl.name, `I18nT`].forEach(t => e.component(t, tl)), [il.name, `I18nN`].forEach(t => e.component(t, il)), [Cl.name, `I18nD`].forEach(t => e.component(t, Cl))), e.directive(`t`, ol(t))
}
var ul = En(`global-vue-i18n`);

function dl(e = {}) {
    let t = !G(e.globalInjection) || e.globalInjection,
        n = new Map,
        [r, i] = pl(e, !1),
        a = En(``);

    function o(e) {
        return n.get(e) || null
    }

    function s(e, t) {
        n.set(e, t)
    }

    function c(e) {
        n.delete(e)
    }
    let l = {
        get mode() {
            return `composition`
        },
        async install(e, ...n) {
            if (e.__VUE_I18N_SYMBOL__ = a, e.provide(e.__VUE_I18N_SYMBOL__, l), K(n[0])) {
                let e = n[0];
                l.__composerExtend = e.__composerExtend, l.__vueI18nExtend = e.__vueI18nExtend
            }
            let r = null;
            t && (r = Sl(e, l.global)), ll(e, l, ...n);
            let i = e.unmount;
            e.unmount = () => {
                r && r(), l.dispose(), i()
            }
        },
        get global() {
            return i
        },
        dispose() {
            r.stop()
        },
        __instances: n,
        __getInstance: o,
        __setInstance: s,
        __deleteInstance: c
    };
    return l
}

function fl(e = {}) {
    let t = Kc();
    if (t == null) throw $(Q.MUST_BE_CALL_SETUP_TOP);
    if (!t.isCE && t.appContext.app != null && !t.appContext.app.__VUE_I18N_SYMBOL__) throw $(Q.NOT_INSTALLED);
    let n = ml(t),
        r = gl(n),
        i = Uc(t),
        a = hl(e, i);
    if (a === `global`) return Wc(r, e, i), r;
    if (a === `parent`) {
        let i = _l(n, t, e.__useComponent);
        return i ??= r, i
    }
    if (a === `isolated`) {
        if (n.mode !== `composition`) throw $(Q.NOT_AVAILABLE_COMPOSITION_IN_LEGACY);
        let i = n,
            a = H({}, e);
        a.__root = _l(n, t) || r;
        let o = Zc(a);
        return i.__composerExtend && (o[Rc] = i.__composerExtend(o)), _() && y(() => {
            let e = o[Rc];
            e && (e(), delete o[Rc])
        }), o
    }
    let o = n,
        s = o.__getInstance(t);
    if (s == null) {
        let n = H({}, e);
        `__i18n` in i && (n.__i18n = i.__i18n), r && (n.__root = r), s = Zc(n), o.__composerExtend && (s[Rc] = o.__composerExtend(s)), yl(o, t, s), o.__setInstance(t, s)
    }
    return s
}

function pl(e, t) {
    let n = Oe(),
        r = n.run(() => Zc(e));
    if (r == null) throw $(Q.UNEXPECTED_ERROR);
    return [n, r]
}

function ml(e) {
    let t = h(e.isCE ? ul : e.appContext.app.__VUE_I18N_SYMBOL__);
    if (!t) throw $(e.isCE ? Q.NOT_INSTALLED_WITH_PROVIDE : Q.UNEXPECTED_ERROR);
    return t
}

function hl(e, t) {
    return on(e) ? `__i18n` in t ? `local` : `global` : e.useScope ? e.useScope : `local`
}

function gl(e) {
    return e.mode === `composition` ? e.global : e.global.__composer
}

function _l(e, t, n = !1) {
    let r = null,
        i = t.root,
        a = vl(t, n);
    for (; a != null;) {
        let t = e;
        if (e.mode === `composition` && (r = t.__getInstance(a)), r != null || i === a) break;
        a = a.parent
    }
    return r
}

function vl(e, t = !1) {
    return e == null ? null : t && e.vnode.ctx || e.parent
}

function yl(e, t, n) {
    ye(() => {}, t), O(() => {
        let r = n;
        e.__deleteInstance(t);
        let i = r[Rc];
        i && (i(), delete r[Rc])
    }, t)
}
var bl = [`locale`, `fallbackLocale`, `availableLocales`],
    xl = [`t`, `rt`, `d`, `n`, `tm`, `te`];

function Sl(e, t) {
    let n = Object.create(null);
    return bl.forEach(e => {
        let r = Object.getOwnPropertyDescriptor(t, e);
        if (!r) throw $(Q.UNEXPECTED_ERROR);
        let i = P(r.value) ? {
            get() {
                return r.value.value
            },
            set(e) {
                r.value.value = e
            }
        } : {
            get() {
                return r.get && r.get()
            }
        };
        Object.defineProperty(n, e, i)
    }), e.config.globalProperties.$i18n = n, xl.forEach(n => {
        let r = Object.getOwnPropertyDescriptor(t, n);
        if (!r || !r.value) throw $(Q.UNEXPECTED_ERROR);
        Object.defineProperty(e.config.globalProperties, `$${n}`, r)
    }), () => {
        delete e.config.globalProperties.$i18n, xl.forEach(t => {
            delete e.config.globalProperties[`$${t}`]
        })
    }
}
var Cl = N({
    name: `i18n-d`,
    props: H({
        value: {
            type: [Number, Date],
            required: !0
        },
        format: {
            type: [String, Object]
        }
    }, Qc),
    setup(e, t) {
        let n = e.i18n || fl({
            useScope: e.scope,
            __useComponent: !0
        });
        return rl(e, t, sc, (...e) => n[Pc](...e))
    }
});
Bs(ms), Hs(Ns), Ws(bs);

function wl(e, {
    extendComposer: t,
    extendComposerInstance: n
}) {
    let r = Oe(),
        i = e.install.bind(e);
    e.install = (a, ...o) => {
        let s = H({}, o[0]);
        s.__composerExtend = t => (n(t, ka(e)), () => {}), e.mode === `legacy` && (s.__vueI18nExtend = e => (n(e, ka(e)), () => {})), Reflect.apply(i, e, [a, s]);
        let c = ka(e);
        if (r.run(() => {
                t(c), e.mode === `legacy` && `__composer` in e.global && n(e.global, ka(e.global))
            }), e.mode === `composition` && a.config.globalProperties.$i18n != null && n(a.config.globalProperties.$i18n, c), a.unmount) {
            let e = a.unmount.bind(a);
            a.unmount = () => {
                r.stop(), e()
            }
        }
    }
}
var Tl = async e => {
    let t = await Sa(Cn);
    t.locale = e || t.locale || `en-US`, t.defaultLocale = e, t.fallbackLocale ??= !1, t.messages ??= {};
    for (let e of bn) t.messages[e] ??= {};
    return t
}, El = A({
    name: `i18n:plugin`,
    parallel: !1,
    async setup(e) {
        let t, n;
        Object.defineProperty(e.versions, "nuxtI18n", {
            get: () => `10.6.0`
        });
        let r = k(e._id),
            i = Aa(r),
            s = r.ssrContext?.event?.context?.nuxtI18n?.vueI18nOptions,
            c = Zn(Xn({
                xForwardedHost: !0
            }).host, i.defaultLocale),
            u = s || ([t, n] = o(() => Tl(c)), t = await t, n(), t),
            d = Fa();
        d.value ??= kn(u.fallbackLocale), On(bn.filter(Ba).map(e => `/_i18n/${{de:`e3b0c442`,en:`e3b0c442`,es:`e3b0c442`,fr:`e3b0c442`,it:`e3b0c442`,pt:`e3b0c442`}[e]}/${e}/messages.json`));
        let f = dl(u),
            p = $a(Hn(r), ja(r), r),
            m = Va(r, f, u.defaultLocale, !!u.flatJson);
        r._nuxtI18n = m, wl(f, {
            extendComposer(e) {
                e.locales = l(() => i.locales.map(e => rn(e, i.domainLocales))), e.localeCodes = l(() => bn);
                let t = a(m.getBaseUrl());
                e.baseUrl = l(() => t.value), re(e.locale, () => t.value = m.getBaseUrl()), e.strategy = `prefix`, e.localeProperties = l(() => rn(Kn.find(t => t.code === e.locale.value) || {
                    code: e.locale.value,
                    domains: [],
                    defaultForDomains: []
                }, i.domainLocales)), e.setLocale = async e => {
                    await to(r, e), await r.runWithContext(() => ro(r, r.$router.currentRoute.value, e))
                }, e.loadLocaleMessages = m.loadMessages, e.differentDomains = !1, e.defaultLocale = u.defaultLocale, e.getBrowserLocale = () => er(p.navigator()), e.getLocaleCookie = () => er(p.cookie()), e.setLocaleCookie = m.setCookieLocale, e.finalizePendingLocaleChange = async () => {
                    f.__pendingLocale && await f.__resolvePendingLocalePromise?.()
                }, e.waitForPendingLocaleChange = async () => {
                    await f?.__pendingLocalePromise
                }
            },
            extendComposerInstance(e, t) {
                let n = [
                    [`locales`, () => t.locales],
                    [`localeCodes`, () => t.localeCodes],
                    [`baseUrl`, () => t.baseUrl],
                    [`strategy`, () => `prefix`],
                    [`localeProperties`, () => t.localeProperties],
                    [`setLocale`, () => e => Reflect.apply(t.setLocale, t, [e])],
                    [`loadLocaleMessages`, () => e => Reflect.apply(t.loadLocaleMessages, t, [e])],
                    [`differentDomains`, () => !1],
                    [`defaultLocale`, () => t.defaultLocale],
                    [`getBrowserLocale`, () => () => Reflect.apply(t.getBrowserLocale, t, [])],
                    [`getLocaleCookie`, () => () => Reflect.apply(t.getLocaleCookie, t, [])],
                    [`setLocaleCookie`, () => e => Reflect.apply(t.setLocaleCookie, t, [e])],
                    [`finalizePendingLocaleChange`, () => () => Reflect.apply(t.finalizePendingLocaleChange, t, [])],
                    [`waitForPendingLocaleChange`, () => () => Reflect.apply(t.waitForPendingLocaleChange, t, [])]
                ];
                for (let [t, r] of n) Object.defineProperty(e, t, {
                    get: r
                })
            }
        }), r.vueApp.use(f), Object.defineProperty(r, "$i18n", {
            get: () => Oa(f)
        }), r.provide(`localeHead`, e => wn(r._nuxtI18n.composableCtx, e)), r.provide(`localePath`, Gn(r)), r.provide(`localeRoute`, Sn(r)), r.provide(`routeBaseName`, Nn(r)), r.provide(`getRouteBaseName`, Nn(r)), r.provide(`switchLocalePath`, Yn(r))
    }
}, 1), Dl = `nuxt-i18n-slp`, Ol = new RegExp([`<!--${Dl}-\\[(\\w+)\\]-->`, `.+?`, `<!--/${Dl}-->`].join(``), `g`), kl = A({
    name: `i18n:plugin:switch-locale-path-ssr`,
    dependsOn: [`i18n:plugin`],
    setup(e) {
        let t = k(e._id),
            n = Yn(t);
        t.hook(`app:rendered`, e => {
            e.renderResult?.html != null && (e.renderResult.html = e.renderResult.html.replaceAll(Ol, (e, t) => {
                let r = Pa(n(t ?? ``));
                return e.replace(/href="([^"]+)"/, () => `href="${r||`#`}" `)
            }))
        })
    }
}), Al = A({
    name: `i18n:plugin:preload`,
    dependsOn: [`i18n:plugin`],
    async setup(e) {}
}, 1), jl = A(() => {
    let e = e => {
        if (e.button !== 1) return;
        let t = e.target,
            n = t && t.closest ? t.closest(`a.mimic`) : null;
        n && (e.preventDefault(), e.stopPropagation(), n.click())
    };
    document.body.addEventListener(`auxclick`, e, !0), document.body.addEventListener(`mousedown`, e, !0)
}), Ml = A(() => {
    let e = document;
    if (e.documentElement.dataset.youtubeLazyBound === `1`) return;
    e.documentElement.dataset.youtubeLazyBound = `1`, e.addEventListener(`click`, function(t) {
        let i = t.target.closest(`.youtube.lazy`);
        if (!i) return;
        t.preventDefault(), t.stopPropagation();
        let a = i.closest(`.listing-news`) !== null,
            o = !1;
        e.querySelectorAll(`.youtube.playing`).forEach(function(e) {
            if (e === i) return;
            let t = e.querySelector(`.youtube-close`)?.dataset.youtubeId;
            t && (a ? n(e, t) : r(e), o = !0)
        });
        let s = i.dataset.youtubeId;
        if (!s) return;
        let c = document.createElement(`iframe`);
        c.src = `https://www.youtube-nocookie.com/embed/` + s + `?autoplay=1&enablejsapi=1`, c.setAttribute(`frameborder`, `0`), c.setAttribute(`allowfullscreen`, `true`), c.setAttribute(`allow`, `accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture`), c.setAttribute(`loading`, `lazy`);
        let l = document.createElement(`div`);
        l.className = `youtube-close`, l.dataset.youtubeId = s, i.classList.remove(`lazy`), i.classList.add(`playing`), i.innerHTML = ``, i.append(l), i.append(c);
        let u = i.closest(`.item`);
        if (u && u.classList.add(`video-ready`), document.body.classList.add(`video-opened`), a && o) {
            let e = i,
                t = window.scrollY || document.documentElement.scrollTop;
            e && window.scrollTo({
                top: e.getBoundingClientRect().top + t - 200,
                behavior: `smooth`
            })
        }
    }, !0), e.addEventListener(`click`, function(e) {
        let t = e.target.closest(`.youtube-close`);
        if (!t) return;
        e.preventDefault(), e.stopPropagation();
        let r = t.closest(`.youtube.playing`);
        if (!r) return;
        let i = t.dataset.youtubeId;
        i && n(r, i)
    }, !0), L().beforeEach(t);

    function t() {
        e.querySelectorAll(`.youtube.playing`).forEach(function(e) {
            let t = e.querySelector(`.youtube-close`)?.dataset.youtubeId;
            t && n(e, t)
        })
    }

    function n(t, n) {
        let r = document.createElement(`button`);
        r.type = `button`, r.className = `lazy-youtube-button`;
        let i = document.createElement(`img`),
            a = `https://img.youtube.com/vi/` + n + `/maxresdefault.jpg`,
            o = `https://img.youtube.com/vi/` + n + `/hqdefault.jpg`;
        i.src = a, i.alt = `Youtube video`, i.loading = `lazy`, i.addEventListener(`load`, function e() {
            i.naturalWidth <= 120 && (i.src = o), i.removeEventListener(`load`, e)
        });
        let s = document.createElement(`span`);
        s.className = `lazy-youtube-play`, r.append(i, s), t.innerHTML = ``, t.classList.remove(`playing`), t.classList.add(`lazy`), t.append(r);
        let c = t.closest(`.item`);
        c && c.classList.remove(`video-ready`), e.querySelectorAll(`.youtube.playing`).length === 0 && document.body.classList.remove(`video-opened`)
    }

    function r(e) {
        let t = e.querySelector(`iframe`);
        t && t.contentWindow && t.contentWindow.postMessage(JSON.stringify({
            event: `command`,
            func: `pauseVideo`,
            args: []
        }), `*`)
    }
});

function Nl() {
    let e = Object.freeze({
            NEWS_DISABLE_COMMENTS: `news_disable_comments`,
            NEWS_ADMIN: `news_admin`,
            NEWS_TRANSLATIONS: `news_translations`
        }),
        t = Pn(`permissions`, () => []);

    function n(e) {
        t.value = e
    }

    function r(e) {
        return t.value ? [e, `*`].some(e => t.value.includes(e)) : !1
    }
    return {
        Permissions: e,
        userPermissions: t,
        setPermissions: n,
        hasPermission: r
    }
}

function Pl() {
    let e = Pn(`emojis`, () => []);

    function t(t) {
        e.value = t
    }
    return {
        emojis: e,
        setEmojis: t
    }
}

function Fl() {
    let e = Pn(`client`, () => {});

    function t(t) {
        e.value = {
            last_visit: t
        }
    }
    return {
        client: e,
        setClientLastVisit: t
    }
}

function Il() {
    let e = Pn(`user`, () => null);

    function t(t) {
        e.value = t
    }

    function n() {
        e.value = null
    }
    let r = l(() => !!e.value?.user_id);
    return {
        user: e,
        setUser: t,
        isUserLogged: r,
        isUserAllowedToComment: l(() => r.value && e.value.feedback),
        clearUser: n
    }
}

function Ll() {
    function e(e) {
        window.webkit && window.webkit.messageHandlers && window.webkit.messageHandlers.IGABridge ? window.webkit.messageHandlers.IGABridge.postMessage(e) : window.IGABridge !== void 0 && window.IGABridge.sendMessage(JSON.stringify(e))
    }
    return {
        postMessageToAppHandler: e
    }
}

function Rl() {
    let e = Pn(`categories`, () => []),
        t = Pn(`selectedCategorySlug`, () => ``),
        n = Pn(`canShowCategories`, () => !1);

    function r(t) {
        e.value = t
    }

    function i(e) {
        t.value = e
    }

    function a() {
        t.value = ``
    }

    function o() {
        n.value = !n.value
    }

    function s() {
        n.value = !0
    }
    return {
        categories: e,
        selectedCategorySlug: t,
        setSelectedCategorySlug: i,
        resetSelectedCategorySlug: a,
        setCategories: r,
        toggleShowCategoriesPanel: o,
        showCategoriesPanel: s,
        canShowCategoriesPanel: n
    }
}

function zl() {
    let e = Pn(`ssid`, () => null);

    function t(t) {
        e.value = t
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
var Bl = A(async e => {
    let t, n, {
            setRoutes: r,
            getAPIUrl: i
        } = qn(),
        {
            setPermissions: a
        } = Nl(),
        {
            setLang: s
        } = zn(),
        {
            setDefines: c
        } = Un(),
        {
            setEmojis: l
        } = Pl(),
        {
            setClientLastVisit: u
        } = Fl(),
        {
            setEnv: d
        } = yn(),
        {
            user: f,
            isUserLogged: p,
            setUser: m
        } = Il(),
        {
            postMessageToAppHandler: h
        } = Ll(),
        {
            setMediaRules: g
        } = Ln(),
        {
            setCategories: _
        } = Rl(),
        {
            setSsid: v,
            getSsid: y
        } = zl(),
        b = window.appData ? window.appData : ([t, n] = o(() => In(i(`init`))), t = await t, n(), t);
    d(b.content.env), r(b.content.urls), s(b.content.user.lang), a(b.content.user_permissions), c(b.content.defines), l(b.content.emojis), u(b.content.clientLastVisit), g(b.content.mediasRules), _(b.content.categories), v(b.content.ssid), b.content.user.user_id && m(b.content.user), h({
        type: `user_data`,
        data: {
            usid: y(),
            user_id: p.value && `user_id` in f.value ? f.value.user_id : ``,
            lang: b.content.user.lang
        }
    })
}, 1);

function Vl() {
    let e = ht(),
        t = l(() => e.name.includes(`index`)),
        n = Pn(`pageTransitionState`, () => {}),
        {
            resetSelectedCategorySlug: r
        } = Rl();

    function i() {
        r(), Nt(`/${zn().lang.value}`)
    }

    function a() {
        Qi({
            path: `/${zn().lang.value}`,
            ttl: 1e3
        })
    }

    function o() {
        n.value = {
            search: !1,
            index: !1,
            articles: !1
        }
    }

    function s(e) {
        n.value[e] = !0
    }
    return {
        navigateToHome: i,
        refreshHome: a,
        isHome: t,
        setIsFinishedTransition: s,
        resetPageTransitionState: o,
        pageTransitionState: n
    }
}
var Hl = [Lr, Xi, Zi, $i, ea, da, fa, ma, io, El, kl, Al, jl, Ml, Bl, A(e => {
        let {
            setIsFinishedTransition: t,
            resetPageTransitionState: n
        } = Vl(), r = ht();
        e.hook(`page:start`, () => {
            n()
        }), e.hook(`page:transition:finish`, () => {
            r.name.match(/index|articles|search/) && t(r.name.match(/index|articles|search/)[0])
        })
    }), A({
        name: `i18n:plugin:ssg-detect`,
        dependsOn: [`i18n:plugin`, `i18n:plugin:route-locale-detect`],
        enforce: `post`,
        setup(e) {
            let t = k(e._id),
                n = Ha(t);
            t.hook(`app:mounted`, async () => {
                let e = no(t, t.$router.currentRoute.value);
                await t.runWithContext(() => t.$i18n.setLocale(e)), n.initial = !1
            })
        }
    })],
    Ul = N({
        name: `NuxtRouteAnnouncer`,
        props: {
            atomic: {
                type: Boolean,
                default: !1
            },
            politeness: {
                type: String,
                default: `polite`
            }
        },
        setup(e, {
            slots: t,
            expose: n
        }) {
            let {
                set: r,
                polite: i,
                assertive: a,
                message: o,
                politeness: s
            } = ga({
                politeness: e.politeness
            }), c = l(() => {
                if (s.value === `assertive`) return `alert`;
                if (s.value !== `off`) return `status`
            });
            return n({
                set: r,
                polite: i,
                assertive: a,
                message: o,
                politeness: s
            }), () => b(`span`, {
                class: `nuxt-route-announcer`,
                style: {
                    position: `absolute`
                }
            }, b(`span`, {
                role: c.value,
                "aria-live": s.value,
                "aria-atomic": e.atomic,
                style: {
                    border: `0`,
                    clip: `rect(0 0 0 0)`,
                    "clip-path": `inset(50%)`,
                    height: `1px`,
                    width: `1px`,
                    overflow: `hidden`,
                    position: `absolute`,
                    "white-space": `nowrap`,
                    "word-wrap": `normal`,
                    margin: `-1px`,
                    padding: `0`
                }
            }, t.default ? t.default({
                message: o.value
            }) : o.value))
        }
    }),
    Wl = (e = `RouteProvider`) => N({
        name: e,
        props: {
            route: {
                type: Object,
                required: !0
            },
            vnode: Object,
            vnodeRef: Object,
            renderKey: String,
            trackRootNodes: Boolean,
            routeRecord: Object
        },
        setup(e) {
            let t = e.renderKey,
                n = e.route,
                r = {};
            for (let i in e.route) Object.defineProperty(r, i, {
                get: () => t === e.renderKey ? e.route[i] : n[i],
                enumerable: !0
            });
            return Ce(Ot, p(r)), () => e.vnode ? b(e.vnode, {
                ref: e.vnodeRef
            }) : e.vnode
        }
    }),
    Gl = Wl(),
    Kl = new WeakMap,
    ql = N({
        name: `NuxtPage`,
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
            let i = k(),
                o = a(),
                s = h(Ot, null),
                c = new Set,
                l;
            r({
                pageRef: o
            });
            let u = h(Ie, null),
                d, f = i.deferHydration(),
                p = !1,
                m = !1,
                g, _ = 0;
            if (i.isHydrating) {
                let e = i.hooks.hookOnce(`app:error`, f),
                    t = L().beforeEach(() => {
                        e(), t()
                    })
            }
            e.pageKey && re(() => e.pageKey, (e, t) => {
                e !== t && i.callHook(`page:loading:start`)
            });
            let v = !1;
            {
                let e = L().beforeResolve(() => {
                    v = !1
                });
                oe(() => {
                    e(), f()
                })
            }
            return () => b(Di, {
                name: e.name,
                route: e.route,
                ...t
            }, {
                default: Xl(t => {
                    let r = Jl(s, t.route, t.Component),
                        a = s && s.matched.length === t.route.matched.length;
                    if (!t.Component) {
                        if (d && !a && !Ql(d)) return d;
                        f();
                        return
                    }
                    if (d && u && !Ql(d) && !u.isCurrent(t.route)) return d;
                    if (r && s && (!u || u?.isCurrent(s))) return (a || d) && !Ql(d) ? d : null;
                    let h = Hr(t, e.pageKey),
                        y = Yl(s, t.route, t.Component);
                    !i.isHydrating && l === h && !y && xe(() => {
                        v || (v = !0, i.callHook(`page:loading:end`))
                    }), p && l !== h && m && _++, l = h;
                    let x = !!(e.transition ?? t.route.meta.pageTransition ?? !1),
                        S = x && wt([e.transition, t.route.meta.pageTransition, !1, {
                            onAfterLeave() {
                                i[`~transitionFinish`]?.(), delete i[`~transitionFinish`], delete i[`~transitionPromise`], i.callHook(`page:transition:finish`, t.Component)
                            }
                        }]),
                        C = e.keepalive ?? t.route.meta.keepalive ?? T,
                        w = t.Component.type,
                        E = w.name || w.__name;
                    t.route.meta.keepalive && E && c.add(E);
                    let D;
                    if (c.size > 0 && e.keepalive == null && (!C || typeof C == `object` && C && C.include)) {
                        let e = typeof C == `object` && C ? {
                                ...C
                            } : {},
                            t = e.include ? Array.isArray(e.include) ? e.include : [e.include] : [];
                        D = {
                            ...e,
                            include: Array.from(new Set([...t, ...c]))
                        }
                    } else D = C;
                    return d = dt(x && S, Ur(D, b(j, {
                        key: _,
                        suspensible: !0,
                        onPending: () => {
                            p = !0, x && !i[`~transitionPromise`] && (i[`~transitionPromise`] = new Promise(e => {
                                i[`~transitionFinish`] = e
                            })), g = i.callHook(`page:start`, t.Component)
                        },
                        onResolve: async () => {
                            p = !1, m = !0, i.isHydrating && i[`~restoreDeferredRoute`]?.();
                            try {
                                await xe(), i._route.sync?.(), await g, await i.callHook(`page:finish`, t.Component), !v && !y && (v = !0, await i.callHook(`page:loading:end`))
                            } finally {
                                f()
                            }
                        }
                    }, {
                        default: () => {
                            let e = {
                                key: h || void 0,
                                vnode: n.default ? Zl(n.default, t) : t.Component,
                                route: t.route,
                                renderKey: h || void 0,
                                trackRootNodes: x,
                                vnodeRef: o,
                                routeRecord: void 0
                            };
                            if (!D) return b(Gl, e);
                            let r = w,
                                i = Kl.get(r);
                            return i || (i = Wl(E), Kl.set(r, i)), b(i, e)
                        }
                    }))).default(), d
                })
            })
        }
    });

function Jl(e, t, n) {
    if (!e) return !1;
    let r = t.matched.findIndex(e => e.components?.default === n?.type);
    if (r === -1) return !1;
    let i = t.matched.slice(0, r).filter(e => e.components?.default);
    if (!i.length) return !1;
    let a = e.matched.filter(e => e.components?.default);
    return i.some((e, t) => e.components?.default !== a[t]?.components?.default) || n && Hr({
        route: t,
        Component: n
    }) !== Hr({
        route: e,
        Component: n
    })
}

function Yl(e, t, n) {
    return e ? t.matched.findIndex(e => e.components?.default === n?.type) < t.matched.length - 1 : !1
}

function Xl(t) {
    let n = (n => {
        let r = t(n);
        return Array.isArray(r) ? r : r == null || !e(r) ? [ke()] : [r]
    });
    return n._n = !0, n
}

function Zl(e, t) {
    let n = e(t);
    return n.length === 1 ? b(n[0]) : b(se, void 0, n)
}

function Ql(e) {
    return !!e && (!!e.suspense?.isUnmounted || !!e.component?.isUnmounted)
}
var $l = N({
        name: `LayoutLoader`,
        inheritAttrs: !1,
        props: {
            name: String,
            layoutProps: Object
        },
        setup(e, t) {
            return () => b(pa[e.name], e.layoutProps, t.slots)
        }
    }),
    eu = N({
        name: `NuxtLayout`,
        inheritAttrs: !1,
        props: {
            name: {
                type: [String, Boolean, Object],
                default: null
            },
            fallback: {
                type: [String, Object],
                default: null
            }
        },
        setup(e, t) {
            let r = k(),
                i = h(Ot),
                a = !i || i === ht() ? Ue() : i,
                o = l(() => {
                    let t = va(a, e.name);
                    return t && !(t in pa) && e.fallback && (t = m(e.fallback)), t
                });
            Ce(Xe, o);
            let s = n();
            t.expose({
                layoutRef: s
            });
            let c = r.deferHydration();
            if (r.isHydrating) {
                let e = r.hooks.hookOnce(`app:error`, c),
                    t = L().beforeEach(() => {
                        e(), t()
                    })
            }
            let u;
            return () => {
                let n = !!o.value && o.value in pa && !!(a?.meta.layoutTransition ?? !1),
                    i = n && wt([a?.meta.layoutTransition, !1, {
                        onBeforeLeave() {
                            r[`~transitionPromise`] = new Promise(e => {
                                r[`~transitionFinish`] = e
                            })
                        },
                        onAfterLeave() {
                            r[`~transitionFinish`]?.(), delete r[`~transitionFinish`], delete r[`~transitionPromise`]
                        }
                    }]),
                    l = u;
                return u = o.value, dt(i, {
                    default: () => b(j, {
                        suspensible: !0,
                        onResolve: async () => {
                            await xe(c)
                        }
                    }, {
                        default: () => b(tu, {
                            layoutProps: te(t.attrs, a.meta.layoutProps ?? {}, {
                                ref: s
                            }),
                            key: o.value || void 0,
                            name: o.value,
                            shouldProvide: !e.name,
                            isRenderingNewLayout: e => e !== l && e === o.value,
                            hasTransition: n
                        }, t.slots)
                    })
                }).default()
            }
        }
    }),
    tu = N({
        name: `NuxtLayoutProvider`,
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
            let n = e.name;
            e.shouldProvide && Ce(Ie, {
                isCurrent: e => n === !1 || n === va(e)
            });
            let r = h(Ot),
                i = r && r === ht(),
                a = h(Ie, null);
            if (i) {
                let t = Ue(),
                    n = {};
                for (let i in t) {
                    let o = i;
                    Object.defineProperty(n, o, {
                        enumerable: !0,
                        get: () => e.isRenderingNewLayout(e.name) && (!a || a.isCurrent(t)) ? t[o] : r[o]
                    })
                }
                Ce(Ot, p(n))
            }
            return () => !n || typeof n == `string` && !(n in pa) ? t.slots.default?.() : b($l, {
                key: n,
                layoutProps: e.layoutProps,
                name: n
            }, t.slots)
        }
    }),
    nu = (e, t) => {
        let n = e.__vccOpts || e;
        for (let [e, r] of t) n[e] = r;
        return n
    },
    ru = ln(Ul),
    iu = {};

function au(e, t) {
    let n = ru,
        r = ql,
        i = eu;
    return M(), g(i, null, {
        default: Te(() => [c(n), c(r)]),
        _: 1
    })
}
var ou = nu(iu, [
        [`render`, au]
    ]),
    su = {
        __name: `nuxt-error-page`,
        props: {
            error: Object
        },
        setup(e) {
            let t = e.error,
                n = Number(t.statusCode || 500),
                r = n === 404,
                i = t.statusMessage ?? (r ? `Page Not Found` : `Internal Server Error`),
                a = t.message || t.toString(),
                o = d(() => J(() => import(`./DyuMXHGB.js`), __vite__mapDeps([20, 2, 21]), import.meta.url)),
                s = d(() => J(() => import(`./01Oi3RZd.js`), __vite__mapDeps([22, 2, 23]), import.meta.url)),
                c = r ? o : s;
            return (e, t) => (M(), g(m(c), de(x({
                status: m(n),
                statusText: m(i),
                statusCode: m(n),
                statusMessage: m(i),
                description: m(a),
                stack: m(void 0)
            })), null, 16))
        }
    },
    cu = () => null,
    lu = {
        key: 0
    },
    uu = {
        __name: `nuxt-root`,
        setup(e) {
            let t = k(),
                n = t.deferHydration();
            if (t.isHydrating) {
                let e = t.hooks.hookOnce(`app:error`, n),
                    r = L().beforeEach(() => {
                        e(), r()
                    })
            }
            window.location.pathname, Ce(Ot, ht()), t.hooks.callHookWith(e => e.map(e => e()), `vue:setup`, []);
            let i = Mt();

            function a(e, n, r) {
                let i = t.vueApp.config.errorHandler;
                if (i && !i.__nuxt_default) try {
                    i(e, n, r)
                } catch (e) {
                    console.error("[nuxt] Error in `app.config.errorHandler`", e)
                }
            }
            return me((e, n, r) => {
                if (t.hooks.callHook(`vue:error`, e, n, r)?.catch(e => console.error("[nuxt] Error in `vue:error` hook", e)), Me(navigator.userAgent)) return ot(t, e), !1;
                if (vt(e) && (e.fatal || e.unhandled)) return t.runWithContext(() => Ht(e)), a(e, n, r), !1
            }), (e, t) => (M(), g(j, {
                onResolve: m(n)
            }, {
                default: Te(() => [m(!1) ? (M(), r(`div`, lu)) : m(i) ? (M(), g(m(su), {
                    key: 1,
                    error: m(i)
                }, null, 8, [`error`])) : m(!1) ? (M(), g(m(cu), {
                    key: 2,
                    context: m(!1)
                }, null, 8, [`context`])) : m(!1) ? (M(), g(ie(m(!1)), {
                    key: 3
                })) : (M(), g(m(ou), {
                    key: 4
                }))]),
                _: 1
            }, 8, [`onResolve`]))
        }
    },
    du;
{
    let e;
    du = async function() {
        if (e) return e;
        let t = !!(window.__NUXT__?.serverRendered ?? document.getElementById(`__NUXT_DATA__`)?.dataset.ssr === `true`),
            n = t ? Je(uu) : Ke(uu),
            r = le({
                vueApp: n
            });
        async function i(e) {
            await r.callHook(`app:error`, e), r.payload.error ||= Ae(e)
        }
        i.__nuxt_default = !0, n.config.errorHandler = i, r.hook(`app:suspense:resolve`, () => {
            n.config.errorHandler === i && (n.config.errorHandler = void 0)
        }), !t && De.id && r.hook(`app:suspense:resolve`, () => {
            document.getElementById(De.id)?.remove()
        });
        try {
            await he(r, Hl)
        } catch (e) {
            i(e)
        }
        try {
            await r.hooks.callHook(`app:created`, n), await r.hooks.callHook(`app:beforeMount`, n), n.mount(v), await r.hooks.callHook(`app:mounted`, n), await xe()
        } catch (e) {
            i(e)
        }
        return n
    }, e = du().catch(e => {
        throw w.NUXT_E1009({
            cause: e
        }), e
    })
}
export {
    Ll as a, Nl as c, Rl as i, fl as l, Vl as n, Il as o, zl as r, Fl as s, nu as t, oa as u
};