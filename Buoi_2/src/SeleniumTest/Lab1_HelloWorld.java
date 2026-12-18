package SeleniumTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 2 - LAB 1
 * Yêu cầu đề bài:
 * - Tạo project đơn giản check môi trường làm việc
 * - In ra console dòng chữ: Hello World !
 * ==============================================================================
 */
public class Lab1_HelloWorld {

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("Hello World !");
        System.out.println("==========================================================");
        System.out.println("Kiểm tra thông tin môi trường thực thi:");
        System.out.println("+ Java Version  : " + System.getProperty("java.version"));
        System.out.println("+ Java Vendor   : " + System.getProperty("java.vendor"));
        System.out.println("+ Hệ điều hành  : " + System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ")");
        System.out.println("+ User Name     : " + System.getProperty("user.name"));
        System.out.println("=> Môi trường làm việc đã sẵn sàng cho Selenium WebDriver!");
    }
}
