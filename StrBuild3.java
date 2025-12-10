import java.util.*;
public class StrBuild3
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a sentence");
        String stro=sc.nextLine();
        StringBuilder stb=new StringBuilder();
        StringBuilder token;
        int fidx=0;
        for (int i = 0; i < stro.length(); i++) 
        {
            char c=stro.charAt(i);
            if(!Character.isLetter(c) && !Character.isDigit(c))
            {
                token=new StringBuilder(stro.substring(fidx,i));
                String stoken=token.reverse().toString();
                stb.append(stoken);
                fidx=i+1;
                if (c==' ') 
                    stb.append('-');
                else
                    stb.append(c);
            }
            else if(i+1==stro.length())
            {
                token=new StringBuilder(stro.substring(fidx));
                String stoken=token.reverse().toString();
                stb.append(stoken);
            }
        }
        String strc=stb.toString().toUpperCase();
        System.out.println("Original sentence: "+stro+"\nModified sentence: "+strc);
        sc.close();
    }//end of main
}//end of class