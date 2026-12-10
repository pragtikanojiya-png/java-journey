package Collection_Practice;
import java.util.Iterator;
import java.util.ArrayList;

public class ArrayListPractice {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList= new ArrayList<>();
        arrayList.add(10);
        arrayList.add(15);
        arrayList.add(20);
        arrayList.add(25);
        arrayList.add(30);
        arrayList.add(35);
        arrayList.add(40);
        arrayList.add(45);
        arrayList.add(50);
        System.out.println(arrayList);
        Iterator<Integer> itr = arrayList.iterator();
        while(itr.hasNext()){
            int num=itr.next();
            if(num%2==0){
                itr.remove();
            }
        }
        System.out.println("after removing even number");
        System.out.println(arrayList);
for(int i=arrayList.size()-1;i>=0;i--){
    System.out.println(arrayList.get(i));
}

    }
}
