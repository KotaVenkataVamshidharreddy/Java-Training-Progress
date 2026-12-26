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
let selected;
async function refresh() {
  clearTimeout(refresh.timer);
  const jobs = await api('batch/history');
  table(['Execution','Import','Status','Results'],jobs.map(job => {
    const button = element('button','View');
    button.onclick = () => { selected=job.executionId; refresh().catch(error); };
    return [job.executionId,job.importId,job.status,button];
  }));
  if (!jobs.length) return;
  const job = await api('batch/status/'+(selected || jobs[0].executionId));
  stats({'Processed':job.processedRecords,'Passed':job.passedStudents,'Failed':job.failedStudents,'Rejected':job.rejectedRecords});
  const box = $('#extra');
  box.replaceChildren(element('h2',job.importId+' · '+job.status));
  if (job.status === 'FAILED') {
    const button = element('button','Restart');
    button.onclick = async () => {
      try {selected=(await api('batch/restart/'+job.executionId,{})).executionId; await refresh();} catch(e){ error(e); }
    };
    box.append(button);
  }
  const results = element('table','');
  box.append(results);
  const rows = await api('results?importId='+encodeURIComponent(job.importId));
  table(['ID','Student','Grade','Result','Percentage'],rows.map(r => [r.studentId,r.studentName,r.grade,r.resultStatus,r.percentage+'%']),results);
  if (jobs.some(j => ['STARTING','STARTED'].includes(j.status))) refresh.timer=setTimeout(() => refresh().catch(error),1200);
}
for (const form of document.forms) form.onsubmit = async event => {
  event.preventDefault();
  const button = form.querySelector('button');
  button.disabled = true;
  try {
    let path = form.dataset.url;
    let data = Object.fromEntries(new FormData(form));
    
    const result = await api(path,data);
    selected = result.executionId;
    notice.textContent = result.message || 'Saved successfully';
    await refresh();
  } catch(e) {error(e);} finally {button.disabled=false;}
};
$('#refresh').onclick = () => refresh().catch(error);
refresh().catch(error);
