/*
 * 従業員管理システム - メインロジック
 * 
 * 機能:
 * - 6张数据表の増刪改査
 * - 従業員多条件組合検索
 * - 検索結果CSV導出
 * - JWT认证管理
 * 
 * 依存: api.js (APIクライアント)
 */

// ========== 従業員管理システム - メインロジック ==========
const PAGE = {
    tables: [
        { key: "dept", label: "部门管理", icon: "🏢", apiGet: "getDepts", apiGetById: "getDept", apiCreate: "createDept", apiUpdate: "updateDept", apiDelete: "deleteDept",
          fields: [
            { key: "deptCd", label: "部门", type: "text", required: true, max: 4, pk: true },
            { key: "deptName", label: "部门名称", type: "text", required: true, max: 30 },
            { key: "parentDeptCd", label: "上级部门", type: "text", max: 4 },
            { key: "managerId", label: "经理ID", type: "number" },
            { key: "establishDate", label: "成立日期", type: "date", required: true },
            { key: "floorNo", label: "楼层", type: "number" }
          ] },
        { key: "position", label: "职位管理", icon: "👤", apiGet: "getPositions", apiGetById: "getPosition", apiCreate: "createPosition", apiUpdate: "updatePosition", apiDelete: "deletePosition",
          fields: [
            { key: "positionCd", label: "职位", type: "text", required: true, max: 3, pk: true },
            { key: "positionName", label: "职位名称", type: "text", required: true, max: 20 },
            { key: "rankLevel", label: "级别", type: "number", required: true },
            { key: "baseSalaryMin", label: "薪资下限", type: "number", required: true },
            { key: "baseSalaryMax", label: "薪资上限", type: "number", required: true }
          ] },
        { key: "employee", label: "员工管理", icon: "👨\u200d💼", apiGet: "getEmployees", apiGetById: "getEmployee", apiCreate: "createEmployee", apiUpdate: "updateEmployee", apiDelete: "deleteEmployee",
          fields: [
            { key: "empId", label: "员工ID", type: "number", required: true, pk: true },
            { key: "empName", label: "姓名", type: "text", required: true, max: 20 },
            { key: "empKana", label: "假名", type: "text", required: true, max: 30 },
            { key: "gender", label: "性别", type: "select", required: true, options: [{v:"M",l:"男"},{v:"F",l:"女"}] },
            { key: "birthDate", label: "出生日期", type: "date", required: true },
            { key: "joinDate", label: "入职日期", type: "date", required: true },
            { key: "deptCd", label: "部门", type: "text", required: true, max: 4 },
            { key: "positionCd", label: "职位", type: "text", required: true, max: 3 },
            { key: "education", label: "学历", type: "select", required: true, options: [{v:"大学院",l:"大学院"},{v:"大学",l:"大学"},{v:"短大",l:"短大"},{v:"専門",l:"専門"},{v:"高校",l:"高校"},{v:"不明",l:"不明"}] },
            { key: "salaryMonthly", label: "月薪", type: "number", required: true },
            { key: "grade", label: "等级", type: "text", required: true, max: 1 },
            { key: "email", label: "邮箱", type: "email", max: 50 },
            { key: "phone", label: "电话", type: "text", max: 13 },
            { key: "isResigned", label: "离职", type: "select", options: [{v:"1",l:"是"},{v:"0",l:"否"}] }
          ] },
        { key: "leave", label: "请假记录", icon: "📋", apiGet: "getLeaves", apiGetById: "getLeave", apiCreate: "createLeave", apiUpdate: "updateLeave", apiDelete: "deleteLeave",
          fields: [
            { key: "leaveId", label: "记录ID", type: "number", required: true, pk: true },
            { key: "empId", label: "员工ID", type: "number", required: true },
            { key: "leaveType", label: "类型", type: "select", required: true, options: [{v:"01",l:"年休"},{v:"02",l:"病假"},{v:"03",l:"事假"},{v:"04",l:"婚假"},{v:"05",l:"产假"}] },
            { key: "startDate", label: "开始日期", type: "date", required: true },
            { key: "endDate", label: "结束日期", type: "date", required: true },
            { key: "daysCount", label: "天数", type: "number", required: true },
            { key: "reason", label: "原因", type: "textarea", max: 100 },
            { key: "isApproved", label: "审批", type: "select", options: [{v:"1",l:"已批准"},{v:"0",l:"未批准"}] }
          ] },
        { key: "score", label: "月度考评", icon: "\u2b50", apiGet: "getScores", apiGetById: "getScore", apiCreate: "createScore", apiUpdate: "updateScore", apiDelete: "deleteScore",
          fields: [
            { key: "scoreId", label: "评分ID", type: "number", required: true, pk: true },
            { key: "empId", label: "员工ID", type: "number", required: true },
            { key: "evalYear", label: "年度", type: "number", required: true },
            { key: "evalMonth", label: "月份", type: "number", required: true },
            { key: "score", label: "分数", type: "number", required: true },
            { key: "evalComment", label: "评语", type: "textarea", max: 100 }
          ] },
        { key: "salary", label: "薪资日志", icon: "💰", apiGet: "getSalaries", apiGetById: "getSalary", apiCreate: "createSalary", apiUpdate: "updateSalary", apiDelete: "deleteSalary",
          fields: [
            { key: "logId", label: "日志ID", type: "number", required: true, pk: true },
            { key: "empId", label: "员工ID", type: "number", required: true },
            { key: "changeDate", label: "变更日期", type: "date", required: true },
            { key: "oldSalary", label: "旧薪资", type: "number" },
            { key: "newSalary", label: "新薪资", type: "number", required: true },
            { key: "changeReason", label: "变更原因", type: "text", max: 50 }
          ] }
    ],
    currentTable: null,
    dataCache: {},
    deptMap: {},
    positionMap: {},
    searchResults: []
};

