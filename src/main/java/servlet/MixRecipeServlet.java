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

import dao.MixRecipeDAO;
import model.MixRecipe;
import model.MonsterSearchCondition;
import model.PageInfo;
import model.Player;
import util.PaginationUtil;

@WebServlet("/MixRecipeServlet")
public class MixRecipeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(
				false);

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

		MonsterSearchCondition condition = new MonsterSearchCondition(
				request);

		int page = PaginationUtil.getPage(
				request);

		int limit = 12;

		MixRecipeDAO dao = new MixRecipeDAO();

		List<MixRecipe> recipeList = dao.findRecipeListPaging(
				loginPlayer.getPlayerId(),
				condition.getMonsterName(),
				condition.getSort(),
				condition.getElement(),
				condition.getRank(),
				page,
				limit);

		int totalCount = dao.getRecipeCount(
				condition.getMonsterName(),
				condition.getElement(),
				condition.getRank());

		PageInfo pageInfo = new PageInfo(
				page,
				limit,
				totalCount);

		request.setAttribute(
				"recipeList",
				recipeList);

		request.setAttribute(
				"currentPage",
				pageInfo.getPage());

		request.setAttribute(
				"hasNextPage",
				pageInfo.isHasNextPage());

		request.setAttribute(
				"totalCount",
				pageInfo.getTotalCount());
		
		request.setAttribute(
				"maxPage",
				pageInfo.getMaxPage());

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/mixRecipe.jsp");

		dispatcher.forward(
				request,
				response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(
				request,
				response);
	}
}