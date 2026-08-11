package rest.api.testing.util;

import java.util.HashMap;
import java.util.Map;

public class LibraryRequestBodyBuilderUtil {

    public static Map<String, String> buildCratUserBody(){
        Map<String,String> cretaeUserMap = new HashMap<>();
        cretaeUserMap.put("username","reetha");
        cretaeUserMap.put("name","Reetha");
        cretaeUserMap.put("email","reetha123@gmail.com");
        cretaeUserMap.put("password","ganesha@1997");
        cretaeUserMap.put("role","USER");
        return cretaeUserMap;

        }


        public static Map<String, String> buildCreateBookBody(){
        Map<String, String> createBookMap = new HashMap<>();
            createBookMap.put("title", " Habits");
            createBookMap.put("author","Sijal");
            createBookMap.put("isbn","5555");
            createBookMap.put("publisher","Perk");
            return createBookMap;

        }

        public static Map<String, String> buildUserLoginBody(String userName,String password){
        Map<String, String> userLoginmap = new HashMap<>();
            userLoginmap.put("username",userName );
            userLoginmap.put("password",password);
            return userLoginmap;
        }

    }