// 行からフィールド値を取得
// @param {Object} row - データ行
// @param {Object} field - フィールド定義オブジェクト
// @returns {string|ƒ} 字段值，为空时返回空字符串
function fieldValue(row, field) {
    const v = row[field.key];
    if (v === null || v === undefined) return "";
    return v;
}

// セルの表示をフォーマット
// @returns {string} HTML文字列（タグ・色等対応）
function formatCell(row, field) {
    let v = fieldValue(row, field);
    if (v === "") return '<span style="color:#94a3b8">-</span>';
    if (field.key === "gender") return v === "M" ? "男" : v === "F" ? "女" : v;
    if (field.key === "isResigned" && v === "0") return '<span class="tag tag-success">在职</span>';
    if (field.key === "isResigned" && v === "1") return '<span class="tag tag-danger">离职</span>';
    if (field.key === "isApproved" && v === "1") return '<span class="tag tag-success">已批准</span>';
    if (field.key === "isApproved" && v === "0") return '<span class="tag tag-warning">未批准</span>';
    return v;
}

// トースト通知を表示
// @param {string} msg - メッセージ
// @param {string} type - 種別（success/error）
function showToast(msg, type) {
    const el = document.createElement("div");
    el.className = "toast toast-" + type;
    el.textContent = msg;
    document.body.appendChild(el);
    setTimeout(() => el.remove(), 3000);
}

// 生年月日から年齢を計算
// @param {string} birthDate - 生年月日 (YYYY-MM-DD)
// @returns {number} 年齢
function calculateAge(birthDate) {
    if (!birthDate) return "-";
    const today = new Date();
    const birth = new Date(birthDate);
    let age = today.getFullYear() - birth.getFullYear();
    const m = today.getMonth() - birth.getMonth();
    if (m < 0 || (m === 0 && today.getDate() < birth.getDate())) {
        age--;
    }
    return age;
}

// 等級コードを表示ラベルに変換
// @param {string} g - 等級コード (S/A/B/C/D)
// @returns {string} ラベル文字列
function gradeLabel(g) {
    const map = { "S": "S级", "A": "A级", "B": "B级", "C": "C级", "D": "D级" };
    return map[g] || g || "-";
// サイドバーナビゲーションを初期化
}function initNavigation() {
    document.querySelectorAll(".nav-item[data-table]").forEach(el => {
        el.addEventListener("click", function() {
            const key = this.dataset.table;
            switchTable(key);
        });
    });
    document.getElementById("logoutBtn")?.addEventListener("click", function() {
        localStorage.removeItem("token");
        localStorage.removeItem("username");
        window.location.href = "login.html";
    });
}

