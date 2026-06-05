import java.util.*;
class Ittrem {
public static void main(String[] args) {
LinkedList<Integer> list=new LinkedList<>();
list.add(40);
list.add(20);
list.add(30);

Iterator<Integer> itr=list.iterator();
while(itr.hasNext()) {
int num=itr.next();
if(num==20) {
itr.remove();
}
}
System.out.println(list);
}
}
