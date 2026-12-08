package practice;

public class Student {

int id;
String name;
int age;

Student(int id,String name,int age){
	this.id=id;
	this.name=name;
	this.age=age;
	show();
}

void show() {
	System.out.println("id ="+id);
	System.out.println("name ="+name);
	System.out.println("age ="+age);
	System.out.println("==========================");
}

public static void main(String[]args) {
	
	new Student(1,"Radha",26);
	new Student(2,"Krushna",27);
	new Student(3,"Balram",30);
    }
 }
