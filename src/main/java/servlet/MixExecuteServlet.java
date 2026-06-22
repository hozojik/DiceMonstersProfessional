package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterBookDAO;
import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.Player;

@WebServlet("/MixExecuteServlet")
public class MixExecuteServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(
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

		int monsterBoxId1 = Integer.parseInt(
				request.getParameter(
						"monsterBoxId1"));

		int monsterBoxId2 = Integer.parseInt(
				request.getParameter(
						"monsterBoxId2"));

		int resultMonsterId = Integer.parseInt(
				request.getParameter(
						"resultMonsterId"));

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		Monster_actDAO actDao = new Monster_actDAO();

		MonsterBookDAO bookDao = new MonsterBookDAO();

		monsterDao.addMonster(
				loginPlayer.getPlayerId(),
				resultMonsterId);

		bookDao.registerMonster(
				loginPlayer.getPlayerId(),
				resultMonsterId);

		actDao.deleteByMonsterBoxId(
				monsterBoxId1);

		actDao.deleteByMonsterBoxId(
				monsterBoxId2);

		monsterDao.deleteMonster(
				monsterBoxId1);

		monsterDao.deleteMonster(
				monsterBoxId2);

		int newMonsterBoxId = monsterDao.getLatestMonsterBoxId(
				loginPlayer.getPlayerId(),
				resultMonsterId);

		response.sendRedirect(
				request.getContextPath()
						+ "/MonsterDetailServlet?monsterBoxId="
						+ newMonsterBoxId
						+ "&source=mix");
	}

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doPost(
				request,
				response);
	}

}
