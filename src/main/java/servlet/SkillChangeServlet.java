package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.PlayerDAO;
import dao.SkillDAO;
import model.Player;

@WebServlet("/SkillChangeServlet")
public class SkillChangeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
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
		
		
		Player player = (Player) session.getAttribute("loginPlayer");

		if (player == null) {
			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");
			return;
		}

		SkillDAO skillDAO = new SkillDAO();

		request.setAttribute(
				"skillList",
				skillDAO.findAll());

		request.setAttribute(
				"currentSkill",
				skillDAO.findById(
						player.getSkillId()));

		String message = (String) session.getAttribute(
				"message2");

		request.setAttribute(
				"message2",
				message);

		session.removeAttribute(
				"message2");

		request.getRequestDispatcher(
				"/WEB-INF/skillChange.jsp")
				.forward(
						request,
						response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session =
				request.getSession(false);

		if (session == null) {
			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");
			return;
		}

		Player player =
				(Player) session.getAttribute("loginPlayer");

		if (player == null) {
			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");
			return;
		}

		String skillIdStr =
				request.getParameter("skillId");

		if (skillIdStr == null || skillIdStr.isBlank()) {

			session.setAttribute(
					"message2",
					"スキルが選択されていません。");

			response.sendRedirect(
					request.getContextPath()
							+ "/SkillChangeServlet");
			return;
		}

		int skillId;

		try {

			skillId =
					Integer.parseInt(skillIdStr);

		} catch (NumberFormatException e) {

			session.setAttribute(
					"message2",
					"スキル情報が不正です。");

			response.sendRedirect(
					request.getContextPath()
							+ "/SkillChangeServlet");
			return;
		}

		PlayerDAO playerDAO =
				new PlayerDAO();

		SkillDAO skillDAO =
				new SkillDAO();

		if (skillDAO.findById(skillId) == null) {

			session.setAttribute(
					"message2",
					"存在しないスキルです。");

			response.sendRedirect(
					request.getContextPath()
							+ "/SkillChangeServlet");

			return;
		}

		playerDAO.updateSkill(
				player.getPlayerId(),
				skillId);

		player.setSkillId(skillId);

		session.setAttribute(
				"loginPlayer",
				player);

		session.setAttribute(
				"message2",
				"プレイヤースキルを変更しました。");

		response.sendRedirect(
				request.getContextPath()
						+ "/SkillChangeServlet");
	}
}