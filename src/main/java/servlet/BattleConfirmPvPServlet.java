package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Player;
import model.battle.BattleService;
import model.battle.BattleSession;

@WebServlet("/BattleConfirmPvPServlet")
public class BattleConfirmPvPServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(
	        HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    request.setCharacterEncoding("UTF-8");

	    HttpSession session =
	            request.getSession(false);

	    if (session == null) {
	        response.sendRedirect("login.jsp");
	        return;
	    }

	    Player loginPlayer =
	            (Player) session.getAttribute("loginPlayer");

	    if (loginPlayer == null) {
	        response.sendRedirect("login.jsp");
	        return;
	    }

	    int playerId =
	            loginPlayer.getPlayerId();

	    Integer enemyPlayerId =
	            (Integer) session.getAttribute("enemyPlayerId");

	    if (enemyPlayerId == null) {
	        session.setAttribute(
	                "errorMessage",
	                "対戦相手が選択されていません。");

	        response.sendRedirect("BattlePlayerServlet");
	        return;
	    }

	    String myMonsterBoxIdStr =
	            request.getParameter("myMonsterBoxId");

	    String enemyMonsterBoxIdStr =
	            request.getParameter("enemyMonsterBoxId");

	    if (myMonsterBoxIdStr == null
	            || myMonsterBoxIdStr.isBlank()
	            || enemyMonsterBoxIdStr == null
	            || enemyMonsterBoxIdStr.isBlank()) {

	        session.setAttribute(
	                "errorMessage",
	                "対戦に必要な情報が足りません。");

	        response.sendRedirect("BattlePlayerServlet");
	        return;
	    }

	    int myMonsterBoxId;
	    int enemyMonsterBoxId;

	    try {
	        myMonsterBoxId =
	                Integer.parseInt(myMonsterBoxIdStr);

	        enemyMonsterBoxId =
	                Integer.parseInt(enemyMonsterBoxIdStr);

	    } catch (NumberFormatException e) {

	        session.setAttribute(
	                "errorMessage",
	                "対戦情報が不正です。");

	        response.sendRedirect("BattlePlayerServlet");
	        return;
	    }

	    BattleService battleService =
	            new BattleService();

	    BattleSession battleSession =
	            battleService.startBattlePvP(
	                    myMonsterBoxId,
	                    enemyMonsterBoxId,
	                    playerId,
	                    enemyPlayerId);

	    if (battleSession == null
	            || battleSession.isFinished()
	            || battleSession.getPlayerMonster() == null
	            || battleSession.getEnemyMonster() == null) {

	        String message =
	                "対人戦を開始できませんでした。";

	        if (battleSession != null
	                && battleSession.getBattleLog() != null
	                && !battleSession.getBattleLog().isEmpty()) {

	            message =
	                    battleSession.getBattleLog().get(0);
	        }

	        session.setAttribute(
	                "errorMessage",
	                message);

	        session.removeAttribute(
	                "battleSession");
	        
	        session.removeAttribute("battleResultProcessed");

	        response.sendRedirect(
	                "BattlePlayerServlet");

	        return;
	    }

	    session.setAttribute(
	            "battleSession",
	            battleSession);
	    
	    session.removeAttribute("battleResultProcessed");

	    response.sendRedirect(
	            "BattleConfirmServlet");
	}
}