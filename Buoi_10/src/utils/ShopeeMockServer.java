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
 * BÀI THỰC HÀNH SỐ 10 - UTILITY: SHOPEE E-COMMERCE MOCK SERVER
 * Máy chủ thương mại điện tử chuẩn giao diện Shopee Việt Nam, cung cấp:
 * 1. Sản phẩm đơn lẻ (Single item)
 * 2. Sản phẩm biến thể (Màu sắc, Size, Số lượng)
 * 3. Trang giỏ hàng (Cập nhật số lượng, Xóa sản phẩm, Tính toán tổng tiền)
 * ==============================================================================
 */
public class ShopeeMockServer {

    private static HttpServer server;
    public static final int PORT = 8090;
    public static final String BASE_URL = "http://localhost:" + PORT + "/";

    public static synchronized void startServer() {
        if (server != null) return;
        try {
            server = HttpServer.create(new InetSocketAddress(PORT), 0);
            server.createContext("/", new ShopeeHandler());
            server.setExecutor(null);
            server.start();
            System.out.println(">>> ShopeeMockServer đã khởi động tại: " + BASE_URL);
        } catch (IOException e) {
            System.err.println("Không thể khởi động ShopeeMockServer: " + e.getMessage());
        }
    }

    public static synchronized void stopServer() {
        if (server != null) {
            server.stop(0);
            server = null;
            System.out.println(">>> ShopeeMockServer đã dừng.");
        }
    }

