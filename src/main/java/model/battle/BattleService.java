package model.battle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import dao.Drop_MonsterDAO;
import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.Act;
import model.KozinMonster;

public class BattleService {

	private int calcMaxHp(KozinMonster monster) {
		int hp = (int) (monster.getBaseHp() * (1.0 + (monster.getLevel() - 1) * 0.04));
		return hp + monster.getAddHp();
	}

	private int calcAttack(KozinMonster monster) {
		int at = (int) (monster.getBaseAt() * (1.0 + (monster.getLevel() - 1) * 0.03));
		return at + monster.getAddAt();
	}

	private int rollDice() {
		Random random = new Random();
		return random.nextInt(6) + 1;
	}

	private boolean isHit(Act act) {
		return Math.random() <= act.getAttackRate();
	}

	private boolean isStatusSuccess(Act act) {
		return Math.random() <= act.getStatusRate();
	}

	private int calcDamage(BattleMonster attacker, BattleMonster defender, Act act) {
		double damage = attacker.getAttack() * act.getAttackMultiplier();

		double elementRate = getElementRate(
				attacker.getMonster().getElementId(),
				defender.getMonster().getElementId());

		damage = damage * elementRate;

		return (int) damage;
	}

	private double getElementRate(int attackElement, int defendElement) {

		if (attackElement == 2 && defendElement == 4) {
			return 1.3;
		}

		if (attackElement == 4 && defendElement == 3) {
			return 1.3;
		}

		if (attackElement == 3 && defendElement == 2) {
			return 1.3;
		}

		return 1.0;
	}

	private BattleMonster createBattleMonster(KozinMonster monster) {
		int maxHp = calcMaxHp(monster);
		int attack = calcAttack(monster);

		return new BattleMonster(monster, maxHp, attack);
	}

	private void action(
			BattleSession battleSession,
			BattleMonster attacker,
			BattleMonster defender,
			int dice,
			List<String> logs) {

		Monster_actDAO actDAO = new Monster_actDAO();

		Act act = actDAO.findAct(
				attacker.getMonster().getMonsterBoxId(),
				dice,
				attacker.getMonster().getLevel());

		if (act == null) {
			logs.add("使える技がありません");
			return;
		}

		switch (act.getTagId()) {

		// 攻撃
		case 1:
			attack(
					battleSession,
					attacker,
					defender,
					act,
					logs);
			break;

		// 回復
		case 2:
			heal(
					attacker,
					act,
					logs);
			break;

		// 状態異常
		case 3:
			applyStatus(
					attacker,
					defender,
					act,
					logs);
			break;

			// 失敗
		case 4:
		    logs.add(
		            attacker.getMonster().getMonsterName()
		                    + "は"
		                    + act.getActName()
		                    + "！");
		    break;

		// 自爆
		case 5:
			selfDestruct(
					attacker,
					defender,
					logs);
			break;

		default:
			logs.add("未対応のタグです");
			break;
		}
	}

	private void applyStatus(
			BattleMonster attacker,
			BattleMonster defender,
			Act act,
			List<String> logs) {

		logs.add(
				attacker.getMonster().getMonsterName()
						+ "の"
						+ act.getActName()
						+ "！");

		if (act.getStatusId() == 1) {
			logs.add("しかし、何も起こらなかった！");
			return;
		}

		if (!isStatusSuccess(act)) {
			logs.add(
					defender.getMonster().getMonsterName()
							+ "は状態異常にならなかった！");
			return;
		}

		switch (act.getStatusId()) {

		case 2:
			defender.setPoison(true);
			logs.add(
					defender.getMonster().getMonsterName()
							+ "は毒になった！");
			break;

		case 3:
			defender.setFreeze(true);
			logs.add(
					defender.getMonster().getMonsterName()
							+ "は凍結した！");
			break;

		default:
			logs.add("しかし、何も起こらなかった！");
			break;
		}
	}

