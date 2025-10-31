import java.util.ArrayList;
import java.util.Scanner;

public class Hotelreservationsystem {
    static class Room{
int no;
String type;
int prize;
boolean isavailable;

    
    public Room(int no,String type,int prize ){
this.no = no;
this.type = type;
this.prize = prize;
this.isavailable = true;

    }
}
  static  class Booking{
String customername;
Room room;
public Booking(String customername, Room room) {
    this.customername = customername;
 this.room = room;
    }
}
static ArrayList <Room> rooms = new ArrayList<>();
static ArrayList <Booking> bookings = new ArrayList<>();
static Scanner sc = new Scanner(System.in);
    static void addrooms(){
       rooms.add(new Room(1, "single", 1000));
       rooms.add(new Room(2, "single", 2000));
       rooms.add(new Room(3, "single", 3000));
       rooms.add(new Room(4, "single", 3500));
    }
    static Room searchrooms(){
boolean found = false;
for(Room r : rooms ){
if(r.isavailable ){
System.out.println("The room no "+ r.no + " of type "+ r.type + " is available for prize " +
 r.prize+".");
 found = true;
 return r;

}


}
if(found == false){
    System.out.println("No room vacant");
}
return null;
   }
   static void bookrooms(){
    Room rr = searchrooms();
  if (rr== null){
    System.out.println("No vacant room to book");
    
  }
  else{

    System.out.println("Enter ur name ");
  String customername = sc.nextLine();
bookings.add(new Booking(customername, rr));
rr.isavailable = false;
System.out.println("Ur room has been booked successfully");
   } return ;}
   static void viewbookings(){
    if(bookings.isEmpty()){
        System.out.println("No bookings yet");
return;
    }
    else
   for(Booking kk: bookings){
    System.out.println("Customer"+ kk.customername + "Customer room no"+ kk.room.no);
   }

   }
    public static void main(String[] args) {
       
        addrooms();
while(true){
System.out.println("Hotel Reservation System");
System.out.println("1) View available rooms");
System.out.println("2) Book a room");
System.out.println("3) View all bookings");
System.out.println("4) Exit");
int choice = sc.nextInt(); 
String customername = sc.nextLine();
switch(choice){
case 1 :
searchrooms();
break;
case 2 :
bookrooms();
break;
case 3:
viewbookings();
break;
case 4 :
System.out.println("Thank you for using the system");
System.exit(0);
default:
System.out.println("Invalid option. Please try again.");

}


}
        
        }
    
}
