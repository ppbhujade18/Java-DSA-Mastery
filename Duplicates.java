public class Duplicates{
    public static void removedupli(String str, int i, StringBuilder newstr, boolean map []){ 
        if(i == str.length()){ // Base case : after checking last element print updated string
            System.out.println(newstr);
            return;
        }

        char currch = str.charAt(i); //traverse character in string

        if(map[currch - 'a'] == true){          //if true stored in specific characters from a to z 26 charcters then remove character 
            removedupli(str,i+1,newstr,map);
        }else{
            map[currch -'a'] = true; //if true is not stored at that place then store true value in it, when true stored again remove duplicate

            removedupli(str,i+1,newstr.append(currch),map); //this time add character to string
        }
    }
    public static void main(String args[]){
        String str ="dingdongding";
        removedupli(str, 0, new StringBuilder ("") , new boolean[26]);
    }
}