	private void attack(
			BattleSession battleSession,
			BattleMonster attacker,
			BattleMonster defender,
			Act act,
			List<String> logs) {

		if (!isHit(act)) {

			logs.add(attacker.getMonster().getMonsterName() + "の攻撃は外れた！");

			attacker.addMissCount();

			// 外れた時も攻撃側だけ動かしたい場合
			if (attacker == battleSession.getPlayerMonster()) {

				battleSession.setAttackAnimation("playerAttack");

			} else {

				battleSession.setAttackAnimation("enemyAttack");
			}

			return;
		}

		// 攻撃アニメーション設定
		if (attacker == battleSession.getPlayerMonster()) {

			battleSession.setAttackAnimation("playerAttack");

		} else {

			battleSession.setAttackAnimation("enemyAttack");
		}

		int damage = calcDamage(attacker, defender, act);

		if (attacker == battleSession.getPlayerMonster()) {

			damage = (int) (damage * battleSession.getPlayerSkillAttackRate());

			if (battleSession.getPlayerSkillAttackRate() > 1.0) {

				logs.add("スキルの力で攻撃が強化された！");

				battleSession.setPlayerSkillAttackRate(1.0);
			}
		}

		double elementRate = getElementRate(
				attacker.getMonster().getElementId(),
				defender.getMonster().getElementId());

		logs.add(
				attacker.getMonster().getMonsterName()
						+ "の"
						+ act.getActName()
						+ "！");

		damage = applyEquipmentEffect(attacker, defender, damage, logs);

		if (elementRate > 1.0) {
			logs.add("こうかはばつぐんだ！");
		}

		defender.damage(damage);

		logs.add(
				defender.getMonster().getMonsterName()
						+ "に"
						+ damage
						+ "ダメージ！");
	}

	private void heal(
	        BattleMonster monster,
	        Act act,
	        List<String> logs) {

	    int healAmount =
	            (int)(monster.getMaxHp() * act.getAttackMultiplier());

	    healAmount = applyHealEquipmentEffect(
	            monster,
	            healAmount,
	            logs);

	    monster.heal(healAmount);

	    logs.add(
	            monster.getMonster().getMonsterName()
	            + "は"
	            + healAmount
	            + "回復した！");
	}
	
	private int applyHealEquipmentEffect(
	        BattleMonster battleMonster,
	        int healAmount,
	        List<String> logs) {

	    KozinMonster monster =
	            battleMonster.getMonster();

	    if (monster.getEquipment_name() == null) {
	        return healAmount;
	    }

	    int equipmentId =
	            monster.getEquipmentId();

	    // 16〜20：回復タグ2個以上で回復量アップ
	    if (equipmentId >= 16 && equipmentId <= 20) {

	        Monster_actDAO monsterActDAO =
	                new Monster_actDAO();

	        int tagCount =
	                monsterActDAO.countActTag(
	                        monster.getMonsterBoxId(),
	                        monster.getTagID());

	        if (tagCount >= monster.getRequired_count()) {

	            healAmount =
	                    (int)(healAmount * monster.getEffect_value());

	            logs.add(
	                    monster.getEquipment_name()
	                    + "の効果が発動！回復量が上がった！");
	        }
	    }

	    return healAmount;
	}
	

	private void selfDestruct(
			BattleMonster attacker,
			BattleMonster defender,
			List<String> logs) {

		int damage = attacker.getAttack() * 4;

		defender.damage(damage);

		attacker.setHp(1);

		logs.add(
				attacker.getMonster().getMonsterName()
						+ "の捨て身攻撃！");

		logs.add(
				defender.getMonster().getMonsterName()
						+ "に"
						+ damage
						+ "ダメージ！");

		logs.add(
				attacker.getMonster().getMonsterName()
						+ "のHPは1になった！");
	}

