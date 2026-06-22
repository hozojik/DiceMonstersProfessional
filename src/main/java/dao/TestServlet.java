package dao;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TestServlet")
public class TestServlet extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
    	
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        TestDAO dao = new TestDAO();

        if (dao.testConnection()) {

            response.getWriter().println(
                    "DB接続成功");
        } else {

            response.getWriter().println(
                    "DB接続失敗");
        }
    }
}