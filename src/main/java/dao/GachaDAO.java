package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import model.MonsterMaster;

public class GachaDAO {

    private static final int RANK_1 = 1;
    private static final int RANK_2 = 2;
    private static final int RANK_3 = 3;

    private final MonsterMasterDAO monsterMasterDAO =
            new MonsterMasterDAO();

    private final Random random =
            new Random();

    public MonsterMaster executeGacha() {

        int rank =
                determineRank();

        List<MonsterMaster> monsterList =
                monsterMasterDAO.findByRank(
                        rank);

        return getRandomMonster(
                monsterList);
    }

    public MonsterMaster executeGuaranteedGacha() {

        List<MonsterMaster> targetList =
                new ArrayList<>();

        addMonstersByRank(
                targetList,
                RANK_2);

        addMonstersByRank(
                targetList,
                RANK_3);

        return getRandomMonster(
                targetList);
    }

    public List<MonsterMaster> executeTenGacha() {

        List<MonsterMaster> resultList =
                new ArrayList<>();

        for (int i = 0; i < 9; i++) {

            MonsterMaster monster =
                    executeGacha();

            if (monster != null) {

                resultList.add(
                        monster);
            }
        }

        MonsterMaster guaranteedMonster =
                executeGuaranteedGacha();

        if (guaranteedMonster != null) {

            resultList.add(
                    guaranteedMonster);
        }

        return resultList;
    }

    private int determineRank() {

        int rate =
                random.nextInt(100);

        if (rate < 70) {
            return RANK_1;
        }

        if (rate < 95) {
            return RANK_2;
        }

        return RANK_3;
    }

    private void addMonstersByRank(
            List<MonsterMaster> targetList,
            int rank) {

        List<MonsterMaster> monsters =
                monsterMasterDAO.findByRank(
                        rank);

        if (monsters != null) {

            targetList.addAll(
                    monsters);
        }
    }

    private MonsterMaster getRandomMonster(
            List<MonsterMaster> monsterList) {

        if (monsterList == null ||
                monsterList.isEmpty()) {

            return null;
        }

        int index =
                random.nextInt(
                        monsterList.size());

        return monsterList.get(
                index);
    }
}