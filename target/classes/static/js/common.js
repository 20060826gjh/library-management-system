// 公共JS函数
const API_BASE = '/library/api';

// 显示消息提示
function showMessage(message, type = 'info') {
    const msgDiv = document.createElement('div');
    msgDiv.className = `message message-${type} show`;
    msgDiv.textContent = message;
    document.body.appendChild(msgDiv);

    setTimeout(() => {
        msgDiv.classList.remove('show');
        setTimeout(() => {
            document.body.removeChild(msgDiv);
        }, 300);
    }, 2000);
}

// 封装AJAX请求
function ajaxRequest(url, method = 'GET', data = null) {
    return new Promise((resolve, reject) => {
        const xhr = new XMLHttpRequest();
        xhr.withCredentials = true;

        let requestUrl = API_BASE + url;
        let requestData = null;

        if (method === 'GET' && data) {
            const params = new URLSearchParams(data).toString();
            requestUrl += '?' + params;
        }

        xhr.open(method, requestUrl, true);
        xhr.setRequestHeader('Content-Type', 'application/json');

        xhr.onreadystatechange = function() {
            if (xhr.readyState === 4) {
                try {
                    const response = JSON.parse(xhr.responseText);
                    if (response.code === 200) {
                        resolve(response);
                    } else if (response.code === 401) {
                        showMessage('请先登录', 'error');
                        setTimeout(() => {
                            window.location.href = '/library/login.html';
                        }, 1000);
                        reject(response);
                    } else {
                        showMessage(response.message || '请求失败', 'error');
                        reject(response);
                    }
                } catch (e) {
                    reject(e);
                }
            }
        };

        xhr.onerror = function() {
            showMessage('网络错误，请稍后重试', 'error');
            reject(new Error('Network error'));
        };

        if (method !== 'GET' && data) {
            requestData = JSON.stringify(data);
        }

        xhr.send(requestData);
    });
}

// GET请求
function get(url, data) {
    return ajaxRequest(url, 'GET', data);
}

// POST请求
function post(url, data) {
    return ajaxRequest(url, 'POST', data);
}

// PUT请求
function put(url, data) {
    return ajaxRequest(url, 'PUT', data);
}

// DELETE请求
function del(url) {
    return ajaxRequest(url, 'DELETE');
}

// 获取URL参数
function getQueryParam(name) {
    const urlParams = new URLSearchParams(window.location.search);
    return urlParams.get(name);
}

// 格式化日期
function formatDate(date, format = 'YYYY-MM-DD') {
    if (!date) return '';
    const d = new Date(date);
    const year = d.getFullYear();
    const month = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    const hours = String(d.getHours()).padStart(2, '0');
    const minutes = String(d.getMinutes()).padStart(2, '0');
    const seconds = String(d.getSeconds()).padStart(2, '0');

    return format
        .replace('YYYY', year)
        .replace('MM', month)
        .replace('DD', day)
        .replace('HH', hours)
        .replace('mm', minutes)
        .replace('ss', seconds);
}

// 格式化日期时间
function formatDateTime(date) {
    return formatDate(date, 'YYYY-MM-DD HH:mm:ss');
}

// 获取状态描述
function getBorrowStatusText(status) {
    const statusMap = {
        1: '借出中',
        2: '已归还',
        3: '已超期'
    };
    return statusMap[status] || '未知';
}

// 获取状态标签样式
function getBorrowStatusClass(status) {
    const classMap = {
        1: 'status-info',
        2: 'status-success',
        3: 'status-danger'
    };
    return classMap[status] || 'status-info';
}

// 获取预约状态描述
function getAppointStatusText(status) {
    const statusMap = {
        1: '待处理',
        2: '已完成',
        3: '已取消'
    };
    return statusMap[status] || '未知';
}

// 获取预约状态标签样式
function getAppointStatusClass(status) {
    const classMap = {
        1: 'status-warning',
        2: 'status-success',
        3: 'status-info'
    };
    return classMap[status] || 'status-info';
}

// 获取角色描述
function getRoleText(role) {
    const roleMap = {
        1: '管理员',
        2: '普通用户'
    };
    return roleMap[role] || '未知';
}

// 获取用户状态描述
function getUserStatusText(status) {
    return status === 1 ? '正常' : '禁用';
}

// 获取用户状态标签样式
function getUserStatusClass(status) {
    return status === 1 ? 'status-success' : 'status-danger';
}

// 生成星星评分HTML
function generateStars(rating) {
    if (!rating) rating = 0;
    const fullStars = Math.floor(rating);
    const hasHalf = rating % 1 >= 0.5;
    let html = '';
    for (let i = 0; i < fullStars; i++) {
        html += '★';
    }
    if (hasHalf) {
        html += '☆';
    }
    for (let i = fullStars + (hasHalf ? 1 : 0); i < 5; i++) {
        html += '☆';
    }
    return `<span class="rating">${html} ${rating}分</span>`;
}

// 检查登录状态
function checkLogin() {
    // 这里可以添加登录检查逻辑
    return true;
}

// 退出登录
function logout() {
    post('/user/logout').then(() => {
        showMessage('退出成功', 'success');
        setTimeout(() => {
            window.location.href = '/library/login.html';
        }, 500);
    }).catch(() => {
        window.location.href = '/library/login.html';
    });
}

