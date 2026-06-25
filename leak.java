import java.util.*;
  public class leak{

     static List<Integer> list = new ArrayList<>();

    public static void main(String[] args){
        while(true){
        list.add(new byte[1024*1024]);
        System.out.println("tAdded 1MB,size:"+list.size());
      } 
    }
}