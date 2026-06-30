package servlet;

import java.io.IOException;
import java.net.URLEncoder;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.MonsterboxDAO;
import model.KozinMonster;

@WebServlet("/EvolutionConfirmServlet")
public class EvolutionConfirmServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String SESSION_PLAYER_ID = "playerId";

	private static final String PARAMETER_MONSTER_BOX_ID = "monsterBoxId";
	private static final String PARAMETER_ERROR_MESSAGE = "errorMsg";

	private static final String ATTRIBUTE_MONSTER = "monster";
	private static final String ATTRIBUTE_NEXT_RANK = "nextRank";
	private static final String ATTRIBUTE_EVOLUTION_STONE_COUNT = "evolutionStoneCount";
	private static final String ATTRIBUTE_REQUIRED_ITEM_COUNT = "requiredItemCount";

	private static final String LOGIN_PAGE_PATH = "/login.jsp";
	private static final String MONSTER_LIST_SERVLET_PATH = "/MonsterListServlet";
	private static final String MONSTER_EVOLUTION_SERVLET_PATH = "/MonsterEvolutionServlet";
	private static final String EVOLUTION_CONFIRM_PAGE_PATH = "/WEB-INF/evolutionConfirm.jsp";

	private static final String ERROR_INSUFFICIENT_LEVEL = "レベルが不足しています";
	private static final String ERROR_INSUFFICIENT_EVOLUTION_STONE = "進化石が不足しています";
	private static final String CHARACTER_ENCODING_UTF_8 = "UTF-8";

	private static final int RANK_ONE = 1;
	private static final int RANK_TWO = 2;
	private static final int RANK_THREE = 3;
	private static final int MAX_EVOLUTION_RANK = 4;
	private static final int NEXT_RANK_INCREMENT = 1;

	private static final int EVOLUTION_STONE_ITEM_ID = 4;

	private static final EvolutionRequirement NO_REQUIREMENT = new EvolutionRequirement(0, 0);

	private static final EvolutionRequirement RANK_ONE_REQUIREMENT = new EvolutionRequirement(20, 5);

	private static final EvolutionRequirement RANK_TWO_REQUIREMENT = new EvolutionRequirement(40, 10);

	private static final EvolutionRequirement RANK_THREE_REQUIREMENT = new EvolutionRequirement(60, 15);

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String contextPath = request.getContextPath();
		HttpSession session = request.getSession(false);
		Integer playerId = getPlayerId(session);

		if (playerId == null) {
			redirect(response, contextPath + LOGIN_PAGE_PATH);
			return;
		}

		int monsterBoxId = getMonsterBoxId(request);
		KozinMonster monster = findTrainingMonster(monsterBoxId, playerId);

		if (monster == null) {
			redirect(response, contextPath + MONSTER_LIST_SERVLET_PATH);
			return;
		}

		if (monster.getRank() >= MAX_EVOLUTION_RANK) {
			redirectToEvolutionPage(response, contextPath, monsterBoxId);
			return;
		}

		EvolutionRequirement evolutionRequirement = getEvolutionRequirement(monster.getRank());

		int evolutionStoneCount = getEvolutionStoneCount(playerId);

		if (monster.getLevel() < evolutionRequirement.getRequiredLevel()) {
			redirectToEvolutionPageWithError(
					response,
					contextPath,
					monsterBoxId,
					ERROR_INSUFFICIENT_LEVEL);

			return;
		}

		if (evolutionStoneCount < evolutionRequirement.getRequiredItemCount()) {
			redirectToEvolutionPageWithError(
					response,
					contextPath,
					monsterBoxId,
					ERROR_INSUFFICIENT_EVOLUTION_STONE);

			return;
		}

		setEvolutionAttributes(
				request,
				monster,
				evolutionStoneCount,
				evolutionRequirement);

		forwardToEvolutionConfirmPage(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doPost(request, response);
	}

	private Integer getPlayerId(HttpSession session) {

		return (Integer) session.getAttribute(SESSION_PLAYER_ID);
	}

	private int getMonsterBoxId(HttpServletRequest request) {

		return Integer.parseInt(
				request.getParameter(PARAMETER_MONSTER_BOX_ID));
	}

	private KozinMonster findTrainingMonster(
			int monsterBoxId,
			int playerId) {

		MonsterboxDAO monsterBoxDAO = new MonsterboxDAO();

		return monsterBoxDAO.findTrainingMonster(
				monsterBoxId,
				playerId);
	}

	private EvolutionRequirement getEvolutionRequirement(int monsterRank) {

		switch (monsterRank) {
		case RANK_ONE:
			return RANK_ONE_REQUIREMENT;

		case RANK_TWO:
			return RANK_TWO_REQUIREMENT;

		case RANK_THREE:
			return RANK_THREE_REQUIREMENT;

		default:
			return NO_REQUIREMENT;
		}
	}

	private int getEvolutionStoneCount(int playerId) {

		ItemBoxDAO itemBoxDAO = new ItemBoxDAO();

		return itemBoxDAO.getQuantity(
				playerId,
				EVOLUTION_STONE_ITEM_ID);
	}

	private void setEvolutionAttributes(
			HttpServletRequest request,
			KozinMonster monster,
			int evolutionStoneCount,
			EvolutionRequirement evolutionRequirement) {

		request.setAttribute(
				ATTRIBUTE_MONSTER,
				monster);

		request.setAttribute(
				ATTRIBUTE_NEXT_RANK,
				monster.getRank() + NEXT_RANK_INCREMENT);

		request.setAttribute(
				ATTRIBUTE_EVOLUTION_STONE_COUNT,
				evolutionStoneCount);

		request.setAttribute(
				ATTRIBUTE_REQUIRED_ITEM_COUNT,
				evolutionRequirement.getRequiredItemCount());
	}

	private void redirectToEvolutionPage(
			HttpServletResponse response,
			String contextPath,
			int monsterBoxId)
			throws IOException {

		redirect(
				response,
				createEvolutionPageUrl(
						contextPath,
						monsterBoxId));
	}

	private void redirectToEvolutionPageWithError(
			HttpServletResponse response,
			String contextPath,
			int monsterBoxId,
			String errorMessage)
			throws IOException {

		String encodedErrorMessage = URLEncoder.encode(
				errorMessage,
				CHARACTER_ENCODING_UTF_8);

		String redirectUrl = createEvolutionPageUrl(
				contextPath,
				monsterBoxId)
				+ "&"
				+ PARAMETER_ERROR_MESSAGE
				+ "="
				+ encodedErrorMessage;

		redirect(response, redirectUrl);
	}

	private String createEvolutionPageUrl(
			String contextPath,
			int monsterBoxId) {

		return contextPath
				+ MONSTER_EVOLUTION_SERVLET_PATH
				+ "?"
				+ PARAMETER_MONSTER_BOX_ID
				+ "="
				+ monsterBoxId;
	}

	private void redirect(
			HttpServletResponse response,
			String redirectUrl)
			throws IOException {

		response.sendRedirect(redirectUrl);
	}

	private void forwardToEvolutionConfirmPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				EVOLUTION_CONFIRM_PAGE_PATH);

		dispatcher.forward(request, response);
	}

	private static class EvolutionRequirement {

		private final int requiredLevel;
		private final int requiredItemCount;

		private EvolutionRequirement(
				int requiredLevel,
				int requiredItemCount) {

			this.requiredLevel = requiredLevel;
			this.requiredItemCount = requiredItemCount;
		}

		private int getRequiredLevel() {
			return requiredLevel;
		}

		private int getRequiredItemCount() {
			return requiredItemCount;
		}
	}
}