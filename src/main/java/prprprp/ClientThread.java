package prprprp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.HashMap;

public class ClientThread extends Thread{
    static HashMap<String,String> codice;
    static String[] settings = {"A","B","C","D"};
    Socket sc;
    PrintWriter out;
    BufferedReader in;
    String s;
    String[] split;
    public ClientThread(Socket sc){
        this.sc = sc;
        codice = new HashMap<>();
    }

    @Override
    public void run() {
        try {
            out = new PrintWriter(sc.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(sc.getInputStream()));
            out.println("WELCOME");
            do {
            
                s = in.readLine();
                split = s.split(" ", 3);
                switch (split[1]){
                    case "SETPIN":
                        if(errorSet(split[2])){
                            out.println("ERRORSETTING");
                            break;
                        }
                        setCode(split[0],split[2]);
                        break;
                    case "g":
                        if(!errorCode(split[0],out)){
                            break;
                        }    
                        if(isSet(split[0])){
                            out.println("ALREADY");
                            break;
                        }
                        if(errorSet(split[2])){
                            out.println("ERRORSETTING");
                            break;
                        }
                        codice.put(split[0], split[2]);
                        out.println("ON");
                        break;
                    case "DIS":
                        if(!errorCode(split[0],out)){
                            break;
                        }    
                        if(!isSet(split[0])){
                            out.println("NOTINSERT");
                            break;
                        }
                        codice.put(split[0],null);
                        out.println("OFF");
                        break;
                    case "CANCEL":
                        if(!errorCode(split[0],out))
                            break;
                        codice.remove(split[0]);
                        out.println("REMOVED CORRECT");;
                        break;
                    case "STATUS":
                        if(!errorCode(split[0],out)){
                            break;
                        }    
                        if(!isSet(split[0])){
                            out.println("OFF");
                            break;
                        }
                        out.println("ON " + codice.get(split[0]));
                        break;
                    case "QUIT":
                        out.println("BYE");
                        break;
                    default:
                        out.println("UNKNOWNCOMAND");
                }
            
                
            } while (!split[1].equals("QUIT"));
        } catch (Exception e) {
            System.out.println("NON CAPISCO");;
        } finally{
            out.println("BYE");
        }
    }


    public static boolean errorCode(String s, PrintWriter out){
        if(codice.isEmpty()){
            out.println("ERRORNONCODEINSERT");
            return false;
        }
        for (String string : codice.keySet()) {
            if(!s.equals(string)){
                out.println("ERRORCODE");
                return false;
            }
        }
        return true;
    }
    public static boolean errorSet(String s){
        for (String string : settings) {
            if(s.equals(string))
                return false;
        }
        return true;
    }

    public void setCode(String s,String lettera){
        for (String string : codice.keySet()) {
            if(s.equals(string)){
                out.println("ALREADYEXIST");
                return;
            }
        }
        codice.put(s,lettera);
        out.println("OK");
    }

    public boolean isSet(String a){
        if(codice.get(a) == null)
            return false;
        return true;
    }
}
