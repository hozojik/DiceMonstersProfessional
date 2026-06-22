package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.Act;
import model.KozinMonster;

@WebServlet("/MonsterDiceServlet")
public class MonsterDiceServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {
		
		

		String monsterBoxIdStr = request.getParameter(
				"monsterBoxId");

		if (monsterBoxIdStr == null
				|| monsterBoxIdStr.isEmpty()) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");

			return;
		}

		int monsterBoxId = Integer.parseInt(
				monsterBoxIdStr);

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		KozinMonster monster = monsterDao.findBattleMonster(
				monsterBoxId);

		if (monster == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");

			return;
		}

		Monster_actDAO actDao = new Monster_actDAO();

		List<Act> actList = actDao.findActsForDiceView(
				monsterBoxId);

		request.setAttribute(
				"monster",
				monster);

		request.setAttribute(
				"actList",
				actList);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/monsterDice.jsp");

		dispatcher.forward(
				request,
				response);
	}
	
}