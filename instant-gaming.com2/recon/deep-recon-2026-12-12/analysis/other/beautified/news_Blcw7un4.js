import {
 B as e,
 Pt as t,
 _t as n,
 lt as r
} from "./Bz8yU5al.js";
import {
 j as i,
 t as a
} from "./DXb2zgSG.js";
var o = [`innerHTML`],
 s = {
  __name: `terms`,
  async setup(s) {
   let c, l, {
     getAPIUrl: u
    } = a(),
    {
     data: d
    } = ([c, l] = n(() => i(u(`terms`), `$MowBP24zZ5`)), c = await c, l(), c);
   return (n, i) => (r(), e(`div`, {
    class: `terms-and-privacy readable`,
    innerHTML: t(d).content.terms
   }, null, 8, o))
  }
 };
export {
 s as
 default
};