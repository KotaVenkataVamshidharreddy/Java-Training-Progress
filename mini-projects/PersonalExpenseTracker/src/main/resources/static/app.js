const $ = selector => document.querySelector(selector);
const notice = $('#notice');
const money = value => Number(value).toLocaleString('en-IN',{minimumFractionDigits:2,maximumFractionDigits:2});
async function api(path, data) {
  const response = await fetch('/api/'+path, data ? {method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(data)} : {});
  const result = await response.json();
  if (!response.ok) throw Error(result.message || result.error || 'Check your input');
  return result;
}
function element(tag, text) {
  const node = document.createElement(tag);
  node.textContent = text;
  return node;
}
function stats(values) {
  $('#stats').replaceChildren(...Object.entries(values).map(([key,value]) => {
    const card = element('article',key);
    card.append(element('b',value));
    return card;
  }));
}
function table(headings, rows, target=$('table')) {
  target.replaceChildren();
  const header = target.insertRow();
  headings.forEach(name => header.append(element('th',name)));
  for (const row of rows) {
    const tr = target.insertRow();
    row.forEach(value => tr.insertCell().append(value));
  }
  if (!rows.length) {
    const cell = target.insertRow().insertCell();
    cell.colSpan = headings.length;
    cell.textContent = 'No records yet';
  }
}
function error(e) { notice.textContent = e.message; }
const date = $('[type=date]');
date.value = date.max = new Date(Date.now()-new Date().getTimezoneOffset()*60000).toISOString().slice(0,10);
async function refresh() {
  const s = await api('reports/summary');
  stats({'Balance':money(s.remainingBalance),'Income':money(s.totalIncome),'Expenses':money(s.totalExpenses)});
  const rows = await api('transactions');
  table(['Date','Description','Category','Type','Amount'],rows.map(r => [r.transactionDate,r.description,r.category,r.transactionType,money(r.amount)]));
}
for (const form of document.forms) form.onsubmit = async event => {
  event.preventDefault();
  const button = form.querySelector('button');
  button.disabled = true;
  try {
    let path = form.dataset.url;
    let data = Object.fromEntries(new FormData(form));
    
    const result = await api(path,data);
    form.querySelector('input').value = '';
    notice.textContent = result.message || 'Saved successfully';
    await refresh();
  } catch(e) {error(e);} finally {button.disabled=false;}
};
$('#refresh').onclick = () => refresh().catch(error);
refresh().catch(error);
