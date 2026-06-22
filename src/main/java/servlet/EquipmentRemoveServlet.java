package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.MonsterboxDAO;

@WebServlet("/EquipmentRemoveServlet")
public class EquipmentRemoveServlet
        extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int monsterBoxId =
                Integer.parseInt(
                        request.getParameter(
                                "monsterBoxId"));

        MonsterboxDAO dao =
                new MonsterboxDAO();

        dao.removeEquipment(
                monsterBoxId);

        response.sendRedirect(
                "MonsterDetailServlet?monsterBoxId="
                + monsterBoxId);
    }
}