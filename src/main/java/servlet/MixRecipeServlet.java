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

	private static final String SESSION_LOGIN_PLAYER = "loginPlayer";

	private static final String ATTRIBUTE_RECIPE_LIST = "recipeList";
	private static final String ATTRIBUTE_CURRENT_PAGE = "currentPage";
	private static final String ATTRIBUTE_HAS_NEXT_PAGE = "hasNextPage";
	private static final String ATTRIBUTE_TOTAL_COUNT = "totalCount";
	private static final String ATTRIBUTE_MAX_PAGE = "maxPage";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";
	private static final String MIX_RECIPE_PAGE_PATH = "/WEB-INF/mixRecipe.jsp";

	private static final int RECIPES_PER_PAGE = 12;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(request, response);
			return;
		}

		MonsterSearchCondition searchCondition = new MonsterSearchCondition(request);

		int currentPage = PaginationUtil.getPage(request);

		MixRecipeDAO mixRecipeDAO = new MixRecipeDAO();

		List<MixRecipe> recipeList = findRecipeList(
				mixRecipeDAO,
				loginPlayer.getPlayerId(),
				searchCondition,
				currentPage);

		int totalCount = getRecipeCount(
				mixRecipeDAO,
				searchCondition);

		PageInfo pageInfo = new PageInfo(
				currentPage,
				RECIPES_PER_PAGE,
				totalCount);

		setRecipePageAttributes(
				request,
				recipeList,
				pageInfo);

		forwardToMixRecipePage(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

	private Player getLoginPlayer(HttpSession session) {

		if (session == null) {
			return null;
		}

		return (Player) session.getAttribute(SESSION_LOGIN_PLAYER);
	}

	private List<MixRecipe> findRecipeList(
			MixRecipeDAO mixRecipeDAO,
			int playerId,
			MonsterSearchCondition searchCondition,
			int currentPage) {

		return mixRecipeDAO.findRecipeListPaging(
				playerId,
				searchCondition.getMonsterName(),
				searchCondition.getSort(),
				searchCondition.getElement(),
				searchCondition.getRank(),
				currentPage,
				RECIPES_PER_PAGE);
	}

	private int getRecipeCount(
			MixRecipeDAO mixRecipeDAO,
			MonsterSearchCondition searchCondition) {

		return mixRecipeDAO.getRecipeCount(
				searchCondition.getMonsterName(),
				searchCondition.getElement(),
				searchCondition.getRank());
	}

	private void setRecipePageAttributes(
			HttpServletRequest request,
			List<MixRecipe> recipeList,
			PageInfo pageInfo) {

		request.setAttribute(
				ATTRIBUTE_RECIPE_LIST,
				recipeList);

		request.setAttribute(
				ATTRIBUTE_CURRENT_PAGE,
				pageInfo.getPage());

		request.setAttribute(
				ATTRIBUTE_HAS_NEXT_PAGE,
				pageInfo.isHasNextPage());

		request.setAttribute(
				ATTRIBUTE_TOTAL_COUNT,
				pageInfo.getTotalCount());

		request.setAttribute(
				ATTRIBUTE_MAX_PAGE,
				pageInfo.getMaxPage());
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ LOGIN_SERVLET_PATH);
	}

	private void forwardToMixRecipePage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				MIX_RECIPE_PAGE_PATH);

		dispatcher.forward(request, response);
	}
}