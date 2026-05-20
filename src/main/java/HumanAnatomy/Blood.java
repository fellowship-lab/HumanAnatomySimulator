package HumanAnatomy;

public class Blood {
    double oxygenLevel;
    double wasteLevel;
    double nutrientLevel;

    Blood(double oxygenLevel,double wasteLevel,double nutrientLevel){
        this.oxygenLevel=oxygenLevel;
        this.wasteLevel=wasteLevel;
        this.nutrientLevel=nutrientLevel;
    }

    public void setNutrientLevel(double nutrientLevel) {
        this.nutrientLevel = nutrientLevel;
    }

    public void setOxygenLevel(double oxygenLevel) {
        this.oxygenLevel = oxygenLevel;
    }

    public void setWasteLevel(double wasteLevel) {
        this.wasteLevel = wasteLevel;
    }

    public double getNutrientLevel() {
        return nutrientLevel;
    }

    public double getOxygenLevel() {
        return oxygenLevel;
    }

    public double getWasteLevel() {
        return wasteLevel;
    }
}
