import java.net.*;
import java.io.*;
class chatServer
{
public static void main (String args[]) throws Exception
{
ServerSocket ss ;
DataInputStream uin ;
DataInputStream din ;
PrintStream p ;
Socket s ;
try
{
ss = new ServerSocket (1711) ;
s = ss.accept();
din = new DataInputStream (s.getInputStream() ) ;
uin = new DataInputStream (System.in) ;
p = new PrintStream (s.getOutputStream() ) ;
String str ;
String str1 ;
//while(true)
//{
str = din.readLine() ;
while ( !(str.equalsIgnoreCase("end") ) )
{
System.out.println ("Message from Client : " + str ) ;
System.out.print ("Enter the message : " ) ;
str1 = uin.readLine();
p.println(str1);
str = din.readLine();
}
}
}
catch(IOException e)
{
}
}
}