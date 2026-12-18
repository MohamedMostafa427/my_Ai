import {
 j as s,
 O as n,
 c,
 h as o,
 o as _
} from "#entry";
import {
 u as i
} from "./DvLpOZga.js";
const p = ["innerHTML"],
 f = {
  __name: "privacy",
  async setup(l) {
   let e, t;
   const {
    getAPIUrl: a
   } = s(), {
    data: r
   } = ([e, t] = n(() => i(a("privacy"), "$BxIoS7Om5K")), e = await e, t(), e);
   return (m, u) => (_(), c("div", {
    class: "terms-and-privacy readable",
    innerHTML: o(r).content.privacy
   }, null, 8, p))
  }
 };
export {
 f as
 default
};