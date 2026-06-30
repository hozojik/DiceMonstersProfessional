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

import dao.Monster_actDAO;
import model.Act;
import model.battle.BattleService;
import model.battle.BattleSession;

@WebServlet("/BattleServlet")
public class BattleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 HttpSession session = request.getSession();

		    BattleSession battleSession =
		            (BattleSession) session.getAttribute("battleSession");

		    if (battleSession == null) {
		        response.sendRedirect("BattleTopServlet");
		        return;
		    }
		    
		    if (battleSession.isFinished()) {
		        response.sendRedirect("BattleResultServlet");
		        return;
		    }
		    
		    
		    if (battleSession.getPlayerMonster() == null
		            || battleSession.getEnemyMonster() == null) {

		        RequestDispatcher dispatcher =
		                request.getRequestDispatcher("/WEB-INF/battle.jsp");

		        dispatcher.forward(request, response);
		        return;
		    }
		    
		    

		    Monster_actDAO actDao = new Monster_actDAO();

		    List<Act> playerActs =
		            actDao.findActsByMonsterBoxId(
		                    battleSession.getPlayerMonster()
		                            .getMonster()
		                            .getMonsterBoxId());

		    List<Act> enemyActs =
		            actDao.findActsByMonsterBoxId(
		                    battleSession.getEnemyMonster()
		                            .getMonster()
		                            .getMonsterBoxId());

		    request.setAttribute("playerActs", playerActs);
		    request.setAttribute("enemyActs", enemyActs);
		    
		   

		    RequestDispatcher dispatcher =
		            request.getRequestDispatcher("/WEB-INF/battle.jsp");

		    String attackAnimation =
		    		(String) session.getAttribute("attackAnimation");

		    request.setAttribute(
		    		"attackAnimation",
		    		attackAnimation);

		    session.removeAttribute("attackAnimation");

		    dispatcher.forward(request, response);
		
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();

		BattleSession battleSession =
				(BattleSession) session.getAttribute("battleSession");

		if (battleSession == null) {
			response.sendRedirect("BattleTopServlet");
			return;
		}
		
		if (battleSession.isFinished()) {
		    response.sendRedirect("BattleResultServlet");
		    return;
		}
		

		String action = request.getParameter("action");

		BattleService battleService = new BattleService();

		if ("surrender".equals(action)) {

			battleService.surrender(battleSession);

			session.setAttribute("battleSession", battleSession);

			response.sendRedirect("BattleResultServlet");
			return;

		} else if ("firstDice".equals(action)) {

			battleService.rollFirstDice(battleSession);

		} else if ("skill".equals(action)) {

			battleService.usePlayerSkill(battleSession);

			battleSession.showNextLog();

		} else if ("nextTurn".equals(action)) {

			if (battleSession.hasPendingLog()) {

				battleSession.showNextLog();

			} else {

				battleService.nextTurn(battleSession);

				battleSession.showNextLog();
			}
		}

		session.setAttribute("battleSession", battleSession);

		session.setAttribute(
				"attackAnimation",
				battleSession.getAttackAnimation());

		battleSession.setAttackAnimation(null);

		response.sendRedirect("BattleServlet");
	}

}
