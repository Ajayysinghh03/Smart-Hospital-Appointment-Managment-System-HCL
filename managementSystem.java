import java.util.ArrayList;

public class managementSystem {
    ArrayList<doctors> list;
    managementSystem(){
        list = new ArrayList<>();
    }
    public void displayDoctors(){
        for(doctors doc : list){
            System.out.println(doc.id + " " + doc.name + " " + doc.specialization + " " + doc.fee);
        }
    }
}
