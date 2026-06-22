package model;

import java.io.Serializable;

public class GachaResult implements Serializable {

    private MonsterMaster monster;

    private boolean success;

    public GachaResult() {
    }

    public MonsterMaster getMonster() {
        return monster;
    }

    public void setMonster(MonsterMaster monster) {
        this.monster = monster;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}