package model.battle;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BattleSession implements Serializable{

	private BattleMonster playerMonster;
	private BattleMonster enemyMonster;
	private int playerDice;
	private int enemyDice;
	private String battlePhase;
	private boolean playerTurn;
	private boolean finished;
	private boolean playerSkillUsed;
	private boolean playerWin;
	
	private boolean firstDiceFinished;
	private double playerSkillAttackRate = 1.0;
	private boolean doubleActionSkill;
	
	private String attackAnimation;
	
	private BattleResult battleResult;
	
	private List<String> battleLog = new ArrayList<String>();
	private Queue<String> pendingLog = new LinkedList<>();
	
	
	public BattleSession() { }
	
	public BattleSession(
			BattleMonster playerMonster,
			BattleMonster enemyMonster,
			boolean playerTurn) {
		
		this.playerMonster = playerMonster;
		this.enemyMonster = enemyMonster;
		this.playerTurn = playerTurn;
		this.finished = false;
		this.playerSkillUsed = false;
		this.firstDiceFinished = false;
		this.battlePhase ="FIRST_DICE";
		
		this.playerSkillAttackRate = 1.0;
		
	}
	
	public void addPendingLog(String log) {
	    pendingLog.offer(log);
	}
	
	public void addPendingLogSet(List<String> logs) {

	    String text = String.join("<br>", logs);

	    pendingLog.offer(text);
	}
	
	
	public void showNextLog() {

	    if (!pendingLog.isEmpty()) {
	        battleLog.add(pendingLog.poll());
	    }

	}
	
	public boolean hasPendingLog() {
	    return !pendingLog.isEmpty();
	}
	
	public int getPlayerDice() {
		return playerDice;
	}

	public void setPlayerDice(int playerDice) {
		this.playerDice = playerDice;
	}

	public int getEnemyDice() {
		return enemyDice;
	}

	public void setEnemyDice(int enemyDice) {
		this.enemyDice = enemyDice;
	}

	//ターンを変える
	public void changeTurn() {
		this.playerTurn = !this.playerTurn;
	}
	
	//ログを追加する
	public void addLog(String log) {
		this.battleLog.add(log);
	}
	
	//ログをけす
	public void clearLog() {
		this.battleLog.clear();
		this.pendingLog.clear();
	}
	

	public boolean isPlayerTurn() {
		return playerTurn;
	}

	public void setPlayerTurn(boolean playerTurn) {
		this.playerTurn = playerTurn;
	}

	public boolean isFinished() {
		return finished;
	}

	public void setFinished(boolean finished) {
		this.finished = finished;
	}

	public boolean isPlayerSkillUsed() {
		return playerSkillUsed;
	}

	public void setPlayerSkillUsed(boolean playerSkillUsed) {
		this.playerSkillUsed = playerSkillUsed;
	}

	public List<String> getBattleLog() {
		return battleLog;
	}

	public void setBattleLog(List<String> battleLog) {
		this.battleLog = battleLog;
	}

	public BattleMonster getPlayerMonster() {
		return playerMonster;
	}

	public BattleMonster getEnemyMonster() {
		return enemyMonster;
	}

	public void setPlayerMonster(BattleMonster playerMonster) {
		this.playerMonster = playerMonster;
	}

	public void setEnemyMonster(BattleMonster enemyMonster) {
		this.enemyMonster = enemyMonster;
	}

	public boolean isFirstDiceFinished() {
		return firstDiceFinished;
	}

	public void setFirstDiceFinished(boolean firstDiceFinished) {
		this.firstDiceFinished = firstDiceFinished;
	}
	
	public BattleResult getBattleResult() {
	    return battleResult;
	}
	
	public void setBattleResult(BattleResult battleResult) {
	    this.battleResult = battleResult;
	}

	public String getBattlePhase() {
		return battlePhase;
	}

	public void setBattlePhase(String battlePhase) {
		this.battlePhase = battlePhase;
	}

	public Queue<String> getPendingLog() {
		return pendingLog;
	}

	public void setPendingLog(Queue<String> pendingLog) {
		this.pendingLog = pendingLog;
	}
	
	public double getPlayerSkillAttackRate() {
	    return playerSkillAttackRate;
	}

	public void setPlayerSkillAttackRate(double playerSkillAttackRate) {
	    this.playerSkillAttackRate = playerSkillAttackRate;
	}

	public boolean isDoubleActionSkill() {
		return doubleActionSkill;
	}

	public void setDoubleActionSkill(boolean doubleActionSkill) {
		this.doubleActionSkill = doubleActionSkill;
	}

	public boolean isPlayerWin() {
		return playerWin;
	}

	public void setPlayerWin(boolean playerWin) {
		this.playerWin = playerWin;
	}

	public String getAttackAnimation() {
		return attackAnimation;
	}

	public void setAttackAnimation(String attackAnimation) {
		this.attackAnimation = attackAnimation;
	}
	
	
}