	private int applyEquipmentEffect(
	        BattleMonster attacker,
	        BattleMonster defender,
	        int damage,
	        List<String> logs) {

	    KozinMonster monster =
	            attacker.getMonster();

	    if (monster.getEquipment_name() == null) {
	        return damage;
	    }

	    int equipmentId =
	            monster.getEquipmentId();

	    // 1〜5、11〜15：失敗タグ条件でダメージアップ
	    if ((equipmentId >= 1 && equipmentId <= 5)
	            || (equipmentId >= 11 && equipmentId <= 15)) {

	        Monster_actDAO monsterActDAO =
	                new Monster_actDAO();

	        int tagCount =
	                monsterActDAO.countActTag(
	                        monster.getMonsterBoxId(),
	                        monster.getTagID());

	        if (tagCount >= monster.getRequired_count()) {

	            damage =
	                    (int)(damage * monster.getEffect_value());

	            logs.add(
	                    monster.getEquipment_name()
	                    + "の効果が発動！");
	        }
	    }

	    // 6〜10：敵が毒 or 凍結ならダメージアップ
	    else if (equipmentId >= 6 && equipmentId <= 10) {

	        if (defender.isPoison() || defender.isFreeze()) {

	            damage =
	                    (int)(damage * monster.getEffect_value());

	            logs.add(
	                    monster.getEquipment_name()
	                    + "の効果が発動！状態異常の相手に大ダメージ！");
	        }
	    }

	    // 21〜25：自分HP30%以下ならダメージアップ
	    else if (equipmentId >= 21 && equipmentId <= 25) {

	        if (attacker.getHp() <= attacker.getMaxHp() * 0.3) {

	            damage =
	                    (int)(damage * monster.getEffect_value());

	            logs.add(
	                    monster.getEquipment_name()
	                    + "の効果が発動！ピンチで攻撃力が上がった！");
	        }
	    }

	    // 31〜35：20%で会心ダメージ
	    else if (equipmentId >= 31 && equipmentId <= 35) {

	        if (Math.random() < 0.2) {

	            damage =
	                    (int)(damage * monster.getEffect_value());

	            logs.add(
	                    monster.getEquipment_name()
	                    + "の効果が発動！会心の一撃！");
	        }
	    }

	    return damage;
	}

	private boolean processStatus(
	        BattleMonster monster,
	        List<String> logs) {

	    KozinMonster kozinMonster =
	            monster.getMonster();

	    int equipmentId =
	            kozinMonster.getEquipmentId();

	    // 26〜30：ターン開始時に回復
	    if (equipmentId >= 26 && equipmentId <= 30) {

	        if (kozinMonster.getEquipment_name() != null) {

	            int healAmount =
	                    (int)(monster.getMaxHp() * kozinMonster.getEffect_value());

	            if (healAmount > 0) {

	                monster.heal(healAmount);

	                logs.add(
	                        kozinMonster.getEquipment_name()
	                        + "の効果で"
	                        + healAmount
	                        + "回復した！");
	            }
	        }
	    }

	    if (monster.isPoison()) {
	        int poisonDamage = (int)(monster.getMaxHp() * 0.1);
	        monster.damage(poisonDamage);

	        logs.add(
	                monster.getMonster().getMonsterName()
	                + "は毒で"
	                + poisonDamage
	                + "ダメージ！");

	        if (monster.isDead()) {
	            return false;
	        }
	    }

	    if (monster.isFreeze()) {
	        if (Math.random() < 0.5) {
	            logs.add(monster.getMonster().getMonsterName() + "は凍結して動けない！");
	            return false;
	        }
	    }

	    return true;
	}

	private void removeStatus(
			BattleMonster monster,
			List<String> logs) {

		if (!monster.isPoison() && !monster.isFreeze()) {
			return;
		}

		int dice = rollDice();

		if (dice >= 5) {
			monster.setPoison(false);
			monster.setFreeze(false);

			logs.add(monster.getMonster().getMonsterName() + "の状態異常が治った！");
		}
	}

	private boolean decidePlayerFirst(
			BattleSession battleSession,
			List<String> logs) {

		while (true) {
			int playerDice = rollDice();
			int enemyDice = rollDice();

			battleSession.setPlayerDice(playerDice);
			battleSession.setEnemyDice(enemyDice);

			logs.add("あなたの先攻ダイス：" + playerDice);
			logs.add("敵の先攻ダイス：" + enemyDice);

			if (playerDice > enemyDice) {
				logs.add("あなたが先攻！");
				return true;
			}

			if (enemyDice > playerDice) {
				logs.add("敵が先攻！");
				return false;
			}

			logs.add("同じ目なので振り直し！");

			battleSession.addPendingLogSet(logs);
			logs.clear();
		}
	}

