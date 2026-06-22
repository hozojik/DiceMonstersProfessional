package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterboxDAO;
import model.KozinMonster;
import model.Player;

@WebServlet("/EquipServlet")
public class EquipServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Player player = (Player) session.getAttribute("loginPlayer");

        if (player == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

        int monsterBoxId = 0;
        try {
            String mbIdStr = request.getParameter("monsterBoxId");
            String eqIdStr = request.getParameter("equipmentboxID");

            if (mbIdStr == null || eqIdStr == null || mbIdStr.isEmpty() || eqIdStr.isEmpty()) {
                throw new IllegalArgumentException("パラメータが不足しています");
            }

            monsterBoxId = Integer.parseInt(mbIdStr);
            int equipmentBoxId = Integer.parseInt(eqIdStr);

            MonsterboxDAO dao = new MonsterboxDAO();
            KozinMonster monster = dao.findBattleMonster(monsterBoxId);

            // 所有権チェック
            if (monster == null || monster.getPlayerId() != player.getPlayerId()) {
                session.setAttribute("error", "不正な操作です");
                response.sendRedirect("MonsterListServlet");
                return;
            }

            // 装備実行
            if (!dao.equipEquipment(monsterBoxId, equipmentBoxId)) {
                session.setAttribute("error", "装備の装着に失敗しました");
            }

            response.sendRedirect("MonsterDetailServlet?monsterBoxId=" + monsterBoxId);

        } catch (NumberFormatException e) {
            session.setAttribute("error", "不正な値が送信されました");
            response.sendRedirect("MonsterListServlet");
        } catch (IllegalArgumentException e) {
            session.setAttribute("error", e.getMessage());
            response.sendRedirect("MonsterDetailServlet?monsterBoxId=" + monsterBoxId);
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "システムエラーが発生しました");
            response.sendRedirect("MonsterDetailServlet?monsterBoxId=" + monsterBoxId);
        }
    }
}