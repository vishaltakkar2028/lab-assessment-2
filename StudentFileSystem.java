import java.io.*;
import java.util.*;

class Student {
    int roll;
    String name, email, course;
    double marks;

    Student(int r, String n, String e, String c, double m) {
        roll=r; name=n; email=e; course=c; marks=m;
    }

    public String toString() {
        return roll+","+name+","+email+","+course+","+marks;
    }
}

public class StudentFileSystem {
    static List<Student> list = new ArrayList<>();
    static String file = "students.txt";

    public static void load() throws Exception {
        File f = new File(file);
        if(!f.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        while((line = br.readLine())!=null){
            String[] arr = line.split(",");
            list.add(new Student(
                    Integer.parseInt(arr[0]),
                    arr[1],arr[2],arr[3],
                    Double.parseDouble(arr[4])
            ));
        }
        br.close();
    }

    public static void save() throws Exception{
        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        for(Student s: list){
            bw.write(s.toString());
            bw.newLine();
        }
        bw.close();
    }

    public static void main(String[] args) throws Exception {
        load();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll: ");
        int r = sc.nextInt(); sc.nextLine();

        System.out.print("Enter Name: ");
        String n = sc.nextLine();

        System.out.print("Enter Email: ");
        String e = sc.nextLine();

        System.out.print("Enter Course: ");
        String c = sc.nextLine();

        System.out.print("Enter Marks: ");
        double m = sc.nextDouble();

        list.add(new Student(r,n,e,c,m));

        list.sort((a,b)->Double.compare(b.marks,a.marks));

        Iterator<Student> it = list.iterator();
        while(it.hasNext()){
            Student s = it.next();
            System.out.println(
                    s.roll+" "+s.name+" "+s.email+" "+s.course+" "+s.marks
            );
        }

        save();
    }
}
