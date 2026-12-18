function e() {
 function e(e) {
  let t = document.createElement(`textarea`);
  return t.innerHTML = e, t.value
 }

 function t(e) {
  return e ? e.charAt(0).toUpperCase() + e.slice(1).toLowerCase() : ``
 }
 return {
  decodeHtml: e,
  capitalize: t
 }
}
export {
 e as t
};