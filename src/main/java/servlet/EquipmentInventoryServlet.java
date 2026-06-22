package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.EquipmentBoxDAO;
import model.EquipmentMaster;
import model.Player;

@WebServlet("/EquipmentInventoryServlet")
public class EquipmentInventoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Player player =
                (Player) session.getAttribute(
                        "loginPlayer");

        if (player == null) {
            response.sendRedirect(
                    "LoginServlet");
            return;
        }

        String message =
                (String) session.getAttribute(
                        "message");

        if (message != null) {

            request.setAttribute(
                    "message",
                    message);

            session.removeAttribute(
                    "message");
        }

        try {

            boolean sellMode =
                    "true".equals(
                            request.getParameter(
                                    "sellMode"));

            request.setAttribute(
                    "sellMode",
                    sellMode);

            int page = 1;

            String pageStr =
                    request.getParameter(
                            "page");

            if (pageStr != null) {

                page =
                        Integer.parseInt(
                                pageStr);
            }

            int limit = 20;

            int offset =
                    (page - 1) * limit;

            EquipmentBoxDAO dao =
                    new EquipmentBoxDAO();

            String sort =
                    request.getParameter(
                            "sort");

            List<EquipmentMaster>
            equipmentList;

            if ("atk".equals(sort)) {

                equipmentList =
                        dao.findByPlayerIdOrderByAtk(
                                player.getPlayerId(),
                                offset,
                                limit);

            } else if ("hp".equals(sort)) {

                equipmentList =
                        dao.findByPlayerIdOrderByHp(
                                player.getPlayerId(),
                                offset,
                                limit);

            } else {

                equipmentList =
                        dao.findByPlayerId(
                                player.getPlayerId(),
                                offset,
                                limit);
            }

            int totalCount =
                    dao.getCount(
                            player.getPlayerId());

            int totalPage =
                    (int)Math.ceil(
                            (double)totalCount
                            / limit);

            request.setAttribute(
                    "currentPage",
                    page);

            request.setAttribute(
                    "totalPage",
                    totalPage);

            request.setAttribute(
                    "equipmentDao",
                    dao);

            request.setAttribute(
                    "equipmentList",
                    equipmentList);

            RequestDispatcher
            dispatcher =
                    request.getRequestDispatcher(
                            "/equipment/equipmentList.jsp");

            dispatcher.forward(
                    request,
                    response);

        } catch (
                NumberFormatException e) {

            session.setAttribute(
                    "error",
                    "ページ指定が不正です");

            response.sendRedirect(
                    "MonsterListServlet");

        } catch (Exception e) {

            e.printStackTrace();

            session.setAttribute(
                    "error",
                    "装備一覧の読み込みに失敗しました");

            response.sendRedirect(
                    "MonsterListServlet");
        }
    }
}