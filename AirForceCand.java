 class AirForceCand extends ArmedForcesMember {
    String name;
    int age;
    String rank;
    String occupationalSpecialty;
    int yearsOfExperience;
    final String branch = "Airforce";
    private double basePay = 40000.00;

    public double getbasePay() {
        return basePay;
    }
    public void setbasePay(double basePay) {
        this.basePay = basePay;
    }

    public AirForceCand(String name, int age, String rank, String occupationalSpecialty, int yearsOfExperience) {
            this.name = name;
            this.age = age;
            this.rank = rank;
            this.occupationalSpecialty = occupationalSpecialty;
            this.yearsOfExperience = yearsOfExperience;
        }
 }