	public BattleSession startBattle(int monsterBoxId,int playerId) {

		MonsterboxDAO monBoxDao = new MonsterboxDAO();

		KozinMonster playerMonster = monBoxDao.findBattleMonster(monsterBoxId,playerId);

		if (playerMonster == null) {
			BattleSession battleSession = new BattleSession();
			battleSession.setFinished(true);
			battleSession.addPendingLog("選択したモンスターが見つかりませんでした。");
			battleSession.showNextLog();
			return battleSession;
		}

		KozinMonster enemyMonster = monBoxDao.findEnemyMonster(
				playerMonster.getRank(),
				playerMonster.getPlayerId());

		if (enemyMonster == null) {
			BattleSession battleSession = new BattleSession();
			battleSession.setFinished(true);
			battleSession.addPendingLog("対戦できる敵が見つかりませんでした。");
			battleSession.showNextLog();
			return battleSession;
		}

		BattleMonster player = createBattleMonster(playerMonster);
		BattleMonster enemy = createBattleMonster(enemyMonster);

		BattleSession battleSession = new BattleSession(player, enemy, true);

		battleSession.setBattlePhase("FIRST_DICE");

		
		battleSession.addPendingLogSet(List.of(
				"バトル開始！",
				playerMonster.getMonsterName()
						+ " VS "
						+ enemyMonster.getMonsterName()));

		battleSession.showNextLog();

		return battleSession;
	}

	public void nextTurn(BattleSession battleSession) {

		if (battleSession.isFinished()) {
			return;
		}

		BattleMonster player = battleSession.getPlayerMonster();
		BattleMonster enemy = battleSession.getEnemyMonster();

		if (battleSession.isPlayerTurn()) {

			doAction(battleSession, player, enemy, true);

			battleSession.setBattlePhase("PLAYER_DICE_RESULT");

			battleSession.setPlayerTurn(false);

			if (!battleSession.isFinished()) {
				battleSession.addPendingLog("----- 敵のターン -----");
			}

		} else {

			doAction(battleSession, enemy, player, false);

			battleSession.setBattlePhase("ENEMY_DICE_RESULT");

			battleSession.setPlayerTurn(true);

			if (!battleSession.isFinished()) {
				battleSession.addPendingLog("----- あなたのターン -----");
			}
		}
	}

	private void doAction(
			BattleSession battleSession,
			BattleMonster attacker,
			BattleMonster defender,
			boolean isPlayer) {

		List<String> logs = new ArrayList<>();

		if (processStatus(attacker, logs)) {

			if (isPlayer && battleSession.isDoubleActionSkill()) {

				int dice1 = rollDice();
				battleSession.setPlayerDice(dice1);
				logs.add("1回目の出目：" + dice1);

				action(battleSession, attacker, defender, dice1, logs);

				if (!defender.isDead()) {

					int dice2 = rollDice();
					battleSession.setPlayerDice(dice2);
					logs.add("2回目の出目：" + dice2);

					action(battleSession, attacker, defender, dice2, logs);
				}

				battleSession.setDoubleActionSkill(false);

			} else {

				int dice = rollDice();

				if (isPlayer) {
					battleSession.setPlayerDice(dice);
					logs.add("あなたの出目：" + dice);
				} else {
					battleSession.setEnemyDice(dice);
					logs.add("敵の出目：" + dice);
				}

				action(battleSession, attacker, defender, dice, logs);
			}

		} else {

			if (attacker.isDead()) {
				battleSession.setFinished(true);

				logs.add(attacker.getMonster().getMonsterName() + "は倒れた！");
				logs.add(defender.getMonster().getMonsterName() + "の勝利！");

				if (!isPlayer) {
					createBattleResult(
							battleSession,
							true,
							attacker.getMonster().getElementId(),
							attacker.getMonster().getRank());
				}

				battleSession.addPendingLogSet(logs);
				return;
			}
		}

		removeStatus(attacker, logs);

		if (defender.isDead()) {
			battleSession.setFinished(true);

			logs.add(defender.getMonster().getMonsterName() + "は倒れた！");
			logs.add(attacker.getMonster().getMonsterName() + "の勝利！");

			if (isPlayer) {
				createBattleResult(
						battleSession,
						true,
						defender.getMonster().getElementId(),
						defender.getMonster().getRank());
			}

			battleSession.addPendingLogSet(logs);
			return;
		}

		battleSession.addPendingLogSet(logs);
	}

	private void createBattleResult(
			BattleSession battleSession,
			boolean playerWin,
			int enemyElementId,
			int enemyRank) {

		battleSession.setPlayerWin(playerWin);

		Drop_MonsterDAO dropDAO = new Drop_MonsterDAO();

		BattleResult battleResult = dropDAO.createBattleResult(
				playerWin,
				enemyElementId,
				enemyRank);

		battleSession.setBattleResult(battleResult);
	}