// 初始化页面头部
function initHeader() {
    const headerHtml = `
        <div class="header">
            <div class="nav">
                <a href="/library/index.html" class="logo">📚 图书管理系统</a>
                <ul class="nav-menu">
                    <li><a href="/library/index.html" class="active">首页</a></li>
                    <li><a href="/library/books.html">图书列表</a></li>
                    <li><a href="/library/profile.html">个人中心</a></li>
                </ul>
                <div class="user-info" id="userInfo">
                    <span>加载中...</span>
                </div>
            </div>
        </div>
    `;

    // 检查是否已有header
    if (!document.querySelector('.header')) {
        const headerDiv = document.createElement('div');
        headerDiv.innerHTML = headerHtml;
        document.body.insertBefore(headerDiv.firstElementChild, document.body.firstChild);
    }

    // 获取用户信息
    get('/user/info').then(res => {
        const user = res.data;
        const userInfo = document.getElementById('userInfo');
        if (userInfo) {
            let html = '';
            if (user) {
                html = `<span>欢迎，${user.realName || user.username}</span>`;
                if (user.role === 1) {
                    html += `<a href="/library/admin/index.html" class="btn">管理后台</a>`;
                }
                html += `<button class="btn" onclick="logout()">退出</button>`;
            } else {
                html = `<a href="/library/login.html" class="btn">登录</a>`;
            }
            userInfo.innerHTML = html;
        }
    }).catch(() => {
        const userInfo = document.getElementById('userInfo');
        if (userInfo) {
            userInfo.innerHTML = `<a href="/library/login.html" class="btn">登录</a>`;
        }
    });
}

// 初始化管理员侧边栏
function initAdminSidebar(activeMenu) {
    const sidebarHtml = `
        <div class="sidebar">
            <ul class="sidebar-menu">
                <li><a href="/library/admin/index.html" class="${activeMenu === 'dashboard' ? 'active' : ''}">📊 数据统计</a></li>
                <li><a href="/library/admin/book-manage.html" class="${activeMenu === 'book' ? 'active' : ''}">📚 图书管理</a></li>
                <li><a href="/library/admin/category-manage.html" class="${activeMenu === 'category' ? 'active' : ''}">📁 分类管理</a></li>
                <li><a href="/library/admin/user-manage.html" class="${activeMenu === 'user' ? 'active' : ''}">👥 用户管理</a></li>
                <li><a href="/library/admin/borrow-manage.html" class="${activeMenu === 'borrow' ? 'active' : ''}">📖 借阅管理</a></li>
                <li><a href="/library/admin/appointment-manage.html" class="${activeMenu === 'appointment' ? 'active' : ''}">📅 预约管理</a></li>
                <li><a href="/library/index.html">🏠 返回首页</a></li>
            </ul>
        </div>
    `;

    const layout = document.querySelector('.layout');
    if (layout) {
        const sidebarDiv = document.createElement('div');
        sidebarDiv.innerHTML = sidebarHtml;
        layout.insertBefore(sidebarDiv.firstElementChild, layout.firstChild);
    }
}

// 分页组件
function renderPagination(containerId, pageNum, totalPages, total, onPageChange) {
    const container = document.getElementById(containerId);
    if (!container) return;

    let html = '';

    // 上一页
    html += `<span class="page-btn ${pageNum === 1 ? '' : ''}" onclick="${pageNum > 1 ? onPageChange + '(' + (pageNum - 1) + ')' : ''}">上一页</span>`;

    // 页码
    const maxVisiblePages = 5;
    let startPage = Math.max(1, pageNum - Math.floor(maxVisiblePages / 2));
    let endPage = Math.min(totalPages, startPage + maxVisiblePages - 1);

    if (endPage - startPage < maxVisiblePages - 1) {
        startPage = Math.max(1, endPage - maxVisiblePages + 1);
    }

    if (startPage > 1) {
        html += `<span class="page-btn" onclick="${onPageChange}(1)">1</span>`;
        if (startPage > 2) {
            html += `<span>...</span>`;
        }
    }

    for (let i = startPage; i <= endPage; i++) {
        html += `<span class="page-btn ${i === pageNum ? 'active' : ''}" onclick="${onPageChange}(${i})">${i}</span>`;
    }

    if (endPage < totalPages) {
        if (endPage < totalPages - 1) {
            html += `<span>...</span>`;
        }
        html += `<span class="page-btn" onclick="${onPageChange}(${totalPages})">${totalPages}</span>`;
    }

    // 下一页
    html += `<span class="page-btn" onclick="${pageNum < totalPages ? onPageChange + '(' + (pageNum + 1) + ')' : ''}">下一页</span>`;

    html += `<span class="page-info">共 ${total} 条，第 ${pageNum}/${totalPages} 页</span>`;

    container.innerHTML = html;
}

// 页面加载完成后初始化
document.addEventListener('DOMContentLoaded', function() {
    // 添加消息容器
    const msgContainer = document.createElement('div');
    msgContainer.id = 'message-container';
    document.body.appendChild(msgContainer);
});