// テーブルビューを切り替え
// @param {string} key - 表名称（dept/employee/leave/score/salary/position/search）
function switchTable(key) {
    PAGE.currentTable = key;
    document.querySelectorAll(".nav-item[data-table]").forEach(el => {
        el.classList.toggle("active", el.dataset.table === key);
    });

    if (key === "search") {
        document.getElementById("pageTitle").textContent = "\u5458\u5DE5\u68C0\u7D22";
        document.getElementById("pageSubtitle").textContent = "🔍 \u591A\u6761\u4EF6\u7EC4\u5408\u67E5\u8BE2";
        try { renderSearchPage(); } catch(e) { console.error(e); alert("Page error: " + e.message); }
        return;
    }

    const table = PAGE.tables.find(t => t.key === key);
    if (table) {
        document.getElementById("pageTitle").textContent = table.label;
        document.getElementById("pageSubtitle").textContent = table.icon + " " + table.label;
        loadTableData(key);
    }
}

// 検索ページを描画（基本+詳細検索条件、ボタン）
function renderSearchPage() {
    const container = document.getElementById("tableContent");
    container.innerHTML = `
        <div style="background:#fff;border-radius:12px;box-shadow:var(--shadow);padding:24px;margin-bottom:20px">
            <h3 style="margin-bottom:16px;font-size:16px">🔍 检索条件</h3>
            <div class="search-form">
                <div class="search-row">
                    <div class="search-field">
                        <label>员工ID</label>
                        <input type="number" id="sEmpId" placeholder="精确">
                    </div>
                    <div class="search-field">
                        <label>姓名</label>
                        <input type="text" id="sEmpName" placeholder="模糊查询">
                    </div>
                    <div class="search-field">
                        <label>假名</label>
                        <input type="text" id="sEmpKana" placeholder="模糊查询">
                    </div>
                </div>
                <div class="search-row">
                    <div class="search-field">
                        <label>年龄 (从)</label>
                        <input type="number" id="sAgeFrom" placeholder="最小年龄">
                    </div>
                    <div class="search-field">
                        <label>年龄 (至)</label>
                        <input type="number" id="sAgeTo" placeholder="最大年龄">
                    </div>
                    <div class="search-field"></div>
                </div>
                <div class="search-row" style="display:flex;justify-content:center">
                    <button id="toggleAdvancedBtn" onclick="toggleAdvancedSearch()" style="padding:13px 20px;background:#e8f4fd;border:1px solid #b8daff;border-radius:6px;cursor:pointer;font-size:16px;color:#004085;width:100%;text-align:center">▼ 展开更多条件</button>
                </div>
                <div id="advancedSearchFields" style="display:none">
                    <div class="search-row">
                        <div class="search-field">
                            <label>薪资 (从)</label>
                            <input type="number" id="sSalaryFrom" placeholder="最低月薪">
                        </div>
                        <div class="search-field">
                            <label>薪资 (至)</label>
                            <input type="number" id="sSalaryTo" placeholder="最高月薪">
                        </div>
                        <div class="search-field">
                            <label>等级</label>
                            <input type="text" id="sGrade" placeholder="A/B/C等" maxlength="1">
                        </div>
                    </div>
                    <div class="search-row">
                        <div class="search-field">
                            <label>入职日期 (从)</label>
                            <input type="date" id="sJoinDateFrom">
                        </div>
                        <div class="search-field">
                            <label>入职日期 (至)</label>
                            <input type="date" id="sJoinDateTo">
                        </div>
                        <div class="search-field">
                            <label>退职状态</label>
                            <select id="sIsResigned">
                                <option value="">全部</option>
                                <option value="0">在职</option>
                                <option value="1">离职</option>
                            </select>
                        </div>
                    </div>
                    <div class="search-row">
                        <div class="search-field">
                            <label>部门</label>
                            <select id="sDeptCd">
                                <option value="">全部</option>
                            </select>
                        </div>
                        <div class="search-field">
                            <label>职位</label>
                            <select id="sPositionCd">
                                <option value="">全部</option>
                            </select>
                        </div>
                        <div class="search-field"></div>
                    </div>
                </div>
                <div class="search-row">
                    <div style="display:flex;gap:8px;align-items:flex-end;flex-wrap:wrap">
                        <button class="btn btn-primary" onclick="executeSearch()" style="padding:10px 24px">🔍 检索</button>
                        <button class="btn btn-success" onclick="exportCSV()" style="padding:10px 20px">📥 CSV出力</button>
                        <button class="btn btn-outline" onclick="clearSearch()" style="padding:10px 20px">🗑 清空</button>
                    </div>
                </div>
            </div>
        </div>
        <div id="searchResultsContainer">
            <div class="empty-state"><div class="empty-icon">🔍</div><p>输入条件后点击检索按钮</p></div>
        </div>`;
    var ds=document.getElementById("sDeptCd");
    if(ds&&PAGE.deptMap){for(var c in PAGE.deptMap){var o=document.createElement("option");o.value=c;o.textContent=PAGE.deptMap[c];ds.appendChild(o);}}
    var ps=document.getElementById("sPositionCd");
    if(ps&&PAGE.positionMap){for(var c in PAGE.positionMap){var o=document.createElement("option");o.value=c;o.textContent=PAGE.positionMap[c];ps.appendChild(o);}}
}

