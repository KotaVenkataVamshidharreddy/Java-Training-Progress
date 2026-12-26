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
const operation = $('[name=operation]');
operation.onchange = () => $('[name=destinationAccountNumber]').parentElement.hidden = operation.value !== 'transfer';
async function refresh() {
  const rows = await api('accounts');
  const active = rows.filter(a => a.status === 'ACTIVE');
  stats({'Accounts':rows.length,'Active':active.length,'Inactive':rows.length-active.length});
  for (const select of document.querySelectorAll('select[name$="Number"]')) {
    const old = select.value;
    select.replaceChildren(...active.map(a => new Option(a.accountHolderName+' · '+a.accountNumber.slice(-5),a.accountNumber)));
    if (active.some(a => a.accountNumber === old)) select.value = old;
  }
  table(['Holder','Number','Type','Status','Balance'],rows.map(a => [a.accountHolderName,a.accountNumber,a.accountType,a.status,money(a.balance)]));
}
for (const form of document.forms) form.onsubmit = async event => {
  event.preventDefault();
  const button = form.querySelector('button');
  button.disabled = true;
  try {
    let path = form.dataset.url;
    let data = Object.fromEntries(new FormData(form));
    if (path === 'payment') {
      path = 'transactions/'+data.operation;
      const {accountNumber,destinationAccountNumber,amount} = data;
      data = data.operation==='transfer' ? {sourceAccountNumber:accountNumber,destinationAccountNumber,amount} : {accountNumber,amount};
    }
    const result = await api(path,data);
    form.querySelector('input').value = '';
    notice.textContent = result.message || 'Saved successfully';
    await refresh();
  } catch(e) {error(e);} finally {button.disabled=false;}
};
$('#refresh').onclick = () => refresh().catch(error);
refresh().catch(error);
