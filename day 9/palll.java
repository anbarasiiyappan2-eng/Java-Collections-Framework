import java.util.LinkedList;

class palll {
public static void main(String args[]) {
LinkedList<Integer> list = new LinkedList<>();
list.add(1);
list.add(2);
list.add(3);
list.add(2);
list.add(1);

boolean isPalindrome = true;
for(int i=0;i<list.size()/2;i++) {
if(list.get(i)!=list.get(list.size()-1-i)) {
isPalindrome=false;
break;
}
}

if(isPalindrome) {
System.out.println("Palindrome LinkedList");
} else {
System.out.println("Not Palindrome LinkedList");
}
}
}
