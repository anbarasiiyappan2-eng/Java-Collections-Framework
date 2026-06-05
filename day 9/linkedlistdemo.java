import java.util.LinkedList;
class linkedlistdemo
{
public static void main(String[] args)
{
LinkedList<String> list = new LinkedList<>();
list.add("Java");
list.add("Python");
list.remove(0);
System.out.println(list);
System.out.println(list.indexOf("Python"));

System.out.println(list.contains("Java"));
}
}

