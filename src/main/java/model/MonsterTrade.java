package model;

import java.io.Serializable;

//モンスタートレードのモデル
public class MonsterTrade implements Serializable {

    private int monsterTradeId;
    private int outMonsterId;
    private int inMonsterId;
    private int createPlayerId;

    // 出品者名
    private String createPlayerName;

    // モンスター名
    private String outMonsterName;
    private String inMonsterName;

    // レベル
    private int outMonsterLevel;
    private int inMonsterLevel;

    // ランク
    private int outMonsterRank;
    private int inMonsterRank;

    // 属性
    private String outElement;
    private String inElement;

    public MonsterTrade() {
    }

    public MonsterTrade(
            int monsterTradeId,
            int outMonsterId,
            int inMonsterId,
            int createPlayerId) {

        this.monsterTradeId = monsterTradeId;
        this.outMonsterId = outMonsterId;
        this.inMonsterId = inMonsterId;
        this.createPlayerId = createPlayerId;
    }

    public int getMonsterTradeId() {
        return monsterTradeId;
    }

    public void setMonsterTradeId(
            int monsterTradeId) {

        this.monsterTradeId =
                monsterTradeId;
    }

    public int getOutMonsterId() {
        return outMonsterId;
    }

    public void setOutMonsterId(
            int outMonsterId) {

        this.outMonsterId =
                outMonsterId;
    }

    public int getInMonsterId() {
        return inMonsterId;
    }

    public void setInMonsterId(
            int inMonsterId) {

        this.inMonsterId =
                inMonsterId;
    }

    public int getCreatePlayerId() {
        return createPlayerId;
    }

    public void setCreatePlayerId(
            int createPlayerId) {

        this.createPlayerId =
                createPlayerId;
    }

    public String getCreatePlayerName() {
        return createPlayerName;
    }

    public void setCreatePlayerName(
            String createPlayerName) {

        this.createPlayerName =
                createPlayerName;
    }

    public String getOutMonsterName() {
        return outMonsterName;
    }

    public void setOutMonsterName(
            String outMonsterName) {

        this.outMonsterName =
                outMonsterName;
    }

    public String getInMonsterName() {
        return inMonsterName;
    }

    public void setInMonsterName(
            String inMonsterName) {

        this.inMonsterName =
                inMonsterName;
    }

    public int getOutMonsterLevel() {
        return outMonsterLevel;
    }

    public void setOutMonsterLevel(
            int outMonsterLevel) {

        this.outMonsterLevel =
                outMonsterLevel;
    }

    public int getInMonsterLevel() {
        return inMonsterLevel;
    }

    public void setInMonsterLevel(
            int inMonsterLevel) {

        this.inMonsterLevel =
                inMonsterLevel;
    }

    public int getOutMonsterRank() {
        return outMonsterRank;
    }

    public void setOutMonsterRank(
            int outMonsterRank) {

        this.outMonsterRank =
                outMonsterRank;
    }

    public int getInMonsterRank() {
        return inMonsterRank;
    }

    public void setInMonsterRank(
            int inMonsterRank) {

        this.inMonsterRank =
                inMonsterRank;
    }

    public String getOutElement() {
        return outElement;
    }

    public void setOutElement(
            String outElement) {

        this.outElement =
                outElement;
    }

    public String getInElement() {
        return inElement;
    }

    public void setInElement(
            String inElement) {

        this.inElement =
                inElement;
    }
}