package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import model.MonsterMaster;

public class GachaDAO {

    public MonsterMaster executeGacha() {

        MonsterMasterDAO monsterMasterDAO =
                new MonsterMasterDAO();

        Random rand =
                new Random();

        int rate =
                rand.nextInt(100);

        int rank;

        if(rate < 70) {

            rank = 1;

        } else if(rate < 95) {

            rank = 2;

        } else {

            rank = 3;
        }

        List<MonsterMaster> monsterList =
                monsterMasterDAO.findByRank(
                        rank);

        if(monsterList == null ||
           monsterList.isEmpty()) {

            return null;
        }

        int index =
                rand.nextInt(
                        monsterList.size());

        return monsterList.get(
                index);
    }

    public MonsterMaster
    executeGuaranteedGacha() {

        MonsterMasterDAO monsterMasterDAO =
                new MonsterMasterDAO();

        List<MonsterMaster> targetList =
                new ArrayList<>();

        List<MonsterMaster> rank2List =
                monsterMasterDAO.findByRank(
                        2);

        List<MonsterMaster> rank3List =
                monsterMasterDAO.findByRank(
                        3);

        if(rank2List != null) {

            targetList.addAll(
                    rank2List);
        }

        if(rank3List != null) {

            targetList.addAll(
                    rank3List);
        }

        if(targetList.isEmpty()) {

            return null;
        }

        Random rand =
                new Random();

        return targetList.get(
                rand.nextInt(
                        targetList.size()));
    }

    public List<MonsterMaster>
    executeTenGacha() {

        List<MonsterMaster> list =
                new ArrayList<>();

        for(int i = 0;
            i < 9;
            i++) {

            MonsterMaster monster =
                    executeGacha();

            if(monster != null) {

                list.add(
                        monster);
            }
        }

        MonsterMaster guaranteed =
                executeGuaranteedGacha();

        if(guaranteed != null) {

            list.add(
                    guaranteed);
        }

        return list;
    }
}