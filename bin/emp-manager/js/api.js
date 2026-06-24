/*
 * APIクライアント - 従業員管理システム
 * 
 * REST APIのラッパー提供
 * - 自動でJWT Tokenを添付
 * - 統一エラー処理
 * - 支持6テーブルのCRUD + 従業員検索
 */

const API_BASE = "http://localhost:8100";

const api = {
    // 統一APIリクエストメソッド
    // 自動でJWT Tokenを添付，解析响应，統一エラー処理
    async request(method, path, body) {
        const token = localStorage.getItem("token");
        if (!token) { window.location.href = "login.html"; return; }

        const opts = {
            method,
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + token
            }
        };
        if (body) opts.body = JSON.stringify(body);

        let res, data;
        try {
            res = await fetch(API_BASE + path, opts);
            data = await res.json();
        } catch (e) {
            throw new Error("网络连接失败，请确认后端服务是否已启动");
        }

        if (!res.ok || !data.success) {
            throw new Error(data.message || "请求失败");
        }
        return data;
    },

    // ログイン（Token不要）
    login(username, password) {
        return fetch(API_BASE + "/api/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, password })
        }).then(r => r.json());
    },

    // ??

// ========== 部署 CRUD ==========
    getDepts() { return this.request("GET", "/api/depts"); },
    getDept(id) { return this.request("GET", "/api/depts/" + id); },
    createDept(data) { return this.request("POST", "/api/depts", data); },
    updateDept(id, data) { return this.request("PUT", "/api/depts/" + id, data); },
    deleteDept(id) { return this.request("DELETE", "/api/depts/" + id); },

    // ??

// ========== 職位 CRUD ==========
    getPositions() { return this.request("GET", "/api/positions"); },
    getPosition(id) { return this.request("GET", "/api/positions/" + id); },
    createPosition(data) { return this.request("POST", "/api/positions", data); },
    updatePosition(id, data) { return this.request("PUT", "/api/positions/" + id, data); },
    deletePosition(id) { return this.request("DELETE", "/api/positions/" + id); },

    // ??

// ========== 従業員 CRUD + 検索 ==========
    getEmployees() { return this.request("GET", "/api/employees"); },
    getEmployee(id) { return this.request("GET", "/api/employees/" + id); },
    createEmployee(data) { return this.request("POST", "/api/employees", data); },
    updateEmployee(id, data) { return this.request("PUT", "/api/employees/" + id, data); },
    deleteEmployee(id) { return this.request("DELETE", "/api/employees/" + id); },
    searchEmployees(criteria) { return this.request("POST", "/api/employees/search", criteria); },

    // ??

// ========== 休暇 CRUD ==========
    getLeaves() { return this.request("GET", "/api/leaves"); },
    getLeave(id) { return this.request("GET", "/api/leaves/" + id); },
    createLeave(data) { return this.request("POST", "/api/leaves", data); },
    updateLeave(id, data) { return this.request("PUT", "/api/leaves/" + id, data); },
    deleteLeave(id) { return this.request("DELETE", "/api/leaves/" + id); },

    // ??

// ========== 月次評価 CRUD ==========
    getScores() { return this.request("GET", "/api/scores"); },
    getScore(id) { return this.request("GET", "/api/scores/" + id); },
    createScore(data) { return this.request("POST", "/api/scores", data); },
    updateScore(id, data) { return this.request("PUT", "/api/scores/" + id, data); },
    deleteScore(id) { return this.request("DELETE", "/api/scores/" + id); },

    // ??

// ========== 給与ログ CRUD ==========
    getSalaries() { return this.request("GET", "/api/salaries"); },
    getSalary(id) { return this.request("GET", "/api/salaries/" + id); },
    createSalary(data) { return this.request("POST", "/api/salaries", data); },
    updateSalary(id, data) { return this.request("PUT", "/api/salaries/" + id, data); },
    deleteSalary(id) { return this.request("DELETE", "/api/salaries/" + id); }
};