let advancedSearchOpen = false;

// 詳細検索の表示/非表示を切り替え
function toggleAdvancedSearch() {
    advancedSearchOpen = !advancedSearchOpen;
    const div = document.getElementById("advancedSearchFields");
    const btn = document.getElementById("toggleAdvancedBtn");
    if (div) div.style.display = advancedSearchOpen ? "block" : "none";
    if (btn) btn.textContent = advancedSearchOpen ? "▲ 收起更多条件" : "▼ 展开更多条件";
}

// 検索条件をクリア
function clearSearch() {
    const ids = ["sEmpId","sEmpName","sEmpKana","sAgeFrom","sAgeTo","sSalaryFrom","sSalaryTo","sGrade","sJoinDateFrom","sJoinDateTo","sIsResigned","sDeptCd","sPositionCd"];
    ids.forEach(id => {
        const el = document.getElementById(id);
        if (el) {
            if (el.tagName === "SELECT") el.selectedIndex = 0;
            else el.value = "";
        }
    });
        if (typeof PAGE !== "undefined" && PAGE.deptMap && Object.keys(PAGE.deptMap).length > 0) {
        const ds = document.getElementById("sDeptCd");
        if (ds) { for (const [c,n] of Object.entries(PAGE.deptMap)) { const o=document.createElement("option"); o.value=c; o.textContent=n; ds.appendChild(o); } }
        const ps = document.getElementById("sPositionCd");
        if (ps) { for (const [c,n] of Object.entries(PAGE.positionMap)) { const o=document.createElement("option"); o.value=c; o.textContent=n; ps.appendChild(o); } }
    }
    document.getElementById("searchResultsContainer").innerHTML = '<div class="empty-state"><div class="empty-icon">🔍</div><p>输入条件后点击检索按钮</p></div>';
    PAGE.searchResults = [];
}

