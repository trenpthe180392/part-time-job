package controller.user;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "Logout", urlPatterns = {"/Logout"})
public class Logout extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Xóa session hiện tại (nếu có)
        HttpSession session = request.getSession(false); // false = không tạo mới nếu chưa có
        if (session != null) {
            session.invalidate();
        }

        // Quay về trang login.jsp
        response.sendRedirect("jsp/login.jsp");
    }
}
