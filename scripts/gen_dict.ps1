$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $root
$solutionRoot = Split-Path -Parent $root
$sqlPath = Join-Path $solutionRoot 'pinda_tms.sql'
$outDir = Join-Path $solutionRoot 'docs'
$outCsv = Join-Path $outDir 'data-dictionary.csv'
$outHtml = Join-Path $outDir 'data-dictionary.html'

if (-not (Test-Path $sqlPath)) {
  Write-Error "SQL file not found: $sqlPath"
}

$sql = Get-Content -Raw -Path $sqlPath
$pattern = 'CREATE TABLE\s+`([^`]+)`\s*\((.*?)\)'
$tblMatches = [System.Text.RegularExpressions.Regex]::Matches($sql, $pattern, [System.Text.RegularExpressions.RegexOptions]::Singleline)

$rows = New-Object System.Collections.Generic.List[object]

foreach ($m in $tblMatches) {
  $table = $m.Groups[1].Value
  $block = $m.Groups[2].Value
  $pkCols = @()
  $fkMap = @{}

  # Primary keys
  $pkMatch = [regex]::Match($block, 'PRIMARY\s+KEY\s*\(([^)]*)\)', [System.Text.RegularExpressions.RegexOptions]::IgnoreCase)
  if ($pkMatch.Success) {
    $pkCols = [regex]::Matches($pkMatch.Groups[1].Value, '`([^`]*)`') | ForEach-Object { $_.Groups[1].Value }
  }
  # Foreign keys
  $fkMatches = [regex]::Matches($block, 'FOREIGN\s+KEY\s*\(`([^`]*)`\)\s+REFERENCES\s+`([^`]*)`\s*\(`([^`]*)`\)', [System.Text.RegularExpressions.RegexOptions]::IgnoreCase)
  foreach ($f in $fkMatches) {
    $col = $f.Groups[1].Value
    $refTable = $f.Groups[2].Value
    $refCol = $f.Groups[3].Value
    $fkMap[$col] = "$refTable.$refCol"
  }

  $lines = $block -split "`r?`n"
  foreach ($line in $lines) {
    if ($line -match '^\s*`([^`]*)`\s+([^,\s]+(?:\([^)]*\))?)\s*(.*)$') {
      $col = $Matches[1]
      $type = $Matches[2]
      $rest = $Matches[3]
      $constraints = @()
      if ($rest -match '(?i)NOT\s+NULL') { $constraints += 'NOT NULL' }
      if ($rest -match '(?i)AUTO_INCREMENT') { $constraints += 'AUTO_INCREMENT' }
      $def = $null
      if ($rest -match '(?i)DEFAULT\s+([^,\s]+)') { $def = $Matches[1] }
      if ($def) { $constraints += ("DEFAULT " + $def) }
      $comment = ''
      $cm = [regex]::Match($rest, "COMMENT\s+'(.*?)'")
      if ($cm.Success) { $comment = $cm.Groups[1].Value }

      $key = ''
      if ($pkCols -contains $col) { $key = 'PK' }
      if ($fkMap.ContainsKey($col)) {
        if ($key) { $key += '; ' }
        $key += ('FK->' + $fkMap[$col])
      }

      $rows.Add([pscustomobject]@{
        Table = $table
        Column = $col
        Type = $type
        Key = $key
        Constraint = ($constraints -join ' | ')
        Comment = $comment
      })
    }
  }
}

# Export CSV UTF8 with BOM to help Excel
$utf8bom = New-Object System.Text.UTF8Encoding($true)
$sb = New-Object System.Text.StringBuilder
$header = 'Table,Column,Type,Key,Constraint,Comment'
[void]$sb.AppendLine($header)
foreach ($r in $rows) {
  $cells = @($r.Table, $r.Column, $r.Type, $r.Key, $r.Constraint, $r.Comment) | ForEach-Object {
    $_ -replace '"', '""'
  }
  $line = ($cells | ForEach-Object { '"' + $_ + '"' }) -join ','
  [void]$sb.AppendLine($line)
}
[System.IO.File]::WriteAllText($outCsv, $sb.ToString(), $utf8bom)

