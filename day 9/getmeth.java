import java.util.LinkedList;
class getmeth{
public static void main(String[] args) {
LinkedList<Integer> list = new LinkedList<>();
list.add(10);
list.add(20);
list.add(30);
list.addFirst(25);
list.addLast(35);

System.out.println(list);

System.out.println("First element: " + list.get(0));
System.out.println("Second element: " + list.get(1));
System.out.println("Last element: " + list.get(list.size()-1));
}
}
