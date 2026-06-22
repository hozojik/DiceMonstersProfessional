package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import model.EquipmentMaster;

public class EquipmentGachaDAO {

    public EquipmentMaster executeGacha() {

        EquipmentDAO dao =
                new EquipmentDAO();

        List<EquipmentMaster> list =
                dao.findAll();

        if(list == null ||
           list.isEmpty()) {

            return null;
        }

        Random random =
                new Random();

        int rate =
                random.nextInt(100) + 1;

        int rarity;

        if(rate <= 60) {

            rarity = 1;

        } else if(rate <= 85) {

            rarity = 2;

        } else if(rate <= 95) {

            rarity = 3;

        } else if(rate <= 99) {

            rarity = 4;

        } else {

            rarity = 5;
        }

        List<EquipmentMaster> targetList =
                new ArrayList<>();

        for(EquipmentMaster equipment
                : list) {

            if(equipment.getRarity()
                    == rarity) {

                targetList.add(
                        equipment);
            }
        }

        if(targetList.isEmpty()) {

            return null;
        }

        int index =
                random.nextInt(
                        targetList.size());

        return targetList.get(
                index);
    }

    public EquipmentMaster
    executeGuaranteedGacha() {

        EquipmentDAO dao =
                new EquipmentDAO();

        List<EquipmentMaster> list =
                dao.findAll();

        List<EquipmentMaster> targetList =
                new ArrayList<>();

        for(EquipmentMaster equipment
                : list) {

            if(equipment.getRarity()
                    >= 3) {

                targetList.add(
                        equipment);
            }
        }

        if(targetList.isEmpty()) {

            return null;
        }

        Random random =
                new Random();

        return targetList.get(
                random.nextInt(
                        targetList.size()));
    }

    public List<EquipmentMaster>
    executeTenGacha() {

        List<EquipmentMaster> result =
                new ArrayList<>();

        for(int i = 0;
            i < 9;
            i++) {

            result.add(
                    executeGacha());
        }

        result.add(
                executeGuaranteedGacha());

        return result;
    }
}