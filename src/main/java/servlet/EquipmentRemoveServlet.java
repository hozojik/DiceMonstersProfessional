package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterboxDAO;
import model.Player;

@WebServlet("/EquipmentRemoveServlet")
public class EquipmentRemoveServlet
        extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Player loginPlayer =
                (Player) session.getAttribute(
                        "loginPlayer");

        if (loginPlayer == null) {

            response.sendRedirect(
                    "LoginServlet");

            return;
        }

        int monsterBoxId =
                Integer.parseInt(
                        request.getParameter(
                                "monsterBoxId"));

        MonsterboxDAO dao =
                new MonsterboxDAO();

        dao.removeEquipment(
                monsterBoxId,
                loginPlayer.getPlayerId());

        response.sendRedirect(
                "MonsterDetailServlet?monsterBoxId="
                + monsterBoxId);
    }
}