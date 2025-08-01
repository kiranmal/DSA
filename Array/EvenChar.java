public class EventChar{
public static void main(String[] args){

String[] a={"jivan","maran","is","part"};
for(int i=0;i<a.length();i++){
	System.out.print(a[i]);
}

int evenCount = getEvenString(a);
System.out.print("Total: "+evenCount);
}
public int getEvenString(String[] a){
	int count=0;
	for(String word:a){
	if(word.length() % 2 == 0){
		System.out.print("even word "+word);
		count++;
}
}
	return count;
}
}