	public void rollFirstDice(BattleSession battleSession) {
		 
		if (battleSession.isFirstDiceFinished()) {
			return;
		}
 
		List<String> logs = new ArrayList<>();
 
		boolean playerFirst = decidePlayerFirst(battleSession, logs);
 
		battleSession.setPlayerTurn(playerFirst);
		battleSession.setFirstDiceFinished(true);
 
		if (playerFirst) {
			logs.add("先攻ダイスの結果、あなたが先攻です！");
		} else {
			logs.add("先攻ダイスの結果、敵が先攻です！");
		}

		battleSession.setBattlePhase("FIRST_DICE_RESULT");
 
		battleSession.addPendingLogSet(logs);
		battleSession.showNextLog();
	}

	//スキル発動
	public void usePlayerSkill(BattleSession battleSession) {

		if (battleSession.isPlayerSkillUsed()) {
			return;
		}

		BattleMonster player = battleSession.getPlayerMonster();

		int skillId = player.getMonster().getSkillId();

		switch (skillId) {

		case 2:

			int healAmount = player.getMaxHp() / 2;

			player.heal(healAmount);

			battleSession.addPendingLog(
					player.getMonster().getSkillName()
							+ "を発動！<br>"
							+ healAmount
							+ "回復した！");
			break;

		case 3:

			battleSession.setPlayerSkillAttackRate(2.0);

			battleSession.addPendingLog(
					player.getMonster().getSkillName()
							+ "を発動！<br>"
							+ "次の攻撃ダメージが2倍になる！");
			break;

		case 4:

			player.setPoison(false);
			player.setFreeze(false);

			battleSession.addPendingLog(
					player.getMonster().getSkillName()
							+ "を発動！<br>"
							+ "状態異常を解除した！");
			break;

		case 5:

			battleSession.setDoubleActionSkill(true);

			battleSession.addPendingLog(
					player.getMonster().getSkillName()
							+ "を発動！<br>"
							+ "次のターン2回行動する！");
			break;

		default:

			battleSession.addPendingLog(
					"スキルを発動したが、何も起こらなかった。");
			break;
		}

		battleSession.setPlayerSkillUsed(true);
	}

	//寳蔵寺追加PvP用メソッド
	public BattleSession startBattlePvP(
	        int myMonsterBoxId,
	        int enemyMonsterBoxId,
	        int playerId,
	        int enemyPlayerId) {

	    MonsterboxDAO monBoxDao = new MonsterboxDAO();

	    KozinMonster playerMonster =
	            monBoxDao.findBattleMonster(
	                    myMonsterBoxId,
	                    playerId);

	    if (playerMonster == null) {

	        BattleSession battleSession =
	                new BattleSession();

	        battleSession.setFinished(true);

	        battleSession.addPendingLog(
	                "選択したモンスターが見つかりませんでした。");

	        battleSession.showNextLog();

	        return battleSession;
	    }

	    KozinMonster enemyMonster =
	            monBoxDao.findBattleMonster(
	                    enemyMonsterBoxId,
	                    enemyPlayerId);

	    if (enemyMonster == null) {

	        BattleSession battleSession =
	                new BattleSession();

	        battleSession.setFinished(true);

	        battleSession.addPendingLog(
	                "対戦相手のモンスターが見つかりませんでした。");

	        battleSession.showNextLog();

	        return battleSession;
	    }

	    BattleMonster player =
	            createBattleMonster(playerMonster);

	    BattleMonster enemy =
	            createBattleMonster(enemyMonster);

	    BattleSession battleSession =
	            new BattleSession(
	                    player,
	                    enemy,
	                    true);

	    battleSession.setBattlePhase("FIRST_DICE");

	    battleSession.addPendingLogSet(
	            List.of(
	                    "対人戦開始！",
	                    playerMonster.getMonsterName()
	                            + " VS "
	                            + enemyMonster.getMonsterName()));

	    battleSession.showNextLog();

	    return battleSession;
	}
	
	
	//降参
	public void surrender(BattleSession battleSession) {

		if (battleSession == null) {
			return;
		}

		if (battleSession.isFinished()) {
			return;
		}

		BattleMonster enemy =
				battleSession.getEnemyMonster();

		battleSession.setFinished(true);

		battleSession.setBattlePhase("SURRENDER");

		battleSession.addPendingLogSet(
				List.of(
						"あなたは降参した……",
						enemy.getMonster().getMonsterName()
								+ "の勝利！"));

		createBattleResult(
				battleSession,
				false,
				enemy.getMonster().getElementId(),
				enemy.getMonster().getRank());
	}
}