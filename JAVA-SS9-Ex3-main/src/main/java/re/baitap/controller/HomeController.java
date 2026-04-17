package re.baitap.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Cần dùng Cookie thay vì Session vì Cookie được lưu trên trình duyệt,
// vẫn tồn tại sau khi tắt browser / máy và phù hợp yêu cầu “nhớ 30 ngày”.
// Session phụ thuộc phiên làm việc, thường mất khi đóng trình duyệt nên không đáp ứng được.
// Lưu cấu hình trên Cookie dễ bị XSS khai thác qua document.cookie,
// vì vậy phải bật cờ HttpOnly để chặn JavaScript truy cập.
// Kết hợp thêm Secure để cookie chỉ truyền qua HTTPS, tăng mức độ an toàn.


@Controller
public class HomeController {
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(60 * 60 * 24 * 30);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/";
    }
    @GetMapping("/")
    public String home(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model
    ) {

        model.addAttribute("theme", theme);

        return "home";
    }

}