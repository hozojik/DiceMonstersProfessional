package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MixMonsterDAO;
import dao.MonsterboxDAO;
import model.KozinMonster;
import model.Player;

@WebServlet("/MixConfirmServlet")
public class MixConfirmServlet extends HttpServlet {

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
						"monster1"));

		int monsterBoxId2 = Integer.parseInt(
				request.getParameter(
						"monster2"));

		MonsterboxDAO dao = new MonsterboxDAO();

		if (monsterBoxId1 == monsterBoxId2) {

			session.setAttribute(
					"errorMessage",
					"同じモンスターは選択できません");

			response.sendRedirect(
					request.getContextPath()
							+ "/MixMonsterServlet");

			return;
		}

		KozinMonster monster1 = dao.findTrainingMonster(
				monsterBoxId1,
				loginPlayer.getPlayerId());

		KozinMonster monster2 = dao.findTrainingMonster(
				monsterBoxId2,
				loginPlayer.getPlayerId());

		if (monster1 == null || monster2 == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MixMonsterServlet");

			return;
		}

		if (monster1.getLevel() < 10
				|| monster2.getLevel() < 10) {

			session.setAttribute(
					"errorMessage",
					"レベル10以上のモンスターが必要です");

			response.sendRedirect(
					request.getContextPath()
							+ "/MixMonsterServlet");

			return;
		}

		if (monster1.getRank() != monster2.getRank()) {

			session.setAttribute(
					"errorMessage",
					"同じランク同士でのみ配合できます");

			response.sendRedirect(
					request.getContextPath()
							+ "/MixMonsterServlet");

			return;
		}

		if (monster1.getGender() == monster2.getGender()) {

			session.setAttribute(
					"errorMessage",
					"異性同士でのみ配合できます");

			response.sendRedirect(
					request.getContextPath()
							+ "/MixMonsterServlet");

			return;
		}

		MixMonsterDAO mixDao = new MixMonsterDAO();

		int resultMonsterId = mixDao.findResultMonsterId(
				monster1.getMonsterId(),
				monster2.getMonsterId());

		if (resultMonsterId == -1) {

			session.setAttribute(
					"errorMessage",
					"この組み合わせでは配合できません");

			response.sendRedirect(
					request.getContextPath()
							+ "/MixMonsterServlet");

			return;
		}

		KozinMonster resultMonster = mixDao.findResultMonster(
				monster1.getMonsterId(),
				monster2.getMonsterId());

		request.setAttribute(
				"monster1",
				monster1);

		request.setAttribute(
				"monster2",
				monster2);

		request.setAttribute(
				"resultMonsterId",
				resultMonsterId);

		request.setAttribute(
				"resultMonster",
				resultMonster);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/mixConfirm.jsp");

		dispatcher.forward(
				request,
				response);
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
