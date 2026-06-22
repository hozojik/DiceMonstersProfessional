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
import dao.ItemBoxDAO;
import model.EquipmentMaster;
import model.ItemBox;
import model.Player;

@WebServlet("/InventoryServlet")
public class InventoryServlet extends HttpServlet {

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

        if(player == null) {
            response.sendRedirect(
                    "LoginServlet");
            return;
        }

        ItemBoxDAO dao =
                new ItemBoxDAO();

        List<ItemBox> itemList =
                dao.findByPlayerId(
                        player.getPlayerId());
        
        EquipmentBoxDAO equipmentDao =
                new EquipmentBoxDAO();

        List<EquipmentMaster> equipmentList =
                equipmentDao.findByPlayerId(
                        player.getPlayerId());

        boolean sellMode =
                "true".equals(
                        request.getParameter(
                                "sellMode"));

        request.setAttribute(
                "sellMode",
                sellMode);

        request.setAttribute(
                "loginPlayer",
                player);

        request.setAttribute(
                "itemList",
                itemList);
        
        request.setAttribute(
                "equipmentList",
                equipmentList);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        "/shop/inventory.jsp");

        dispatcher.forward(
                request,
                response);
    }
}
