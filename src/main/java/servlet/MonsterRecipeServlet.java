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

import dao.MonsterBookDAO;
import dao.MonsterMasterDAO;
import dao.MonsterRecipeDAO;
import model.MonsterMaster;
import model.MonsterRecipeMethod;
import model.Player;

@WebServlet("/MonsterRecipeServlet")
public class MonsterRecipeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendRedirect(request.getContextPath() + "/LoginServlet");
			return;
		}
		Player loginPlayer = (Player) session.getAttribute("loginPlayer");
		if (loginPlayer == null) {
			response.sendRedirect(request.getContextPath() + "/LoginServlet");
			return;
		}
		String monsterIdValue = request.getParameter("monsterId");
		if (monsterIdValue == null || monsterIdValue.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/MonsterBookServlet");
			return;
		}
		try {
			int monsterId = Integer.parseInt(monsterIdValue);
			MonsterMasterDAO masterDao = new MonsterMasterDAO();
			List<MonsterMaster> monsterList = masterDao.findAllForBook();
			MonsterMaster targetMonster = findTargetMonster(monsterList, monsterId);
			if (targetMonster == null) {
				response.sendRedirect(request.getContextPath() + "/MonsterBookServlet");
				return;
			}
			MonsterRecipeDAO recipeDao = new MonsterRecipeDAO();
			List<MonsterRecipeMethod> recipeList = recipeDao.findByResultMonsterId(monsterId);
			MonsterBookDAO bookDao = new MonsterBookDAO();
			List<Integer> discoveredIds = bookDao.findDiscoveredMonsterIds(loginPlayer.getPlayerId());
			request.setAttribute("targetMonster", targetMonster);
			request.setAttribute("recipeList", recipeList);
			request.setAttribute("discoveredIds", discoveredIds);
			request.setAttribute("targetDiscovered", discoveredIds.contains(monsterId));
			RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/monsterRecipe.jsp");
			dispatcher.forward(request, response);
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/MonsterBookServlet");
		}
	}

	private MonsterMaster findTargetMonster(List<MonsterMaster> monsterList, int monsterId) {
		for (MonsterMaster monster : monsterList) {
			if (monster.getMonsterId() == monsterId) {
				return monster;
			}
		}
		return null;
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}