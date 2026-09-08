public class person{
    public static void main(String[] args){
        int age = 60;
        if (age <= 13) {
            System.out.println("The person is a child.");
        }
        
        else  if (age==18){
            System.out.println("the person is teenager.");
        }

        else if (age<=40){
            System.out.println( "the person is major.");
        }

        else if (age<=60){
            System.out.println( "the person is maturd. ");
        }

        else if (age==60){

            System.out.println("the person is senior citizen.");
        }


    else{
        System.out.println("the person is a baby.");
}
}
}