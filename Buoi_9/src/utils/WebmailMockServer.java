package utils;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 9 - UTILITY: WEBMAIL MOCK SERVER
 * ==============================================================================
 */
public class WebmailMockServer {

    private static HttpServer server;
    public static final int PORT = 8089;
    public static final String BASE_URL = "http://localhost:" + PORT + "/";

    public static synchronized void startServer() {
        if (server != null) return;
        try {
            server = HttpServer.create(new InetSocketAddress(PORT), 0);
            server.createContext("/", new WebmailHandler());
            server.setExecutor(null);
            server.start();
            System.out.println(">>> WebmailMockServer đã khởi động tại: " + BASE_URL);
        } catch (IOException e) {
            System.err.println("Không thể khởi động WebmailMockServer: " + e.getMessage());
        }
    }

    public static synchronized void stopServer() {
        if (server != null) {
            server.stop(0);
            server = null;
            System.out.println(">>> WebmailMockServer đã dừng.");
        }
    }

    private static class WebmailHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = "<!DOCTYPE html>\n" +
                    "<html lang='vi'>\n" +
                    "<head>\n" +
                    "    <meta charset='UTF-8'>\n" +
                    "    <title>Webmail Portal - Gmail AUT</title>\n" +
                    "    <style>\n" +
                    "        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; background: #f6f8fc; }\n" +
                    "        header { background: #fff; padding: 12px 24px; border-bottom: 1px solid #e0e0e0; display: flex; justify-content: space-between; align-items: center; }\n" +
                    "        .logo { font-size: 20px; font-weight: bold; color: #ea4335; }\n" +
                    "        .container { max-width: 900px; margin: 20px auto; background: #fff; padding: 24px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.08); }\n" +
                    "        .btn { padding: 8px 16px; border-radius: 4px; border: none; cursor: pointer; font-weight: bold; }\n" +
                    "        .btn-primary { background: #1a73e8; color: #fff; }\n" +
                    "        .btn-danger { background: #ea4335; color: #fff; }\n" +
                    "        .form-group { margin-bottom: 14px; }\n" +
                    "        .form-group label { display: block; margin-bottom: 6px; font-weight: 500; }\n" +
                    "        .form-group input, .form-group textarea { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }\n" +
                    "        .nav-tabs { display: flex; gap: 10px; margin-bottom: 20px; border-bottom: 2px solid #eee; padding-bottom: 8px; }\n" +
                    "        .tab-btn { padding: 8px 14px; cursor: pointer; background: #e8f0fe; border-radius: 4px; color: #1a73e8; font-weight: 600; text-decoration: none; }\n" +
                    "        .toast { display: none; padding: 12px; background: #323232; color: #fff; border-radius: 4px; position: fixed; bottom: 20px; left: 20px; }\n" +
                    "        table { width: 100%; border-collapse: collapse; margin-top: 15px; }\n" +
                    "        th, td { border: 1px solid #e0e0e0; padding: 10px; text-align: left; }\n" +
                    "        th { background: #f8f9fa; }\n" +
                    "        .email-row:hover { background: #f1f3f4; cursor: pointer; }\n" +
                    "    </style>\n" +
                    "</head>\n" +
                    "<body>\n" +
                    "    <header>\n" +
                    "        <div class='logo'>M-Gmail Webmail Testing Portal</div>\n" +
                    "        <div id='userSection' style='display:none;'>\n" +
                    "            <span id='currentUserLabel' style='margin-right:12px; font-weight:600;'></span>\n" +
                    "            <button id='logoutBtn' class='btn btn-danger' onclick='logout()'>Logout</button>\n" +
                    "        </div>\n" +
                    "    </header>\n" +
                    "    <div class='container'>\n" +
                    "        <!-- 1. LOGIN SECTION -->\n" +
                    "        <div id='loginSection'>\n" +
                    "            <h2>Đăng nhập Gmail AUT</h2>\n" +
                    "            <div class='form-group'>\n" +
                    "                <label for='username'>Email hoặc số điện thoại:</label>\n" +
                    "                <input type='text' id='username' placeholder='vd: tester1@gmail.com'>\n" +
                    "            </div>\n" +
                    "            <div class='form-group'>\n" +
                    "                <label for='password'>Mật khẩu:</label>\n" +
                    "                <input type='password' id='password' placeholder='Nhập mật khẩu'>\n" +
                    "            </div>\n" +
                    "            <button id='loginBtn' class='btn btn-primary' onclick='login()'>Tiếp theo (Login)</button>\n" +
                    "        </div>\n" +
                    "        <!-- 2. MAIN APPLICATION -->\n" +
                    "        <div id='mainAppSection' style='display:none;'>\n" +
                    "            <div class='nav-tabs'>\n" +
                    "                <a class='tab-btn' id='inboxTabBtn' onclick='switchTab(\"inboxTab\")'>Hộp thư đến (Inbox)</a>\n" +
                    "                <a class='tab-btn' id='composeTabBtn' onclick='switchTab(\"composeTab\")'>Soạn thư (Compose)</a>\n" +
                    "                <a class='tab-btn' id='contactsTabBtn' onclick='switchTab(\"contactsTab\")'>Danh bạ (Contacts)</a>\n" +
                    "            </div>\n" +
                    "            <!-- TAB COMPOSE EMAIL -->\n" +
                    "            <div id='composeTab' style='display:none;'>\n" +
                    "                <h3>Soạn thư mới (Compose Email)</h3>\n" +
                    "                <div class='form-group'>\n" +
                    "                    <label for='emailTo'>Người nhận (To):</label>\n" +
                    "                    <input type='text' id='emailTo'>\n" +
                    "                </div>\n" +
                    "                <div class='form-group'>\n" +
                    "                    <label for='emailSubject'>Chủ đề (Subject):</label>\n" +
                    "                    <input type='text' id='emailSubject'>\n" +
                    "                </div>\n" +
                    "                <div class='form-group'>\n" +
                    "                    <label for='emailBody'>Nội dung thư:</label>\n" +
                    "                    <textarea id='emailBody' rows='4'></textarea>\n" +
                    "                </div>\n" +
                    "                <div class='form-group'>\n" +
                    "                    <label for='fileUpload'>Đính kèm tệp tin:</label>\n" +
                    "                    <input type='file' id='fileUpload'>\n" +
                    "                </div>\n" +
                    "                <button id='sendBtn' class='btn btn-primary' onclick='sendEmail()'>Gửi (Send)</button>\n" +
                    "                <div id='sendStatus' style='display:none; margin-top:10px; color:#0f9d58; font-weight:bold;'></div>\n" +
                    "            </div>\n" +
                    "            <!-- TAB CONTACTS -->\n" +
                    "            <div id='contactsTab' style='display:none;'>\n" +
                    "                <h3>Quản lý Danh bạ (Contacts)</h3>\n" +
                    "                <div class='form-group'>\n" +
                    "                    <label for='contactName'>Họ và tên:</label>\n" +
                    "                    <input type='text' id='contactName'>\n" +
                    "                </div>\n" +
                    "                <div class='form-group'>\n" +
                    "                    <label for='contactEmail'>Email liên hệ:</label>\n" +
                    "                    <input type='email' id='contactEmail'>\n" +
                    "                </div>\n" +
                    "                <div class='form-group'>\n" +
                    "                    <label for='contactPhone'>Số điện thoại:</label>\n" +
                    "                    <input type='tel' id='contactPhone'>\n" +
                    "                </div>\n" +
                    "                <button id='saveContactBtn' class='btn btn-primary' onclick='saveContact()'>Lưu liên hệ (Save)</button>\n" +
                    "                <h4 style='margin-top:20px;'>Danh sách liên hệ:</h4>\n" +
                    "                <table id='contactsTable'>\n" +
                    "                    <thead><tr><th>Tên</th><th>Email</th><th>Điện thoại</th></tr></thead>\n" +
                    "                    <tbody id='contactsBody'><tr><td>Nguyen Van An</td><td>an.nguyen@testmail.com</td><td>0912345678</td></tr></tbody>\n" +
                    "                </table>\n" +
                    "            </div>\n" +
                    "            <!-- TAB INBOX / RECEIVING EMAIL -->\n" +
                    "            <div id='inboxTab'>\n" +
                    "                <h3>Hộp thư đến (Inbox)</h3>\n" +
                    "                <table>\n" +
                    "                    <thead><tr><th>Người gửi</th><th>Tiêu đề thư</th><th>Thời gian</th></tr></thead>\n" +
                    "                    <tbody id='inboxBody'>\n" +
                    "                        <tr class='email-row' onclick='openEmailDetails(\"Google Security\", \"Cảnh báo bảo mật mới\", \"Tài khoản vừa được truy cập từ máy tính lạ.\")'>\n" +
                    "                            <td>Google Security</td><td><b>Cảnh báo bảo mật mới</b></td><td>10:30 AM</td>\n" +
                    "                        </tr>\n" +
                    "                        <tr class='email-row' onclick='openEmailDetails(\"Manager AutoTest\", \"Báo cáo kiểm thử tự động\", \"Tiến độ hoàn thành 100% tất cả các bài tập.\")'>\n" +
                    "                            <td>Manager AutoTest</td><td><b>Báo cáo kiểm thử tự động</b></td><td>Hôm qua</td>\n" +
                    "                        </tr>\n" +
                    "                    </tbody>\n" +
                    "                </table>\n" +
                    "                <div id='emailDetailSection' style='display:none; margin-top:20px; padding:16px; background:#f8f9fa; border:1px solid #ddd; border-radius:4px;'>\n" +
                    "                    <h4 id='detailSubject'></h4>\n" +
                    "                    <p><b>Từ: </b><span id='detailSender'></span></p>\n" +
                    "                    <div id='detailContent'></div>\n" +
                    "                </div>\n" +
                    "            </div>\n" +
                    "        </div>\n" +
                    "    </div>\n" +
                    "    <div id='toast' class='toast'></div>\n" +
                    "    <script>\n" +
                    "        function showToast(msg) {\n" +
                    "            var t = document.getElementById('toast');\n" +
                    "            t.innerText = msg; t.style.display = 'block';\n" +
                    "            setTimeout(function() { t.style.display = 'none'; }, 3000);\n" +
                    "        }\n" +
                    "        function login() {\n" +
                    "            var u = document.getElementById('username').value;\n" +
                    "            if(!u) { alert('Vui lòng nhập tài khoản'); return; }\n" +
                    "            document.getElementById('loginSection').style.display = 'none';\n" +
                    "            document.getElementById('mainAppSection').style.display = 'block';\n" +
                    "            document.getElementById('userSection').style.display = 'block';\n" +
                    "            document.getElementById('currentUserLabel').innerText = u;\n" +
                    "            showToast('Đăng nhập thành công: ' + u);\n" +
                    "        }\n" +
                    "        function logout() {\n" +
                    "            document.getElementById('mainAppSection').style.display = 'none';\n" +
                    "            document.getElementById('userSection').style.display = 'none';\n" +
                    "            document.getElementById('loginSection').style.display = 'block';\n" +
                    "            document.getElementById('username').value = '';\n" +
                    "            document.getElementById('password').value = '';\n" +
                    "            showToast('Đã đăng xuất tài khoản.');\n" +
                    "        }\n" +
                    "        function switchTab(tabId) {\n" +
                    "            document.getElementById('composeTab').style.display = 'none';\n" +
                    "            document.getElementById('contactsTab').style.display = 'none';\n" +
                    "            document.getElementById('inboxTab').style.display = 'none';\n" +
                    "            document.getElementById(tabId).style.display = 'block';\n" +
                    "        }\n" +
                    "        function sendEmail() {\n" +
                    "            var to = document.getElementById('emailTo').value;\n" +
                    "            var sub = document.getElementById('emailSubject').value;\n" +
                    "            if(!to) { alert('Chưa nhập người nhận'); return; }\n" +
                    "            var s = document.getElementById('sendStatus');\n" +
                    "            s.innerText = 'Đã gửi thư thành công (Message sent) tới: ' + to;\n" +
                    "            s.style.display = 'block';\n" +
                    "            showToast('Đã gửi thư thành công (Message sent) tới: ' + to);\n" +
                    "        }\n" +
                    "        function saveContact() {\n" +
                    "            var name = document.getElementById('contactName').value;\n" +
                    "            var email = document.getElementById('contactEmail').value;\n" +
                    "            var phone = document.getElementById('contactPhone').value;\n" +
                    "            if(!name) { alert('Chưa nhập tên'); return; }\n" +
                    "            var tr = document.createElement('tr');\n" +
                    "            tr.innerHTML = '<td>' + name + '</td><td>' + email + '</td><td>' + phone + '</td>';\n" +
                    "            document.getElementById('contactsBody').appendChild(tr);\n" +
                    "            showToast('Đã lưu contact thành công: ' + name);\n" +
                    "            document.getElementById('contactName').value = '';\n" +
                    "            document.getElementById('contactEmail').value = '';\n" +
                    "            document.getElementById('contactPhone').value = '';\n" +
                    "        }\n" +
                    "        function openEmailDetails(sender, sub, body) {\n" +
                    "            document.getElementById('emailDetailSection').style.display = 'block';\n" +
                    "            document.getElementById('detailSubject').innerText = sub;\n" +
                    "            document.getElementById('detailSender').innerText = sender;\n" +
                    "            document.getElementById('detailContent').innerText = body;\n" +
                    "            showToast('Đang đọc thư: ' + sub);\n" +
                    "        }\n" +
                    "    </script>\n" +
                    "</body>\n" +
                    "</html>";

            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}
