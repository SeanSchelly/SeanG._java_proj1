class ArmedForcesMember {
    String passId;
    boolean fullMedicalClearance = true;
    private double basePay;

    void duties() {
        System.out.println("Serving, doing assigned duties according to occupational specialty assigned...");
    }
    void currentTask() {
        System.out.println("Registering for Special Forces program; doing medical, fitness, and other tests...");
    }

    void medCleared() {
        if (fullMedicalClearance == true) {
            System.out.println("Candidate is cleared for Special Forces Command Selections phase.");
        } else {
            System.out.println("Rejected. Full Medical Clearance is required.");
        }
    }
    
}
