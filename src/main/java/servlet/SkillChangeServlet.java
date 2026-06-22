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

		HttpSession session = request.getSession();

		Player player = (Player) session.getAttribute("loginPlayer");

		if (player == null) {
			response.sendRedirect("LoginServlet");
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
				"message");

		request.setAttribute(
				"message",
				message);

		session.removeAttribute(
				"message");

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
				request.getSession();

		Player player =
				(Player) session.getAttribute("loginPlayer");

		if (player == null) {
			response.sendRedirect("LoginServlet");
			return;
		}

		int skillId =
				Integer.parseInt(
						request.getParameter("skillId"));

		PlayerDAO playerDAO =
				new PlayerDAO();

		playerDAO.updateSkill(
				player.getPlayerId(),
				skillId);

		player.setSkillId(skillId);

		session.setAttribute(
				"loginPlayer",
				player);

		session.setAttribute(
				"message",
				"プレイヤースキルを変更しました。");

		response.sendRedirect("SkillChangeServlet");
	}
}