# Build HTML with collapsible sections per table
$tables = $rows | Group-Object Table | Sort-Object Name
$htmlSb = New-Object System.Text.StringBuilder
[void]$htmlSb.AppendLine('<!DOCTYPE html><html lang="zh-CN"><head><meta charset="UTF-8" /><title>Data Dictionary</title><style>body{font-family:Segoe UI,Microsoft YaHei,Arial;margin:16px}details{margin:8px 0}summary{font-weight:600;cursor:pointer}table{width:100%;border-collapse:collapse;margin:8px 0 8px}th,td{border:1px solid #e5e7eb;padding:6px 8px;text-align:left;font-size:13px}th{background:#f3f4f6;cursor:pointer}#q{padding:6px 8px;width:320px;border:1px solid #e5e7eb;border-radius:6px}small{color:#6b7280}.pager{display:flex;gap:8px;align-items:center;margin:6px 0 14px}.pager button{padding:4px 8px;border:1px solid #e5e7eb;background:#fff;border-radius:6px;cursor:pointer}.muted{color:#6b7280;font-size:12px;margin-left:6px}</style></head><body>')
[void]$htmlSb.AppendLine('<h2>Data Dictionary (auto-generated)</h2><input id="q" placeholder="Search table/column/comment..."/><small> live filter</small> <button onclick="exportVisible()">Export Visible CSV</button>')
[void]$htmlSb.AppendLine('<div id="wrap">')
foreach($grp in $tables){
  $t = $grp.Name -replace '&','&amp;' -replace '<','&lt;' -replace '>','&gt;'
  $count = $grp.Group.Count
  [void]$htmlSb.AppendLine("<details open data-page='0'><summary>表：$t（$count 字段）</summary>")
  [void]$htmlSb.AppendLine('<table><thead><tr><th onclick="sortTable(this,0)">字段</th><th onclick="sortTable(this,1)">类型</th><th onclick="sortTable(this,2)">主键/外键</th><th onclick="sortTable(this,3)">约束</th><th onclick="sortTable(this,4)">说明</th></tr></thead><tbody>')
  $rowsArr = @()
  foreach($r in $grp.Group){
    $rowsArr += ,@(
      ($r.Column -replace '&','&amp;' -replace '<','&lt;' -replace '>','&gt;'),
      ($r.Type -replace '&','&amp;' -replace '<','&lt;' -replace '>','&gt;'),
      ($r.Key -replace '&','&amp;' -replace '<','&lt;' -replace '>','&gt;'),
      ($r.Constraint -replace '&','&amp;' -replace '<','&lt;' -replace '>','&gt;'),
      ($r.Comment -replace '&','&amp;' -replace '<','&lt;' -replace '>','&gt;')
    )
  }
  # simple pagination vars
  $pageSize = 20
  $total = $rowsArr.Count
  $pages = [Math]::Ceiling($total / $pageSize)
  for($p=0;$p -lt $pages;$p++){
    $start = $p * $pageSize
    $end = [Math]::Min($start + $pageSize, $total)
    for($i=$start;$i -lt $end;$i++){
      $td = $rowsArr[$i]
      [void]$htmlSb.AppendLine("<tr><td>$($td[0])</td><td>$($td[1])</td><td>$($td[2])</td><td>$($td[3])</td><td>$($td[4])</td></tr>")
    }
  }
  [void]$htmlSb.AppendLine('</tbody></table><div class="pager"><button onclick="pp(this,-1)">Prev</button><button onclick="pp(this,1)">Next</button><span class="muted">每页 '+$pageSize+' 行</span></div></details>')
}
[void]$htmlSb.AppendLine('</div>')
[void]$htmlSb.AppendLine('<script>const q=document.getElementById("q");q.addEventListener("input",()=>{const kw=q.value.toLowerCase();document.querySelectorAll("details").forEach(d=>{let hit=false;const trs=[...d.querySelectorAll("tbody tr")];trs.forEach(tr=>{const t=tr.innerText.toLowerCase();const ok=t.includes(kw);tr.style.display=ok?"":"none";if(ok)hit=true;});d.style.display=hit||kw===""?"":"none";});});function pp(btn,dir){const box=btn.closest("details");const rows=[...box.querySelectorAll("tbody tr")];const ps=20;let page=+box.dataset.page||0;page+=dir;const total=Math.ceil(rows.length/ps);if(page<0)page=0;if(page>=total)page=total-1;box.dataset.page=page;rows.forEach((tr,i)=>{const p=Math.floor(i/ps);tr.style.display=(p===page)?"":"none";});}function sortTable(th,idx){const table=th.closest("table");const tbody=table.querySelector("tbody");const rows=[...tbody.querySelectorAll("tr")];const asc=th.dataset.asc!=='true';table.querySelectorAll("th").forEach(h=>{try{delete h.dataset.asc;}catch(e){h.removeAttribute("data-asc");}});th.dataset.asc=asc;rows.sort((a,b)=>{const ta=a.children[idx].innerText.trim().toLowerCase();const tb=b.children[idx].innerText.trim().toLowerCase();return asc?ta.localeCompare(tb):tb.localeCompare(ta);});rows.forEach(r=>tbody.appendChild(r));}function exportVisible(){const details=document.querySelectorAll("details");let lines=['表,字段,类型,主键/外键,约束,说明'];details.forEach(d=>{const title=d.querySelector('summary').innerText.replace(/[,\n]/g,' ');d.querySelectorAll('tbody tr').forEach(tr=>{if(tr.style.display==='none')return;const t=[...tr.children].map(td=>('"'+td.innerText.replace(/"/g,'""')+'"')).join(',');lines.push(title+','+t);});});const blob=new Blob([lines.join('\n')],{type:'text/csv;charset=utf-8;'});const a=document.createElement('a');a.href=URL.createObjectURL(blob);a.download='data-dictionary-filtered.csv';a.click();}</script>')
$null = $htmlSb.AppendLine($js)

[void]$htmlSb.AppendLine('</body></html>')
[System.IO.File]::WriteAllText($outHtml, $htmlSb.ToString(), $utf8bom)
Write-Host "Generated: $outCsv and $outHtml with $($rows.Count) rows"

