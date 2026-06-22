package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.ItemMarketDAO;
import model.Item;
import model.ItemMarket;
import model.Player;

@WebServlet("/MarketDeleteServlet")
public class MarketDeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Player loginPlayer = (Player) session.getAttribute("loginPlayer");

        if (loginPlayer == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        try {

            String itemTradeIdStr =
                    request.getParameter("itemTradeId");

            if (itemTradeIdStr == null ||
                itemTradeIdStr.isEmpty()) {

                session.setAttribute(
                        "error",
                        "不正なリクエストです");

                response.sendRedirect(
                        "MyMarketServlet");

                return;
            }

            int itemTradeId =
                    Integer.parseInt(
                            itemTradeIdStr);

            ItemMarketDAO imd =
                    new ItemMarketDAO();

            ItemMarket market =
                    imd.findById(
                            itemTradeId);

            // マーケット存在チェック
            if (market == null) {

                session.setAttribute(
                        "error",
                        "この出品は既に終了しています");

                response.sendRedirect(
                        "MyMarketServlet");

                return;
            }

            // 自己出品チェック
            if (market.getSellerPlayerId() !=
                loginPlayer.getPlayerId()) {

                session.setAttribute(
                        "error",
                        "他人の出品を取り消すことはできません");

                response.sendRedirect(
                        "MyMarketServlet");

                return;
            }

            ItemBoxDAO ibd =
                    new ItemBoxDAO();

            Item item =
                    ibd.findItemForTrade(
                            market.getItemBoxId());

            // アイテム存在チェック
            if (item == null) {

                session.setAttribute(
                        "error",
                        "アイテム情報が存在しません");

                response.sendRedirect(
                        "MyMarketServlet");

                return;
            }

            // アイテム返却
            boolean addItemResult =
                    ibd.addItem(
                            market.getSellerPlayerId(),
                            item.getItemId(),
                            market.getItemAmount());

            if (!addItemResult) {

                session.setAttribute(
                        "error",
                        "アイテム返却に失敗しました");

                response.sendRedirect(
                        "MyMarketServlet");

                return;
            }

            // 出品削除
            boolean deleteResult =
                    imd.deleteMarket(
                            itemTradeId);

            if (!deleteResult) {

                session.setAttribute(
                        "error",
                        "出品削除に失敗しました");

                response.sendRedirect(
                        "MyMarketServlet");

                return;
            }

            session.setAttribute(
                    "message",
                    "出品を取り消しました");

        } catch (NumberFormatException e) {

            session.setAttribute(
                    "error",
                    "入力値が不正です");

        } catch (Exception e) {

            e.printStackTrace();

            session.setAttribute(
                    "error",
                    "システムエラーが発生しました");
        }

        response.sendRedirect(
                "MyMarketServlet");
    }
}