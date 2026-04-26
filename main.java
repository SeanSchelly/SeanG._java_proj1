public class main {
    public static void main(String[] args) {
        AirForceCand applicant1 = new AirForceCand("John", 27, "Technical Sergeant", "Combat Controller", 10);
        System.out.println("Currently applying Special Forces Command Selections:");
        System.out.println(applicant1.rank+" "+applicant1.name +" who is a "+ applicant1.occupationalSpecialty+" having served "+ applicant1.yearsOfExperience + " years in the United States Military.");
        System.out.println("He is currently...");
        applicant1.currentTask();
        applicant1.setbasePay(10000.50);
        System.out.println("The applicant is paid: "+applicant1.getbasePay()+"for his duties");
        System.out.println("Results:");
        applicant1.medCleared();

    }
}
