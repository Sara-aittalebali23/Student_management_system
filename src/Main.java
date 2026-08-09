//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    boolean toExit=false; // that var to let the admin exit the panel
    int ActionNumber=0; // that var is to let the admin chose an action

    Student[] students= new Student[100]; // list where I stock the students

    int studentCount=0;
// Authentication
// admin actions
        System.out.println("===================================================");
        System.out.println("            Student System management              ");
        System.out.println("===================================================");
        System.out.println("___________________________________________________");
        System.out.println("| 1- Display all students                         |");
        System.out.println("| 2- Add student                                  |");
        System.out.println("| 3- Remove student                               |");
        System.out.println("| 4- Search student                               |");
        System.out.println("| 5- Update student                               |");
        System.out.println("| 6- Statistics                                   |");
        System.out.println("| 7- Ranking                                      |");
        System.out.println("| 8- Search by department                         |");
        System.out.println("| 9- Exit                                         |");
        System.out.println("|_________________________________________________|");
    while (!toExit)
    {
        Scanner reader= new Scanner(System.in);
        ActionNumber= reader.nextInt();

        switch (ActionNumber) {
            case 1:
//                display all students
                System.out.println("=======================================");
                System.out.println("           List of Students            ");
                System.out.println("=======================================");
                for (int i = 0; i <studentCount; i++) {
                    // this to check if the array is not empty
                    if (i == 0 && students[i] == null) {
                        System.out.println("there's no students , the list is empty " + studentCount);
                    } else if (students[i] != null) {

                        students[i].Display();
                        System.out.println(studentCount);

                    }
                }
                break;
            case 2:
                //  Add student
                for (int i = 0; i < students.length; i++) {
                    // the index is empty
                    if (students[i] == null) {
                        Student tempStudent = new Student();
                        Scanner studentReader = new Scanner(System.in);
                        System.out.println("Enter Student ID : ");
                        tempStudent.setID(studentReader.nextInt());
                        studentReader.nextLine();
                        System.out.println("Enter Student name : ");
                        tempStudent.setName(studentReader.nextLine());
                        System.out.println("Enter Student Age : ");
                        tempStudent.setAge(studentReader.nextInt());
                        studentReader.nextLine();
                        System.out.println("Enter Student department : ");
                        tempStudent.setDepartments(studentReader.nextLine());
                        System.out.println("Enter Student grade : ");
                        tempStudent.setGrade(studentReader.nextInt());
                        tempStudent.setActiveStatus(true);
                        System.out.println("Student created successfully ");
                        students[i] = tempStudent;
                        studentCount++;
                        break;
                    }
                }
                break;
            case 3:
                // Remove student
                // ask admin for student's id
                System.out.println("Enter student ID : ");
                Scanner StudentIDReader = new Scanner(System.in);
                int studentID = StudentIDReader.nextInt();

                // find the element targeted
                for (int i=0; i<students.length ;i++)
                {
                    if(students[i]==null){

                        System.out.println("Student not found ");
                        break;

                    }
                    else{
                        if(students[i].getID()==studentID)
                        {

                                // remove it

                                System.out.println("student with ID "+students[i].getID()+" removed successfully");
                                for(int j=i;j<studentCount-1;j++)
                                {
                                    students[j]=students[j+1];

                                }
                                studentCount--;
                                break;
                        }
                        else if(i == students.length-1)
                        {
                            System.out.println("Student not found ");
                            break ;
                        }
                    }
                }
                break;
            case 4:
                System.out.println("search student");
                break;
            case 5:
                System.out.println("update student");
                break;
            case 6:
                System.out.println("statistics");
                break;
            case 7:
                System.out.println("ranking");
                break;
            case 8:
                System.out.println("search by department");
                break;
            default :
                System.out.println("you are going out");
                toExit=true ;

        }

    }


}
