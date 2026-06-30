package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterMasterDAO;
import dao.MonsterTradeDAO;
import dao.MonsterTradeDAO.TradeCompletionResult;
import dao.MonsterboxDAO;
import model.KozinMonster;
import model.MonsterMaster;
import model.MonsterTrade;
import model.Player;
import util.TradeSecurityUtil;

@WebServlet("/TradeDetailServlet")
public class TradeDetailServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String CHARACTER_ENCODING = "UTF-8";

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String ERROR_SESSION_KEY = "error";
	private static final String MONSTER_TRADE_LIST_SESSION_KEY = "monsterTradeList";
	private static final String MONSTER_BOX_LIST_SESSION_KEY = "monsterboxList";

	private static final String MONSTER_TRADE_ID_PARAMETER = "monsterTradeId";
	private static final String MY_MONSTER_BOX_ID_PARAMETER = "myMonsterBoxId";
	private static final String BUTTON_PARAMETER = "button";

	private static final String BACK_BUTTON_VALUE = "戻る";
	private static final String EXECUTE_BUTTON_VALUE = "実行";

	private static final String MONSTER_TRADE_ATTRIBUTE = "monsterTrade";
	private static final String IN_MONSTER_ATTRIBUTE = "inMonster";
	private static final String OUT_MONSTER_ATTRIBUTE = "outMonster";
	private static final String CANDIDATE_MONSTER_LIST_ATTRIBUTE = "candidateMonsterList";

	private static final String LOGIN_SERVLET_PATH = "LoginServlet";
	private static final String TRADE_SERVLET_PATH = "TradeServlet";
	private static final String TRADE_DETAIL_JSP_PATH = "trade/tradeDetail.jsp";
	private static final String TRADE_RESULT_JSP_PATH = "trade/tradeResult.jsp";

	private static final String OWN_TRADE_ERROR = "自分の出品には応募できません";
	private static final String MONSTER_NOT_FOUND_ERROR = "モンスター情報が存在しません";
	private static final String INVALID_OPERATION_ERROR = "不正な操作です";
	private static final String MONSTER_NOT_SELECTED_ERROR = "交換モンスターを選択してください";
	private static final String TRADE_NOT_FOUND_ERROR = "取引情報が見つかりません";
	private static final String OUT_MONSTER_NOT_FOUND_ERROR = "出品モンスターが存在しません";
	private static final String APPLICANT_MONSTER_NOT_FOUND_ERROR = "自分が所有していない、または選択したモンスターが存在しません";
	private static final String CONDITION_NOT_MET_MONSTER_ERROR = "交換条件を満たしていないモンスターです";
	private static final String INVALID_MONSTER_ERROR = "不正なモンスターです";
	private static final String CONDITION_NOT_MET_ERROR = "交換条件を満たしていません";
	private static final String TRADE_DELETE_FAILED_ERROR = "トレード削除に失敗しました";
	private static final String TRADE_FAILED_ERROR = "交換処理に失敗しました";
	private static final String TRADE_PROCESS_ERROR = "交換処理中にエラーが発生しました";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			response.sendRedirect(LOGIN_SERVLET_PATH);
			return;
		}

		try {
			String monsterTradeIdValue = request.getParameter(MONSTER_TRADE_ID_PARAMETER);

			if (monsterTradeIdValue == null || monsterTradeIdValue.isEmpty()) {
				response.sendRedirect(TRADE_SERVLET_PATH);
				return;
			}

			int monsterTradeId = Integer.parseInt(monsterTradeIdValue);

			MonsterTradeDAO monsterTradeDao = new MonsterTradeDAO();
			MonsterTrade trade = monsterTradeDao.findByMonsterTradeId(monsterTradeId);

			if (trade == null) {
				response.sendRedirect(TRADE_SERVLET_PATH);
				return;
			}

			int playerId = loginPlayer.getPlayerId();

			if (trade.getCreatePlayerId() == playerId) {
				redirectWithError(
						session,
						response,
						OWN_TRADE_ERROR);
				return;
			}

			MonsterboxDAO monsterBoxDao = new MonsterboxDAO();
			MonsterMasterDAO monsterMasterDao = new MonsterMasterDAO();

			KozinMonster outMonster = monsterBoxDao.findBattleMonster(
					trade.getOutMonsterId(),
					trade.getCreatePlayerId());

			MonsterMaster inMonster = monsterMasterDao.findById(trade.getInMonsterId());

			if (outMonster == null || inMonster == null) {
				redirectWithError(
						session,
						response,
						MONSTER_NOT_FOUND_ERROR);
				return;
			}

			List<KozinMonster> candidateMonsterList = findCandidateMonsters(
					monsterBoxDao,
					playerId,
					trade.getInMonsterId());

			setTradeDetailAttributes(
					request,
					trade,
					inMonster,
					outMonster,
					candidateMonsterList);

			TradeSecurityUtil.exposeToken(request, session);

			request.getRequestDispatcher(TRADE_DETAIL_JSP_PATH)
					.forward(request, response);

		} catch (NumberFormatException e) {
			response.sendRedirect(TRADE_SERVLET_PATH);

		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect(TRADE_SERVLET_PATH);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(CHARACTER_ENCODING);

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			response.sendRedirect(LOGIN_SERVLET_PATH);
			return;
		}

		String button = request.getParameter(BUTTON_PARAMETER);

		if (BACK_BUTTON_VALUE.equals(button)) {
			response.sendRedirect(TRADE_SERVLET_PATH);
			return;
		}

		if (!EXECUTE_BUTTON_VALUE.equals(button)) {
			redirectWithError(
					session,
					response,
					INVALID_OPERATION_ERROR);
			return;
		}

		if (!TradeSecurityUtil.isValidToken(request, session)) {
			redirectWithError(
					session,
					response,
					INVALID_OPERATION_ERROR);
			return;
		}

		try {
			int monsterTradeId = Integer.parseInt(
					request.getParameter(MONSTER_TRADE_ID_PARAMETER));

			String myMonsterBoxIdValue = request.getParameter(MY_MONSTER_BOX_ID_PARAMETER);

			if (myMonsterBoxIdValue == null || myMonsterBoxIdValue.isEmpty()) {
				redirectWithError(
						session,
						response,
						MONSTER_NOT_SELECTED_ERROR);
				return;
			}

			int myMonsterBoxId = Integer.parseInt(myMonsterBoxIdValue);
			int playerId = loginPlayer.getPlayerId();

			MonsterTradeDAO monsterTradeDao = new MonsterTradeDAO();
			MonsterTrade trade = monsterTradeDao.findByMonsterTradeId(monsterTradeId);

			if (trade == null) {
				redirectWithError(
						session,
						response,
						TRADE_NOT_FOUND_ERROR);
				return;
			}

			if (trade.getCreatePlayerId() == playerId) {
				redirectWithError(
						session,
						response,
						OWN_TRADE_ERROR);
				return;
			}

			MonsterboxDAO monsterBoxDao = new MonsterboxDAO();

			KozinMonster outMonster = monsterBoxDao.findBattleMonster(
					trade.getOutMonsterId(),
					trade.getCreatePlayerId());

			KozinMonster myMonster = monsterBoxDao.findBattleMonster(
					myMonsterBoxId,
					playerId);

			if (outMonster == null) {
				redirectWithError(
						session,
						response,
						OUT_MONSTER_NOT_FOUND_ERROR);
				return;
			}

			if (myMonster == null) {
				redirectWithError(
						session,
						response,
						APPLICANT_MONSTER_NOT_FOUND_ERROR);
				return;
			}

			if (myMonster.getMonsterId() != trade.getInMonsterId()) {
				redirectWithError(
						session,
						response,
						CONDITION_NOT_MET_MONSTER_ERROR);
				return;
			}

			TradeCompletionResult result = monsterTradeDao.completeTradeSecure(
					monsterTradeId,
					playerId,
					myMonsterBoxId);

			if (result == TradeCompletionResult.SUCCESS) {
				handleSuccessfulTrade(
						request,
						response,
						session,
						myMonster,
						outMonster);
				return;
			}

			redirectWithError(
					session,
					response,
					getCompletionErrorMessage(result));

		} catch (NumberFormatException e) {
			redirectWithError(
					session,
					response,
					TRADE_PROCESS_ERROR);

		} catch (Exception e) {
			e.printStackTrace();

			redirectWithError(
					session,
					response,
					TRADE_PROCESS_ERROR);
		}
	}

	private Player getLoginPlayer(HttpSession session) {

		if (session == null) {
			return null;
		}

		return (Player) session.getAttribute(LOGIN_PLAYER_SESSION_KEY);
	}

	private List<KozinMonster> findCandidateMonsters(
			MonsterboxDAO monsterBoxDao,
			int playerId,
			int requiredMonsterId) {

		List<KozinMonster> candidateMonsterList = monsterBoxDao.findByPlayerId(playerId);

		if (candidateMonsterList != null) {
			candidateMonsterList.removeIf(
					monster -> monster.getMonsterId() != requiredMonsterId);
		}

		return candidateMonsterList;
	}

	private void setTradeDetailAttributes(
			HttpServletRequest request,
			MonsterTrade trade,
			MonsterMaster inMonster,
			KozinMonster outMonster,
			List<KozinMonster> candidateMonsterList) {

		request.setAttribute(
				MONSTER_TRADE_ATTRIBUTE,
				trade);

		request.setAttribute(
				IN_MONSTER_ATTRIBUTE,
				inMonster);

		request.setAttribute(
				OUT_MONSTER_ATTRIBUTE,
				outMonster);

		request.setAttribute(
				CANDIDATE_MONSTER_LIST_ATTRIBUTE,
				candidateMonsterList);
	}

	private void handleSuccessfulTrade(
			HttpServletRequest request,
			HttpServletResponse response,
			HttpSession session,
			KozinMonster myMonster,
			KozinMonster outMonster)
			throws ServletException, IOException {

		session.removeAttribute(MONSTER_TRADE_LIST_SESSION_KEY);
		session.removeAttribute(MONSTER_BOX_LIST_SESSION_KEY);

		request.setAttribute(
				IN_MONSTER_ATTRIBUTE,
				myMonster);

		request.setAttribute(
				OUT_MONSTER_ATTRIBUTE,
				outMonster);

		request.getRequestDispatcher(TRADE_RESULT_JSP_PATH)
				.forward(request, response);
	}

	private String getCompletionErrorMessage(
			TradeCompletionResult result) {

		switch (result) {
		case TRADE_NOT_FOUND:
			return TRADE_NOT_FOUND_ERROR;

		case OWN_TRADE:
			return OWN_TRADE_ERROR;

		case OUT_MONSTER_NOT_OWNED:
			return OUT_MONSTER_NOT_FOUND_ERROR;

		case APPLICANT_MONSTER_NOT_OWNED:
			return INVALID_MONSTER_ERROR;

		case CONDITION_NOT_MET:
			return CONDITION_NOT_MET_ERROR;

		case TRADE_DELETE_FAILED:
			return TRADE_DELETE_FAILED_ERROR;

		default:
			return TRADE_FAILED_ERROR;
		}
	}

	private void redirectWithError(
			HttpSession session,
			HttpServletResponse response,
			String errorMessage)
			throws IOException {

		session.setAttribute(
				ERROR_SESSION_KEY,
				errorMessage);

		response.sendRedirect(TRADE_SERVLET_PATH);
	}
}
