import java.util.*;
public class studentgradetracker {
    public static double highest(ArrayList<Double> al){
double highest = Double.MIN_VALUE;
for(int i =0;i< al.size();i++){
if(al.get(i)> highest ){
highest = al.get(i);
} }return highest;
}
public static double smallest (ArrayList<Double> al){
    double smallest = Double.MAX_VALUE;
    for(int i =0;i< al.size();i++){
    if(al.get(i)< smallest ){
    smallest = al.get(i);
    
    
    }}

return smallest;

}
public static double avg (ArrayList<Double> al){
double sum = 0;
for(int h =0;h< al.size();h++){
sum = sum +al.get(h);

}
return sum / al.size();

}
    

    
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    ArrayList<Double> al = new ArrayList<>();
int i =1;
double n ;
while(true){
   System.out.println("Enter marks of student " +i +" or -1 to stop filling" );
n = sc.nextInt();

if(n == -1)
break;
al.add(n);
i++;
}
for(int j =0;j< al.size();j++){
System.out.println(al.get(j));


}
System.out.println(highest(al));
System.out.println(smallest(al));
System.out.println(avg(al));

}
}