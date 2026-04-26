Sean G. Schellhas BITS/UGR/0093/26.

This mini project uses the concept of encapsulation (using the private access modifier to hide the data along with get and set methods to make the field 'basePay' public for this case) as well as inheritance(making subclasses that inherit the attributes of a superclass). It is a mock Special Forces Command application program that is registering soldiers from different branches to take part in a selections program and become part of an elite unit.

Here is a full explanation of the classes and methods used to create this project:
Main class:
This is where we print out the final report on the candidate's eligibility to attend the selections and training phase. It uses System.out.println() for display and takes the data obtained from the object (applicant1) created. This class is the point of program execution; it has the main method.

AirForceCand class:
 The constructor for this object is located in this inherited class, 'AirForceCand' where a parametrized constructor was used to get specific details like name, age, occupational speciality, etc. The 'this' keyword was used to ensure that the obtained arguments, using the params, get assigned to the variables in the class concerned, i.e. this class. This class is inherited from the 'Armed Forces Member' class because an Airforce member is a further division of people that serve in the army (as opposed to Navy sailors, Army Infantry, etc who also serve in different branches). The final keyword in this class was used to ensure that no one can change the corresponding value (a branch shouldn't be changed, it represents what part of the army the soldier is in).

 ArmedForcesMember class:
 The super class from which the before explained class was inherited from. It contains three fields that are common to all service members in the military regardless of their branch. The double pay field is kept private as it is a value that should not be accessible regularly. For this case however, we used the get and set methods to make this public. The get method allows us to make it visible, and set allows us to modify its value, as shown in the AirForceCand class.

As a result, through the inheritance of the 'ArmedForcesMember' class, values are assigned to the specific fields added in the inherited class 'AirForceCand' to the created object (applicant1) which containes the specific characteristics of that member. The 'medCleared' method was created and prints a message based on the defualt boolean value assigned to the 'fullMedicalClearance' field.