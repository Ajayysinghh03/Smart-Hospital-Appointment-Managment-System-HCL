import java.util.ArrayList;
import java.util.Collections;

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
    public void searchDoctor(String spec){
        for(doctors doc : list){
            if(doc.specialization.equals(spec)) System.out.println(doc.id + " " + doc.name + " " + doc.fee);
        }
    }

    public void searchAbove(int fee){
        for(doctors doc : list){
            if(doc.fee > fee) System.out.println(doc.id + " " + doc.name + " " + doc.fee);
        }
    }

    public void addDoctor(doctors d){
        list.add(d);
        Collections.sort(list, (a,b) -> a.fee - b.fee);
    }
}
