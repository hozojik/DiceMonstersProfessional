package servlet;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/SetMixMonsterServlet")
public class SetMixMonsterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

protected void doPost(
		HttpServletRequest request,
		HttpServletResponse response)
		throws ServletException, IOException {

	HttpSession session = request.getSession();

	int monsterBoxId = Integer.parseInt(
			request.getParameter(
					"monsterBoxId"));

	int slot = Integer.parseInt(
			request.getParameter(
					"slot"));

	Integer mixMonster1 =
			(Integer) session.getAttribute(
					"mixMonster1");

	Integer mixMonster2 =
			(Integer) session.getAttribute(
					"mixMonster2");

	if (slot == -1) {

		session.removeAttribute(
				"mixMonster1");

	} else if (slot == -2) {

		session.removeAttribute(
				"mixMonster2");

	} else if (slot == 1) {

		if (mixMonster2 != null
				&& mixMonster2 == monsterBoxId) {

			session.setAttribute(
					"errorMessage",
					"同じモンスターは選択できません");

		} else {

			session.setAttribute(
					"mixMonster1",
					monsterBoxId);
		}

	} else if (slot == 2) {

		if (mixMonster1 != null
				&& mixMonster1 == monsterBoxId) {

			session.setAttribute(
					"errorMessage",
					"同じモンスターは選択できません");

		} else {

			session.setAttribute(
					"mixMonster2",
					monsterBoxId);
		}
	}

	String monsterName =
			request.getParameter(
					"monsterName");

	String sort =
			request.getParameter(
					"sort");

	String element =
			request.getParameter(
					"element");

	String rank =
			request.getParameter(
					"rank");

	String gender =
			request.getParameter(
					"gender");

	StringBuilder url =
			new StringBuilder(
					request.getContextPath()
							+ "/MixMonsterServlet");

	url.append("?");

	if (monsterName != null
			&& !monsterName.isEmpty()) {

		url.append(
				"monsterName=")
				.append(
						URLEncoder.encode(
								monsterName,
								StandardCharsets.UTF_8))
				.append("&");
	}

	if (sort != null
			&& !sort.isEmpty()) {

		url.append(
				"sort=")
				.append(sort)
				.append("&");
	}

	if (element != null
			&& !element.isEmpty()) {

		url.append(
				"element=")
				.append(element)
				.append("&");
	}

	if (rank != null
			&& !rank.isEmpty()) {

		url.append(
				"rank=")
				.append(rank)
				.append("&");
	}

	if (gender != null
			&& !gender.isEmpty()) {

		url.append(
				"gender=")
				.append(gender);
	}

	response.sendRedirect(
			url.toString());
}

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doPost(
				request,
				response);
	}

}
