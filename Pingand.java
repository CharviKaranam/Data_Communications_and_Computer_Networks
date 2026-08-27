import java.io.BufferedReader;
import java.io.InputStreamReader;
public class Pingand{
public static void runSystemCommand(String command)
{
try{
Process p=Runtime.getRuntime().exec(command);
BufferedReader inputStream =new BufferedReader(new InputStreamReader(p.getInputStream()));
String s="";
while((s=inputStream.readLine())!=null){
System.out.println(s);
}
inputStream.close();
}
catch(Exception e){
    e.printStackTrace();
}
}
public static void main(String args[]){
    // string ip="www.google.co.in";
    // string ip="127.0.0.1";
    
    runSystemCommand("ping  -n  4 www.google.co.in");
}
}