function escapeCSV(val) {
    if (val == null) return "";
    const s = String(val);
    if (s.includes(",") || s.includes('"') || s.includes("\n")) {
        return '"' + s.replace(/"/g, '""') + '"';
    }
    return s;
}

function exportCSV() {
    const data = PAGE.searchResults;
    if (!data || data.length === 0) {
        showToast("没有可导出的数据，请先检索", "error");
        return;
    }
    const header = ["员工ID","姓名","性别","年龄","出生日期","入职日期","部门","职位","月薪","等级","状态"];
    const rows = [header.join(",")];
    data.forEach(r => {
        const age = calculateAge(r.birthDate);
        const status = r.isResigned === "1" ? "离职" : (r.isResigned === "0" ? "在职" : "");
        rows.push([
            r.empId, escapeCSV(r.empName || ""),
            r.gender === "M" ? "男" : "女",
            age, r.birthDate || "", r.joinDate || "",
            escapeCSV(PAGE.deptMap[r.deptCd] || r.deptCd || ""), escapeCSV(PAGE.positionMap[r.positionCd] || r.positionCd || ""),
            r.salaryMonthly || "", gradeLabel(r.grade),
            status
        ].join(","));
    });
    const csv = "\uFEFF" + rows.join("\n");
    const blob = new Blob([csv], { type: "text/csv;charset=utf-8;" });
    const url = URL.createObjectURL(blob);
    const a = document.createElement("a");
    a.href = url;
    var d=new Date(); function pad(n,s){return String(n).padStart(s||2,"0");} a.download="employees_"+d.getFullYear()+pad(d.getMonth()+1)+pad(d.getDate())+pad(d.getHours())+pad(d.getMinutes())+pad(d.getSeconds())+pad(d.getMilliseconds(),3)+".csv";
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
    URL.revokeObjectURL(url);
}


// 範囲検索条件を検証
// 年齢・給与・入社日の起止値を検証
// @returns {Array} エラーメッセージ配列（空でエラーなし）
function validateRanges() {
                const errors = [];

                const ageF = document.getElementById("sAgeFrom");
                const ageT = document.getElementById("sAgeTo");
                if (ageF.value.trim() && ageT.value.trim() && Number(ageF.value) > Number(ageT.value)) {
                    errors.push("年龄范围的起始值不能大于结束值");
                }

                const salF = document.getElementById("sSalaryFrom");
                const salT = document.getElementById("sSalaryTo");
                if (salF.value.trim() && salT.value.trim() && Number(salF.value) > Number(salT.value)) {
                    errors.push("薪资范围的起始值不能大于结束值");
                }

                const jdf = document.getElementById("sJoinDateFrom");
                const jdt = document.getElementById("sJoinDateTo");
                if (jdf.value && jdt.value && jdf.value > jdt.value) {
                    errors.push("入职日期范围的起始值不能大于结束值");
                }

                return errors;
            }

// 検索を実行
// 検索条件を収集・検証後APIを送信
async function executeSearch() {
                // 范囲検証: 年齢・給与・入社日の起止値を確認
            const rangeErrors = validateRanges();
    if (rangeErrors.length > 0) {
    showToast(rangeErrors.join("；"), "error");
    return;
    }
    const criteria = {};
    const sid = document.getElementById("sEmpId");
    const sname = document.getElementById("sEmpName");
    const skana = document.getElementById("sEmpKana");
    const sageF = document.getElementById("sAgeFrom");
    const sageT = document.getElementById("sAgeTo");
    const sgrade = document.getElementById("sGrade");
    const ssalF = document.getElementById("sSalaryFrom");
    const ssalT = document.getElementById("sSalaryTo");
    const sres = document.getElementById("sIsResigned");
    const sjdf = document.getElementById("sJoinDateFrom");
    const sjdt = document.getElementById("sJoinDateTo");

                // 検索条件を収集
            if (sid.value.trim()) criteria.empId = Number(sid.value.trim());
    if (sname.value.trim()) criteria.empName = sname.value.trim();
    if (skana.value.trim()) criteria.empKana = skana.value.trim();
    if (sageF.value.trim()) criteria.ageFrom = Number(sageF.value.trim());
    if (sageT.value.trim()) criteria.ageTo = Number(sageT.value.trim());
    if (sgrade.value.trim()) criteria.grade = sgrade.value.trim();
    if (ssalF.value.trim()) criteria.salaryFrom = Number(ssalF.value.trim());
    if (ssalT.value.trim()) criteria.salaryTo = Number(ssalT.value.trim());
    if (sres.value) criteria.isResigned = sres.value;
    const sdept=document.getElementById("sDeptCd"); if(sdept&&sdept.value)criteria.deptCd=sdept.value;
    const spos=document.getElementById("sPositionCd"); if(spos&&spos.value)criteria.positionCd=spos.value;
    if (sjdf.value) criteria.joinDateFrom = sjdf.value;
    if (sjdt.value) criteria.joinDateTo = sjdt.value;

    const container = document.getElementById("searchResultsContainer");
    container.innerHTML = '<div class="empty-state"><div class="empty-icon">\u23f3</div><p>\u68C0\u7D22\u4E2D...</p></div>';

    try {
                    // APIを呼び出して検索実行
            const res = await api.searchEmployees(criteria);
        const data = res.data || [];
        PAGE.searchResults = data;
        renderSearchResults(data);
    } catch (e) {
        container.innerHTML = '<div class="empty-state"><div class="empty-icon">\u274c</div><p>\u68C0\u7D22\u5931\u8D25\uFF1A' + e.message + '</p></div>';
    }
}

// 検索結果テーブルを描画
// @param {Array} data - 検索結果データ
function renderSearchResults(data) {
    const container = document.getElementById("searchResultsContainer");
    if (!data || data.length === 0) {
        container.innerHTML = '<div class="table-container"><div class="table-toolbar"><h3>\u68C0\u7D22\u7ED3\u679C (0 \u6761)</h3></div><div class="empty-state"><div class="empty-icon">📭</div><p>\u6CA1\u6709\u627E\u5230\u5339\u914D\u7684\u8BB0\u5F55</p></div></div>';
        return;
    }

    const fields = [
        { key: "empId", label: "员工ID" },
        { key: "empName", label: "姓名" },
        { key: "age", label: "年龄" },
        { key: "gender", label: "性别" },
        { key: "birthDate", label: "出生日期" },
        { key: "joinDate", label: "入职日期" },
        { key: "deptCd", label: "部门" },
        { key: "positionCd", label: "职位" },
        { key: "salaryMonthly", label: "月薪" },
        { key: "grade", label: "等级" },
        { key: "isResigned", label: "状态" }
    ];

    let html = '<div class="table-container"><div class="table-toolbar"><h3>\u68C0\u7D22\u7ED3\u679C <span style="font-weight:400;font-size:13px;color:var(--text-light)">(' + data.length + ' \u6761)</span></h3><button class="btn btn-primary btn-sm" onclick="openAddModal(\'employee\')">\uff0b \u65B0\u589E\u5458\u5DE5</button></div><div style="overflow-x:auto"><table class="data-table"><thead><tr>';

                // テーブルのヘッダー行を生成
            fields.forEach(f => { html += '<th>' + f.label + '</th>'; });
    html += '<th style="text-align:right">\u64CD\u4F5C</th></tr></thead><tbody>';

    data.forEach(row => {
        html += "<tr>";
        fields.forEach(f => {
            if (f.key === "gender") {
                html += '<td>' + (row.gender === "M" ? "\u7537" : row.gender === "F" ? "\u5973" : row.gender || "-") + '</td>';
            } else if (f.key === "isResigned") {
                html += '<td>' + (row.isResigned === "1" ? '<span class="tag tag-danger">\u79BB\u804C</span>' : row.isResigned === "0" ? '<span class="tag tag-success">\u5728\u804C</span>' : '-') + '</td>';
            } else if (f.key === "age") {
                html += '<td>' + calculateAge(row.birthDate) + '</td>';
            } else if (f.key === "deptCd") {
                html += '<td>' + (PAGE.deptMap[row.deptCd] || row.deptCd) + '</td>';
            } else if (f.key === "positionCd") {
                html += '<td>' + (PAGE.positionMap[row.positionCd] || row.positionCd) + '</td>';
            } else if (f.key === "grade") {
                html += '<td>' + gradeLabel(row.grade) + '</td>';
                        // 新規モード: POST APIを呼び出す
            } else {
                html += '<td>' + (row[f.key] ?? '-') + '</td>';
            }
        });
        html += '<td class="actions"><button class="btn btn-outline btn-sm" onclick="openEditModal(\'employee\', ' + row.empId + ')">\u7F16\u8F91</button><button class="btn btn-danger btn-sm" onclick="confirmDelete(\'employee\', ' + row.empId + ')">\u5220\u9664</button></td></tr>';
    });

    html += '</tbody></table></div></div>';
    container.innerHTML = html;
// テーブルデータをロード
// @param {string} key - テーブル名
}async function loadTableData(key) {
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;
    const container = document.getElementById("tableContent");
    container.innerHTML = '<div class="empty-state"><div class="empty-icon">\u23f3</div><p>\u52a0\u8f7d\u4e2d...</p></div>';

    try {
        const res = await api[table.apiGet]();
        const data = res.data || [];
        PAGE.dataCache[key] = data;
        renderTable(key, data);
    } catch (e) {
        container.innerHTML = '<div class="empty-state"><div class="empty-icon">\u274c</div><p>\u52a0\u8f7d\u5931\u8d25\uff1a' + e.message + '</p></div>';
    }
}

// データテーブルを描画
// @param {string} key - テーブル名
// @param {Array} data - データ
function renderTable(key, data) {
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;
    const container = document.getElementById("tableContent");

    if (!data || data.length === 0) {
        container.innerHTML = '<div class="table-container"><div class="table-toolbar"><h3>' + table.label + '</h3><button class="btn btn-primary btn-sm" onclick="openAddModal(\'' + key + '\')">\uff0b \u65b0\u589e</button></div><div class="empty-state"><div class="empty-icon">📭</div><p>\u6682\u65e0\u6570\u636e</p></div></div>';
        return;
    }

    const pkField = table.fields.find(f => f.pk);
    const displayFields = table.fields.filter(f => {
        if (["empKana","education","grade","phone","evalComment","reason","changeReason","oldSalary"].includes(f.key)) return false;
        return true;
    });

    let html = '<div class="table-container"><div class="table-toolbar"><h3>' + table.label + ' <span style="font-weight:400;font-size:13px;color:var(--text-light)">(' + data.length + ' \u6761)</span></h3><button class="btn btn-primary btn-sm" onclick="openAddModal(\'' + key + '\')">\uff0b \u65b0\u589e</button></div><div style="overflow-x:auto"><table class="data-table"><thead><tr>';

    displayFields.forEach(f => { html += '<th>' + f.label + '</th>'; });
    html += '<th style="text-align:right">\u64cd\u4f5c</th></tr></thead><tbody>';

    data.forEach(row => {
        html += "<tr>";
        displayFields.forEach(f => { html += '<td>' + formatCell(row, f) + '</td>'; });
        const pk = pkField ? fieldValue(row, pkField) : null;
        html += '<td class="actions"><button class="btn btn-outline btn-sm" onclick="openEditModal(\'' + key + '\', \'' + pk + '\')">\u7f16\u8f91</button><button class="btn btn-danger btn-sm" onclick="confirmDelete(\'' + key + '\', \'' + pk + '\')">\u5220\u9664</button></td></tr>';
    });

    html += '</tbody></table></div></div>';
    container.innerHTML = html;
}

// 新規追加モーダルを開く
// @param {string} key - テーブル名
function openAddModal(key) {
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;
    openFormModal(key, null, '\u65b0\u589e' + table.label);
}

// 編集モーダルを開く（APIからデータ取得）
// @param {string} key - テーブル名
// @param {string|number} pk - 主キー値
async function openEditModal(key, pk) {
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;
    try {
        const res = await api[table.apiGetById](pk);
        if (res.success && res.data) {
            openFormModal(key, res.data, '\u7f16\u8f91' + table.label);
        } else {
            showToast('\u672a\u627e\u5230\u8be5\u8bb0\u5f55', 'error');
        }
    } catch (e) {
        showToast('\u83b7\u53d6\u6570\u636e\u5931\u8d25\uff1a' + e.message, 'error');
    }
}

// フォームモーダルを描画
// @param {string} key - テーブル名
// @param {Object|null} row - 編集時の現在行データ（null=新規）
// @param {string} title - モーダルタイトル
function openFormModal(key, row, title) {
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;
    const isEdit = row !== null;
    const modal = document.getElementById("formModal");
    document.getElementById("formModalTitle").textContent = title;

    let html = '<div class="form-grid">';
    table.fields.forEach(f => {
        const val = isEdit ? (fieldValue(row, f) ?? "") : "";
        const required = f.required ? "required" : "";
        const cls = ["evalComment","reason","changeReason"].includes(f.key) ? ' class="full-width"' : "";

        html += '<div' + cls + '><div class="form-group"><label>' + f.label + (f.required ? ' <span style="color:var(--danger)">*</span>' : "") + '</label>';

                    // 主キーフィールドは編集不可（読み取り専用）
            if (isEdit && f.pk) {
            html += '<input type="' + (f.type === "number" ? "number" : "text") + '" name="' + f.key + '" value="' + val + '" readonly style="background:#f0f0f0;cursor:not-allowed;color:#666">';
            html += '<input type="hidden" name="' + f.key + '" value="' + val + '">';
        } else if (f.type === "select") {
            html += '<select name="' + f.key + '" ' + required + '><option value="">-- \u8bf7\u9009\u62e9 --</option>';
            (f.options || []).forEach(opt => {
                const sel = String(val) === String(opt.v) ? " selected" : "";
                html += '<option value="' + opt.v + '"' + sel + '>' + opt.l + '</option>';
            });
            html += '</select>';
        } else if (f.type === "textarea") {
            html += '<textarea name="' + f.key + '" ' + required + ' maxlength="' + (f.max||'') + '">' + val + '</textarea>';
        } else if (f.type === "number") {
            html += '<input type="number" name="' + f.key + '" value="' + val + '" ' + required + '>';
        } else if (f.type === "date") {
            html += '<input type="date" name="' + f.key + '" value="' + val + '" ' + required + '>';
        } else if (f.type === "email") {
            html += '<input type="email" name="' + f.key + '" value="' + val + '" ' + required + ' maxlength="' + (f.max||50) + '">';
        } else {
            html += '<input type="text" name="' + f.key + '" value="' + val + '" ' + required + ' maxlength="' + (f.max||'') + '">';
        }

        html += '</div></div>';
    });
    html += '</div>';

    document.getElementById("formModalBody").innerHTML = html;
    document.getElementById("formModal").dataset.key = key;
    document.getElementById("formModal").dataset.isEdit = isEdit ? "1" : "0";
    modal.classList.add("active");
// フォームを送信（新規/編集）
// 現在のモードを自動識別し、対応するAPIを呼び出す
}async function submitForm() {
    const modal = document.getElementById("formModal");
    const key = modal.dataset.key;
    const isEdit = modal.dataset.isEdit === "1";
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;

    const formData = {};
    const inputs = modal.querySelectorAll("[name]");
    let valid = true;
    inputs.forEach(inp => {
        if (inp.type === "hidden") { formData[inp.name] = inp.value; return; }
        if (inp.hasAttribute("required") && !inp.value.trim()) { valid = false; }
        formData[inp.name] = inp.value.trim();
    });
                // 入力チェック
            if (!valid) { showToast("\u8bf7\u586b\u5199\u6240\u6709\u5fc5\u586b\u5b57\u6bb5", "error"); return; }

                // 数値フィールドを数値型に変換
            table.fields.filter(f => f.type === "number").forEach(f => {
        if (formData[f.key] !== "") formData[f.key] = Number(formData[f.key]);
    });

    try {
                    // 編集モード: PUT APIを呼び出す
            if (isEdit) {
            const pkField = table.fields.find(f => f.pk);
            const pk = pkField ? formData[pkField.key] : null;
            await api[table.apiUpdate](pk, formData);
            showToast("\u66f4\u65b0\u6210\u529f", "success");
        } else {
            await api[table.apiCreate](formData);
            showToast("\u521b\u5efa\u6210\u529f", "success");
        }
        closeModal("formModal");
        if (PAGE.currentTable === "search") {
            executeSearch();
        } else {
            await loadTableData(key);
        }
    } catch (e) {
        showToast(e.message || "\u64cd\u4f5c\u5931\u8d25", "error");
    }
}

// 削除確認ダイアログを表示
// @param {string} key - テーブル名
// @param {string|number} pk - 削除する主キー値
function confirmDelete(key, pk) {
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;
    const pkField = table.fields.find(f => f.pk);
    const data = PAGE.dataCache[key] || PAGE.searchResults || [];
    const pkVal = isNaN(pk) ? pk : Number(pk);
    const row = data.find(r => String(fieldValue(r, pkField)) === String(pkVal));
    const label = row ? (fieldValue(row, pkField) || pk) : pk;

    document.getElementById("confirmText").textContent = "\u786e\u5b9a\u8981\u5220\u9664 " + table.label + " \u4e2d\u7f16\u53f7\u4e3a \"" + label + "\" \u7684\u8bb0\u5f55\u5417\uff1f\u6b64\u64cd\u4f5c\u4e0d\u53ef\u64a4\u9500\u3002";
    document.getElementById("confirmModal").dataset.key = key;
    document.getElementById("confirmModal").dataset.pk = pk;
    document.getElementById("confirmModal").classList.add("active");
}

// 削除を実行（確認後に呼び出し）
async function doDelete() {
    const modal = document.getElementById("confirmModal");
    const key = modal.dataset.key;
    const pk = modal.dataset.pk;
    const table = PAGE.tables.find(t => t.key === key);
    if (!table) return;

    try {
        await api[table.apiDelete](pk);
        showToast("\u5220\u9664\u6210\u529f", "success");
        closeModal("confirmModal");
        if (PAGE.currentTable === "search") {
            executeSearch();
        } else {
            await loadTableData(key);
        }
    } catch (e) {
        showToast(e.message || "\u5220\u9664\u5931\u8d25", "error");
    }
}

// モーダルを閉じる
// @param {string} id - モーダル要素ID
function closeModal(id) {
    document.getElementById(id).classList.remove("active");
}

document.addEventListener("click", function(e) {
    if (e.target.classList.contains("modal-overlay")) {
        e.target.classList.remove("active");
    }
});

// 参照データをロード（部署・職位マスタ）
// 初期化時に自動呼び出される
async function loadReferenceData() {
    try {
        const deptRes = await api.getDepts();
        if (deptRes.success && deptRes.data) {
            deptRes.data.forEach(d => { PAGE.deptMap[d.deptCd] = d.deptName; });
        }
        const posRes = await api.getPositions();
        if (posRes.success && posRes.data) {
            posRes.data.forEach(p => { PAGE.positionMap[p.positionCd] = p.positionName; });
        }
    } catch(e) {
        console.warn("Failed to load reference data:", e);
    }
}

document.addEventListener("DOMContentLoaded", async function() {
    await loadReferenceData();
    const token = localStorage.getItem("token");
    if (!token) { window.location.href = "login.html"; return; }
    const username = localStorage.getItem("username") || "chenyun";
    document.getElementById("userName").textContent = username;

    initNavigation();
    if (PAGE.tables.length > 0) {
        switchTable("search");
    }
});