    private static class ShopeeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = "<!DOCTYPE html>\n" +
                    "<html lang='vi'>\n" +
                    "<head>\n" +
                    "    <meta charset='UTF-8'>\n" +
                    "    <title>Shopee Việt Nam | Mua và Bán Trên Ứng Dụng Hoặc Website</title>\n" +
                    "    <style>\n" +
                    "        body { font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif; margin: 0; background: #f5f5f5; color: #333; }\n" +
                    "        header { background: #ee4d2d; color: #fff; padding: 16px 32px; display: flex; justify-content: space-between; align-items: center; position: sticky; top: 0; z-index: 100; }\n" +
                    "        .logo { font-size: 24px; font-weight: bold; cursor: pointer; }\n" +
                    "        .cart-wrapper { position: relative; cursor: pointer; }\n" +
                    "        .cart-badge { background: #fff; color: #ee4d2d; font-weight: bold; border-radius: 12px; padding: 2px 8px; font-size: 14px; margin-left: 6px; }\n" +
                    "        .container { max-width: 1100px; margin: 24px auto; background: #fff; padding: 24px; border-radius: 4px; box-shadow: 0 1px 3px rgba(0,0,0,0.1); }\n" +
                    "        .product-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 24px; }\n" +
                    "        .product-card { border: 1px solid #e8e8e8; padding: 16px; border-radius: 4px; }\n" +
                    "        .price { font-size: 22px; color: #ee4d2d; font-weight: bold; margin: 10px 0; }\n" +
                    "        .options { margin: 12px 0; }\n" +
                    "        .opt-btn { padding: 6px 14px; border: 1px solid #ccc; background: #fff; margin-right: 8px; cursor: pointer; border-radius: 2px; }\n" +
                    "        .opt-btn.active { border-color: #ee4d2d; color: #ee4d2d; font-weight: bold; }\n" +
                    "        .btn-add-cart { background: rgba(238,77,45,0.1); color: #ee4d2d; border: 1px solid #ee4d2d; padding: 10px 20px; font-weight: bold; cursor: pointer; border-radius: 2px; margin-top: 10px; }\n" +
                    "        .btn-add-cart:hover { background: rgba(238,77,45,0.2); }\n" +
                    "        .toast { display: none; padding: 14px 24px; background: rgba(0,0,0,0.8); color: #fff; border-radius: 4px; position: fixed; top: 40%; left: 50%; transform: translate(-50%, -50%); z-index: 1000; font-size: 16px; }\n" +
                    "        table { width: 100%; border-collapse: collapse; margin-top: 20px; }\n" +
                    "        th, td { border-bottom: 1px solid #eee; padding: 14px; text-align: left; }\n" +
                    "        .btn-delete { color: #ee4d2d; cursor: pointer; border: none; background: none; font-weight: 500; }\n" +
                    "        .qty-input { width: 50px; text-align: center; padding: 4px; }\n" +
                    "    </style>\n" +
                    "</head>\n" +
                    "<body>\n" +
                    "    <header>\n" +
                    "        <div class='logo' onclick='showProducts()'>Shopee</div>\n" +
                    "        <div class='cart-wrapper' id='cartIcon' onclick='showCart()'>\n" +
                    "            🛒 Giỏ Hàng <span id='cartCount' class='cart-badge'>0</span>\n" +
                    "        </div>\n" +
                    "    </header>\n" +
                    "    <div class='container'>\n" +
                    "        <!-- DANH SÁCH SẢN PHẨM -->\n" +
                    "        <div id='productsSection'>\n" +
                    "            <h2>Sản Phẩm Đang Bán</h2>\n" +
                    "            <div class='product-grid'>\n" +
                    "                <!-- SẢN PHẨM 1: ĐƠN LẺ -->\n" +
                    "                <div class='product-card' id='product1'>\n" +
                    "                    <h3 id='p1Title'>Áo Thun Cotton Basic</h3>\n" +
                    "                    <div class='price' id='p1Price'>150.000₫</div>\n" +
                    "                    <p>Chất liệu 100% cotton thoáng mát, mềm mại co giãn.</p>\n" +
                    "                    <button id='addCartBtn1' class='btn-add-cart' onclick='addSingleItem()'>Thêm Vào Giỏ Hàng</button>\n" +
                    "                </div>\n" +
                    "                <!-- SẢN PHẨM 2: CÓ BIẾN THỂ -->\n" +
                    "                <div class='product-card' id='product2'>\n" +
                    "                    <h3 id='p2Title'>Giày Thể Thao Sneaker</h3>\n" +
                    "                    <div class='price' id='p2Price'>350.000₫</div>\n" +
                    "                    <div class='options'>\n" +
                    "                        <b>Màu sắc: </b>\n" +
                    "                        <button type='button' class='opt-btn active' id='colorWhite' onclick='selectColor(this, \"Trắng\")'>Trắng</button>\n" +
                    "                        <button type='button' class='opt-btn' id='colorBlack' onclick='selectColor(this, \"Đen\")'>Đen</button>\n" +
                    "                    </div>\n" +
                    "                    <div class='options'>\n" +
                    "                        <b>Kích thước: </b>\n" +
                    "                        <button type='button' class='opt-btn active' id='size40' onclick='selectSize(this, \"40\")'>40</button>\n" +
                    "                        <button type='button' class='opt-btn' id='size41' onclick='selectSize(this, \"41\")'>41</button>\n" +
                    "                    </div>\n" +
                    "                    <div class='options'>\n" +
                    "                        <b>Số lượng: </b>\n" +
                    "                        <input type='number' id='p2Quantity' value='2' min='1' style='width:60px; padding:4px;'>\n" +
                    "                    </div>\n" +
                    "                    <button id='addCartBtn2' class='btn-add-cart' onclick='addVariationItem()'>Thêm Vào Giỏ Hàng</button>\n" +
                    "                </div>\n" +
                    "            </div>\n" +
                    "        </div>\n" +
                    "        <!-- TRANG GIỎ HÀNG -->\n" +
                    "        <div id='cartSection' style='display:none;'>\n" +
                    "            <h2>Giỏ Hàng Của Bạn</h2>\n" +
                    "            <div id='emptyCartMessage' style='display:none; padding:30px; text-align:center;'>\n" +
                    "                <p style='color:#777; font-size:18px;'>Giỏ hàng của bạn còn trống</p>\n" +
                    "                <button class='btn-add-cart' onclick='showProducts()'>Mua Ngay</button>\n" +
                    "            </div>\n" +
                    "            <table id='cartTable'>\n" +
                    "                <thead>\n" +
                    "                    <tr><th>Sản Phẩm</th><th>Phân Loại</th><th>Đơn Giá</th><th>Số Lượng</th><th>Thành Tiền</th><th>Thao Tác</th></tr>\n" +
                    "                </thead>\n" +
                    "                <tbody id='cartBody'></tbody>\n" +
                    "            </table>\n" +
                    "            <div style='margin-top:20px; text-align:right;'>\n" +
                    "                <h3>Tổng Thanh Toán: <span id='totalAmount' style='color:#ee4d2d;'>0₫</span></h3>\n" +
                    "            </div>\n" +
                    "        </div>\n" +
                    "    </div>\n" +
                    "    <div id='toast' class='toast'>✓ Đã thêm vào Giỏ hàng thành công!</div>\n" +
                    "    <script>\n" +
                    "        var cartItems = [];\n" +
                    "        var selectedColor = 'Trắng';\n" +
                    "        var selectedSize = '40';\n" +
                    "        function selectColor(btn, color) {\n" +
                    "            document.querySelectorAll('#product2 .opt-btn[id^=\"color\"]').forEach(b => b.classList.remove('active'));\n" +
                    "            btn.classList.add('active');\n" +
                    "            selectedColor = color;\n" +
                    "        }\n" +
                    "        function selectSize(btn, size) {\n" +
                    "            document.querySelectorAll('#product2 .opt-btn[id^=\"size\"]').forEach(b => b.classList.remove('active'));\n" +
                    "            btn.classList.add('active');\n" +
                    "            selectedSize = size;\n" +
                    "        }\n" +
                    "        function showToast(msg) {\n" +
                    "            var t = document.getElementById('toast');\n" +
                    "            t.innerText = msg; t.style.display = 'block';\n" +
                    "            setTimeout(function() { t.style.display = 'none'; }, 2000);\n" +
                    "        }\n" +
                    "        function addSingleItem() {\n" +
                    "            cartItems.push({ id: 1, name: 'Áo Thun Cotton Basic', variant: 'Tiêu chuẩn', price: 150000, qty: 1 });\n" +
                    "            updateCartUI();\n" +
                    "            showToast('✓ Đã thêm Áo Thun Cotton Basic vào giỏ hàng!');\n" +
                    "        }\n" +
                    "        function addVariationItem() {\n" +
                    "            var qty = parseInt(document.getElementById('p2Quantity').value) || 1;\n" +
                    "            cartItems.push({ id: 2, name: 'Giày Thể Thao Sneaker', variant: selectedColor + ', Size ' + selectedSize, price: 350000, qty: qty });\n" +
                    "            updateCartUI();\n" +
                    "            showToast('✓ Đã thêm Giày (' + selectedColor + ', ' + selectedSize + ') x ' + qty + ' vào giỏ hàng!');\n" +
                    "        }\n" +
                    "        function updateCartUI() {\n" +
                    "            var totalCount = cartItems.reduce((acc, item) => acc + item.qty, 0);\n" +
                    "            document.getElementById('cartCount').innerText = totalCount;\n" +
                    "            renderCartTable();\n" +
                    "        }\n" +
                    "        function renderCartTable() {\n" +
                    "            var tbody = document.getElementById('cartBody');\n" +
                    "            tbody.innerHTML = '';\n" +
                    "            var total = 0;\n" +
                    "            if (cartItems.length === 0) {\n" +
                    "                document.getElementById('emptyCartMessage').style.display = 'block';\n" +
                    "                document.getElementById('cartTable').style.display = 'none';\n" +
                    "            } else {\n" +
                    "                document.getElementById('emptyCartMessage').style.display = 'none';\n" +
                    "                document.getElementById('cartTable').style.display = 'table';\n" +
                    "                cartItems.forEach(function(item, idx) {\n" +
                    "                    var subtotal = item.price * item.qty;\n" +
                    "                    total += subtotal;\n" +
                    "                    var tr = document.createElement('tr');\n" +
                    "                    tr.id = 'cartRow_' + idx;\n" +
                    "                    tr.innerHTML = '<td><b>' + item.name + '</b></td>' +\n" +
                    "                                   '<td>' + item.variant + '</td>' +\n" +
                    "                                   '<td>' + item.price.toLocaleString('vi-VN') + '₫</td>' +\n" +
                    "                                   '<td><input class=\"qty-input\" id=\"qtyInput_' + idx + '\" type=\"number\" value=\"' + item.qty + '\" min=\"1\" onchange=\"changeQty(' + idx + ', this.value)\"></td>' +\n" +
                    "                                   '<td id=\"subtotal_' + idx + '\">' + subtotal.toLocaleString('vi-VN') + '₫</td>' +\n" +
                    "                                   '<td><button class=\"btn-delete\" id=\"deleteBtn_' + idx + '\" onclick=\"removeItem(' + idx + ')\">Xóa</button></td>';\n" +
                    "                    tbody.appendChild(tr);\n" +
                    "                });\n" +
                    "            }\n" +
                    "            document.getElementById('totalAmount').innerText = total.toLocaleString('vi-VN') + '₫';\n" +
                    "        }\n" +
                    "        function changeQty(idx, newQty) {\n" +
                    "            cartItems[idx].qty = parseInt(newQty) || 1;\n" +
                    "            updateCartUI();\n" +
                    "        }\n" +
                    "        function removeItem(idx) {\n" +
                    "            cartItems.splice(idx, 1);\n" +
                    "            updateCartUI();\n" +
                    "            showToast('Đã xóa sản phẩm khỏi giỏ hàng.');\n" +
                    "        }\n" +
                    "        function showCart() {\n" +
                    "            document.getElementById('productsSection').style.display = 'none';\n" +
                    "            document.getElementById('cartSection').style.display = 'block';\n" +
                    "            renderCartTable();\n" +
                    "        }\n" +
                    "        function showProducts() {\n" +
                    "            document.getElementById('cartSection').style.display = 'none';\n" +
                    "            document.getElementById('productsSection').style.display = 'block';\n" +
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
