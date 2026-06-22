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
import model.MonsterMaster;
import model.Player;

@WebServlet("/MonsterBookServlet")
public class MonsterBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");

			return;
		}

		Player loginPlayer = (Player) session.getAttribute(
				"loginPlayer");

		if (loginPlayer == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");

			return;
		}

		MonsterMasterDAO masterDao = new MonsterMasterDAO();

		MonsterBookDAO bookDao = new MonsterBookDAO();

		List<MonsterMaster> monsterList = masterDao.findAllForBook();

		List<Integer> discoveredIds = bookDao.findDiscoveredMonsterIds(
				loginPlayer.getPlayerId());

		int discoveredCount = bookDao.getDiscoveryCount(
				loginPlayer.getPlayerId());

		request.setAttribute(
				"monsterList",
				monsterList);

		request.setAttribute(
				"discoveredIds",
				discoveredIds);

		request.setAttribute(
				"discoveredCount",
				discoveredCount);

		request.setAttribute(
				"totalCount",
				monsterList.size());

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/monsterBook.jsp");

		dispatcher.forward(
				request,
				response);
	}

	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(
				request,
				response);
	}
}