package model;

import java.io.Serializable;

public class EquipmentMaster
implements Serializable {

    private int equipmentboxID; // 追加

    private int equipmentID;
    private String equipmentName;
    private String equipmentEffect;
    private int tagID;
    private int requiredCount;
    private float effectValue;
    private int rarity;
    private int sellPrice;
    private int addHp;
    private int addAt;
    
    private KozinMonster equippedMonster;

    public EquipmentMaster() {
    }

    public EquipmentMaster(
            int equipmentID,
            String equipmentName,
            String equipmentEffect,
            int tagID,
            int requiredCount,
            float effectValue,
            int rarity,
            int sellPrice,
            int addHp,
            int addAt) {

        this.equipmentID = equipmentID;
        this.equipmentName = equipmentName;
        this.equipmentEffect = equipmentEffect;
        this.tagID = tagID;
        this.requiredCount = requiredCount;
        this.effectValue = effectValue;
        this.rarity = rarity;
        this.sellPrice = sellPrice;
        this.addHp = addHp;
        this.addAt = addAt;
    }

    // equipmentboxID
    public int getEquipmentboxID() {
        return equipmentboxID;
    }

    public void setEquipmentboxID(
            int equipmentboxID) {

        this.equipmentboxID =
                equipmentboxID;
    }

    public int getEquipmentID() {
        return equipmentID;
    }

    public void setEquipmentID(
            int equipmentID) {

        this.equipmentID =
                equipmentID;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(
            String equipmentName) {

        this.equipmentName =
                equipmentName;
    }

    public String getEquipmentEffect() {
        return equipmentEffect;
    }

    public void setEquipmentEffect(
            String equipmentEffect) {

        this.equipmentEffect =
                equipmentEffect;
    }

    public int getTagID() {
        return tagID;
    }

    public void setTagID(
            int tagID) {

        this.tagID = tagID;
    }

    public int getRequiredCount() {
        return requiredCount;
    }

    public void setRequiredCount(
            int requiredCount) {

        this.requiredCount =
                requiredCount;
    }

    public float getEffectValue() {
        return effectValue;
    }

    public void setEffectValue(
            float effectValue) {

        this.effectValue =
                effectValue;
    }

    public int getRarity() {
        return rarity;
    }

    public void setRarity(
            int rarity) {

        this.rarity = rarity;
    }

    public int getSellPrice() {
        return sellPrice;
    }

    public void setSellPrice(
            int sellPrice) {

        this.sellPrice =
                sellPrice;
    }

    public int getAddHp() {
        return addHp;
    }

    public void setAddHp(
            int addHp) {

        this.addHp = addHp;
    }

    public int getAddAt() {
        return addAt;
    }

    public void setAddAt(
            int addAt) {

        this.addAt = addAt;
    }
    
    public KozinMonster getEquippedMonster() {
        return equippedMonster;
    }

    public void setEquippedMonster(
            KozinMonster equippedMonster) {

        this.equippedMonster =
                equippedMonster;
    }
}