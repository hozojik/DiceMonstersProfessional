package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterTradeDAO;
import model.MonsterTrade;
import model.Player;

@WebServlet("/TradeDeleteServlet")
public class TradeDeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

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

        // ログインチェック
        if (loginPlayer == null) {

            response.sendRedirect(
                    "LoginServlet");

            return;
        }

        try {

            int monsterTradeId =
                    Integer.parseInt(
                            request.getParameter(
                                    "monsterTradeId"));

            MonsterTradeDAO mtd =
                    new MonsterTradeDAO();

            // 出品存在確認
            MonsterTrade trade =
                    mtd.findByMonsterTradeId(
                            monsterTradeId);

            if (trade == null) {

                session.setAttribute(
                        "message",
                        "出品情報が存在しません");

                response.sendRedirect(
                        "MyTradeServlet");

                return;
            }

            // 所有者確認
            if (trade.getCreatePlayerId()
                    != loginPlayer.getPlayerId()) {

                session.setAttribute(
                        "message",
                        "不正な操作です");

                response.sendRedirect(
                        "MyTradeServlet");

                return;
            }

            // 削除
            mtd.deleteTrade(
                    monsterTradeId);

            session.setAttribute(
                    "message",
                    "出品を取り下げました");

        } catch (NumberFormatException e) {

            session.setAttribute(
                    "message",
                    "不正な操作が行われました");

        } catch (Exception e) {

            e.printStackTrace();

            session.setAttribute(
                    "message",
                    "システムエラーが発生しました");
        }

        response.sendRedirect(
                "MyTradeServlet");
    }
}